package com.niming.baseadapter;

import android.animation.Animator;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.i;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.niming.baseadapter.r.b;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RecyclerSupportAdapter1.java */
/* loaded from: classes2.dex */
public abstract class q<T> extends RecyclerView.Adapter<c> implements k<T, c>, h, i, g {
    private b A0;
    private int B0;
    final String C0;
    protected List<T> o0;
    private Context p0;
    j<T> q0;
    RecyclerView r0;
    private final int s0;
    private final int t0;
    View u0;
    View v0;
    private Interpolator w0;
    private long x0;
    private boolean y0;
    private boolean z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecyclerSupportAdapter1.java */
    /* loaded from: classes2.dex */
    public class a extends GridLayoutManager.b {
        final /* synthetic */ RecyclerView.m e;
        final /* synthetic */ GridLayoutManager.b f;

        a(RecyclerView.m mVar, GridLayoutManager.b bVar) {
            this.e = mVar;
            this.f = bVar;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int a(int i) {
            if (q.this.isHeaderView(i) || q.this.isFooterView(i)) {
                return ((GridLayoutManager) this.e).f();
            }
            return this.f.a(i);
        }
    }

    public q(Context context) {
        this.s0 = i.u;
        this.t0 = -257;
        this.w0 = new LinearInterpolator();
        this.x0 = 300L;
        this.z0 = true;
        this.B0 = -1;
        this.C0 = "BaseAdapter";
        this.p0 = context;
        this.o0 = new ArrayList();
        this.q0 = offerMultiItemViewType();
    }

    private void ifGridLayoutManager() {
        if (hasHeaderView() || hasFooterView()) {
            RecyclerView.m layoutManager = getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                gridLayoutManager.a(new a(layoutManager, gridLayoutManager.g()));
            }
        }
    }

    private void setLayoutParams(View view) {
        if (hasHeaderView() || hasFooterView()) {
            RecyclerView.m layoutManager = getLayoutManager();
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                view.setLayoutParams(new StaggeredGridLayoutManager.LayoutParams(-1, -2));
            } else if (layoutManager instanceof GridLayoutManager) {
                view.setLayoutParams(new GridLayoutManager.LayoutParams(-1, -2));
            } else {
                view.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract View a(Context context, ViewGroup viewGroup, int i);

    public void addFooterView(View view) {
        if (!hasFooterView()) {
            this.v0 = view;
            setLayoutParams(this.v0);
            ifGridLayoutManager();
            notifyItemInserted(getItemCount() - 1);
            return;
        }
        throw new IllegalStateException("You have already added a footer view.");
    }

    public void addHeaderView(View view) {
        if (!hasHeaderView()) {
            this.u0 = view;
            setLayoutParams(this.u0);
            ifGridLayoutManager();
            notifyItemInserted(0);
            return;
        }
        throw new IllegalStateException("You have already added a header view.");
    }

    @Override // com.niming.baseadapter.g
    public void addLoadAnimation(RecyclerView.a0 a0Var) {
        Animator[] a2;
        if (this.y0 && Build.VERSION.SDK_INT >= 11) {
            if (!this.z0 || a0Var.getLayoutPosition() > this.B0) {
                b bVar = this.A0;
                if (bVar == null) {
                    bVar = new com.niming.baseadapter.r.a();
                }
                for (Animator animator : bVar.a(a0Var.itemView)) {
                    animator.setInterpolator(this.w0);
                    animator.setDuration(this.x0).start();
                }
                this.B0 = a0Var.getLayoutPosition();
            }
        }
    }

    @Override // com.niming.baseadapter.g
    public void cancelLoadAnimation() {
        this.y0 = false;
        this.A0 = null;
    }

    @Override // com.niming.baseadapter.g
    public void enableLoadAnimation() {
        enableLoadAnimation(this.x0, new com.niming.baseadapter.r.a());
    }

    public Context getContext() {
        return this.p0;
    }

    public List<T> getData() {
        return this.o0;
    }

    @Override // com.niming.baseadapter.h
    public View getFooterView() {
        return this.v0;
    }

    @Override // com.niming.baseadapter.h
    public View getHeaderView() {
        return this.u0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<T> list = this.o0;
        int size = list == null ? 0 : list.size();
        if (hasHeaderView()) {
            size++;
        }
        return hasFooterView() ? size + 1 : size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (isHeaderView(i)) {
            return i.u;
        }
        if (isFooterView(i)) {
            return -257;
        }
        if (this.q0 == null) {
            return 0;
        }
        if (hasHeaderView()) {
            i--;
        }
        return this.q0.getItemViewType(i, this.o0.size() == 0 ? null : this.o0.get(i));
    }

    @Override // com.niming.baseadapter.i
    public RecyclerView.m getLayoutManager() {
        if (hasLayoutManager()) {
            return this.r0.getLayoutManager();
        }
        return null;
    }

    public int getRealPosition(int i) {
        return hasHeaderView() ? i + 1 : i;
    }

    public boolean hasFooterView() {
        return getFooterView() != null;
    }

    public boolean hasHeaderView() {
        return getHeaderView() != null;
    }

    @Override // com.niming.baseadapter.i
    public boolean hasLayoutManager() {
        RecyclerView recyclerView = this.r0;
        return (recyclerView == null || recyclerView.getLayoutManager() == null) ? false : true;
    }

    @Override // com.niming.baseadapter.h
    public boolean isFooterView(int i) {
        return hasFooterView() && i == getItemCount() - 1;
    }

    @Override // com.niming.baseadapter.h
    public boolean isHeaderView(int i) {
        return hasHeaderView() && i == 0;
    }

    protected j<T> offerMultiItemViewType() {
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.r0;
        if (!(recyclerView2 == null || recyclerView2 == recyclerView)) {
            Log.i("BaseAdapter", "Does not support multiple RecyclerViews now.");
        }
        this.r0 = recyclerView;
        ifGridLayoutManager();
    }

    protected abstract void onBindView(View view, int i, T t);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.r0 = null;
    }

    public boolean removeFooterView() {
        if (!hasFooterView()) {
            return false;
        }
        this.v0 = null;
        notifyItemRemoved(getItemCount() - 1);
        return true;
    }

    public boolean removeHeaderView() {
        if (!hasHeaderView()) {
            return false;
        }
        this.u0 = null;
        notifyItemRemoved(0);
        return true;
    }

    public void setData(List<T> list) {
        this.o0 = list;
        notifyDataSetChanged();
    }

    @Override // com.niming.baseadapter.g
    public void setOnlyOnce(boolean z) {
        this.z0 = z;
    }

    @Override // com.niming.baseadapter.g
    public void enableLoadAnimation(long j, b bVar) {
        if (j > 0) {
            this.x0 = j;
        } else {
            Log.w("BaseAdapter", "Invalid animation duration");
        }
        this.y0 = true;
        this.A0 = bVar;
    }

    public void onBindViewHolder(c cVar, int i) {
        T t;
        int itemViewType = getItemViewType(i);
        if (itemViewType != -256 && itemViewType != -257) {
            View view = cVar.itemView;
            int i2 = hasHeaderView() ? i - 1 : i;
            if (this.o0.size() == 0 || (!hasHeaderView() && i >= this.o0.size())) {
                t = null;
            } else {
                List<T> list = this.o0;
                if (hasHeaderView()) {
                    i--;
                }
                t = list.get(i);
            }
            onBindView(view, i2, t);
            addLoadAnimation(cVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public c onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == -256 && hasHeaderView()) {
            return new c(getHeaderView());
        }
        if (i != -257 || !hasFooterView()) {
            return new c(a(this.p0, viewGroup, i));
        }
        return new c(getFooterView());
    }

    public void onViewAttachedToWindow(c cVar) {
        ViewGroup.LayoutParams layoutParams;
        if ((isHeaderView(cVar.getLayoutPosition()) || isFooterView(cVar.getLayoutPosition())) && (layoutParams = cVar.itemView.getLayoutParams()) != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).a(true);
        }
    }

    public q(Context context, List<T> list) {
        this.s0 = i.u;
        this.t0 = -257;
        this.w0 = new LinearInterpolator();
        this.x0 = 300L;
        this.z0 = true;
        this.B0 = -1;
        this.C0 = "BaseAdapter";
        this.p0 = context;
        this.o0 = list == null ? new ArrayList<>() : list;
        this.q0 = offerMultiItemViewType();
    }

    public q(Context context, List<T> list, j<T> jVar) {
        this.s0 = i.u;
        this.t0 = -257;
        this.w0 = new LinearInterpolator();
        this.x0 = 300L;
        this.z0 = true;
        this.B0 = -1;
        this.C0 = "BaseAdapter";
        this.p0 = context;
        this.o0 = list == null ? new ArrayList<>() : list;
        this.q0 = jVar == null ? offerMultiItemViewType() : jVar;
    }
}
