package com.niming.weipa.ui.profile.profile_home;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.t;
import com.blankj.utilcode.util.z0;
import com.niming.baseadapter.a;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.profile.adapter.g;
import com.niming.weipa.widget.f;
import com.scwang.smartrefresh.layout.b.j;
import com.scwang.smartrefresh.layout.c.d;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public abstract class BaseLongVideoFragment extends com.niming.weipa.base.a {
    protected com.niming.baseadapter.b B0;
    protected String C0;
    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    public XRefreshLayout refreshLayout;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements d {
        a() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public void a(@NonNull j jVar) {
            ((com.niming.weipa.base.a) BaseLongVideoFragment.this).w0 = 1;
            BaseLongVideoFragment.this.u();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements com.scwang.smartrefresh.layout.c.b {
        b() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public void b(@NonNull j jVar) {
            BaseLongVideoFragment.a(BaseLongVideoFragment.this);
            BaseLongVideoFragment.this.u();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements a.b {
        c() {
        }

        @Override // com.niming.baseadapter.a.b
        public void a(int i, int i2, int i3) {
            BaseLongVideoFragment.this.a(i, i2, i3);
        }
    }

    protected abstract void a(int i, int i2, int i3);

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void init() {
        super.init();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.C0 = arguments.getString("targetId");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.a
    public void j() {
        super.j();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    protected com.niming.baseadapter.b<VideoInfo2> t() {
        return null;
    }

    protected abstract void u();

    protected void v() {
        if (t() == null) {
            this.B0 = new g(this.q0);
        } else {
            this.B0 = t();
        }
        this.B0.setOnItemClickListener(new c());
        f fVar = new f(t.a(10.0f));
        fVar.b(false);
        fVar.d(false);
        this.recyclerView.setPadding(z0.a(10.0f), z0.a(10.0f), z0.a(10.0f), z0.a(10.0f));
        this.recyclerView.setBackgroundColor(getResources().getColor(R.color.main_color));
        this.recyclerView.addItemDecoration(fVar);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.recyclerView.setAdapter(this.B0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void w() {
        this.refreshLayout.a((d) new a());
        this.refreshLayout.a((com.scwang.smartrefresh.layout.c.b) new b());
    }

    public void x() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.getRecycledViewPool().b();
        }
    }

    public void y() {
        setStatusLoading(this.refreshLayout);
    }

    static /* synthetic */ int a(BaseLongVideoFragment baseLongVideoFragment) {
        int i = baseLongVideoFragment.w0;
        baseLongVideoFragment.w0 = i + 1;
        return i;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(View view) {
        super.a(view);
        w();
        v();
        y();
        u();
    }
}
