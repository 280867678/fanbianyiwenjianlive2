package com.niming.weipa.p274ui.profile.profile_home;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.profile.p281a.ProfileLikeAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.profile.profile_home.PersonalHomePageFragmentLikeFragment */
/* loaded from: classes2.dex */
public class PersonalHomePageFragmentLikeFragment extends AbstractC4808a {

    /* renamed from: j */
    private ProfileLikeAdapter f28319j;

    /* renamed from: k */
    private String f28320k;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_profile_like;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: b */
    static /* synthetic */ int m7320b(PersonalHomePageFragmentLikeFragment personalHomePageFragmentLikeFragment) {
        int i = personalHomePageFragmentLikeFragment.f26886h;
        personalHomePageFragmentLikeFragment.f26886h = i + 1;
        return i;
    }

    /* renamed from: e */
    static /* synthetic */ int m7316e(PersonalHomePageFragmentLikeFragment personalHomePageFragmentLikeFragment) {
        int i = personalHomePageFragmentLikeFragment.f26886h;
        personalHomePageFragmentLikeFragment.f26886h = i - 1;
        return i;
    }

    /* renamed from: b */
    public static PersonalHomePageFragmentLikeFragment m7319b(String str) {
        Bundle bundle = new Bundle();
        PersonalHomePageFragmentLikeFragment personalHomePageFragmentLikeFragment = new PersonalHomePageFragmentLikeFragment();
        bundle.putString("targetId", str);
        personalHomePageFragmentLikeFragment.setArguments(bundle);
        return personalHomePageFragmentLikeFragment;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo6871h() {
        super.mo6871h();
        this.f28320k = getArguments().getString("targetId");
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        this.f28319j = new ProfileLikeAdapter(this.f26512c);
        this.f28319j.m7443a(new ProfileLikeAdapter.AbstractC5218a() { // from class: com.niming.weipa.ui.profile.profile_home.PersonalHomePageFragmentLikeFragment.1
            @Override // com.niming.weipa.p274ui.profile.p281a.ProfileLikeAdapter.AbstractC5218a
            /* renamed from: a */
            public void mo7314a(VideoInfo2 videoInfo2, int i) {
            }
        });
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(1.5f));
        cVar.m6141a(false);
        cVar.m6140b(false);
        this.recyclerView.m32970a(cVar);
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.f26512c, 3));
        this.recyclerView.setAdapter(this.f28319j);
        this.refreshLayout.mo5928b(new OnRefreshListener() { // from class: com.niming.weipa.ui.profile.profile_home.PersonalHomePageFragmentLikeFragment.2
            @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5888a_(@NonNull RefreshLayout jVar) {
                PersonalHomePageFragmentLikeFragment.this.f26886h = 1;
                PersonalHomePageFragmentLikeFragment.this.m7315s();
            }
        });
        this.refreshLayout.mo5930b(new OnLoadMoreListener() { // from class: com.niming.weipa.ui.profile.profile_home.PersonalHomePageFragmentLikeFragment.3
            @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
            /* renamed from: a */
            public void mo5889a(@NonNull RefreshLayout jVar) {
                PersonalHomePageFragmentLikeFragment.m7320b(PersonalHomePageFragmentLikeFragment.this);
                PersonalHomePageFragmentLikeFragment.this.m7315s();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo6861f() {
        super.mo6861f();
        this.f26886h = 1;
        m7315s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m7315s() {
        HttpHelper2.m8877a().m8839e(this.f26886h, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.profile_home.PersonalHomePageFragmentLikeFragment.4
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getData(), VideoInfo2.class);
                    if (PersonalHomePageFragmentLikeFragment.this.f26886h == 1) {
                        PersonalHomePageFragmentLikeFragment.this.f28319j.replaceAll(b);
                    } else {
                        PersonalHomePageFragmentLikeFragment.this.f28319j.addAll(b);
                        if (ObjectUtils.m27083a((Collection) b)) {
                            PersonalHomePageFragmentLikeFragment.m7316e(PersonalHomePageFragmentLikeFragment.this);
                        }
                    }
                }
                if (PersonalHomePageFragmentLikeFragment.this.refreshLayout != null) {
                    PersonalHomePageFragmentLikeFragment.this.refreshLayout.mo5905q();
                    PersonalHomePageFragmentLikeFragment.this.refreshLayout.mo5907p();
                }
            }
        });
    }
}
