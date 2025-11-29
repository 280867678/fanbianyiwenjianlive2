package com.zhihu.matisse.internal.p453ui.adapter;

import android.database.Cursor;
import android.support.p036v7.widget.RecyclerView;
import android.support.p036v7.widget.RecyclerView.AbstractC0681x;

/* renamed from: com.zhihu.matisse.internal.ui.adapter.RecyclerViewCursorAdapter */
/* loaded from: classes2.dex */
public abstract class RecyclerViewCursorAdapter<VH extends RecyclerView.AbstractC0681x> extends RecyclerView.AbstractC0647a<VH> {
    private Cursor mCursor;
    private int mRowIDColumn;

    protected abstract int getItemViewType(int i, Cursor cursor);

    protected abstract void onBindViewHolder(VH vh, Cursor cursor);

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecyclerViewCursorAdapter(Cursor cursor) {
        setHasStableIds(true);
        swapCursor(cursor);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(VH vh, int i) {
        if (!isDataValid(this.mCursor)) {
            throw new IllegalStateException("Cannot bind view holder when cursor is in invalid state.");
        } else if (this.mCursor.moveToPosition(i)) {
            onBindViewHolder((RecyclerViewCursorAdapter<VH>) vh, this.mCursor);
        } else {
            throw new IllegalStateException("Could not move cursor to position " + i + " when trying to bind view holder");
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemViewType(int i) {
        if (this.mCursor.moveToPosition(i)) {
            return getItemViewType(i, this.mCursor);
        }
        throw new IllegalStateException("Could not move cursor to position " + i + " when trying to get item view type.");
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        if (isDataValid(this.mCursor)) {
            return this.mCursor.getCount();
        }
        return 0;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public long getItemId(int i) {
        if (!isDataValid(this.mCursor)) {
            throw new IllegalStateException("Cannot lookup item id when cursor is in invalid state.");
        } else if (this.mCursor.moveToPosition(i)) {
            return this.mCursor.getLong(this.mRowIDColumn);
        } else {
            throw new IllegalStateException("Could not move cursor to position " + i + " when trying to get an item id");
        }
    }

    public void swapCursor(Cursor cursor) {
        if (cursor != this.mCursor) {
            if (cursor != null) {
                this.mCursor = cursor;
                this.mRowIDColumn = this.mCursor.getColumnIndexOrThrow("_id");
                notifyDataSetChanged();
                return;
            }
            notifyItemRangeRemoved(0, getItemCount());
            this.mCursor = null;
            this.mRowIDColumn = -1;
        }
    }

    public Cursor getCursor() {
        return this.mCursor;
    }

    private boolean isDataValid(Cursor cursor) {
        return cursor != null && !cursor.isClosed();
    }
}
