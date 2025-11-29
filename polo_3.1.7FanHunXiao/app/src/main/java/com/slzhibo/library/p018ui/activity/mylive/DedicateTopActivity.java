package com.slzhibo.library.p018ui.activity.mylive;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.p018ui.activity.mylive.DedicateTopActivity;
import com.slzhibo.library.p018ui.adapter.DedicateTopAdapter;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p316h.p327e.DedicateTopPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IDedicateTopView;

/* renamed from: com.slzhibo.library.ui.activity.mylive.DedicateTopActivity */
/* loaded from: classes2.dex */
public class DedicateTopActivity extends BaseActivity<DedicateTopPresenter> implements IDedicateTopView {

    /* renamed from: n */
    public TextView f5292n;

    /* renamed from: o */
    public TextView f5293o;

    /* renamed from: p */
    public TextView f5294p;

    /* renamed from: q */
    public TextView f5295q;

    /* renamed from: r */
    public RecyclerView f5296r;

    /* renamed from: s */
    public SmartRefreshLayout f5297s;

    /* renamed from: t */
    public DedicateTopAdapter f5298t;

    /* renamed from: u */
    public int f5299u = 1;

    /* renamed from: v */
    public SparseArray<List<AnchorEntity>> f5300v = new SparseArray<>();

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_dedicate_top;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f5292n.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DedicateTopActivity.this.m17508a(view);
            }
        });
        this.f5294p.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DedicateTopActivity.this.m17504b(view);
            }
        });
        this.f5293o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DedicateTopActivity.this.m17503c(view);
            }
        });
        this.f5295q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DedicateTopActivity.this.m17501d(view);
            }
        });
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.c.n0
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                DedicateTopActivity.this.m17498j0();
            }
        });
        this.f5297s.setOnRefreshListener(new OnRefreshListener() { // from class: e.t.a.h.a.c.r0
            @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                DedicateTopActivity.this.m17507a(refreshLayout);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: R */
    public boolean mo17303R() {
        return true;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: U */
    public void mo17302U() {
        super.mo17302U();
        m17496k0();
        this.f4606h = 1;
        m17505a(false, true);
    }

    /* renamed from: a */
    public /* synthetic */ void m17508a(View view) {
        m17509a(1, true, true);
    }

    /* renamed from: b */
    public /* synthetic */ void m17504b(View view) {
        m17509a(4, true, true);
    }

    /* renamed from: c */
    public /* synthetic */ void m17503c(View view) {
        m17509a(3, true, true);
    }

    /* renamed from: d */
    public /* synthetic */ void m17501d(View view) {
        m17509a(2, true, true);
    }

    /* renamed from: h0 */
    public final String m17500h0() {
        int i = this.f5299u;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? ConstantUtils.TOP_DAY : "month" : ConstantUtils.TOP_WEEK : "all" : ConstantUtils.TOP_DAY;
    }

    /* renamed from: i0 */
    public final void m17499i0() {
        ((DefaultItemAnimator) this.f5296r.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f5296r.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5298t = new DedicateTopAdapter(R$layout.fq_item_list_dedicate_top);
        this.f5296r.setAdapter(this.f5298t);
        this.f5298t.bindToRecyclerView(this.f5296r);
        this.f5298t.setEmptyView(new RecyclerIncomeEmptyView(this.f4601c, 33));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_my_live_dedicate);
        this.f5292n = (TextView) findViewById(R$id.tv_day_top);
        this.f5293o = (TextView) findViewById(R$id.tv_week_top);
        this.f5294p = (TextView) findViewById(R$id.tv_month_top);
        this.f5295q = (TextView) findViewById(R$id.tv_all_top);
        this.f5296r = (RecyclerView) findViewById(R$id.recycler_view);
        this.f5297s = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        m17499i0();
        m17509a(1, true, true);
    }

    /* renamed from: j0 */
    public /* synthetic */ void m17498j0() {
        this.f5300v.clear();
        this.f4606h = 1;
        m17505a(true, true);
    }

    /* renamed from: k */
    public final List<AnchorEntity> m17497k(int i) {
        SparseArray<List<AnchorEntity>> sparseArray = this.f5300v;
        if (sparseArray == null) {
            return null;
        }
        if (i == 1) {
            return sparseArray.get(11);
        }
        if (i == 2) {
            return sparseArray.get(13);
        }
        if (i == 3) {
            return sparseArray.get(12);
        }
        if (i != 4) {
            return new ArrayList();
        }
        return sparseArray.get(14);
    }

    /* renamed from: k0 */
    public final void m17496k0() {
        SparseArray<List<AnchorEntity>> sparseArray = this.f5300v;
        if (sparseArray != null) {
            int i = this.f5299u;
            if (i == 1) {
                sparseArray.remove(11);
            } else if (i == 2) {
                sparseArray.remove(13);
            } else if (i == 3) {
                sparseArray.remove(12);
            } else if (i == 4) {
                sparseArray.remove(14);
            }
        }
    }

    /* renamed from: l */
    public final void m17495l(int i) {
        Drawable drawable = getResources().getDrawable(R$drawable.fq_shape_top_tag_red_divider);
        this.f5292n.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i == 1 ? drawable : null);
        this.f5294p.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i == 4 ? drawable : null);
        this.f5293o.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i == 3 ? drawable : null);
        TextView textView = this.f5295q;
        if (i != 2) {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        SparseArray<List<AnchorEntity>> sparseArray = this.f5300v;
        if (sparseArray != null) {
            sparseArray.clear();
            this.f5300v = null;
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m17507a(RefreshLayout refreshLayout) {
        m17496k0();
        this.f4606h = 1;
        m17505a(false, true);
        this.f5297s.finishRefresh();
    }

    /* renamed from: c */
    public final List<AnchorEntity> m17502c(List<AnchorEntity> list) {
        if (list == null) {
            return new ArrayList();
        }
        return list.isEmpty() ? new ArrayList() : list;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public DedicateTopPresenter mo17085z() {
        return new DedicateTopPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public final void m17509a(int i, boolean z, boolean z2) {
        this.f5299u = i;
        boolean z3 = false;
        this.f5292n.setSelected(i == 1);
        this.f5293o.setSelected(i == 3);
        this.f5294p.setSelected(i == 4);
        TextView textView = this.f5295q;
        if (i == 2) {
            z3 = true;
        }
        textView.setSelected(z3);
        m17495l(i);
        m17505a(z, z2);
    }

    /* renamed from: a */
    public final void m17505a(boolean z, boolean z2) {
        List<AnchorEntity> k = m17497k(this.f5299u);
        if (k != null) {
            this.f5298t.setNewData(k);
        } else {
            ((DedicateTopPresenter) this.f4602d).m3653a(this.f4604f, m17500h0(), this.f4606h, z, z2);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IDedicateTopView
    /* renamed from: a */
    public void mo3080a(List<AnchorEntity> list, boolean z, boolean z2) {
        m17506a(list, this.f5299u);
        this.f5298t.setNewData(list);
    }

    /* renamed from: a */
    public final void m17506a(List<AnchorEntity> list, int i) {
        if (this.f5300v == null) {
            this.f5300v = new SparseArray<>();
        }
        if (i == 1) {
            this.f5300v.put(11, m17502c(list));
        } else if (i == 2) {
            this.f5300v.put(13, m17502c(list));
        } else if (i == 3) {
            this.f5300v.put(12, m17502c(list));
        } else if (i == 4) {
            this.f5300v.put(14, m17502c(list));
        }
    }
}
