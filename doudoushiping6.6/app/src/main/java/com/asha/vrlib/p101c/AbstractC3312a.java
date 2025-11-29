package com.asha.vrlib.p101c;

import android.content.Context;
import android.opengl.GLES20;
import android.util.SparseArray;
import com.asha.vrlib.C3328d;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* renamed from: com.asha.vrlib.c.a */
/* loaded from: classes2.dex */
public abstract class AbstractC3312a {

    /* renamed from: a */
    private static final int f9888a = 3;

    /* renamed from: b */
    private static final int f9889b = 2;

    /* renamed from: c */
    private ShortBuffer f9890c;

    /* renamed from: d */
    private int f9891d;

    /* renamed from: e */
    private SparseArray<FloatBuffer> f9892e = new SparseArray<>(2);

    /* renamed from: f */
    private SparseArray<FloatBuffer> f9893f = new SparseArray<>(2);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract void mo60455a(Context context);

    /* renamed from: a */
    public void mo60893a(C3328d dVar, int i) {
        FloatBuffer b = m60904b(i);
        if (b != null) {
            b.position(0);
            int e = dVar.m60845e();
            GLES20.glVertexAttribPointer(e, 3, 5126, false, 0, (Buffer) b);
            GLES20.glEnableVertexAttribArray(e);
        }
    }

    /* renamed from: b */
    public void mo60899b(C3328d dVar, int i) {
        FloatBuffer c = mo60463c(i);
        if (c != null) {
            c.position(0);
            int i2 = dVar.m60841i();
            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 0, (Buffer) c);
            GLES20.glEnableVertexAttribArray(i2);
        }
    }

    /* renamed from: a */
    public int m60909a() {
        return this.f9891d;
    }

    /* renamed from: a */
    public void m60908a(int i) {
        this.f9891d = i;
    }

    /* renamed from: b */
    public FloatBuffer m60904b(int i) {
        return this.f9893f.get(i);
    }

    /* renamed from: a */
    public void m60907a(int i, FloatBuffer floatBuffer) {
        this.f9893f.put(i, floatBuffer);
    }

    /* renamed from: c */
    public FloatBuffer mo60463c(int i) {
        return this.f9892e.get(i);
    }

    /* renamed from: b */
    public void m60903b(int i, FloatBuffer floatBuffer) {
        this.f9892e.put(i, floatBuffer);
    }

    /* renamed from: b */
    public ShortBuffer m60905b() {
        return this.f9890c;
    }

    /* renamed from: a */
    public void m60906a(ShortBuffer shortBuffer) {
        this.f9890c = shortBuffer;
    }

    /* renamed from: c */
    public void m60902c() {
        if (m60905b() != null) {
            m60905b().position(0);
            GLES20.glDrawElements(4, m60909a(), 5123, m60905b());
            return;
        }
        GLES20.glDrawArrays(4, 0, m60909a());
    }
}
