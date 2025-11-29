package com.asha.vrlib.p106e;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.asha.vrlib.C3328d;
import com.asha.vrlib.C3408l;
import com.asha.vrlib.common.C3323b;
import com.asha.vrlib.common.C3325d;
import com.asha.vrlib.common.C3327f;
import java.lang.ref.SoftReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.asha.vrlib.e.a */
/* loaded from: classes2.dex */
public class C3377a extends AbstractC3386c {

    /* renamed from: a */
    private static final String f10049a = "MD360BitmapTexture";

    /* renamed from: b */
    private C3408l.AbstractC3417e f10050b;

    /* renamed from: c */
    private boolean f10051c;

    /* renamed from: d */
    private C3379a f10052d;

    /* renamed from: e */
    private AtomicBoolean f10053e = new AtomicBoolean(false);

    /* renamed from: com.asha.vrlib.e.a$b */
    /* loaded from: classes2.dex */
    public interface AbstractC3380b {
        /* renamed from: a */
        int mo60748a();

        /* renamed from: a */
        void mo60747a(Bitmap bitmap);
    }

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: e */
    public void mo60727e() {
    }

    public C3377a(C3408l.AbstractC3417e eVar) {
        this.f10050b = eVar;
    }

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: a */
    protected int mo60733a() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i = iArr[0];
        m60752h();
        return i;
    }

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: a */
    public boolean mo60732a(C3328d dVar) {
        if (this.f10053e.get()) {
            m60752h();
            this.f10053e.set(false);
        }
        C3379a aVar = this.f10052d;
        int g = m60734g();
        if (aVar != null && aVar.m60750c()) {
            m60764a(g, dVar, aVar.m60751b());
            aVar.m60749d();
            this.f10051c = true;
        }
        if (mo60729c() && g != 0) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, g);
            GLES20.glUniform1i(dVar.m60846d(), 0);
        }
        return true;
    }

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: b */
    public void mo60731b() {
        this.f10053e.set(true);
    }

    /* renamed from: h */
    private void m60752h() {
        C3379a aVar = this.f10052d;
        if (aVar != null) {
            aVar.m60749d();
            this.f10052d = null;
        }
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(3379, iArr, 0);
        final C3379a aVar2 = new C3379a(iArr[0]);
        this.f10052d = aVar2;
        C3325d.m60871b().post(new Runnable() { // from class: com.asha.vrlib.e.a.1
            @Override // java.lang.Runnable
            public void run() {
                C3377a.this.f10050b.mo60428a(aVar2);
            }
        });
    }

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: c */
    public boolean mo60729c() {
        return this.f10051c;
    }

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: d */
    public void mo60728d() {
        C3379a aVar = this.f10052d;
        if (aVar != null) {
            aVar.m60749d();
            this.f10052d = null;
        }
    }

    /* renamed from: a */
    private void m60764a(int i, C3328d dVar, Bitmap bitmap) {
        C3327f.m60862a(bitmap, "bitmap can't be null!");
        if (!m60735a(i)) {
            GLES20.glActiveTexture(33984);
            C3323b.m60876a("MD360BitmapTexture glActiveTexture");
            GLES20.glBindTexture(3553, i);
            C3323b.m60876a("MD360BitmapTexture glBindTexture");
            GLES20.glTexParameteri(3553, 10241, 9728);
            GLES20.glTexParameteri(3553, 10240, 9728);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
            C3323b.m60876a("MD360BitmapTexture texImage2D");
            GLES20.glUniform1i(dVar.m60846d(), 0);
            C3323b.m60876a("MD360BitmapTexture textureInThread");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.asha.vrlib.e.a$a */
    /* loaded from: classes2.dex */
    public static class C3379a implements AbstractC3380b {

        /* renamed from: a */
        private SoftReference<Bitmap> f10056a;

        /* renamed from: b */
        private int f10057b;

        public C3379a(int i) {
            this.f10057b = i;
        }

        @Override // com.asha.vrlib.p106e.C3377a.AbstractC3380b
        /* renamed from: a */
        public void mo60747a(Bitmap bitmap) {
            m60749d();
            this.f10056a = new SoftReference<>(bitmap);
        }

        @Override // com.asha.vrlib.p106e.C3377a.AbstractC3380b
        /* renamed from: a */
        public int mo60748a() {
            return this.f10057b;
        }

        /* renamed from: b */
        public Bitmap m60751b() {
            SoftReference<Bitmap> softReference = this.f10056a;
            if (softReference != null) {
                return softReference.get();
            }
            return null;
        }

        /* renamed from: c */
        public boolean m60750c() {
            SoftReference<Bitmap> softReference = this.f10056a;
            return (softReference == null || softReference.get() == null) ? false : true;
        }

        /* renamed from: d */
        public void m60749d() {
            SoftReference<Bitmap> softReference = this.f10056a;
            if (softReference != null) {
                softReference.clear();
            }
            this.f10056a = null;
        }
    }
}
