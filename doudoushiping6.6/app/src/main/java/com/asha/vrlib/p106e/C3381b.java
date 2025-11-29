package com.asha.vrlib.p106e;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.Log;
import com.asha.vrlib.C3328d;
import com.asha.vrlib.C3408l;
import com.asha.vrlib.common.C3323b;
import com.asha.vrlib.common.C3325d;
import com.asha.vrlib.common.C3327f;
import java.lang.ref.SoftReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.asha.vrlib.e.b */
/* loaded from: classes2.dex */
public class C3381b extends AbstractC3386c {

    /* renamed from: a */
    public static final int f10058a = 0;

    /* renamed from: b */
    public static final int f10059b = 1;

    /* renamed from: c */
    public static final int f10060c = 2;

    /* renamed from: d */
    public static final int f10061d = 3;

    /* renamed from: e */
    public static final int f10062e = 4;

    /* renamed from: f */
    public static final int f10063f = 5;

    /* renamed from: g */
    private static final String f10064g = "MD360CubemapTexture";

    /* renamed from: h */
    private static final int[] f10065h = {34074, 34073, 34070, 34069, 34071, 34072};

    /* renamed from: m */
    private static final int[] f10066m = {1};

    /* renamed from: i */
    private C3408l.AbstractC3418f f10067i;

    /* renamed from: j */
    private boolean f10068j;

    /* renamed from: k */
    private C3384a f10069k;

    /* renamed from: l */
    private AtomicBoolean f10070l = new AtomicBoolean(false);

    /* renamed from: n */
    private int f10071n = 0;

    /* renamed from: com.asha.vrlib.e.b$b */
    /* loaded from: classes2.dex */
    public interface AbstractC3385b {
        /* renamed from: a */
        int mo60737a();

        /* renamed from: a */
        void mo60736a(Bitmap bitmap);
    }

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: e */
    public void mo60727e() {
    }

    public C3381b(C3408l.AbstractC3418f fVar) {
        this.f10067i = fVar;
    }

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: a */
    protected int mo60733a() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i = iArr[0];
        m60742h();
        return i;
    }

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: a */
    public boolean mo60732a(C3328d dVar) {
        if (this.f10070l.get()) {
            this.f10070l.set(false);
            this.f10071n = 0;
            m60742h();
            this.f10068j = false;
        }
        C3384a aVar = this.f10069k;
        int g = m60734g();
        if (!this.f10068j && aVar != null) {
            if (aVar.m60739c()) {
                Bitmap b = aVar.m60740b();
                Log.d(f10064g, "Set texture " + this.f10071n);
                m60746a(g, dVar, b, this.f10071n);
                aVar.m60738d();
                this.f10071n = this.f10071n + 1;
                if (this.f10071n < 6) {
                    m60741i();
                }
            }
            if (this.f10071n >= 6) {
                this.f10068j = true;
                if (this.f10067i != null) {
                    C3325d.m60871b().post(new Runnable() { // from class: com.asha.vrlib.e.b.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C3381b.this.f10067i.m60485a();
                        }
                    });
                }
            }
        }
        if (mo60729c() && g != 0) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(34067, g);
            GLES20.glUniform1i(dVar.m60846d(), 0);
            GLES20.glUniform1iv(dVar.m60842h(), 1, f10066m, 0);
        }
        return true;
    }

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: b */
    public void mo60731b() {
        this.f10070l.set(true);
    }

    /* renamed from: h */
    private void m60742h() {
        C3384a aVar = this.f10069k;
        if (aVar != null) {
            aVar.m60738d();
            this.f10069k = null;
        }
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(3379, iArr, 0);
        this.f10069k = new C3384a(iArr[0]);
        m60741i();
    }

    /* renamed from: i */
    private void m60741i() {
        C3325d.m60871b().post(new Runnable() { // from class: com.asha.vrlib.e.b.2
            @Override // java.lang.Runnable
            public void run() {
                C3381b.this.f10067i.m60484a(C3381b.this.f10069k, C3381b.this.f10071n);
            }
        });
    }

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: c */
    public boolean mo60729c() {
        return this.f10068j;
    }

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: d */
    public void mo60728d() {
        C3384a aVar = this.f10069k;
        if (aVar != null) {
            aVar.m60738d();
            this.f10069k = null;
        }
    }

    /* renamed from: a */
    private void m60746a(int i, C3328d dVar, Bitmap bitmap, int i2) {
        C3327f.m60862a(bitmap, "bitmap can't be null!");
        if (!m60735a(i)) {
            GLES20.glActiveTexture(33984);
            C3323b.m60876a("MD360BitmapTexture glActiveTexture");
            GLES20.glBindTexture(34067, i);
            C3323b.m60876a("MD360BitmapTexture glBindTexture");
            GLES20.glTexParameteri(34067, 10240, 9729);
            GLES20.glTexParameteri(34067, 10241, 9729);
            GLES20.glTexParameteri(34067, 10242, 33071);
            GLES20.glTexParameteri(34067, 10243, 33071);
            GLUtils.texImage2D(f10065h[i2], 0, bitmap, 0);
            C3323b.m60876a("MD360BitmapTexture texImage2D");
            GLES20.glUniform1i(dVar.m60846d(), 0);
            C3323b.m60876a("MD360BitmapTexture textureInThread");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.asha.vrlib.e.b$a */
    /* loaded from: classes2.dex */
    public static class C3384a implements AbstractC3385b {

        /* renamed from: a */
        private SoftReference<Bitmap> f10074a;

        /* renamed from: b */
        private int f10075b;

        public C3384a(int i) {
            this.f10075b = i;
        }

        @Override // com.asha.vrlib.p106e.C3381b.AbstractC3385b
        /* renamed from: a */
        public void mo60736a(Bitmap bitmap) {
            this.f10074a = new SoftReference<>(bitmap);
        }

        @Override // com.asha.vrlib.p106e.C3381b.AbstractC3385b
        /* renamed from: a */
        public int mo60737a() {
            return this.f10075b;
        }

        /* renamed from: b */
        public Bitmap m60740b() {
            SoftReference<Bitmap> softReference = this.f10074a;
            if (softReference != null) {
                return softReference.get();
            }
            return null;
        }

        /* renamed from: c */
        public boolean m60739c() {
            SoftReference<Bitmap> softReference = this.f10074a;
            return (softReference == null || softReference.get() == null) ? false : true;
        }

        /* renamed from: d */
        public void m60738d() {
            SoftReference<Bitmap> softReference = this.f10074a;
            if (softReference != null) {
                softReference.clear();
                this.f10074a = null;
            }
        }
    }
}
