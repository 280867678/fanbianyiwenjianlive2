package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.ChangeVideoListEvent;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.comod.baselib.list.BaseListViewAdapter;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p107e.VideoBigCoverVHDelegate;
import p067e.p103c.p104a.p113k.JumpUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.ObjUtil;
import org1.greenrobot.eventbus.EventBus;
import org1.greenrobot.eventbus.Subscribe;

/* loaded from: classes.dex */
public class DiscoverVideoListFragment extends AbsLazyListFragment<VideoBean> implements BaseListViewAdapter.AbstractC0888a<VideoBean> {
    /* renamed from: c */
    public static DiscoverVideoListFragment m20487c(int i) {
        DiscoverVideoListFragment discoverVideoListFragment = new DiscoverVideoListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_load_method", i);
        discoverVideoListFragment.setArguments(bundle);
        return discoverVideoListFragment;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: I */
    public String mo20298I() {
        return "getDiscoverVideo";
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: b */
    public VHDelegateImpl<VideoBean> mo20294b(int i) {
        return new VideoBigCoverVHDelegate();
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment, com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        super.initView(view);
        this.f1121k.setOnItemClickListener(this);
        EventBus.m309d().m310c(this);
        LogUtil.m9410a("BL_DISCOVER_VIDEO_PAGE");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        ArrayList arrayList;
        try {
            if (!(this.f1121k == null || this.f1121k.getItems() == null || (arrayList = (ArrayList) this.f1121k.getItems()) == null || arrayList.isEmpty())) {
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
            if (positionChangeEvent.getFrom() == 6) {
                this.f1118h.smoothScrollToPosition(positionChangeEvent.getPosition());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: w */
    public String mo20289w() {
        return "/api/mv/listOfFind";
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: a */
    public List<VideoBean> mo20295a(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return JSON.parseArray(JSON.parseObject(str).getString(LitePalParser.NODE_LIST), VideoBean.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList();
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

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: b */
    public void mo20420b(List<VideoBean> list) {
        super.mo20420b(list);
        EventBus.m309d().m320a(new ChangeVideoListEvent(6, list));
    }
}
