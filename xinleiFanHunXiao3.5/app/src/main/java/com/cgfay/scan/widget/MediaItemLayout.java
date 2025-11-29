package com.cgfay.scan.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.cgfay.scan.C1554R;
import com.cgfay.scan.engine.MediaScanParam;
import com.cgfay.scan.loader.MediaLoader;
import com.cgfay.scan.model.MediaItem;

/* loaded from: classes7.dex */
public class MediaItemLayout extends SquareFrameLayout implements View.OnClickListener {
    private ImageView mImagePreview;
    private ItemBindInfo mItemBindInfo;
    private OnMediaItemClickListener mListener;
    private MediaItem mMediaItem;
    private ImageView mThumbnail;
    private TextView mVideoDuration;
    private ImageView mVideoIndicator;

    /* loaded from: classes7.dex */
    public interface OnMediaItemClickListener {
        void onMediaItemClicked(ImageView imageView, MediaItem mediaItem, RecyclerView.ViewHolder viewHolder, boolean z);
    }

    public MediaItemLayout(Context context) {
        super(context);
        init(context);
    }

    public MediaItemLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    private void init(Context context) {
        LayoutInflater.from(context).inflate(C1554R.C1560layout.media_content_view, (ViewGroup) this, true);
        this.mThumbnail = (ImageView) findViewById(C1554R.C1558id.iv_thumbnail);
        this.mVideoIndicator = (ImageView) findViewById(C1554R.C1558id.video_indicator);
        this.mVideoDuration = (TextView) findViewById(C1554R.C1558id.video_duration);
        this.mImagePreview = (ImageView) findViewById(C1554R.C1558id.iv_preview);
        this.mThumbnail.setOnClickListener(this);
        this.mImagePreview.setOnClickListener(this);
        this.mImagePreview.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.mListener != null && view.getId() != C1554R.C1558id.iv_preview && view.getId() == C1554R.C1558id.iv_thumbnail) {
            this.mListener.onMediaItemClicked(this.mThumbnail, this.mMediaItem, this.mItemBindInfo.mViewHolder, false);
        }
    }

    private void setImage() {
        if (this.mMediaItem.isGif()) {
            MediaLoader mediaLoader = MediaScanParam.getInstance().mediaLoader;
            Context context = getContext();
            ItemBindInfo itemBindInfo = this.mItemBindInfo;
            mediaLoader.loadGifThumbnail(context, itemBindInfo.mResize, itemBindInfo.mPlaceholder, this.mThumbnail, this.mMediaItem.getContentUri());
            return;
        }
        MediaLoader mediaLoader2 = MediaScanParam.getInstance().mediaLoader;
        Context context2 = getContext();
        ItemBindInfo itemBindInfo2 = this.mItemBindInfo;
        mediaLoader2.loadThumbnail(context2, itemBindInfo2.mResize, itemBindInfo2.mPlaceholder, this.mThumbnail, this.mMediaItem.getContentUri());
    }

    private void calculateVideoDuration() {
        if (this.mMediaItem.isVideo()) {
            this.mVideoIndicator.setVisibility(0);
            this.mVideoDuration.setVisibility(0);
            this.mVideoDuration.setText(DateUtils.formatElapsedTime(this.mMediaItem.duration / 1000));
            return;
        }
        this.mVideoDuration.setVisibility(8);
        this.mVideoIndicator.setVisibility(8);
    }

    public void setItemBindInfo(ItemBindInfo itemBindInfo) {
        this.mItemBindInfo = itemBindInfo;
    }

    public void setMediaItem(MediaItem mediaItem) {
        this.mMediaItem = mediaItem;
        setImage();
        calculateVideoDuration();
    }

    public MediaItem getMediaItem() {
        return this.mMediaItem;
    }

    public void addOnMediaItemClickListener(OnMediaItemClickListener onMediaItemClickListener) {
        this.mListener = onMediaItemClickListener;
    }

    /* loaded from: classes7.dex */
    public static class ItemBindInfo {
        Drawable mPlaceholder;
        int mResize;
        RecyclerView.ViewHolder mViewHolder;

        public ItemBindInfo(int i, Drawable drawable, RecyclerView.ViewHolder viewHolder) {
            this.mResize = i;
            this.mPlaceholder = drawable;
            this.mViewHolder = viewHolder;
        }
    }
}
