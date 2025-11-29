package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.bean.CoinVideoTabBean;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.ChangeVideoListEvent;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.blmvl.blvl.fragment.CoinVideoListFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.util.GridSpacingItemDecoration;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.model.Progress;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p107e.VideoBigCoverVHDelegate;
import p067e.p103c.p104a.p113k.JumpUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p522h.p523a.p524a.EventBus;
import p522h.p523a.p524a.Subscribe;

/* loaded from: classes.dex */
public class CoinVideoListFragment extends AbsLazyListFragment<VideoBean> {

    /* renamed from: o */
    public CoinVideoTabBean f1150o;

    /* renamed from: p */
    public String f1151p;

    /* renamed from: q */
    public String f1152q;

    /* renamed from: r */
    public int f1153r;

    /* renamed from: a */
    public static CoinVideoListFragment m20490a(CoinVideoTabBean coinVideoTabBean, int i) {
        CoinVideoListFragment coinVideoListFragment = new CoinVideoListFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("data_bean", coinVideoTabBean);
        bundle.putInt("from_type", i);
        coinVideoListFragment.setArguments(bundle);
        return coinVideoListFragment;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: A */
    public RecyclerView.LayoutManager mo20312A() {
        return new GridLayoutManager(getContext(), 2);
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: I */
    public String mo20298I() {
        return this.f1151p;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: b */
    public VHDelegateImpl<VideoBean> mo20294b(int i) {
        return new VideoBigCoverVHDelegate();
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment, com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        super.initView(view);
        try {
            if (this.f1121k != null) {
                this.f1121k.setOnItemClickListener(new BaseListViewAdapter.AbstractC0888a() { // from class: e.c.a.g.c
                    @Override // com.comod.baselib.list.BaseListViewAdapter.AbstractC0888a
                    /* renamed from: a */
                    public final void mo9802a(View view2, Object obj, int i) {
                        CoinVideoListFragment.this.m20489b(view2, (VideoBean) obj, i);
                    }
                });
            }
            LogUtil.m9410a("BL_COIN_VIDEO_LIST_PAGE");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        try {
            ArrayList arrayList = (ArrayList) this.f1121k.getItems();
            if (!(arrayList == null || arrayList.isEmpty())) {
                for (int i = 0; i < arrayList.size(); i++) {
                    VideoBean videoBean = (VideoBean) arrayList.get(i);
                    if (videoBean != null && videoBean.getId() == changeVideoEvent.getVid()) {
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
            if (positionChangeEvent.getFrom() == this.f1153r) {
                this.f1118h.smoothScrollToPosition(positionChangeEvent.getPosition());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: w */
    public String mo20289w() {
        return this.f1151p;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: x */
    public RecyclerView.ItemDecoration mo20418x() {
        return new GridSpacingItemDecoration(2, DpUtil.m9101a(getContext(), 10), true, true, true);
    }

    /* renamed from: b */
    public /* synthetic */ void m20489b(View view, VideoBean videoBean, int i) {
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
        try {
            EventBus.m309d().m320a(new ChangeVideoListEvent(this.f1153r, list));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: a */
    public void mo20310a(Bundle bundle) {
        super.mo20310a(bundle);
        this.f1150o = (CoinVideoTabBean) bundle.getParcelable("data_bean");
        this.f1153r = bundle.getInt("from_type");
        CoinVideoTabBean coinVideoTabBean = this.f1150o;
        if (coinVideoTabBean != null) {
            String type = coinVideoTabBean.getType();
            char c = 65535;
            int hashCode = type.hashCode();
            if (hashCode != -1268958287) {
                if (hashCode != 114586) {
                    if (hashCode == 989204668 && type.equals("recommend")) {
                        c = 1;
                    }
                } else if (type.equals(Progress.TAG)) {
                    c = 2;
                }
            } else if (type.equals("follow")) {
                c = 0;
            }
            if (c == 0) {
                this.f1151p = "/api/ChargeVideo/chargeForFollow";
            } else if (c == 1) {
                this.f1151p = "/api/Chargevideo/recommend";
            } else if (c != 2) {
                ToastUtil.m9102c(getContext(), getResources().getString(R.string.the_current_version_lower));
                return;
            } else {
                this.f1151p = "/api/Chargevideo/tag";
                this.f1152q = this.f1150o.getParams();
            }
            EventBus.m309d().m310c(this);
        }
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: a */
    public void mo20309a(HttpParams httpParams) {
        super.mo20309a(httpParams);
        if (!TextUtils.isEmpty(this.f1152q)) {
            httpParams.put(Progress.TAG, this.f1152q, new boolean[0]);
        }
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
}
