package com.yalantis1.ucrop1;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import com.yalantis.ucrop1.R;
import com.yalantis1.ucrop1.callback.BitmapLoadCallback;
import com.yalantis1.ucrop1.model.CutInfo;
import com.yalantis1.ucrop1.model.ExifInfo;
import com.yalantis1.ucrop1.util.BitmapLoadUtils;
import com.yalantis1.ucrop1.util.MimeType;
import com.yalantis1.ucrop1.util.SdkUtils;
import java.io.File;
import java.util.List;

public class PicturePhotoGalleryAdapter extends Adapter<ViewHolder> {
    private Context context;
    private List<CutInfo> list;
    private OnItemClickListener listener;
    private LayoutInflater mInflater;
    private final int maxImageHeight = ErrorCode.COPY_INSTALL_SUCCESS;
    private final int maxImageWidth = 200;

    public interface OnItemClickListener {
        void onItemClick(int i, View view);
    }

    public static class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        ImageView iv_dot;
        ImageView mIvPhoto;
        ImageView mIvVideo;
        TextView tvGif;

        public ViewHolder(View view) {
            super(view);
            this.mIvPhoto = (ImageView) view.findViewById(R.id.iv_photo);
            this.mIvVideo = (ImageView) view.findViewById(R.id.iv_video);
            this.iv_dot = (ImageView) view.findViewById(R.id.iv_dot);
            this.tvGif = (TextView) view.findViewById(R.id.tv_gif);
        }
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

    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(this.mInflater.inflate(R.layout.ucrop_picture_gf_adapter_edit_list1, viewGroup, false));
    }

    public void onBindViewHolder(final ViewHolder viewHolder, int i) {
        CutInfo cutInfo = (CutInfo) this.list.get(i);
        String path = cutInfo != null ? cutInfo.getPath() : "";
        int i2 = 0;
        if (cutInfo.isCut()) {
            viewHolder.iv_dot.setVisibility(0);
            viewHolder.iv_dot.setImageResource(R.drawable.ucrop_oval_true);
        } else {
            viewHolder.iv_dot.setVisibility(4);
        }
        if (MimeType.isHasVideo(cutInfo.getMimeType())) {
            viewHolder.mIvPhoto.setVisibility(8);
            viewHolder.mIvVideo.setVisibility(0);
            viewHolder.mIvVideo.setImageResource(R.drawable.ucrop_ic_default_video);
            return;
        }
        Uri fromFile;
        Uri uri;
        TextView textView;
        viewHolder.mIvPhoto.setVisibility(0);
        viewHolder.mIvVideo.setVisibility(8);
        if (!SdkUtils.isQ()) {
            if (!MimeType.isHttp(path)) {
                fromFile = Uri.fromFile(new File(path));
                uri = fromFile;
                textView = viewHolder.tvGif;
                if (MimeType.isGif(cutInfo.getMimeType())) {
                    i2 = 8;
                }
                textView.setVisibility(i2);
                BitmapLoadUtils.decodeBitmapInBackground(this.context, uri, cutInfo.getHttpOutUri(), 200, ErrorCode.COPY_INSTALL_SUCCESS, new BitmapLoadCallback() {
                    public void onBitmapLoaded(@NonNull Bitmap bitmap, @NonNull ExifInfo exifInfo, @NonNull String str, @Nullable String str2) {
                        exifInfo = viewHolder.mIvPhoto;
                        if (exifInfo != null && bitmap != null) {
                            exifInfo.setImageBitmap(bitmap);
                        }
                    }

                    public void onFailure(@NonNull Exception exception) {
                        exception = viewHolder.mIvPhoto;
                        if (exception != null) {
                            exception.setImageResource(R.color.ucrop_color_ba3);
                        }
                    }
                });
                viewHolder.itemView.setOnClickListener(new OnClickListener() {
                    public void onClick(View view) {
                        if (PicturePhotoGalleryAdapter.this.listener != null) {
                            PicturePhotoGalleryAdapter.this.listener.onItemClick(viewHolder.getAdapterPosition(), view);
                        }
                    }
                });
            }
        }
        fromFile = Uri.parse(path);
        uri = fromFile;
        textView = viewHolder.tvGif;
        if (MimeType.isGif(cutInfo.getMimeType())) {
            i2 = 8;
        }
        textView.setVisibility(i2);
        BitmapLoadUtils.decodeBitmapInBackground(this.context, uri, cutInfo.getHttpOutUri(), 200, ErrorCode.COPY_INSTALL_SUCCESS, /* anonymous class already generated */);
        viewHolder.itemView.setOnClickListener(/* anonymous class already generated */);
    }

    public int getItemCount() {
        List list = this.list;
        return list != null ? list.size() : 0;
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.listener = onItemClickListener;
    }
}
