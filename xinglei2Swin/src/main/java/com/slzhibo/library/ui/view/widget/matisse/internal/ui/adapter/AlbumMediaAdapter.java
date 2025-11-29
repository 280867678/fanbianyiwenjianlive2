package com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter;

import android.content.Context;
import android.database.Cursor;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable.ConstantState;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.matisse.MimeType;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.IncapableCause;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;
import com.slzhibo.library.ui.view.widget.matisse.internal.model.SelectedItemCollection;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.CheckView;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.MediaGrid;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.MediaGrid.OnMediaGridClickListener;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.MediaGrid.PreBindInfo;

public class AlbumMediaAdapter extends RecyclerViewCursorAdapter<ViewHolder> implements OnMediaGridClickListener {
    private static final int VIEW_TYPE_CAPTURE = 1;
    private static final int VIEW_TYPE_MEDIA = 2;
    private CheckStateListener mCheckStateListener;
    private int mImageResize;
    private OnMediaClickListener mOnMediaClickListener;
    private final Drawable mPlaceholder;
    private RecyclerView mRecyclerView;
    private final SelectedItemCollection mSelectedCollection;
    private SelectionSpec mSelectionSpec = SelectionSpec.getInstance();

    public interface CheckStateListener {
        void onUpdate();
    }

    public interface OnMediaClickListener {
        void onMediaClick(Album album, Item item, int i);
    }

    private static class CaptureViewHolder extends ViewHolder {
        private TextView mHint;

        CaptureViewHolder(View view) {
            super(view);
            this.mHint = (TextView) view.findViewById(R.id.hint);
        }
    }

    private static class MediaViewHolder extends ViewHolder {
        private MediaGrid mMediaGrid;

        MediaViewHolder(View view) {
            super(view);
            this.mMediaGrid = (MediaGrid) view;
        }
    }

    public interface OnPhotoCapture {
        void capture();
    }

    public AlbumMediaAdapter(Context context, SelectedItemCollection selectedItemCollection, RecyclerView recyclerView) {
        super(null);
        this.mSelectedCollection = selectedItemCollection;
        context = context.getTheme().obtainStyledAttributes(new int[]{R.attr.fq_item_placeholder});
        this.mPlaceholder = context.getDrawable(0);
        context.recycle();
        this.mRecyclerView = recyclerView;
    }

    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            return i == 2 ? new MediaViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.fq_matisse_media_grid_item, viewGroup, false)) : null;
        } else {
            i = new CaptureViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.fq_matisse_photo_capture_item, viewGroup, false));
            i.itemView.setOnClickListener(new OnClickListener() {
                public void onClick(View view) {
                    if (view.getContext() instanceof OnPhotoCapture) {
                        ((OnPhotoCapture) view.getContext()).capture();
                    }
                }
            });
            return i;
        }
    }

    protected void onBindViewHolder(ViewHolder viewHolder, Cursor cursor) {
        if (viewHolder instanceof CaptureViewHolder) {
            CaptureViewHolder captureViewHolder = (CaptureViewHolder) viewHolder;
            Drawable[] compoundDrawables = captureViewHolder.mHint.getCompoundDrawables();
            viewHolder = viewHolder.itemView.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.fq_capture_textColor});
            int color = viewHolder.getColor(0, 0);
            viewHolder.recycle();
            for (viewHolder = null; viewHolder < compoundDrawables.length; viewHolder++) {
                Drawable drawable = compoundDrawables[viewHolder];
                if (drawable != null) {
                    ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        Drawable mutate = constantState.newDrawable().mutate();
                        mutate.setColorFilter(color, Mode.SRC_IN);
                        mutate.setBounds(drawable.getBounds());
                        compoundDrawables[viewHolder] = mutate;
                    }
                }
            }
            captureViewHolder.mHint.setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
        } else if (viewHolder instanceof MediaViewHolder) {
            MediaViewHolder mediaViewHolder = (MediaViewHolder) viewHolder;
            cursor = Item.valueOf(cursor);
            mediaViewHolder.mMediaGrid.preBindMedia(new PreBindInfo(getImageResize(mediaViewHolder.mMediaGrid.getContext()), this.mPlaceholder, this.mSelectionSpec.countable, viewHolder));
            mediaViewHolder.mMediaGrid.bindMedia(cursor);
            mediaViewHolder.mMediaGrid.setOnMediaGridClickListener(this);
            setCheckStatus(cursor, mediaViewHolder.mMediaGrid);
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

    private static boolean isSelectableType(Context context, Item item) {
        if (context == null) {
            return false;
        }
        context = context.getContentResolver();
        for (MimeType checkType : SelectionSpec.getInstance().mimeTypeSet) {
            if (checkType.checkType(context, item.getContentUri())) {
                return true;
            }
        }
        return false;
    }

    public void onThumbnailClicked(ImageView imageView, Item item, ViewHolder viewHolder) {
        if (isSelectableType(viewHolder.itemView.getContext(), item) != null) {
            imageView = this.mOnMediaClickListener;
            if (imageView != null) {
                imageView.onMediaClick(null, item, viewHolder.getAdapterPosition());
                return;
            }
            return;
        }
        Toast.makeText(viewHolder.itemView.getContext(), "不支持该文件格式", null).show();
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
        CheckStateListener checkStateListener = this.mCheckStateListener;
        if (checkStateListener != null) {
            checkStateListener.onUpdate();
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

    public void registerCheckStateListener(CheckStateListener checkStateListener) {
        this.mCheckStateListener = checkStateListener;
    }

    public void unregisterCheckStateListener() {
        this.mCheckStateListener = null;
    }

    public void registerOnMediaClickListener(OnMediaClickListener onMediaClickListener) {
        this.mOnMediaClickListener = onMediaClickListener;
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
            this.mImageResize = (context.getResources().getDisplayMetrics().widthPixels - (context.getResources().getDimensionPixelSize(R.dimen.fq_matisse_media_grid_spacing) * (spanCount - 1))) / spanCount;
            this.mImageResize = (int) (((float) this.mImageResize) * this.mSelectionSpec.thumbnailScale);
        }
        return this.mImageResize;
    }
}
