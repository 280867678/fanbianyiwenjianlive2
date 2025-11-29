package com.niming.weipa.ui.profile.profile_home;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.k0;
import com.blankj.utilcode.util.t;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.ui.profile.adapter.n;
import com.niming.weipa.widget.f;
import com.scwang.smartrefresh.layout.b.j;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes2.dex */
public class PersonalHomePageFragmentWorkFragment extends com.niming.weipa.base.a {
    private n B0;
    private String C0;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;

    /* loaded from: classes2.dex */
    class a implements n.b {
        a() {
        }

        @Override // com.niming.weipa.ui.profile.adapter.n.b
        public void a(PostWork postWork, int i) {
        }

        @Override // com.niming.weipa.ui.profile.adapter.n.b
        public void a(VideoInfo2 videoInfo2, int i) {
            VideoListActivity.a((Context) ((com.niming.framework.base.a) PersonalHomePageFragmentWorkFragment.this).q0, (ArrayList<VideoInfo2>) PersonalHomePageFragmentWorkFragment.this.B0.getData(), i, ((com.niming.weipa.base.a) PersonalHomePageFragmentWorkFragment.this).w0 + 1, true);
        }

        @Override // com.niming.weipa.ui.profile.adapter.n.b
        public void b(VideoInfo2 videoInfo2, int i) {
        }
    }

    /* loaded from: classes2.dex */
    class b implements com.scwang.smartrefresh.layout.c.d {
        b() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public void a(@NonNull j jVar) {
            ((com.niming.weipa.base.a) PersonalHomePageFragmentWorkFragment.this).w0 = 1;
            PersonalHomePageFragmentWorkFragment.this.t();
        }
    }

    /* loaded from: classes2.dex */
    class c implements com.scwang.smartrefresh.layout.c.b {
        c() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public void b(@NonNull j jVar) {
            PersonalHomePageFragmentWorkFragment.e(PersonalHomePageFragmentWorkFragment.this);
            PersonalHomePageFragmentWorkFragment.this.t();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d extends com.niming.weipa.e.a {
        d() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                List a2 = g.a(result.getDataStr("data"), VideoInfo2.class);
                if (a2 != null) {
                    com.niming.framework.b.d.b(new RefreshEvent(15, result.getDataStr(FileDownloadModel.J0)));
                    if (((com.niming.weipa.base.a) PersonalHomePageFragmentWorkFragment.this).w0 == 1) {
                        PersonalHomePageFragmentWorkFragment.this.B0.replaceAll(a2);
                    } else {
                        PersonalHomePageFragmentWorkFragment.this.B0.addAll(a2);
                        if (k0.a((Collection) a2)) {
                            PersonalHomePageFragmentWorkFragment.g(PersonalHomePageFragmentWorkFragment.this);
                        }
                    }
                } else {
                    return;
                }
            }
            PersonalHomePageFragmentWorkFragment.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = PersonalHomePageFragmentWorkFragment.this.refreshLayout;
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
                PersonalHomePageFragmentWorkFragment.this.refreshLayout.b();
            }
        }
    }

    static /* synthetic */ int e(PersonalHomePageFragmentWorkFragment personalHomePageFragmentWorkFragment) {
        int i = personalHomePageFragmentWorkFragment.w0;
        personalHomePageFragmentWorkFragment.w0 = i + 1;
        return i;
    }

    static /* synthetic */ int g(PersonalHomePageFragmentWorkFragment personalHomePageFragmentWorkFragment) {
        int i = personalHomePageFragmentWorkFragment.w0;
        personalHomePageFragmentWorkFragment.w0 = i - 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        com.niming.weipa.e.c.b().d(this.w0, this.C0, new d());
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void init() {
        super.init();
        this.C0 = getArguments().getString("targetId");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.a
    public void j() {
        super.j();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public static PersonalHomePageFragmentWorkFragment b(String str) {
        Bundle bundle = new Bundle();
        PersonalHomePageFragmentWorkFragment personalHomePageFragmentWorkFragment = new PersonalHomePageFragmentWorkFragment();
        bundle.putString("targetId", str);
        personalHomePageFragmentWorkFragment.setArguments(bundle);
        return personalHomePageFragmentWorkFragment;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(View view) {
        super.a(view);
        setStatusLoading(this.refreshLayout);
        this.B0 = new n(this.q0);
        this.B0.a(new a());
        f fVar = new f(t.a(1.5f));
        fVar.b(false);
        fVar.d(false);
        this.recyclerView.addItemDecoration(fVar);
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.q0, 3));
        this.recyclerView.setAdapter(this.B0);
        this.refreshLayout.a((com.scwang.smartrefresh.layout.c.d) new b());
        this.refreshLayout.a((com.scwang.smartrefresh.layout.c.b) new c());
        t();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void a(RefreshEvent refreshEvent) {
        if (refreshEvent.isCode(11)) {
            this.w0 = 1;
            t();
        }
    }
}
