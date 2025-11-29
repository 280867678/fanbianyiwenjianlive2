package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.util.GridSpacingItemDecoration;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p107e.BoughtVideoVHDelegate;
import p067e.p103c.p104a.p113k.JumpUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import org1.greenrobot.eventbus.EventBus;
import org1.greenrobot.eventbus.Subscribe;

/* loaded from: classes.dex */
public class BoughtVideoListFragment extends AbsLazyListFragment<VideoBean> {

    /* renamed from: com.blmvl.blvl.fragment.BoughtVideoListFragment$a */
    /* loaded from: classes.dex */
    public class C0744a implements BaseListViewAdapter.AbstractC0888a<VideoBean> {
        public C0744a() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9802a(View view, VideoBean videoBean, int i) {
            try {
                if (ObjUtil.m9224a(videoBean)) {
                    JumpUtil.m9417a().m9414a(BoughtVideoListFragment.this.getContext(), videoBean.getId());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static BoughtVideoListFragment newInstance() {
        BoughtVideoListFragment boughtVideoListFragment = new BoughtVideoListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_load_method", 1);
        boughtVideoListFragment.setArguments(bundle);
        return boughtVideoListFragment;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: A */
    public RecyclerView.LayoutManager mo20312A() {
        return new GridLayoutManager(getContext(), 2);
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: I */
    public String mo20298I() {
        return "getBoughtVideoData";
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: a */
    public List<VideoBean> mo20295a(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject parseObject = JSON.parseObject(str);
                if (parseObject.containsKey(LitePalParser.NODE_LIST)) {
                    String string = parseObject.getString(LitePalParser.NODE_LIST);
                    if (!TextUtils.isEmpty(string)) {
                        return JSON.parseArray(string, VideoBean.class);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: b */
    public VHDelegateImpl<VideoBean> mo20294b(int i) {
        return new BoughtVideoVHDelegate();
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment, com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        super.initView(view);
        try {
            if (this.f1121k != null) {
                this.f1121k.setOnItemClickListener(new C0744a());
            }
            EventBus.m309d().m310c(this);
            LogUtil.m9410a("BL_BOUGHT_COIN_VIDEO_LIST_PAGE");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        ArrayList arrayList;
        try {
            if (!(this.f1121k == null || (arrayList = (ArrayList) this.f1121k.getItems()) == null || arrayList.isEmpty())) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (arrayList.get(i) != null && ((VideoBean) arrayList.get(i)).getId() == changeVideoEvent.getVid()) {
                        this.f1121k.setItem(i, changeVideoEvent.getItem());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment, android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            if (!(this.f1121k == null || this.f1121k.getItems().isEmpty())) {
                for (int i = 0; i < this.f1121k.getItems().size(); i++) {
                    VideoBean videoBean = (VideoBean) this.f1121k.getItems().get(i);
                    if (videoBean != null && videoBean.getUser().getUid() == followEvent.getToUid()) {
                        videoBean.getUser().setIs_attention(followEvent.getIsAttention());
                        this.f1121k.notifyItemChanged(i);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPositionChangeEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == 5) {
                this.f1118h.smoothScrollToPosition(positionChangeEvent.getPosition());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: w */
    public String mo20289w() {
        return "/api/ChargeVideo/maiguo";
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: x */
    public RecyclerView.ItemDecoration mo20418x() {
        return new GridSpacingItemDecoration(2, DpUtil.m9101a(getContext(), 10), true, true, true);
    }
}
