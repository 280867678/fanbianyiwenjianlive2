package com.gen.mh.webapp_extensions.matisse.internal.ui.adapter;

import android.content.Context;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.matisse.internal.entity.IncapableCause;
import com.gen.mh.webapp_extensions.matisse.internal.entity.Item;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.mh.webapp_extensions.matisse.internal.model.SelectedItemCollection;
import com.gen.mh.webapp_extensions.matisse.internal.ui.widget.CheckView;
import com.gen.mh.webapp_extensions.matisse.internal.ui.widget.MediaGrid;
import com.gen.mh.webapp_extensions.matisse.internal.ui.widget.MediaGrid$OnMediaGridClickListener;
import com.gen.mh.webapp_extensions.matisse.internal.ui.widget.MediaGrid$PreBindInfo;
import com.gen.mh.webapp_extensions.views.camera.smartCamera.CameraView;

public class AlbumMediaAdapter extends RecyclerViewCursorAdapter<ViewHolder> implements MediaGrid$OnMediaGridClickListener {
    private static final int VIEW_TYPE_CAPTURE = 1;
    private static final int VIEW_TYPE_MEDIA = 2;
    CameraView cameraView;
    boolean isStart = false;
    private AlbumMediaAdapter$CheckStateListener mCheckStateListener;
    private int mImageResize;
    private AlbumMediaAdapter$OnMediaClickListener mOnMediaClickListener;
    private final Drawable mPlaceholder;
    private RecyclerView mRecyclerView;
    private final SelectedItemCollection mSelectedCollection;
    private SelectionSpec mSelectionSpec = SelectionSpec.getInstance();

    private static class CaptureViewHolder extends ViewHolder {
        private CameraView cameraView;
        private ImageView mHint;

        CaptureViewHolder(View view) {
            super(view);
            this.cameraView = (CameraView) view.findViewById(R.id.camera);
            this.mHint = (ImageView) view.findViewById(R.id.hint);
        }
    }

    private static class MediaViewHolder extends ViewHolder {
        private MediaGrid mMediaGrid;

        MediaViewHolder(View view) {
            super(view);
            this.mMediaGrid = (MediaGrid) view;
        }
    }

    public AlbumMediaAdapter(Context context, SelectedItemCollection selectedItemCollection, RecyclerView recyclerView) {
        super(null);
        this.mSelectedCollection = selectedItemCollection;
        context = context.getTheme().obtainStyledAttributes(new int[]{R.attr.sdk_item_placeholder});
        this.mPlaceholder = context.getDrawable(0);
        context.recycle();
        this.mRecyclerView = recyclerView;
    }

    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            return i == 2 ? new MediaViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.web_sdk_media_grid_item, viewGroup, false)) : null;
        } else {
            i = new CaptureViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.web_sdk_photo_capture_item, viewGroup, false));
            this.cameraView = i.cameraView;
            this.cameraView.start();
            i.itemView.setOnClickListener(new AlbumMediaAdapter$1(this));
            return i;
        }
    }

    public void start() {
        try {
            if (this.cameraView != null && !this.isStart) {
                this.cameraView.start();
                this.isStart = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stop() {
        try {
            if (this.cameraView != null && this.isStart) {
                this.cameraView.stop();
                this.isStart = false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void onBindViewHolder(ViewHolder viewHolder, Cursor cursor) {
        if (!(viewHolder instanceof CaptureViewHolder)) {
            if (viewHolder instanceof MediaViewHolder) {
                MediaViewHolder mediaViewHolder = (MediaViewHolder) viewHolder;
                cursor = Item.valueOf(cursor);
                mediaViewHolder.mMediaGrid.preBindMedia(new MediaGrid$PreBindInfo(getImageResize(mediaViewHolder.mMediaGrid.getContext()), this.mPlaceholder, this.mSelectionSpec.countable, viewHolder));
                mediaViewHolder.mMediaGrid.bindMedia(cursor);
                mediaViewHolder.mMediaGrid.setOnMediaGridClickListener(this);
                setCheckStatus(cursor, mediaViewHolder.mMediaGrid);
            }
        }
    }

    private void setCheckStatus(Item item, MediaGrid mediaGrid) {
        if (this.mSelectionSpec.countable) {
            item = this.mSelectedCollection.checkedNumOf(item);
            if (item > null) {
                mediaGrid.setCheckEnabled(true);
                mediaGrid.setCheckedNum(item);
            } else if (this.mSelectedCollection.maxSelectableReached()) {
                mediaGrid.setCheckEnabled(false);
                mediaGrid.setCheckedNum(Integer.MIN_VALUE);
            } else {
                mediaGrid.setCheckEnabled(true);
                mediaGrid.setCheckedNum(item);
            }
        } else if (this.mSelectedCollection.isSelected(item) != null) {
            mediaGrid.setCheckEnabled(true);
            mediaGrid.setChecked(true);
        } else if (this.mSelectedCollection.maxSelectableReached() != null) {
            mediaGrid.setCheckEnabled(false);
            mediaGrid.setChecked(false);
        } else {
            mediaGrid.setCheckEnabled(true);
            mediaGrid.setChecked(false);
        }
    }

    public void onThumbnailClicked(ImageView imageView, Item item, ViewHolder viewHolder) {
        imageView = this.mOnMediaClickListener;
        if (imageView != null) {
            imageView.onMediaClick(null, item, viewHolder.getAdapterPosition());
        }
    }

    public void onCheckViewClicked(CheckView checkView, Item item, ViewHolder viewHolder) {
        if (this.mSelectionSpec.countable != null) {
            if (this.mSelectedCollection.checkedNumOf(item) != Integer.MIN_VALUE) {
                this.mSelectedCollection.remove(item);
                notifyCheckStateChanged();
            } else if (assertAddSelection(viewHolder.itemView.getContext(), item) != null) {
                this.mSelectedCollection.add(item);
                notifyCheckStateChanged();
            }
        } else if (this.mSelectedCollection.isSelected(item) != null) {
            this.mSelectedCollection.remove(item);
            notifyCheckStateChanged();
        } else if (assertAddSelection(viewHolder.itemView.getContext(), item) != null) {
            this.mSelectedCollection.add(item);
            notifyCheckStateChanged();
        }
    }

    private void notifyCheckStateChanged() {
        notifyDataSetChanged();
        AlbumMediaAdapter$CheckStateListener albumMediaAdapter$CheckStateListener = this.mCheckStateListener;
        if (albumMediaAdapter$CheckStateListener != null) {
            albumMediaAdapter$CheckStateListener.onUpdate();
        }
    }

    public int getItemViewType(int i, Cursor cursor) {
        return Item.valueOf(cursor).isCapture() != 0 ? 1 : 2;
    }

    private boolean assertAddSelection(Context context, Item item) {
        item = this.mSelectedCollection.isAcceptable(item);
        IncapableCause.handleCause(context, item);
        return item == null ? true : null;
    }

    public void registerCheckStateListener(AlbumMediaAdapter$CheckStateListener albumMediaAdapter$CheckStateListener) {
        this.mCheckStateListener = albumMediaAdapter$CheckStateListener;
    }

    public void unregisterCheckStateListener() {
        this.mCheckStateListener = null;
    }

    public void registerOnMediaClickListener(AlbumMediaAdapter$OnMediaClickListener albumMediaAdapter$OnMediaClickListener) {
        this.mOnMediaClickListener = albumMediaAdapter$OnMediaClickListener;
    }

    public void unregisterOnMediaClickListener() {
        this.mOnMediaClickListener = null;
    }

    public void refreshSelection() {
        GridLayoutManager gridLayoutManager = (GridLayoutManager) this.mRecyclerView.getLayoutManager();
        int findFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition();
        if (findFirstVisibleItemPosition == -1) {
            return;
        }
        if (findLastVisibleItemPosition != -1) {
            Cursor cursor = getCursor();
            int i = findFirstVisibleItemPosition;
            while (i <= findLastVisibleItemPosition) {
                ViewHolder findViewHolderForAdapterPosition = this.mRecyclerView.findViewHolderForAdapterPosition(findFirstVisibleItemPosition);
                if ((findViewHolderForAdapterPosition instanceof MediaViewHolder) && cursor.moveToPosition(i)) {
                    setCheckStatus(Item.valueOf(cursor), ((MediaViewHolder) findViewHolderForAdapterPosition).mMediaGrid);
                }
                i++;
            }
        }
    }

    private int getImageResize(Context context) {
        if (this.mImageResize == 0) {
            int spanCount = ((GridLayoutManager) this.mRecyclerView.getLayoutManager()).getSpanCount();
            this.mImageResize = (context.getResources().getDisplayMetrics().widthPixels - (context.getResources().getDimensionPixelSize(R.dimen.media_grid_spacing) * (spanCount - 1))) / spanCount;
            this.mImageResize = (int) (((float) this.mImageResize) * this.mSelectionSpec.thumbnailScale);
        }
        return this.mImageResize;
    }
}
