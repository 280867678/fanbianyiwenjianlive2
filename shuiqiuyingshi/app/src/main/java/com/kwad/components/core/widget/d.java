package com.kwad.components.core.widget;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChildHelper;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.l.o;
import com.kwad.components.core.video.a;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.contentalliance.kwai.kwai.b;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.report.u;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.videoview.AdVideoPlayerViewCache;
import com.kwad.sdk.core.view.ScaleAnimSeekBar;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.ay;
import com.kwad.sdk.utils.y;
import com.kwad.sdk.widget.RatioFrameLayout;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class d extends b<AdTemplate> implements NestedScrollingChild {
    private boolean A;
    private View.OnClickListener B;
    private KsAdVideoPlayConfig C;
    private a D;
    private View E;
    private com.kwad.components.core.c.a.b F;
    private Runnable G;
    private o H;

    /* renamed from: a  reason: collision with root package name */
    private RatioFrameLayout f2997a;

    /* renamed from: b  reason: collision with root package name */
    private ImageView f2998b;
    private List<Integer> c;
    private TextView d;
    private TextView e;
    private TextView f;
    private ScaleAnimSeekBar g;
    private ImageView h;
    private ImageView i;
    private ImageView n;
    private ViewGroup o;
    private com.kwad.sdk.core.video.videoview.a p;
    private ViewGroup q;
    private TextView r;
    private ViewGroup s;
    private ViewGroup t;
    private com.kwad.components.core.video.c u;
    private int v = 100;
    private boolean w;
    private boolean x;
    private long y;
    private NestedScrollingChildHelper z;

    /* loaded from: classes6.dex */
    public interface a {
        void a();

        void b();
    }

    public d(Context context) {
        super(context);
        Runnable runnable = new Runnable() { // from class: com.kwad.components.core.widget.d.1
            @Override // java.lang.Runnable
            public final void run() {
                d.this.o.setVisibility(8);
                d.this.n.setVisibility(8);
                if (d.this.u != null) {
                    d.this.u.a(true);
                }
            }
        };
        this.G = runnable;
        this.H = new o(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        int ceil = (int) Math.ceil(((float) j) / 1000.0f);
        List<Integer> list = this.c;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<Integer> it = this.c.iterator();
        while (it.hasNext()) {
            if (ceil >= it.next().intValue()) {
                com.kwad.sdk.core.report.a.b(this.j, ceil, (JSONObject) null);
                it.remove();
                return;
            }
        }
    }

    private void a(com.kwad.components.core.video.a aVar, final com.kwad.sdk.core.video.videoview.a aVar2) {
        this.s.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.widget.d.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (d.this.o.getVisibility() != 8) {
                    if (d.this.getHandler() == null) {
                        return;
                    }
                    d.this.getHandler().removeCallbacks(d.this.G);
                    if (d.this.A) {
                        return;
                    }
                    d.this.getHandler().postDelayed(d.this.H, 1000L);
                } else if (!d.this.p.h()) {
                    d.this.o.setVisibility(0);
                    d.this.n.setVisibility(0);
                    if (d.this.u != null) {
                        d.this.u.a(false);
                    }
                    if (d.this.getHandler() == null) {
                        return;
                    }
                    d.this.getHandler().removeCallbacks(d.this.G);
                    d.this.getHandler().postDelayed(d.this.H, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                } else if (d.this.v != 101) {
                    if (d.this.B == null) {
                        return;
                    }
                    d.this.B.onClick(view);
                } else {
                    d.this.o.setVisibility(0);
                    d.this.n.setVisibility(8);
                    if (d.this.u != null) {
                        d.this.u.a(false);
                    }
                    if (d.this.getHandler() == null) {
                        return;
                    }
                    d.this.getHandler().removeCallbacks(d.this.G);
                    d.this.getHandler().postDelayed(d.this.H, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                }
            }
        });
        aVar.setVideoPlayCallback(new a.b() { // from class: com.kwad.components.core.widget.d.3
            private boolean c = false;

            @Override // com.kwad.components.core.video.a.b
            public final void a(long j) {
                d.this.a(j);
                float duration = (((float) j) * 100.0f) / ((float) aVar2.getDuration());
                if (!d.this.A) {
                    d.this.g.setProgress((int) duration);
                    d.this.e.setText(ay.a(j));
                }
                d.this.d.setText(ay.a(aVar2.getDuration()));
            }

            @Override // com.kwad.components.core.video.a.b
            public final void f_() {
                com.kwad.sdk.core.report.a.h(d.this.j);
                d.this.d.setText(ay.a(aVar2.getDuration()));
            }

            @Override // com.kwad.components.core.video.a.b
            public final void g_() {
                if (!this.c) {
                    this.c = true;
                    com.kwad.components.core.i.a.a().a(d.this.j, System.currentTimeMillis(), 1);
                }
            }

            @Override // com.kwad.components.core.video.a.b
            public final void h_() {
                com.kwad.sdk.core.report.a.i(d.this.j);
                d.this.o.setVisibility(8);
                d.this.n.setVisibility(8);
                d.this.g.setProgress(100);
                d.this.e.setText(ay.a(aVar2.getDuration()));
            }
        });
        this.u.setAdClickListener(new a.AbstractC0289a() { // from class: com.kwad.components.core.widget.d.4
            @Override // com.kwad.components.core.video.a.AbstractC0289a
            public final void a(int i, y.a aVar3) {
                int i2;
                int i3 = 2;
                boolean z = false;
                if (i == 1) {
                    i2 = 13;
                } else if (i == 2) {
                    i2 = 82;
                } else if (i != 3) {
                    i2 = 108;
                } else {
                    i2 = 83;
                    i3 = 1;
                    z = true;
                }
                u.b bVar = new u.b();
                bVar.i = aVar3;
                bVar.c = i2;
                com.kwad.components.core.c.a.a.a(new a.C0278a(com.kwad.sdk.b.kwai.a.a(d.this.s)).a(d.this.j).a(d.this.F).a(i3).a(z).c(true).a(bVar).a(new a.b() { // from class: com.kwad.components.core.widget.d.4.1
                    @Override // com.kwad.components.core.c.a.a.b
                    public final void a() {
                        d.this.g();
                    }
                }));
            }
        });
        this.g.setOnSeekBarChangeListener(new ScaleAnimSeekBar.a() { // from class: com.kwad.components.core.widget.d.5
            @Override // com.kwad.sdk.core.view.ScaleAnimSeekBar.a
            public final void a() {
                d.this.g.a(true);
                d.this.getHandler().removeCallbacks(d.this.H);
                d.this.A = true;
            }

            @Override // com.kwad.sdk.core.view.ScaleAnimSeekBar.a
            public final void a(ScaleAnimSeekBar scaleAnimSeekBar) {
                d.this.g.a(false);
                aVar2.a((int) ((aVar2.getDuration() * scaleAnimSeekBar.getProgress()) / scaleAnimSeekBar.getMaxProgress()));
                if (d.this.getHandler() != null) {
                    d.this.getHandler().removeCallbacks(d.this.H);
                    d.this.getHandler().postDelayed(d.this.H, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                }
                d.this.A = false;
            }

            @Override // com.kwad.sdk.core.view.ScaleAnimSeekBar.a
            public final void a(ScaleAnimSeekBar scaleAnimSeekBar, boolean z) {
                if (z) {
                    d.this.g.a(true);
                    d.this.getHandler().removeCallbacks(d.this.H);
                    d.this.A = true;
                    d.this.e.setText(ay.a((int) ((aVar2.getDuration() * scaleAnimSeekBar.getProgress()) / scaleAnimSeekBar.getMaxProgress())));
                }
            }
        });
        this.h.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.widget.d.6
            /* JADX WARN: Removed duplicated region for block: B:11:0x0093  */
            /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                ImageView imageView;
                Resources resources;
                int i;
                if (!aVar2.g() && !aVar2.d()) {
                    if (aVar2.f()) {
                        d.this.u.m();
                        d.this.n.setVisibility(0);
                        d.this.n.setImageDrawable(d.this.getContext().getResources().getDrawable(R.drawable.ksad_video_play_176));
                        imageView = d.this.h;
                        resources = d.this.getContext().getResources();
                        i = R.drawable.ksad_video_player_play_btn;
                    }
                    if (d.this.getHandler() != null) {
                        return;
                    }
                    d.this.getHandler().removeCallbacks(d.this.H);
                    d.this.getHandler().postDelayed(d.this.H, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                    return;
                }
                d.this.u.n();
                d.this.h.setImageDrawable(d.this.getResources().getDrawable(R.drawable.ksad_video_player_pause_btn));
                imageView = d.this.n;
                resources = d.this.getResources();
                i = R.drawable.ksad_video_player_pause_center;
                imageView.setImageDrawable(resources.getDrawable(i));
                if (d.this.getHandler() != null) {
                }
            }
        });
        this.n.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.widget.d.7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (d.this.p.g() || d.this.p.d()) {
                    d.this.i();
                } else if (d.this.p.f()) {
                    d.this.j();
                }
                if (d.this.getHandler() != null) {
                    d.this.getHandler().removeCallbacks(d.this.H);
                    d.this.getHandler().postDelayed(d.this.H, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                }
            }
        });
        this.q.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.widget.d.8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.this.m();
            }
        });
        this.i.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.widget.d.9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (d.this.v == 100) {
                    d.this.l();
                } else if (d.this.v != 101) {
                } else {
                    d.this.m();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        this.u.n();
        this.h.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ksad_video_player_pause_btn));
        this.n.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ksad_video_player_pause_center));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        this.u.m();
        this.n.setVisibility(0);
        this.n.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ksad_video_play_176));
        this.h.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ksad_video_player_play_btn));
    }

    private boolean k() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = ((elapsedRealtime - this.y) > 888L ? 1 : ((elapsedRealtime - this.y) == 888L ? 0 : -1));
        if (i > 0) {
            this.y = elapsedRealtime;
        }
        return i > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        a aVar = this.D;
        if (aVar != null) {
            aVar.a();
        }
        if ((this.v == 100) && k()) {
            this.q.setVisibility(0);
            this.r.setText(this.k.adBaseInfo.adDescription);
            boolean z = com.kwad.sdk.core.response.a.a.h(this.k) > com.kwad.sdk.core.response.a.a.g(this.k);
            this.w = ae.a(getContext());
            this.x = ae.e(getContext());
            Context context = getContext();
            if (!z) {
                ae.c(context);
            } else {
                ae.d(context);
            }
            ViewGroup viewGroup = (ViewGroup) this.s.getParent();
            this.t = viewGroup;
            if (viewGroup != null) {
                viewGroup.removeView(this.s);
                View view = new View(this.s.getContext());
                this.E = view;
                view.setLayoutParams(new ViewGroup.LayoutParams(this.s.getWidth(), this.s.getHeight()));
                viewGroup.addView(this.E);
            }
            ae.a(getContext(), false);
            Context a2 = com.kwad.sdk.b.kwai.a.a(this);
            if (!(a2 instanceof Activity)) {
                return;
            }
            ViewGroup viewGroup2 = (ViewGroup) ((Activity) a2).getWindow().getDecorView();
            this.s.setLayoutParams(new ViewGroup.LayoutParams(viewGroup2.getWidth(), viewGroup2.getHeight()));
            if (z && viewGroup2.getWidth() != 0) {
                this.f2997a.setRatio(viewGroup2.getHeight() / viewGroup2.getWidth());
            }
            viewGroup2.addView(this.s, new FrameLayout.LayoutParams(-1, -1));
            setUIWithStateAndMode(101);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if ((this.v == 101) & k()) {
            this.q.setVisibility(8);
            if (this.w) {
                ae.a(getContext());
            } else {
                ae.b(getContext());
            }
            if (this.x) {
                ae.d(getContext());
            } else {
                ae.c(getContext());
            }
            ae.a(getContext(), true);
            ViewGroup viewGroup = (ViewGroup) this.s.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.s);
            }
            this.s.setLayoutParams(new ViewGroup.LayoutParams(this.t.getWidth(), this.t.getHeight()));
            this.f2997a.setRatio(0.56f);
            View view = this.E;
            if (view != null) {
                this.t.removeView(view);
                this.E = null;
            }
            this.t.addView(this.s, new FrameLayout.LayoutParams(-1, -2));
            this.s.requestLayout();
            setUIWithStateAndMode(100);
        }
        a aVar = this.D;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, com.kwad.sdk.widget.i
    public final void a(View view) {
        super.a(view);
    }

    public final void a(KsAdVideoPlayConfig ksAdVideoPlayConfig, com.kwad.components.core.c.a.b bVar) {
        this.F = bVar;
        com.kwad.sdk.core.response.model.b ae = com.kwad.sdk.core.response.a.a.ae(this.k);
        this.C = ksAdVideoPlayConfig;
        String a2 = ae.a();
        if (!TextUtils.isEmpty(a2)) {
            this.f2998b.setImageDrawable(null);
            KSImageLoader.loadImage(this.f2998b, a2, this.j);
            this.f2998b.setVisibility(0);
        } else {
            this.f2998b.setVisibility(8);
        }
        this.c = com.kwad.sdk.core.response.a.a.Z(this.k);
        String b2 = com.kwad.sdk.core.response.a.a.b(this.k);
        if (TextUtils.isEmpty(b2)) {
            return;
        }
        com.kwad.sdk.core.video.videoview.a b3 = AdVideoPlayerViewCache.a().b(b2);
        this.p = b3;
        if (b3 == null) {
            this.p = new com.kwad.sdk.core.video.videoview.a(getContext());
            com.kwad.sdk.core.response.a.a.m(this.k);
            this.p.a(new b.a(this.j).a(this.j.mVideoPlayerStatus).a(com.kwad.sdk.core.response.a.d.k(this.j)).b(com.kwad.sdk.core.response.a.f.b(com.kwad.sdk.core.response.a.d.j(this.j))).a(new com.kwad.sdk.contentalliance.kwai.kwai.a(this.j, System.currentTimeMillis())).a(), (Map<String, String>) null);
            this.p.setVideoSoundEnable(ksAdVideoPlayConfig.isVideoSoundEnable());
            com.kwad.components.core.video.c cVar = new com.kwad.components.core.video.c(this.m, this.j, this.p, ksAdVideoPlayConfig);
            this.u = cVar;
            cVar.setDataFlowAutoStart(ksAdVideoPlayConfig.isDataFlowAutoStart());
            this.p.setController(this.u);
            this.u.setAutoRelease(false);
        } else {
            if (b3.getTag() != null) {
                try {
                    this.c = (List) this.p.getTag();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            com.kwad.components.core.video.c cVar2 = (com.kwad.components.core.video.c) this.p.getController();
            this.u = cVar2;
            cVar2.setAutoRelease(false);
            this.u.getAdTemplate().mAdWebVideoPageShowing = true;
        }
        this.p.setVideoSoundEnable(ksAdVideoPlayConfig.isVideoSoundEnable());
        if (this.p.getParent() != null) {
            ((ViewGroup) this.p.getParent()).removeView(this.p);
        }
        if (this.f2997a.getTag() != null) {
            RatioFrameLayout ratioFrameLayout = this.f2997a;
            ratioFrameLayout.removeView((View) ratioFrameLayout.getTag());
            this.f2997a.setTag(null);
        }
        this.f2997a.addView(this.p);
        this.f2997a.setTag(this.p);
        this.o.setVisibility(8);
        this.n.setVisibility(8);
        if (this.k.adConversionInfo.h5Type == 1) {
            this.f.setVisibility(8);
        } else {
            this.f.setVisibility(0);
            this.f.setText(this.k.adBaseInfo.adDescription);
        }
        a(this.u, this.p);
    }

    @Override // com.kwad.components.core.widget.b
    public final void a(AdTemplate adTemplate) {
        super.a((d) adTemplate);
    }

    @Override // com.kwad.components.core.widget.b, com.kwad.sdk.core.g.b
    public final void b() {
        super.b();
        if (this.p != null) {
            j();
            if (getHandler() == null) {
                return;
            }
            getHandler().removeCallbacks(this.H);
            getHandler().postDelayed(this.H, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }

    @Override // com.kwad.components.core.widget.b
    protected final void c() {
        this.z = new NestedScrollingChildHelper(this);
        RatioFrameLayout ratioFrameLayout = (RatioFrameLayout) findViewById(R.id.ksad_video_container);
        this.f2997a = ratioFrameLayout;
        ratioFrameLayout.setRatio(0.56f);
        this.f2998b = (ImageView) findViewById(R.id.ksad_video_first_frame_container);
        this.f = (TextView) findViewById(R.id.ksad_video_text_below);
        ScaleAnimSeekBar scaleAnimSeekBar = (ScaleAnimSeekBar) findViewById(R.id.ksad_web_video_seek_bar);
        this.g = scaleAnimSeekBar;
        scaleAnimSeekBar.setMaxProgress(100);
        this.g.setMinProgress(0);
        this.d = (TextView) findViewById(R.id.ksad_video_control_play_total);
        this.e = (TextView) findViewById(R.id.ksad_video_control_play_duration);
        this.h = (ImageView) findViewById(R.id.ksad_video_control_play_button);
        this.n = (ImageView) findViewById(R.id.ksad_video_control_play_status);
        this.i = (ImageView) findViewById(R.id.ksad_video_control_fullscreen);
        this.o = (ViewGroup) findViewById(R.id.ksad_video_control_container);
        this.s = (ViewGroup) findViewById(R.id.ksad_feed_video_container);
        this.q = (ViewGroup) findViewById(R.id.ksad_video_control_fullscreen_container);
        this.r = (TextView) findViewById(R.id.ksad_video_control_fullscreen_title);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.z.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.z.dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.z.dispatchNestedPreScroll(i, i2, iArr, iArr2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.z.dispatchNestedScroll(i, i2, i3, i4, iArr);
    }

    public final boolean f() {
        if (this.v == 101) {
            m();
            return true;
        }
        return false;
    }

    @Override // com.kwad.components.core.widget.b
    protected final int getLayoutId() {
        return R.layout.ksad_feed_video;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean hasNestedScrollingParent() {
        return this.z.hasNestedScrollingParent();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.z.isNestedScrollingEnabled();
    }

    @Override // com.kwad.components.core.widget.b, com.kwad.sdk.core.g.b
    public final void m_() {
        super.m_();
        com.kwad.sdk.core.video.videoview.a aVar = this.p;
        if (aVar == null || aVar.f()) {
            return;
        }
        i();
        if (getHandler() == null) {
            return;
        }
        getHandler().removeCallbacks(this.H);
        getHandler().postDelayed(this.H, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final void setNestedScrollingEnabled(boolean z) {
        this.z.setNestedScrollingEnabled(z);
    }

    public final void setOnEndBtnClickListener(View.OnClickListener onClickListener) {
        this.B = onClickListener;
    }

    protected final void setUIWithStateAndMode(int i) {
        ImageView imageView;
        Resources resources;
        int i2;
        if (i == 101) {
            imageView = this.i;
            resources = getContext().getResources();
            i2 = R.drawable.ksad_video_player_exit_fullscreen_btn;
        } else {
            imageView = this.i;
            resources = getContext().getResources();
            i2 = R.drawable.ksad_video_player_fullscreen_btn;
        }
        imageView.setImageDrawable(resources.getDrawable(i2));
        this.v = i;
    }

    public final void setWindowFullScreenListener(a aVar) {
        this.D = aVar;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean startNestedScroll(int i) {
        return this.z.startNestedScroll(i);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final void stopNestedScroll() {
        this.z.stopNestedScroll();
    }
}
