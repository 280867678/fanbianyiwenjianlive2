package com.niming.weipa.p298ui.profile.profile_home;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.p298ui.profile.adapter.ProfileWorkAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: com.niming.weipa.ui.profile.profile_home.PersonalHomePageFragmentWorkFragment */
/* loaded from: classes2.dex */
public class PersonalHomePageFragmentWorkFragment extends AbstractC5212a {

    /* renamed from: j */
    private ProfileWorkAdapter f31435j;

    /* renamed from: k */
    private String f31436k;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: e */
    static /* synthetic */ int m8144e(PersonalHomePageFragmentWorkFragment personalHomePageFragmentWorkFragment) {
        int i = personalHomePageFragmentWorkFragment.f29122h;
        personalHomePageFragmentWorkFragment.f29122h = i + 1;
        return i;
    }

    /* renamed from: g */
    static /* synthetic */ int m8142g(PersonalHomePageFragmentWorkFragment personalHomePageFragmentWorkFragment) {
        int i = personalHomePageFragmentWorkFragment.f29122h;
        personalHomePageFragmentWorkFragment.f29122h = i - 1;
        return i;
    }

    /* renamed from: b */
    public static PersonalHomePageFragmentWorkFragment m8147b(String str) {
        Bundle bundle = new Bundle();
        PersonalHomePageFragmentWorkFragment personalHomePageFragmentWorkFragment = new PersonalHomePageFragmentWorkFragment();
        bundle.putString("targetId", str);
        personalHomePageFragmentWorkFragment.setArguments(bundle);
        return personalHomePageFragmentWorkFragment;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
        super.mo7810h();
        this.f31436k = getArguments().getString("targetId");
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(View view) {
        super.mo6934a(view);
        setStatusLoading(this.refreshLayout);
        this.f31435j = new ProfileWorkAdapter(this.f28719c);
        this.f31435j.m8312a(new ProfileWorkAdapter.AbstractC6052a() { // from class: com.niming.weipa.ui.profile.profile_home.PersonalHomePageFragmentWorkFragment.1
            @Override // com.niming.weipa.p298ui.profile.adapter.ProfileWorkAdapter.AbstractC6052a
            /* renamed from: a */
            public void mo8140a(PostWork postWork, int i) {
            }

            @Override // com.niming.weipa.p298ui.profile.adapter.ProfileWorkAdapter.AbstractC6052a
            /* renamed from: b */
            public void mo8138b(VideoInfo2 videoInfo2, int i) {
            }

            @Override // com.niming.weipa.p298ui.profile.adapter.ProfileWorkAdapter.AbstractC6052a
            /* renamed from: a */
            public void mo8139a(VideoInfo2 videoInfo2, int i) {
                VideoListActivity.m9157a((Context) PersonalHomePageFragmentWorkFragment.this.f28719c, (ArrayList<VideoInfo2>) PersonalHomePageFragmentWorkFragment.this.f31435j.getData(), i, PersonalHomePageFragmentWorkFragment.this.f29122h + 1, true);
            }
        });
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(1.5f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        this.recyclerView.addItemDecoration(fVar);
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.f28719c, 3));
        this.recyclerView.setAdapter(this.f31435j);
        this.refreshLayout.mo5849b(new OnRefreshListener() { // from class: com.niming.weipa.ui.profile.profile_home.PersonalHomePageFragmentWorkFragment.2
            @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5809a_(@NonNull RefreshLayout jVar) {
                PersonalHomePageFragmentWorkFragment.this.f29122h = 1;
                PersonalHomePageFragmentWorkFragment.this.m8141r();
            }
        });
        this.refreshLayout.mo5851b(new AbstractC6691b() { // from class: com.niming.weipa.ui.profile.profile_home.PersonalHomePageFragmentWorkFragment.3
            @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
            /* renamed from: a */
            public void mo5810a(@NonNull RefreshLayout jVar) {
                PersonalHomePageFragmentWorkFragment.m8144e(PersonalHomePageFragmentWorkFragment.this);
                PersonalHomePageFragmentWorkFragment.this.m8141r();
            }
        });
        m8141r();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo7246f() {
        super.mo7246f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m8141r() {
        HttpHelper2.m11293a().m11254b(this.f29122h, this.f31436k, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.profile_home.PersonalHomePageFragmentWorkFragment.4
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m12168b(result.getDataStr("data"), VideoInfo2.class);
                    if (b != null) {
                        EventUtils.m12180c(new RefreshEvent(15, result.getDataStr(FileDownloadModel.f27548j)));
                        if (PersonalHomePageFragmentWorkFragment.this.f29122h == 1) {
                            PersonalHomePageFragmentWorkFragment.this.f31435j.replaceAll(b);
                        } else {
                            PersonalHomePageFragmentWorkFragment.this.f31435j.addAll(b);
                            if (ObjectUtils.m30709a((Collection) b)) {
                                PersonalHomePageFragmentWorkFragment.m8142g(PersonalHomePageFragmentWorkFragment.this);
                            }
                        }
                    } else {
                        return;
                    }
                }
                PersonalHomePageFragmentWorkFragment.this.setStatusComplete();
                if (PersonalHomePageFragmentWorkFragment.this.refreshLayout != null) {
                    PersonalHomePageFragmentWorkFragment.this.refreshLayout.mo5826q();
                    PersonalHomePageFragmentWorkFragment.this.refreshLayout.mo5828p();
                }
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m8151a(RefreshEvent refreshEvent) {
        if (refreshEvent.isCode(11)) {
            this.f29122h = 1;
            m8141r();
        }
    }
}
