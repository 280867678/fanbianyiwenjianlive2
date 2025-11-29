package com.blmvl.blvl.activity;

import android.os.Bundle;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.activity.ShortVideoPlayActivity;
import com.blmvl.blvl.adapter.ShortVideoPlayAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.ChangeVideoListEvent;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PayJumpEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.blmvl.blvl.videoplayer.ShortVideoPlayer;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.CustomTextView;
import com.dingmouren.layoutmanagergroup.viewpager.ViewPagerLayoutManager;
import com.like.LikeButton;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p108f.BuyVideoTipsDialog;
import p067e.p103c.p104a.p108f.ShareOrBuyVipDialog;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.PlayNumUtil;
import p067e.p103c.p104a.p113k.VideoUtil;
import p067e.p130f.p131a.p135d.NumberUtil;
import p067e.p162h.p163a.p166c.OnViewPagerListener;
import p067e.p248k.p249a.ImmersionBar;
import p522h.p523a.p524a.EventBus;
import p522h.p523a.p524a.Subscribe;

/* loaded from: classes.dex */
public class ShortVideoPlayActivity extends AbsActivity implements OnViewPagerListener, ShortVideoPlayer.VideoListener {

    /* renamed from: b */
    public String f786b;

    /* renamed from: c */
    public int f787c;

    /* renamed from: d */
    public ShareOrBuyVipDialog f788d;

    /* renamed from: e */
    public ViewPagerLayoutManager f789e;

    /* renamed from: f */
    public RecyclerView f790f;

    /* renamed from: g */
    public ShortVideoPlayer f791g;

    /* renamed from: h */
    public ShortVideoPlayAdapter f792h;

    /* renamed from: i */
    public int f793i = 0;

    /* renamed from: j */
    public VideoBean f794j;

    /* renamed from: com.blmvl.blvl.activity.ShortVideoPlayActivity$a */
    /* loaded from: classes.dex */
    public class C0671a implements ShareOrBuyVipDialog.AbstractC4142a {
        public C0671a() {
        }

        @Override // p067e.p103c.p104a.p108f.ShareOrBuyVipDialog.AbstractC4142a
        /* renamed from: a */
        public void mo9901a() {
        }

        @Override // p067e.p103c.p104a.p108f.ShareOrBuyVipDialog.AbstractC4142a
        /* renamed from: b */
        public void mo9900b() {
            try {
                MyQRCodeActivity.m21004a(ShortVideoPlayActivity.this);
                LogUtil.m9408a("BL_VIDEO_DIALOG_SHARE", ShortVideoPlayActivity.this.f786b);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p108f.ShareOrBuyVipDialog.AbstractC4142a
        /* renamed from: c */
        public void mo9899c() {
            try {
                BuyMemberActivity.m21257a(ShortVideoPlayActivity.this);
                LogUtil.m9408a("BL_VIDEO_DIALOG_VIP", ShortVideoPlayActivity.this.f786b);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.ShortVideoPlayActivity$b */
    /* loaded from: classes.dex */
    public class C0672b extends HttpCallback {

        /* renamed from: a */
        public final /* synthetic */ LikeButton f796a;

        /* renamed from: b */
        public final /* synthetic */ TextView f797b;

        public C0672b(LikeButton likeButton, TextView textView) {
            this.f796a = likeButton;
            this.f797b = textView;
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            boolean z3 = true;
            ShortVideoPlayActivity.this.f794j.setIs_like(1);
            ShortVideoPlayActivity.this.f794j.setLike(ShortVideoPlayActivity.this.f794j.getLike() + 1);
            LikeButton likeButton = this.f796a;
            if (ShortVideoPlayActivity.this.f794j.getIs_like() != 1) {
                z3 = false;
            }
            likeButton.setLiked(Boolean.valueOf(z3));
            this.f797b.setText(NumberUtil.m9066a(String.valueOf(ShortVideoPlayActivity.this.f794j.getLike()), 2));
            EventBus.m309d().m320a(new ChangeVideoEvent(ShortVideoPlayActivity.this.f794j.getId(), ShortVideoPlayActivity.this.f794j));
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20620B() {
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5062g(R.color.black);
        b.m5072c(R.color.black);
        b.m5045w();
    }

    /* renamed from: G */
    public final void m20865G() {
        int i = this.f787c;
        if (i == 1) {
            this.f786b = "search_video_list";
        } else if (i == 2) {
            this.f786b = "video_creator_recommend_head";
        } else if (i == 3) {
            this.f786b = "latest_upload_video_list";
        } else if (i == 5) {
            this.f786b = "coin_paid_video_list";
        } else if (i == 6) {
            this.f786b = "discover_video_list";
        } else if (i == 7) {
            this.f786b = "main_video_list";
        } else if (i == 8) {
            this.f786b = "hot_play_video_list";
        } else if (i == 9) {
            this.f786b = "hot_buy_video_list";
        } else if (i == 10) {
            this.f786b = "daily_more_video_list";
        } else if (i == 11) {
            this.f786b = "video_hot_talk";
        } else if (i == 12) {
            this.f786b = "activity_ad_video";
        } else if (i == 13) {
            this.f786b = "personal_video_list";
        } else if (i == 14) {
            this.f786b = "personal_like_video_list";
        } else if (i == 15) {
            this.f786b = "tag_newest_video_list";
        } else if (i == 16) {
            this.f786b = "tag_hottest_video_list";
        } else if (i == 18) {
            this.f786b = "work_manage_release_video_list";
        } else if (i == 19) {
            this.f786b = "work_manage_hide_video_list";
        } else if (i == 17) {
            this.f786b = "collect_video_list";
        } else if (i == 20) {
            this.f786b = "video_collect_video_list";
        } else if (i >= 100) {
            this.f786b = "coin_video_list";
        }
        LogUtil.m9408a("BL_VIDEO_DETAIL", this.f786b);
    }

    @Override // p067e.p162h.p163a.p166c.OnViewPagerListener
    /* renamed from: M */
    public void mo8839M() {
        m20856l(this.f793i);
    }

    /* renamed from: N */
    public final void m20864N() {
        this.f791g = new ShortVideoPlayer(this, 1);
        this.f791g.setListener(this);
    }

    /* renamed from: Q */
    public final void m20863Q() {
        try {
            View childAt = this.f790f.getChildAt(0);
            HttpUtil.m9770a(this, 1, this.f794j.getId(), new C0672b((LikeButton) childAt.findViewById(R.id.likeBtn), (TextView) childAt.findViewById(R.id.text_like_num)));
            LogUtil.m9408a("BL_VIDEO_LIKE", this.f786b);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: R */
    public final void m20862R() {
        if (this.f788d == null) {
            this.f788d = new ShareOrBuyVipDialog(this);
        }
        this.f788d.m9902a(new C0671a());
        DialogUtil.m9457a(this, this.f788d);
    }

    /* renamed from: c */
    public final void m20858c(List<VideoBean> list) {
        try {
            this.f790f = (RecyclerView) findViewById(R.id.recyclerView);
            this.f789e = new ViewPagerLayoutManager(this, 1);
            this.f790f.setLayoutManager(this.f789e);
            this.f792h = new ShortVideoPlayAdapter(this.f787c);
            this.f790f.setAdapter(this.f792h);
            this.f792h.refreshAddItems(list);
            this.f790f.scrollToPosition(this.f793i);
            this.f789e.setOnViewPagerListener(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: d */
    public final void m20857d(List<VideoBean> list) {
        try {
            ((ImageView) findViewById(R.id.img_back)).setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.f1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ShortVideoPlayActivity.this.m20861a(view);
                }
            });
            m20864N();
            m20858c(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: l */
    public final void m20856l(int i) {
        try {
            FrameLayout frameLayout = (FrameLayout) this.f790f.getChildAt(0).findViewById(R.id.container);
            ViewParent parent = this.f791g.getParent();
            if (parent instanceof FrameLayout) {
                ((FrameLayout) parent).removeView(this.f791g);
            }
            this.f794j = (VideoBean) this.f792h.getItem(i);
            if (this.f794j != null) {
                frameLayout.addView(this.f791g);
                this.f791g.setLooping(true);
                String.valueOf(this.f794j.getId());
                this.f794j.getUser().getUid();
                if (PlayNumUtil.m9398b().m9397b(this.f794j)) {
                    String play_url = this.f794j.getPlay_url();
                    if (!TextUtils.isEmpty(play_url)) {
                        this.f791g.setVideoData(this.f794j);
                        this.f791g.setUp(play_url, true, "");
                        this.f791g.startPlayLogic();
                        LogUtil.m9408a("BL_VIDEO_PLAY", this.f786b);
                        return;
                    }
                    return;
                }
                this.f791g.setVideoData(this.f794j);
                LogUtil.m9408a("BL_VIDEO_WATCH_TIMES_RUN_OUT", this.f786b);
                m20862R();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.videoplayer.ShortVideoPlayer.VideoListener
    public void likeOnclick() {
        try {
            if (this.f794j != null && this.f794j.getIs_like() != 1) {
                m20863Q();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        try {
            ArrayList arrayList = (ArrayList) this.f792h.getItems();
            if (!(arrayList == null || arrayList.isEmpty())) {
                for (int i = 0; i < arrayList.size(); i++) {
                    VideoBean videoBean = (VideoBean) arrayList.get(i);
                    if (videoBean != null && videoBean.getId() == changeVideoEvent.getVid()) {
                        videoBean.setIs_like(changeVideoEvent.getItem().getIs_like());
                        videoBean.setLike(changeVideoEvent.getItem().getLike());
                        videoBean.setIs_pay(changeVideoEvent.getItem().getIs_pay());
                        if (videoBean.getId() == this.f794j.getId()) {
                            this.f792h.setItemWithoutNotify(i, videoBean);
                            View childAt = this.f790f.getChildAt(0);
                            LikeButton likeButton = (LikeButton) childAt.findViewById(R.id.likeBtn);
                            CustomTextView customTextView = (CustomTextView) childAt.findViewById(R.id.text_like_num);
                            boolean z = true;
                            if (videoBean.getIs_like() != 1) {
                                z = false;
                            }
                            likeButton.setLiked(Boolean.valueOf(z));
                            customTextView.setText(NumberUtil.m9067a(videoBean.getLike(), 2));
                        } else {
                            this.f792h.setItem(i, videoBean);
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onChangeVideoListEvent(ChangeVideoListEvent changeVideoListEvent) {
        if (changeVideoListEvent != null) {
            try {
                if (changeVideoListEvent.getFrom() == this.f787c && changeVideoListEvent.getVideoBeanList() != null && !changeVideoListEvent.getVideoBeanList().isEmpty()) {
                    List<VideoBean> videoBeanList = changeVideoListEvent.getVideoBeanList();
                    if (this.f792h != null) {
                        this.f792h.addItems(videoBeanList);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
        ShortVideoPlayer shortVideoPlayer = this.f791g;
        if (shortVideoPlayer != null) {
            shortVideoPlayer.release();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        ArrayList arrayList = (ArrayList) this.f792h.getItems();
        if (!(arrayList == null || arrayList.isEmpty())) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((VideoBean) arrayList.get(i)).getUser().getUid() == followEvent.getToUid()) {
                    ((VideoBean) arrayList.get(i)).getUser().setIs_attention(followEvent.getIsAttention());
                    if (((VideoBean) arrayList.get(i)).getId() == this.f794j.getId()) {
                        this.f792h.setItemWithoutNotify(i, (BaseListViewAdapter.C0890c) arrayList.get(i));
                        ((ImageView) this.f790f.getChildAt(0).findViewById(R.id.image_following)).setVisibility(followEvent.getIsAttention() == 1 ? 8 : 0);
                    } else {
                        this.f792h.setItem(i, (BaseListViewAdapter.C0890c) arrayList.get(i));
                    }
                }
            }
        }
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ShortVideoPlayer shortVideoPlayer = this.f791g;
        if (shortVideoPlayer != null) {
            shortVideoPlayer.isInPlayingState();
            this.f791g.onVideoPause();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPayJumpEvent(PayJumpEvent payJumpEvent) {
        if (payJumpEvent != null) {
            try {
                if (!TextUtils.isEmpty(payJumpEvent.getVid()) && Integer.parseInt(payJumpEvent.getVid()) == this.f794j.getId()) {
                    DialogUtil.m9457a(this, new BuyVideoTipsDialog(this));
                    if (this.f794j != null && this.f794j.getIs_like() != 1) {
                        m20863Q();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_video_play;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        getWindow().setFlags(8192, 8192);
        this.f787c = getIntent().getIntExtra("key_from", -1);
        if (this.f787c == -1) {
            finish();
            return;
        }
        List<VideoBean> a = VideoUtil.m9498a();
        if (a == null || a.isEmpty()) {
            finish();
            return;
        }
        EventBus.m309d().m310c(this);
        this.f793i = getIntent().getIntExtra("key_position", 0);
        m20857d(a);
        m20865G();
    }

    /* renamed from: a */
    public /* synthetic */ void m20861a(View view) {
        finish();
    }

    @Override // p067e.p162h.p163a.p166c.OnViewPagerListener
    /* renamed from: a */
    public void mo8837a(boolean z, int i) {
        try {
            if (this.f793i == i) {
                this.f791g.release();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p162h.p163a.p166c.OnViewPagerListener
    /* renamed from: a */
    public void mo8838a(int i, boolean z) {
        if (this.f793i != i) {
            this.f793i = i;
            m20856l(i);
            EventBus.m309d().m320a(new PositionChangeEvent(this.f787c, i));
        }
    }
}
