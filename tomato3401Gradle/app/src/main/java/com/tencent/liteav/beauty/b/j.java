package com.tencent.liteav.beauty.b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.e.g;
import com.tencent.liteav.basic.e.k;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TXCGPUFilterGroup.java */
/* loaded from: classes3.dex */
public class j extends g {
    protected List<g> r;
    protected List<g> s;
    private int[] t;
    private int[] u;
    private g v;
    private final FloatBuffer w;
    private final FloatBuffer x;
    private final FloatBuffer y;

    public j() {
        this(null);
        this.o = true;
    }

    public j(List<g> list) {
        this.s = new ArrayList();
        this.v = new g();
        this.o = true;
        this.r = list;
        if (this.r == null) {
            this.r = new ArrayList();
        } else {
            s();
        }
        this.w = ByteBuffer.allocateDirect(w.f922a.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.w.put(w.f922a).position(0);
        this.x = ByteBuffer.allocateDirect(k.f845a.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.x.put(k.f845a).position(0);
        float[] a2 = k.a(com.tencent.liteav.basic.e.j.NORMAL, false, true);
        this.y = ByteBuffer.allocateDirect(a2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.y.put(a2).position(0);
    }

    public void a(g gVar) {
        if (gVar != null) {
            this.r.add(gVar);
            s();
        }
    }

    @Override // com.tencent.liteav.basic.e.g
    public boolean a() {
        boolean a2 = super.a();
        if (a2) {
            for (g gVar : this.r) {
                gVar.c();
                if (!gVar.n()) {
                    break;
                }
            }
            a2 = this.v.c();
        }
        return a2 && GLES20.glGetError() == 0;
    }

    @Override // com.tencent.liteav.basic.e.g
    public void b() {
        super.b();
        for (g gVar : this.r) {
            gVar.e();
        }
    }

    @Override // com.tencent.liteav.basic.e.g
    public void f() {
        super.f();
        int[] iArr = this.u;
        if (iArr != null) {
            GLES20.glDeleteTextures(2, iArr, 0);
            this.u = null;
        }
        int[] iArr2 = this.t;
        if (iArr2 != null) {
            GLES20.glDeleteFramebuffers(2, iArr2, 0);
            this.t = null;
        }
    }

    @Override // com.tencent.liteav.basic.e.g
    public void a(int i, int i2) {
        if (!(this.e == i && this.f == i2)) {
            if (this.t != null) {
                f();
            }
            super.a(i, i2);
            int size = this.s.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.s.get(i3).a(i, i2);
            }
            this.v.a(i, i2);
            List<g> list = this.s;
            if (list != null && list.size() > 0) {
                this.s.size();
                this.t = new int[2];
                this.u = new int[2];
                for (int i4 = 0; i4 < 2; i4++) {
                    GLES20.glGenFramebuffers(1, this.t, i4);
                    GLES20.glGenTextures(1, this.u, i4);
                    GLES20.glBindTexture(3553, this.u[i4]);
                    GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
                    GLES20.glTexParameterf(3553, 10240, 9729.0f);
                    GLES20.glTexParameterf(3553, 10241, 9729.0f);
                    GLES20.glTexParameterf(3553, 10242, 33071.0f);
                    GLES20.glTexParameterf(3553, 10243, 33071.0f);
                    GLES20.glBindFramebuffer(36160, this.t[i4]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.u[i4], 0);
                    GLES20.glBindTexture(3553, 0);
                    GLES20.glBindFramebuffer(36160, 0);
                }
            }
        }
    }

    @Override // com.tencent.liteav.basic.e.g
    public int a(int i, int i2, int i3) {
        int size = this.s.size();
        k();
        int i4 = i;
        boolean z = false;
        for (int i5 = 0; i5 < size; i5++) {
            g gVar = this.s.get(i5);
            if (z) {
                i4 = gVar.a(i4, i2, i3);
            } else {
                i4 = gVar.a(i4, this.t[0], this.u[0]);
            }
            z = !z;
        }
        if (z) {
            this.v.a(i4, i2, i3);
        }
        return i3;
    }

    public List<g> r() {
        return this.s;
    }

    public void s() {
        if (this.r != null) {
            this.s.clear();
            for (g gVar : this.r) {
                if (gVar instanceof j) {
                    j jVar = (j) gVar;
                    jVar.s();
                    List<g> r = jVar.r();
                    if (r != null && !r.isEmpty()) {
                        this.s.addAll(r);
                    }
                } else {
                    this.s.add(gVar);
                }
            }
        }
    }
}
