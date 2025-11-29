package com.cgfay.scan.adapter;

import android.content.Context;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.cgfay.scan.R;
import com.cgfay.scan.engine.MediaScanParam;
import com.cgfay.scan.model.MediaItem;
import com.cgfay.scan.widget.MediaItemLayout.ItemBindInfo;
import com.cgfay.scan.widget.MediaItemLayout.OnMediaItemClickListener;

public class MediaScanAdapter extends RecyclerCursorAdapter<ViewHolder> implements OnMediaItemClickListener {
    private static final int TYPE_CAPTURE = 1;
    private static final int TYPE_MEDIA = 2;
    private MediaScanAdapter$OnCaptureClickListener mCaptureClickListener;
    private MediaScanAdapter$OnMediaItemSelectedListener mMediaItemClickListener;
    private MediaScanParam mMediaScanParam = MediaScanParam.getInstance();
    private final Drawable mPlaceholder;
    private RecyclerView mRecyclerView;
    private int mThumbnailResize;

    public MediaScanAdapter(Context context, RecyclerView recyclerView) {
        super(null);
        this.mPlaceholder = ContextCompat.getDrawable(context, R.drawable.ic_media_thumbnail_placeholder);
        this.mRecyclerView = recyclerView;
    }

    @NonNull
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i != 1) {
            return i == 2 ? new MediaScanAdapter$ThumbnailViewHolder(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_media_view, viewGroup, false)) : null;
        } else {
            i = new MediaScanAdapter$CaptureViewHolder(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_capture_view, viewGroup, false));
            i.itemView.setOnClickListener(new MediaScanAdapter$1(this));
            return i;
        }
    }

    protected void onBindViewHolder(ViewHolder viewHolder, Cursor cursor) {
        if (!(viewHolder instanceof MediaScanAdapter$CaptureViewHolder)) {
            if (viewHolder instanceof MediaScanAdapter$ThumbnailViewHolder) {
                MediaScanAdapter$ThumbnailViewHolder mediaScanAdapter$ThumbnailViewHolder = (MediaScanAdapter$ThumbnailViewHolder) viewHolder;
                cursor = MediaItem.valueOf(cursor);
                MediaScanAdapter$ThumbnailViewHolder.access$100(mediaScanAdapter$ThumbnailViewHolder).setItemBindInfo(new ItemBindInfo(getThumbnailReSize(MediaScanAdapter$ThumbnailViewHolder.access$100(mediaScanAdapter$ThumbnailViewHolder).getContext()), this.mPlaceholder, viewHolder));
                MediaScanAdapter$ThumbnailViewHolder.access$100(mediaScanAdapter$ThumbnailViewHolder).setMediaItem(cursor);
                MediaScanAdapter$ThumbnailViewHolder.access$100(mediaScanAdapter$ThumbnailViewHolder).addOnMediaItemClickListener(this);
            }
        }
    }

    protected int getItemViewType(int i, Cursor cursor) {
        return MediaItem.valueOf(cursor).isCapture() != 0 ? 1 : 2;
    }

    public void onMediaItemClicked(ImageView imageView, MediaItem mediaItem, ViewHolder viewHolder, boolean z) {
        if (z) {
            z = this.mMediaItemClickListener;
            if (z) {
                z.onMediaItemPreview(null, mediaItem, viewHolder.getAdapterPosition());
                return;
            }
            return;
        }
        z = this.mMediaItemClickListener;
        if (z) {
            z.onMediaItemSelected(null, mediaItem, viewHolder.getAdapterPosition());
        }
    }

    private int getThumbnailReSize(Context context) {
        if (this.mThumbnailResize == 0) {
            int spanCount = ((GridLayoutManager) this.mRecyclerView.getLayoutManager()).getSpanCount();
            this.mThumbnailResize = (context.getResources().getDisplayMetrics().widthPixels - (context.getResources().getDimensionPixelSize(R.dimen.media_item_spacing) * (spanCount - 1))) / spanCount;
            this.mThumbnailResize = (int) (((float) this.mThumbnailResize) * this.mMediaScanParam.thumbnailScale);
        }
        return this.mThumbnailResize;
    }

    public void addCaptureClickListener(MediaScanAdapter$OnCaptureClickListener mediaScanAdapter$OnCaptureClickListener) {
        this.mCaptureClickListener = mediaScanAdapter$OnCaptureClickListener;
    }

    public void addOnMediaSelectedListener(MediaScanAdapter$OnMediaItemSelectedListener mediaScanAdapter$OnMediaItemSelectedListener) {
        this.mMediaItemClickListener = mediaScanAdapter$OnMediaItemSelectedListener;
    }
}
