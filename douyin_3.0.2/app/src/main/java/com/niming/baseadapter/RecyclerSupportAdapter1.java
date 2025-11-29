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
import com.niming.baseadapter.p266a.AlphaInAnimation;
import com.niming.baseadapter.p266a.BaseAnimation;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.baseadapter.q */
/* loaded from: classes2.dex */
public abstract class RecyclerSupportAdapter1<T> extends RecyclerView.AbstractC0805a<BaseViewHolder> implements IAnimation, IHeaderFooter, ILayoutManager, IViewBindData<T, BaseViewHolder> {

    /* renamed from: a */
    protected List<T> f26463a;

    /* renamed from: b */
    IMulItemViewType<T> f26464b;

    /* renamed from: c */
    RecyclerView f26465c;

    /* renamed from: d */
    View f26466d;

    /* renamed from: e */
    View f26467e;

    /* renamed from: f */
    final String f26468f;

    /* renamed from: g */
    private Context f26469g;

    /* renamed from: h */
    private final int f26470h;

    /* renamed from: i */
    private final int f26471i;

    /* renamed from: j */
    private Interpolator f26472j;

    /* renamed from: k */
    private long f26473k;

    /* renamed from: l */
    private boolean f26474l;

    /* renamed from: m */
    private boolean f26475m;

    /* renamed from: n */
    private BaseAnimation f26476n;

    /* renamed from: o */
    private int f26477o;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract View m9824a(Context context, ViewGroup viewGroup, int i);

    /* renamed from: a */
    protected abstract void m9822a(View view, int i, T t);

    /* renamed from: e */
    protected IMulItemViewType<T> m9815e() {
        return null;
    }

    public RecyclerSupportAdapter1(Context context) {
        this.f26470h = InputDeviceCompat.f4092u;
        this.f26471i = -257;
        this.f26472j = new LinearInterpolator();
        this.f26473k = 300L;
        this.f26475m = true;
        this.f26477o = -1;
        this.f26468f = "BaseAdapter";
        this.f26469g = context;
        this.f26463a = new ArrayList();
        this.f26464b = m9815e();
    }

    public RecyclerSupportAdapter1(Context context, List<T> list) {
        this.f26470h = InputDeviceCompat.f4092u;
        this.f26471i = -257;
        this.f26472j = new LinearInterpolator();
        this.f26473k = 300L;
        this.f26475m = true;
        this.f26477o = -1;
        this.f26468f = "BaseAdapter";
        this.f26469g = context;
        this.f26463a = list == null ? new ArrayList<>() : list;
        this.f26464b = m9815e();
    }

    public RecyclerSupportAdapter1(Context context, List<T> list, IMulItemViewType<T> jVar) {
        this.f26470h = InputDeviceCompat.f4092u;
        this.f26471i = -257;
        this.f26472j = new LinearInterpolator();
        this.f26473k = 300L;
        this.f26475m = true;
        this.f26477o = -1;
        this.f26468f = "BaseAdapter";
        this.f26469g = context;
        this.f26463a = list == null ? new ArrayList<>() : list;
        this.f26464b = jVar == null ? m9815e() : jVar;
    }

    /* renamed from: c */
    public Context m9817c() {
        return this.f26469g;
    }

    /* renamed from: d */
    public List<T> m9816d() {
        return this.f26463a;
    }

    /* renamed from: a */
    public void m9818a(List<T> list) {
        this.f26463a = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public int getItemCount() {
        List<T> list = this.f26463a;
        int size = list == null ? 0 : list.size();
        if (hasHeaderView()) {
            size++;
        }
        return hasFooterView() ? size + 1 : size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public int getItemViewType(int i) {
        if (isHeaderView(i)) {
            return InputDeviceCompat.f4092u;
        }
        if (isFooterView(i)) {
            return -257;
        }
        if (this.f26464b == null) {
            return 0;
        }
        if (hasHeaderView()) {
            i--;
        }
        return this.f26464b.getItemViewType(i, this.f26463a.size() == 0 ? null : this.f26463a.get(i));
    }

    /* renamed from: a */
    public BaseViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == -256 && hasHeaderView()) {
            return new BaseViewHolder(getHeaderView());
        }
        if (i != -257 || !hasFooterView()) {
            return new BaseViewHolder(m9824a(this.f26469g, viewGroup, i));
        }
        return new BaseViewHolder(getFooterView());
    }

    /* renamed from: a */
    public void onBindViewHolder(BaseViewHolder cVar, int i) {
        T t;
        int itemViewType = getItemViewType(i);
        if (itemViewType != -256 && itemViewType != -257) {
            View view = cVar.f6243a;
            int i2 = hasHeaderView() ? i - 1 : i;
            if (this.f26463a.size() == 0 || (!hasHeaderView() && i >= this.f26463a.size())) {
                t = null;
            } else {
                List<T> list = this.f26463a;
                if (hasHeaderView()) {
                    i--;
                }
                t = list.get(i);
            }
            m9822a(view, i2, (int) t);
            addLoadAnimation(cVar);
        }
    }

    /* renamed from: a */
    public int m9825a(int i) {
        return hasHeaderView() ? i + 1 : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f26465c;
        if (!(recyclerView2 == null || recyclerView2 == recyclerView)) {
            Log.i("BaseAdapter", "Does not support multiple RecyclerViews now.");
        }
        this.f26465c = recyclerView;
        m9826a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.f26465c = null;
    }

    /* renamed from: a */
    public void onViewAttachedToWindow(BaseViewHolder cVar) {
        ViewGroup.LayoutParams layoutParams;
        if ((isHeaderView(cVar.m32580e()) || isFooterView(cVar.m32580e())) && (layoutParams = cVar.f6243a.getLayoutParams()) != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).m32475a(true);
        }
    }

    @Override // com.niming.baseadapter.ILayoutManager
    public boolean hasLayoutManager() {
        RecyclerView recyclerView = this.f26465c;
        return (recyclerView == null || recyclerView.getLayoutManager() == null) ? false : true;
    }

    @Override // com.niming.baseadapter.ILayoutManager
    public RecyclerView.AbstractC0811g getLayoutManager() {
        if (hasLayoutManager()) {
            return this.f26465c.getLayoutManager();
        }
        return null;
    }

    @Override // com.niming.baseadapter.IHeaderFooter
    public View getHeaderView() {
        return this.f26466d;
    }

    @Override // com.niming.baseadapter.IHeaderFooter
    public View getFooterView() {
        return this.f26467e;
    }

    public void addHeaderView(View view) {
        if (!hasHeaderView()) {
            this.f26466d = view;
            m9823a(this.f26466d);
            m9826a();
            notifyItemInserted(0);
            return;
        }
        throw new IllegalStateException("You have already added a header view.");
    }

    public void addFooterView(View view) {
        if (!hasFooterView()) {
            this.f26467e = view;
            m9823a(this.f26467e);
            m9826a();
            notifyItemInserted(getItemCount() - 1);
            return;
        }
        throw new IllegalStateException("You have already added a footer view.");
    }

    /* renamed from: a */
    private void m9823a(View view) {
        if (hasHeaderView() || hasFooterView()) {
            RecyclerView.AbstractC0811g layoutManager = getLayoutManager();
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
        this.f26466d = null;
        notifyItemRemoved(0);
        return true;
    }

    public boolean removeFooterView() {
        if (!hasFooterView()) {
            return false;
        }
        this.f26467e = null;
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
    private void m9826a() {
        if (hasHeaderView() || hasFooterView()) {
            final RecyclerView.AbstractC0811g layoutManager = getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                final GridLayoutManager.AbstractC0790b b = gridLayoutManager.m33106b();
                gridLayoutManager.m33114a(new GridLayoutManager.AbstractC0790b() { // from class: com.niming.baseadapter.q.1
                    @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0790b
                    /* renamed from: a */
                    public int mo9814a(int i) {
                        if (RecyclerSupportAdapter1.this.isHeaderView(i) || RecyclerSupportAdapter1.this.isFooterView(i)) {
                            return ((GridLayoutManager) layoutManager).m33103c();
                        }
                        return b.mo9814a(i);
                    }
                });
            }
        }
    }

    @Override // com.niming.baseadapter.IAnimation
    public void enableLoadAnimation() {
        enableLoadAnimation(this.f26473k, new AlphaInAnimation());
    }

    @Override // com.niming.baseadapter.IAnimation
    public void enableLoadAnimation(long j, BaseAnimation bVar) {
        if (j > 0) {
            this.f26473k = j;
        } else {
            Log.w("BaseAdapter", "Invalid animation duration");
        }
        this.f26474l = true;
        this.f26476n = bVar;
    }

    @Override // com.niming.baseadapter.IAnimation
    public void cancelLoadAnimation() {
        this.f26474l = false;
        this.f26476n = null;
    }

    @Override // com.niming.baseadapter.IAnimation
    public void setOnlyOnce(boolean z) {
        this.f26475m = z;
    }

    @Override // com.niming.baseadapter.IAnimation
    public void addLoadAnimation(RecyclerView.AbstractC0832u uVar) {
        Animator[] a;
        if (this.f26474l && Build.VERSION.SDK_INT >= 11) {
            if (!this.f26475m || uVar.m32580e() > this.f26477o) {
                BaseAnimation bVar = this.f26476n;
                if (bVar == null) {
                    bVar = new AlphaInAnimation();
                }
                for (Animator animator : bVar.mo9843a(uVar.f6243a)) {
                    animator.setInterpolator(this.f26472j);
                    animator.setDuration(this.f26473k).start();
                }
                this.f26477o = uVar.m32580e();
            }
        }
    }
}
