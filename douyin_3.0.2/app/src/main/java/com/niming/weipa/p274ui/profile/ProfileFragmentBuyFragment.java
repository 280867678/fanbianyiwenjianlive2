package com.niming.weipa.p274ui.profile;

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
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper;
import com.niming.weipa.p274ui.profile.model.MyBuyNumBus;
import com.niming.weipa.p274ui.profile.p281a.ProfileBuyVideoAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.profile.ProfileFragmentBuyFragment */
/* loaded from: classes2.dex */
public class ProfileFragmentBuyFragment extends AbstractC4808a {

    /* renamed from: j */
    private ProfileBuyVideoAdapter f28200j;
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

    /* renamed from: b */
    static /* synthetic */ int m7537b(ProfileFragmentBuyFragment profileFragmentBuyFragment) {
        int i = profileFragmentBuyFragment.f26886h;
        profileFragmentBuyFragment.f26886h = i + 1;
        return i;
    }

    /* renamed from: d */
    static /* synthetic */ int m7535d(ProfileFragmentBuyFragment profileFragmentBuyFragment) {
        int i = profileFragmentBuyFragment.f26886h;
        profileFragmentBuyFragment.f26886h = i - 1;
        return i;
    }

    /* renamed from: s */
    public static ProfileFragmentBuyFragment m7533s() {
        Bundle bundle = new Bundle();
        ProfileFragmentBuyFragment profileFragmentBuyFragment = new ProfileFragmentBuyFragment();
        profileFragmentBuyFragment.setArguments(bundle);
        return profileFragmentBuyFragment;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        this.f28200j = new ProfileBuyVideoAdapter(this.f26512c);
        this.f28200j.m7446a(new ProfileBuyVideoAdapter.AbstractC5216a() { // from class: com.niming.weipa.ui.profile.ProfileFragmentBuyFragment.1
            @Override // com.niming.weipa.p274ui.profile.p281a.ProfileBuyVideoAdapter.AbstractC5216a
            /* renamed from: a */
            public void mo7445a(VideoInfo videoInfo, int i) {
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < ProfileFragmentBuyFragment.this.f28200j.getData().size(); i2++) {
                    arrayList.add(ProfileFragmentBuyFragment.this.f28200j.getData().get(i2));
                }
            }
        });
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(1.5f));
        cVar.m6141a(false);
        cVar.m6140b(false);
        this.recyclerView.m32970a(cVar);
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.f26512c, 3));
        this.recyclerView.setAdapter(this.f28200j);
        this.refreshLayout.mo5928b(new OnRefreshListener() { // from class: com.niming.weipa.ui.profile.ProfileFragmentBuyFragment.2
            @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5888a_(@NonNull RefreshLayout jVar) {
                ProfileFragmentBuyFragment.this.f26886h = 1;
                ProfileFragmentBuyFragment.this.m7532t();
            }
        });
        this.refreshLayout.mo5930b(new OnLoadMoreListener() { // from class: com.niming.weipa.ui.profile.ProfileFragmentBuyFragment.3
            @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
            /* renamed from: a */
            public void mo5889a(@NonNull RefreshLayout jVar) {
                ProfileFragmentBuyFragment.m7537b(ProfileFragmentBuyFragment.this);
                ProfileFragmentBuyFragment.this.m7532t();
            }
        });
    }

    @Override // com.niming.weipa.base.AbstractC4808a
    /* renamed from: p */
    public void mo7534p() {
        super.mo7534p();
        m7532t();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo6861f() {
        super.mo6861f();
        m7532t();
    }

    /* renamed from: t */
    public void m7532t() {
        HttpHelper.m9008a().m8919l(m9135m().getId(), this.f26886h, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.ProfileFragmentBuyFragment.4
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getResultStr("data"), VideoInfo.class);
                    EventUtils.m9790c(new RefreshEvent(23, new MyBuyNumBus(result.getResultStr(FileDownloadModel.f25364j))));
                    if (ProfileFragmentBuyFragment.this.f26886h != 1) {
                        ProfileFragmentBuyFragment.this.f28200j.addAll(b);
                        if (ObjectUtils.m27083a((Collection) b)) {
                            ProfileFragmentBuyFragment.m7535d(ProfileFragmentBuyFragment.this);
                        }
                    } else if (ProfileFragmentBuyFragment.this.f28200j != null) {
                        ProfileFragmentBuyFragment.this.f28200j.replaceAll(b);
                    } else {
                        return;
                    }
                }
                if (ProfileFragmentBuyFragment.this.refreshLayout != null) {
                    ProfileFragmentBuyFragment.this.refreshLayout.mo5905q();
                    ProfileFragmentBuyFragment.this.refreshLayout.mo5907p();
                }
            }
        });
    }
}
