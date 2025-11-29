package com.niming.weipa.ui.profile.profile_home;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.t;
import com.niming.baseadapter.a;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.profile.adapter.p;
import com.niming.weipa.widget.f;
import com.scwang.smartrefresh.layout.b.j;
import com.scwang.smartrefresh.layout.c.d;
import com.wechat.zeroone_twenty_five_0125.R;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes2.dex */
public abstract class BaseShortVideoFragment extends com.niming.weipa.base.a {
    protected com.niming.baseadapter.b B0;
    protected String C0;
    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    public XRefreshLayout refreshLayout;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements a.b {
        a() {
        }

        @Override // com.niming.baseadapter.a.b
        public void a(int i, int i2, int i3) {
            BaseShortVideoFragment.this.a(i, i2, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements d {
        b() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public void a(@NonNull j jVar) {
            ((com.niming.weipa.base.a) BaseShortVideoFragment.this).w0 = 1;
            BaseShortVideoFragment.this.u();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements com.scwang.smartrefresh.layout.c.b {
        c() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public void b(@NonNull j jVar) {
            BaseShortVideoFragment.a(BaseShortVideoFragment.this);
            BaseShortVideoFragment.this.u();
        }
    }

    private void x() {
        if (t() == null) {
            this.B0 = new p(this.q0);
        } else {
            this.B0 = t();
        }
        this.B0.setOnItemClickListener(new a());
        f fVar = new f(t.a(9.0f));
        fVar.b(true);
        fVar.d(true);
        this.recyclerView.setBackgroundColor(getResources().getColor(R.color.main_color));
        this.recyclerView.addItemDecoration(fVar);
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.q0, 2));
        this.recyclerView.setAdapter(this.B0);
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

    /* JADX INFO: Access modifiers changed from: protected */
    public void v() {
        this.refreshLayout.setBackgroundColor(getResources().getColor(R.color.main_color));
        this.refreshLayout.a((d) new b());
        this.refreshLayout.a((com.scwang.smartrefresh.layout.c.b) new c());
    }

    public void w() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.getRecycledViewPool().b();
        }
    }

    static /* synthetic */ int a(BaseShortVideoFragment baseShortVideoFragment) {
        int i = baseShortVideoFragment.w0;
        baseShortVideoFragment.w0 = i + 1;
        return i;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(View view) {
        super.a(view);
        setStatusLoading(this.refreshLayout);
        v();
        x();
        u();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void a(RefreshEvent refreshEvent) {
        if (refreshEvent.isCode(11)) {
            this.w0 = 1;
            u();
        }
    }
}
