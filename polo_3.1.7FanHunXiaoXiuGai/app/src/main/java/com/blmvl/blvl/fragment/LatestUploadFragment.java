package com.blmvl.blvl.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.ChangeVideoListEvent;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.util.SpacesItemDecoration;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p107e.VideoBigCoverVHDelegate;
import p067e.p103c.p104a.p113k.JumpUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import org1.greenrobot.eventbus.EventBus;
import org1.greenrobot.eventbus.Subscribe;

/* loaded from: classes.dex */
public class LatestUploadFragment extends AbsLazyListFragment<VideoBean> implements BaseListViewAdapter.AbstractC0888a<VideoBean> {
    /* renamed from: c */
    public static LatestUploadFragment m20419c(int i) {
        LatestUploadFragment latestUploadFragment = new LatestUploadFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_load_method", i);
        latestUploadFragment.setArguments(bundle);
        return latestUploadFragment;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: I */
    public String mo20298I() {
        return "getLatestUploadVideoList";
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: b */
    public VHDelegateImpl<VideoBean> mo20294b(int i) {
        return new VideoBigCoverVHDelegate();
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment, com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        super.initView(view);
        EventBus.m309d().m310c(this);
        this.f1121k.setOnItemClickListener(this);
        LogUtil.m9410a("BL_LATEST_UPLOAD_VIDEO_BROWSE");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onChangePositionEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == 3) {
                this.f1118h.smoothScrollToPosition(positionChangeEvent.getPosition());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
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

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: w */
    public String mo20289w() {
        return "/api/mv/listOfLatest";
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: x */
    public RecyclerView.ItemDecoration mo20418x() {
        return new SpacesItemDecoration(DpUtil.m9101a((Context) Objects.requireNonNull(getContext()), 10), 0);
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: a */
    public List<VideoBean> mo20295a(String str) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(JSON.parseObject(str).getString(LitePalParser.NODE_LIST))) {
                return JSON.parseArray(JSON.parseObject(str).getString(LitePalParser.NODE_LIST), VideoBean.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: b */
    public void mo20420b(List<VideoBean> list) {
        super.mo20420b(list);
        EventBus.m309d().m320a(new ChangeVideoListEvent(3, list));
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
