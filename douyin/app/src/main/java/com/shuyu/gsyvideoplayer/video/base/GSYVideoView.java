package com.shuyu.gsyvideoplayer.video.base;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.AudioManager;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.shuyu.gsyvideoplayer.R;
import com.shuyu.gsyvideoplayer.g.h;
import com.shuyu.gsyvideoplayer.k.k;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class GSYVideoView extends GSYTextureRenderView implements com.shuyu.gsyvideoplayer.g.a {
    public static final int e1 = 0;
    public static final int f1 = 1;
    public static final int g1 = 2;
    public static final int h1 = 3;
    public static final int i1 = 5;
    public static final int j1 = 6;
    public static final int k1 = 7;
    public static final int l1 = 2000;
    protected int A0;
    protected int B0;
    protected int C0;
    protected long D0;
    protected long E0;
    protected long F0;
    protected float G0;
    protected boolean H0;
    protected boolean I0;
    protected boolean J0;
    protected boolean K0;
    protected boolean L0;
    protected boolean M0;
    protected boolean N0;
    protected boolean O0;
    protected boolean P0;
    protected boolean Q0;
    protected boolean R0;
    protected AudioManager S0;
    protected String T0;
    protected Context U0;
    protected String V0;
    protected String W0;
    protected String X0;
    protected String Y0;
    protected File Z0;
    protected h a1;
    protected Map<String, String> b1;
    protected k c1;
    protected AudioManager.OnAudioFocusChangeListener d1;
    protected int x0;
    protected int y0;
    protected int z0;

    /* loaded from: classes2.dex */
    class a implements AudioManager.OnAudioFocusChangeListener {
        a() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
            if (i == -3) {
                GSYVideoView.this.D();
            } else if (i == -2) {
                GSYVideoView.this.C();
            } else if (i == -1) {
                GSYVideoView.this.B();
            } else if (i == 1) {
                GSYVideoView.this.A();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GSYVideoView gSYVideoView = GSYVideoView.this;
            if (gSYVideoView.R0) {
                gSYVideoView.I();
            } else {
                gSYVideoView.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements Runnable {
        final /* synthetic */ long o0;

        c(long j) {
            this.o0 = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            GSYVideoView.this.setSeekOnStart(this.o0);
            GSYVideoView.this.L();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d implements k.c {
        d() {
        }

        @Override // com.shuyu.gsyvideoplayer.k.k.c
        public void a(String str) {
            if (!GSYVideoView.this.Y0.equals(str)) {
                com.shuyu.gsyvideoplayer.k.c.a("******* change network state ******* " + str);
                GSYVideoView.this.L0 = true;
            }
            GSYVideoView.this.Y0 = str;
        }
    }

    public GSYVideoView(@NonNull Context context) {
        super(context);
        this.x0 = -1;
        this.y0 = -22;
        this.C0 = -1;
        this.D0 = -1L;
        this.F0 = 0L;
        this.G0 = 1.0f;
        this.H0 = false;
        this.I0 = false;
        this.J0 = false;
        this.K0 = false;
        this.L0 = false;
        this.M0 = false;
        this.N0 = false;
        this.O0 = false;
        this.P0 = true;
        this.Q0 = false;
        this.R0 = true;
        this.T0 = "";
        this.Y0 = com.niming.weipa.b.a.y;
        this.b1 = new HashMap();
        this.d1 = new a();
        b(context);
    }

    protected void A() {
    }

    protected void B() {
        post(new b());
    }

    protected void C() {
        try {
            b();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void D() {
    }

    public void E() {
        setStateAndUi(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void F() {
        M();
    }

    public void G() {
        this.F0 = 0L;
        if (r() && System.currentTimeMillis() - this.F0 > com.google.android.exoplayer2.trackselection.a.x) {
            I();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void H() {
        k kVar = this.c1;
        if (kVar != null) {
            kVar.e();
            this.c1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void I();

    public void J() {
        if (!this.Q0) {
            F();
        }
        try {
            if (getGSYVideoManager() != null) {
                getGSYVideoManager().start();
            }
            setStateAndUi(2);
            if (getGSYVideoManager() != null && this.D0 > 0) {
                getGSYVideoManager().seekTo(this.D0);
                this.D0 = 0L;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        i();
        p();
        y();
        this.K0 = true;
        com.shuyu.gsyvideoplayer.j.a aVar = this.p0;
        if (aVar != null) {
            aVar.j();
        }
        if (this.O0) {
            b();
            this.O0 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void K() {
        if (this.a1 != null && this.x0 == 0) {
            com.shuyu.gsyvideoplayer.k.c.b("onClickStartIcon");
            this.a1.p(this.V0, this.X0, this);
        } else if (this.a1 != null) {
            com.shuyu.gsyvideoplayer.k.c.b("onClickStartError");
            this.a1.h(this.V0, this.X0, this);
        }
        F();
    }

    public abstract void L();

    protected void M() {
        if (getGSYVideoManager().i() != null) {
            getGSYVideoManager().i().d();
        }
        if (this.a1 != null) {
            com.shuyu.gsyvideoplayer.k.c.b("onStartPrepared");
            this.a1.f(this.V0, this.X0, this);
        }
        getGSYVideoManager().b(this);
        getGSYVideoManager().a(this.T0);
        getGSYVideoManager().b(this.y0);
        this.S0.requestAudioFocus(this.d1, 3, 2);
        ((Activity) getActivityContext()).getWindow().addFlags(128);
        this.C0 = -1;
        com.shuyu.gsyvideoplayer.video.base.a gSYVideoManager = getGSYVideoManager();
        String str = this.W0;
        Map<String, String> map = this.b1;
        if (map == null) {
            map = new HashMap<>();
        }
        gSYVideoManager.a(str, map, this.J0, this.G0, this.H0, this.Z0);
        setStateAndUi(1);
    }

    protected void N() {
        k kVar = this.c1;
        if (kVar != null) {
            kVar.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void O() {
        Bitmap bitmap = this.r0;
        if ((bitmap == null || bitmap.isRecycled()) && this.N0) {
            try {
                k();
            } catch (Exception e) {
                e.printStackTrace();
                this.r0 = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean a(Context context);

    public boolean a(String str, boolean z, String str2) {
        return a(str, z, null, str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(Context context) {
        if (getActivityContext() != null) {
            this.U0 = getActivityContext();
        } else {
            this.U0 = context;
        }
        c(this.U0);
        this.q0 = (ViewGroup) findViewById(R.id.surface_container);
        if (!isInEditMode()) {
            this.z0 = getActivityContext().getResources().getDisplayMetrics().widthPixels;
            this.A0 = getActivityContext().getResources().getDisplayMetrics().heightPixels;
            this.S0 = (AudioManager) getActivityContext().getApplicationContext().getSystemService("audio");
        }
    }

    @Override // com.shuyu.gsyvideoplayer.g.a
    public void c() {
    }

    protected void c(Context context) {
        try {
            View.inflate(context, getLayoutId(), this);
        } catch (InflateException e) {
            if (!e.toString().contains("GSYImageCover")) {
                e.printStackTrace();
                return;
            }
            com.shuyu.gsyvideoplayer.k.c.a("********************\n*****   注意   *************************\n*该版本需要清除布局文件中的GSYImageCover\n****  Attention  ***\n*Please remove GSYImageCover from Layout in this Version\n********************\n");
            e.printStackTrace();
            throw new InflateException("该版本需要清除布局文件中的GSYImageCover，please remove GSYImageCover from your layout");
        }
    }

    public void d() {
        setStateAndUi(0);
        this.F0 = 0L;
        this.E0 = 0L;
        if (this.q0.getChildCount() > 0) {
            this.q0.removeAllViews();
        }
        if (!this.I0) {
            getGSYVideoManager().b((com.shuyu.gsyvideoplayer.g.a) null);
            getGSYVideoManager().a((com.shuyu.gsyvideoplayer.g.a) null);
        }
        getGSYVideoManager().a(0);
        getGSYVideoManager().c(0);
        this.S0.abandonAudioFocus(this.d1);
        ((Activity) getActivityContext()).getWindow().clearFlags(128);
        H();
    }

    @Override // com.shuyu.gsyvideoplayer.g.a
    public void f() {
        a(true);
    }

    public void g() {
        setStateAndUi(6);
        this.F0 = 0L;
        this.E0 = 0L;
        if (this.q0.getChildCount() > 0) {
            this.q0.removeAllViews();
        }
        if (!this.I0) {
            getGSYVideoManager().a((com.shuyu.gsyvideoplayer.g.a) null);
        }
        this.S0.abandonAudioFocus(this.d1);
        ((Activity) getActivityContext()).getWindow().clearFlags(128);
        H();
        if (this.a1 != null && r()) {
            com.shuyu.gsyvideoplayer.k.c.b("onAutoComplete");
            this.a1.d(this.V0, this.X0, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Context getActivityContext() {
        return com.shuyu.gsyvideoplayer.k.b.a(getContext());
    }

    public int getBuffterPoint() {
        return this.B0;
    }

    public int getCurrentPositionWhenPlaying() {
        int i = this.x0;
        int i2 = 0;
        if (i == 2 || i == 5) {
            try {
                i2 = (int) getGSYVideoManager().getCurrentPosition();
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        }
        if (i2 == 0) {
            long j = this.E0;
            if (j > 0) {
                return (int) j;
            }
        }
        return i2;
    }

    public int getCurrentState() {
        return this.x0;
    }

    @Override // com.shuyu.gsyvideoplayer.k.j.a
    public int getCurrentVideoHeight() {
        if (getGSYVideoManager() != null) {
            return getGSYVideoManager().d();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.k.j.a
    public int getCurrentVideoWidth() {
        if (getGSYVideoManager() != null) {
            return getGSYVideoManager().b();
        }
        return 0;
    }

    public int getDuration() {
        try {
            return (int) getGSYVideoManager().getDuration();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public abstract com.shuyu.gsyvideoplayer.video.base.a getGSYVideoManager();

    public abstract int getLayoutId();

    public Map<String, String> getMapHeadData() {
        return this.b1;
    }

    public long getNetSpeed() {
        return getGSYVideoManager().e();
    }

    public String getNetSpeedText() {
        return com.shuyu.gsyvideoplayer.k.b.a(getNetSpeed());
    }

    public int getPlayPosition() {
        return this.y0;
    }

    public String getPlayTag() {
        return this.T0;
    }

    public long getSeekOnStart() {
        return this.D0;
    }

    public float getSpeed() {
        return this.G0;
    }

    @Override // com.shuyu.gsyvideoplayer.k.j.a
    public int getVideoSarDen() {
        if (getGSYVideoManager() != null) {
            return getGSYVideoManager().getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.k.j.a
    public int getVideoSarNum() {
        if (getGSYVideoManager() != null) {
            return getGSYVideoManager().getVideoSarNum();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.g.a
    public void h() {
        com.shuyu.gsyvideoplayer.j.a aVar;
        int currentVideoWidth = getGSYVideoManager().getCurrentVideoWidth();
        int currentVideoHeight = getGSYVideoManager().getCurrentVideoHeight();
        if (currentVideoWidth != 0 && currentVideoHeight != 0 && (aVar = this.p0) != null) {
            aVar.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    public void l() {
        try {
            if (this.x0 != 5 && this.r0 != null && !this.r0.isRecycled() && this.N0) {
                this.r0.recycle();
                this.r0 = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    protected void n() {
        Bitmap bitmap;
        Surface surface;
        if (this.x0 == 5 && (bitmap = this.r0) != null && !bitmap.isRecycled() && this.N0 && (surface = this.o0) != null && surface.isValid() && getGSYVideoManager().f()) {
            try {
                RectF rectF = new RectF(0.0f, 0.0f, this.p0.e(), this.p0.a());
                Canvas lockCanvas = this.o0.lockCanvas(new Rect(0, 0, this.p0.e(), this.p0.a()));
                if (lockCanvas != null) {
                    lockCanvas.drawBitmap(this.r0, (Rect) null, rectF, (Paint) null);
                    this.o0.unlockCanvasAndPost(lockCanvas);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void o() {
        if (getGSYVideoManager().k() && this.H0) {
            com.shuyu.gsyvideoplayer.k.c.a("Play Error " + this.W0);
            this.W0 = this.V0;
            getGSYVideoManager().a(this.U0, this.Z0, this.V0);
        } else if (this.W0.contains("127.0.0.1")) {
            getGSYVideoManager().a(getContext(), this.Z0, this.V0);
        }
    }

    protected void p() {
        if (this.c1 == null) {
            this.c1 = new k(getActivityContext().getApplicationContext(), new d());
            this.Y0 = this.c1.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void q() {
        o();
        com.shuyu.gsyvideoplayer.k.c.a("Link Or mCache Error, Please Try Again " + this.V0);
        if (this.H0) {
            com.shuyu.gsyvideoplayer.k.c.a("mCache Link " + this.W0);
        }
        this.W0 = this.V0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean r() {
        return getGSYVideoManager().i() != null && getGSYVideoManager().i() == this;
    }

    public boolean s() {
        return this.I0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    protected void setDisplay(Surface surface) {
        getGSYVideoManager().a(surface);
    }

    public void setIfCurrentIsFullscreen(boolean z) {
        this.I0 = z;
    }

    public void setLooping(boolean z) {
        this.J0 = z;
    }

    public void setMapHeadData(Map<String, String> map) {
        if (map != null) {
            this.b1 = map;
        }
    }

    public void setPlayPosition(int i) {
        this.y0 = i;
    }

    public void setPlayTag(String str) {
        this.T0 = str;
    }

    public void setReleaseWhenLossAudio(boolean z) {
        this.R0 = z;
    }

    public void setSeekOnStart(long j) {
        this.D0 = j;
    }

    public void setShowPauseCover(boolean z) {
        this.N0 = z;
    }

    public void setSpeed(float f) {
        a(f, false);
    }

    public void setStartAfterPrepared(boolean z) {
        this.P0 = z;
    }

    protected abstract void setStateAndUi(int i);

    public void setVideoAllCallBack(h hVar) {
        this.a1 = hVar;
    }

    public boolean t() {
        int i = this.x0;
        return (i < 0 || i == 0 || i == 6 || i == 7) ? false : true;
    }

    public boolean u() {
        return this.J0;
    }

    public boolean v() {
        return this.R0;
    }

    public boolean w() {
        return this.N0;
    }

    public boolean x() {
        return this.P0;
    }

    protected void y() {
        k kVar = this.c1;
        if (kVar != null) {
            kVar.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void z() {
        long currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        com.shuyu.gsyvideoplayer.k.c.a("******* Net State Changed. renew player to connect *******" + currentPositionWhenPlaying);
        getGSYVideoManager().j();
        postDelayed(new c(currentPositionWhenPlaying), 500L);
    }

    public boolean a(String str, boolean z, File file, Map<String, String> map, String str2) {
        if (!a(str, z, file, str2)) {
            return false;
        }
        Map<String, String> map2 = this.b1;
        if (map2 != null) {
            map2.clear();
        } else {
            this.b1 = new HashMap();
        }
        if (map == null) {
            return true;
        }
        this.b1.putAll(map);
        return true;
    }

    public boolean a(String str, boolean z, File file, String str2) {
        return a(str, z, file, str2, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a(String str, boolean z, File file, String str2, boolean z2) {
        this.H0 = z;
        this.Z0 = file;
        this.V0 = str;
        if (r() && System.currentTimeMillis() - this.F0 < com.google.android.exoplayer2.trackselection.a.x) {
            return false;
        }
        this.x0 = 0;
        this.W0 = str;
        this.X0 = str2;
        if (!z2) {
            return true;
        }
        setStateAndUi(0);
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.g.a
    public void b() {
        if (this.x0 == 1) {
            this.O0 = true;
        }
        try {
            if (getGSYVideoManager() != null && getGSYVideoManager().isPlaying()) {
                setStateAndUi(5);
                this.E0 = getGSYVideoManager().getCurrentPosition();
                if (getGSYVideoManager() != null) {
                    getGSYVideoManager().pause();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    protected void d(Surface surface) {
        getGSYVideoManager().b(surface);
    }

    public void a(boolean z) {
        this.O0 = false;
        if (this.x0 == 5) {
            try {
                if (this.E0 > 0 && getGSYVideoManager() != null) {
                    if (z) {
                        getGSYVideoManager().seekTo(this.E0);
                    }
                    getGSYVideoManager().start();
                    setStateAndUi(2);
                    if (this.S0 != null && !this.R0) {
                        this.S0.requestAudioFocus(this.d1, 3, 2);
                    }
                    this.E0 = 0L;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void b(int i, int i2) {
        if (this.L0) {
            this.L0 = false;
            z();
            h hVar = this.a1;
            if (hVar != null) {
                hVar.g(this.V0, this.X0, this);
            }
        } else if (i != 38 && i != -38) {
            setStateAndUi(7);
            q();
            h hVar2 = this.a1;
            if (hVar2 != null) {
                hVar2.g(this.V0, this.X0, this);
            }
        }
    }

    public GSYVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.x0 = -1;
        this.y0 = -22;
        this.C0 = -1;
        this.D0 = -1L;
        this.F0 = 0L;
        this.G0 = 1.0f;
        this.H0 = false;
        this.I0 = false;
        this.J0 = false;
        this.K0 = false;
        this.L0 = false;
        this.M0 = false;
        this.N0 = false;
        this.O0 = false;
        this.P0 = true;
        this.Q0 = false;
        this.R0 = true;
        this.T0 = "";
        this.Y0 = com.niming.weipa.b.a.y;
        this.b1 = new HashMap();
        this.d1 = new a();
        b(context);
    }

    public void a() {
        if (this.x0 == 1) {
            this.Q0 = true;
            if (this.a1 != null && r()) {
                com.shuyu.gsyvideoplayer.k.c.b("onPrepared");
                this.a1.l(this.V0, this.X0, this);
            }
            if (!this.P0) {
                setStateAndUi(5);
            } else {
                J();
            }
        }
    }

    public void b(float f, boolean z) {
        a(f, z);
        getGSYVideoManager().a(f, z);
    }

    public void a(int i, int i2) {
        int i3;
        if (i == 701) {
            int i4 = this.x0;
            this.C0 = i4;
            if (this.K0 && i4 != 1 && i4 > 0) {
                setStateAndUi(3);
            }
        } else if (i == 702) {
            int i5 = this.C0;
            if (i5 != -1) {
                if (i5 == 3) {
                    this.C0 = 2;
                }
                if (this.K0 && (i3 = this.x0) != 1 && i3 > 0) {
                    setStateAndUi(this.C0);
                }
                this.C0 = -1;
            }
        } else if (i == getGSYVideoManager().c()) {
            this.v0 = i2;
            com.shuyu.gsyvideoplayer.k.c.b("Video Rotate Info " + i2);
            com.shuyu.gsyvideoplayer.j.a aVar = this.p0;
            if (aVar != null) {
                aVar.a(this.v0);
            }
        }
    }

    public GSYVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        this.x0 = -1;
        this.y0 = -22;
        this.C0 = -1;
        this.D0 = -1L;
        this.F0 = 0L;
        this.G0 = 1.0f;
        this.H0 = false;
        this.I0 = false;
        this.J0 = false;
        this.K0 = false;
        this.L0 = false;
        this.M0 = false;
        this.N0 = false;
        this.O0 = false;
        this.P0 = true;
        this.Q0 = false;
        this.R0 = true;
        this.T0 = "";
        this.Y0 = com.niming.weipa.b.a.y;
        this.b1 = new HashMap();
        this.d1 = new a();
        b(context);
    }

    public void a(float f, boolean z) {
        this.G0 = f;
        this.M0 = z;
        if (getGSYVideoManager() != null) {
            getGSYVideoManager().b(f, z);
        }
    }

    public void a(long j) {
        try {
            if (getGSYVideoManager() != null && j > 0) {
                getGSYVideoManager().seekTo(j);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public GSYVideoView(Context context, Boolean bool) {
        super(context);
        this.x0 = -1;
        this.y0 = -22;
        this.C0 = -1;
        this.D0 = -1L;
        this.F0 = 0L;
        this.G0 = 1.0f;
        this.H0 = false;
        this.I0 = false;
        this.J0 = false;
        this.K0 = false;
        this.L0 = false;
        this.M0 = false;
        this.N0 = false;
        this.O0 = false;
        this.P0 = true;
        this.Q0 = false;
        this.R0 = true;
        this.T0 = "";
        this.Y0 = com.niming.weipa.b.a.y;
        this.b1 = new HashMap();
        this.d1 = new a();
        this.I0 = bool.booleanValue();
        b(context);
    }
}
