package com.cgfay.scan.adapter;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.amazonaws.mobileconnectors.p024s3.transferutility.TransferTable;

/* loaded from: classes7.dex */
public abstract class RecyclerCursorAdapter<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    private int mColumnID;
    private Cursor mCursor;

    protected abstract int getItemViewType(int i, Cursor cursor);

    protected abstract void onBindViewHolder(VH vh, Cursor cursor);

    public RecyclerCursorAdapter(Cursor cursor) {
        setHasStableIds(true);
        setCursor(cursor);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull VH vh, int i) {
        if (!isCursorValid(this.mCursor)) {
            throw new IllegalStateException("Failed to bind view holder when cursor is invalid!");
        } else if (this.mCursor.moveToPosition(i)) {
            onBindViewHolder((RecyclerCursorAdapter<VH>) vh, this.mCursor);
        } else {
            throw new IllegalStateException("Failed to move cursor to position " + i + " when trying to bind view holder!");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.mCursor.moveToPosition(i)) {
            return getItemViewType(i, this.mCursor);
        }
        throw new IllegalStateException("Failed to move cursor to position " + i + " when trying to get item view type");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (isCursorValid(this.mCursor)) {
            return this.mCursor.getCount();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        if (!isCursorValid(this.mCursor)) {
            throw new IllegalStateException("Failed to lookup item id when cursor is invalid!");
        } else if (this.mCursor.moveToPosition(i)) {
            return this.mCursor.getLong(this.mColumnID);
        } else {
            throw new IllegalStateException("Failed to move cursor to position " + i + " when trying to get an item id");
        }
    }

    public void setCursor(Cursor cursor) {
        if (cursor != this.mCursor) {
            if (cursor != null) {
                this.mCursor = cursor;
                this.mColumnID = this.mCursor.getColumnIndexOrThrow(TransferTable.COLUMN_ID);
                notifyDataSetChanged();
                return;
            }
            notifyItemRangeChanged(0, getItemCount());
            this.mCursor = null;
            this.mColumnID = -1;
        }
    }

    public Cursor getCursor() {
        return this.mCursor;
    }

    private boolean isCursorValid(Cursor cursor) {
        return cursor != null && !cursor.isClosed();
    }
}
