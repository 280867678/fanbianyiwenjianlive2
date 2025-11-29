package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.HotVideoListAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.blmvl.blvl.fragment.HotVideoRankListFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.JumpUtil;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;
import p522h.p523a.p524a.EventBus;
import p522h.p523a.p524a.Subscribe;

/* loaded from: classes.dex */
public class HotVideoRankListFragment extends AbsLazyFragment implements OnRefreshListener, BaseListViewAdapter.AbstractC0888a<VideoBean> {

    /* renamed from: e */
    public RecyclerView f1202e;

    /* renamed from: f */
    public SmartRefreshLayout f1203f;

    /* renamed from: g */
    public MultipleStatusLayout f1204g;

    /* renamed from: h */
    public String f1205h;

    /* renamed from: i */
    public HotVideoListAdapter f1206i;

    /* renamed from: j */
    public int f1207j;

    /* renamed from: k */
    public int f1208k;

    /* renamed from: com.blmvl.blvl.fragment.HotVideoRankListFragment$a */
    /* loaded from: classes.dex */
    public class C0759a extends HttpCallback {
        public C0759a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            HotVideoRankListFragment.this.f1203f.m18524d();
            if (HotVideoRankListFragment.this.f1206i.getItemCount() == 0) {
                HotVideoRankListFragment.this.f1204g.m20128d();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            HotVideoRankListFragment.this.f1203f.m18524d();
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(HotVideoRankListFragment.this.getContext(), str);
            }
            if (HotVideoRankListFragment.this.f1206i.getItemCount() == 0) {
                HotVideoRankListFragment.this.f1204g.m20128d();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            HotVideoRankListFragment.this.f1203f.m18524d();
            if (HotVideoRankListFragment.this.f1206i.getItemCount() == 0) {
                HotVideoRankListFragment.this.f1204g.m20124f();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                HotVideoRankListFragment.this.f1203f.m18524d();
                if (!TextUtils.isEmpty(str)) {
                    HotVideoRankListFragment.this.f1206i.refreshAddItems(JSON.parseArray(str, VideoBean.class));
                }
                if (HotVideoRankListFragment.this.f1206i.getItemCount() == 0) {
                    HotVideoRankListFragment.this.f1204g.m20131c();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i = arguments.getInt("key_type", 1);
            this.f1208k = arguments.getInt("key_load_method", 2);
            if (i == 1) {
                this.f1205h = "/api/topvideo/play";
                this.f1207j = 8;
            } else if (i == 2) {
                this.f1205h = "/api/topvideo/sale";
                this.f1207j = 9;
            }
            EventBus.m309d().m310c(this);
            this.f1202e = (RecyclerView) view.findViewById(R.id.recyclerView);
            this.f1203f = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
            this.f1204g = (MultipleStatusLayout) view.findViewById(R.id.multipleStatusLayout);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(1);
            this.f1202e.setLayoutManager(linearLayoutManager);
            this.f1203f.m18540a(SmartRefreshLayoutUtil.m9579b(getContext()));
            this.f1203f.m18537a(this);
            this.f1206i = new HotVideoListAdapter();
            this.f1206i.setOnItemClickListener(this);
            this.f1202e.setAdapter(this.f1206i);
            this.f1204g.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.g.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    HotVideoRankListFragment.this.m20438b(view2);
                }
            });
            if (this.f1208k == 2) {
                this.f1203f.m18551a();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onChangePositionEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == this.f1207j) {
                this.f1202e.smoothScrollToPosition(positionChangeEvent.getPosition());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        ArrayList arrayList;
        try {
            if (!(this.f1206i == null || (arrayList = (ArrayList) this.f1206i.getItems()) == null || arrayList.isEmpty())) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (arrayList.get(i) != null && ((VideoBean) arrayList.get(i)).getId() == changeVideoEvent.getVid()) {
                        this.f1206i.setItem(i, changeVideoEvent.getItem());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
        HttpUtil.m9735b(this.f1205h);
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        if (this.f1208k == 1) {
            this.f1203f.m18551a();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_hot_video_rank_list;
    }

    /* renamed from: b */
    public /* synthetic */ void m20438b(View view) {
        SmartRefreshLayout smartRefreshLayout = this.f1203f;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m18551a();
        }
    }

    /* renamed from: a */
    public static HotVideoRankListFragment m20440a(int i, int i2) {
        HotVideoRankListFragment hotVideoRankListFragment = new HotVideoRankListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_type", i);
        bundle.putInt("key_load_method", i2);
        hotVideoRankListFragment.setArguments(bundle);
        return hotVideoRankListFragment;
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(RefreshLayout jVar) {
        this.f1204g.m20141a();
        HttpUtil.m9760a(this.f1205h, new C0759a());
    }

    /* renamed from: b */
    public void mo9802a(View view, VideoBean videoBean, int i) {
        try {
            if (ObjUtil.m9224a(videoBean)) {
                JumpUtil.m9417a().m9414a(getContext(), videoBean.getId());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
