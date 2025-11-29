package com.cgfay.scan.adapter;

import android.content.Context;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cgfay.scan.C1554R;
import com.cgfay.scan.engine.MediaScanParam;
import com.cgfay.scan.model.AlbumItem;
import com.cgfay.scan.model.MediaItem;
import com.cgfay.scan.widget.MediaItemLayout;

/* loaded from: classes7.dex */
public class MediaScanAdapter extends RecyclerCursorAdapter<RecyclerView.ViewHolder> implements MediaItemLayout.OnMediaItemClickListener {
    private static final int TYPE_CAPTURE = 1;
    private static final int TYPE_MEDIA = 2;
    private OnCaptureClickListener mCaptureClickListener;
    private OnMediaItemSelectedListener mMediaItemClickListener;
    private MediaScanParam mMediaScanParam = MediaScanParam.getInstance();
    private final Drawable mPlaceholder;
    private RecyclerView mRecyclerView;
    private int mThumbnailResize;

    /* loaded from: classes7.dex */
    public interface OnCaptureClickListener {
        void onCapture();
    }

    /* loaded from: classes7.dex */
    public interface OnMediaItemSelectedListener {
        void onMediaItemPreview(AlbumItem albumItem, MediaItem mediaItem, int i);

        void onMediaItemSelected(AlbumItem albumItem, MediaItem mediaItem, int i);
    }

    public MediaScanAdapter(Context context, RecyclerView recyclerView) {
        super(null);
        this.mPlaceholder = ContextCompat.getDrawable(context, C1554R.C1557drawable.ic_media_thumbnail_placeholder);
        this.mRecyclerView = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i == 1) {
            CaptureViewHolder captureViewHolder = new CaptureViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C1554R.C1560layout.item_capture_view, viewGroup, false));
            captureViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.cgfay.scan.adapter.MediaScanAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (MediaScanAdapter.this.mCaptureClickListener != null) {
                        MediaScanAdapter.this.mCaptureClickListener.onCapture();
                    }
                }
            });
            return captureViewHolder;
        } else if (i == 2) {
            return new ThumbnailViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C1554R.C1560layout.item_media_view, viewGroup, false));
        } else {
            return null;
        }
    }

    @Override // com.cgfay.scan.adapter.RecyclerCursorAdapter
    protected void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Cursor cursor) {
        if (!(viewHolder instanceof CaptureViewHolder) && (viewHolder instanceof ThumbnailViewHolder)) {
            ThumbnailViewHolder thumbnailViewHolder = (ThumbnailViewHolder) viewHolder;
            MediaItem valueOf = MediaItem.valueOf(cursor);
            thumbnailViewHolder.mMediaItemLayout.setItemBindInfo(new MediaItemLayout.ItemBindInfo(getThumbnailReSize(thumbnailViewHolder.mMediaItemLayout.getContext()), this.mPlaceholder, viewHolder));
            thumbnailViewHolder.mMediaItemLayout.setMediaItem(valueOf);
            thumbnailViewHolder.mMediaItemLayout.addOnMediaItemClickListener(this);
        }
    }

    @Override // com.cgfay.scan.adapter.RecyclerCursorAdapter
    protected int getItemViewType(int i, Cursor cursor) {
        return MediaItem.valueOf(cursor).isCapture() ? 1 : 2;
    }

    @Override // com.cgfay.scan.widget.MediaItemLayout.OnMediaItemClickListener
    public void onMediaItemClicked(ImageView imageView, MediaItem mediaItem, RecyclerView.ViewHolder viewHolder, boolean z) {
        if (z) {
            OnMediaItemSelectedListener onMediaItemSelectedListener = this.mMediaItemClickListener;
            if (onMediaItemSelectedListener != null) {
                onMediaItemSelectedListener.onMediaItemPreview(null, mediaItem, viewHolder.getAdapterPosition());
                return;
            }
            return;
        }
        OnMediaItemSelectedListener onMediaItemSelectedListener2 = this.mMediaItemClickListener;
        if (onMediaItemSelectedListener2 != null) {
            onMediaItemSelectedListener2.onMediaItemSelected(null, mediaItem, viewHolder.getAdapterPosition());
        }
    }

    private int getThumbnailReSize(Context context) {
        if (this.mThumbnailResize == 0) {
            int spanCount = ((GridLayoutManager) this.mRecyclerView.getLayoutManager()).getSpanCount();
            this.mThumbnailResize = (context.getResources().getDisplayMetrics().widthPixels - (context.getResources().getDimensionPixelSize(C1554R.dimen.media_item_spacing) * (spanCount - 1))) / spanCount;
            this.mThumbnailResize = (int) (this.mThumbnailResize * this.mMediaScanParam.thumbnailScale);
        }
        return this.mThumbnailResize;
    }

    public void addCaptureClickListener(OnCaptureClickListener onCaptureClickListener) {
        this.mCaptureClickListener = onCaptureClickListener;
    }

    public void addOnMediaSelectedListener(OnMediaItemSelectedListener onMediaItemSelectedListener) {
        this.mMediaItemClickListener = onMediaItemSelectedListener;
    }

    /* loaded from: classes7.dex */
    class CaptureViewHolder extends RecyclerView.ViewHolder {
        private ImageView capture;

        public CaptureViewHolder(View view) {
            super(view);
            this.capture = (ImageView) view.findViewById(C1554R.C1558id.capture_view);
        }
    }

    /* loaded from: classes7.dex */
    class ThumbnailViewHolder extends RecyclerView.ViewHolder {
        private MediaItemLayout mMediaItemLayout;

        public ThumbnailViewHolder(View view) {
            super(view);
            this.mMediaItemLayout = (MediaItemLayout) view;
        }
    }
}
