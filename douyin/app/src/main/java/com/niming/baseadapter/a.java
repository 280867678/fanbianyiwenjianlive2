package com.niming.baseadapter;

import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;
import android.view.LayoutInflater;
import androidx.recyclerview.widget.i;
import java.util.List;

/* compiled from: BaseAdapter.java */
/* loaded from: classes2.dex */
public abstract class a<T> extends m<T> implements e<T> {
    protected b listener;
    private LayoutInflater mLayoutInflater;

    /* compiled from: BaseAdapter.java */
    /* renamed from: com.niming.baseadapter.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class AsyncTaskC0284a extends AsyncTask<Void, Void, i.e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f8223a;

        AsyncTaskC0284a(f fVar) {
            this.f8223a = fVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public i.e doInBackground(Void... voidArr) {
            return i.a(this.f8223a);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(i.e eVar) {
            a.this.setData(this.f8223a.c());
            if (eVar != null) {
                eVar.a(a.this);
            }
        }
    }

    /* compiled from: BaseAdapter.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(int i, int i2, int i3);
    }

    public a(Context context) {
        super(context);
        this.mLayoutInflater = LayoutInflater.from(context);
    }

    private boolean checkDiff(i.b bVar) {
        if (this.mRecyclerView == null) {
            throw new IllegalStateException("'diff(DefaultDiffCallback)' only works with RecyclerView");
        } else if (bVar != null && bVar.a() >= 1) {
            return true;
        } else {
            Log.w("BaseAdapter", "Invalid size of the new list.");
            return false;
        }
    }

    @Override // com.niming.baseadapter.e
    public final void add(T t) {
        this.mData.add(t);
        int size = this.mData.size() - 1;
        if (hasHeaderView()) {
            size++;
        }
        notifyItemInserted(size);
        notifyDataSetHasChanged();
    }

    @Override // com.niming.baseadapter.e
    public final void addAll(List<T> list) {
        if (list == null || list.isEmpty()) {
            Log.w("BaseAdapter", "addAll: The list you passed contains no elements.");
            return;
        }
        int count = getCount();
        if (hasHeaderView()) {
            count++;
        }
        for (T t : list) {
            if (t != null) {
                this.mData.add(t);
                count++;
            }
        }
        notifyItemRangeInserted(count, list.size());
    }

    public final void addAllNotNotify(List<T> list) {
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
    }

    @Override // com.niming.baseadapter.e
    public final void clear() {
        int count = getCount();
        if (count > 0) {
            this.mData.clear();
            notifyItemRangeRemoved(hasHeaderView() ? 1 : 0, count);
            notifyDataSetHasChanged();
        }
    }

    @Override // com.niming.baseadapter.e
    public final boolean contains(T t) {
        return this.mData.contains(t);
    }

    @Override // com.niming.baseadapter.e
    public boolean containsAll(List<T> list) {
        return this.mData.containsAll(list);
    }

    @Override // com.niming.baseadapter.e
    public void diff(f<T> fVar) {
        if (checkDiff(fVar)) {
            new AsyncTaskC0284a(fVar).execute(new Void[0]);
        }
    }

    @Override // com.niming.baseadapter.e
    @Deprecated
    public final void insert(int i, T t) {
        add(i, t);
    }

    @Override // com.niming.baseadapter.e
    public final void remove(T t) {
        if (contains(t)) {
            remove(this.mData.indexOf(t));
        }
    }

    @Override // com.niming.baseadapter.e
    public void removeAll(List<T> list) {
        this.mData.removeAll(list);
        notifyDataSetChanged();
        notifyDataSetHasChanged();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, boolean] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // com.niming.baseadapter.e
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
            if (r5 == 0) goto L_0x0056
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L_0x0014
            goto L_0x0056
        L_0x0014:
            java.util.List<T> r0 = r4.mData
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0023
            r4.addAll(r5)
            r4.notifyDataSetHasChanged()
            goto L_0x0055
        L_0x0023:
            boolean r0 = r4.hasHeaderView()
            int r1 = r4.getCount()
            int r2 = r5.size()
            java.util.List<T> r3 = r4.mData
            r3.clear()
            java.util.List<T> r3 = r4.mData
            r3.addAll(r5)
            if (r1 <= r2) goto L_0x0044
            r4.notifyItemRangeChanged(r0, r2)
            int r0 = r0 + r2
            int r1 = r1 - r2
            r4.notifyItemRangeRemoved(r0, r1)
            goto L_0x0052
        L_0x0044:
            if (r1 != r2) goto L_0x004a
            r4.notifyItemRangeChanged(r0, r2)
            goto L_0x0052
        L_0x004a:
            r4.notifyItemRangeChanged(r0, r1)
            int r0 = r0 + r1
            int r2 = r2 - r1
            r4.notifyItemRangeInserted(r0, r2)
        L_0x0052:
            r4.notifyDataSetHasChanged()
        L_0x0055:
            return
        L_0x0056:
            r4.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.baseadapter.a.replaceAll(java.util.List):void");
    }

    @Override // com.niming.baseadapter.e
    public void retainAll(List<T> list) {
        this.mData.retainAll(list);
        notifyDataSetChanged();
        notifyDataSetHasChanged();
    }

    @Override // com.niming.baseadapter.e
    public final void set(T t, T t2) {
        set(this.mData.indexOf(t), (int) t2);
    }

    public void setOnItemClickListener(b bVar) {
        this.listener = bVar;
    }

    @Override // com.niming.baseadapter.e
    public final void set(int i, T t) {
        this.mData.set(i, t);
        if (hasHeaderView()) {
            i++;
        }
        notifyItemChanged(i);
        notifyDataSetHasChanged();
    }

    public a(Context context, List<T> list) {
        super(context, list);
        this.mLayoutInflater = LayoutInflater.from(context);
    }

    @Override // com.niming.baseadapter.e
    public final void remove(int i) {
        this.mData.remove(i);
        if (hasHeaderView()) {
            i++;
        }
        Log.d("stateless", "==当前移除的location:" + i);
        notifyItemRemoved(i);
        notifyItemRangeChanged(i, this.mData.size());
        notifyDataSetHasChanged();
    }

    public a(Context context, List<T> list, j<T> jVar) {
        super(context, list, jVar);
        this.mLayoutInflater = LayoutInflater.from(context);
    }

    @Override // com.niming.baseadapter.e
    public void add(int i, T t) {
        this.mData.add(i, t);
        if (hasHeaderView()) {
            i++;
        }
        notifyItemInserted(i);
        notifyDataSetHasChanged();
    }

    @Override // com.niming.baseadapter.e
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

    public void add(int i, T t, boolean z) {
        this.mData.add(i, t);
        if (hasHeaderView()) {
            i++;
        }
        notifyItemInserted(i);
        if (z) {
            notifyDataSetHasChanged();
        }
    }
}
