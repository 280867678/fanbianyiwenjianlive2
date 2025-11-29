package com.limit.cache.p348ui.page.main;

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
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.ComponentCallbacks2C3565l;
import com.bumptech.glide.p296r.C3985f;
import com.google.android.material.tabs.TabLayout;
import com.gyf.immersionbar.AbstractC5170n;
import com.gyf.immersionbar.C5154d;
import com.gyf.immersionbar.C5160h;
import com.gyf.immersionbar.EnumC5152b;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5414t;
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
import com.limit.cache.p340c.C5447b;
import com.limit.cache.p341d.C5462a0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p341d.C5483m;
import com.limit.cache.p341d.C5484n;
import com.limit.cache.p343f.AbstractC5582b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5651b0;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p348ui.fragment.VideoDetailFragment;
import com.limit.cache.p348ui.fragment.VideoDiscussFragment;
import com.limit.cache.p348ui.fragment.VideoIntroFragment;
import com.limit.cache.p348ui.widget.GSYADVideoPlayer;
import com.limit.cache.p348ui.widget.SmartPickVideo;
import com.limit.shortvideo.p352dc.LongAdDataItem;
import com.p490wr.p491xf0493707.R;
import com.shuyu.gsyvideoplayer.C6565c;
import com.shuyu.gsyvideoplayer.p361k.C6573a;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import me.bakumon.library.view.BulletinView;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p089d.p090a.p093l.C1495y;
import p063c.p089d.p090a.p093l.C1498z;
import p421e.p422a.p423a.p424a.C7420b;
import p426f.C7487r;
import p426f.p429c0.C7455i;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity */
/* loaded from: classes.dex */
public final class MoviesDetailActivity extends GSYBaseADActivityDetail<SmartPickVideo, GSYADVideoPlayer> implements View.OnClickListener, Callback.OnReloadListener {

    /* renamed from: A */
    public static final C6067a f24428A = new C6067a(null);

    /* renamed from: B */
    private CountDownTimer f24429B;

    /* renamed from: C */
    private MoviesDetail f24430C;

    /* renamed from: H */
    private VideoDetailFragment f24433H;

    /* renamed from: I */
    private VideoIntroFragment f24434I;

    /* renamed from: J */
    private VideoDiscussFragment f24435J;

    /* renamed from: K */
    private LoadService<?> f24436K;

    /* renamed from: L */
    private long f24437L;

    /* renamed from: N */
    private boolean f24439N;

    /* renamed from: O */
    public boolean f24440O;

    /* renamed from: D */
    private ArrayList<String> f24431D = new ArrayList<>();

    /* renamed from: G */
    private ArrayList<Fragment> f24432G = new ArrayList<>();

    /* renamed from: M */
    private boolean f24438M = true;

    /* renamed from: P */
    public String f24441P = "";

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$a */
    /* loaded from: classes.dex */
    public static final class C6067a {
        private C6067a() {
        }

        public /* synthetic */ C6067a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final void m6491a(Context context, String str) {
            Bundle bundle = new Bundle();
            bundle.putString("movies_id", str);
            C5477j.m8321V(context, MoviesDetailActivity.class, bundle);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$b */
    /* loaded from: classes.dex */
    public static final class C6068b extends AbstractC5583c<Map<String, ? extends String>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6068b(boolean z) {
            super(r1, z);
            MoviesDetailActivity.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: g */
        public void mo6488g(Throwable th, String str) {
            String m2281f;
            super.mo6488g(th, str);
            StringBuilder sb = new StringBuilder();
            sb.append("播放错误，接口报错：");
            sb.append((Object) C5479l.m8254h());
            sb.append("/api/movie/addPlay,参数id=");
            sb.append(MoviesDetailActivity.this.f24441P);
            sb.append("错误信息：");
            String str2 = null;
            sb.append((Object) (th == null ? null : th.getMessage()));
            sb.append("+nmsg=+");
            sb.append((Object) str);
            m2281f = C7455i.m2281f(sb.toString());
            C1498z c1498z = C1498z.f6887a;
            MoviesDetail moviesDetail = MoviesDetailActivity.this.f24430C;
            String url = moviesDetail == null ? null : moviesDetail.getUrl();
            MoviesDetail moviesDetail2 = MoviesDetailActivity.this.f24430C;
            if (moviesDetail2 != null) {
                str2 = moviesDetail2.getTitle();
            }
            c1498z.m21612i("key_long_interface_error", url, C7603l.m1974k(str2, m2281f));
            c1498z.m21615f(MoviesDetailActivity.this, m2281f);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(Map<String, String> map) {
            String m1974k = C7603l.m1974k(map == null ? null : map.get("re_today_view_times"), "");
            boolean z = true;
            MoviesDetailActivity.this.f24438M = !C7603l.m1984a(m1974k, "0");
            C8162c.m177c().m168l(new WatchCountChangesEvent());
            if (!C7603l.m1984a(m1974k, "0")) {
                RelativeLayout relativeLayout = (RelativeLayout) MoviesDetailActivity.this.findViewById(R$id.rl_top_adv);
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(8);
                }
                if (!MoviesDetailActivity.this.m6541F1()) {
                    return;
                }
                MoviesDetailActivity.this.m8480a1();
            } else if (MoviesDetailActivity.this.f24430C == null) {
            } else {
                MoviesDetail moviesDetail = MoviesDetailActivity.this.f24430C;
                if (moviesDetail == null || moviesDetail.getIs_buy() != 1) {
                    z = false;
                }
                if (z) {
                    return;
                }
                ApplicationC5437b.f23061h.m15529q("0");
                C5484n.m8218q(MoviesDetailActivity.this);
                MoviesDetailActivity.this.m6521V1(0);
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
    public static final class C6069c extends AbstractC5583c<MovieBuyResult> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6069c() {
            super(r2, true);
            MoviesDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(MovieBuyResult movieBuyResult) {
            Integer valueOf = movieBuyResult == null ? null : Integer.valueOf(movieBuyResult.getMovie_code());
            if (valueOf != null && valueOf.intValue() == 1) {
                MoviesDetailActivity.this.m6523T1("购买失败，余额不足");
            } else if (valueOf == null || valueOf.intValue() != 3) {
            } else {
                MoviesDetail moviesDetail = MoviesDetailActivity.this.f24430C;
                if (moviesDetail != null) {
                    moviesDetail.setIs_buy(1);
                }
                MoviesDetailActivity.this.m6500r1();
                C8162c.m177c().m168l(new MovieBuyEvent(MoviesDetailActivity.this.f24441P));
                C1467b0.m21713e(MoviesDetailActivity.this, "购买成功，开始播放");
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$d */
    /* loaded from: classes.dex */
    public static final class C6070d extends AbstractC5583c<MoviesDetail> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6070d(boolean z) {
            super(r1, z);
            MoviesDetailActivity.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            super.mo5536f(str);
            MoviesDetailActivity.this.m6521V1(0);
            SmartPickVideo smartPickVideo = (SmartPickVideo) MoviesDetailActivity.this.findViewById(R$id.video_player);
            if (smartPickVideo != null) {
                smartPickVideo.setVisibility(8);
            }
            LoadService loadService = MoviesDetailActivity.this.f24436K;
            if (loadService == null) {
                return;
            }
            loadService.showCallback(C5447b.class);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: g */
        public void mo6488g(Throwable th, String str) {
            String m2281f;
            super.mo6488g(th, str);
            if (C7603l.m1984a(str, "该片源已下架")) {
                LoadService loadService = MoviesDetailActivity.this.f24436K;
                if (loadService == null) {
                    return;
                }
                loadService.showCallback(C5447b.class);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("播放错误，接口报错：");
            sb.append((Object) C5479l.m8254h());
            sb.append("/api/movie/play,参数id=");
            sb.append(MoviesDetailActivity.this.f24441P);
            sb.append("错误信息：");
            String str2 = null;
            sb.append((Object) (th == null ? null : th.getMessage()));
            sb.append("+nmsg=+");
            sb.append((Object) str);
            m2281f = C7455i.m2281f(sb.toString());
            C1498z c1498z = C1498z.f6887a;
            MoviesDetail moviesDetail = MoviesDetailActivity.this.f24430C;
            String url = moviesDetail == null ? null : moviesDetail.getUrl();
            MoviesDetail moviesDetail2 = MoviesDetailActivity.this.f24430C;
            if (moviesDetail2 != null) {
                str2 = moviesDetail2.getTitle();
            }
            c1498z.m21612i("key_long_interface_error", url, C7603l.m1974k(str2, m2281f));
            c1498z.m21615f(MoviesDetailActivity.this, m2281f);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(MoviesDetail moviesDetail) {
            LoadService loadService = MoviesDetailActivity.this.f24436K;
            if (loadService != null) {
                loadService.showSuccess();
            }
            if (moviesDetail != null) {
                MoviesDetailActivity.this.f24430C = moviesDetail;
                MoviesDetailActivity.this.m6521V1(3);
                SmartPickVideo smartPickVideo = (SmartPickVideo) MoviesDetailActivity.this.findViewById(R$id.video_player);
                if (smartPickVideo != null) {
                    smartPickVideo.setVisibility(0);
                }
                MoviesDetailActivity.this.m6525R1(moviesDetail);
                C1498z.m21611j("video_long_detail", moviesDetail.getUrl(), moviesDetail.getTitle(), MoviesDetailActivity.this.f24441P);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$e */
    /* loaded from: classes.dex */
    public static final class C6071e implements SmartPickVideo.AbstractC6475a {
        C6071e() {
            MoviesDetailActivity.this = r1;
        }

        @Override // com.limit.cache.p348ui.widget.SmartPickVideo.AbstractC6475a
        public void onCompletion() {
            List<LongAdDataItem> m8483V0 = MoviesDetailActivity.this.m8483V0();
            C7603l.m1981d(m8483V0, "adList");
            if (!m8483V0.isEmpty()) {
                List<LongAdDataItem> m8483V02 = MoviesDetailActivity.this.m8483V0();
                C7603l.m1981d(m8483V02, "adList");
                MoviesDetailActivity moviesDetailActivity = MoviesDetailActivity.this;
                for (LongAdDataItem longAdDataItem : m8483V02) {
                    if (longAdDataItem.getType() == 2) {
                        int i = R$id.video_player;
                        if (((SmartPickVideo) moviesDetailActivity.findViewById(i)).isIfCurrentIsFullscreen()) {
                            ((SmartPickVideo) moviesDetailActivity.findViewById(i)).removeFullWindowViewOnly();
                        }
                        moviesDetailActivity.mo6520W0().setUrl(longAdDataItem.getUrl_path()).build((StandardGSYVideoPlayer) moviesDetailActivity.mo6518X0());
                        moviesDetailActivity.m8480a1();
                    }
                }
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$f */
    /* loaded from: classes.dex */
    public static final class C6072f extends AbstractC5583c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6072f() {
            super(r2, false);
            MoviesDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$g */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC6073g extends CountDownTimer {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC6073g(long j) {
            super(j, 100L);
            MoviesDetailActivity.this = r3;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            SmartPickVideo smartPickVideo;
            MoviesDetailActivity.this.m6504n1();
            if (((GSYBaseActivityDetail) MoviesDetailActivity.this).f23070v || (smartPickVideo = (SmartPickVideo) MoviesDetailActivity.this.findViewById(R$id.video_player)) == null) {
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
    public static final class C6074h extends AbstractC5583c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6074h() {
            super(r2, true);
            MoviesDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, MoviesDetailActivity.this.getString(R.string.comment_success));
            EditText editText = (EditText) MoviesDetailActivity.this.findViewById(R$id.et_reply);
            if (editText != null) {
                editText.setText("");
            }
            VideoDiscussFragment videoDiscussFragment = MoviesDetailActivity.this.f24435J;
            if (videoDiscussFragment != null) {
                videoDiscussFragment.m7178b0();
            }
            MoviesDetail moviesDetail = MoviesDetailActivity.this.f24430C;
            if (moviesDetail != null) {
                MoviesDetail moviesDetail2 = MoviesDetailActivity.this.f24430C;
                Integer valueOf = moviesDetail2 == null ? null : Integer.valueOf(moviesDetail2.getComment_num() + 1);
                C7603l.m1982c(valueOf);
                moviesDetail.setComment_num(valueOf.intValue());
            }
            MoviesDetailActivity moviesDetailActivity = MoviesDetailActivity.this;
            moviesDetailActivity.m6522U1(moviesDetailActivity.f24430C);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$i */
    /* loaded from: classes.dex */
    public static final class C6075i extends AbstractC7605m implements AbstractC7567a<C7487r> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6075i() {
            super(0);
            MoviesDetailActivity.this = r1;
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ C7487r mo851b() {
            m6486d();
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m6486d() {
            MoviesDetailActivity.this.m6502p1();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$j */
    /* loaded from: classes.dex */
    public static final class C6076j extends AbstractC7605m implements AbstractC7567a<C7487r> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6076j() {
            super(0);
            MoviesDetailActivity.this = r1;
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ C7487r mo851b() {
            m6485d();
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m6485d() {
            C5477j.m8318Y(MoviesDetailActivity.this);
        }
    }

    /* renamed from: A1 */
    private final void m6546A1() {
        C5160h.m9301q0(this).m9356D(EnumC5152b.FLAG_HIDE_STATUS_BAR).m9345O(R.color.white).m9347M(true).m9308n(false).m9343Q(true).m9335Y(new AbstractC5170n() { // from class: com.limit.cache.ui.page.main.p
            {
                MoviesDetailActivity.this = this;
            }

            @Override // com.gyf.immersionbar.AbstractC5170n
            /* renamed from: a */
            public final void mo6166a(C5154d c5154d) {
                MoviesDetailActivity.m6545B1(MoviesDetailActivity.this, c5154d);
            }
        }).m9355E();
    }

    /* renamed from: B1 */
    public static final void m6545B1(MoviesDetailActivity moviesDetailActivity, C5154d c5154d) {
        C7603l.m1980e(moviesDetailActivity, "this$0");
        C7603l.m1980e(c5154d, "barProperties");
        moviesDetailActivity.m6503o1(c5154d);
    }

    /* renamed from: C1 */
    private final void m6544C1() {
        m6543D1();
        this.f24431D = new ArrayList<>();
        String stringExtra = getIntent().getStringExtra("movies_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f24441P = stringExtra;
        this.f24431D.add(getString(R.string.video));
        this.f24431D.add(getString(R.string.introduce));
        this.f24431D.add(getString(R.string.discuss));
    }

    /* renamed from: D1 */
    private final void m6543D1() {
        BulletinView bulletinView = (BulletinView) findViewById(R.id.bulletin_view);
        CardView cardView = (CardView) findViewById(R.id.cv_view_win);
        if (!ApplicationC5437b.f23061h.m15537i()) {
            C5484n.m8226i(cardView, bulletinView, "5");
        } else if (cardView == null) {
        } else {
            cardView.setVisibility(8);
        }
    }

    /* renamed from: E1 */
    private final boolean m6542E1() {
        TextView textView = (TextView) findViewById(R.id.tv_tips);
        TextView textView2 = (TextView) findViewById(R.id.tv_charge);
        findViewById(R.id.tv_recharge).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.r
            {
                MoviesDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoviesDetailActivity.m6516b1(MoviesDetailActivity.this, view);
            }
        });
        MoviesDetail moviesDetail = this.f24430C;
        String str = null;
        Integer valueOf = moviesDetail == null ? null : Integer.valueOf(moviesDetail.getType());
        MoviesDetail moviesDetail2 = this.f24430C;
        Integer valueOf2 = moviesDetail2 == null ? null : Integer.valueOf(moviesDetail2.getIs_buy());
        if (valueOf == null || valueOf.intValue() != 2) {
            if (valueOf == null || valueOf.intValue() != 3) {
                View findViewById = findViewById(R$id.layoutOther);
                if (findViewById != null) {
                    findViewById.setVisibility(8);
                }
                return true;
            } else if (ApplicationC5437b.f23061h.m15537i()) {
                return true;
            } else {
                this.f24439N = false;
                textView.setText(R.string.video_vip_tips);
                m6521V1(1);
                textView2.setText(R.string.open_now);
                return ApplicationC5437b.f23061h.m15537i();
            }
        }
        this.f24439N = true;
        textView.setText(R.string.video_pay_tips);
        StringBuilder sb = new StringBuilder();
        sb.append((char) 165);
        MoviesDetail moviesDetail3 = this.f24430C;
        if (moviesDetail3 != null) {
            str = moviesDetail3.getPrice();
        }
        sb.append((Object) str);
        sb.append(' ');
        sb.append(getString(R.string.buy_now));
        textView2.setText(sb.toString());
        if (valueOf2 != null && valueOf2.intValue() == 0 && !ApplicationC5437b.f23061h.m15536j()) {
            View findViewById2 = findViewById(R$id.layoutOther);
            if (findViewById2 != null) {
                findViewById2.setVisibility(0);
            }
            m6521V1(1);
            return false;
        }
        View findViewById3 = findViewById(R$id.layoutOther);
        if (findViewById3 != null) {
            findViewById3.setVisibility(8);
        }
        m6521V1(3);
        return true;
    }

    /* renamed from: P1 */
    private final void m6527P1() {
        if (!m6542E1()) {
            this.f24438M = false;
            return;
        }
        MoviesDetail moviesDetail = this.f24430C;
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
            m6504n1();
            return;
        }
        C1457d.C1458a c1458a = C1457d.f6844a;
        ImageView imageView = (ImageView) findViewById(R$id.iv_top_adv);
        if (top_adv != null) {
            str = top_adv.getPic();
        }
        c1458a.m21744g(imageView, str, 0);
        CountDownTimerC6073g countDownTimerC6073g = new CountDownTimerC6073g(6000L);
        this.f24429B = countDownTimerC6073g;
        Objects.requireNonNull(countDownTimerC6073g, "null cannot be cast to non-null type android.os.CountDownTimer");
        countDownTimerC6073g.start();
    }

    /* renamed from: Q1 */
    private final void m6526Q1(String str) {
        C5594i.m7839b().m7908e1(this.f24441P, str).m2583k(C1493w.m21634f(this)).mo2505d(new C6074h());
    }

    /* renamed from: R1 */
    public final void m6525R1(MoviesDetail moviesDetail) {
        ImageView backButton;
        TextView titleTextView;
        int i = R$id.video_player;
        SmartPickVideo smartPickVideo = (SmartPickVideo) findViewById(i);
        if (smartPickVideo != null) {
            smartPickVideo.setSourcePosition(0);
        }
        CountDownTimer countDownTimer = this.f24429B;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f24429B = null;
        m6522U1(moviesDetail);
        m8473R0();
        m6527P1();
        SmartPickVideo smartPickVideo2 = (SmartPickVideo) findViewById(i);
        if (smartPickVideo2 != null && (titleTextView = smartPickVideo2.getTitleTextView()) != null) {
            titleTextView.setTextSize(14.0f);
            titleTextView.setMaxLines(1);
            titleTextView.setSingleLine(true);
            titleTextView.setEllipsize(TextUtils.TruncateAt.END);
        }
        SmartPickVideo smartPickVideo3 = (SmartPickVideo) findViewById(i);
        if (smartPickVideo3 != null && (backButton = smartPickVideo3.getBackButton()) != null) {
            backButton.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.u
                {
                    MoviesDetailActivity.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MoviesDetailActivity.m6524S1(MoviesDetailActivity.this, view);
                }
            });
        }
        this.f24433H = VideoDetailFragment.f23803c.m7191a(this.f24430C, new C6075i());
        this.f24434I = VideoIntroFragment.f23828c.m7149a(this.f24430C);
        this.f24435J = VideoDiscussFragment.f23812c.m7175a(this.f24430C);
        ArrayList<Fragment> arrayList = new ArrayList<>();
        this.f24432G = arrayList;
        VideoDetailFragment videoDetailFragment = this.f24433H;
        C7603l.m1982c(videoDetailFragment);
        arrayList.add(videoDetailFragment);
        ArrayList<Fragment> arrayList2 = this.f24432G;
        VideoIntroFragment videoIntroFragment = this.f24434I;
        C7603l.m1982c(videoIntroFragment);
        arrayList2.add(videoIntroFragment);
        ArrayList<Fragment> arrayList3 = this.f24432G;
        VideoDiscussFragment videoDiscussFragment = this.f24435J;
        C7603l.m1982c(videoDiscussFragment);
        arrayList3.add(videoDiscussFragment);
        AbstractC0557j m25370m0 = m25370m0();
        C7603l.m1981d(m25370m0, "supportFragmentManager");
        C5414t c5414t = new C5414t(m25370m0, this.f24432G, this.f24431D);
        int i2 = R$id.viewPager;
        ViewPager viewPager = (ViewPager) findViewById(i2);
        if (viewPager != null) {
            viewPager.setAdapter(c5414t);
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

    /* renamed from: S1 */
    public static final void m6524S1(MoviesDetailActivity moviesDetailActivity, View view) {
        C7603l.m1980e(moviesDetailActivity, "this$0");
        moviesDetailActivity.finish();
    }

    /* renamed from: T1 */
    public final void m6523T1(String str) {
        C5484n.f23179a.m8221n(this, str, new C6076j());
    }

    /* renamed from: U1 */
    public final void m6522U1(MoviesDetail moviesDetail) {
        if (!(moviesDetail != null && moviesDetail.getComment_num() == 0)) {
            int i = R$id.tv_comment_num;
            TextView textView = (TextView) findViewById(i);
            if (textView != null) {
                textView.setVisibility(0);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(moviesDetail == null ? null : Integer.valueOf(moviesDetail.getComment_num()));
            sb.append("");
            C1478j.m21679o(sb.toString(), (TextView) findViewById(i));
        }
    }

    /* renamed from: W1 */
    public static final void m6519W1(MoviesDetailActivity moviesDetailActivity, View view) {
        C7603l.m1980e(moviesDetailActivity, "this$0");
        moviesDetailActivity.finish();
    }

    /* renamed from: X1 */
    public static final void m6517X1(Context context, String str) {
        f24428A.m6491a(context, str);
    }

    /* renamed from: b1 */
    public static final void m6516b1(MoviesDetailActivity moviesDetailActivity, View view) {
        C7603l.m1980e(moviesDetailActivity, "this$0");
        C5477j.m8318Y(moviesDetailActivity);
    }

    /* renamed from: n1 */
    public final void m6504n1() {
        C5594i.m7839b().m7919b(this.f24441P).m2583k(C1493w.m21634f(this)).mo2505d(new C6068b(this.f24440O));
    }

    /* renamed from: o1 */
    private final void m6503o1(C5154d c5154d) {
        if (c5154d.m9378b()) {
            findViewById(R.id.cstl).setPadding(0, c5154d.m9379a(), 0, 0);
        }
    }

    /* renamed from: p1 */
    public final void m6502p1() {
        if (ApplicationC5437b.f23061h.m15534l()) {
            C5477j.m8341B(this);
        } else {
            C5594i.m7839b().m7894j0(this.f24441P).m2583k(C1493w.m21634f(this)).mo2505d(new C6069c());
        }
    }

    /* renamed from: q1 */
    private final C6573a m6501q1() {
        C6573a seekRatio = new C6573a().setCacheWithPlay(true).setVideoTitle(" ").setFullHideActionBar(true).setFullHideStatusBar(true).setIsTouchWiget(true).setRotateViewAuto(false).setLockLand(false).setShowFullAnimation(false).setNeedLockFull(true).setSeekRatio(1.0f);
        C7603l.m1981d(seekRatio, "GSYVideoOptionBuilder()\n            .setCacheWithPlay(true)\n            .setVideoTitle(\" \")\n            .setFullHideActionBar(true)\n            .setFullHideStatusBar(true)\n            .setIsTouchWiget(true)\n            .setRotateViewAuto(false)\n            .setLockLand(false)\n            .setShowFullAnimation(false) //打开动画\n            .setNeedLockFull(true)\n            .setSeekRatio(1f)");
        return seekRatio;
    }

    /* renamed from: s1 */
    private final long m6499s1() {
        try {
            return C6565c.m5147r().getDuration();
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    /* renamed from: t1 */
    public static final void m6498t1(MoviesDetailActivity moviesDetailActivity, View view) {
        C7603l.m1980e(moviesDetailActivity, "this$0");
        moviesDetailActivity.onBackPressed();
        moviesDetailActivity.finish();
    }

    /* renamed from: v1 */
    private final List<Quality> m6496v1(Definition definition) {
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
            MoviesDetail moviesDetail = this.f24430C;
            arrayList.add(new Quality(moviesDetail == null ? null : moviesDetail.getUrl(), "高清", true));
        }
        return arrayList;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: w1 */
    private final void m6495w1() {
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
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_comment);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(this);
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
            editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.limit.cache.ui.page.main.w
                {
                    MoviesDetailActivity.this = this;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    boolean m6494x1;
                    m6494x1 = MoviesDetailActivity.m6494x1(MoviesDetailActivity.this, view, motionEvent);
                    return m6494x1;
                }
            });
        }
        View findViewById = findViewById(R$id.vw_full);
        if (findViewById != null) {
            findViewById.setOnTouchListener(new View.OnTouchListener() { // from class: com.limit.cache.ui.page.main.q
                {
                    MoviesDetailActivity.this = this;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    boolean m6493y1;
                    m6493y1 = MoviesDetailActivity.m6493y1(MoviesDetailActivity.this, view, motionEvent);
                    return m6493y1;
                }
            });
        }
        EditText editText2 = (EditText) findViewById(i);
        if (editText2 != null) {
            editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.limit.cache.ui.page.main.s
                {
                    MoviesDetailActivity.this = this;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                    boolean m6492z1;
                    m6492z1 = MoviesDetailActivity.m6492z1(MoviesDetailActivity.this, textView3, i2, keyEvent);
                    return m6492z1;
                }
            });
        }
        ((SmartPickVideo) findViewById(R$id.video_player)).setPlayCompletionCallback(new C6071e());
    }

    /* renamed from: x1 */
    public static final boolean m6494x1(MoviesDetailActivity moviesDetailActivity, View view, MotionEvent motionEvent) {
        C7603l.m1980e(moviesDetailActivity, "this$0");
        C7603l.m1980e(motionEvent, "event");
        if (motionEvent.getAction() != 0 || !ApplicationC5437b.f23061h.m15534l()) {
            return false;
        }
        C5477j.m8341B(moviesDetailActivity);
        EditText editText = (EditText) moviesDetailActivity.findViewById(R$id.et_reply);
        if (editText == null) {
            return false;
        }
        editText.clearFocus();
        return false;
    }

    /* renamed from: y1 */
    public static final boolean m6493y1(MoviesDetailActivity moviesDetailActivity, View view, MotionEvent motionEvent) {
        C7603l.m1980e(moviesDetailActivity, "this$0");
        C5651b0.m7694a(moviesDetailActivity, (SmartPickVideo) moviesDetailActivity.findViewById(R$id.video_player));
        return false;
    }

    /* renamed from: z1 */
    public static final boolean m6492z1(MoviesDetailActivity moviesDetailActivity, TextView textView, int i, KeyEvent keyEvent) {
        C7603l.m1980e(moviesDetailActivity, "this$0");
        if (i == 4 || (keyEvent != null && keyEvent.getKeyCode() == 66)) {
            EditText editText = (EditText) moviesDetailActivity.findViewById(R$id.et_reply);
            String valueOf = String.valueOf(editText == null ? null : editText.getText());
            int length = valueOf.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                boolean z2 = C7603l.m1978g(valueOf.charAt(!z ? i2 : length), 32) <= 0;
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
                C1467b0.m21713e(moviesDetailActivity, moviesDetailActivity.getString(R.string.input_comment_content_tips));
                return true;
            }
            moviesDetailActivity.m6526Q1(obj);
            return true;
        }
        return false;
    }

    /* renamed from: F1 */
    public boolean m6541F1() {
        if (m8483V0().isEmpty()) {
            ((SmartPickVideo) findViewById(R$id.video_player)).m5345i();
            return false;
        }
        return true;
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail, com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: J0 */
    public void mo6537J0() {
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: K0 */
    public boolean mo6535K0() {
        return false;
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: L0 */
    public void mo6533L0() {
        C1495y.C1496a c1496a = C1495y.f6883a;
        MoviesDetail moviesDetail = this.f24430C;
        String str = null;
        Object m21627a = c1496a.m21627a(C7603l.m1974k("play_time", moviesDetail == null ? null : moviesDetail.getId()), 0);
        Objects.requireNonNull(m21627a, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) m21627a).intValue();
        SmartPickVideo smartPickVideo = (SmartPickVideo) findViewById(R$id.video_player);
        if (smartPickVideo == null) {
            return;
        }
        MoviesDetail moviesDetail2 = this.f24430C;
        smartPickVideo.m5340n(moviesDetail2 == null ? null : moviesDetail2.getCover(), R.drawable.empty_drawable);
        smartPickVideo.setRotateViewAuto(false);
        smartPickVideo.setShowFullAnimation(false);
        smartPickVideo.setNeedLockFull(true);
        smartPickVideo.setSeekOnStart(intValue);
        smartPickVideo.setSeekRatio(20.0f);
        smartPickVideo.setLooping(false);
        MoviesDetail moviesDetail3 = this.f24430C;
        List<Quality> m6496v1 = m6496v1(moviesDetail3 == null ? null : moviesDetail3.getDefinition());
        if (!m6496v1.isEmpty()) {
            MoviesDetail moviesDetail4 = this.f24430C;
            boolean z = m6496v1(moviesDetail4 == null ? null : moviesDetail4.getDefinition()).size() <= 1;
            Map<String, String> m7639g = C5677p.m7639g();
            MoviesDetail moviesDetail5 = this.f24430C;
            if (moviesDetail5 != null) {
                str = moviesDetail5.getTitle();
            }
            smartPickVideo.m5332v(m6496v1, z, null, m7639g, str);
        }
        smartPickVideo.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.v
            {
                MoviesDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoviesDetailActivity.m6498t1(MoviesDetailActivity.this, view);
            }
        });
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail, com.limit.cache.base.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: M */
    public void mo5124M(String str, Object... objArr) {
        SmartPickVideo smartPickVideo;
        C7603l.m1980e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7603l.m1980e(objArr, "objects");
        super.mo5124M(str, Arrays.copyOf(objArr, objArr.length));
        this.f24437L = System.currentTimeMillis();
        if (this.f24438M || (smartPickVideo = (SmartPickVideo) findViewById(R$id.video_player)) == null) {
            return;
        }
        smartPickVideo.onVideoPause();
    }

    /* renamed from: O1 */
    public final void m6528O1() {
        if (this.f24437L == 0) {
            return;
        }
        C1474g.C1475a c1475a = C1474g.f6864a;
        c1475a.m21703b("=========", this.f24441P + "--" + this.f24437L);
        AbstractC5582b m7839b = C5594i.m7839b();
        String str = this.f24441P;
        StringBuilder sb = new StringBuilder();
        long j = this.f24437L;
        long j2 = (long) IjkMediaCodecInfo.RANK_MAX;
        sb.append(j / j2);
        sb.append("");
        String sb2 = sb.toString();
        m7839b.m7969C0(str, sb2, (System.currentTimeMillis() / j2) + "").m2583k(C1493w.m21635e(this)).mo2505d(new C6072f());
        MoviesDetail moviesDetail = this.f24430C;
        String str2 = null;
        String url = moviesDetail == null ? null : moviesDetail.getUrl();
        MoviesDetail moviesDetail2 = this.f24430C;
        String title = moviesDetail2 == null ? null : moviesDetail2.getTitle();
        StringBuilder sb3 = new StringBuilder();
        MoviesDetail moviesDetail3 = this.f24430C;
        if (moviesDetail3 != null) {
            str2 = moviesDetail3.getId();
        }
        sb3.append((Object) str2);
        sb3.append("+时长毫秒=+");
        sb3.append(System.currentTimeMillis() - this.f24437L);
        C1498z.m21611j("video_long_detail_time", url, title, sb3.toString());
    }

    /* renamed from: V1 */
    public final void m6521V1(int i) {
        ((ImageView) findViewById(R$id.iv_back)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.t
            {
                MoviesDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoviesDetailActivity.m6519W1(MoviesDetailActivity.this, view);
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
            MoviesDetail moviesDetail = this.f24430C;
            String str = null;
            if (TextUtils.isEmpty(moviesDetail == null ? null : moviesDetail.getCover())) {
                return;
            }
            ComponentCallbacks2C3565l m15081w = ComponentCallbacks2C3509c.m15081w(this);
            MoviesDetail moviesDetail2 = this.f24430C;
            if (moviesDetail2 != null) {
                str = moviesDetail2.getCover();
            }
            m15081w.mo8358w(new ImageModel(str)).mo8413a(C3985f.m13994q0(new C7420b(1, 3))).mo8408c0(R.drawable.default_image_square).mo8391j(R.drawable.default_image_square).m14929B0((ImageView) findViewById(R$id.iv_blur_view));
        }
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail
    /* renamed from: W0 */
    public C6573a mo6520W0() {
        C6573a url;
        String str;
        if (m8483V0() == null || m8483V0().size() <= 0) {
            url = m6501q1().setUrl("");
            str = "{\n            getCommonBuilder().setUrl(\"\")\n        }";
        } else {
            url = m6501q1().setUrl(m8483V0().get(0).getUrl_path()).setMapHeadData(C5677p.m7639g());
            str = "{\n            getCommonBuilder()\n                .setUrl(adList[0].url_path)\n                .setMapHeadData(getCommonHeadMap())\n        }";
        }
        C7603l.m1981d(url, str);
        return url;
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail
    /* renamed from: X0 */
    public GSYADVideoPlayer mo6518X0() {
        GSYADVideoPlayer gSYADVideoPlayer = (GSYADVideoPlayer) findViewById(R$id.adPlayer);
        C7603l.m1981d(gSYADVideoPlayer, "adPlayer");
        return gSYADVideoPlayer;
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail, com.limit.cache.base.GSYBaseActivityDetail, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        ((SmartPickVideo) findViewById(R$id.video_player)).m5354A();
    }

    @AbstractC8178m
    public final void onBuyEvent(UpdateBuyEvent updateBuyEvent) {
        ((RelativeLayout) findViewById(R$id.rl_pay_view)).setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        Advertisment advertisment = null;
        String str = null;
        switch (view.getId()) {
            case R.id.btn_view_detail /* 2131361975 */:
            case R.id.rl_top_adv /* 2131362730 */:
                MoviesDetail moviesDetail = this.f24430C;
                if (moviesDetail == null) {
                    return;
                }
                if ((moviesDetail == null ? null : moviesDetail.getTop_adv()) == null) {
                    return;
                }
                MoviesDetail moviesDetail2 = this.f24430C;
                if (moviesDetail2 != null) {
                    advertisment = moviesDetail2.getTop_adv();
                }
                C5477j.m8316a(this, advertisment);
                return;
            case R.id.ll_comment /* 2131362472 */:
                ViewPager viewPager = (ViewPager) findViewById(R$id.viewPager);
                if (viewPager != null) {
                    viewPager.setCurrentItem(2);
                }
                MoviesDetail moviesDetail3 = this.f24430C;
                String url = moviesDetail3 == null ? null : moviesDetail3.getUrl();
                MoviesDetail moviesDetail4 = this.f24430C;
                String title = moviesDetail4 == null ? null : moviesDetail4.getTitle();
                MoviesDetail moviesDetail5 = this.f24430C;
                if (moviesDetail5 != null) {
                    str = moviesDetail5.getId();
                }
                C1498z.m21611j("video_long_detail_comment", url, title, str);
                return;
            case R.id.tv_back /* 2131363059 */:
                onBackPressed();
                finish();
                return;
            case R.id.tv_charge /* 2131363067 */:
                if (this.f24439N) {
                    m6502p1();
                    return;
                } else {
                    C5477j.m8330M(this);
                    return;
                }
            case R.id.tv_retry /* 2131363185 */:
                m6500r1();
                return;
            default:
                return;
        }
    }

    @AbstractC8178m
    public final void onCollectEvent(AdMsgEvent adMsgEvent) {
        ((SmartPickVideo) findViewById(R$id.video_player)).m5339o(adMsgEvent);
    }

    @AbstractC8178m
    public final void onCollectEvent(C5483m c5483m) {
        MoviesDetail moviesDetail = this.f24430C;
        if (moviesDetail != null) {
            moviesDetail.setIs_like(1);
        }
        VideoDetailFragment videoDetailFragment = this.f24433H;
        if (videoDetailFragment != null) {
            videoDetailFragment.m7193c0();
        }
        VideoIntroFragment videoIntroFragment = this.f24434I;
        if (videoIntroFragment == null) {
            return;
        }
        videoIntroFragment.m7157c0();
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_movies_detail);
        getWindow().addFlags(128);
        m6546A1();
        m6544C1();
        m6495w1();
        C8162c.m177c().m164p(this);
        this.f24436K = LoadSir.getDefault().register((LinearLayout) findViewById(R$id.contentView), this);
        m6500r1();
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail, com.limit.cache.base.GSYBaseActivityDetail, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        m6528O1();
        ((SmartPickVideo) findViewById(R$id.video_player)).m5354A();
        C8162c.m177c().m162r(this);
        if (!TextUtils.isEmpty(mo6531M0().getTitleTextView().getText().toString())) {
            String stringForTime = CommonUtil.stringForTime(mo6531M0().getCurrentPositionWhenPlaying());
            HashMap hashMap = new HashMap();
            hashMap.put("name", ((Object) mo6531M0().getTitleTextView().getText()) + "(播放时长：" + ((Object) stringForTime) + ')');
            MobclickAgent.onEventValue(ApplicationC5437b.f23061h, SdkVersion.MINI_VERSION, hashMap, mo6531M0().getDuration());
        }
        C1495y.C1496a c1496a = C1495y.f6883a;
        MoviesDetail moviesDetail = this.f24430C;
        c1496a.m21624d(C7603l.m1974k("play_time", moviesDetail == null ? null : moviesDetail.getId()), Integer.valueOf(mo6531M0().getCurrentPositionWhenPlaying()));
        CountDownTimer countDownTimer = this.f24429B;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f24429B = null;
        OrientationUtils orientationUtils = this.f23071w;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
        C6565c.m5143v();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        C7603l.m1980e(intent, "intent");
        super.onNewIntent(intent);
        String stringExtra = intent.getStringExtra("movies_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f24441P = stringExtra;
        m6500r1();
    }

    @AbstractC8178m
    public final void onPreViewEvent(C5462a0 c5462a0) {
        SmartPickVideo smartPickVideo;
        C7603l.m1980e(c5462a0, "moviesPreview");
        String m8348a = c5462a0.m8348a();
        long m6499s1 = m6499s1();
        long m8234a = C5484n.f23179a.m8234a(m8348a);
        if (m8234a >= m6499s1) {
            SmartPickVideo smartPickVideo2 = (SmartPickVideo) findViewById(R$id.video_player);
            if (smartPickVideo2 == null) {
                return;
            }
            smartPickVideo2.m5334t(m6499s1);
            return;
        }
        int i = R$id.video_player;
        SmartPickVideo smartPickVideo3 = (SmartPickVideo) findViewById(i);
        if (smartPickVideo3 != null) {
            smartPickVideo3.m5334t(m8234a);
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
        C7603l.m1980e(view, C6817am.f26895aE);
        m6500r1();
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail, com.limit.cache.base.GSYBaseActivityDetail, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        SmartPickVideo smartPickVideo;
        super.onResume();
        if (this.f23069u || !this.f24438M || (smartPickVideo = (SmartPickVideo) findViewById(R$id.video_player)) == null) {
            return;
        }
        smartPickVideo.startPlayLogic();
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: r */
    public void mo5106r(String str, Object... objArr) {
        C7603l.m1980e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7603l.m1980e(objArr, "objects");
        super.mo5106r(str, Arrays.copyOf(objArr, objArr.length));
        C1467b0.m21713e(this, getString(R.string.video_play_error));
        m6521V1(0);
        SmartPickVideo smartPickVideo = (SmartPickVideo) findViewById(R$id.video_player);
        if (smartPickVideo != null) {
            smartPickVideo.setVisibility(8);
        }
        TextView textView = (TextView) findViewById(R$id.fail_tips);
        if (textView != null) {
            textView.setText(R.string.video_fail_tips);
        }
        C1498z c1498z = C1498z.f6887a;
        MoviesDetail moviesDetail = this.f24430C;
        String str2 = null;
        String url = moviesDetail == null ? null : moviesDetail.getUrl();
        MoviesDetail moviesDetail2 = this.f24430C;
        if (moviesDetail2 != null) {
            str2 = moviesDetail2.getTitle();
        }
        c1498z.m21612i("key_long_play_error", url, str2);
    }

    /* renamed from: r1 */
    public final void m6500r1() {
        C5594i.m7839b().m7936T(this.f24441P).m2583k(C1493w.m21634f(this)).mo2505d(new C6070d(this.f24440O));
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: u1 */
    public SmartPickVideo mo6531M0() {
        SmartPickVideo smartPickVideo = (SmartPickVideo) findViewById(R$id.video_player);
        C7603l.m1981d(smartPickVideo, "video_player");
        return smartPickVideo;
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void updateUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        this.f24440O = true;
        TextView textView = (TextView) findViewById(R$id.fail_tips);
        if (textView != null) {
            textView.setText("");
        }
        m6500r1();
        ((SmartPickVideo) findViewById(R$id.video_player)).m5345i();
        m6543D1();
    }
}
