package com.shuyu.gsyvideoplayer.p296f;

import android.app.Activity;
import android.provider.Settings;
import android.view.OrientationEventListener;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.yalantis.ucrop.view.CropImageView;

/* renamed from: com.shuyu.gsyvideoplayer.f.n */
/* loaded from: classes2.dex */
public class OrientationUtils {

    /* renamed from: a */
    private Activity f30318a;

    /* renamed from: b */
    private GSYBaseVideoPlayer f30319b;

    /* renamed from: c */
    private OrientationEventListener f30320c;

    /* renamed from: e */
    private int f30322e;

    /* renamed from: h */
    private boolean f30325h;

    /* renamed from: d */
    private int f30321d = 1;

    /* renamed from: f */
    private boolean f30323f = false;

    /* renamed from: g */
    private boolean f30324g = false;

    /* renamed from: i */
    private boolean f30326i = true;

    /* renamed from: j */
    private boolean f30327j = true;

    public OrientationUtils(Activity activity, GSYBaseVideoPlayer gSYBaseVideoPlayer) {
        this.f30318a = activity;
        this.f30319b = gSYBaseVideoPlayer;
        m5299k();
    }

    /* renamed from: k */
    private void m5299k() {
        this.f30320c = new OrientationEventListener(this.f30318a.getApplicationContext()) { // from class: com.shuyu.gsyvideoplayer.f.n.1
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i) {
                if (!(Settings.System.getInt(OrientationUtils.this.f30318a.getContentResolver(), "accelerometer_rotation", 0) == 1) && OrientationUtils.this.f30327j) {
                    return;
                }
                if (OrientationUtils.this.f30319b != null && OrientationUtils.this.f30319b.m5168U()) {
                    return;
                }
                if ((i < 0 || i > 30) && i < 330) {
                    if (i < 230 || i > 310) {
                        if (i > 30 && i < 95) {
                            if (OrientationUtils.this.f30323f) {
                                if (OrientationUtils.this.f30322e == 2 || OrientationUtils.this.f30325h) {
                                    OrientationUtils.this.f30324g = true;
                                    OrientationUtils.this.f30323f = false;
                                    OrientationUtils.this.f30322e = 2;
                                }
                            } else if (OrientationUtils.this.f30322e != 2) {
                                OrientationUtils.this.f30321d = 0;
                                OrientationUtils.this.f30318a.setRequestedOrientation(8);
                                if (OrientationUtils.this.f30319b.getFullscreenButton() != null) {
                                    OrientationUtils.this.f30319b.getFullscreenButton().setImageResource(OrientationUtils.this.f30319b.getShrinkImageRes());
                                }
                                OrientationUtils.this.f30322e = 2;
                                OrientationUtils.this.f30323f = false;
                            }
                        }
                    } else if (OrientationUtils.this.f30323f) {
                        if (OrientationUtils.this.f30322e == 1 || OrientationUtils.this.f30325h) {
                            OrientationUtils.this.f30324g = true;
                            OrientationUtils.this.f30323f = false;
                            OrientationUtils.this.f30322e = 1;
                        }
                    } else if (OrientationUtils.this.f30322e != 1) {
                        OrientationUtils.this.f30321d = 0;
                        OrientationUtils.this.f30318a.setRequestedOrientation(0);
                        if (OrientationUtils.this.f30319b.getFullscreenButton() != null) {
                            OrientationUtils.this.f30319b.getFullscreenButton().setImageResource(OrientationUtils.this.f30319b.getShrinkImageRes());
                        }
                        OrientationUtils.this.f30322e = 1;
                        OrientationUtils.this.f30323f = false;
                    }
                } else if (OrientationUtils.this.f30323f) {
                    if (OrientationUtils.this.f30322e <= 0 || OrientationUtils.this.f30324g) {
                        OrientationUtils.this.f30325h = true;
                        OrientationUtils.this.f30323f = false;
                        OrientationUtils.this.f30322e = 0;
                    }
                } else if (OrientationUtils.this.f30322e > 0) {
                    OrientationUtils.this.f30321d = 1;
                    OrientationUtils.this.f30318a.setRequestedOrientation(1);
                    if (OrientationUtils.this.f30319b.getFullscreenButton() != null) {
                        if (OrientationUtils.this.f30319b.m5101aN()) {
                            OrientationUtils.this.f30319b.getFullscreenButton().setImageResource(OrientationUtils.this.f30319b.getShrinkImageRes());
                        } else {
                            OrientationUtils.this.f30319b.getFullscreenButton().setImageResource(OrientationUtils.this.f30319b.getEnlargeImageRes());
                        }
                    }
                    OrientationUtils.this.f30322e = 0;
                    OrientationUtils.this.f30323f = false;
                }
            }
        };
        this.f30320c.enable();
    }

    /* renamed from: a */
    public void m5328a() {
        GSYBaseVideoPlayer gSYBaseVideoPlayer;
        if (this.f30322e != 0 || (gSYBaseVideoPlayer = this.f30319b) == null || !gSYBaseVideoPlayer.m5168U()) {
            this.f30323f = true;
            if (this.f30322e == 0) {
                this.f30321d = 0;
                this.f30318a.setRequestedOrientation(0);
                if (this.f30319b.getFullscreenButton() != null) {
                    this.f30319b.getFullscreenButton().setImageResource(this.f30319b.getShrinkImageRes());
                }
                this.f30322e = 1;
                this.f30324g = false;
                return;
            }
            this.f30321d = 1;
            this.f30318a.setRequestedOrientation(1);
            if (this.f30319b.getFullscreenButton() != null) {
                if (this.f30319b.m5101aN()) {
                    this.f30319b.getFullscreenButton().setImageResource(this.f30319b.getShrinkImageRes());
                } else {
                    this.f30319b.getFullscreenButton().setImageResource(this.f30319b.getEnlargeImageRes());
                }
            }
            this.f30322e = 0;
            this.f30325h = false;
        }
    }

    /* renamed from: b */
    public int m5322b() {
        if (this.f30322e <= 0) {
            return 0;
        }
        this.f30323f = true;
        this.f30318a.setRequestedOrientation(1);
        GSYBaseVideoPlayer gSYBaseVideoPlayer = this.f30319b;
        if (!(gSYBaseVideoPlayer == null || gSYBaseVideoPlayer.getFullscreenButton() == null)) {
            this.f30319b.getFullscreenButton().setImageResource(this.f30319b.getEnlargeImageRes());
        }
        this.f30322e = 0;
        this.f30325h = false;
        return CropImageView.f31440b;
    }

    /* renamed from: c */
    public boolean m5316c() {
        return this.f30326i;
    }

    /* renamed from: a */
    public void m5323a(boolean z) {
        this.f30326i = z;
        if (this.f30326i) {
            this.f30320c.enable();
        } else {
            this.f30320c.disable();
        }
    }

    /* renamed from: d */
    public void m5312d() {
        OrientationEventListener orientationEventListener = this.f30320c;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
    }

    /* renamed from: e */
    public boolean m5309e() {
        return this.f30323f;
    }

    /* renamed from: b */
    public void m5317b(boolean z) {
        this.f30323f = this.f30323f;
    }

    /* renamed from: f */
    public boolean m5306f() {
        return this.f30324g;
    }

    /* renamed from: c */
    public void m5313c(boolean z) {
        this.f30324g = z;
    }

    /* renamed from: g */
    public int m5304g() {
        return this.f30322e;
    }

    /* renamed from: a */
    public void m5327a(int i) {
        this.f30322e = i;
    }

    /* renamed from: h */
    public boolean m5302h() {
        return this.f30325h;
    }

    /* renamed from: d */
    public void m5310d(boolean z) {
        this.f30325h = z;
    }

    /* renamed from: i */
    public int m5301i() {
        return this.f30321d;
    }

    /* renamed from: b */
    public void m5321b(int i) {
        this.f30321d = i;
    }

    /* renamed from: j */
    public boolean m5300j() {
        return this.f30327j;
    }

    /* renamed from: e */
    public void m5307e(boolean z) {
        this.f30327j = z;
    }
}
