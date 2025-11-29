package com.niming.weipa.p274ui.profile.profile_home;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.lili.dwalulu.R;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.EventUtils;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.p274ui.profile.p281a.ProfileWorkAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: com.niming.weipa.ui.profile.profile_home.PersonalHomePageFragmentWorkFragment */
/* loaded from: classes2.dex */
public class PersonalHomePageFragmentWorkFragment extends AbstractC4808a {

    /* renamed from: j */
    private ProfileWorkAdapter f28326j;

    /* renamed from: k */
    private String f28327k;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: e */
    static /* synthetic */ int m7306e(PersonalHomePageFragmentWorkFragment personalHomePageFragmentWorkFragment) {
        int i = personalHomePageFragmentWorkFragment.f26886h;
        personalHomePageFragmentWorkFragment.f26886h = i + 1;
        return i;
    }

    /* renamed from: g */
    static /* synthetic */ int m7304g(PersonalHomePageFragmentWorkFragment personalHomePageFragmentWorkFragment) {
        int i = personalHomePageFragmentWorkFragment.f26886h;
        personalHomePageFragmentWorkFragment.f26886h = i - 1;
        return i;
    }

    /* renamed from: b */
    public static PersonalHomePageFragmentWorkFragment m7309b(String str) {
        Bundle bundle = new Bundle();
        PersonalHomePageFragmentWorkFragment personalHomePageFragmentWorkFragment = new PersonalHomePageFragmentWorkFragment();
        bundle.putString("targetId", str);
        personalHomePageFragmentWorkFragment.setArguments(bundle);
        return personalHomePageFragmentWorkFragment;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo6871h() {
        super.mo6871h();
        this.f28327k = getArguments().getString("targetId");
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        setStatusLoading(this.refreshLayout);
        this.f28326j = new ProfileWorkAdapter(this.f26512c);
        this.f28326j.m7440a(new ProfileWorkAdapter.AbstractC5220a() { // from class: com.niming.weipa.ui.profile.profile_home.PersonalHomePageFragmentWorkFragment.1
            @Override // com.niming.weipa.p274ui.profile.p281a.ProfileWorkAdapter.AbstractC5220a
            /* renamed from: a */
            public void mo7302a(PostWork postWork, int i) {
            }

            @Override // com.niming.weipa.p274ui.profile.p281a.ProfileWorkAdapter.AbstractC5220a
            /* renamed from: b */
            public void mo7300b(VideoInfo2 videoInfo2, int i) {
            }

            @Override // com.niming.weipa.p274ui.profile.p281a.ProfileWorkAdapter.AbstractC5220a
            /* renamed from: a */
            public void mo7301a(VideoInfo2 videoInfo2, int i) {
                VideoListActivity.m8042a((Context) PersonalHomePageFragmentWorkFragment.this.f26512c, (ArrayList<VideoInfo2>) PersonalHomePageFragmentWorkFragment.this.f28326j.getData(), i, PersonalHomePageFragmentWorkFragment.this.f26886h + 1, true);
            }
        });
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(1.5f));
        cVar.m6141a(false);
        cVar.m6140b(false);
        this.recyclerView.m32970a(cVar);
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.f26512c, 3));
        this.recyclerView.setAdapter(this.f28326j);
        this.refreshLayout.mo5928b(new OnRefreshListener() { // from class: com.niming.weipa.ui.profile.profile_home.PersonalHomePageFragmentWorkFragment.2
            @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5888a_(@NonNull RefreshLayout jVar) {
                PersonalHomePageFragmentWorkFragment.this.f26886h = 1;
                PersonalHomePageFragmentWorkFragment.this.m7303s();
            }
        });
        this.refreshLayout.mo5930b(new OnLoadMoreListener() { // from class: com.niming.weipa.ui.profile.profile_home.PersonalHomePageFragmentWorkFragment.3
            @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
            /* renamed from: a */
            public void mo5889a(@NonNull RefreshLayout jVar) {
                PersonalHomePageFragmentWorkFragment.m7306e(PersonalHomePageFragmentWorkFragment.this);
                PersonalHomePageFragmentWorkFragment.this.m7303s();
            }
        });
        m7303s();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo6861f() {
        super.mo6861f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m7303s() {
        HttpHelper2.m8877a().m8858b(this.f26886h, this.f28327k, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.profile_home.PersonalHomePageFragmentWorkFragment.4
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getDataStr("data"), VideoInfo2.class);
                    if (b != null) {
                        EventUtils.m9790c(new RefreshEvent(15, result.getDataStr(FileDownloadModel.f25364j)));
                        if (PersonalHomePageFragmentWorkFragment.this.f26886h == 1) {
                            PersonalHomePageFragmentWorkFragment.this.f28326j.replaceAll(b);
                        } else {
                            PersonalHomePageFragmentWorkFragment.this.f28326j.addAll(b);
                            if (ObjectUtils.m27083a((Collection) b)) {
                                PersonalHomePageFragmentWorkFragment.m7304g(PersonalHomePageFragmentWorkFragment.this);
                            }
                        }
                    } else {
                        return;
                    }
                }
                PersonalHomePageFragmentWorkFragment.this.setStatusComplete();
                if (PersonalHomePageFragmentWorkFragment.this.refreshLayout != null) {
                    PersonalHomePageFragmentWorkFragment.this.refreshLayout.mo5905q();
                    PersonalHomePageFragmentWorkFragment.this.refreshLayout.mo5907p();
                }
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m7313a(RefreshEvent refreshEvent) {
        if (refreshEvent.isCode(11)) {
            this.f26886h = 1;
            m7303s();
        }
    }
}
