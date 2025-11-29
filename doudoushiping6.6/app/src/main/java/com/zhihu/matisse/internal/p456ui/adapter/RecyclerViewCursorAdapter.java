package com.zhihu.matisse.internal.p456ui.adapter;

import android.database.Cursor;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.RecyclerView.ViewHolder;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;

/* renamed from: com.zhihu.matisse.internal.ui.adapter.RecyclerViewCursorAdapter */
/* loaded from: classes5.dex */
public abstract class RecyclerViewCursorAdapter<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {

    /* renamed from: a */
    private Cursor f55360a;

    /* renamed from: b */
    private int f55361b;

    /* renamed from: a */
    protected abstract int mo18346a(int i, Cursor cursor);

    /* renamed from: a */
    protected abstract void mo18344a(VH vh, Cursor cursor);

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecyclerViewCursorAdapter(Cursor cursor) {
        setHasStableIds(true);
        m18345a(cursor);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(VH vh, int i) {
        if (!m18343b(this.f55360a)) {
            throw new IllegalStateException("Cannot bind view holder when cursor is in invalid state.");
        } else if (this.f55360a.moveToPosition(i)) {
            mo18344a((RecyclerViewCursorAdapter<VH>) vh, this.f55360a);
        } else {
            throw new IllegalStateException("Could not move cursor to position " + i + " when trying to bind view holder");
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.f55360a.moveToPosition(i)) {
            return mo18346a(i, this.f55360a);
        }
        throw new IllegalStateException("Could not move cursor to position " + i + " when trying to get item view type.");
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (m18343b(this.f55360a)) {
            return this.f55360a.getCount();
        }
        return 0;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        if (!m18343b(this.f55360a)) {
            throw new IllegalStateException("Cannot lookup item id when cursor is in invalid state.");
        } else if (this.f55360a.moveToPosition(i)) {
            return this.f55360a.getLong(this.f55361b);
        } else {
            throw new IllegalStateException("Could not move cursor to position " + i + " when trying to get an item id");
        }
    }

    /* renamed from: a */
    public void m18345a(Cursor cursor) {
        if (cursor != this.f55360a) {
            if (cursor != null) {
                this.f55360a = cursor;
                this.f55361b = this.f55360a.getColumnIndexOrThrow(TransferTable.f7658b);
                notifyDataSetChanged();
                return;
            }
            notifyItemRangeRemoved(0, getItemCount());
            this.f55360a = null;
            this.f55361b = -1;
        }
    }

    /* renamed from: d */
    public Cursor m18342d() {
        return this.f55360a;
    }

    /* renamed from: b */
    private boolean m18343b(Cursor cursor) {
        return cursor != null && !cursor.isClosed();
    }
}
