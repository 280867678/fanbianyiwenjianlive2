package com.niming.baseadapter;

import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;
import android.view.LayoutInflater;
import androidx.recyclerview.widget.DiffUtil;
import java.util.List;

/* renamed from: com.niming.baseadapter.a */
/* loaded from: classes2.dex */
public abstract class BaseAdapter<T> extends ListSupportAdapter<T> implements CRUD<T> {
    protected AbstractC4722a listener;
    private LayoutInflater mLayoutInflater;

    /* compiled from: BaseAdapter.java */
    /* renamed from: com.niming.baseadapter.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4722a {
        /* renamed from: a */
        void mo6642a(int i, int i2, int i3);
    }

    public BaseAdapter(Context context) {
        super(context);
        this.mLayoutInflater = LayoutInflater.from(context);
    }

    public BaseAdapter(Context context, List<T> list) {
        super(context, list);
        this.mLayoutInflater = LayoutInflater.from(context);
    }

    public BaseAdapter(Context context, List<T> list, IMulItemViewType<T> jVar) {
        super(context, list, jVar);
        this.mLayoutInflater = LayoutInflater.from(context);
    }

    @Override // com.niming.baseadapter.CRUD
    public final void add(T t) {
        this.mData.add(t);
        int size = this.mData.size() - 1;
        if (hasHeaderView()) {
            size++;
        }
        notifyItemInserted(size);
        notifyDataSetHasChanged();
    }

    @Override // com.niming.baseadapter.CRUD
    public void add(int i, T t) {
        this.mData.add(i, t);
        if (hasHeaderView()) {
            i++;
        }
        notifyItemInserted(i);
        notifyDataSetHasChanged();
    }

    @Override // com.niming.baseadapter.CRUD
    @Deprecated
    public final void insert(int i, T t) {
        add(i, t);
    }

    @Override // com.niming.baseadapter.CRUD
    public final void addAll(List<T> list) {
        if (list == null || list.isEmpty()) {
            Log.w("BaseAdapter", "addAll: The list you passed contains no elements.");
            return;
        }
        int count = getCount();
        this.mData.addAll(list);
        if (hasHeaderView()) {
            count++;
        }
        notifyItemRangeInserted(count, list.size());
        notifyDataSetHasChanged();
    }

    @Override // com.niming.baseadapter.CRUD
    public void addAll(int i, List<T> list) {
        if (list == null || list.isEmpty()) {
            Log.w("BaseAdapter", "addAll: The list you passed contains no elements.");
        } else if (i < 0 || i > getCount()) {
            Log.w("BaseAdapter", "addAll: IndexOutOfBoundsException");
        } else {
            this.mData.addAll(i, list);
            if (hasHeaderView()) {
                i++;
            }
            notifyItemRangeInserted(i, list.size());
            notifyDataSetHasChanged();
        }
    }

    @Override // com.niming.baseadapter.CRUD
    public final void remove(T t) {
        if (contains(t)) {
            remove(this.mData.indexOf(t));
        }
    }

    @Override // com.niming.baseadapter.CRUD
    public final void remove(int i) {
        this.mData.remove(i);
        if (hasHeaderView()) {
            i++;
        }
        Log.d("stateless", "==当前移除的location:" + i);
        notifyItemRemoved(i);
        notifyDataSetHasChanged();
    }

    @Override // com.niming.baseadapter.CRUD
    public void removeAll(List<T> list) {
        this.mData.removeAll(list);
        notifyDataSetChanged();
        notifyDataSetHasChanged();
    }

    @Override // com.niming.baseadapter.CRUD
    public void retainAll(List<T> list) {
        this.mData.retainAll(list);
        notifyDataSetChanged();
        notifyDataSetHasChanged();
    }

    @Override // com.niming.baseadapter.CRUD
    public final void set(T t, T t2) {
        set(this.mData.indexOf(t), (int) t2);
    }

    @Override // com.niming.baseadapter.CRUD
    public final void set(int i, T t) {
        this.mData.set(i, t);
        if (hasHeaderView()) {
            i++;
        }
        notifyItemChanged(i);
        notifyDataSetHasChanged();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, boolean] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // com.niming.baseadapter.CRUD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void replaceAll(java.util.List<T> r5) {
        /*
            r4 = this;
            java.util.List<T> r0 = r4.mData
            if (r0 != r5) goto L_0x000b
            r4.notifyDataSetChanged()
            r4.notifyDataSetHasChanged()
            return
        L_0x000b:
            if (r5 == 0) goto L_0x0053
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L_0x0014
            goto L_0x0053
        L_0x0014:
            java.util.List<T> r0 = r4.mData
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0020
            r4.addAll(r5)
            goto L_0x0052
        L_0x0020:
            boolean r0 = r4.hasHeaderView()
            int r1 = r4.getCount()
            int r2 = r5.size()
            java.util.List<T> r3 = r4.mData
            r3.clear()
            java.util.List<T> r3 = r4.mData
            r3.addAll(r5)
            if (r1 <= r2) goto L_0x0041
            r4.notifyItemRangeChanged(r0, r2)
            int r0 = r0 + r2
            int r1 = r1 - r2
            r4.notifyItemRangeRemoved(r0, r1)
            goto L_0x004f
        L_0x0041:
            if (r1 != r2) goto L_0x0047
            r4.notifyItemRangeChanged(r0, r2)
            goto L_0x004f
        L_0x0047:
            r4.notifyItemRangeChanged(r0, r1)
            int r0 = r0 + r1
            int r2 = r2 - r1
            r4.notifyItemRangeInserted(r0, r2)
        L_0x004f:
            r4.notifyDataSetHasChanged()
        L_0x0052:
            return
        L_0x0053:
            r4.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.baseadapter.BaseAdapter.replaceAll(java.util.List):void");
    }

    @Override // com.niming.baseadapter.CRUD
    public final boolean contains(T t) {
        return this.mData.contains(t);
    }

    @Override // com.niming.baseadapter.CRUD
    public boolean containsAll(List<T> list) {
        return this.mData.containsAll(list);
    }

    @Override // com.niming.baseadapter.CRUD
    public final void clear() {
        int count = getCount();
        if (count > 0) {
            this.mData.clear();
            notifyItemRangeRemoved(hasHeaderView() ? 1 : 0, count);
            notifyDataSetHasChanged();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.niming.baseadapter.a$1] */
    @Override // com.niming.baseadapter.CRUD
    public void diff(final DefaultDiffCallback<T> fVar) {
        if (checkDiff(fVar)) {
            new AsyncTask<Void, Void, DiffUtil.C0874b>() { // from class: com.niming.baseadapter.a.1
                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a */
                public DiffUtil.C0874b doInBackground(Void... voidArr) {
                    return DiffUtil.m32180a(fVar);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a */
                public void onPostExecute(DiffUtil.C0874b bVar) {
                    BaseAdapter.this.setData(fVar.m9831d());
                    if (bVar != null) {
                        bVar.m32172a(BaseAdapter.this);
                    }
                }
            }.execute(new Void[0]);
        }
    }

    private boolean checkDiff(DiffUtil.AbstractC0873a aVar) {
        if (this.mRecyclerView == null) {
            throw new IllegalStateException("'diff(DefaultDiffCallback)' only works with RecyclerView");
        } else if (aVar != null && aVar.mo9836b() >= 1) {
            return true;
        } else {
            Log.w("BaseAdapter", "Invalid size of the new list.");
            return false;
        }
    }

    public void setOnItemClickListener(AbstractC4722a aVar) {
        this.listener = aVar;
    }
}
