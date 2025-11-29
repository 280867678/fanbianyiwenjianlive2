package com.asha.vrlib.p106e;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import com.asha.vrlib.C3328d;
import com.asha.vrlib.C3408l;
import com.asha.vrlib.common.C3323b;

/* renamed from: com.asha.vrlib.e.d */
/* loaded from: classes2.dex */
public class C3387d extends AbstractC3386c {

    /* renamed from: e */
    private static final int[] f10079e = {1};

    /* renamed from: a */
    private Surface f10080a;

    /* renamed from: b */
    private SurfaceTexture f10081b;

    /* renamed from: c */
    private C3408l.AbstractC3425m f10082c;

    /* renamed from: d */
    private float[] f10083d = new float[16];

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: c */
    public boolean mo60729c() {
        return true;
    }

    public C3387d(C3408l.AbstractC3425m mVar) {
        this.f10082c = mVar;
    }

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: e */
    public void mo60727e() {
        this.f10082c = null;
    }

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: f */
    public void mo60726f() {
        super.mo60726f();
        int g = m60734g();
        if (!m60735a(g)) {
            m60730b(g);
        }
    }

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: d */
    public void mo60728d() {
        SurfaceTexture surfaceTexture = this.f10081b;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        this.f10081b = null;
        Surface surface = this.f10080a;
        if (surface != null) {
            surface.release();
        }
        this.f10080a = null;
    }

    /* renamed from: b */
    private void m60730b(int i) {
        if (this.f10081b == null) {
            this.f10081b = new SurfaceTexture(i);
            this.f10080a = new Surface(this.f10081b);
            C3408l.AbstractC3425m mVar = this.f10082c;
            if (mVar != null) {
                mVar.mo36969a(this.f10080a);
            }
        }
    }

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: a */
    protected int mo60733a() {
        int[] iArr = new int[1];
        GLES20.glActiveTexture(33984);
        GLES20.glGenTextures(1, iArr, 0);
        C3323b.m60876a("Texture generate");
        GLES20.glBindTexture(36197, iArr[0]);
        C3323b.m60876a("Texture bind");
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        return iArr[0];
    }

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: a */
    public boolean mo60732a(C3328d dVar) {
        SurfaceTexture surfaceTexture;
        if (m60735a(m60734g()) || (surfaceTexture = this.f10081b) == null) {
            return false;
        }
        surfaceTexture.updateTexImage();
        this.f10081b.getTransformMatrix(this.f10083d);
        GLES20.glUniform1iv(dVar.m60843g(), 1, f10079e, 0);
        GLES20.glUniformMatrix4fv(dVar.m60844f(), 1, false, this.f10083d, 0);
        return true;
    }

    @Override // com.asha.vrlib.p106e.AbstractC3386c
    /* renamed from: b */
    public void mo60731b() {
        C3408l.AbstractC3425m mVar;
        Surface surface = this.f10080a;
        if (surface != null && (mVar = this.f10082c) != null) {
            mVar.mo36969a(surface);
        }
    }
}
