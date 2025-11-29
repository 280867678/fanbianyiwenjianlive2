package com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.adapter;

import android.database.Cursor;
import android.support.p004v7.widget.RecyclerView;
import android.support.p004v7.widget.RecyclerView.ViewHolder;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.RecyclerViewCursorAdapter */
/* loaded from: classes2.dex */
public abstract class RecyclerViewCursorAdapter<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {

    /* renamed from: a */
    public Cursor f8941a;

    /* renamed from: b */
    public int f8942b;

    public RecyclerViewCursorAdapter(Cursor cursor) {
        setHasStableIds(true);
        m13738b(cursor);
    }

    /* renamed from: a */
    public abstract int mo13741a(int i, Cursor cursor);

    /* renamed from: a */
    public abstract void mo13739a(VH vh, Cursor cursor);

    /* renamed from: a */
    public final boolean m13740a(Cursor cursor) {
        return cursor != null && !cursor.isClosed();
    }

    /* renamed from: b */
    public void m13738b(Cursor cursor) {
        if (cursor != this.f8941a) {
            if (cursor != null) {
                this.f8941a = cursor;
                this.f8942b = this.f8941a.getColumnIndexOrThrow("_id");
                notifyDataSetChanged();
                return;
            }
            notifyItemRangeRemoved(0, getItemCount());
            this.f8941a = null;
            this.f8942b = -1;
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (m13740a(this.f8941a)) {
            return this.f8941a.getCount();
        }
        return 0;
    }

    @Override // android.support.p004v7.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        if (!m13740a(this.f8941a)) {
            throw new IllegalStateException("Cannot lookup item id when cursor is in invalid state.");
        } else if (this.f8941a.moveToPosition(i)) {
            return this.f8941a.getLong(this.f8942b);
        } else {
            throw new IllegalStateException("Could not move cursor to position " + i + " when trying to get an item id");
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.f8941a.moveToPosition(i)) {
            return mo13741a(i, this.f8941a);
        }
        throw new IllegalStateException("Could not move cursor to position " + i + " when trying to get item view type.");
    }

    @Override // android.support.p004v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(VH vh, int i) {
        if (!m13740a(this.f8941a)) {
            throw new IllegalStateException("Cannot bind view holder when cursor is in invalid state.");
        } else if (this.f8941a.moveToPosition(i)) {
            mo13739a((RecyclerViewCursorAdapter<VH>) vh, this.f8941a);
        } else {
            throw new IllegalStateException("Could not move cursor to position " + i + " when trying to bind view holder");
        }
    }
}
