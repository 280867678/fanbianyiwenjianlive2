package com.luck.picture.lib.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.engine.ImageEngine;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;
import java.util.List;

public class PictureWeChatPreviewGalleryAdapter extends Adapter<ViewHolder> {
    private PictureSelectionConfig config;
    private List<LocalMedia> list;
    private PictureWeChatPreviewGalleryAdapter$OnItemClickListener listener;

    class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        ImageView ivImage;
        ImageView ivPlay;
        View viewBorder;

        public ViewHolder(View view) {
            super(view);
            this.ivImage = (ImageView) view.findViewById(R.id.ivImage);
            this.ivPlay = (ImageView) view.findViewById(R.id.ivPlay);
            this.viewBorder = view.findViewById(R.id.viewBorder);
        }
    }

    public PictureWeChatPreviewGalleryAdapter(PictureSelectionConfig pictureSelectionConfig) {
        this.config = pictureSelectionConfig;
    }

    public void setNewData(List<LocalMedia> list) {
        if (list == null) {
            list = new ArrayList();
        }
        this.list = list;
        notifyDataSetChanged();
    }

    public void addSingleMediaToData(LocalMedia localMedia) {
        List list = this.list;
        if (list != null) {
            list.clear();
            this.list.add(localMedia);
            notifyDataSetChanged();
        }
    }

    public void removeMediaToData(LocalMedia localMedia) {
        List list = this.list;
        if (list != null && list.size() > 0) {
            this.list.remove(localMedia);
            notifyDataSetChanged();
        }
    }

    public boolean isDataEmpty() {
        List list = this.list;
        if (list != null) {
            if (list.size() != 0) {
                return false;
            }
        }
        return true;
    }

    @NonNull
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.picture_wechat_preview_gallery, viewGroup, false));
    }

    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {
        LocalMedia item = getItem(i);
        if (item != null) {
            int i2 = 0;
            viewHolder.viewBorder.setVisibility(item.isChecked() ? 0 : 8);
            if (this.config != null) {
                ImageEngine imageEngine = PictureSelectionConfig.imageEngine;
                if (imageEngine != null) {
                    imageEngine.loadImage(viewHolder.itemView.getContext(), item.getPath(), viewHolder.ivImage);
                }
            }
            ImageView imageView = viewHolder.ivPlay;
            if (!PictureMimeType.isHasVideo(item.getMimeType())) {
                i2 = 8;
            }
            imageView.setVisibility(i2);
            viewHolder.itemView.setOnClickListener(new -$$Lambda$PictureWeChatPreviewGalleryAdapter$uprdlng3hwajRAxw4QP2P0y22dg(this, viewHolder, i));
        }
    }

    public /* synthetic */ void lambda$onBindViewHolder$0$PictureWeChatPreviewGalleryAdapter(ViewHolder viewHolder, int i, View view) {
        if (this.listener != null && viewHolder.getAdapterPosition() >= 0) {
            this.listener.onItemClick(viewHolder.getAdapterPosition(), getItem(i), view);
        }
    }

    public LocalMedia getItem(int i) {
        List list = this.list;
        return (list == null || list.size() <= 0) ? 0 : (LocalMedia) this.list.get(i);
    }

    public void setItemClickListener(PictureWeChatPreviewGalleryAdapter$OnItemClickListener pictureWeChatPreviewGalleryAdapter$OnItemClickListener) {
        this.listener = pictureWeChatPreviewGalleryAdapter$OnItemClickListener;
    }

    public int getItemCount() {
        List list = this.list;
        return list != null ? list.size() : 0;
    }
}
