package d.e.d;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.ali.auth.third.login.LoginConstants;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.dj.App;
import com.duoduo.dj.DrivingActivity;
import com.duoduo.media.e;
import com.duoduo.ui.video.a;
import com.duoduo.ui.video.b;
import com.duoduo.ui.video.f;
import com.duoduo.ui.widgets.AlbumCoverView;
import com.duoduo.ui.widgets.BackgroundAnimationImageView;
import com.duoduo.ui.widgets.IndicatorLayout;
import com.duoduo.ui.widgets.RoundImageView;
import com.duoduo.ui.widgets.g;
import com.duoduo.ui.widgets.lrcview.LrcView;
import com.duoduo.util.b0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.w;
import com.duoduo.util.w0.d;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;
import d.e.a.a.c;
import d.e.b.g.q;
import d.e.d.u0.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NowPlayingFragment.java */
/* loaded from: classes.dex */
public class z extends d.e.d.h1.c implements View.OnClickListener, ViewPager.i, SeekBar.OnSeekBarChangeListener {
    private static final String t1 = "NowPlayingFragment";
    private static final String u1 = "NowPlaying";
    private TextView A0;
    private ViewPager B0;
    private IndicatorLayout C0;
    private SeekBar D0;
    private TextView E0;
    private TextView F0;
    private ImageView G0;
    private ImageView H0;
    private ImageView I0;
    private ImageView J0;
    private ImageView K0;
    private ImageView L0;
    private ImageView M0;
    private ImageView N0;
    private ImageView O0;
    private ImageView P0;
    private TextView Q0;
    private TextView R0;
    private View S0;
    private ImageView T0;
    private TextView U0;
    private AlbumCoverView V0;
    private LrcView W0;
    private SeekBar X0;
    private View Y0;
    private AudioManager Z0;
    private List<View> a1;
    private int b1;
    private boolean c1;
    private com.duoduo.data.model.r d1;
    private int e1;
    private String f1;
    private String g1;
    private Timer h1;
    private TimerTask i1;
    private int j1;
    private RoundImageView k1;
    private View l1;
    private TextView m1;
    private TextView n1;
    private ImageView o1;
    private JSONObject p1;
    private Timer q1;
    private int r1;
    private LinearLayout w0;
    private BackgroundAnimationImageView x0;
    private ImageView y0;
    private TextView z0;
    String v0 = "android.media.VOLUME_CHANGED_ACTION";
    private BroadcastReceiver s1 = new e();

    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    class a extends TimerTask {

        /* compiled from: NowPlayingFragment.java */
        /* renamed from: d.e.d.z$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0272a extends c.d {
            C0272a() {
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                z.this.L0();
            }
        }

        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            d.e.a.a.c.b().a(new C0272a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    public class b implements d.a<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f9298a;

        b(com.duoduo.util.w0.f fVar) {
            this.f9298a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(z.t1, "缓存榜单获取成功：" + this.f9298a.g());
            z.this.a(jSONObject, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    public class c implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f9300a;

        c(com.duoduo.util.w0.f fVar) {
            this.f9300a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(z.t1, "网络榜单获取成功：" + this.f9300a.g());
            z.this.a(jSONObject, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    public class d implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f9302a;

        d(com.duoduo.util.w0.f fVar) {
            this.f9302a = fVar;
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            com.duoduo.util.v0.a.b(z.t1, "榜单获取失败：" + this.f9302a.g());
        }
    }

    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    class e extends BroadcastReceiver {
        e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            z.this.X0.setProgress(z.this.Z0.getStreamVolume(3));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    public class f implements d.a<JSONObject> {
        f() {
        }

        public void a(JSONObject jSONObject) {
            z.this.p1 = jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    public class g implements d.c<JSONObject> {
        g() {
        }

        public void a(JSONObject jSONObject) {
            if (jSONObject == null || jSONObject.optInt("RetCode") == 304) {
                z zVar = z.this;
                zVar.a(zVar.p1);
                return;
            }
            z.this.a(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    public class h implements d.b {
        h() {
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    public class i implements Animation.AnimationListener {

        /* compiled from: NowPlayingFragment.java */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Context i2 = z.this.i();
                if (i2 != null) {
                    Animation loadAnimation = AnimationUtils.loadAnimation(i2, 17432577);
                    z.this.m1.setAnimation(loadAnimation);
                    z.this.l1.setAnimation(loadAnimation);
                    z.this.m1.setVisibility(8);
                    z.this.l1.setVisibility(8);
                }
            }
        }

        i() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            z.this.l1.postDelayed(new a(), 1500L);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    public class j extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LinkedList f9310a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ScaleAnimation f9311b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ScaleAnimation f9312c;

        /* compiled from: NowPlayingFragment.java */
        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ v f9314a;

            a(v vVar) {
                this.f9314a = vVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                TextView textView = z.this.m1;
                textView.setText("X" + this.f9314a.y);
                z.this.n1.setText(this.f9314a.f3720d.trim());
                com.duoduo.util.u0.b.a(this.f9314a.b(), z.this.k1);
                com.duoduo.util.u0.b.a(com.duoduo.data.model.i.a(this.f9314a.s, 50), z.this.o1);
                z.this.l1.setVisibility(0);
                z.this.l1.startAnimation(j.this.f9311b);
            }
        }

        /* compiled from: NowPlayingFragment.java */
        /* loaded from: classes.dex */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                z.this.m1.setVisibility(0);
                z.this.m1.startAnimation(j.this.f9312c);
            }
        }

        j(LinkedList linkedList, ScaleAnimation scaleAnimation, ScaleAnimation scaleAnimation2) {
            this.f9310a = linkedList;
            this.f9311b = scaleAnimation;
            this.f9312c = scaleAnimation2;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (this.f9310a.isEmpty()) {
                z.this.q1.cancel();
                return;
            }
            z.this.l1.post(new a((v) this.f9310a.pop()));
            z.this.l1.postDelayed(new b(), 200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    public class k implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Dialog f9317a;

        /* compiled from: NowPlayingFragment.java */
        /* loaded from: classes.dex */
        class a implements b.AbstractC0255b {
            a() {
            }

            @Override // d.e.d.u0.b.AbstractC0255b
            public void a(int i2, Bitmap bitmap) {
                if (i2 != 0 || bitmap == null) {
                    n0.a("自定义封面失败");
                    return;
                }
                z.this.a(bitmap);
                String a2 = com.duoduo.util.i.a(23);
                File file = new File(a2);
                if (!file.exists()) {
                    file.mkdirs();
                }
                d.e.d.u0.b.a(a2 + d.e.b.g.q.k().c() + LoginConstants.UNDER_LINE + z.this.d1.f3687a + ".jpg", bitmap);
            }
        }

        k(Dialog dialog) {
            this.f9317a = dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Dialog dialog = this.f9317a;
            if (dialog != null) {
                dialog.dismiss();
            }
            d.e.d.u0.b.a().a(z.this.b(), 5, 5, 500, 500, new a());
        }
    }

    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class l {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9320a = new int[com.duoduo.media.j.values().length];

        static {
            try {
                f9320a[com.duoduo.media.j.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9320a[com.duoduo.media.j.STOPPED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9320a[com.duoduo.media.j.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9320a[com.duoduo.media.j.PREPARING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9320a[com.duoduo.media.j.SEEKING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9320a[com.duoduo.media.j.BUFFERING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9320a[com.duoduo.media.j.COMPLETED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    class m implements q.g {
        m() {
        }

        @Override // d.e.b.g.q.g
        public void a() {
            if (z.this.d1 == null || z.this.d1.f3687a <= 0) {
                n0.a(k0.b((int) R.string.ui_can_not_fav));
            } else if (!d.e.b.g.d.c().c(z.this.d1.f3687a)) {
                d.e.d.u0.c.a(z.this.d1, String.valueOf(d.e.b.a.CUR_SRC_TYPE), z.u1, z.u1);
                z.this.L0.setImageResource(R.drawable.icon_nowplaying_fav_pressed);
                z.this.e(o0.ACTION_FAV);
            } else {
                d.e.d.u0.c.c(z.this.d1.f3687a);
                z.this.L0.setImageResource(R.drawable.icon_nowplaying_fav);
                z.this.e("取消收藏");
            }
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    class n implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f9322a;

        n(int i2) {
            this.f9322a = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            z.this.h(this.f9322a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    public class o implements f.n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.video.a f9324a;

        o(com.duoduo.ui.video.a aVar) {
            this.f9324a = aVar;
        }

        @Override // com.duoduo.ui.video.f.n
        public void onCancel() {
            this.f9324a.x0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    public class p implements a.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.video.a f9326a;

        p(com.duoduo.ui.video.a aVar) {
            this.f9326a = aVar;
        }

        @Override // com.duoduo.ui.video.a.g
        public void a(boolean z) {
            this.f9326a.p(z);
        }
    }

    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    class q implements b.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.video.a f9328a;

        q(com.duoduo.ui.video.a aVar) {
            this.f9328a = aVar;
        }

        @Override // com.duoduo.ui.video.b.r
        public void onCancel() {
            this.f9328a.x0();
        }
    }

    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    class r implements a.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.video.a f9330a;

        r(com.duoduo.ui.video.a aVar) {
            this.f9330a = aVar;
        }

        @Override // com.duoduo.ui.video.a.g
        public void a(boolean z) {
            this.f9330a.p(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    public class s extends d.b.a.u.k.l<Bitmap> {
        s() {
        }

        @Override // d.b.a.u.k.n
        public /* bridge */ /* synthetic */ void a(@g0 Object obj, @h0 d.b.a.u.l.f fVar) {
            a((Bitmap) obj, (d.b.a.u.l.f<? super Bitmap>) fVar);
        }

        public void a(@g0 Bitmap bitmap, @h0 d.b.a.u.l.f<? super Bitmap> fVar) {
            z.this.a(bitmap);
        }

        @Override // d.b.a.u.k.b, d.b.a.u.k.n
        public void a(@h0 Drawable drawable) {
            super.a(drawable);
            z.this.V0.setCoverBitmap(com.duoduo.ui.widgets.f.a());
            z.this.x0.setImageResource(R.drawable.now_playing_default_bg);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    public class t implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Bitmap f9333a;

        /* compiled from: NowPlayingFragment.java */
        /* loaded from: classes.dex */
        class a extends c.d {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Bitmap f9335e;

            a(Bitmap bitmap) {
                this.f9335e = bitmap;
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                z.this.x0.setImageBitmap(this.f9335e);
            }
        }

        t(Bitmap bitmap) {
            this.f9333a = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.e.a.a.c.b().a(new a(com.duoduo.util.u0.b.a(this.f9333a, 65)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NowPlayingFragment.java */
    /* loaded from: classes.dex */
    public class u extends android.support.v4.view.v {

        /* renamed from: a  reason: collision with root package name */
        private List<View> f9337a;

        u(List<View> list) {
            this.f9337a = list;
        }

        public void destroyItem(ViewGroup viewGroup, int i2, Object obj) {
            viewGroup.removeView(this.f9337a.get(i2));
        }

        public int getCount() {
            return this.f9337a.size();
        }

        public Object instantiateItem(ViewGroup viewGroup, int i2) {
            viewGroup.addView(this.f9337a.get(i2));
            return this.f9337a.get(i2);
        }

        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.app.Application, com.duoduo.dj.App] */
    public z() {
        this.g0 = App.d().getString(R.string.ui_playing);
    }

    private void A0() {
        if (this.d1 != null) {
            Timer timer = this.q1;
            if (timer != null) {
                timer.cancel();
                this.m1.setVisibility(8);
                this.l1.setVisibility(8);
            }
            com.duoduo.util.w0.k.c().a(d.e.b.c.c(this.d1.f3687a, 1), (d.a<JSONObject>) new f(), false, true, (d.c<JSONObject>) new g(), (d.b) new h());
        }
    }

    private void B0() {
        this.G0.setImageLevel(com.duoduo.media.e.x().h());
    }

    private void C0() {
        if (com.duoduo.media.e.x().q() || com.duoduo.media.e.x().r()) {
            this.H0.setImageResource(R.drawable.player_pause_selector);
            this.V0.b();
            return;
        }
        this.H0.setImageResource(R.drawable.player_start_selector);
        this.V0.a();
    }

    private void D0() {
        if (Build.VERSION.SDK_INT >= 19) {
            this.w0.setPadding(0, com.duoduo.util.j.a((Activity) b()), 0, 0);
        }
    }

    private void E0() {
        View inflate = LayoutInflater.from(i()).inflate(R.layout.sub_layout_now_playing_cover, (ViewGroup) null);
        this.V0 = (AlbumCoverView) inflate.findViewById(R.id.album_cover_view);
        this.L0 = (ImageView) inflate.findViewById(R.id.now_playing_favorite);
        this.M0 = (ImageView) inflate.findViewById(R.id.now_playing_comment);
        this.N0 = (ImageView) inflate.findViewById(R.id.now_playing_download);
        this.P0 = (ImageView) inflate.findViewById(R.id.now_playing_equalizer);
        this.Q0 = (TextView) inflate.findViewById(R.id.now_playing_comment_num);
        inflate.findViewById(R.id.now_playing_vehicle_mounted).setOnClickListener(this);
        inflate.findViewById(R.id.now_playing_share).setOnClickListener(this);
        if (d.e.b.g.f.b().a(o0.EVENT_ACTION, "AiChang", 1) != 1) {
            inflate.findViewById(R.id.now_playing_ai_chang).setVisibility(8);
        } else {
            inflate.findViewById(R.id.now_playing_ai_chang).setOnClickListener(this);
        }
        this.V0.a(com.duoduo.media.e.x().q());
        View inflate2 = LayoutInflater.from(i()).inflate(R.layout.sub_layout_now_playing_lrc, (ViewGroup) null);
        this.W0 = (LrcView) inflate2.findViewById(R.id.lrc_view_full);
        this.X0 = (SeekBar) inflate2.findViewById(R.id.sb_volume);
        F0();
        inflate2.findViewById(R.id.btn_bagger_lyric).setOnClickListener(this);
        inflate2.findViewById(R.id.btn_make_lyric).setOnClickListener(this);
        this.Y0 = inflate2.findViewById(R.id.make_lyric_layout);
        this.R0 = (TextView) inflate2.findViewById(R.id.btn_report_lyric_error);
        this.R0.setOnClickListener(this);
        this.T0 = (ImageView) inflate2.findViewById(R.id.iv_lyric_user_icon);
        this.U0 = (TextView) inflate2.findViewById(R.id.tv_lyric_user_info);
        this.S0 = inflate2.findViewById(R.id.lyric_info_layout);
        this.S0.setOnClickListener(this);
        this.a1 = new ArrayList();
        this.a1.add(inflate);
        this.a1.add(inflate2);
        this.B0.setAdapter(new u(this.a1));
    }

    private void F0() {
        this.Z0 = (AudioManager) i().getSystemService("audio");
        this.X0.setMax(this.Z0.getStreamMaxVolume(3));
        this.X0.setProgress(this.Z0.getStreamVolume(3));
    }

    private void G0() {
        com.duoduo.media.e.x().s();
    }

    private void H0() {
        b().onBackPressed();
    }

    private void I0() {
        if (this.d1 != null) {
            com.duoduo.ui.video.a aVar = new com.duoduo.ui.video.a();
            com.duoduo.ui.video.f fVar = new com.duoduo.ui.video.f();
            fVar.a(new o(aVar));
            fVar.a(new p(aVar));
            Bundle bundle = new Bundle();
            bundle.putInt("ItemId", this.d1.f3687a);
            bundle.putInt("ToUid", this.d1.f3690d);
            bundle.putString("Type", "SongId");
            fVar.m(bundle);
            aVar.a(h(), "GiftFragment", fVar);
        }
    }

    private void J0() {
        com.duoduo.media.e.x().v();
    }

    private void K0() {
        com.duoduo.media.e.x().w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0() {
        LrcView lrcView = this.W0;
        if (lrcView == null || !lrcView.a()) {
            int a2 = d.e.b.g.f.b().a("Lyric", "IsEnable", 1);
            int a3 = d.e.b.g.f.b().a("Lyric", "MinVer", 2704);
            if (a2 != 1 || com.duoduo.util.b.VERSION_CODE < a3) {
                this.Y0.setVisibility(8);
                this.W0.setVisibility(0);
            } else {
                this.Y0.setVisibility(0);
                this.W0.setVisibility(4);
            }
            this.R0.setVisibility(8);
            this.S0.setVisibility(8);
            return;
        }
        this.W0.b(com.duoduo.media.e.x().k());
        this.Y0.setVisibility(8);
        this.W0.setVisibility(0);
        this.R0.setVisibility(8);
        if (!k0.e(this.f1)) {
            this.S0.setVisibility(0);
            com.duoduo.util.u0.b.a(this.g1, this.T0);
            this.U0.setText(this.f1);
            return;
        }
        this.S0.setVisibility(8);
    }

    private void M0() {
        com.duoduo.ui.video.a aVar = new com.duoduo.ui.video.a();
        com.duoduo.ui.video.b bVar = new com.duoduo.ui.video.b();
        bVar.a(new q(aVar));
        bVar.a(new r(aVar));
        Bundle bundle = new Bundle();
        bundle.putInt("Type", 1);
        bundle.putInt("Id", this.d1.f3687a);
        bundle.putInt("UserId", this.d1.f3690d);
        bundle.putInt("Count", this.d1.n);
        bVar.m(bundle);
        aVar.a(h(), "CommentFragment", bVar);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.duoduo.dj.App] */
    private void N0() {
        if (this.d1 == null) {
            n0.a("当前没有正在播放的歌曲，不能进行该操作哦~");
            return;
        }
        View inflate = LayoutInflater.from(App.d()).inflate(R.layout.comment_click_choice, (ViewGroup) null, false);
        com.duoduo.ui.widgets.g a2 = new g.a(b()).a(inflate).a();
        ((TextView) inflate.findViewById(R.id.tv_action_more_0)).setVisibility(8);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_action_more_2);
        textView.setVisibility(0);
        textView.setText("自定义封面");
        textView.setOnClickListener(new k(a2));
        a2.show();
    }

    private void O0() {
        com.duoduo.media.e.x().a();
        int h2 = com.duoduo.media.e.x().h();
        if (h2 == e.d.Queue.ordinal()) {
            n0.a(k0.b((int) R.string.ui_order_play));
        } else if (h2 == e.d.Single.ordinal()) {
            n0.a(k0.b((int) R.string.ui_single_play));
        } else if (h2 == e.d.Random.ordinal()) {
            n0.a(k0.b((int) R.string.ui_random_play));
        }
        this.G0.setImageLevel(h2);
    }

    public void f0() {
        z.super.f0();
    }

    public void g0() {
        z.super.g0();
        a(com.duoduo.media.e.x().m());
        i.b.a.c.e().e(this);
        i().registerReceiver(this.s1, new IntentFilter(this.v0));
        this.h1 = new Timer();
        this.i1 = new a();
        this.h1.schedule(this.i1, 1000L, 100L);
    }

    public void h0() {
        z.super.h0();
        this.h1.cancel();
        this.V0.a();
        this.V0.clearAnimation();
        i.b.a.c.e().g(this);
        i().unregisterReceiver(this.s1);
        Timer timer = this.q1;
        if (timer != null) {
            timer.cancel();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i2;
        switch (view.getId()) {
            case R.id.btn_make_lyric /* 2131296429 */:
                com.duoduo.data.model.r rVar = this.d1;
                if (rVar == null || rVar.f3687a <= 0) {
                    n0.a(k0.b((int) R.string.ui_can_not_create_lyric));
                } else {
                    d.e.d.o.a(b(), this.d1);
                }
                e("制作歌词");
                return;
            case R.id.iv_back /* 2131296694 */:
                H0();
                return;
            case R.id.iv_mode /* 2131296719 */:
                O0();
                e("播放模式");
                return;
            case R.id.iv_next /* 2131296722 */:
                G0();
                e("下一曲");
                if (k0.e(d.e.b.a.CUR_SONG_TYPE)) {
                    o0.c(String.valueOf(q.c.Playing), String.valueOf(q.c.Playing), String.valueOf(q.c.Playing));
                    return;
                }
                return;
            case R.id.iv_play /* 2131296725 */:
                if (com.duoduo.media.e.x().q()) {
                    e("暂停");
                } else {
                    e(o0.ACTION_PLAY);
                }
                J0();
                if (k0.e(d.e.b.a.CUR_SONG_TYPE)) {
                    o0.c(String.valueOf(q.c.Playing), String.valueOf(q.c.Playing), String.valueOf(q.c.Playing));
                    return;
                }
                return;
            case R.id.iv_playlist /* 2131296727 */:
                b0.a(b()).b(this.w0);
                e("播放列表");
                return;
            case R.id.iv_prev /* 2131296728 */:
                K0();
                e("上一曲");
                if (k0.e(d.e.b.a.CUR_SONG_TYPE)) {
                    o0.c(String.valueOf(q.c.Playing), String.valueOf(q.c.Playing), String.valueOf(q.c.Playing));
                    return;
                }
                return;
            case R.id.lyric_info_layout /* 2131296918 */:
                v vVar = new v();
                vVar.f3717a = this.e1;
                vVar.f3720d = this.f1;
                vVar.f3723g = this.g1;
                d.e.d.o.b(b(), vVar);
                e("歌词作者");
                return;
            case R.id.now_playing_ai_chang /* 2131296962 */:
                if (com.duoduo.util.c.a((Context) b(), "cn.banshenggua.aichang")) {
                    com.duoduo.util.c.b(i(), "cn.banshenggua.aichang");
                    i2 = 1;
                    o0.d("AiChang", "Open");
                } else {
                    com.duoduo.util.c.c(b(), "cn.banshenggua.aichang");
                    i2 = 0;
                    o0.d("AiChang", "Install");
                }
                w.a(w.b.NORMAL, new n(i2));
                return;
            case R.id.now_playing_comment /* 2131296963 */:
                com.duoduo.data.model.r rVar2 = this.d1;
                if (rVar2 == null || rVar2.f3687a <= 0) {
                    n0.a(k0.b((int) R.string.ui_have_not_comment));
                } else {
                    d.e.d.o.b(b(), this.d1);
                }
                e(o0.ACTION_COMMENT);
                return;
            case R.id.now_playing_download /* 2131296965 */:
                com.duoduo.data.model.r rVar3 = this.d1;
                if (rVar3 == null || rVar3.f3687a <= 0) {
                    n0.a(k0.b((int) R.string.ui_can_not_download));
                } else {
                    d.e.d.u0.c.a(b(), this.d1, String.valueOf(d.e.b.a.CUR_SRC_TYPE), u1, u1);
                }
                e(o0.ACTION_DOWN);
                return;
            case R.id.now_playing_equalizer /* 2131296966 */:
                d.e.d.o.m(b());
                return;
            case R.id.now_playing_favorite /* 2131296967 */:
                d.e.b.g.q.k().a((Activity) b(), (q.g) new m());
                return;
            case R.id.now_playing_gift /* 2131296968 */:
                com.duoduo.data.model.r rVar4 = this.d1;
                if (rVar4 == null || rVar4.f3687a <= 0) {
                    n0.a(k0.b((int) R.string.ui_can_not_gift));
                } else {
                    I0();
                }
                e("送礼");
                return;
            case R.id.now_playing_more /* 2131296969 */:
                N0();
                return;
            case R.id.now_playing_share /* 2131296970 */:
                com.duoduo.data.model.r rVar5 = this.d1;
                if (rVar5 == null || rVar5.f3687a <= 0) {
                    n0.a(k0.b((int) R.string.ui_can_not_share));
                } else {
                    d.e.d.u0.c.b(b(), this.d1, String.valueOf(d.e.b.a.CUR_SRC_TYPE), u1, u1);
                }
                e(o0.ACTION_SHARE);
                return;
            case R.id.now_playing_vehicle_mounted /* 2131296971 */:
                a(new Intent((Context) b(), (Class<?>) DrivingActivity.class));
                e("车载模式");
                return;
            default:
                return;
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventCacheProgressChanged(d.e.b.f.b0.a aVar) {
        if (aVar.f7823a != 0) {
            com.duoduo.util.v0.a.c(t1, "buffering event " + (aVar.f7824b / 1024) + "Kb / " + (aVar.f7823a / 1024) + "Kb, " + ((aVar.f7824b * 100) / aVar.f7823a) + "%");
        }
        float f2 = ((float) aVar.f7824b) / ((float) aVar.f7823a);
        SeekBar seekBar = this.D0;
        seekBar.setSecondaryProgress((int) (seekBar.getMax() * f2));
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventPlayError(d.e.b.f.b0.b bVar) {
        this.H0.setImageResource(R.drawable.player_start_selector);
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventPlayProgressChanged(d.e.b.f.b0.e eVar) {
        long j2 = eVar.f7828a;
        long j3 = (eVar.f7829b * 100) / j2;
        if (!this.c1) {
            this.D0.setMax((int) j2);
            this.D0.setProgress((int) eVar.f7829b);
            this.F0.setText(com.duoduo.data.model.r.a(eVar.f7828a / 1000));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventPlayStateChanged(d.e.b.f.b0.f fVar) {
        switch (l.f9320a[fVar.f7831b.ordinal()]) {
            case 1:
                com.duoduo.util.v0.a.c(t1, "Play Event: PLAYING");
                com.duoduo.util.v0.a.a(t1, "停止刷新");
                this.H0.setImageResource(R.drawable.player_pause_selector);
                this.V0.b();
                return;
            case 2:
                com.duoduo.util.v0.a.c(t1, "Play Event: STOPPED");
                this.H0.setImageResource(R.drawable.player_start_selector);
                this.V0.a();
                return;
            case 3:
                com.duoduo.util.v0.a.c(t1, "Play Event: PAUSED");
                this.H0.setImageResource(R.drawable.player_start_selector);
                this.V0.a();
                return;
            case 4:
                com.duoduo.util.v0.a.c(t1, "Play Event: PREPARING");
                this.H0.setImageResource(R.drawable.player_start_selector);
                this.V0.a();
                a(com.duoduo.media.e.x().m());
                return;
            case 5:
                com.duoduo.util.v0.a.c(t1, "Play Event: SEEKING");
                break;
            case 6:
                break;
            case 7:
                com.duoduo.util.v0.a.c(t1, "Play Event: COMPLETED");
                return;
            default:
                return;
        }
        com.duoduo.util.v0.a.c(t1, "Play Event: BUFFERING");
    }

    public void onPageScrollStateChanged(int i2) {
        if (i2 == 0 && this.j1 == 1) {
            e("歌词");
        }
    }

    public void onPageScrolled(int i2, float f2, int i3) {
    }

    public void onPageSelected(int i2) {
        this.C0.setCurrent(i2);
        this.j1 = i2;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
        if (seekBar == this.D0 && Math.abs(i2 - this.b1) >= 1000) {
            this.E0.setText(a(i2));
            this.b1 = i2;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        if (seekBar == this.D0) {
            this.c1 = true;
            this.r1 = seekBar.getProgress();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (seekBar == this.D0) {
            this.c1 = false;
            int progress = seekBar.getProgress();
            if (com.duoduo.media.e.x().q() || com.duoduo.media.e.x().p() || com.duoduo.media.e.x().b(progress)) {
                com.duoduo.media.e.x().d(progress);
                if (this.W0.a()) {
                    this.W0.b(progress);
                    return;
                }
                return;
            }
            seekBar.setProgress(this.r1);
        } else if (seekBar == this.X0) {
            this.Z0.setStreamVolume(3, seekBar.getProgress(), 8);
        }
    }

    protected void z0() {
        this.y0.setOnClickListener(this);
        this.H0.setOnClickListener(this);
        this.J0.setOnClickListener(this);
        this.I0.setOnClickListener(this);
        this.L0.setOnClickListener(this);
        this.N0.setOnClickListener(this);
        this.M0.setOnClickListener(this);
        this.O0.setOnClickListener(this);
        this.P0.setOnClickListener(this);
        this.G0.setOnClickListener(this);
        this.K0.setOnClickListener(this);
        this.D0.setOnSeekBarChangeListener(this);
        this.X0.setOnSeekBarChangeListener(this);
        this.B0.a(this);
    }

    private void c(com.duoduo.data.model.r rVar) {
        int i2;
        int i3;
        if (rVar == null || (i2 = rVar.f3687a) < 0 || (i3 = rVar.u) == -2 || i3 == -1) {
            a((JSONObject) null, 0);
            return;
        }
        com.duoduo.util.w0.f f2 = d.e.b.c.f(i2);
        com.duoduo.util.w0.k.a().a(f2, (d.a<JSONObject>) new b(f2), false, true, (d.c<JSONObject>) new c(f2), (d.b) new d(f2));
    }

    private void d(String str) {
        this.W0.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str) {
        o0.d(u1, str);
    }

    private void f(String str) {
        this.W0.setLabel(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x009d -> B:57:0x00a0). Please submit an issue!!! */
    public void h(int i2) {
        FileNotFoundException e2;
        IOException e3;
        JSONException e4;
        StringBuilder sb;
        String str = i2 == 0 ? "InstallTime" : "ActiviteTime";
        File file = new File(com.duoduo.util.i.a(3));
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "PromotionAichang.txt");
        if (!file2.exists()) {
            a(new JSONObject(), str, file2);
            return;
        }
        InputStreamReader inputStreamReader = null;
        InputStreamReader inputStreamReader2 = null;
        InputStreamReader inputStreamReader3 = null;
        InputStreamReader inputStreamReader4 = null;
        inputStreamReader = null;
        try {
            try {
                try {
                    inputStreamReader = new InputStreamReader(new FileInputStream(file2));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (FileNotFoundException e5) {
                e2 = e5;
            } catch (IOException e6) {
                e3 = e6;
            } catch (JSONException e7) {
                e4 = e7;
            }
        } catch (IOException e8) {
            e8.printStackTrace();
            inputStreamReader = inputStreamReader;
        }
        try {
            char[] cArr = new char[1024];
            sb = new StringBuilder();
            while (true) {
                int read = inputStreamReader.read(cArr);
                if (read == -1) {
                    break;
                }
                sb.append(cArr, 0, read);
            }
        } catch (FileNotFoundException e9) {
            e2 = e9;
            inputStreamReader4 = inputStreamReader;
            e2.printStackTrace();
            inputStreamReader = inputStreamReader4;
            if (inputStreamReader4 != null) {
                inputStreamReader4.close();
                inputStreamReader = inputStreamReader4;
            }
        } catch (IOException e10) {
            e3 = e10;
            inputStreamReader3 = inputStreamReader;
            e3.printStackTrace();
            inputStreamReader = inputStreamReader3;
            if (inputStreamReader3 != null) {
                inputStreamReader3.close();
                inputStreamReader = inputStreamReader3;
            }
        } catch (JSONException e11) {
            e4 = e11;
            inputStreamReader2 = inputStreamReader;
            e4.printStackTrace();
            inputStreamReader = inputStreamReader2;
            if (inputStreamReader2 != null) {
                inputStreamReader2.close();
                inputStreamReader = inputStreamReader2;
            }
        } catch (Throwable th2) {
            th = th2;
            if (inputStreamReader != null) {
                try {
                    inputStreamReader.close();
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            }
            throw th;
        }
        if (sb.length() == 0) {
            try {
                inputStreamReader.close();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
        } else {
            JSONObject jSONObject = new JSONObject(sb.toString());
            a(jSONObject, str, file2);
            inputStreamReader.close();
            inputStreamReader = jSONObject;
        }
    }

    public void b(@h0 Bundle bundle) {
        z.super.b(bundle);
        D0();
        E0();
        this.C0.a(this.a1.size());
        B0();
        z0();
        o0.d(o0.EVENT_ACTION, o0.ACTION_NOW_PLAYING);
    }

    private void c(String str) {
        this.W0.a(new File(str));
    }

    @h0
    public View a(LayoutInflater layoutInflater, @h0 ViewGroup viewGroup, @h0 Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_now_playing, viewGroup, false);
        this.w0 = (LinearLayout) inflate.findViewById(R.id.ll_content);
        this.x0 = (BackgroundAnimationImageView) inflate.findViewById(R.id.iv_play_page_bg);
        this.y0 = (ImageView) inflate.findViewById(R.id.iv_back);
        this.O0 = (ImageView) inflate.findViewById(R.id.now_playing_more);
        this.z0 = (TextView) inflate.findViewById(R.id.tv_title);
        this.A0 = (TextView) inflate.findViewById(R.id.tv_artist);
        this.B0 = inflate.findViewById(R.id.vp_play_page);
        this.C0 = (IndicatorLayout) inflate.findViewById(R.id.il_indicator);
        this.D0 = (SeekBar) inflate.findViewById(R.id.sb_progress);
        this.E0 = (TextView) inflate.findViewById(R.id.tv_current_time);
        this.F0 = (TextView) inflate.findViewById(R.id.tv_total_time);
        this.G0 = (ImageView) inflate.findViewById(R.id.iv_mode);
        this.H0 = (ImageView) inflate.findViewById(R.id.iv_play);
        this.I0 = (ImageView) inflate.findViewById(R.id.iv_next);
        this.J0 = (ImageView) inflate.findViewById(R.id.iv_prev);
        this.K0 = (ImageView) inflate.findViewById(R.id.iv_playlist);
        this.k1 = (RoundImageView) inflate.findViewById(R.id.gift_header_iv);
        this.l1 = inflate.findViewById(R.id.gift_info_layout);
        this.m1 = (TextView) inflate.findViewById(R.id.gift_num_tv);
        this.n1 = (TextView) inflate.findViewById(R.id.gift_name_tv);
        this.o1 = (ImageView) inflate.findViewById(R.id.gift_icon_iv);
        inflate.findViewById(R.id.now_playing_gift).setOnClickListener(this);
        return inflate;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [android.content.Context, com.duoduo.dj.App] */
    private void b(com.duoduo.data.model.r rVar) {
        Bitmap a2 = com.duoduo.ui.widgets.f.a(rVar.f3687a);
        if (a2 != null) {
            a(a2);
        } else if (k0.e(rVar.c()) || Build.VERSION.SDK_INT < 21) {
            this.V0.setCoverBitmap(com.duoduo.ui.widgets.f.a());
            this.x0.setImageResource(R.drawable.now_playing_default_bg);
        } else {
            d.b.a.c.f(App.d()).d().a(rVar.c()).b((d.b.a.k<Bitmap>) new s());
        }
    }

    private void a(JSONObject jSONObject, String str, File file) {
        Throwable th;
        JSONException e2;
        FileNotFoundException e3;
        IOException e4;
        OutputStreamWriter outputStreamWriter;
        OutputStreamWriter outputStreamWriter2 = null;
        try {
            try {
                try {
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    jSONObject.put(str, System.currentTimeMillis());
                    jSONObject.put("Channel", "DJ多多");
                    outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file));
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (FileNotFoundException e5) {
                e3 = e5;
            } catch (IOException e6) {
                e4 = e6;
            } catch (JSONException e7) {
                e2 = e7;
            }
            try {
                outputStreamWriter.write(jSONObject.toString());
                outputStreamWriter.flush();
                outputStreamWriter.close();
            } catch (FileNotFoundException e8) {
                e3 = e8;
                outputStreamWriter2 = outputStreamWriter;
                e3.printStackTrace();
                if (outputStreamWriter2 != null) {
                    outputStreamWriter2.close();
                }
            } catch (IOException e9) {
                e4 = e9;
                outputStreamWriter2 = outputStreamWriter;
                e4.printStackTrace();
                if (outputStreamWriter2 != null) {
                    outputStreamWriter2.close();
                }
            } catch (JSONException e10) {
                e2 = e10;
                outputStreamWriter2 = outputStreamWriter;
                e2.printStackTrace();
                if (outputStreamWriter2 != null) {
                    outputStreamWriter2.close();
                }
            } catch (Throwable th3) {
                th = th3;
                outputStreamWriter2 = outputStreamWriter;
                if (outputStreamWriter2 != null) {
                    try {
                        outputStreamWriter2.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e12) {
            e12.printStackTrace();
        }
    }

    private void a(com.duoduo.data.model.r rVar) {
        if (rVar == null || rVar.equals(this.d1)) {
            C0();
            return;
        }
        this.d1 = rVar;
        this.z0.setText(rVar.f3688b);
        this.A0.setText(rVar.b());
        this.D0.setProgress(com.duoduo.media.e.x().k());
        SeekBar seekBar = this.D0;
        seekBar.setSecondaryProgress((int) (seekBar.getMax() * com.duoduo.media.e.x().c()));
        this.D0.setMax(com.duoduo.media.e.x().e());
        this.b1 = 0;
        this.E0.setText(a(com.duoduo.media.e.x().k()));
        if (rVar.f3695i == 0) {
            this.F0.setText(com.duoduo.data.model.r.a(com.duoduo.media.e.x().e() / 1000));
        } else {
            this.F0.setText(rVar.d());
        }
        b(rVar);
        c(rVar);
        C0();
        if (d.e.b.g.d.c().c(this.d1.f3687a)) {
            this.L0.setImageResource(R.drawable.icon_nowplaying_fav_pressed);
        } else {
            this.L0.setImageResource(R.drawable.icon_nowplaying_fav);
        }
        if (this.d1.n > 0) {
            this.M0.setImageDrawable(b().getResources().getDrawable(R.drawable.icon_nowplaying_cmt_num));
            this.Q0.setVisibility(0);
            if (this.d1.n < 100) {
                TextView textView = this.Q0;
                textView.setText(this.d1.n + "");
            } else {
                this.Q0.setText("99+");
            }
        } else {
            this.M0.setImageDrawable(b().getResources().getDrawable(R.drawable.icon_nowplaying_cmt_normal));
            this.Q0.setVisibility(8);
        }
        if (b0.a("getGiveGiftList", 1000L).booleanValue()) {
            A0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bitmap bitmap) {
        this.V0.setCoverBitmap(com.duoduo.util.u0.b.c(bitmap));
        w.a(w.b.NORMAL, new t(bitmap));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject, int i2) {
        if (jSONObject != null && jSONObject.optInt("RetCode") == 304) {
            return;
        }
        if (jSONObject == null || !jSONObject.has("Lyric")) {
            d("");
            return;
        }
        this.e1 = jSONObject.optInt("UserId");
        this.f1 = jSONObject.optString("User");
        this.g1 = v.a(this.e1, jSONObject.optString("UserIcon"), 80);
        d(jSONObject.optString("Lyric"));
    }

    private String a(long j2) {
        return com.duoduo.util.c.a("mm:ss", j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(JSONObject jSONObject) {
        if (jSONObject == null || d.e.d.h1.m.b(jSONObject)) {
            return false;
        }
        LinkedList<v> linkedList = new LinkedList<>();
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("List");
            if (!(optJSONArray == null || optJSONArray.length() == 0)) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i2);
                    v vVar = new v();
                    vVar.f3720d = jSONObject2.optString("User");
                    vVar.f3717a = jSONObject2.optInt("Uid");
                    vVar.s = jSONObject2.optString("GiftCover");
                    vVar.f3723g = jSONObject2.optString("UserIcon");
                    vVar.y = jSONObject2.optInt("Cnt");
                    linkedList.add(vVar);
                }
                a(linkedList);
                return true;
            }
            return false;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    private void a(LinkedList<v> linkedList) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 2.2f, 1.0f, 2.2f, 1, CropImageView.DEFAULT_ASPECT_RATIO, 1, 0.5f);
        scaleAnimation.setAnimationListener(new i());
        scaleAnimation.setRepeatMode(2);
        scaleAnimation.setRepeatCount(1);
        scaleAnimation.setDuration(600L);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 1, CropImageView.DEFAULT_ASPECT_RATIO, 1, 0.5f);
        scaleAnimation2.setDuration(600L);
        this.q1 = new Timer();
        this.q1.schedule(new j(linkedList, scaleAnimation2, scaleAnimation), 500L, 3500L);
    }
}
