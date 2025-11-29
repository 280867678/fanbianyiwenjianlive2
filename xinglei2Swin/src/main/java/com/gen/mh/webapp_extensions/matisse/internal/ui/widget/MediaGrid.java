package com.gen.mh.webapp_extensions.matisse.internal.ui.widget;

import android.content.Context;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.matisse.engine.ImageEngine;
import com.gen.mh.webapp_extensions.matisse.internal.entity.Item;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;

public class MediaGrid extends SquareFrameLayout implements OnClickListener {
    private CheckView mCheckView;
    private ImageView mGifTag;
    private MediaGrid$OnMediaGridClickListener mListener;
    private Item mMedia;
    private MediaGrid$PreBindInfo mPreBindInfo;
    private ImageView mThumbnail;
    private TextView mVideoDuration;

    public MediaGrid(Context context) {
        super(context);
        init(context);
    }

    public MediaGrid(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    private void init(Context context) {
        LayoutInflater.from(context).inflate(R.layout.web_sdk_media_grid_content, this, true);
        this.mThumbnail = (ImageView) findViewById(R.id.media_thumbnail);
        this.mCheckView = (CheckView) findViewById(R.id.check_view);
        this.mGifTag = (ImageView) findViewById(R.id.gif);
        this.mVideoDuration = (TextView) findViewById(R.id.video_duration);
        this.mThumbnail.setOnClickListener(this);
        this.mCheckView.setOnClickListener(this);
    }

    public void onClick(View view) {
        MediaGrid$OnMediaGridClickListener mediaGrid$OnMediaGridClickListener = this.mListener;
        if (mediaGrid$OnMediaGridClickListener != null) {
            View view2 = this.mThumbnail;
            if (view == view2) {
                mediaGrid$OnMediaGridClickListener.onThumbnailClicked(view2, this.mMedia, this.mPreBindInfo.mViewHolder);
                return;
            }
            view2 = this.mCheckView;
            if (view == view2) {
                mediaGrid$OnMediaGridClickListener.onCheckViewClicked(view2, this.mMedia, this.mPreBindInfo.mViewHolder);
            }
        }
    }

    public void preBindMedia(MediaGrid$PreBindInfo mediaGrid$PreBindInfo) {
        this.mPreBindInfo = mediaGrid$PreBindInfo;
    }

    public void bindMedia(Item item) {
        this.mMedia = item;
        setGifTag();
        initCheckView();
        setImage();
        setVideoDuration();
    }

    public Item getMedia() {
        return this.mMedia;
    }

    private void setGifTag() {
        this.mGifTag.setVisibility(this.mMedia.isGif() ? 0 : 8);
    }

    private void initCheckView() {
        this.mCheckView.setCountable(this.mPreBindInfo.mCheckViewCountable);
    }

    public void setCheckEnabled(boolean z) {
        this.mCheckView.setEnabled(z);
    }

    public void setCheckedNum(int i) {
        this.mCheckView.setCheckedNum(i);
    }

    public void setChecked(boolean z) {
        this.mCheckView.setChecked(z);
    }

    private void setImage() {
        if (this.mMedia.isGif()) {
            ImageEngine imageEngine = SelectionSpec.getInstance().imageEngine;
            Context context = getContext();
            MediaGrid$PreBindInfo mediaGrid$PreBindInfo = this.mPreBindInfo;
            imageEngine.loadGifThumbnail(context, mediaGrid$PreBindInfo.mResize, mediaGrid$PreBindInfo.mPlaceholder, this.mThumbnail, this.mMedia.getContentUri());
            return;
        }
        imageEngine = SelectionSpec.getInstance().imageEngine;
        context = getContext();
        mediaGrid$PreBindInfo = this.mPreBindInfo;
        imageEngine.loadThumbnail(context, mediaGrid$PreBindInfo.mResize, mediaGrid$PreBindInfo.mPlaceholder, this.mThumbnail, this.mMedia.getContentUri());
    }

    private void setVideoDuration() {
        if (this.mMedia.isVideo()) {
            this.mVideoDuration.setVisibility(0);
            this.mVideoDuration.setText(DateUtils.formatElapsedTime(this.mMedia.duration / 1000));
            return;
        }
        this.mVideoDuration.setVisibility(8);
    }

    public void setOnMediaGridClickListener(MediaGrid$OnMediaGridClickListener mediaGrid$OnMediaGridClickListener) {
        this.mListener = mediaGrid$OnMediaGridClickListener;
    }

    public void removeOnMediaGridClickListener() {
        this.mListener = null;
    }
}
