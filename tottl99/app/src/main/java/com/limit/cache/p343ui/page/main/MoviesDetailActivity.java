package com.limit.cache.p343ui.page.main;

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
import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.bean.Advertisment;
import com.basics.frame.bean.ImageModel;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.ComponentCallbacks2C3474l;
import com.bumptech.glide.p292r.C3894f;
import com.google.android.material.tabs.TabLayout;
import com.gyf.immersionbar.AbstractC5072n;
import com.gyf.immersionbar.C5056d;
import com.gyf.immersionbar.C5062h;
import com.gyf.immersionbar.EnumC5054b;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5297p;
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
import com.limit.cache.p336c.C5329b;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p337d.C5357l;
import com.limit.cache.p337d.C5358m;
import com.limit.cache.p337d.C5377v;
import com.limit.cache.p339f.AbstractC5444b;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p341h.C5524w;
import com.limit.cache.p343ui.fragment.VideoDetailFragment;
import com.limit.cache.p343ui.fragment.VideoDiscussFragment;
import com.limit.cache.p343ui.fragment.VideoIntroFragment;
import com.limit.cache.p343ui.widget.GSYADVideoPlayer;
import com.limit.cache.p343ui.widget.SmartPickVideo;
import com.limit.shortvideo.p348dc.LongAdDataItem;
import com.p486fq.p000x2d5a7ca1.R;
import com.shuyu.gsyvideoplayer.C6196c;
import com.shuyu.gsyvideoplayer.p357k.C6204a;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1460w;
import p063c.p089d.p090a.p093l.C1463x;
import p063c.p089d.p090a.p093l.C1465z;
import p418e.p419a.p420a.p421a.C7051b;
import p423f.C7118r;
import p423f.p426c0.C7086i;
import p423f.p437x.p438b.AbstractC7198a;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p478me.bakumon.library.view.BulletinView;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity */
/* loaded from: classes.dex */
public final class MoviesDetailActivity extends GSYBaseADActivityDetail<SmartPickVideo, GSYADVideoPlayer> implements View.OnClickListener, Callback.OnReloadListener {

    /* renamed from: A */
    public static final C5763a f21659A = new C5763a(null);

    /* renamed from: B */
    private CountDownTimer f21660B;

    /* renamed from: C */
    private MoviesDetail f21661C;

    /* renamed from: H */
    private VideoDetailFragment f21664H;

    /* renamed from: I */
    private VideoIntroFragment f21665I;

    /* renamed from: J */
    private VideoDiscussFragment f21666J;

    /* renamed from: K */
    private LoadService<?> f21667K;

    /* renamed from: L */
    private long f21668L;

    /* renamed from: N */
    private boolean f21670N;

    /* renamed from: O */
    public boolean f21671O;

    /* renamed from: D */
    private ArrayList<String> f21662D = new ArrayList<>();

    /* renamed from: G */
    private ArrayList<Fragment> f21663G = new ArrayList<>();

    /* renamed from: M */
    private boolean f21669M = true;

    /* renamed from: P */
    public String f21672P = "";

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$a */
    /* loaded from: classes.dex */
    public static final class C5763a {
        private C5763a() {
        }

        public /* synthetic */ C5763a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final void mo21475a(Context context, String str) {
            Bundle bundle = new Bundle();
            bundle.putString("movies_id", str);
            C5352i.m23813O(context, MoviesDetailActivity.class, bundle);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$b */
    /* loaded from: classes.dex */
    public static final class C5764b extends AbstractC5445c<Map<String, ? extends String>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5764b(boolean z) {
            super(r1, z);
            MoviesDetailActivity.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: g */
        public void mo21076g(Throwable th, String str) {
            String m30304f;
            super.mo21076g(th, str);
            StringBuilder sb = new StringBuilder();
            sb.append("播放错误，\n接口报错：");
            sb.append((Object) C5354k.m23868h());
            sb.append("/api/movie/addPlay,\n参数id=");
            sb.append(MoviesDetailActivity.this.f21672P);
            sb.append("\n错误信息：");
            String str2 = null;
            sb.append((Object) (th == null ? null : th.getMessage()));
            sb.append("+\nmsg=+");
            sb.append((Object) str);
            m30304f = C7086i.m30304f(sb.toString());
            C1463x c1463x = C1463x.f6874a;
            MoviesDetail moviesDetail = MoviesDetailActivity.this.f21661C;
            String url = moviesDetail == null ? null : moviesDetail.getUrl();
            MoviesDetail moviesDetail2 = MoviesDetailActivity.this.f21661C;
            if (moviesDetail2 != null) {
                str2 = moviesDetail2.getTitle();
            }
            c1463x.mo6792i("key_long_interface_error", url, C7234l.m30623k(str2, m30304f));
            c1463x.mo6789f(MoviesDetailActivity.this, m30304f);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(Map<String, String> map) {
            String m30623k = C7234l.m30623k(map == null ? null : map.get("re_today_view_times"), "");
            boolean z = true;
            MoviesDetailActivity.this.f21669M = !C7234l.m30613a(m30623k, "0");
            C7759c.m32683c().mo26425l(new WatchCountChangesEvent());
            if (!C7234l.m30613a(m30623k, "0")) {
                RelativeLayout relativeLayout = (RelativeLayout) MoviesDetailActivity.this.findViewById(R$id.rl_top_adv);
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(8);
                }
                if (!MoviesDetailActivity.this.mo21474v1()) {
                    return;
                }
                MoviesDetailActivity.this.mo19370Q0();
            } else if (MoviesDetailActivity.this.f21661C == null) {
            } else {
                MoviesDetail moviesDetail = MoviesDetailActivity.this.f21661C;
                if (moviesDetail == null || moviesDetail.getIs_buy() != 1) {
                    z = false;
                }
                if (z) {
                    return;
                }
                ApplicationC5319b.f20658h.mo12215q("0");
                C5358m.m23908q(MoviesDetailActivity.this);
                MoviesDetailActivity.this.mo21465L1(0);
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
    public static final class C5765c extends AbstractC5445c<MovieBuyResult> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5765c() {
            super(r2, true);
            MoviesDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(MovieBuyResult movieBuyResult) {
            Integer valueOf = movieBuyResult == null ? null : Integer.valueOf(movieBuyResult.getMovie_code());
            if (valueOf != null && valueOf.intValue() == 1) {
                MoviesDetailActivity.this.m25471J1("购买失败，余额不足");
            } else if (valueOf == null || valueOf.intValue() != 3) {
            } else {
                MoviesDetail moviesDetail = MoviesDetailActivity.this.f21661C;
                if (moviesDetail != null) {
                    moviesDetail.setIs_buy(1);
                }
                MoviesDetailActivity.this.mo21466h1();
                C7759c.m32683c().mo26425l(new MovieBuyEvent(MoviesDetailActivity.this.f21672P));
                C1465z.m7463e(MoviesDetailActivity.this, "购买成功，开始播放");
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$d */
    /* loaded from: classes.dex */
    public static final class C5766d extends AbstractC5445c<MoviesDetail> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5766d(boolean z) {
            super(r1, z);
            MoviesDetailActivity.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            super.mo19353f(str);
            MoviesDetailActivity.this.mo21465L1(0);
            SmartPickVideo smartPickVideo = (SmartPickVideo) MoviesDetailActivity.this.findViewById(R$id.video_player);
            if (smartPickVideo != null) {
                smartPickVideo.setVisibility(8);
            }
            LoadService loadService = MoviesDetailActivity.this.f21667K;
            if (loadService == null) {
                return;
            }
            loadService.showCallback(C5329b.class);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: g */
        public void mo21076g(Throwable th, String str) {
            String m30304f;
            super.mo21076g(th, str);
            if (C7234l.m30613a(str, "该片源已下架")) {
                LoadService loadService = MoviesDetailActivity.this.f21667K;
                if (loadService == null) {
                    return;
                }
                loadService.showCallback(C5329b.class);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("播放错误，接口报错：");
            sb.append((Object) C5354k.m23868h());
            sb.append("/api/movie/play,参数id=");
            sb.append(MoviesDetailActivity.this.f21672P);
            sb.append("错误信息：");
            String str2 = null;
            sb.append((Object) (th == null ? null : th.getMessage()));
            sb.append("+nmsg=+");
            sb.append((Object) str);
            m30304f = C7086i.m30304f(sb.toString());
            C1463x c1463x = C1463x.f6874a;
            MoviesDetail moviesDetail = MoviesDetailActivity.this.f21661C;
            String url = moviesDetail == null ? null : moviesDetail.getUrl();
            MoviesDetail moviesDetail2 = MoviesDetailActivity.this.f21661C;
            if (moviesDetail2 != null) {
                str2 = moviesDetail2.getTitle();
            }
            c1463x.mo6792i("key_long_interface_error", url, C7234l.m30623k(str2, m30304f));
            c1463x.mo6789f(MoviesDetailActivity.this, m30304f);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(MoviesDetail moviesDetail) {
            LoadService loadService = MoviesDetailActivity.this.f21667K;
            if (loadService != null) {
                loadService.showSuccess();
            }
            if (moviesDetail != null) {
                MoviesDetailActivity.this.f21661C = moviesDetail;
                MoviesDetailActivity.this.mo21465L1(3);
                SmartPickVideo smartPickVideo = (SmartPickVideo) MoviesDetailActivity.this.findViewById(R$id.video_player);
                if (smartPickVideo != null) {
                    smartPickVideo.setVisibility(0);
                }
                MoviesDetailActivity.this.m25469H1(moviesDetail);
                C1463x.m7437j("video_long_detail", moviesDetail.getUrl(), moviesDetail.getTitle(), MoviesDetailActivity.this.f21672P);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$e */
    /* loaded from: classes.dex */
    public static final class C5767e implements SmartPickVideo.AbstractC6107a {
        C5767e() {
            MoviesDetailActivity.this = r1;
        }

        @Override // com.limit.cache.p343ui.widget.SmartPickVideo.AbstractC6107a
        public void onCompletion() {
            List<LongAdDataItem> mo19365L0 = MoviesDetailActivity.this.mo19365L0();
            C7234l.m30616d(mo19365L0, "adList");
            if (!mo19365L0.isEmpty()) {
                List<LongAdDataItem> mo19365L02 = MoviesDetailActivity.this.mo19365L0();
                C7234l.m30616d(mo19365L02, "adList");
                MoviesDetailActivity moviesDetailActivity = MoviesDetailActivity.this;
                for (LongAdDataItem longAdDataItem : mo19365L02) {
                    if (longAdDataItem.getType() == 2) {
                        int i = R$id.video_player;
                        if (((SmartPickVideo) moviesDetailActivity.findViewById(i)).isIfCurrentIsFullscreen()) {
                            ((SmartPickVideo) moviesDetailActivity.findViewById(i)).removeFullWindowViewOnly();
                        }
                        moviesDetailActivity.mo19366M0().setUrl(longAdDataItem.getUrl_path()).build((StandardGSYVideoPlayer) moviesDetailActivity.mo19367N0());
                        moviesDetailActivity.mo19370Q0();
                    }
                }
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$f */
    /* loaded from: classes.dex */
    public static final class C5768f extends AbstractC5445c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5768f() {
            super(r2, false);
            MoviesDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$g */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5769g extends CountDownTimer {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5769g(long j) {
            super(j, 100L);
            MoviesDetailActivity.this = r3;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            SmartPickVideo smartPickVideo;
            MoviesDetailActivity.this.m25487d1();
            if (((GSYBaseActivityDetail) MoviesDetailActivity.this).f20667v || (smartPickVideo = (SmartPickVideo) MoviesDetailActivity.this.findViewById(R$id.video_player)) == null) {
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
    public static final class C5770h extends AbstractC5445c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5770h() {
            super(r2, true);
            MoviesDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            C1465z.m7463e(ApplicationC5319b.f20658h, MoviesDetailActivity.this.getString(R.string.comment_success));
            EditText editText = (EditText) MoviesDetailActivity.this.findViewById(R$id.et_reply);
            if (editText != null) {
                editText.setText("");
            }
            VideoDiscussFragment videoDiscussFragment = MoviesDetailActivity.this.f21666J;
            if (videoDiscussFragment != null) {
                videoDiscussFragment.mo21282W();
            }
            MoviesDetail moviesDetail = MoviesDetailActivity.this.f21661C;
            if (moviesDetail != null) {
                MoviesDetail moviesDetail2 = MoviesDetailActivity.this.f21661C;
                Integer valueOf = moviesDetail2 == null ? null : Integer.valueOf(moviesDetail2.getComment_num() + 1);
                C7234l.m30615c(valueOf);
                moviesDetail.setComment_num(valueOf.intValue());
            }
            MoviesDetailActivity moviesDetailActivity = MoviesDetailActivity.this;
            moviesDetailActivity.m25472K1(moviesDetailActivity.f21661C);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$i */
    /* loaded from: classes.dex */
    public static final class C5771i extends AbstractC7236m implements AbstractC7198a<C7118r> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5771i() {
            super(0);
            MoviesDetailActivity.this = r1;
        }

        @Override // p423f.p437x.p438b.AbstractC7198a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ C7118r mo21221b() {
            mo21482d();
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21482d() {
            MoviesDetailActivity.this.m25489f1();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MoviesDetailActivity$j */
    /* loaded from: classes.dex */
    public static final class C5772j extends AbstractC7236m implements AbstractC7198a<C7118r> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5772j() {
            super(0);
            MoviesDetailActivity.this = r1;
        }

        @Override // p423f.p437x.p438b.AbstractC7198a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ C7118r mo21221b() {
            mo21483d();
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21483d() {
            C5352i.m23816R(MoviesDetailActivity.this);
        }
    }

    /* renamed from: F1 */
    private final void m25467F1() {
        if (!m25502u1()) {
            this.f21669M = false;
            return;
        }
        MoviesDetail moviesDetail = this.f21661C;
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
            m25487d1();
            return;
        }
        C1427c.C1428a c1428a = C1427c.f6839a;
        ImageView imageView = (ImageView) findViewById(R$id.iv_top_adv);
        if (top_adv != null) {
            str = top_adv.getPic();
        }
        c1428a.mo6743g(imageView, str, 0);
        CountDownTimerC5769g countDownTimerC5769g = new CountDownTimerC5769g(6000L);
        this.f21660B = countDownTimerC5769g;
        Objects.requireNonNull(countDownTimerC5769g, "null cannot be cast to non-null type android.os.CountDownTimer");
        countDownTimerC5769g.start();
    }

    /* renamed from: G1 */
    private final void m25468G1(String str) {
        C5456i.m24297b().mo20995I0(this.f21672P, str).mo24599k(C1459v.m7424f(this)).mo24598d(new C5770h());
    }

    /* renamed from: H1 */
    public final void m25469H1(MoviesDetail moviesDetail) {
        ImageView backButton;
        TextView titleTextView;
        int i = R$id.video_player;
        SmartPickVideo smartPickVideo = (SmartPickVideo) findViewById(i);
        if (smartPickVideo != null) {
            smartPickVideo.setSourcePosition(0);
        }
        CountDownTimer countDownTimer = this.f21660B;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f21660B = null;
        m25472K1(moviesDetail);
        mo19383H0();
        m25467F1();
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
                    MoviesDetailActivity.m25470I1(MoviesDetailActivity.this, view);
                }
            });
        }
        this.f21664H = VideoDetailFragment.f21240c.mo21281a(this.f21661C, new C5771i());
        this.f21665I = VideoIntroFragment.f21265c.mo21296a(this.f21661C);
        this.f21666J = VideoDiscussFragment.f21249c.mo21284a(this.f21661C);
        ArrayList<Fragment> arrayList = new ArrayList<>();
        this.f21663G = arrayList;
        VideoDetailFragment videoDetailFragment = this.f21664H;
        C7234l.m30615c(videoDetailFragment);
        arrayList.add(videoDetailFragment);
        ArrayList<Fragment> arrayList2 = this.f21663G;
        VideoIntroFragment videoIntroFragment = this.f21665I;
        C7234l.m30615c(videoIntroFragment);
        arrayList2.add(videoIntroFragment);
        ArrayList<Fragment> arrayList3 = this.f21663G;
        VideoDiscussFragment videoDiscussFragment = this.f21666J;
        C7234l.m30615c(videoDiscussFragment);
        arrayList3.add(videoDiscussFragment);
        AbstractC0546j mo3155c0 = mo3155c0();
        C7234l.m30616d(mo3155c0, "supportFragmentManager");
        C5297p c5297p = new C5297p(mo3155c0, this.f21663G, this.f21662D);
        int i2 = R$id.viewPager;
        ViewPager viewPager = (ViewPager) findViewById(i2);
        if (viewPager != null) {
            viewPager.setAdapter(c5297p);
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
    public static final void m25470I1(MoviesDetailActivity moviesDetailActivity, View view) {
        C7234l.m30617e(moviesDetailActivity, "this$0");
        moviesDetailActivity.finish();
    }

    /* renamed from: J1 */
    public final void m25471J1(String str) {
        C5358m.f20746a.mo20837n(this, str, new C5772j());
    }

    /* renamed from: K1 */
    public final void m25472K1(MoviesDetail moviesDetail) {
        if (!(moviesDetail != null && moviesDetail.getComment_num() == 0)) {
            int i = R$id.tv_comment_num;
            TextView textView = (TextView) findViewById(i);
            if (textView != null) {
                textView.setVisibility(0);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(moviesDetail == null ? null : Integer.valueOf(moviesDetail.getComment_num()));
            sb.append("");
            C1444i.m7378k(sb.toString(), (TextView) findViewById(i));
        }
    }

    /* renamed from: M1 */
    public static final void m25473M1(MoviesDetailActivity moviesDetailActivity, View view) {
        C7234l.m30617e(moviesDetailActivity, "this$0");
        moviesDetailActivity.finish();
    }

    /* renamed from: N1 */
    public static final void m25474N1(Context context, String str) {
        f21659A.mo21475a(context, str);
    }

    /* renamed from: R0 */
    public static final void m25475R0(MoviesDetailActivity moviesDetailActivity, View view) {
        C7234l.m30617e(moviesDetailActivity, "this$0");
        C5352i.m23816R(moviesDetailActivity);
    }

    /* renamed from: d1 */
    public final void m25487d1() {
        C5456i.m24297b().mo21026b(this.f21672P).mo24599k(C1459v.m7424f(this)).mo24598d(new C5764b(this.f21671O));
    }

    /* renamed from: e1 */
    private final void m25488e1(C5056d c5056d) {
        if (c5056d.mo18410b()) {
            findViewById(R.id.cstl).setPadding(0, c5056d.mo18409a(), 0, 0);
        }
    }

    /* renamed from: f1 */
    public final void m25489f1() {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            C5352i.m23845w(this);
        } else {
            C5456i.m24297b().mo21019V(this.f21672P).mo24599k(C1459v.m7424f(this)).mo24598d(new C5765c());
        }
    }

    /* renamed from: g1 */
    private final C6204a m25490g1() {
        C6204a seekRatio = new C6204a().setCacheWithPlay(true).setVideoTitle(" ").setFullHideActionBar(true).setFullHideStatusBar(true).setIsTouchWiget(true).setRotateViewAuto(false).setLockLand(false).setShowFullAnimation(false).setNeedLockFull(true).setSeekRatio(1.0f);
        C7234l.m30616d(seekRatio, "GSYVideoOptionBuilder()\n            .setCacheWithPlay(true)\n            .setVideoTitle(\" \")\n            .setFullHideActionBar(true)\n            .setFullHideStatusBar(true)\n            .setIsTouchWiget(true)\n            .setRotateViewAuto(false)\n            .setLockLand(false)\n            .setShowFullAnimation(false) //打开动画\n            .setNeedLockFull(true)\n            .setSeekRatio(1f)");
        return seekRatio;
    }

    /* renamed from: i1 */
    private final long m25491i1() {
        try {
            return C6196c.m26995r().getDuration();
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    /* renamed from: j1 */
    public static final void m25492j1(MoviesDetailActivity moviesDetailActivity, View view) {
        C7234l.m30617e(moviesDetailActivity, "this$0");
        moviesDetailActivity.onBackPressed();
        moviesDetailActivity.finish();
    }

    /* renamed from: l1 */
    private final List<Quality> m25493l1(Definition definition) {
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
            MoviesDetail moviesDetail = this.f21661C;
            arrayList.add(new Quality(moviesDetail == null ? null : moviesDetail.getUrl(), "高清", true));
        }
        return arrayList;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: m1 */
    private final void m25494m1() {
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
                    boolean m25495n1;
                    m25495n1 = MoviesDetailActivity.m25495n1(MoviesDetailActivity.this, view, motionEvent);
                    return m25495n1;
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
                    boolean m25496o1;
                    m25496o1 = MoviesDetailActivity.m25496o1(MoviesDetailActivity.this, view, motionEvent);
                    return m25496o1;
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
                    boolean m25497p1;
                    m25497p1 = MoviesDetailActivity.m25497p1(MoviesDetailActivity.this, textView3, i2, keyEvent);
                    return m25497p1;
                }
            });
        }
        ((SmartPickVideo) findViewById(R$id.video_player)).setPlayCompletionCallback(new C5767e());
    }

    /* renamed from: n1 */
    public static final boolean m25495n1(MoviesDetailActivity moviesDetailActivity, View view, MotionEvent motionEvent) {
        C7234l.m30617e(moviesDetailActivity, "this$0");
        C7234l.m30617e(motionEvent, "event");
        if (motionEvent.getAction() != 0 || !ApplicationC5319b.f20658h.mo12209l()) {
            return false;
        }
        C5352i.m23845w(moviesDetailActivity);
        EditText editText = (EditText) moviesDetailActivity.findViewById(R$id.et_reply);
        if (editText == null) {
            return false;
        }
        editText.clearFocus();
        return false;
    }

    /* renamed from: o1 */
    public static final boolean m25496o1(MoviesDetailActivity moviesDetailActivity, View view, MotionEvent motionEvent) {
        C7234l.m30617e(moviesDetailActivity, "this$0");
        C5524w.m24505a(moviesDetailActivity, (SmartPickVideo) moviesDetailActivity.findViewById(R$id.video_player));
        return false;
    }

    /* renamed from: p1 */
    public static final boolean m25497p1(MoviesDetailActivity moviesDetailActivity, TextView textView, int i, KeyEvent keyEvent) {
        C7234l.m30617e(moviesDetailActivity, "this$0");
        if (i == 4 || (keyEvent != null && keyEvent.getKeyCode() == 66)) {
            EditText editText = (EditText) moviesDetailActivity.findViewById(R$id.et_reply);
            String valueOf = String.valueOf(editText == null ? null : editText.getText());
            int length = valueOf.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                boolean z2 = C7234l.m30619g(valueOf.charAt(!z ? i2 : length), 32) <= 0;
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
                C1465z.m7463e(moviesDetailActivity, moviesDetailActivity.getString(R.string.input_comment_content_tips));
                return true;
            }
            moviesDetailActivity.m25468G1(obj);
            return true;
        }
        return false;
    }

    /* renamed from: q1 */
    private final void m25498q1() {
        C5062h.m22686q0(this).mo18431D(EnumC5054b.FLAG_HIDE_STATUS_BAR).mo18437O(R.color.white).mo18435M(true).mo18453n(false).mo18439Q(true).mo18445Y(new AbstractC5072n() { // from class: com.limit.cache.ui.page.main.l
            {
                MoviesDetailActivity.this = this;
            }

            @Override // com.gyf.immersionbar.AbstractC5072n
            /* renamed from: a */
            public final void mo18474a(C5056d c5056d) {
                MoviesDetailActivity.m25499r1(MoviesDetailActivity.this, c5056d);
            }
        }).mo18432E();
    }

    /* renamed from: r1 */
    public static final void m25499r1(MoviesDetailActivity moviesDetailActivity, C5056d c5056d) {
        C7234l.m30617e(moviesDetailActivity, "this$0");
        C7234l.m30617e(c5056d, "barProperties");
        moviesDetailActivity.m25488e1(c5056d);
    }

    /* renamed from: s1 */
    private final void m25500s1() {
        m25501t1();
        this.f21662D = new ArrayList<>();
        String stringExtra = getIntent().getStringExtra("movies_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f21672P = stringExtra;
        this.f21662D.add(getString(R.string.video));
        this.f21662D.add(getString(R.string.introduce));
        this.f21662D.add(getString(R.string.discuss));
    }

    /* renamed from: t1 */
    private final void m25501t1() {
        BulletinView bulletinView = (BulletinView) findViewById(R.id.bulletin_view);
        CardView cardView = (CardView) findViewById(R.id.cv_view_win);
        if (!ApplicationC5319b.f20658h.mo12206i()) {
            C5358m.m23901i(cardView, bulletinView, "5");
        } else if (cardView == null) {
        } else {
            cardView.setVisibility(8);
        }
    }

    /* renamed from: u1 */
    private final boolean m25502u1() {
        TextView textView = (TextView) findViewById(R.id.tv_tips);
        TextView textView2 = (TextView) findViewById(R.id.tv_charge);
        findViewById(R.id.tv_recharge).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.n
            {
                MoviesDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoviesDetailActivity.m25475R0(MoviesDetailActivity.this, view);
            }
        });
        MoviesDetail moviesDetail = this.f21661C;
        String str = null;
        Integer valueOf = moviesDetail == null ? null : Integer.valueOf(moviesDetail.getType());
        MoviesDetail moviesDetail2 = this.f21661C;
        Integer valueOf2 = moviesDetail2 == null ? null : Integer.valueOf(moviesDetail2.getIs_buy());
        if (valueOf == null || valueOf.intValue() != 2) {
            if (valueOf == null || valueOf.intValue() != 3) {
                View findViewById = findViewById(R$id.layoutOther);
                if (findViewById != null) {
                    findViewById.setVisibility(8);
                }
                return true;
            } else if (ApplicationC5319b.f20658h.mo12206i()) {
                return true;
            } else {
                this.f21670N = false;
                textView.setText(R.string.video_vip_tips);
                mo21465L1(1);
                textView2.setText(R.string.open_now);
                return ApplicationC5319b.f20658h.mo12206i();
            }
        }
        this.f21670N = true;
        textView.setText(R.string.video_pay_tips);
        StringBuilder sb = new StringBuilder();
        sb.append((char) 165);
        MoviesDetail moviesDetail3 = this.f21661C;
        if (moviesDetail3 != null) {
            str = moviesDetail3.getPrice();
        }
        sb.append((Object) str);
        sb.append(' ');
        sb.append(getString(R.string.buy_now));
        textView2.setText(sb.toString());
        if (valueOf2 != null && valueOf2.intValue() == 0 && !ApplicationC5319b.f20658h.mo12207j()) {
            View findViewById2 = findViewById(R$id.layoutOther);
            if (findViewById2 != null) {
                findViewById2.setVisibility(0);
            }
            mo21465L1(1);
            return false;
        }
        View findViewById3 = findViewById(R$id.layoutOther);
        if (findViewById3 != null) {
            findViewById3.setVisibility(8);
        }
        mo21465L1(3);
        return true;
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: A0 */
    public boolean mo19377A0() {
        return false;
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: B0 */
    public void mo19378B0() {
        C1460w.C1461a c1461a = C1460w.f6870a;
        MoviesDetail moviesDetail = this.f21661C;
        String str = null;
        Object mo6778a = c1461a.mo6778a(C7234l.m30623k("play_time", moviesDetail == null ? null : moviesDetail.getId()), 0);
        Objects.requireNonNull(mo6778a, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) mo6778a).intValue();
        SmartPickVideo smartPickVideo = (SmartPickVideo) findViewById(R$id.video_player);
        if (smartPickVideo == null) {
            return;
        }
        MoviesDetail moviesDetail2 = this.f21661C;
        smartPickVideo.mo21932n(moviesDetail2 == null ? null : moviesDetail2.getCover(), R.drawable.empty_drawable);
        smartPickVideo.setRotateViewAuto(false);
        smartPickVideo.setShowFullAnimation(false);
        smartPickVideo.setNeedLockFull(true);
        smartPickVideo.setSeekOnStart(intValue);
        smartPickVideo.setSeekRatio(20.0f);
        smartPickVideo.setLooping(false);
        MoviesDetail moviesDetail3 = this.f21661C;
        List<Quality> m25493l1 = m25493l1(moviesDetail3 == null ? null : moviesDetail3.getDefinition());
        if (!m25493l1.isEmpty()) {
            MoviesDetail moviesDetail4 = this.f21661C;
            boolean z = m25493l1(moviesDetail4 == null ? null : moviesDetail4.getDefinition()).size() <= 1;
            Map<String, String> m24457g = C5508k.m24457g();
            MoviesDetail moviesDetail5 = this.f21661C;
            if (moviesDetail5 != null) {
                str = moviesDetail5.getTitle();
            }
            smartPickVideo.mo21949v(m25493l1, z, null, m24457g, str);
        }
        smartPickVideo.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.r
            {
                MoviesDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoviesDetailActivity.m25492j1(MoviesDetailActivity.this, view);
            }
        });
    }

    /* renamed from: E1 */
    public final void mo21464E1() {
        if (this.f21668L == 0) {
            return;
        }
        C1441g.C1442a c1442a = C1441g.f6854a;
        c1442a.mo6766b("=========", this.f21672P + "--" + this.f21668L);
        AbstractC5444b m24297b = C5456i.m24297b();
        String str = this.f21672P;
        StringBuilder sb = new StringBuilder();
        long j = this.f21668L;
        long j2 = (long) IjkMediaCodecInfo.RANK_MAX;
        sb.append(j / j2);
        sb.append("");
        String sb2 = sb.toString();
        m24297b.mo21049m0(str, sb2, (System.currentTimeMillis() / j2) + "").mo24599k(C1459v.m7423e(this)).mo24598d(new C5768f());
        MoviesDetail moviesDetail = this.f21661C;
        String str2 = null;
        String url = moviesDetail == null ? null : moviesDetail.getUrl();
        MoviesDetail moviesDetail2 = this.f21661C;
        String title = moviesDetail2 == null ? null : moviesDetail2.getTitle();
        StringBuilder sb3 = new StringBuilder();
        MoviesDetail moviesDetail3 = this.f21661C;
        if (moviesDetail3 != null) {
            str2 = moviesDetail3.getId();
        }
        sb3.append((Object) str2);
        sb3.append("+时长毫秒=+");
        sb3.append(System.currentTimeMillis() - this.f21668L);
        C1463x.m7437j("video_long_detail_time", url, title, sb3.toString());
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail, com.limit.cache.base.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: F */
    public void mo19266F(String str, Object... objArr) {
        SmartPickVideo smartPickVideo;
        C7234l.m30617e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7234l.m30617e(objArr, "objects");
        super.mo19266F(str, Arrays.copyOf(objArr, objArr.length));
        this.f21668L = System.currentTimeMillis();
        if (this.f21669M || (smartPickVideo = (SmartPickVideo) findViewById(R$id.video_player)) == null) {
            return;
        }
        smartPickVideo.onVideoPause();
    }

    /* renamed from: L1 */
    public final void mo21465L1(int i) {
        ((ImageView) findViewById(R$id.iv_back)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.p
            {
                MoviesDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoviesDetailActivity.m25473M1(MoviesDetailActivity.this, view);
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
            MoviesDetail moviesDetail = this.f21661C;
            String str = null;
            if (TextUtils.isEmpty(moviesDetail == null ? null : moviesDetail.getCover())) {
                return;
            }
            ComponentCallbacks2C3474l m15649w = ComponentCallbacks2C3418c.m15649w(this);
            MoviesDetail moviesDetail2 = this.f21661C;
            if (moviesDetail2 != null) {
                str = moviesDetail2.getCover();
            }
            m15649w.mo12932w(new ImageModel(str)).mo12899a(C3894f.m17276o0(new C7051b(1, 3))).mo13617a0(R.drawable.default_image_square).mo13631i(R.drawable.default_image_square).mo12907z0((ImageView) findViewById(R$id.iv_blur_view));
        }
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail
    /* renamed from: M0 */
    public C6204a mo19366M0() {
        C6204a url;
        String str;
        if (mo19365L0() == null || mo19365L0().size() <= 0) {
            url = m25490g1().setUrl("");
            str = "{\n            getCommonBuilder().setUrl(\"\")\n        }";
        } else {
            url = m25490g1().setUrl(mo19365L0().get(0).getUrl_path()).setMapHeadData(C5508k.m24457g());
            str = "{\n            getCommonBuilder()\n                .setUrl(adList[0].url_path)\n                .setMapHeadData(getCommonHeadMap())\n        }";
        }
        C7234l.m30616d(url, str);
        return url;
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail
    /* renamed from: N0 */
    public GSYADVideoPlayer mo19367N0() {
        GSYADVideoPlayer gSYADVideoPlayer = (GSYADVideoPlayer) findViewById(R$id.adPlayer);
        C7234l.m30616d(gSYADVideoPlayer, "adPlayer");
        return gSYADVideoPlayer;
    }

    /* renamed from: h1 */
    public final void mo21466h1() {
        C5456i.m24297b().mo20998K(this.f21672P).mo24599k(C1459v.m7424f(this)).mo24598d(new C5766d(this.f21671O));
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: k1 */
    public SmartPickVideo mo19379C0() {
        SmartPickVideo smartPickVideo = (SmartPickVideo) findViewById(R$id.video_player);
        C7234l.m30616d(smartPickVideo, "video_player");
        return smartPickVideo;
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: o */
    public void mo19269o(String str, Object... objArr) {
        C7234l.m30617e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7234l.m30617e(objArr, "objects");
        super.mo19269o(str, Arrays.copyOf(objArr, objArr.length));
        C1465z.m7463e(this, getString(R.string.video_play_error));
        mo21465L1(0);
        SmartPickVideo smartPickVideo = (SmartPickVideo) findViewById(R$id.video_player);
        if (smartPickVideo != null) {
            smartPickVideo.setVisibility(8);
        }
        TextView textView = (TextView) findViewById(R$id.fail_tips);
        if (textView != null) {
            textView.setText(R.string.video_fail_tips);
        }
        C1463x c1463x = C1463x.f6874a;
        MoviesDetail moviesDetail = this.f21661C;
        String str2 = null;
        String url = moviesDetail == null ? null : moviesDetail.getUrl();
        MoviesDetail moviesDetail2 = this.f21661C;
        if (moviesDetail2 != null) {
            str2 = moviesDetail2.getTitle();
        }
        c1463x.mo6792i("key_long_play_error", url, str2);
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail, com.limit.cache.base.GSYBaseActivityDetail, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        ((SmartPickVideo) findViewById(R$id.video_player)).mo21926A();
    }

    @AbstractC7775m
    public final void onBuyEvent(UpdateBuyEvent updateBuyEvent) {
        ((RelativeLayout) findViewById(R$id.rl_pay_view)).setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        Advertisment advertisment = null;
        String str = null;
        switch (view.getId()) {
            case R.id.btn_view_detail /* 2131361960 */:
            case R.id.rl_top_adv /* 2131362582 */:
                MoviesDetail moviesDetail = this.f21661C;
                if (moviesDetail == null) {
                    return;
                }
                if ((moviesDetail == null ? null : moviesDetail.getTop_adv()) == null) {
                    return;
                }
                MoviesDetail moviesDetail2 = this.f21661C;
                if (moviesDetail2 != null) {
                    advertisment = moviesDetail2.getTop_adv();
                }
                C5352i.m23823a(this, advertisment);
                return;
            case R.id.iv_comment /* 2131362266 */:
                ViewPager viewPager = (ViewPager) findViewById(R$id.viewPager);
                if (viewPager != null) {
                    viewPager.setCurrentItem(2);
                }
                MoviesDetail moviesDetail3 = this.f21661C;
                String url = moviesDetail3 == null ? null : moviesDetail3.getUrl();
                MoviesDetail moviesDetail4 = this.f21661C;
                String title = moviesDetail4 == null ? null : moviesDetail4.getTitle();
                MoviesDetail moviesDetail5 = this.f21661C;
                if (moviesDetail5 != null) {
                    str = moviesDetail5.getId();
                }
                C1463x.m7437j("video_long_detail_comment", url, title, str);
                return;
            case R.id.tv_back /* 2131362855 */:
                onBackPressed();
                finish();
                return;
            case R.id.tv_charge /* 2131362862 */:
                if (this.f21670N) {
                    m25489f1();
                    return;
                } else {
                    C5352i.m23805G(this);
                    return;
                }
            case R.id.tv_retry /* 2131362953 */:
                mo21466h1();
                return;
            default:
                return;
        }
    }

    @AbstractC7775m
    public final void onCollectEvent(AdMsgEvent adMsgEvent) {
        ((SmartPickVideo) findViewById(R$id.video_player)).mo21933o(adMsgEvent);
    }

    @AbstractC7775m
    public final void onCollectEvent(C5357l c5357l) {
        MoviesDetail moviesDetail = this.f21661C;
        if (moviesDetail != null) {
            moviesDetail.setIs_like(1);
        }
        VideoDetailFragment videoDetailFragment = this.f21664H;
        if (videoDetailFragment != null) {
            videoDetailFragment.mo21276X();
        }
        VideoIntroFragment videoIntroFragment = this.f21665I;
        if (videoIntroFragment == null) {
            return;
        }
        videoIntroFragment.mo21289X();
    }

    @Override // com.limit.cache.base.GSYBaseActivityDetail, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_movies_detail);
        getWindow().addFlags(128);
        m25498q1();
        m25500s1();
        m25494m1();
        C7759c.m32683c().mo26426p(this);
        this.f21667K = LoadSir.getDefault().register((LinearLayout) findViewById(R$id.contentView), this);
        mo21466h1();
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail, com.limit.cache.base.GSYBaseActivityDetail, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        mo21464E1();
        ((SmartPickVideo) findViewById(R$id.video_player)).mo21926A();
        C7759c.m32683c().mo26427r(this);
        if (!TextUtils.isEmpty(mo19379C0().getTitleTextView().getText().toString())) {
            String stringForTime = CommonUtil.stringForTime(mo19379C0().getCurrentPositionWhenPlaying());
            HashMap hashMap = new HashMap();
            hashMap.put("name", ((Object) mo19379C0().getTitleTextView().getText()) + "(播放时长：" + ((Object) stringForTime) + ')');
            MobclickAgent.onEventValue(ApplicationC5319b.f20658h, SdkVersion.MINI_VERSION, hashMap, mo19379C0().getDuration());
        }
        C1460w.C1461a c1461a = C1460w.f6870a;
        MoviesDetail moviesDetail = this.f21661C;
        c1461a.mo6781d(C7234l.m30623k("play_time", moviesDetail == null ? null : moviesDetail.getId()), Integer.valueOf(mo19379C0().getCurrentPositionWhenPlaying()));
        CountDownTimer countDownTimer = this.f21660B;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f21660B = null;
        OrientationUtils orientationUtils = this.f20668w;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
        C6196c.m26999v();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        C7234l.m30617e(intent, "intent");
        super.onNewIntent(intent);
        String stringExtra = intent.getStringExtra("movies_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f21672P = stringExtra;
        mo21466h1();
    }

    @AbstractC7775m
    public final void onPreViewEvent(C5377v c5377v) {
        SmartPickVideo smartPickVideo;
        C7234l.m30617e(c5377v, "moviesPreview");
        String mo20870a = c5377v.mo20870a();
        long m25491i1 = m25491i1();
        long mo20836a = C5358m.f20746a.mo20836a(mo20870a);
        if (mo20836a >= m25491i1) {
            SmartPickVideo smartPickVideo2 = (SmartPickVideo) findViewById(R$id.video_player);
            if (smartPickVideo2 == null) {
                return;
            }
            smartPickVideo2.mo21947t(m25491i1);
            return;
        }
        int i = R$id.video_player;
        SmartPickVideo smartPickVideo3 = (SmartPickVideo) findViewById(i);
        if (smartPickVideo3 != null) {
            smartPickVideo3.mo21947t(mo20836a);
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
        C7234l.m30617e(view, C6448am.f23976aE);
        mo21466h1();
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail, com.limit.cache.base.GSYBaseActivityDetail, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        SmartPickVideo smartPickVideo;
        super.onResume();
        if (this.f20666u || !this.f21669M || (smartPickVideo = (SmartPickVideo) findViewById(R$id.video_player)) == null) {
            return;
        }
        smartPickVideo.startPlayLogic();
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void updateUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        this.f21671O = true;
        TextView textView = (TextView) findViewById(R$id.fail_tips);
        if (textView != null) {
            textView.setText("");
        }
        mo21466h1();
        ((SmartPickVideo) findViewById(R$id.video_player)).mo21931i();
        m25501t1();
    }

    /* renamed from: v1 */
    public boolean mo21474v1() {
        if (mo19365L0().isEmpty()) {
            ((SmartPickVideo) findViewById(R$id.video_player)).mo21931i();
            return false;
        }
        return true;
    }

    @Override // com.limit.cache.base.GSYBaseADActivityDetail, com.limit.cache.base.GSYBaseActivityDetail
    /* renamed from: z0 */
    public void mo19372z0() {
    }
}
