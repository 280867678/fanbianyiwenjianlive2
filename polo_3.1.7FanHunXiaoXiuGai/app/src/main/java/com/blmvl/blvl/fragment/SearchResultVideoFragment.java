package com.blmvl.blvl.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.lzy.okgo.model.HttpParams;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p107e.SearchVideoListVHDelegate;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.RecyclerViewHelper;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.ApiUrlUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import org1.greenrobot.eventbus.EventBus;
import org1.greenrobot.eventbus.Subscribe;

/* loaded from: classes.dex */
public class SearchResultVideoFragment extends AbsLazyFragment {

    /* renamed from: e */
    public String f1351e;

    /* renamed from: f */
    public RecyclerViewHelper f1352f;

    /* renamed from: com.blmvl.blvl.fragment.SearchResultVideoFragment$a */
    /* loaded from: classes.dex */
    public class C0777a extends RecyclerViewHelper {
        public C0777a(Context context, View view) {
            super(context, view);
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: a */
        public List mo9379a(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return JSON.parseArray(JSON.parseObject(str).getString(LitePalParser.NODE_LIST), VideoBean.class);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return new ArrayList();
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public VHDelegateImpl mo9376b(int i) {
            return new SearchVideoListVHDelegate(SearchResultVideoFragment.this.f1351e);
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: c */
        public int mo9374c() {
            return R.layout.item_video_mid_video_default;
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: p */
        public String mo9357p() {
            return "getSearchVideoList";
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public String mo9377b() {
            return ApiUrlUtil.m9219a("/api/search/mv");
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: a */
        public void mo9381a(HttpParams httpParams) {
            super.mo9381a(httpParams);
            httpParams.put("kwy", SearchResultVideoFragment.this.f1351e, new boolean[0]);
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f1351e = arguments.getString("keyword");
            this.f1352f = new C0777a(getContext(), view);
            EventBus.m309d().m310c(this);
            LogUtil.m9410a("BL_SEARCH_RESULT_VIDEO_PAGE");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        try {
            BaseListViewAdapter h = this.f1352f.m9365h();
            ArrayList arrayList = (ArrayList) h.getItems();
            if (!(arrayList == null || arrayList.isEmpty())) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (arrayList.get(i) != null && ((VideoBean) arrayList.get(i)).getId() == changeVideoEvent.getVid()) {
                        h.setItem(i, changeVideoEvent.getItem());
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
        if (ObjUtil.m9224a(this.f1352f)) {
            this.f1352f.m9392C();
        }
        EventBus.m309d().m308d(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            BaseListViewAdapter h = this.f1352f.m9365h();
            if (!(h == null || h.getItems().isEmpty())) {
                for (int i = 0; i < h.getItems().size(); i++) {
                    VideoBean videoBean = (VideoBean) h.getItems().get(i);
                    if (videoBean != null && videoBean.getUser().getUid() == followEvent.getToUid()) {
                        videoBean.getUser().setIs_attention(followEvent.getIsAttention());
                        h.notifyItemChanged(i);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        if (ObjUtil.m9224a(this.f1352f)) {
            this.f1352f.m9390E();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPositionChangeEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == 1) {
                int position = positionChangeEvent.getPosition();
                if (ObjUtil.m9224a(this.f1352f)) {
                    this.f1352f.m9360m().smoothScrollToPosition(position);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.layout_abs_recyclerview_list;
    }

    /* renamed from: a */
    public static SearchResultVideoFragment m20306a(String str) {
        SearchResultVideoFragment searchResultVideoFragment = new SearchResultVideoFragment();
        Bundle bundle = new Bundle();
        bundle.putString("keyword", str);
        searchResultVideoFragment.setArguments(bundle);
        return searchResultVideoFragment;
    }
}
