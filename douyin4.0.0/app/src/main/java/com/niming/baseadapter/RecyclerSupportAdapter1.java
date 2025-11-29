package com.niming.baseadapter;

import android.animation.Animator;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.InputDeviceCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.niming.baseadapter.p289a.AbstractC5109b;
import com.niming.baseadapter.p289a.C5108a;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.baseadapter.q */
/* loaded from: classes2.dex */
public abstract class RecyclerSupportAdapter1<T> extends RecyclerView.Adapter<BaseViewHolder> implements IAnimation, IHeaderFooter, ILayoutManager, IViewBindData<T, BaseViewHolder> {

    /* renamed from: a */
    protected List<T> f28648a;

    /* renamed from: b */
    IMulItemViewType<T> f28649b;

    /* renamed from: c */
    RecyclerView f28650c;

    /* renamed from: d */
    View f28651d;

    /* renamed from: e */
    View f28652e;

    /* renamed from: f */
    final String f28653f;

    /* renamed from: g */
    private Context f28654g;

    /* renamed from: h */
    private final int f28655h;

    /* renamed from: i */
    private final int f28656i;

    /* renamed from: j */
    private Interpolator f28657j;

    /* renamed from: k */
    private long f28658k;

    /* renamed from: l */
    private boolean f28659l;

    /* renamed from: m */
    private boolean f28660m;

    /* renamed from: n */
    private AbstractC5109b f28661n;

    /* renamed from: o */
    private int f28662o;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract View m12247a(Context context, ViewGroup viewGroup, int i);

    /* renamed from: a */
    protected abstract void m12245a(View view, int i, T t);

    /* renamed from: e */
    protected IMulItemViewType<T> m12238e() {
        return null;
    }

    public RecyclerSupportAdapter1(Context context) {
        this.f28655h = InputDeviceCompat.f5520u;
        this.f28656i = -257;
        this.f28657j = new LinearInterpolator();
        this.f28658k = 300L;
        this.f28660m = true;
        this.f28662o = -1;
        this.f28653f = "BaseAdapter";
        this.f28654g = context;
        this.f28648a = new ArrayList();
        this.f28649b = m12238e();
    }

    public RecyclerSupportAdapter1(Context context, List<T> list) {
        this.f28655h = InputDeviceCompat.f5520u;
        this.f28656i = -257;
        this.f28657j = new LinearInterpolator();
        this.f28658k = 300L;
        this.f28660m = true;
        this.f28662o = -1;
        this.f28653f = "BaseAdapter";
        this.f28654g = context;
        this.f28648a = list == null ? new ArrayList<>() : list;
        this.f28649b = m12238e();
    }

    public RecyclerSupportAdapter1(Context context, List<T> list, IMulItemViewType<T> jVar) {
        this.f28655h = InputDeviceCompat.f5520u;
        this.f28656i = -257;
        this.f28657j = new LinearInterpolator();
        this.f28658k = 300L;
        this.f28660m = true;
        this.f28662o = -1;
        this.f28653f = "BaseAdapter";
        this.f28654g = context;
        this.f28648a = list == null ? new ArrayList<>() : list;
        this.f28649b = jVar == null ? m12238e() : jVar;
    }

    /* renamed from: c */
    public Context m12240c() {
        return this.f28654g;
    }

    /* renamed from: d */
    public List<T> m12239d() {
        return this.f28648a;
    }

    /* renamed from: a */
    public void m12241a(List<T> list) {
        this.f28648a = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<T> list = this.f28648a;
        int size = list == null ? 0 : list.size();
        if (hasHeaderView()) {
            size++;
        }
        return hasFooterView() ? size + 1 : size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (isHeaderView(i)) {
            return InputDeviceCompat.f5520u;
        }
        if (isFooterView(i)) {
            return -257;
        }
        if (this.f28649b == null) {
            return 0;
        }
        if (hasHeaderView()) {
            i--;
        }
        return this.f28649b.getItemViewType(i, this.f28648a.size() == 0 ? null : this.f28648a.get(i));
    }

    /* renamed from: a */
    public BaseViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == -256 && hasHeaderView()) {
            return new BaseViewHolder(getHeaderView());
        }
        if (i != -257 || !hasFooterView()) {
            return new BaseViewHolder(m12247a(this.f28654g, viewGroup, i));
        }
        return new BaseViewHolder(getFooterView());
    }

    /* renamed from: a */
    public void onBindViewHolder(BaseViewHolder cVar, int i) {
        T t;
        int itemViewType = getItemViewType(i);
        if (itemViewType != -256 && itemViewType != -257) {
            View view = cVar.itemView;
            int i2 = hasHeaderView() ? i - 1 : i;
            if (this.f28648a.size() == 0 || (!hasHeaderView() && i >= this.f28648a.size())) {
                t = null;
            } else {
                List<T> list = this.f28648a;
                if (hasHeaderView()) {
                    i--;
                }
                t = list.get(i);
            }
            m12245a(view, i2, (int) t);
            addLoadAnimation(cVar);
        }
    }

    /* renamed from: a */
    public int m12248a(int i) {
        return hasHeaderView() ? i + 1 : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f28650c;
        if (!(recyclerView2 == null || recyclerView2 == recyclerView)) {
            Log.i("BaseAdapter", "Does not support multiple RecyclerViews now.");
        }
        this.f28650c = recyclerView;
        m12249a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.f28650c = null;
    }

    /* renamed from: a */
    public void onViewAttachedToWindow(BaseViewHolder cVar) {
        ViewGroup.LayoutParams layoutParams;
        if ((isHeaderView(cVar.getLayoutPosition()) || isFooterView(cVar.getLayoutPosition())) && (layoutParams = cVar.itemView.getLayoutParams()) != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).m36549a(true);
        }
    }

    @Override // com.niming.baseadapter.ILayoutManager
    public boolean hasLayoutManager() {
        RecyclerView recyclerView = this.f28650c;
        return (recyclerView == null || recyclerView.getLayoutManager() == null) ? false : true;
    }

    @Override // com.niming.baseadapter.ILayoutManager
    public RecyclerView.AbstractC0938f getLayoutManager() {
        if (hasLayoutManager()) {
            return this.f28650c.getLayoutManager();
        }
        return null;
    }

    @Override // com.niming.baseadapter.IHeaderFooter
    public View getHeaderView() {
        return this.f28651d;
    }

    @Override // com.niming.baseadapter.IHeaderFooter
    public View getFooterView() {
        return this.f28652e;
    }

    public void addHeaderView(View view) {
        if (!hasHeaderView()) {
            this.f28651d = view;
            m12246a(this.f28651d);
            m12249a();
            notifyItemInserted(0);
            return;
        }
        throw new IllegalStateException("You have already added a header view.");
    }

    public void addFooterView(View view) {
        if (!hasFooterView()) {
            this.f28652e = view;
            m12246a(this.f28652e);
            m12249a();
            notifyItemInserted(getItemCount() - 1);
            return;
        }
        throw new IllegalStateException("You have already added a footer view.");
    }

    /* renamed from: a */
    private void m12246a(View view) {
        if (hasHeaderView() || hasFooterView()) {
            RecyclerView.AbstractC0938f layoutManager = getLayoutManager();
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                view.setLayoutParams(new StaggeredGridLayoutManager.LayoutParams(-1, -2));
            } else if (layoutManager instanceof GridLayoutManager) {
                view.setLayoutParams(new GridLayoutManager.LayoutParams(-1, -2));
            } else {
                view.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            }
        }
    }

    public boolean removeHeaderView() {
        if (!hasHeaderView()) {
            return false;
        }
        this.f28651d = null;
        notifyItemRemoved(0);
        return true;
    }

    public boolean removeFooterView() {
        if (!hasFooterView()) {
            return false;
        }
        this.f28652e = null;
        notifyItemRemoved(getItemCount() - 1);
        return true;
    }

    public boolean hasHeaderView() {
        return getHeaderView() != null;
    }

    public boolean hasFooterView() {
        return getFooterView() != null;
    }

    @Override // com.niming.baseadapter.IHeaderFooter
    public boolean isHeaderView(int i) {
        return hasHeaderView() && i == 0;
    }

    @Override // com.niming.baseadapter.IHeaderFooter
    public boolean isFooterView(int i) {
        return hasFooterView() && i == getItemCount() - 1;
    }

    /* renamed from: a */
    private void m12249a() {
        if (hasHeaderView() || hasFooterView()) {
            final RecyclerView.AbstractC0938f layoutManager = getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                final GridLayoutManager.AbstractC0916b a = gridLayoutManager.m36817a();
                gridLayoutManager.m36811a(new GridLayoutManager.AbstractC0916b() { // from class: com.niming.baseadapter.q.1
                    @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0916b
                    /* renamed from: a */
                    public int mo7704a(int i) {
                        if (RecyclerSupportAdapter1.this.isHeaderView(i) || RecyclerSupportAdapter1.this.isFooterView(i)) {
                            return ((GridLayoutManager) layoutManager).m36804b();
                        }
                        return a.mo7704a(i);
                    }
                });
            }
        }
    }

    @Override // com.niming.baseadapter.IAnimation
    public void enableLoadAnimation() {
        enableLoadAnimation(this.f28658k, new C5108a());
    }

    @Override // com.niming.baseadapter.IAnimation
    public void enableLoadAnimation(long j, AbstractC5109b bVar) {
        if (j > 0) {
            this.f28658k = j;
        } else {
            Log.w("BaseAdapter", "Invalid animation duration");
        }
        this.f28659l = true;
        this.f28661n = bVar;
    }

    @Override // com.niming.baseadapter.IAnimation
    public void cancelLoadAnimation() {
        this.f28659l = false;
        this.f28661n = null;
    }

    @Override // com.niming.baseadapter.IAnimation
    public void setOnlyOnce(boolean z) {
        this.f28660m = z;
    }

    @Override // com.niming.baseadapter.IAnimation
    public void addLoadAnimation(RecyclerView.AbstractC0959t tVar) {
        Animator[] a;
        if (this.f28659l && Build.VERSION.SDK_INT >= 11) {
            if (!this.f28660m || tVar.getLayoutPosition() > this.f28662o) {
                AbstractC5109b bVar = this.f28661n;
                if (bVar == null) {
                    bVar = new C5108a();
                }
                for (Animator animator : bVar.mo12266a(tVar.itemView)) {
                    animator.setInterpolator(this.f28657j);
                    animator.setDuration(this.f28658k).start();
                }
                this.f28662o = tVar.getLayoutPosition();
            }
        }
    }
}
