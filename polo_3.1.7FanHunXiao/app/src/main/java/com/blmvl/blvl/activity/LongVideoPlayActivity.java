package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.LongVideoPlayActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.dialog.VideoCommentDialog;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.videoplayer.LongVideoPlayer;
import com.comod.baselib.view.flow.AutoFlowLayout;
import com.like.LikeButton;
import com.makeramen.roundedimageview.RoundedImageView;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p108f.ComplaintOptionsDialog;
import p067e.p103c.p104a.p108f.VideoShareDialog;
import p067e.p103c.p104a.p110h.CommonCallback;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.NumberUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p130f.p131a.p136e.p142d.FlowAdapter;
import p067e.p248k.p249a.ImmersionBar;
import p067e.p265o.OnLikeListener;
import p067e.p273q.p276c.XPopup;
import p067e.p291s.p292a.GSYVideoManager;
import p067e.p291s.p292a.p293d.GSYVideoOptionBuilder;
import p067e.p291s.p292a.p295f.GSYSampleCallBack;
import p067e.p291s.p292a.p295f.LockClickListener;
import p522h.p523a.p524a.EventBus;

/* loaded from: classes.dex */
public class LongVideoPlayActivity extends AbsActivity implements View.OnClickListener, OnLikeListener {

    /* renamed from: b */
    public LongVideoPlayer f571b;

    /* renamed from: c */
    public LikeButton f572c;

    /* renamed from: d */
    public TextView f573d;

    /* renamed from: e */
    public LinearLayout f574e;

    /* renamed from: f */
    public TextView f575f;

    /* renamed from: g */
    public LinearLayout f576g;

    /* renamed from: h */
    public AutoFlowLayout f577h;

    /* renamed from: i */
    public TextView f578i;

    /* renamed from: j */
    public TextView f579j;

    /* renamed from: k */
    public VideoBean f580k;

    /* renamed from: l */
    public OrientationUtils f581l;

    /* renamed from: m */
    public boolean f582m = false;

    /* renamed from: n */
    public boolean f583n = true;

    /* renamed from: o */
    public GSYVideoOptionBuilder f584o;

    /* renamed from: p */
    public ImageView f585p;

    /* renamed from: q */
    public RoundedImageView f586q;

    /* renamed from: r */
    public ImageView f587r;

    /* renamed from: com.blmvl.blvl.activity.LongVideoPlayActivity$a */
    /* loaded from: classes.dex */
    public class C0633a extends CommonCallback<Integer> {
        public C0633a() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9799a(Integer num) {
            try {
                int intValue = num.intValue();
                if (intValue == 1) {
                    ToastUtil.m9102c(LongVideoPlayActivity.this, LongVideoPlayActivity.this.getResources().getString(R.string.following));
                }
                LongVideoPlayActivity.this.f580k.getUser().setIs_attention(intValue);
                LongVideoPlayActivity.this.f587r.setVisibility(intValue == 1 ? 8 : 0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.LongVideoPlayActivity$b */
    /* loaded from: classes.dex */
    public class C0634b extends GSYSampleCallBack {
        public C0634b() {
        }

        @Override // p067e.p291s.p292a.p295f.GSYSampleCallBack, p067e.p291s.p292a.p295f.VideoAllCallBack
        /* renamed from: i */
        public void mo4662i(String str, Object... objArr) {
            super.mo4662i(str, objArr);
            try {
                if (LongVideoPlayActivity.this.f581l != null) {
                    LongVideoPlayActivity.this.f581l.backToProtVideo();
                }
                LongVideoPlayer longVideoPlayer = (LongVideoPlayer) objArr[1];
                if (longVideoPlayer != null) {
                    longVideoPlayer.setVideoData(LongVideoPlayActivity.this.f580k);
                    longVideoPlayer.getLockView().setVisibility(8);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p291s.p292a.p295f.GSYSampleCallBack, p067e.p291s.p292a.p295f.VideoAllCallBack
        /* renamed from: l */
        public void mo4659l(String str, Object... objArr) {
            super.mo4659l(str, objArr);
            try {
                if (LongVideoPlayActivity.this.f581l != null) {
                    LongVideoPlayActivity.this.f581l.setEnable(true);
                }
                LongVideoPlayActivity.this.f582m = true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p291s.p292a.p295f.GSYSampleCallBack, p067e.p291s.p292a.p295f.VideoAllCallBack
        /* renamed from: m */
        public void mo4658m(String str, Object... objArr) {
            super.mo4658m(str, objArr);
            try {
                LongVideoPlayer longVideoPlayer = (LongVideoPlayer) objArr[1];
                if (longVideoPlayer != null) {
                    longVideoPlayer.setVideoData(LongVideoPlayActivity.this.f580k);
                    longVideoPlayer.getLockView().setVisibility(0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.LongVideoPlayActivity$c */
    /* loaded from: classes.dex */
    public class C0635c extends FlowAdapter<String> {

        /* renamed from: b */
        public final /* synthetic */ List f590b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0635c(List list, List list2) {
            super(list);
            this.f590b = list2;
        }

        @Override // p067e.p130f.p131a.p136e.p142d.FlowAdapter
        /* renamed from: a */
        public View mo9017a(int i) {
            try {
                View inflate = LayoutInflater.from(LongVideoPlayActivity.this).inflate(R.layout.item_index_tag_bg, (ViewGroup) null, false);
                TextView textView = (TextView) inflate.findViewById(R.id.text_tag);
                if (!TextUtils.isEmpty(((String) this.f590b.get(i)).trim())) {
                    textView.setText(String.format("#%s", ((String) this.f590b.get(i)).trim()));
                }
                return inflate;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.LongVideoPlayActivity$d */
    /* loaded from: classes.dex */
    public class C0636d extends HttpCallback {
        public C0636d() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            LongVideoPlayActivity.this.finish();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            try {
                if (!TextUtils.isEmpty(str)) {
                    ToastUtil.m9102c(LongVideoPlayActivity.this, str);
                }
                LongVideoPlayActivity.this.finish();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            LongVideoPlayActivity.this.finish();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                LongVideoPlayActivity.this.f580k = (VideoBean) JSON.parseObject(str, VideoBean.class);
                if (LongVideoPlayActivity.this.f580k != null) {
                    LongVideoPlayActivity.this.m21059V();
                    String play_url = LongVideoPlayActivity.this.f580k.getPlay_url();
                    if (!TextUtils.isEmpty(play_url)) {
                        LongVideoPlayActivity.this.f571b.setUp(play_url, true, "");
                        LongVideoPlayActivity.this.f571b.startPlayLogic();
                    } else {
                        LongVideoPlayActivity.this.finish();
                    }
                } else {
                    LongVideoPlayActivity.this.finish();
                }
            } catch (Exception e) {
                e.printStackTrace();
                LongVideoPlayActivity.this.finish();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.LongVideoPlayActivity$e */
    /* loaded from: classes.dex */
    public class C0637e extends HttpCallback {
        public C0637e() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            LongVideoPlayActivity.this.f580k.setIs_like(1);
            LongVideoPlayActivity.this.f580k.setLike(LongVideoPlayActivity.this.f580k.getLike() + 1);
            LongVideoPlayActivity.this.f573d.setText(NumberUtil.m9066a(String.valueOf(LongVideoPlayActivity.this.f580k.getLike()), 2));
            EventBus.m309d().m320a(new ChangeVideoEvent(LongVideoPlayActivity.this.f580k.getId(), LongVideoPlayActivity.this.f580k));
        }
    }

    /* renamed from: com.blmvl.blvl.activity.LongVideoPlayActivity$f */
    /* loaded from: classes.dex */
    public class C0638f extends HttpCallback {
        public C0638f() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            LongVideoPlayActivity.this.f580k.setIs_like(0);
            if (LongVideoPlayActivity.this.f580k.getLike() > 0) {
                LongVideoPlayActivity.this.f580k.setLike(LongVideoPlayActivity.this.f580k.getLike() - 1);
            }
            LongVideoPlayActivity.this.f573d.setText(NumberUtil.m9066a(String.valueOf(LongVideoPlayActivity.this.f580k.getLike()), 2));
            EventBus.m309d().m320a(new ChangeVideoEvent(LongVideoPlayActivity.this.f580k.getId(), LongVideoPlayActivity.this.f580k));
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20620B() {
        super.mo20620B();
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5062g(R.color.black);
        b.m5072c(R.color.black);
        b.m5045w();
    }

    /* renamed from: G */
    public final void m21064G() {
        try {
            HttpUtil.m9783a(this.f580k.getUser().getUid(), new C0633a());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: N */
    public final void m21063N() {
        VideoBean videoBean = this.f580k;
        if (videoBean == null) {
            finish();
        } else {
            HttpUtil.m9771a(videoBean.getId(), new C0636d());
        }
    }

    /* renamed from: Q */
    public final void m21062Q() {
        try {
            this.f577h.m20028a();
            if (this.f580k.getTags_list() != null && !this.f580k.getTags_list().isEmpty()) {
                final List<String> subList = this.f580k.getTags_list().subList(0, Math.min(this.f580k.getTags_list().size(), 4));
                this.f577h.setAdapter(new C0635c(subList, subList));
                this.f577h.setOnItemClickListener(new AutoFlowLayout.AbstractC0912c() { // from class: e.c.a.c.e0
                    @Override // com.comod.baselib.view.flow.AutoFlowLayout.AbstractC0912c
                    /* renamed from: a */
                    public final void mo9803a(int i, View view) {
                        LongVideoPlayActivity.this.m21052a(subList, i, view);
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: R */
    public final void m21061R() {
        try {
            this.f571b = (LongVideoPlayer) findViewById(R.id.videoPlayer);
            this.f571b.setLooping(true);
            this.f571b.setShowPauseCover(true);
            this.f581l = new OrientationUtils(this, this.f571b);
            this.f581l.setEnable(false);
            this.f584o = new GSYVideoOptionBuilder();
            this.f584o.setCacheWithPlay(true).setFullHideActionBar(true).setFullHideStatusBar(true).setIsTouchWiget(false).setRotateViewAuto(false).setLockLand(true).setShowFullAnimation(false).setNeedLockFull(true).setEnlargeImageRes(R.mipmap.ic_screen_change).setShrinkImageRes(R.mipmap.ic_screen_change).setLockClickListener(new LockClickListener() { // from class: e.c.a.c.d0
                @Override // p067e.p291s.p292a.p295f.LockClickListener
                /* renamed from: a */
                public final void mo4671a(View view, boolean z) {
                    LongVideoPlayActivity.this.m21056a(view, z);
                }
            }).setVideoAllCallBack(new C0634b()).build((StandardGSYVideoPlayer) this.f571b);
            this.f571b.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.f0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LongVideoPlayActivity.this.m21057a(view);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: U */
    public final void m21060U() {
        try {
            getWindow().setFlags(8192, 8192);
            this.f580k = (VideoBean) getIntent().getParcelableExtra("key_video");
            if (this.f580k == null) {
                finish();
                return;
            }
            m21061R();
            this.f572c = (LikeButton) findViewById(R.id.likeBtn);
            this.f572c.setOnLikeListener(this);
            this.f573d = (TextView) findViewById(R.id.text_like_num);
            this.f574e = (LinearLayout) findViewById(R.id.image_msg);
            this.f574e.setOnClickListener(this);
            this.f575f = (TextView) findViewById(R.id.text_comment_num);
            this.f576g = (LinearLayout) findViewById(R.id.image_share);
            this.f576g.setOnClickListener(this);
            this.f577h = (AutoFlowLayout) findViewById(R.id.layout_tags);
            this.f578i = (TextView) findViewById(R.id.text_name);
            this.f579j = (TextView) findViewById(R.id.text_video_desc);
            this.f585p = (ImageView) findViewById(R.id.img_more);
            this.f585p.setOnClickListener(this);
            this.f586q = (RoundedImageView) findViewById(R.id.img_avatar);
            this.f587r = (ImageView) findViewById(R.id.image_following);
            this.f587r.setOnClickListener(this);
            m21059V();
            LogUtil.m9410a("BL_LONG_VIDEO_PAGE");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: V */
    public final void m21059V() {
        try {
            if (this.f580k != null) {
                this.f571b.setVideoData(this.f580k);
                this.f573d.setText(NumberUtil.m9067a(this.f580k.getLike(), 2));
                this.f575f.setText(NumberUtil.m9067a(this.f580k.getComment(), 2));
                this.f579j.setText(CustomWordUtil.m9462a(this.f580k.getTitle()));
                int i = 0;
                this.f572c.setLiked(Boolean.valueOf(this.f580k.getIs_like() == 1));
                m21062Q();
                if (this.f580k.getUser() != null) {
                    this.f578i.setText(String.format("@%s", CustomWordUtil.m9462a(this.f580k.getUser().getNickname())));
                    ImgLoader.m9426b(this, CustomWordUtil.m9462a(this.f580k.getUser().getAvatar_url()), this.f586q);
                    if (this.f580k.getUser().getUid() == AppUser.getInstance().getUser().getUid()) {
                        this.f587r.setVisibility(8);
                    } else {
                        ImageView imageView = this.f587r;
                        if (this.f580k.getUser().getIs_attention() == 1) {
                            i = 8;
                        }
                        imageView.setVisibility(i);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a0 */
    public final void m21051a0() {
        try {
            if (this.f580k != null) {
                VideoCommentDialog videoCommentDialog = new VideoCommentDialog(this, this.f580k);
                XPopup.C4735a aVar = new XPopup.C4735a(this);
                aVar.m4894a((Boolean) false);
                aVar.m4896a(videoCommentDialog);
                videoCommentDialog.m18624o();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b0 */
    public final void m21049b0() {
        try {
            if (this.f582m && !this.f583n) {
                this.f571b.startWindowFullscreen(this, true, true);
                if (this.f581l != null && this.f581l.getIsLand() != 1) {
                    this.f581l.resolveByClick();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c0 */
    public final void m21047c0() {
        try {
            if (this.f580k != null) {
                DialogUtil.m9457a(this, new VideoShareDialog(this, this.f580k.getTitle(), this.f580k.getCover_thumb_url()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f581l;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (!GSYVideoManager.m4687b(this)) {
            super.onBackPressed();
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0029 -> B:25:0x0053). Please submit an issue!!! */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            int id = view.getId();
            if (id == R.id.image_msg) {
                try {
                    UserBean user = AppUser.getInstance().getUser();
                    if (user == null || !user.isRealVip()) {
                        ToastUtil.m9102c(this, CustomWordUtil.m9463a((int) R.string.become_member_to_comment_hint));
                    } else {
                        m21051a0();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else if (id == R.id.image_share) {
                m21047c0();
            } else if (id == R.id.img_more) {
                DialogUtil.m9457a(this, new ComplaintOptionsDialog(this, this.f580k));
            } else if (id == R.id.image_following) {
                m21064G();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            if (this.f582m && !this.f583n && this.f571b != null && this.f581l != null) {
                this.f571b.onConfigurationChanged(this, configuration, this.f581l, true, true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            if (this.f582m) {
                this.f571b.getCurrentPlayer().release();
            }
            if (this.f581l != null) {
                this.f581l.releaseListener();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        LongVideoPlayer longVideoPlayer = this.f571b;
        if (longVideoPlayer != null) {
            longVideoPlayer.getCurrentPlayer().onVideoPause();
        }
        super.onPause();
        this.f583n = true;
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        LongVideoPlayer longVideoPlayer = this.f571b;
        if (longVideoPlayer != null) {
            longVideoPlayer.getCurrentPlayer().onVideoResume();
        }
        super.onResume();
        this.f583n = false;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_long_video_play;
    }

    @Override // p067e.p265o.OnLikeListener
    /* renamed from: b */
    public void mo4916b(LikeButton likeButton) {
        try {
            if (this.f580k != null && this.f580k.getIs_like() == 1) {
                HttpUtil.m9770a(this, 0, this.f580k.getId(), new C0638f());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21060U();
        UserBean user = AppUser.getInstance().getUser();
        if (this.f580k.getUser().getUid() == user.getUid()) {
            m21063N();
        } else if (this.f580k.getCoins() > 0) {
            if (this.f580k.getIs_pay() == 1) {
                m21063N();
            } else {
                finish();
            }
        } else if (user.getIs_vip() == 1) {
            m21063N();
        } else {
            finish();
        }
    }

    /* renamed from: a */
    public static void m21058a(Context context, VideoBean videoBean) {
        Intent intent = new Intent(context, LongVideoPlayActivity.class);
        intent.putExtra("key_video", videoBean);
        context.startActivity(intent);
    }

    /* renamed from: a */
    public /* synthetic */ void m21056a(View view, boolean z) {
        try {
            if (view instanceof ImageView) {
                if (z) {
                    ((ImageView) view).setImageResource(R.mipmap.ic_lock);
                } else {
                    ((ImageView) view).setImageResource(R.mipmap.ic_unlock);
                }
            }
            if (this.f581l != null) {
                this.f581l.setEnable(!z);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m21057a(View view) {
        m21049b0();
    }

    /* renamed from: a */
    public /* synthetic */ void m21052a(List list, int i, View view) {
        try {
            if (i < list.size()) {
                TagVideoActivity.m20797a(this, (String) list.get(i));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p265o.OnLikeListener
    /* renamed from: a */
    public void mo4917a(LikeButton likeButton) {
        try {
            if (this.f580k != null && this.f580k.getIs_like() == 0) {
                HttpUtil.m9770a(this, 1, this.f580k.getId(), new C0637e());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
