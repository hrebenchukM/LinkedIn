package site.hrebenchukM.linkedin.ui.main.fragments.home;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import site.hrebenchukM.linkedin.R;

public class PostViewHolder extends RecyclerView.ViewHolder {

    ImageView imgAvatar;
    ImageView imgPost;
    TextView tvAuthor;
    TextView tvDate;
    TextView tvContent;

    public PostViewHolder(View itemView) {
        super(itemView);

        imgAvatar = itemView.findViewById(R.id.imgAvatar);
        imgPost = itemView.findViewById(R.id.imgPost);
        tvAuthor = itemView.findViewById(R.id.tvAuthor);
        tvDate = itemView.findViewById(R.id.tvDate);
        tvContent = itemView.findViewById(R.id.tvContent);
    }
}
