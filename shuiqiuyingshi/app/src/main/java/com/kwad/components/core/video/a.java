package com.kwad.components.core.video;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.ay;
import com.kwad.sdk.utils.y;
import com.kwad.sdk.widget.KSRelativeLayout;

@Deprecated
/* loaded from: classes6.dex */
public class a extends com.kwad.sdk.core.video.videoview.b implements View.OnClickListener {
    private AbstractC0289a A;

    /* renamed from: a  reason: collision with root package name */
    protected Context f2749a;

    /* renamed from: b  reason: collision with root package name */
    protected AdTemplate f2750b;
    protected AdInfo c;
    protected boolean d;
    protected ImageView f;
    protected TextView g;
    private boolean i;
    private int k;
    private int l;
    private KSRelativeLayout m;
    private RelativeLayout n;
    private boolean o;
    private LinearLayout q;
    private LinearLayout r;
    private ProgressBar s;
    private ImageView t;
    private ViewGroup u;
    private ImageView v;
    private TextView w;
    private TextView x;
    private com.kwad.components.core.c.a.b y;
    private b z;
    private boolean j = true;
    protected boolean e = false;
    private boolean p = false;
    private final com.kwad.sdk.core.download.kwai.a B = new com.kwad.sdk.core.download.kwai.a() { // from class: com.kwad.components.core.video.a.1
        @Override // com.kwad.sdk.core.download.kwai.a
        public final void a(int i) {
            a.this.x.setText(com.kwad.sdk.core.response.a.a.a());
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadFailed() {
            a.this.x.setText(com.kwad.sdk.core.response.a.a.H(a.this.c));
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadFinished() {
            a.this.x.setText(com.kwad.sdk.core.response.a.a.a(a.this.f2750b));
        }

        @Override // com.kwad.sdk.core.download.kwai.a, com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadStarted() {
            a.this.x.setText(com.kwad.sdk.core.response.a.a.a(0));
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onIdle() {
            a aVar = a.this;
            aVar.a(com.kwad.sdk.core.response.a.a.H(aVar.c));
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onInstalled() {
            a.this.x.setText(com.kwad.sdk.core.response.a.a.n(a.this.c));
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onProgressUpdate(int i) {
            a.this.x.setText(com.kwad.sdk.core.response.a.a.a(i));
        }
    };

    /* renamed from: com.kwad.components.core.video.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public interface AbstractC0289a {
        void a(int i, y.a aVar);
    }

    /* loaded from: classes6.dex */
    public interface b {
        void a(long j);

        void f_();

        void g_();

        void h_();
    }

    public a(Context context, AdTemplate adTemplate, com.kwad.sdk.core.video.videoview.c cVar) {
        super(context, cVar);
        this.f2749a = context;
        this.f2750b = adTemplate;
        this.c = com.kwad.sdk.core.response.a.d.i(adTemplate);
        m();
    }

    private void b(int i) {
        AbstractC0289a abstractC0289a = this.A;
        if (abstractC0289a != null) {
            abstractC0289a.a(i, this.m.getTouchCoords());
        }
    }

    private void m() {
        ImageView imageView;
        int i;
        LayoutInflater.from(this.f2749a).inflate(R.layout.ksad_feed_video_palyer_controller, (ViewGroup) this, true);
        this.m = (KSRelativeLayout) findViewById(R.id.ksad_video_root_container);
        this.n = (RelativeLayout) findViewById(R.id.ksad_data_flow_container);
        this.g = (TextView) findViewById(R.id.ksad_data_flow_play_tip);
        ImageView imageView2 = (ImageView) findViewById(R.id.ksad_data_flow_play_btn);
        this.f = imageView2;
        imageView2.setOnClickListener(this);
        this.q = (LinearLayout) findViewById(R.id.ksad_video_network_unavailable);
        this.r = (LinearLayout) findViewById(R.id.ksad_video_error_container);
        this.s = (ProgressBar) findViewById(R.id.ksad_video_progress);
        this.t = (ImageView) findViewById(R.id.ksad_video_thumb_image);
        String a2 = com.kwad.sdk.core.response.a.a.ae(this.c).a();
        if (!TextUtils.isEmpty(a2)) {
            this.t.setImageDrawable(null);
            KSImageLoader.loadImage(this.t, a2, this.f2750b);
            imageView = this.t;
            i = 0;
        } else {
            imageView = this.t;
            i = 8;
        }
        imageView.setVisibility(i);
        this.g.setText(ay.a(com.kwad.sdk.core.response.a.a.c(this.c) * 1000));
        a();
    }

    private void n() {
        ViewGroup viewGroup = this.u;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    private void o() {
        this.n.setVisibility(8);
    }

    private void setTopBottomVisible(boolean z) {
        if (this.p) {
            return;
        }
        this.s.setVisibility(z ? 0 : 8);
        this.o = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a() {
    }

    @Override // com.kwad.sdk.core.video.videoview.b
    public final void a(int i) {
        com.kwad.sdk.core.d.b.a("AdVideoPlayerController", "onPlayStateChanged playState=" + i);
        if (i == -1) {
            q();
            setTopBottomVisible(false);
            this.q.setVisibility(8);
            this.r.setVisibility(0);
            com.kwad.components.core.i.a.a().b(this.f2750b, this.k, this.l);
        } else if (i == 4) {
            b bVar = this.z;
            if (bVar != null) {
                bVar.g_();
            }
            this.t.setVisibility(8);
        } else if (i == 9) {
            b bVar2 = this.z;
            if (bVar2 != null) {
                bVar2.h_();
            }
            q();
            setTopBottomVisible(false);
            KSImageLoader.loadImage(this.t, com.kwad.sdk.core.response.a.a.k(this.c), this.f2750b);
            this.t.setVisibility(0);
            b();
        } else if (i == 1) {
            o();
            this.q.setVisibility(8);
            this.r.setVisibility(8);
            this.s.setVisibility(8);
            n();
        } else if (i != 2) {
        } else {
            b bVar3 = this.z;
            if (bVar3 != null) {
                bVar3.f_();
            }
            setTopBottomVisible(true);
            p();
        }
    }

    @Override // com.kwad.sdk.core.video.videoview.b
    public final void a(int i, int i2) {
        this.l = i2;
        this.k = i;
    }

    public final void a(String str) {
        ((TextView) findViewById(R.id.ksad_app_download)).setText(str);
    }

    public final void a(boolean z) {
        if (this.p) {
            return;
        }
        if (!z) {
            this.s.setVisibility(8);
        } else if (!this.o) {
        } else {
            this.s.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b() {
        if (com.kwad.sdk.core.response.a.a.I(this.c)) {
            this.v = (ImageView) findViewById(R.id.ksad_video_complete_app_icon);
            this.w = (TextView) findViewById(R.id.ksad_app_name);
            this.x = (TextView) findViewById(R.id.ksad_app_download);
            KSImageLoader.loadAppIcon(this.v, com.kwad.sdk.core.response.a.d.m(this.f2750b), this.f2750b, 12);
            this.w.setText(com.kwad.sdk.core.response.a.a.aC(this.c));
            this.x.setText(com.kwad.sdk.core.response.a.a.H(this.c));
            this.u = (LinearLayout) findViewById(R.id.ksad_video_complete_app_container);
            this.v.setOnClickListener(this);
            this.w.setOnClickListener(this);
            this.x.setOnClickListener(this);
            com.kwad.components.core.c.a.b bVar = new com.kwad.components.core.c.a.b(this.f2750b);
            this.y = bVar;
            bVar.a(this.B);
        } else {
            TextView textView = (TextView) findViewById(R.id.ksad_h5_open);
            this.x = textView;
            textView.setText(com.kwad.sdk.core.response.a.a.H(this.c));
            this.x.setOnClickListener(this);
            this.u = (LinearLayout) findViewById(R.id.ksad_video_complete_h5_container);
        }
        this.u.setOnClickListener(this);
        this.u.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void c() {
        this.q.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void d() {
        this.q.setVisibility(8);
    }

    @Override // com.kwad.sdk.core.video.videoview.b
    public final void e() {
        q();
        this.s.setProgress(0);
        this.s.setSecondaryProgress(0);
        o();
        this.q.setVisibility(8);
        this.r.setVisibility(8);
        this.s.setVisibility(8);
        this.t.setVisibility(8);
        this.n.setVisibility(8);
        this.f2750b.mVideoPlayerStatus.setVideoPlayerBehavior(1);
        n();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void f() {
        this.n.setVisibility(0);
        this.t.setVisibility(0);
        this.f2750b.mVideoPlayerStatus.setVideoPlayerBehavior(2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void g() {
        if (!this.h.d()) {
            if (!this.h.g() && !this.h.e()) {
                return;
            }
            h();
            this.h.b();
        } else if (!ac.b(this.f2749a)) {
            c();
        } else {
            d();
            if (!this.e && ((!this.j || !ac.c(this.f2749a)) && (!this.j || (!this.i && !this.d)))) {
                f();
                return;
            }
            h();
            this.h.a();
        }
    }

    public AdTemplate getAdTemplate() {
        return this.f2750b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void h() {
        this.h.setKsPlayLogParam(com.kwad.sdk.contentalliance.kwai.kwai.a.a(this.f2750b));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void i() {
        this.h.c();
    }

    public void j() {
        this.h.i();
    }

    @Override // com.kwad.sdk.core.video.videoview.b
    public final void k() {
        long currentPosition = this.h.getCurrentPosition();
        long duration = this.h.getDuration();
        this.s.setSecondaryProgress(this.h.getBufferPercentage());
        this.s.setProgress((int) ((((float) currentPosition) * 100.0f) / ((float) duration)));
        b bVar = this.z;
        if (bVar != null) {
            bVar.a(currentPosition);
        }
    }

    public final void l() {
        this.p = true;
        this.s.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f) {
            this.d = true;
            this.j = true;
            g();
        } else if (view == this.v) {
            b(1);
        } else if (view == this.w) {
            b(2);
        } else if (view == this.x) {
            b(3);
        } else {
            b(4);
        }
    }

    public void setAdClickListener(AbstractC0289a abstractC0289a) {
        this.A = abstractC0289a;
    }

    public void setCanControlPlay(boolean z) {
        this.e = z;
    }

    public void setDataAutoStart(boolean z) {
        this.j = z;
    }

    public void setDataFlowAutoStart(boolean z) {
        this.i = z;
    }

    public void setVideoPlayCallback(b bVar) {
        this.z = bVar;
    }
}
