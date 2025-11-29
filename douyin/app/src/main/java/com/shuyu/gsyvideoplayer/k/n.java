package com.shuyu.gsyvideoplayer.k;

import android.app.Activity;
import android.content.Context;
import android.provider.Settings;
import android.view.OrientationEventListener;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: OrientationUtils.java */
/* loaded from: classes2.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private Activity f9561a;

    /* renamed from: b  reason: collision with root package name */
    private GSYBaseVideoPlayer f9562b;

    /* renamed from: c  reason: collision with root package name */
    private OrientationEventListener f9563c;
    private int e;
    private boolean h;

    /* renamed from: d  reason: collision with root package name */
    private int f9564d = 1;
    private boolean f = false;
    private boolean g = false;
    private boolean i = true;
    private boolean j = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OrientationUtils.java */
    /* loaded from: classes2.dex */
    public class a extends OrientationEventListener {
        a(Context context) {
            super(context);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i) {
            if (!(Settings.System.getInt(n.this.f9561a.getContentResolver(), "accelerometer_rotation", 0) == 1) && n.this.j) {
                return;
            }
            if (n.this.f9562b != null && n.this.f9562b.H0()) {
                return;
            }
            if ((i < 0 || i > 30) && i < 330) {
                if (i < 230 || i > 310) {
                    if (i > 30 && i < 95) {
                        if (n.this.f) {
                            if (n.this.e == 2 || n.this.h) {
                                n.this.g = true;
                                n.this.f = false;
                                n.this.e = 2;
                            }
                        } else if (n.this.e != 2) {
                            n.this.f9564d = 0;
                            n.this.f9561a.setRequestedOrientation(8);
                            if (n.this.f9562b.getFullscreenButton() != null) {
                                n.this.f9562b.getFullscreenButton().setImageResource(n.this.f9562b.getShrinkImageRes());
                            }
                            n.this.e = 2;
                            n.this.f = false;
                        }
                    }
                } else if (n.this.f) {
                    if (n.this.e == 1 || n.this.h) {
                        n.this.g = true;
                        n.this.f = false;
                        n.this.e = 1;
                    }
                } else if (n.this.e != 1) {
                    n.this.f9564d = 0;
                    n.this.f9561a.setRequestedOrientation(0);
                    if (n.this.f9562b.getFullscreenButton() != null) {
                        n.this.f9562b.getFullscreenButton().setImageResource(n.this.f9562b.getShrinkImageRes());
                    }
                    n.this.e = 1;
                    n.this.f = false;
                }
            } else if (n.this.f) {
                if (n.this.e <= 0 || n.this.g) {
                    n.this.h = true;
                    n.this.f = false;
                    n.this.e = 0;
                }
            } else if (n.this.e > 0) {
                n.this.f9564d = 1;
                n.this.f9561a.setRequestedOrientation(1);
                if (n.this.f9562b.getFullscreenButton() != null) {
                    if (n.this.f9562b.s()) {
                        n.this.f9562b.getFullscreenButton().setImageResource(n.this.f9562b.getShrinkImageRes());
                    } else {
                        n.this.f9562b.getFullscreenButton().setImageResource(n.this.f9562b.getEnlargeImageRes());
                    }
                }
                n.this.e = 0;
                n.this.f = false;
            }
        }
    }

    public n(Activity activity, GSYBaseVideoPlayer gSYBaseVideoPlayer) {
        this.f9561a = activity;
        this.f9562b = gSYBaseVideoPlayer;
        k();
    }

    private void k() {
        this.f9563c = new a(this.f9561a.getApplicationContext());
        this.f9563c.enable();
    }

    public boolean h() {
        return this.j;
    }

    public void i() {
        OrientationEventListener orientationEventListener = this.f9563c;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
    }

    public void j() {
        GSYBaseVideoPlayer gSYBaseVideoPlayer;
        if (this.e != 0 || (gSYBaseVideoPlayer = this.f9562b) == null || !gSYBaseVideoPlayer.H0()) {
            this.f = true;
            if (this.e == 0) {
                this.f9564d = 0;
                this.f9561a.setRequestedOrientation(0);
                if (this.f9562b.getFullscreenButton() != null) {
                    this.f9562b.getFullscreenButton().setImageResource(this.f9562b.getShrinkImageRes());
                }
                this.e = 1;
                this.g = false;
                return;
            }
            this.f9564d = 1;
            this.f9561a.setRequestedOrientation(1);
            if (this.f9562b.getFullscreenButton() != null) {
                if (this.f9562b.s()) {
                    this.f9562b.getFullscreenButton().setImageResource(this.f9562b.getShrinkImageRes());
                } else {
                    this.f9562b.getFullscreenButton().setImageResource(this.f9562b.getEnlargeImageRes());
                }
            }
            this.e = 0;
            this.h = false;
        }
    }

    public void d(boolean z) {
        this.i = z;
        if (this.i) {
            this.f9563c.enable();
        } else {
            this.f9563c.disable();
        }
    }

    public boolean e() {
        return this.g;
    }

    public boolean f() {
        return this.h;
    }

    public boolean g() {
        return this.i;
    }

    public void c(boolean z) {
        this.h = z;
    }

    public void e(boolean z) {
        this.j = z;
    }

    public int a() {
        if (this.e <= 0) {
            return 0;
        }
        this.f = true;
        this.f9561a.setRequestedOrientation(1);
        GSYBaseVideoPlayer gSYBaseVideoPlayer = this.f9562b;
        if (!(gSYBaseVideoPlayer == null || gSYBaseVideoPlayer.getFullscreenButton() == null)) {
            this.f9562b.getFullscreenButton().setImageResource(this.f9562b.getEnlargeImageRes());
        }
        this.e = 0;
        this.h = false;
        return CropImageView.U0;
    }

    public void b(boolean z) {
        this.g = z;
    }

    public int c() {
        return this.f9564d;
    }

    public int b() {
        return this.e;
    }

    public void b(int i) {
        this.f9564d = i;
    }

    public boolean d() {
        return this.f;
    }

    public void a(boolean z) {
        this.f = this.f;
    }

    public void a(int i) {
        this.e = i;
    }
}
