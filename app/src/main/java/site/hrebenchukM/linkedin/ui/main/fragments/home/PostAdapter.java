package site.hrebenchukM.linkedin.ui.main.fragments.home;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import site.hrebenchukM.linkedin.util.FileUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import site.hrebenchukM.linkedin.R;
import site.hrebenchukM.linkedin.model.post.Post;

public class PostAdapter extends RecyclerView.Adapter<PostViewHolder> {

    private final List<Post> posts;

    // 🔹 Формат, который приходит с backend
    private static final SimpleDateFormat API_DATE_FORMAT =
            new SimpleDateFormat("MMM d, yyyy, h:mm:ss a", Locale.ENGLISH);

    // 🔹 Формат, который показываем пользователю
    private static final SimpleDateFormat UI_DATE_FORMAT =
            new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault());

    public PostAdapter(List<Post> posts) {
        this.posts = posts;
    }

    @NonNull
    @Override
    public PostViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_post, parent, false);
        return new PostViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull PostViewHolder h,
            int position
    ) {
        Post post = posts.get(position);

        h.tvContent.setText(post.getContent());

        if (post.getUser() != null) {
            h.tvAuthor.setText(
                    post.getUser().getFirstName() + " " +
                            post.getUser().getSecondName()
            );
        }
        // ===== AVATAR =====
        if (post.getUser() != null && post.getUser().getAvatarUrl() != null) {

            Glide.with(h.itemView)
                    .load(FileUtil.fileUrl(post.getUser().getAvatarUrl()))
                    .placeholder(R.drawable.linkedin_icon)
                    .circleCrop()
                    .into(h.imgAvatar);

        } else {
            h.imgAvatar.setImageResource(R.drawable.linkedin_icon);
        }


        // ====== ДАТА ======
        String rawDate = post.getCreatedAt();

        if (rawDate != null && !rawDate.isEmpty()) {
            try {
                // ⚠️ Убираем узкий неразрывный пробел перед AM/PM
                rawDate = rawDate.replace('\u202F', ' ').trim();

                Date date = API_DATE_FORMAT.parse(rawDate);
                h.tvDate.setText(UI_DATE_FORMAT.format(date));

            } catch (ParseException e) {
                Log.e("POST_DATE", "Cannot parse date: " + rawDate, e);
                h.tvDate.setText(rawDate); // fallback
            }
        } else {
            h.tvDate.setText("");
        }

        // ===== POST IMAGE =====
        if (post.getMedia() != null && !post.getMedia().isEmpty()) {

            String imageName = post.getMedia().get(0).getUrl();
            String imageUrl = FileUtil.fileUrl(imageName);

            h.imgPost.setVisibility(View.VISIBLE);

            Glide.with(h.itemView)
                    .load(imageUrl)
                    .placeholder(R.drawable.connect)
                    .error(R.drawable.connect)
                    .centerCrop()
                    .into(h.imgPost);

        } else {
            h.imgPost.setVisibility(View.GONE);
        }

    }

    @Override
    public int getItemCount() {
        return posts.size();
    }
}
