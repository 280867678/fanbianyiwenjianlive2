package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.VideoCreatorRankAdapter;
import com.blmvl.blvl.bean.VideoCreatorBean;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.fragment.VideoCreatorRankInnerFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;
import p522h.p523a.p524a.EventBus;
import p522h.p523a.p524a.Subscribe;

/* loaded from: classes.dex */
public class VideoCreatorRankInnerFragment extends AbsLazyFragment implements OnRefreshListener {

    /* renamed from: e */
    public RecyclerView f1378e;

    /* renamed from: f */
    public SmartRefreshLayout f1379f;

    /* renamed from: g */
    public MultipleStatusLayout f1380g;

    /* renamed from: h */
    public VideoCreatorRankAdapter f1381h;

    /* renamed from: i */
    public boolean f1382i = false;

    /* renamed from: j */
    public int f1383j;

    /* renamed from: k */
    public String f1384k;

    /* renamed from: com.blmvl.blvl.fragment.VideoCreatorRankInnerFragment$a */
    /* loaded from: classes.dex */
    public class C0786a extends HttpCallback {
        public C0786a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            VideoCreatorRankInnerFragment.this.m20265v();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            VideoCreatorRankInnerFragment.this.m20265v();
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(VideoCreatorRankInnerFragment.this.getContext(), str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            VideoCreatorRankInnerFragment.this.m20265v();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                VideoCreatorRankInnerFragment.this.m20265v();
                List<VideoCreatorBean> parseArray = JSON.parseArray(str, VideoCreatorBean.class);
                if (!(parseArray == null || parseArray.isEmpty())) {
                    for (VideoCreatorBean videoCreatorBean : parseArray) {
                        videoCreatorBean.setViewRenderType(VideoCreatorRankInnerFragment.this.f1383j);
                    }
                    VideoCreatorRankInnerFragment.this.f1381h.refreshAddItems(parseArray);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        if (getArguments() != null) {
            this.f1383j = getArguments().getInt("out_type", 1);
            this.f1384k = getArguments().getString("in_type", ConstantUtils.TOP_DAY);
            this.f1379f = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
            this.f1379f.m18540a(SmartRefreshLayoutUtil.m9580a(getContext(), R.mipmap.icon_down_arrow_white, R.color.white, R.color.transparent));
            this.f1379f.m18537a(this);
            this.f1379f.m18522d(false);
            this.f1378e = (RecyclerView) view.findViewById(R.id.recyclerView);
            this.f1378e.setItemAnimator(new DefaultItemAnimator());
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(1);
            this.f1378e.setLayoutManager(linearLayoutManager);
            this.f1381h = new VideoCreatorRankAdapter();
            this.f1378e.setAdapter(this.f1381h);
            this.f1380g = (MultipleStatusLayout) view.findViewById(R.id.multipleStatusLayout);
            this.f1380g.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.g.e0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    VideoCreatorRankInnerFragment.this.m20268b(view2);
                }
            });
            EventBus.m309d().m310c(this);
        }
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            if (!(this.f1381h == null || this.f1381h.getItems().isEmpty())) {
                for (int i = 0; i < this.f1381h.getItems().size(); i++) {
                    VideoCreatorBean videoCreatorBean = (VideoCreatorBean) this.f1381h.getItems().get(i);
                    if (videoCreatorBean != null && videoCreatorBean.getUid() == followEvent.getToUid()) {
                        videoCreatorBean.setIs_attention(followEvent.getIsAttention());
                        this.f1381h.notifyItemChanged(i);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        try {
            if (this.f1379f != null) {
                this.f1379f.m18551a();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_rank_inner;
    }

    /* renamed from: v */
    public final void m20265v() {
        try {
            this.f1382i = false;
            this.f1379f.m18524d();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: w */
    public final void m20264w() {
        int i = this.f1383j;
        HttpUtil.m9756a(i == 1 ? "/api/Topcreator/like" : i == 2 ? "/api/Topcreator/up" : i == 3 ? "/api/Topcreator/income" : "", this.f1384k, new C0786a());
    }

    /* renamed from: x */
    public final void m20263x() {
        if (!this.f1382i) {
            this.f1382i = true;
            m20264w();
        }
    }

    /* renamed from: b */
    public static VideoCreatorRankInnerFragment m20269b(int i, String str) {
        VideoCreatorRankInnerFragment videoCreatorRankInnerFragment = new VideoCreatorRankInnerFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("out_type", i);
        bundle.putString("in_type", str);
        videoCreatorRankInnerFragment.setArguments(bundle);
        return videoCreatorRankInnerFragment;
    }

    /* renamed from: b */
    public /* synthetic */ void m20268b(View view) {
        SmartRefreshLayout smartRefreshLayout = this.f1379f;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m18551a();
        }
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(RefreshLayout jVar) {
        m20263x();
    }
}
