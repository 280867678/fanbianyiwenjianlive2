package com.blmvl.blvl.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.BuyMemberActivity;
import com.blmvl.blvl.activity.MyQRCodeActivity;
import com.blmvl.blvl.adapter.ShortVideoPlayAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PayJumpEvent;
import com.blmvl.blvl.event.RefreshFeaturedVideoListEvent;
import com.blmvl.blvl.event.VideoPauseEvent;
import com.blmvl.blvl.videoplayer.ShortVideoPlayer;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.CustomTextView;
import com.dingmouren.layoutmanagergroup.viewpager.ViewPagerLayoutManager;
import com.like.LikeButton;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p108f.BuyVideoTipsDialog;
import p067e.p103c.p104a.p108f.ShareOrBuyVipDialog;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.PlayNumUtil;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p130f.p131a.p135d.L;
import p067e.p130f.p131a.p135d.NumberUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p162h.p163a.p166c.OnViewPagerListener;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;
import org1.greenrobot.eventbus.EventBus;
import org1.greenrobot.eventbus.Subscribe;

/* loaded from: classes.dex */
public class FeaturedVideoFragment extends AbsLazyFragment implements ShortVideoPlayer.VideoListener, OnViewPagerListener, OnRefreshListener, OnLoadMoreListener {

    /* renamed from: e */
    public RecyclerView f1160e;

    /* renamed from: f */
    public SmartRefreshLayout f1161f;

    /* renamed from: g */
    public ViewPagerLayoutManager f1162g;

    /* renamed from: h */
    public ShortVideoPlayAdapter f1163h;

    /* renamed from: i */
    public int f1164i;

    /* renamed from: j */
    public ShortVideoPlayer f1165j;

    /* renamed from: k */
    public VideoBean f1166k;

    /* renamed from: l */
    public String f1167l;

    /* renamed from: m */
    public int f1168m = 0;

    /* renamed from: n */
    public int f1169n = 1;

    /* renamed from: o */
    public boolean f1170o = false;

    /* renamed from: p */
    public ShareOrBuyVipDialog f1171p;

    /* renamed from: q */
    public int f1172q;

    /* renamed from: r */
    public String f1173r;

    /* renamed from: com.blmvl.blvl.fragment.FeaturedVideoFragment$a */
    /* loaded from: classes.dex */
    public class C0752a extends RecyclerView.OnScrollListener {
        public C0752a() {
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            try {
                int findLastVisibleItemPosition = FeaturedVideoFragment.this.f1162g.findLastVisibleItemPosition();
                if (FeaturedVideoFragment.this.f1163h != null && FeaturedVideoFragment.this.f1163h.getItemCount() - findLastVisibleItemPosition < 6) {
                    FeaturedVideoFragment.this.m20478D();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.fragment.FeaturedVideoFragment$b */
    /* loaded from: classes.dex */
    public class C0753b implements ShareOrBuyVipDialog.AbstractC4142a {
        public C0753b() {
        }

        @Override // p067e.p103c.p104a.p108f.ShareOrBuyVipDialog.AbstractC4142a
        /* renamed from: a */
        public void mo9901a() {
        }

        @Override // p067e.p103c.p104a.p108f.ShareOrBuyVipDialog.AbstractC4142a
        /* renamed from: b */
        public void mo9900b() {
            try {
                LogUtil.m9408a("BL_VIDEO_DIALOG_SHARE", FeaturedVideoFragment.this.f1167l);
                MyQRCodeActivity.m21004a(FeaturedVideoFragment.this.getContext());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p108f.ShareOrBuyVipDialog.AbstractC4142a
        /* renamed from: c */
        public void mo9899c() {
            try {
                LogUtil.m9408a("BL_VIDEO_DIALOG_VIP", FeaturedVideoFragment.this.f1167l);
                BuyMemberActivity.m21257a(FeaturedVideoFragment.this.getContext());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.fragment.FeaturedVideoFragment$c */
    /* loaded from: classes.dex */
    public class C0754c extends HttpCallback {
        public C0754c() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            FeaturedVideoFragment.this.m20464v();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            FeaturedVideoFragment.this.m20464v();
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(FeaturedVideoFragment.this.getContext(), str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            FeaturedVideoFragment.this.m20464v();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            FeaturedVideoFragment.this.m20464v();
            List list = null;
            try {
                if (FeaturedVideoFragment.this.f1172q == 2) {
                    JSONObject parseObject = JSON.parseObject(str);
                    String str3 = "";
                    if (parseObject.containsKey("vlist")) {
                        str3 = parseObject.getString("vlist");
                    } else if (parseObject.containsKey(LitePalParser.NODE_LIST)) {
                        str3 = parseObject.getString(LitePalParser.NODE_LIST);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        list = JSON.parseArray(str3, VideoBean.class);
                    }
                } else {
                    list = JSON.parseArray(str, VideoBean.class);
                }
                if (list != null && !list.isEmpty()) {
                    if (FeaturedVideoFragment.this.f1169n == 1) {
                        FeaturedVideoFragment.this.f1163h.clear();
                        FeaturedVideoFragment.this.f1168m = 0;
                    }
                    FeaturedVideoFragment.this.f1163h.addItems(list);
                    FeaturedVideoFragment.m20465h(FeaturedVideoFragment.this);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: h */
    public static /* synthetic */ int m20465h(FeaturedVideoFragment featuredVideoFragment) {
        int i = featuredVideoFragment.f1169n;
        featuredVideoFragment.f1169n = i + 1;
        return i;
    }

    /* renamed from: A */
    public final void m20479A() {
        try {
            boolean z = false;
            View childAt = this.f1160e.getChildAt(0);
            if (childAt != null) {
                this.f1166k.setIs_like(1);
                this.f1166k.setLike(this.f1166k.getLike() + 1);
                LikeButton likeButton = (LikeButton) childAt.findViewById(R.id.likeBtn);
                if (this.f1166k.getIs_like() == 1) {
                    z = true;
                }
                likeButton.setLiked(Boolean.valueOf(z));
                ((TextView) childAt.findViewById(R.id.text_like_num)).setText(NumberUtil.m9066a(String.valueOf(this.f1166k.getLike()), 2));
                HttpUtil.m9770a(getContext(), this.f1166k.getIs_like(), this.f1166k.getId(), new HttpCallback());
                LogUtil.m9408a("BL_VIDEO_LIKE", this.f1167l);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: D */
    public final void m20478D() {
        if (!this.f1170o) {
            this.f1170o = true;
            m20463w();
        }
    }

    /* renamed from: E */
    public final void m20477E() {
        if (!this.f1170o) {
            this.f1170o = true;
            this.f1169n = 1;
            m20463w();
        }
    }

    /* renamed from: F */
    public final void m20476F() {
        if (this.f1171p == null) {
            this.f1171p = new ShareOrBuyVipDialog((Context) Objects.requireNonNull(getContext()));
        }
        this.f1171p.m9902a(new C0753b());
        DialogUtil.m9457a(getContext(), this.f1171p);
    }

    @Override // p067e.p162h.p163a.p166c.OnViewPagerListener
    /* renamed from: M */
    public void mo8839M() {
        m20475a(this.f1168m);
    }

    @Override // p067e.p162h.p163a.p166c.OnViewPagerListener
    /* renamed from: a */
    public void mo8837a(boolean z, int i) {
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        EventBus.m309d().m310c(this);
        if (getArguments() != null) {
            this.f1172q = getArguments().getInt("key_type", 1);
            if (this.f1172q == 2) {
                this.f1173r = "/api/mv/listOfFollow";
                this.f1167l = "featured_follow_video";
            } else {
                this.f1173r = "/api/mv/find_feature";
                this.f1167l = "featured_video";
            }
            this.f1161f = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
            this.f1161f.m18540a(SmartRefreshLayoutUtil.m9580a(getContext(), R.mipmap.icon_down_arrow, R.color.color_9fff, R.color.transparent));
            this.f1161f.m18537a((OnRefreshListener) this);
            this.f1160e = (RecyclerView) view.findViewById(R.id.recyclerView);
            this.f1162g = new ViewPagerLayoutManager(getContext(), 1);
            this.f1160e.setLayoutManager(this.f1162g);
            this.f1162g.setOnViewPagerListener(this);
            this.f1163h = new ShortVideoPlayAdapter(this.f1164i);
            this.f1160e.setAdapter(this.f1163h);
            this.f1160e.addOnScrollListener(new C0752a());
            m20462x();
            LogUtil.m9410a("BL_FEATURED_VIDEO");
        }
    }

    @Override // com.blmvl.blvl.videoplayer.ShortVideoPlayer.VideoListener
    public void likeOnclick() {
        try {
            if (this.f1166k != null && this.f1166k.getIs_like() != 1) {
                m20479A();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        try {
            ArrayList arrayList = (ArrayList) this.f1163h.getItems();
            if (!(arrayList == null || arrayList.isEmpty())) {
                for (int i = 0; i < arrayList.size(); i++) {
                    VideoBean videoBean = (VideoBean) arrayList.get(i);
                    if (videoBean != null && videoBean.getId() == changeVideoEvent.getVid()) {
                        videoBean.setIs_like(changeVideoEvent.getItem().getIs_like());
                        videoBean.setLike(changeVideoEvent.getItem().getLike());
                        videoBean.setIs_pay(changeVideoEvent.getItem().getIs_pay());
                        if (videoBean.getId() == this.f1166k.getId()) {
                            this.f1163h.setItemWithoutNotify(i, videoBean);
                            View childAt = this.f1160e.getChildAt(0);
                            LikeButton likeButton = (LikeButton) childAt.findViewById(R.id.likeBtn);
                            CustomTextView customTextView = (CustomTextView) childAt.findViewById(R.id.text_like_num);
                            boolean z = true;
                            if (videoBean.getIs_like() != 1) {
                                z = false;
                            }
                            likeButton.setLiked(Boolean.valueOf(z));
                            customTextView.setText(NumberUtil.m9067a(videoBean.getLike(), 2));
                        } else {
                            this.f1163h.setItem(i, videoBean);
                        }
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
        L.m9079a("-----------onDestroy---" + this.f1172q);
        EventBus.m309d().m308d(this);
        ShortVideoPlayer shortVideoPlayer = this.f1165j;
        if (shortVideoPlayer != null) {
            shortVideoPlayer.release();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            if (this.f1172q == 2) {
                m20477E();
                return;
            }
            ArrayList arrayList = (ArrayList) this.f1163h.getItems();
            if (!(arrayList == null || arrayList.isEmpty())) {
                for (int i = 0; i < arrayList.size(); i++) {
                    VideoBean videoBean = (VideoBean) arrayList.get(i);
                    if (videoBean != null && videoBean.getUser().getUid() == followEvent.getToUid()) {
                        videoBean.getUser().setIs_attention(followEvent.getIsAttention());
                        if (videoBean.getId() == this.f1166k.getId()) {
                            this.f1163h.setItemWithoutNotify(i, videoBean);
                            ((ImageView) this.f1160e.getChildAt(0).findViewById(R.id.image_following)).setVisibility(followEvent.getIsAttention() == 1 ? 8 : 0);
                        } else {
                            this.f1163h.setItem(i, videoBean);
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        this.f1161f.m18551a();
    }

    @Override // android.support.p001v4.app.Fragment
    public void onPause() {
        super.onPause();
        L.m9079a("-----------onPause---" + this.f1172q);
        ShortVideoPlayer shortVideoPlayer = this.f1165j;
        if (shortVideoPlayer != null) {
            shortVideoPlayer.isInPlayingState();
            this.f1165j.onVideoPause();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPayJumpEvent(PayJumpEvent payJumpEvent) {
        if (payJumpEvent != null) {
            try {
                if (!TextUtils.isEmpty(payJumpEvent.getVid()) && Integer.parseInt(payJumpEvent.getVid()) == this.f1166k.getId()) {
                    DialogUtil.m9457a(getContext(), new BuyVideoTipsDialog((Context) Objects.requireNonNull(getContext())));
                    if (this.f1166k != null && this.f1166k.getIs_like() != 1) {
                        m20479A();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onRefreshFeaturedVideoListEvent(RefreshFeaturedVideoListEvent refreshFeaturedVideoListEvent) {
        if (refreshFeaturedVideoListEvent != null) {
            try {
                if (refreshFeaturedVideoListEvent.getType() == this.f1172q) {
                    if (this.f1161f != null) {
                        this.f1161f.m18551a();
                    }
                    if (this.f1160e != null) {
                        this.f1160e.scrollToPosition(0);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onVideoPauseEvent(VideoPauseEvent videoPauseEvent) {
        if (videoPauseEvent != null) {
            try {
                if (videoPauseEvent.getType() == this.f1172q && this.f1165j != null) {
                    this.f1165j.isInPlayingState();
                    this.f1165j.onVideoPause();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_video_featured;
    }

    /* renamed from: v */
    public final void m20464v() {
        try {
            this.f1170o = false;
            this.f1161f.m18524d();
            this.f1161f.m18536a(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: w */
    public final void m20463w() {
        HttpUtil.m9762a(this.f1173r, this.f1169n, new C0754c());
    }

    /* renamed from: x */
    public final void m20462x() {
        if (this.f1165j == null) {
            this.f1165j = new ShortVideoPlayer(getContext(), 1);
        }
        this.f1165j.setListener(this);
    }

    /* renamed from: b */
    public static FeaturedVideoFragment m20472b(int i) {
        FeaturedVideoFragment featuredVideoFragment = new FeaturedVideoFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_type", i);
        featuredVideoFragment.setArguments(bundle);
        return featuredVideoFragment;
    }

    /* renamed from: a */
    public final void m20475a(int i) {
        try {
            FrameLayout frameLayout = (FrameLayout) this.f1160e.getChildAt(0).findViewById(R.id.container);
            ViewParent parent = this.f1165j.getParent();
            if (parent instanceof FrameLayout) {
                ((FrameLayout) parent).removeView(this.f1165j);
                if (this.f1165j != null) {
                    this.f1165j.release();
                }
            }
            this.f1166k = (VideoBean) this.f1163h.getItem(i);
            if (this.f1166k != null) {
                frameLayout.addView(this.f1165j);
                this.f1165j.setLooping(true);
                String play_url = this.f1166k.getPlay_url();
                String.valueOf(this.f1166k.getId());
                this.f1166k.getUser().getUid();
                if (!PlayNumUtil.m9398b().m9397b(this.f1166k)) {
                    this.f1165j.setVideoData(this.f1166k);
                    LogUtil.m9408a("BL_VIDEO_WATCH_TIMES_RUN_OUT", this.f1167l);
                    m20476F();
                } else if (!TextUtils.isEmpty(play_url)) {
                    this.f1165j.setVideoData(this.f1166k);
                    this.f1165j.setUp(play_url, true, "");
                    this.f1165j.startPlayLogic();
                    LogUtil.m9408a("BL_VIDEO_PLAY", this.f1167l);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(RefreshLayout jVar) {
        m20477E();
    }

    @Override // p067e.p162h.p163a.p166c.OnViewPagerListener
    /* renamed from: a */
    public void mo8838a(int i, boolean z) {
        if (this.f1168m != i) {
            this.f1168m = i;
            m20475a(i);
            if (z) {
                m20478D();
            }
        }
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener
    /* renamed from: a */
    public void mo4730a(RefreshLayout jVar) {
        m20478D();
    }
}
