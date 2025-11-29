package com.yalantis1.ucrop1;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.smtt.sdk.TbsListener;
import com.yalantis.ucrop1.C8866R;
import com.yalantis1.ucrop1.callback.BitmapLoadCallback;
import com.yalantis1.ucrop1.model.CutInfo;
import com.yalantis1.ucrop1.model.ExifInfo;
import com.yalantis1.ucrop1.util.BitmapLoadUtils;
import com.yalantis1.ucrop1.util.MimeType;
import com.yalantis1.ucrop1.util.SdkUtils;
import java.io.File;
import java.util.List;

/* loaded from: classes9.dex */
public class PicturePhotoGalleryAdapter extends RecyclerView.Adapter<ViewHolder> {
    private Context context;
    private List<CutInfo> list;
    private OnItemClickListener listener;
    private LayoutInflater mInflater;
    private final int maxImageWidth = 200;
    private final int maxImageHeight = TbsListener.ErrorCode.COPY_INSTALL_SUCCESS;

    /* loaded from: classes9.dex */
    public interface OnItemClickListener {
        void onItemClick(int i, View view);
    }

    public PicturePhotoGalleryAdapter(Context context, List<CutInfo> list) {
        this.mInflater = LayoutInflater.from(context);
        this.context = context;
        this.list = list;
    }

    public void setData(List<CutInfo> list) {
        this.list = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(this.mInflater.inflate(C8866R.C8872layout.ucrop_picture_gf_adapter_edit_list1, viewGroup, false));
    }

    public void onBindViewHolder(final ViewHolder viewHolder, int i) {
        CutInfo cutInfo = this.list.get(i);
        String path = cutInfo != null ? cutInfo.getPath() : "";
        int i2 = 0;
        if (cutInfo.isCut()) {
            viewHolder.iv_dot.setVisibility(0);
            viewHolder.iv_dot.setImageResource(C8866R.C8869drawable.ucrop_oval_true);
        } else {
            viewHolder.iv_dot.setVisibility(4);
        }
        if (MimeType.isHasVideo(cutInfo.getMimeType())) {
            viewHolder.mIvPhoto.setVisibility(8);
            viewHolder.mIvVideo.setVisibility(0);
            viewHolder.mIvVideo.setImageResource(C8866R.C8869drawable.ucrop_ic_default_video);
            return;
        }
        viewHolder.mIvPhoto.setVisibility(0);
        viewHolder.mIvVideo.setVisibility(8);
        Uri parse = (SdkUtils.isQ() || MimeType.isHttp(path)) ? Uri.parse(path) : Uri.fromFile(new File(path));
        TextView textView = viewHolder.tvGif;
        if (!MimeType.isGif(cutInfo.getMimeType())) {
            i2 = 8;
        }
        textView.setVisibility(i2);
        BitmapLoadUtils.decodeBitmapInBackground(this.context, parse, cutInfo.getHttpOutUri(), 200, TbsListener.ErrorCode.COPY_INSTALL_SUCCESS, new BitmapLoadCallback() { // from class: com.yalantis1.ucrop1.PicturePhotoGalleryAdapter.1
            @Override // com.yalantis1.ucrop1.callback.BitmapLoadCallback
            public void onBitmapLoaded(@NonNull Bitmap bitmap, @NonNull ExifInfo exifInfo, @NonNull String str, @Nullable String str2) {
                ImageView imageView = viewHolder.mIvPhoto;
                if (imageView != null && bitmap != null) {
                    imageView.setImageBitmap(bitmap);
                }
            }

            @Override // com.yalantis1.ucrop1.callback.BitmapLoadCallback
            public void onFailure(@NonNull Exception exc) {
                ImageView imageView = viewHolder.mIvPhoto;
                if (imageView != null) {
                    imageView.setImageResource(C8866R.C8868color.ucrop_color_ba3);
                }
            }
        });
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.yalantis1.ucrop1.PicturePhotoGalleryAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (PicturePhotoGalleryAdapter.this.listener != null) {
                    PicturePhotoGalleryAdapter.this.listener.onItemClick(viewHolder.getAdapterPosition(), view);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<CutInfo> list = this.list;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* loaded from: classes9.dex */
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView iv_dot;
        ImageView mIvPhoto;
        ImageView mIvVideo;
        TextView tvGif;

        public ViewHolder(View view) {
            super(view);
            this.mIvPhoto = (ImageView) view.findViewById(C8866R.C8870id.iv_photo);
            this.mIvVideo = (ImageView) view.findViewById(C8866R.C8870id.iv_video);
            this.iv_dot = (ImageView) view.findViewById(C8866R.C8870id.iv_dot);
            this.tvGif = (TextView) view.findViewById(C8866R.C8870id.tv_gif);
        }
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.listener = onItemClickListener;
    }
}
