package com.gg.ssp.video.videoview.widget;

import android.content.Context;
import android.media.AudioManager;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.gg.ssp.video.videoview.a;
import com.gg.ssp.video.videoview.c.b;
import com.gg.ssp.video.videoview.c.c;
import com.gg.ssp.video.videoview.render.RenderSurfaceView;
import com.gg.ssp.video.videoview.render.RenderTextureView;
import com.gg.ssp.video.videoview.render.d;

public class BaseVideoView extends FrameLayout {
    final String a;
    private int b;
    private a c;
    private SuperContainer d;
    private c e;
    private b f;
    private com.gg.ssp.video.videoview.render.b g;
    private com.gg.ssp.video.videoview.render.a h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private d n;
    private c o;
    private b p;
    private com.gg.ssp.video.videoview.render.c q;

    public BaseVideoView(Context context) {
        this(context, null);
    }

    public BaseVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = "BaseVideoView";
        this.b = 0;
        this.h = com.gg.ssp.video.videoview.render.a.AspectRatio_FIT_PARENT;
        this.o = new a(this);
        this.p = new b(this);
        this.q = new c(this);
        a(context, attributeSet, i2);
    }

    private void a(Context context, AttributeSet attributeSet, int i2) {
        this.c = i();
        this.c.setOnPlayerEventListener(this.o);
        this.c.setOnErrorEventListener(this.p);
        this.d = a(context);
        addView(this.d, new ViewGroup.LayoutParams(-1, -1));
    }

    /* access modifiers changed from: protected */
    public SuperContainer a(Context context) {
        return new SuperContainer(context);
    }

    private a i() {
        return new a();
    }

    public void setDataSource(com.gg.ssp.video.videoview.b.a aVar) {
        j();
        l();
        setRenderType(this.b);
        this.c.a(aVar);
    }

    private void j() {
        com.gg.ssp.video.videoview.d.a.a("BaseVideoView", ">>requestAudioFocus<<");
        AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
        if (audioManager != null) {
            audioManager.requestAudioFocus(null, 3, 1);
        }
    }

    private void k() {
        com.gg.ssp.video.videoview.d.a.a("BaseVideoView", "<<releaseAudioFocus>>");
        AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
        if (audioManager != null) {
            audioManager.abandonAudioFocus(null);
        }
    }

    public void setOnPlayerEventListener(c cVar) {
        this.e = cVar;
    }

    public void setOnErrorEventListener(b bVar) {
        this.f = bVar;
    }

    public void a(int i2) {
        this.c.b(i2);
    }

    public void setAspectRatio(com.gg.ssp.video.videoview.render.a aVar) {
        this.h = aVar;
        com.gg.ssp.video.videoview.render.b bVar = this.g;
        if (bVar != null) {
            bVar.a(aVar);
        }
    }

    public void a(float f2, float f3) {
        this.c.a(f2, f3);
    }

    public void setSpeed(float f2) {
        this.c.a(f2);
    }

    public void setRenderType(int i2) {
        com.gg.ssp.video.videoview.render.b bVar;
        if ((this.b != i2) || (bVar = this.g) == null || bVar.b()) {
            l();
            this.b = i2;
            if (i2 != 1) {
                this.g = new RenderTextureView(getContext());
                ((RenderTextureView) this.g).setTakeOverSurfaceTexture(true);
            } else {
                this.g = new RenderSurfaceView(getContext());
            }
            this.n = null;
            this.c.a((Surface) null);
            this.g.a(this.h);
            this.g.setRenderCallback(this.q);
            this.g.b(this.i, this.j);
            this.g.a(this.k, this.l);
            this.g.setVideoRotation(this.m);
            this.d.setRenderView(this.g.getRenderView());
        }
    }

    public boolean a() {
        int state = getState();
        return (state == -2 || state == -1 || state == 0 || state == 1 || state == 5) ? false : true;
    }

    public com.gg.ssp.video.videoview.render.b getRender() {
        return this.g;
    }

    public boolean b() {
        return this.c.c();
    }

    public int getCurrentPosition() {
        return this.c.d();
    }

    public int getDuration() {
        return this.c.e();
    }

    public int getAudioSessionId() {
        return this.c.f();
    }

    public int getBufferPercentage() {
        return this.c.h();
    }

    public int getState() {
        return this.c.g();
    }

    public void c() {
        this.c.b();
    }

    public void d() {
        this.c.i();
    }

    public void e() {
        this.c.j();
    }

    public void f() {
        this.c.k();
    }

    public void g() {
        this.c.b(100);
    }

    public void h() {
        com.gg.ssp.video.videoview.d.a.c("BaseVideoView", "stopPlayback release.");
        k();
        this.c.l();
        this.n = null;
        l();
        this.d.a();
    }

    private void l() {
        com.gg.ssp.video.videoview.render.b bVar = this.g;
        if (bVar != null) {
            bVar.a();
            this.g = null;
        }
    }

    /* access modifiers changed from: private */
    public void a(d dVar) {
        if (dVar != null) {
            dVar.a(this.c);
        }
    }
}
