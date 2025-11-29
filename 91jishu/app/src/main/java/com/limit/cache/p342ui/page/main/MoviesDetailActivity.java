package com.limit.cache.p342ui.page.main;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.bean.Advertisment;
import com.basics.frame.bean.ImageModel;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.ComponentCallbacks2C3492l;
import com.bumptech.glide.p291r.C3912f;
import com.google.android.material.tabs.TabLayout;
import com.gyf.immersionbar.AbstractC5097n;
import com.gyf.immersionbar.C5081d;
import com.gyf.immersionbar.C5087h;
import com.gyf.immersionbar.EnumC5079b;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5322p;
import com.limit.cache.base.GSYBaseADActivityDetail;
import com.limit.cache.base.GSYBaseActivityDetail;
import com.limit.cache.bean.AdMsgEvent;
import com.limit.cache.bean.Definition;
import com.limit.cache.bean.MovieBuyEvent;
import com.limit.cache.bean.MovieBuyResult;
import com.limit.cache.bean.MoviesDetail;
import com.limit.cache.bean.Quality;
import com.limit.cache.bean.UpdateBuyEvent;
import com.limit.cache.bean.WatchCountChangesEvent;
import com.limit.cache.p335c.C5354b;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p336d.C5382l;
import com.limit.cache.p336d.C5383m;
import com.limit.cache.p336d.C5402v;
import com.limit.cache.p338f.AbstractC5470b;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p340h.C5550w;
import com.limit.cache.p342ui.fragment.VideoDetailFragment;
import com.limit.cache.p342ui.fragment.VideoDiscussFragment;
import com.limit.cache.p342ui.fragment.VideoIntroFragment;
import com.limit.cache.p342ui.widget.GSYADVideoPlayer;
import com.limit.cache.p342ui.widget.SmartPickVideo;
import com.limit.shortvideo.p347dc.LongAdDataItem;
import com.p481cw.p482x173d658.R;
import com.shuyu.gsyvideoplayer.C6223c;
import com.shuyu.gsyvideoplayer.p356k.C6231a;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import me.bakumon.library.view.BulletinView;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1462i;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1478w;
import p063c.p089d.p090a.p093l.C1481x;
import p063c.p089d.p090a.p093l.C1483z;
import p416e.p417a.p418a.p419a.C7078b;
import p421f.C7145r;
import p421f.p424c0.C7113i;
import p421f.p435x.p436b.AbstractC7225a;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity */
/* loaded from: classes.dex */
public final class MoviesDetailActivity extends GSYBaseADActivityDetail<SmartPickVideo, GSYADVideoPlayer> implements View.OnClickListener, Callback.OnReloadListener {

    /* renamed from: A */
    public static final C5789a f23811A = new C5789a(null);

    /* renamed from: B */
    private CountDownTimer f23812B;

    /* renamed from: C */
    private MoviesDetail f23813C;

    /* renamed from: H */
    private VideoDetailFragment f23816H;

    /* renamed from: I */
    private VideoIntroFragment f23817I;

    /* renamed from: J */
    private VideoDiscussFragment f23818J;

    /* renamed from: K */
    private LoadService<?> f23819K;

    /* renamed from: L */
    private long f23820L;

    /* renamed from: N */
    private boolean f23822N;

    /* renamed from: O */
    public boolean f23823O;

    /* renamed from: D */
    private ArrayList<String> f23814D = new ArrayList<>();

    /* renamed from: G */
    private ArrayList<Fragment> f23815G = new ArrayList<>();

    /* renamed from: M */
    private boolean f23821M = true;

    /* renamed from: P */
    public String f23824P = "";

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$a */
    /* loaded from: classes.dex */
    public static final class C5789a {
        private C5789a() {
        }

        public /* synthetic */ C5789a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final void m6184a(Context context, String str) {
            Bundle bundle = new Bundle();
            bundle.putString("movies_id", str);
            C5377i.m7523O(context, MoviesDetailActivity.class, bundle);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$b */
    /* loaded from: classes.dex */
    public static final class C5790b extends AbstractC5471c<Map<String, ? extends String>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5790b(boolean z) {
            super(r1, z);
            MoviesDetailActivity.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: g */
        public void mo6181g(Throwable th, String str) {
            String m2154f;
            super.mo6181g(th, str);
            StringBuilder sb = new StringBuilder();
            sb.append("播放错误，\n接口报错：");
            sb.append((Object) C5379k.m7462h());
            sb.append("/api/movie/addPlay,\n参数id=");
            sb.append(MoviesDetailActivity.this.f23824P);
            sb.append("\n错误信息：");
            String str2 = null;
            sb.append((Object) (th == null ? null : th.getMessage()));
            sb.append("+\nmsg=+");
            sb.append((Object) str);
            m2154f = C7113i.m2154f(sb.toString());
            C1481x c1481x = C1481x.f6880a;
            MoviesDetail moviesDetail = MoviesDetailActivity.this.f23813C;
            String url = moviesDetail == null ? null : moviesDetail.getUrl();
            MoviesDetail moviesDetail2 = MoviesDetailActivity.this.f23813C;
            if (moviesDetail2 != null) {
                str2 = moviesDetail2.getTitle();
            }
            c1481x.m20600i("key_long_interface_error", url, C7261l.m1857k(str2, m2154f));
            c1481x.m20603f(MoviesDetailActivity.this, m2154f);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(Map<String, String> map) {
            String m1857k = C7261l.m1857k(map == null ? null : map.get("re_today_view_times"), "");
            boolean z = true;
            MoviesDetailActivity.this.f23821M = !C7261l.m1867a(m1857k, "0");
            C7786c.m177c().m168l(new WatchCountChangesEvent());
            if (!C7261l.m1867a(m1857k, "0")) {
                RelativeLayout relativeLayout = (RelativeLayout) MoviesDetailActivity.this.findViewById(R$id.rl_top_adv);
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(8);
                }
                if (!MoviesDetailActivity.this.m6190v1()) {
                    return;
                }
                MoviesDetailActivity.this.m7662Q0();
            } else if (MoviesDetailActivity.this.f23813C == null) {
            } else {
                MoviesDetail moviesDetail = MoviesDetailActivity.this.f23813C;
                if (moviesDetail == null || moviesDetail.getIs_buy() != 1) {
                    z = false;
                }
                if (z) {
                    return;
                }
                ApplicationC5344b.f22811h.m14592q("0");
                C5383m.m7426q(MoviesDetailActivity.this);
                MoviesDetailActivity.this.m6225L1(0);
                TextView textView = (TextView) MoviesDetailActivity.this.findViewById(R$id.tv_retry);
                if (textView != null) {
                    textView.setVisibility(8);
                }
                TextView textView2 = (TextView) MoviesDetailActivity.this.findViewById(R$id.fail_tips);
                if (textView2 != null) {
                    textView2.setText(MoviesDetailActivity.this.getString(R.string.today_view_time_unavailable));
                }
                SmartPickVideo smartPickVideo = (SmartPickVideo) MoviesDetailActivity.this.findViewById(R$id.video_player);
                if (smartPickVideo == null) {
                    return;
                }
                smartPickVideo.release();
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$c */
    /* loaded from: classes.dex */
    public static final class C5791c extends AbstractC5471c<MovieBuyResult> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5791c() {
            super(r2, true);
            MoviesDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(MovieBuyResult movieBuyResult) {
            Integer valueOf = movieBuyResult == null ? null : Integer.valueOf(movieBuyResult.getMovie_code());
            if (valueOf != null && valueOf.intValue() == 1) {
                MoviesDetailActivity.this.m6227J1("购买失败，余额不足");
            } else if (valueOf == null || valueOf.intValue() != 3) {
            } else {
                MoviesDetail moviesDetail = MoviesDetailActivity.this.f23813C;
                if (moviesDetail != null) {
                    moviesDetail.setIs_buy(1);
                }
                MoviesDetailActivity.this.m6204h1();
                C7786c.m177c().m168l(new MovieBuyEvent(MoviesDetailActivity.this.f23824P));
                C1483z.m20581e(MoviesDetailActivity.this, "购买成功，开始播放");
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$d */
    /* loaded from: classes.dex */
    public static final class C5792d extends AbstractC5471c<MoviesDetail> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5792d(boolean z) {
            super(r1, z);
            MoviesDetailActivity.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            super.mo5405f(str);
            MoviesDetailActivity.this.m6225L1(0);
            SmartPickVideo smartPickVideo = (SmartPickVideo) MoviesDetailActivity.this.findViewById(R$id.video_player);
            if (smartPickVideo != null) {
                smartPickVideo.setVisibility(8);
            }
            LoadService loadService = MoviesDetailActivity.this.f23819K;
            if (loadService == null) {
                return;
            }
            loadService.showCallback(C5354b.class);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: g */
        public void mo6181g(Throwable th, String str) {
            String m2154f;
            super.mo6181g(th, str);
            if (C7261l.m1867a(str, "该片源已下架")) {
                LoadService loadService = MoviesDetailActivity.this.f23819K;
                if (loadService == null) {
                    return;
                }
                loadService.showCallback(C5354b.class);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("播放错误，接口报错：");
            sb.append((Object) C5379k.m7462h());
            sb.append("/api/movie/play,参数id=");
            sb.append(MoviesDetailActivity.this.f23824P);
            sb.append("错误信息：");
            String str2 = null;
            sb.append((Object) (th == null ? null : th.getMessage()));
            sb.append("+nmsg=+");
            sb.append((Object) str);
            m2154f = C7113i.m2154f(sb.toString());
            C1481x c1481x = C1481x.f6880a;
            MoviesDetail moviesDetail = MoviesDetailActivity.this.f23813C;
            String url = moviesDetail == null ? null : moviesDetail.getUrl();
            MoviesDetail moviesDetail2 = MoviesDetailActivity.this.f23813C;
            if (moviesDetail2 != null) {
                str2 = moviesDetail2.getTitle();
            }
            c1481x.m20600i("key_long_interface_error", url, C7261l.m1857k(str2, m2154f));
            c1481x.m20603f(MoviesDetailActivity.this, m2154f);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(MoviesDetail moviesDetail) {
            LoadService loadService = MoviesDetailActivity.this.f23819K;
            if (loadService != null) {
                loadService.showSuccess();
            }
            if (moviesDetail != null) {
                MoviesDetailActivity.this.f23813C = moviesDetail;
                MoviesDetailActivity.this.m6225L1(3);
                SmartPickVideo smartPickVideo = (SmartPickVideo) MoviesDetailActivity.this.findViewById(R$id.video_player);
                if (smartPickVideo != null) {
                    smartPickVideo.setVisibility(0);
                }
                MoviesDetailActivity.this.m6229H1(moviesDetail);
                C1481x.m20599j("video_long_detail", moviesDetail.getUrl(), moviesDetail.getTitle(), MoviesDetailActivity.this.f23824P);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$e */
    /* loaded from: classes.dex */
    public static final class C5793e implements SmartPickVideo.AbstractC6134a {
        C5793e() {
            MoviesDetailActivity.this = r1;
        }

        @Override // com.limit.cache.p342ui.widget.SmartPickVideo.AbstractC6134a
        public void onCompletion() {
            List<LongAdDataItem> m7665L0 = MoviesDetailActivity.this.m7665L0();
            C7261l.m1864d(m7665L0, "adList");
            if (!m7665L0.isEmpty()) {
                List<LongAdDataItem> m7665L02 = MoviesDetailActivity.this.m7665L0();
                C7261l.m1864d(m7665L02, "adList");
                MoviesDetailActivity moviesDetailActivity = MoviesDetailActivity.this;
                for (LongAdDataItem longAdDataItem : m7665L02) {
                    if (longAdDataItem.getType() == 2) {
                        int i = R$id.video_player;
                        if (((SmartPickVideo) moviesDetailActivity.findViewById(i)).isIfCurrentIsFullscreen()) {
                            ((SmartPickVideo) moviesDetailActivity.findViewById(i)).removeFullWindowViewOnly();
                        }
                        moviesDetailActivity.mo6224M0().setUrl(longAdDataItem.getUrl_path()).build((StandardGSYVideoPlayer) moviesDetailActivity.mo6222N0());
                        moviesDetailActivity.m7662Q0();
                    }
                }
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$f */
    /* loaded from: classes.dex */
    public static final class C5794f extends AbstractC5471c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5794f() {
            super(r2, false);
            MoviesDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$g */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5795g extends CountDownTimer {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5795g(long j) {
            super(j, 100L);
            MoviesDetailActivity.this = r3;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            SmartPickVideo smartPickVideo;
            MoviesDetailActivity.this.m6208d1();
            if (((GSYBaseActivityDetail) MoviesDetailActivity.this).f22820v || (smartPickVideo = (SmartPickVideo) MoviesDetailActivity.this.findViewById(R$id.video_player)) == null) {
                return;
            }
            smartPickVideo.startPlayLogic();
        }

        @Override // android.os.CountDownTimer
        @SuppressLint({"SetTextI18n"})
        public void onTick(long j) {
            TextView textView = (TextView) MoviesDetailActivity.this.findViewById(R$id.tv_timer);
            if (textView == null) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(j / ((long) IjkMediaCodecInfo.RANK_MAX));
            sb.append('s');
            textView.setText(sb.toString());
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$h */
    /* loaded from: classes.dex */
    public static final class C5796h extends AbstractC5471c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5796h() {
            super(r2, true);
            MoviesDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            C1483z.m20581e(ApplicationC5344b.f22811h, MoviesDetailActivity.this.getString(R.string.comment_success));
            EditText editText = (EditText) MoviesDetailActivity.this.findViewById(R$id.et_reply);
            if (editText != null) {
                editText.setText("");
            }
            VideoDiscussFragment videoDiscussFragment = MoviesDetailActivity.this.f23818J;
            if (videoDiscussFragment != null) {
                videoDiscussFragment.m6624W();
            }
            MoviesDetail moviesDetail = MoviesDetailActivity.this.f23813C;
            if (moviesDetail != null) {
                MoviesDetail moviesDetail2 = MoviesDetailActivity.this.f23813C;
                Integer valueOf = moviesDetail2 == null ? null : Integer.valueOf(moviesDetail2.getComment_num() + 1);
                C7261l.m1865c(valueOf);
                moviesDetail.setComment_num(valueOf.intValue());
            }
            MoviesDetailActivity moviesDetailActivity = MoviesDetailActivity.this;
            moviesDetailActivity.m6226K1(moviesDetailActivity.f23813C);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$i */
    /* loaded from: classes.dex */
    public static final class C5797i extends AbstractC7263m implements AbstractC7225a<C7145r> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5797i() {
            super(0);
            MoviesDetailActivity.this = r1;
        }

        @Override // p421f.p435x.p436b.AbstractC7225a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ C7145r mo803b() {
            m6179d();
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m6179d() {
            MoviesDetailActivity.this.m6206f1();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$j */
    /* loaded from: classes.dex */
    public static final class C5798j extends AbstractC7263m implements AbstractC7225a<C7145r> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5798j() {
            super(0);
            MoviesDetailActivity.this = r1;
        }

        @Override // p421f.p435x.p436b.AbstractC7225a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ C7145r mo803b() {
            m6178d();
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m6178d() {
            C5377i.m7520R(MoviesDetailActivity.this);
        }
    }

    /* renamed from: F1 */
    private final void m6231F1() {
        if (!m6191u1()) {
            this.f23821M = false;
            return;
        }
        MoviesDetail moviesDetail = this.f23813C;
        String str = null;
        Advertisment top_adv = moviesDetail == null ? null : moviesDetail.getTop_adv();
        int i = R$id.rl_top_adv;
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(i);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        if (TextUtils.isEmpty(top_adv == null ? null : top_adv.getPic())) {
            RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(i);
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(8);
            }
            SmartPickVideo smartPickVideo = (SmartPickVideo) findViewById(R$id.video_player);
            if (smartPickVideo != null) {
                smartPickVideo.startPlayLogic();
            }
            m6208d1();
            return;
        }
        C1445c.C1446a c1446a = C1445c.f6845a;
        ImageView imageView = (ImageView) findViewById(R$id.iv_top_adv);
        if (top_adv != null) {
            str = top_adv.getPic();
        }
        c1446a.m20701g(imageView, str, 0);
        CountDownTimerC5795g countDownTimerC5795g = new CountDownTimerC5795g(6000L);
        this.f23812B = countDownTimerC5795g;
        Objects.requireNonNull(countDownTimerC5795g, "null cannot be cast to non-null type android.os.CountDownTimer");
        countDownTimerC5795g.start();
    }

    /* renamed from: G1 */
    private final void m6230G1(String str) {
        C5482i.m7101b().m7196I0(this.f23824P, str).m2454k(C1477v.m20621f(this)).mo2376d(new C5796h());
    }

    /* renamed from: H1 */
    public final void m6229H1(MoviesDetail moviesDetail) {
        ImageView backButton;
        TextView titleTextView;
        int i = R$id.video_player;
        SmartPickVideo smartPickVideo = (SmartPickVideo) findViewById(i);
        if (smartPickVideo != null) {
            smartPickVideo.setSourcePosition(0);
        }
        CountDownTimer countDownTimer = this.f23812B;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f23812B = null;
        m6226K1(moviesDetail);
        m7655H0();
        m6231F1();
        SmartPickVideo smartPickVideo2 = (SmartPickVideo) findViewById(i);
        if (smartPickVideo2 != null && (titleTextView = smartPickVideo2.getTitleTextView()) != null) {
            titleTextView.setTextSize(14.0f);
            titleTextView.setMaxLines(1);
            titleTextView.setSingleLine(true);
            titleTextView.setEllipsize(TextUtils.TruncateAt.END);
        }
        SmartPickVideo smartPickVideo3 = (SmartPickVideo) findViewById(i);
        if (smartPickVideo3 != null && (backButton = smartPickVideo3.getBackButton()) != null) {
            backButton.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.q
                {
                    MoviesDetailActivity.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MoviesDetailActivity.m6228I1(MoviesDetailActivity.this, view);
                }
            });
        }
        this.f23816H = VideoDetailFragment.f23392c.m6637a(this.f23813C, new C5797i());
        this.f23817I = VideoIntroFragment.f23417c.m6595a(this.f23813C);
        this.f23818J = VideoDiscussFragment.f23401c.m6621a(this.f23813C);
        ArrayList<Fragment> arrayList = new ArrayList<>();
        this.f23815G = arrayList;
        VideoDetailFragment videoDetailFragment = this.f23816H;
        C7261l.m1865c(videoDetailFragment);
        arrayList.add(videoDetailFragment);
        ArrayList<Fragment> arrayList2 = this.f23815G;
        VideoIntroFragment videoIntroFragment = this.f23817I;
        C7261l.m1865c(videoIntroFragment);
        arrayList2.add(videoIntroFragment);
        ArrayList<Fragment> arrayList3 = this.f23815G;
        VideoDiscussFragment videoDiscussFragment = this.f23818J;
        C7261l.m1865c(videoDiscussFragment);
        arrayList3.add(videoDiscussFragment);
        AbstractC0557j m24335c0 = m24335c0();
        C7261l.m1864d(m24335c0, "supportFragmentManager");
        C5322p c5322p = new C5322p(m24335c0, this.f23815G, this.f23814D);
        int i2 = R$id.viewPager;
        ViewPager viewPager = (ViewPager) findViewById(i2);
        if (viewPager != null) {
            viewPager.setAdapter(c5322p);
        }
        ViewPager viewPager2 = (ViewPager) findViewById(i2);
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(3);
        }
        TabLayout tabLayout = (TabLayout) findViewById(R$id.tabs);
        if (tabLayout == null) {
            return;
        }
        tabLayout.setupWithViewPager((ViewPager) findViewById(i2));
    }

    /* renamed from: I1 */
    public static final void m6228I1(MoviesDetailActivity moviesDetailActivity, View view) {
        C7261l.m1863e(moviesDetailActivity, "this$0");
        moviesDetailActivity.finish();
    }

    /* renamed from: J1 */
    public final void m6227J1(String str) {
        C5383m.f22899a.m7429n(this, str, new C5798j());
    }

    /* renamed from: K1 */
    public final void m6226K1(MoviesDetail moviesDetail) {
        if (!(moviesDetail != null && moviesDetail.getComment_num() == 0)) {
            int i = R$id.tv_comment_num;
            TextView textView = (TextView) findViewById(i);
            if (textView != null) {
                textView.setVisibility(0);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(moviesDetail == null ? null : Integer.valueOf(moviesDetail.getComment_num()));
            sb.append("");
            C1462i.m20662k(sb.toString(), (TextView) findViewById(i));
        }
    }

    /* renamed from: M1 */
    public static final void m6223M1(MoviesDetailActivity moviesDetailActivity, View view) {
        C7261l.m1863e(moviesDetailActivity, "this$0");
        moviesDetailActivity.finish();
    }

    /* renamed from: N1 */
    public static final void m6221N1(Context context, String str) {
        f23811A.m6184a(context, str);
    }

    /* renamed from: R0 */
    public static final void m6220R0(MoviesDetailActivity moviesDetailActivity, View view) {
        C7261l.m1863e(moviesDetailActivity, "this$0");
        C5377i.m7520R(moviesDetailActivity);
    }

    /* renamed from: d1 */
    public final void m6208d1() {
        C5482i.m7101b().m7165b(this.f23824P).m2454k(C1477v.m20621f(this)).mo2376d(new C5790b(this.f23823O));
    }

    /* renamed from: e1 */
    private final void m6207e1(C5081d c5081d) {
        if (c5081d.m8468b()) {
            findViewById(R.id.cstl).setPadding(0, c5081d.m8469a(), 0, 0);
        }
    }

    /* renamed from: f1 */
    public final void m6206f1() {
        if (ApplicationC5344b.f22811h.m14597l()) {
            C5377i.m7491w(this);
        } else {
            C5482i.m7101b().m7172V(this.f23824P).m2454k(C1477v.m20621f(this)).mo2376d(new C5791c());
        }
    }

    /* renamed from: g1 */
    private final C6231a m6205g1() {
        C6231a seekRatio = new C6231a().setCacheWithPlay(true).setVideoTitle(" ").setFullHideActionBar(true).setFullHideStatusBar(true).setIsTouchWiget(true).setRotateViewAuto(false).setLockLand(false).setShowFullAnimation(false).setNeedLockFull(true).setSeekRatio(1.0f);
        C7261l.m1864d(seekRatio, "GSYVideoOptionBuilder()\n            .setCacheWithPlay(true)\n            .setVideoTitle(\" \")\n            .setFullHideActionBar(true)\n            .setFullHideStatusBar(true)\n            .setIsTouchWiget(true)\n            .setRotateViewAuto(false)\n            .setLockLand(false)\n            .setShowFullAnimation(false) //打开动画\n            .setNeedLockFull(true)\n            .setSeekRatio(1f)");
        return seekRatio;
    }

    /* renamed from: i1 */
    private final long m6203i1() {
        try {
            return C6223c.m5020r().getDuration();
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    /* renamed from: j1 */
    public static final void m6202j1(MoviesDetailActivity moviesDetailActivity, View view) {
        C7261l.m1863e(moviesDetailActivity, "this$0");
        moviesDetailActivity.onBackPressed();
        moviesDetailActivity.finish();
    }

    /* renamed from: l1 */
    private final List<Quality> m6200l1(Definition definition) {
        ArrayList arrayList = new ArrayList();
        if (definition != null) {
            String low = definition.getLow();
            String mid = definition.getMid();
            String up = definition.getUp();
            if (!TextUtils.isEmpty(low)) {
                arrayList.add(new Quality(low, "标清", false));
            }
            if (!TextUtils.isEmpty(mid)) {
                arrayList.add(new Quality(mid, "高清", true));
            }
            if (!TextUtils.isEmpty(up)) {
                arrayList.add(new Quality(up, "超清", true));
            }
        } else {
            MoviesDetail moviesDetail = this.f23813C;
            arrayList.add(new Quality(moviesDetail == null ? null : moviesDetail.getUrl(), "高清", true));
        }
        return arrayList;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: m1 */
    private final void m6199m1() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R$id.rl_top_adv);
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(this);
        }
        Button button = (Button) findViewById(R$id.btn_view_detail);
        if (button != null) {
            button.setOnClickListener(this);
        }
        TextView textView = (TextView) findViewById(R$id.tv_retry);
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.iv_comment);
        if (frameLayout != null) {
            frameLayout.setOnClickListener(this);
        }
        TextView textView2 = (TextView) findViewById(R$id.tv_charge);
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        ImageView imageView = (ImageView) findViewById(R$id.tv_back);
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        int i = R$id.et_reply;
        EditText editText = (EditText) findViewById(i);
        if (editText != null) {
            editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.limit.cache.ui.page.main.s
                {
                    MoviesDetailActivity.this = this;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    boolean m6198n1;
                    m6198n1 = MoviesDetailActivity.m6198n1(MoviesDetailActivity.this, view, motionEvent);
                    return m6198n1;
                }
            });
        }
        View findViewById = findViewById(R$id.vw_full);
        if (findViewById != null) {
            findViewById.setOnTouchListener(new View.OnTouchListener() { // from class: com.limit.cache.ui.page.main.m
                {
                    MoviesDetailActivity.this = this;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    boolean m6197o1;
                    m6197o1 = MoviesDetailActivity.m6197o1(MoviesDetailActivity.this, view, motionEvent);
                    return m6197o1;
                }
            });
        }
        EditText editText2 = (EditText) findViewById(i);
        if (editText2 != null) {
            editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.limit.cache.ui.page.main.o
                {
                    MoviesDetailActivity.this = this;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                    boolean m6196p1;
                    m6196p1 = MoviesDetailActivity.m6196p1(MoviesDetailActivity.this, textView3, i2, keyEvent);
                    return m6196p1;
                }
            });
        }
        ((SmartPickVideo) findViewById(R$id.video_player)).setPlayCompletionCallback(new C5793e());
    }

    /* renamed from: n1 */
    public static final boolean m6198n1(MoviesDetailActivity moviesDetailActivity, View view, MotionEvent motionEvent) {
        C7261l.m1863e(moviesDetailActivity, "this$0");
        C7261l.m1863e(motionEvent, "event");
        if (motionEvent.getAction() != 0 || !ApplicationC5344b.f22811h.m14597l()) {
            return false;
        }
        C5377i.m7491w(moviesDetailActivity);
        EditText editText = (EditText) moviesDetailActivity.findViewById(R$id.et_reply);
        if (editText == null) {
            return false;
        }
        editText.clearFocus();
        return false;
    }

    /* renamed from: o1 */
    public static final boolean m6197o1(MoviesDetailActivity moviesDetailActivity, View view, MotionEvent motionEvent) {
        C7261l.m1863e(moviesDetailActivity, "this$0");
        C5550w.m6939a(moviesDetailActivity, (SmartPickVideo) moviesDetailActivity.findViewById(R$id.video_player));
        return false;
    }

    /* renamed from: p1 */
    public static final boolean m6196p1(MoviesDetailActivity moviesDetailActivity, TextView textView, int i, KeyEvent keyEvent) {
        C7261l.m1863e(moviesDetailActivity, "this$0");
        if (i == 4 || (keyEvent != null && keyEvent.getKeyCode() == 66)) {
            EditText editText = (EditText) moviesDetailActivity.findViewById(R$id.et_reply);
            String valueOf = String.valueOf(editText == null ? null : editText.getText());
            int length = valueOf.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                boolean z2 = C7261l.m1861g(valueOf.charAt(!z ? i2 : length), 32) <= 0;
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i2++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            String obj = valueOf.subSequence(i2, length + 1).toString();
            if (TextUtils.isEmpty(obj)) {
                C1483z.m20581e(moviesDetailActivity, moviesDetailActivity.getString(R.string.input_comment_content_tips));
                return true;
            }
            moviesDetailActivity.m6230G1(obj);
            return true;
        }
        return false;
    }

    /* renamed from: q1 */
    private final void m6195q1() {
        C5087h.m8391q0(this).m8446D(EnumC5079b.FLAG_HIDE_STATUS_BAR).m8435O(R.color.white).m8437M(true).m8398n(false).m8433Q(true).m8425Y(new AbstractC5097n() { // from class: com.limit.cache.ui.page.main.l
            {
                MoviesDetailActivity.this = this;
            }

            @Override // com.gyf.immersionbar.AbstractC5097n
            /* renamed from: a */
            public final void mo5892a(C5081d c5081d) {
                MoviesDetailActivity.m6194r1(MoviesDetailActivity.this, c5081d);
            }
        }).m8445E();
    }

    /* renamed from: r1 */
    public static final void m6194r1(MoviesDetailActivity moviesDetailActivity, C5081d c5081d) {
        C7261l.m1863e(moviesDetailActivity, "this$0");
        C7261l.m1863e(c5081d, "barProperties");
        moviesDetailActivity.m6207e1(c5081d);
    }

    /* renamed from: s1 */
    private final void m6193s1() {
        m6192t1();
        this.f23814D = new ArrayList<>();
        String stringExtra = getIntent().getStringExtra("movies_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f23824P = stringExtra;
        this.f23814D.add(getString(R.string.video));
        this.f23814D.add(getString(R.string.introduce));
        this.f23814D.add(getString(R.string.discuss));
    }

    /* renamed from: t1 */
    private final void m6192t1() {
        BulletinView bulletinView = (BulletinView) findViewById(R.id.bulletin_view);
        CardView cardView = (CardView) findViewById(R.id.cv_view_win);
        if (!ApplicationC5344b.f22811h.m14600i()) {
            C5383m.m7434i(cardView, bulletinView, "5");
        } else if (cardView == null) {
        } else {
            cardView.setVisibility(8);
        }
    }

    /* renamed from: u1 */
    private final boolean m6191u1() {
        TextView textView = (TextView) findViewById(R.id.tv_tips);
        TextView textView2 = (TextView) findViewById(R.id.tv_charge);
        findViewById(R.id.tv_recharge).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.n
            {
                MoviesDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoviesDetailActivity.m6220R0(MoviesDetailActivity.this, view);
            }
        });
        MoviesDetail moviesDetail = this.f23813C;
        String str = null;
        Integer valueOf = moviesDetail == null ? null : Integer.valueOf(moviesDetail.getType());
        MoviesDetail moviesDetail2 = this.f23813C;
        Integer valueOf2 = moviesDetail2 == null ? null : Integer.valueOf(moviesDetail2.getIs_buy());
        if (valueOf == null || valueOf.intValue() != 2) {
            if (valueOf == null || valueOf.intValue() != 3) {
                View findViewById = findViewById(R$id.layoutOther);
                if (findViewById != null) {
                    findViewById.setVisibility(8);
                }
                return true;
            } else if (ApplicationC5344b.f22811h.m14600i()) {
                return true;
            } else {
                this.f23822N = false;
                textView.setText(R.string.video_vip_tips);
                m6225L1(1);
                textView2.setText(R.string.open_now);
                return ApplicationC5344b.f22811h.m14600i();
            }
        }
        this.f23822N = true;
        textView.setText(R.string.video_pay_tips);
        StringBuilder sb = new StringBuilder();
        sb.append((char) 165);
        MoviesDetail moviesDetail3 = this.f23813C;
        if (moviesDetail3 != null) {
            str = moviesDetail3.getPrice();
        }
        sb.append((Object) str);
        sb.append(' ');
        sb.append(getString(R.string.buy_now));
        textView2.setText(sb.toString());
        if (valueOf2 != null && valueOf2.intValue() == 0 && !ApplicationC5344b.f22811h.m14599j()) {
            View findViewById2 = findViewById(R$id.layoutOther);
            if (findViewById2 != null) {
                findViewById2.setVisibility(0);
            }
            m6225L1(1);
            return false;
        }
        View findViewById3 = findViewById(R$id.layoutOther);
        if (findViewById3 != null) {
            findViewById3.setVisibility(8);
        }
        m6225L1(3);
        return true;
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: A0 */
    public boolean mo6239A0() {
        return false;
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: B0 */
    public void mo6237B0() {
        C1478w.C1479a c1479a = C1478w.f6876a;
        MoviesDetail moviesDetail = this.f23813C;
        String str = null;
        Object m20615a = c1479a.m20615a(C7261l.m1857k("play_time", moviesDetail == null ? null : moviesDetail.getId()), 0);
        Objects.requireNonNull(m20615a, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) m20615a).intValue();
        SmartPickVideo smartPickVideo = (SmartPickVideo) findViewById(R$id.video_player);
        if (smartPickVideo == null) {
            return;
        }
        MoviesDetail moviesDetail2 = this.f23813C;
        smartPickVideo.m5211n(moviesDetail2 == null ? null : moviesDetail2.getCover(), R.drawable.empty_drawable);
        smartPickVideo.setRotateViewAuto(false);
        smartPickVideo.setShowFullAnimation(false);
        smartPickVideo.setNeedLockFull(true);
        smartPickVideo.setSeekOnStart(intValue);
        smartPickVideo.setSeekRatio(20.0f);
        smartPickVideo.setLooping(false);
        MoviesDetail moviesDetail3 = this.f23813C;
        List<Quality> m6200l1 = m6200l1(moviesDetail3 == null ? null : moviesDetail3.getDefinition());
        if (!m6200l1.isEmpty()) {
            MoviesDetail moviesDetail4 = this.f23813C;
            boolean z = m6200l1(moviesDetail4 == null ? null : moviesDetail4.getDefinition()).size() <= 1;
            Map<String, String> m6984g = C5534k.m6984g();
            MoviesDetail moviesDetail5 = this.f23813C;
            if (moviesDetail5 != null) {
                str = moviesDetail5.getTitle();
            }
            smartPickVideo.m5203v(m6200l1, z, null, m6984g, str);
        }
        smartPickVideo.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.r
            {
                MoviesDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoviesDetailActivity.m6202j1(MoviesDetailActivity.this, view);
            }
        });
    }

    /* renamed from: E1 */
    public final void m6232E1() {
        if (this.f23820L == 0) {
            return;
        }
        C1459g.C1460a c1460a = C1459g.f6860a;
        c1460a.m20682b("=========", this.f23824P + "--" + this.f23820L);
        AbstractC5470b m7101b = C5482i.m7101b();
        String str = this.f23824P;
        StringBuilder sb = new StringBuilder();
        long j = this.f23820L;
        long j2 = (long) IjkMediaCodecInfo.RANK_MAX;
        sb.append(j / j2);
        sb.append("");
        String sb2 = sb.toString();
        m7101b.m7142m0(str, sb2, (System.currentTimeMillis() / j2) + "").m2454k(C1477v.m20622e(this)).mo2376d(new C5794f());
        MoviesDetail moviesDetail = this.f23813C;
        String str2 = null;
        String url = moviesDetail == null ? null : moviesDetail.getUrl();
        MoviesDetail moviesDetail2 = this.f23813C;
        String title = moviesDetail2 == null ? null : moviesDetail2.getTitle();
        StringBuilder sb3 = new StringBuilder();
        MoviesDetail moviesDetail3 = this.f23813C;
        if (moviesDetail3 != null) {
            str2 = moviesDetail3.getId();
        }
        sb3.append((Object) str2);
        sb3.append("+时长毫秒=+");
        sb3.append(System.currentTimeMillis() - this.f23820L);
        C1481x.m20599j("video_long_detail_time", url, title, sb3.toString());
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail, com.limit.cache.base.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: F */
    public void mo4997F(String str, Object... objArr) {
        SmartPickVideo smartPickVideo;
        C7261l.m1863e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7261l.m1863e(objArr, "objects");
        super.mo4997F(str, Arrays.copyOf(objArr, objArr.length));
        this.f23820L = System.currentTimeMillis();
        if (this.f23821M || (smartPickVideo = (SmartPickVideo) findViewById(R$id.video_player)) == null) {
            return;
        }
        smartPickVideo.onVideoPause();
    }

    /* renamed from: L1 */
    public final void m6225L1(int i) {
        ((ImageView) findViewById(R$id.iv_back)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.p
            {
                MoviesDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoviesDetailActivity.m6223M1(MoviesDetailActivity.this, view);
            }
        });
        if (i == 0) {
            int i2 = R$id.layoutOther;
            View findViewById = findViewById(i2);
            if (findViewById != null) {
                findViewById.setVisibility(0);
            }
            ((RelativeLayout) findViewById(R$id.rl_fail_view)).setVisibility(0);
            ((RelativeLayout) findViewById(R$id.rl_pay_view)).setVisibility(8);
            View findViewById2 = findViewById(i2);
            if (findViewById2 == null) {
                return;
            }
            findViewById2.setClickable(true);
        } else if (i != 1) {
            View findViewById3 = findViewById(R$id.layoutOther);
            if (findViewById3 == null) {
                return;
            }
            findViewById3.setVisibility(8);
        } else {
            int i3 = R$id.layoutOther;
            View findViewById4 = findViewById(i3);
            if (findViewById4 != null) {
                findViewById4.setVisibility(0);
            }
            View findViewById5 = findViewById(i3);
            if (findViewById5 != null) {
                findViewById5.setClickable(true);
            }
            ((RelativeLayout) findViewById(R$id.rl_pay_view)).setVisibility(0);
            ((RelativeLayout) findViewById(R$id.rl_fail_view)).setVisibility(8);
            MoviesDetail moviesDetail = this.f23813C;
            String str = null;
            if (TextUtils.isEmpty(moviesDetail == null ? null : moviesDetail.getCover())) {
                return;
            }
            ComponentCallbacks2C3492l m14170w = ComponentCallbacks2C3436c.m14170w(this);
            MoviesDetail moviesDetail2 = this.f23813C;
            if (moviesDetail2 != null) {
                str = moviesDetail2.getCover();
            }
            m14170w.mo7549w(new ImageModel(str)).mo7597a(C3912f.m13083o0(new C7078b(1, 3))).mo7596a0(R.drawable.default_image_square).mo7577i(R.drawable.default_image_square).m14006z0((ImageView) findViewById(R$id.iv_blur_view));
        }
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail
    /* renamed from: M0 */
    public C6231a mo6224M0() {
        C6231a url;
        String str;
        if (m7665L0() == null || m7665L0().size() <= 0) {
            url = m6205g1().setUrl("");
            str = "{\n            getCommonBuilder().setUrl(\"\")\n        }";
        } else {
            url = m6205g1().setUrl(m7665L0().get(0).getUrl_path()).setMapHeadData(C5534k.m6984g());
            str = "{\n            getCommonBuilder()\n                .setUrl(adList[0].url_path)\n                .setMapHeadData(getCommonHeadMap())\n        }";
        }
        C7261l.m1864d(url, str);
        return url;
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail
    /* renamed from: N0 */
    public GSYADVideoPlayer mo6222N0() {
        GSYADVideoPlayer gSYADVideoPlayer = (GSYADVideoPlayer) findViewById(R$id.adPlayer);
        C7261l.m1864d(gSYADVideoPlayer, "adPlayer");
        return gSYADVideoPlayer;
    }

    /* renamed from: h1 */
    public final void m6204h1() {
        C5482i.m7101b().m7193K(this.f23824P).m2454k(C1477v.m20621f(this)).mo2376d(new C5792d(this.f23823O));
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: k1 */
    public SmartPickVideo mo6235C0() {
        SmartPickVideo smartPickVideo = (SmartPickVideo) findViewById(R$id.video_player);
        C7261l.m1864d(smartPickVideo, "video_player");
        return smartPickVideo;
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: o */
    public void mo4979o(String str, Object... objArr) {
        C7261l.m1863e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7261l.m1863e(objArr, "objects");
        super.mo4979o(str, Arrays.copyOf(objArr, objArr.length));
        C1483z.m20581e(this, getString(R.string.video_play_error));
        m6225L1(0);
        SmartPickVideo smartPickVideo = (SmartPickVideo) findViewById(R$id.video_player);
        if (smartPickVideo != null) {
            smartPickVideo.setVisibility(8);
        }
        TextView textView = (TextView) findViewById(R$id.fail_tips);
        if (textView != null) {
            textView.setText(R.string.video_fail_tips);
        }
        C1481x c1481x = C1481x.f6880a;
        MoviesDetail moviesDetail = this.f23813C;
        String str2 = null;
        String url = moviesDetail == null ? null : moviesDetail.getUrl();
        MoviesDetail moviesDetail2 = this.f23813C;
        if (moviesDetail2 != null) {
            str2 = moviesDetail2.getTitle();
        }
        c1481x.m20600i("key_long_play_error", url, str2);
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail, com.limit.cache.base.GSYBaseActivityDetail, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        ((SmartPickVideo) findViewById(R$id.video_player)).m5225A();
    }

    @AbstractC7802m
    public final void onBuyEvent(UpdateBuyEvent updateBuyEvent) {
        ((RelativeLayout) findViewById(R$id.rl_pay_view)).setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        Advertisment advertisment = null;
        String str = null;
        switch (view.getId()) {
            case R.id.btn_view_detail /* 2131361960 */:
            case R.id.rl_top_adv /* 2131362582 */:
                MoviesDetail moviesDetail = this.f23813C;
                if (moviesDetail == null) {
                    return;
                }
                if ((moviesDetail == null ? null : moviesDetail.getTop_adv()) == null) {
                    return;
                }
                MoviesDetail moviesDetail2 = this.f23813C;
                if (moviesDetail2 != null) {
                    advertisment = moviesDetail2.getTop_adv();
                }
                C5377i.m7513a(this, advertisment);
                return;
            case R.id.iv_comment /* 2131362266 */:
                ViewPager viewPager = (ViewPager) findViewById(R$id.viewPager);
                if (viewPager != null) {
                    viewPager.setCurrentItem(2);
                }
                MoviesDetail moviesDetail3 = this.f23813C;
                String url = moviesDetail3 == null ? null : moviesDetail3.getUrl();
                MoviesDetail moviesDetail4 = this.f23813C;
                String title = moviesDetail4 == null ? null : moviesDetail4.getTitle();
                MoviesDetail moviesDetail5 = this.f23813C;
                if (moviesDetail5 != null) {
                    str = moviesDetail5.getId();
                }
                C1481x.m20599j("video_long_detail_comment", url, title, str);
                return;
            case R.id.tv_back /* 2131362855 */:
                onBackPressed();
                finish();
                return;
            case R.id.tv_charge /* 2131362862 */:
                if (this.f23822N) {
                    m6206f1();
                    return;
                } else {
                    C5377i.m7531G(this);
                    return;
                }
            case R.id.tv_retry /* 2131362952 */:
                m6204h1();
                return;
            default:
                return;
        }
    }

    @AbstractC7802m
    public final void onCollectEvent(AdMsgEvent adMsgEvent) {
        ((SmartPickVideo) findViewById(R$id.video_player)).m5210o(adMsgEvent);
    }

    @AbstractC7802m
    public final void onCollectEvent(C5382l c5382l) {
        MoviesDetail moviesDetail = this.f23813C;
        if (moviesDetail != null) {
            moviesDetail.setIs_like(1);
        }
        VideoDetailFragment videoDetailFragment = this.f23816H;
        if (videoDetailFragment != null) {
            videoDetailFragment.m6639X();
        }
        VideoIntroFragment videoIntroFragment = this.f23817I;
        if (videoIntroFragment == null) {
            return;
        }
        videoIntroFragment.m6603X();
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_movies_detail);
        getWindow().addFlags(128);
        m6195q1();
        m6193s1();
        m6199m1();
        C7786c.m177c().m164p(this);
        this.f23819K = LoadSir.getDefault().register((LinearLayout) findViewById(R$id.contentView), this);
        m6204h1();
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail, com.limit.cache.base.GSYBaseActivityDetail, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        m6232E1();
        ((SmartPickVideo) findViewById(R$id.video_player)).m5225A();
        C7786c.m177c().m162r(this);
        if (!TextUtils.isEmpty(mo6235C0().getTitleTextView().getText().toString())) {
            String stringForTime = CommonUtil.stringForTime(mo6235C0().getCurrentPositionWhenPlaying());
            HashMap hashMap = new HashMap();
            hashMap.put("name", ((Object) mo6235C0().getTitleTextView().getText()) + "(播放时长：" + ((Object) stringForTime) + ')');
            MobclickAgent.onEventValue(ApplicationC5344b.f22811h, SdkVersion.MINI_VERSION, hashMap, mo6235C0().getDuration());
        }
        C1478w.C1479a c1479a = C1478w.f6876a;
        MoviesDetail moviesDetail = this.f23813C;
        c1479a.m20612d(C7261l.m1857k("play_time", moviesDetail == null ? null : moviesDetail.getId()), Integer.valueOf(mo6235C0().getCurrentPositionWhenPlaying()));
        CountDownTimer countDownTimer = this.f23812B;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f23812B = null;
        OrientationUtils orientationUtils = this.f22821w;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
        C6223c.m5016v();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        C7261l.m1863e(intent, "intent");
        super.onNewIntent(intent);
        String stringExtra = intent.getStringExtra("movies_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f23824P = stringExtra;
        m6204h1();
    }

    @AbstractC7802m
    public final void onPreViewEvent(C5402v c5402v) {
        SmartPickVideo smartPickVideo;
        C7261l.m1863e(c5402v, "moviesPreview");
        String m7377a = c5402v.m7377a();
        long m6203i1 = m6203i1();
        long m7442a = C5383m.f22899a.m7442a(m7377a);
        if (m7442a >= m6203i1) {
            SmartPickVideo smartPickVideo2 = (SmartPickVideo) findViewById(R$id.video_player);
            if (smartPickVideo2 == null) {
                return;
            }
            smartPickVideo2.m5205t(m6203i1);
            return;
        }
        int i = R$id.video_player;
        SmartPickVideo smartPickVideo3 = (SmartPickVideo) findViewById(i);
        if (smartPickVideo3 != null) {
            smartPickVideo3.m5205t(m7442a);
        }
        SmartPickVideo smartPickVideo4 = (SmartPickVideo) findViewById(i);
        boolean z = false;
        if (smartPickVideo4 != null && smartPickVideo4.isInPlayingState()) {
            z = true;
        }
        if (z || (smartPickVideo = (SmartPickVideo) findViewById(i)) == null) {
            return;
        }
        smartPickVideo.startPlayLogic();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        m6204h1();
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail, com.limit.cache.base.GSYBaseActivityDetail, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        SmartPickVideo smartPickVideo;
        super.onResume();
        if (this.f22819u || !this.f23821M || (smartPickVideo = (SmartPickVideo) findViewById(R$id.video_player)) == null) {
            return;
        }
        smartPickVideo.startPlayLogic();
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void updateUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        this.f23823O = true;
        TextView textView = (TextView) findViewById(R$id.fail_tips);
        if (textView != null) {
            textView.setText("");
        }
        m6204h1();
        ((SmartPickVideo) findViewById(R$id.video_player)).m5216i();
        m6192t1();
    }

    /* renamed from: v1 */
    public boolean m6190v1() {
        if (m7665L0().isEmpty()) {
            ((SmartPickVideo) findViewById(R$id.video_player)).m5216i();
            return false;
        }
        return true;
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail, com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: z0 */
    public void mo6186z0() {
    }
}
