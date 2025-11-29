package com.tencent.liteav.beauty.p369b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.basic.p363e.C12445k;
import com.tencent.liteav.basic.p363e.EnumC12444j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.liteav.beauty.b.j */
/* loaded from: classes5.dex */
public class C12519j extends C12431g {

    /* renamed from: r */
    protected List<C12431g> f43062r;

    /* renamed from: s */
    protected List<C12431g> f43063s;

    /* renamed from: t */
    private int[] f43064t;

    /* renamed from: u */
    private int[] f43065u;

    /* renamed from: v */
    private C12431g f43066v;

    /* renamed from: w */
    private final FloatBuffer f43067w;

    /* renamed from: x */
    private final FloatBuffer f43068x;

    /* renamed from: y */
    private final FloatBuffer f43069y;

    public C12519j() {
        this(null);
        this.f42614o = true;
    }

    public C12519j(List<C12431g> list) {
        this.f43063s = new ArrayList();
        this.f43066v = new C12431g();
        this.f42614o = true;
        this.f43062r = list;
        if (this.f43062r == null) {
            this.f43062r = new ArrayList();
        } else {
            m29691s();
        }
        this.f43067w = ByteBuffer.allocateDirect(C12536w.f43144a.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f43067w.put(C12536w.f43144a).position(0);
        this.f43068x = ByteBuffer.allocateDirect(C12445k.f42668a.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f43068x.put(C12445k.f42668a).position(0);
        float[] a = C12445k.m29993a(EnumC12444j.NORMAL, false, true);
        this.f43069y = ByteBuffer.allocateDirect(a.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f43069y.put(a).position(0);
    }

    /* renamed from: a */
    public void m29694a(C12431g gVar) {
        if (gVar != null) {
            this.f43062r.add(gVar);
            m29691s();
        }
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        boolean a = super.mo28323a();
        if (a) {
            for (C12431g gVar : this.f43062r) {
                gVar.mo29655c();
                if (!gVar.m30016n()) {
                    break;
                }
            }
            a = this.f43066v.mo29655c();
        }
        return a && GLES20.glGetError() == 0;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: b */
    public void mo29295b() {
        super.mo29295b();
        for (C12431g gVar : this.f43062r) {
            gVar.mo28353e();
        }
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: f */
    public void mo29693f() {
        super.mo29693f();
        int[] iArr = this.f43065u;
        if (iArr != null) {
            GLES20.glDeleteTextures(2, iArr, 0);
            this.f43065u = null;
        }
        int[] iArr2 = this.f43064t;
        if (iArr2 != null) {
            GLES20.glDeleteFramebuffers(2, iArr2, 0);
            this.f43064t = null;
        }
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28335a(int i, int i2) {
        if (!(this.f42604e == i && this.f42605f == i2)) {
            if (this.f43064t != null) {
                mo29693f();
            }
            super.mo28335a(i, i2);
            int size = this.f43063s.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.f43063s.get(i3).mo28335a(i, i2);
            }
            this.f43066v.mo28335a(i, i2);
            List<C12431g> list = this.f43063s;
            if (list != null && list.size() > 0) {
                this.f43063s.size();
                this.f43064t = new int[2];
                this.f43065u = new int[2];
                for (int i4 = 0; i4 < 2; i4++) {
                    GLES20.glGenFramebuffers(1, this.f43064t, i4);
                    GLES20.glGenTextures(1, this.f43065u, i4);
                    GLES20.glBindTexture(3553, this.f43065u[i4]);
                    GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
                    GLES20.glTexParameterf(3553, 10240, 9729.0f);
                    GLES20.glTexParameterf(3553, 10241, 9729.0f);
                    GLES20.glTexParameterf(3553, 10242, 33071.0f);
                    GLES20.glTexParameterf(3553, 10243, 33071.0f);
                    GLES20.glBindFramebuffer(36160, this.f43064t[i4]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.f43065u[i4], 0);
                    GLES20.glBindTexture(3553, 0);
                    GLES20.glBindFramebuffer(36160, 0);
                }
            }
        }
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public int mo28357a(int i, int i2, int i3) {
        int size = this.f43063s.size();
        m30019k();
        int i4 = i;
        boolean z = false;
        for (int i5 = 0; i5 < size; i5++) {
            C12431g gVar = this.f43063s.get(i5);
            if (z) {
                i4 = gVar.mo28357a(i4, i2, i3);
            } else {
                i4 = gVar.mo28357a(i4, this.f43064t[0], this.f43065u[0]);
            }
            z = !z;
        }
        if (z) {
            this.f43066v.mo28357a(i4, i2, i3);
        }
        return i3;
    }

    /* renamed from: r */
    public List<C12431g> m29692r() {
        return this.f43063s;
    }

    /* renamed from: s */
    public void m29691s() {
        if (this.f43062r != null) {
            this.f43063s.clear();
            for (C12431g gVar : this.f43062r) {
                if (gVar instanceof C12519j) {
                    C12519j jVar = (C12519j) gVar;
                    jVar.m29691s();
                    List<C12431g> r = jVar.m29692r();
                    if (r != null && !r.isEmpty()) {
                        this.f43063s.addAll(r);
                    }
                } else {
                    this.f43063s.add(gVar);
                }
            }
        }
    }
}
