package com.uuzuche.lib_zxing.p434a;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Build;
import android.os.Handler;
import android.view.SurfaceHolder;
import com.fasterxml.jackson.core.C4781d;
import java.io.IOException;

/* renamed from: com.uuzuche.lib_zxing.a.d */
/* loaded from: classes5.dex */
public final class C16560d {

    /* renamed from: a */
    public static int f51997a = -1;

    /* renamed from: b */
    public static int f51998b = -1;

    /* renamed from: c */
    public static int f51999c = -1;

    /* renamed from: d */
    static final int f52000d;

    /* renamed from: e */
    private static final String f52001e = "d";

    /* renamed from: f */
    private static C16560d f52002f;

    /* renamed from: g */
    private final Context f52003g;

    /* renamed from: h */
    private final C16559c f52004h;

    /* renamed from: i */
    private Camera f52005i;

    /* renamed from: j */
    private Rect f52006j;

    /* renamed from: k */
    private Rect f52007k;

    /* renamed from: l */
    private boolean f52008l;

    /* renamed from: m */
    private boolean f52009m;

    /* renamed from: n */
    private final boolean f52010n;

    /* renamed from: o */
    private final C16563g f52011o;

    /* renamed from: p */
    private final C16557a f52012p;

    static {
        int i;
        try {
            i = Integer.parseInt(Build.VERSION.SDK);
        } catch (NumberFormatException unused) {
            i = 10000;
        }
        f52000d = i;
    }

    /* renamed from: a */
    public static void m22382a(Context context) {
        if (f52002f == null) {
            f52002f = new C16560d(context);
        }
    }

    /* renamed from: a */
    public static C16560d m22383a() {
        return f52002f;
    }

    private C16560d(Context context) {
        this.f52003g = context;
        this.f52004h = new C16559c(context);
        this.f52010n = Integer.parseInt(Build.VERSION.SDK) > 3;
        this.f52011o = new C16563g(this.f52004h, this.f52010n);
        this.f52012p = new C16557a();
    }

    /* renamed from: a */
    public void m22380a(SurfaceHolder surfaceHolder) throws IOException {
        if (this.f52005i == null) {
            this.f52005i = Camera.open();
            Camera camera = this.f52005i;
            if (camera != null) {
                camera.setPreviewDisplay(surfaceHolder);
                if (!this.f52008l) {
                    this.f52008l = true;
                    this.f52004h.m22392a(this.f52005i);
                }
                this.f52004h.m22387b(this.f52005i);
                C16561e.m22365a();
                return;
            }
            throw new IOException();
        }
    }

    /* renamed from: b */
    public void m22377b() {
        if (this.f52005i != null) {
            C16561e.m22359b();
            this.f52005i.release();
            this.f52005i = null;
        }
    }

    /* renamed from: c */
    public void m22375c() {
        Camera camera = this.f52005i;
        if (camera != null && !this.f52009m) {
            camera.startPreview();
            this.f52009m = true;
        }
    }

    /* renamed from: d */
    public void m22374d() {
        Camera camera = this.f52005i;
        if (camera != null && this.f52009m) {
            if (!this.f52010n) {
                camera.setPreviewCallback(null);
            }
            this.f52005i.stopPreview();
            this.f52011o.m22351a(null, 0);
            this.f52012p.m22396a(null, 0);
            this.f52009m = false;
        }
    }

    /* renamed from: a */
    public void m22381a(Handler handler, int i) {
        if (this.f52005i != null && this.f52009m) {
            this.f52011o.m22351a(handler, i);
            if (this.f52010n) {
                this.f52005i.setOneShotPreviewCallback(this.f52011o);
            } else {
                this.f52005i.setPreviewCallback(this.f52011o);
            }
        }
    }

    /* renamed from: b */
    public void m22376b(Handler handler, int i) {
        if (this.f52005i != null && this.f52009m) {
            this.f52012p.m22396a(handler, i);
            this.f52005i.autoFocus(this.f52012p);
        }
    }

    /* renamed from: e */
    public Rect m22373e() {
        int i;
        try {
            Point b = this.f52004h.m22389b();
            if (this.f52005i == null) {
                return null;
            }
            int i2 = (b.x - f51997a) / 2;
            if (f51999c != -1) {
                i = f51999c;
            } else {
                i = (b.y - f51998b) / 2;
            }
            this.f52006j = new Rect(i2, i, f51997a + i2, f51998b + i);
            return this.f52006j;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    public Rect m22372f() {
        if (this.f52007k == null) {
            Rect rect = new Rect(m22373e());
            Point a = this.f52004h.m22395a();
            Point b = this.f52004h.m22389b();
            rect.left = (rect.left * a.y) / b.x;
            rect.right = (rect.right * a.y) / b.x;
            rect.top = (rect.top * a.x) / b.y;
            rect.bottom = (rect.bottom * a.x) / b.y;
            this.f52007k = rect;
        }
        return this.f52007k;
    }

    /* renamed from: a */
    public C16562f m22378a(byte[] bArr, int i, int i2) {
        Rect f = m22372f();
        int c = this.f52004h.m22386c();
        String d = this.f52004h.m22385d();
        if (c == 16 || c == 17) {
            return new C16562f(bArr, i, i2, f.left, f.top, f.width(), f.height());
        }
        if ("yuv420p".equals(d)) {
            return new C16562f(bArr, i, i2, f.left, f.top, f.width(), f.height());
        }
        throw new IllegalArgumentException("Unsupported picture format: " + c + C4781d.f14060a + d);
    }

    /* renamed from: g */
    public Context m22371g() {
        return this.f52003g;
    }

    /* renamed from: h */
    public Camera m22370h() {
        return this.f52005i;
    }

    /* renamed from: i */
    public boolean m22369i() {
        return this.f52009m;
    }

    /* renamed from: j */
    public boolean m22368j() {
        return this.f52010n;
    }

    /* renamed from: k */
    public C16563g m22367k() {
        return this.f52011o;
    }

    /* renamed from: l */
    public C16557a m22366l() {
        return this.f52012p;
    }

    /* renamed from: a */
    public void m22379a(boolean z) {
        this.f52009m = z;
    }
}
