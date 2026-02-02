package site.hrebenchukM.linkedin.ui.main.fragments.home;

import android.app.AlertDialog;
import android.net.Uri;
import android.os.Bundle;
import android.view.*;
import android.widget.*;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import site.hrebenchukM.linkedin.R;
import site.hrebenchukM.linkedin.api.ApiClient;
import site.hrebenchukM.linkedin.api.PostApi;
import site.hrebenchukM.linkedin.model.RestResponse;
import site.hrebenchukM.linkedin.model.post.Post;
import site.hrebenchukM.linkedin.util.FileUtil;

public class HomeFragment extends Fragment {

    private RecyclerView rvPosts;
    private ProgressBar progress;

    private PostAdapter adapter;
    private final List<Post> posts = new ArrayList<>();

    private static final int PER_PAGE = 5;
    private int page = 1;

    // ===== Image picker =====
    private Uri selectedImageUri;
    private ActivityResultLauncher<String> imagePicker;

    public HomeFragment() {
        super(R.layout.fragment_home);
    }

    // ================= LIFECYCLE =================

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        imagePicker = registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null) {
                        selectedImageUri = uri;
                    }
                }
        );
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState
    ) {
        super.onViewCreated(view, savedInstanceState);

        rvPosts = view.findViewById(R.id.rvPosts);
        progress = view.findViewById(R.id.progress);

        view.findViewById(R.id.tvCreatePost)
                .setOnClickListener(v -> showCreatePostDialog());

        rvPosts.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new PostAdapter(posts);
        rvPosts.setAdapter(adapter);

        loadPosts();
    }

    // ================= CREATE POST =================

    private void showCreatePostDialog() {

        View dialogView = LayoutInflater.from(requireContext())
                .inflate(R.layout.dialog_create_post, null);

        EditText etContent = dialogView.findViewById(R.id.etContent);
        ImageView imgPreview = dialogView.findViewById(R.id.imgPreview);
        Button btnAddImage = dialogView.findViewById(R.id.btnAddImage);
        ProgressBar dialogProgress = dialogView.findViewById(R.id.progress);

        selectedImageUri = null;
        imgPreview.setVisibility(View.GONE);

        AlertDialog dialog = new AlertDialog.Builder(requireContext())
                .setTitle("Create post")
                .setView(dialogView)
                .setPositiveButton("Post", null)
                .setNegativeButton("Cancel", null)
                .create();

        dialog.setOnShowListener(d -> {
            Button btnPost = dialog.getButton(AlertDialog.BUTTON_POSITIVE);

            btnPost.setOnClickListener(v -> {
                String text = etContent.getText().toString().trim();

                if (text.isEmpty()) {
                    etContent.setError("Enter text");
                    return;
                }

                dialogProgress.setVisibility(View.VISIBLE);
                sendPost(text, selectedImageUri, dialogProgress, dialog);
            });
        });

        btnAddImage.setOnClickListener(v -> {
            imagePicker.launch("image/*");
            if (selectedImageUri != null) {
                imgPreview.setImageURI(selectedImageUri);
                imgPreview.setVisibility(View.VISIBLE);
            }
        });

        dialog.show();
    }

    // ================= SEND POST =================

    private void sendPost(
            String content,
            Uri imageUri,
            ProgressBar dialogProgress,
            AlertDialog dialog
    ) {

        PostApi api = ApiClient
                .get(requireContext())
                .create(PostApi.class);

        RequestBody contentBody =
                RequestBody.create(
                        MediaType.parse("text/plain"),
                        content
                );

        MultipartBody.Part filePart = null;

        if (imageUri != null) {
            File file = FileUtil.fromUri(requireContext(), imageUri);

            RequestBody fileBody =
                    RequestBody.create(
                            MediaType.parse("image/*"),
                            file
                    );

            filePart = MultipartBody.Part.createFormData(
                    "image",   // имя не критично
                    file.getName(),
                    fileBody
            );
        }

        api.createPost(contentBody, filePart)
                .enqueue(new Callback<RestResponse<Post>>() {

                    @Override
                    public void onResponse(
                            Call<RestResponse<Post>> call,
                            Response<RestResponse<Post>> response
                    ) {
                        dialogProgress.setVisibility(View.GONE);

                        if (!response.isSuccessful()
                                || response.body() == null
                                || !response.body().status.isOk) {
                            Toast.makeText(
                                    requireContext(),
                                    "Post failed",
                                    Toast.LENGTH_SHORT
                            ).show();
                            return;
                        }

                        dialog.dismiss();
                        page = 1;
                        posts.clear();
                        loadPosts();
                    }

                    @Override
                    public void onFailure(
                            Call<RestResponse<Post>> call,
                            Throwable t
                    ) {
                        dialogProgress.setVisibility(View.GONE);
                        Toast.makeText(
                                requireContext(),
                                "Network error",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });
    }

    // ================= LOAD POSTS =================

    private void loadPosts() {

        progress.setVisibility(View.VISIBLE);

        PostApi api = ApiClient
                .get(requireContext())
                .create(PostApi.class);

        api.getPosts(page, PER_PAGE)
                .enqueue(new Callback<RestResponse<List<Post>>>() {

                    @Override
                    public void onResponse(
                            Call<RestResponse<List<Post>>> call,
                            Response<RestResponse<List<Post>>> response
                    ) {
                        progress.setVisibility(View.GONE);

                        if (!response.isSuccessful()
                                || response.body() == null
                                || !response.body().status.isOk) {
                            return;
                        }

                        posts.clear();
                        posts.addAll(response.body().data);
                        adapter.notifyDataSetChanged();
                    }

                    @Override
                    public void onFailure(
                            Call<RestResponse<List<Post>>> call,
                            Throwable t
                    ) {
                        progress.setVisibility(View.GONE);
                    }
                });
    }
}
