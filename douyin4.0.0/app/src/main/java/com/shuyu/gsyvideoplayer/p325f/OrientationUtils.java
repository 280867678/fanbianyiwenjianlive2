package com.shuyu.gsyvideoplayer.p325f;

import android.app.Activity;
import android.provider.Settings;
import android.view.OrientationEventListener;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.yalantis.ucrop.view.CropImageView;

/* renamed from: com.shuyu.gsyvideoplayer.f.n */
/* loaded from: classes2.dex */
public class OrientationUtils {

    /* renamed from: a */
    private Activity f33951a;

    /* renamed from: b */
    private GSYBaseVideoPlayer f33952b;

    /* renamed from: c */
    private OrientationEventListener f33953c;

    /* renamed from: e */
    private int f33955e;

    /* renamed from: h */
    private boolean f33958h;

    /* renamed from: d */
    private int f33954d = 1;

    /* renamed from: f */
    private boolean f33956f = false;

    /* renamed from: g */
    private boolean f33957g = false;

    /* renamed from: i */
    private boolean f33959i = true;

    /* renamed from: j */
    private boolean f33960j = true;

    public OrientationUtils(Activity activity, GSYBaseVideoPlayer gSYBaseVideoPlayer) {
        this.f33951a = activity;
        this.f33952b = gSYBaseVideoPlayer;
        m5220k();
    }

    /* renamed from: k */
    private void m5220k() {
        this.f33953c = new OrientationEventListener(this.f33951a.getApplicationContext()) { // from class: com.shuyu.gsyvideoplayer.f.n.1
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i) {
                if (!(Settings.System.getInt(OrientationUtils.this.f33951a.getContentResolver(), "accelerometer_rotation", 0) == 1) && OrientationUtils.this.f33960j) {
                    return;
                }
                if (OrientationUtils.this.f33952b != null && OrientationUtils.this.f33952b.m5088V()) {
                    return;
                }
                if ((i < 0 || i > 30) && i < 330) {
                    if (i < 230 || i > 310) {
                        if (i > 30 && i < 95) {
                            if (OrientationUtils.this.f33956f) {
                                if (OrientationUtils.this.f33955e == 2 || OrientationUtils.this.f33958h) {
                                    OrientationUtils.this.f33957g = true;
                                    OrientationUtils.this.f33956f = false;
                                    OrientationUtils.this.f33955e = 2;
                                }
                            } else if (OrientationUtils.this.f33955e != 2) {
                                OrientationUtils.this.f33954d = 0;
                                OrientationUtils.this.f33951a.setRequestedOrientation(8);
                                if (OrientationUtils.this.f33952b.getFullscreenButton() != null) {
                                    OrientationUtils.this.f33952b.getFullscreenButton().setImageResource(OrientationUtils.this.f33952b.getShrinkImageRes());
                                }
                                OrientationUtils.this.f33955e = 2;
                                OrientationUtils.this.f33956f = false;
                            }
                        }
                    } else if (OrientationUtils.this.f33956f) {
                        if (OrientationUtils.this.f33955e == 1 || OrientationUtils.this.f33958h) {
                            OrientationUtils.this.f33957g = true;
                            OrientationUtils.this.f33956f = false;
                            OrientationUtils.this.f33955e = 1;
                        }
                    } else if (OrientationUtils.this.f33955e != 1) {
                        OrientationUtils.this.f33954d = 0;
                        OrientationUtils.this.f33951a.setRequestedOrientation(0);
                        if (OrientationUtils.this.f33952b.getFullscreenButton() != null) {
                            OrientationUtils.this.f33952b.getFullscreenButton().setImageResource(OrientationUtils.this.f33952b.getShrinkImageRes());
                        }
                        OrientationUtils.this.f33955e = 1;
                        OrientationUtils.this.f33956f = false;
                    }
                } else if (OrientationUtils.this.f33956f) {
                    if (OrientationUtils.this.f33955e <= 0 || OrientationUtils.this.f33957g) {
                        OrientationUtils.this.f33958h = true;
                        OrientationUtils.this.f33956f = false;
                        OrientationUtils.this.f33955e = 0;
                    }
                } else if (OrientationUtils.this.f33955e > 0) {
                    OrientationUtils.this.f33954d = 1;
                    OrientationUtils.this.f33951a.setRequestedOrientation(1);
                    if (OrientationUtils.this.f33952b.getFullscreenButton() != null) {
                        if (OrientationUtils.this.f33952b.m5016aN()) {
                            OrientationUtils.this.f33952b.getFullscreenButton().setImageResource(OrientationUtils.this.f33952b.getShrinkImageRes());
                        } else {
                            OrientationUtils.this.f33952b.getFullscreenButton().setImageResource(OrientationUtils.this.f33952b.getEnlargeImageRes());
                        }
                    }
                    OrientationUtils.this.f33955e = 0;
                    OrientationUtils.this.f33956f = false;
                }
            }
        };
        this.f33953c.enable();
    }

    /* renamed from: a */
    public void m5249a() {
        GSYBaseVideoPlayer gSYBaseVideoPlayer;
        if (this.f33955e != 0 || (gSYBaseVideoPlayer = this.f33952b) == null || !gSYBaseVideoPlayer.m5088V()) {
            this.f33956f = true;
            if (this.f33955e == 0) {
                this.f33954d = 0;
                this.f33951a.setRequestedOrientation(0);
                if (this.f33952b.getFullscreenButton() != null) {
                    this.f33952b.getFullscreenButton().setImageResource(this.f33952b.getShrinkImageRes());
                }
                this.f33955e = 1;
                this.f33957g = false;
                return;
            }
            this.f33954d = 1;
            this.f33951a.setRequestedOrientation(1);
            if (this.f33952b.getFullscreenButton() != null) {
                if (this.f33952b.m5016aN()) {
                    this.f33952b.getFullscreenButton().setImageResource(this.f33952b.getShrinkImageRes());
                } else {
                    this.f33952b.getFullscreenButton().setImageResource(this.f33952b.getEnlargeImageRes());
                }
            }
            this.f33955e = 0;
            this.f33958h = false;
        }
    }

    /* renamed from: b */
    public int m5243b() {
        if (this.f33955e <= 0) {
            return 0;
        }
        this.f33956f = true;
        this.f33951a.setRequestedOrientation(1);
        GSYBaseVideoPlayer gSYBaseVideoPlayer = this.f33952b;
        if (!(gSYBaseVideoPlayer == null || gSYBaseVideoPlayer.getFullscreenButton() == null)) {
            this.f33952b.getFullscreenButton().setImageResource(this.f33952b.getEnlargeImageRes());
        }
        this.f33955e = 0;
        this.f33958h = false;
        return CropImageView.f35066b;
    }

    /* renamed from: c */
    public boolean m5237c() {
        return this.f33959i;
    }

    /* renamed from: a */
    public void m5244a(boolean z) {
        this.f33959i = z;
        if (this.f33959i) {
            this.f33953c.enable();
        } else {
            this.f33953c.disable();
        }
    }

    /* renamed from: d */
    public void m5233d() {
        OrientationEventListener orientationEventListener = this.f33953c;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
    }

    /* renamed from: e */
    public boolean m5230e() {
        return this.f33956f;
    }

    /* renamed from: b */
    public void m5238b(boolean z) {
        this.f33956f = this.f33956f;
    }

    /* renamed from: f */
    public boolean m5227f() {
        return this.f33957g;
    }

    /* renamed from: c */
    public void m5234c(boolean z) {
        this.f33957g = z;
    }

    /* renamed from: g */
    public int m5225g() {
        return this.f33955e;
    }

    /* renamed from: a */
    public void m5248a(int i) {
        this.f33955e = i;
    }

    /* renamed from: h */
    public boolean m5223h() {
        return this.f33958h;
    }

    /* renamed from: d */
    public void m5231d(boolean z) {
        this.f33958h = z;
    }

    /* renamed from: i */
    public int m5222i() {
        return this.f33954d;
    }

    /* renamed from: b */
    public void m5242b(int i) {
        this.f33954d = i;
    }

    /* renamed from: j */
    public boolean m5221j() {
        return this.f33960j;
    }

    /* renamed from: e */
    public void m5228e(boolean z) {
        this.f33960j = z;
    }
}
