package com.tencent.liteav.beauty.b;

import android.util.Log;
import com.tencent.liteav.k.f;
import com.tencent.liteav.k.n;

/* compiled from: TXCGPUGridShapeFilter.java */
/* loaded from: classes3.dex */
public class o {
    private static String e = "GridShape";

    /* renamed from: a  reason: collision with root package name */
    private f f914a = null;

    /* renamed from: b  reason: collision with root package name */
    private e f915b = null;
    private x c = null;
    private aa d = null;
    private int f = 0;
    private int g = 0;
    private n.c h = null;

    public boolean a(int i, int i2) {
        return c(i, i2);
    }

    private boolean c(int i, int i2) {
        if (this.f914a == null) {
            this.f914a = new f();
            this.f914a.a(true);
            if (!this.f914a.c()) {
                Log.e(e, "mDissolveBlendFilter init Failed!");
                return false;
            }
        }
        f fVar = this.f914a;
        if (fVar != null) {
            fVar.a(i, i2);
        }
        if (this.f915b == null) {
            this.f915b = new e();
            this.f915b.a(true);
            if (!this.f915b.c()) {
                Log.e(e, "mDissolveBlendFilter init Failed!");
                return false;
            }
        }
        e eVar = this.f915b;
        if (eVar != null) {
            eVar.a(i, i2);
        }
        if (this.c == null) {
            this.c = new x();
            this.c.a(true);
            if (!this.c.c()) {
                Log.e(e, "mRotateScaleFilter init Failed!");
                return false;
            }
        }
        x xVar = this.c;
        if (xVar != null) {
            xVar.a(i, i2);
        }
        return true;
    }

    private void b() {
        f fVar = this.f914a;
        if (fVar != null) {
            fVar.e();
            this.f914a = null;
        }
        e eVar = this.f915b;
        if (eVar != null) {
            eVar.e();
            this.f915b = null;
        }
        x xVar = this.c;
        if (xVar != null) {
            xVar.e();
            this.c = null;
        }
    }

    public void a(n.c cVar) {
        this.h = cVar;
        f fVar = this.f914a;
        if (fVar != null) {
            fVar.a(this.h);
        }
        x xVar = this.c;
        if (xVar != null) {
            xVar.a(this.h.d);
        }
        e eVar = this.f915b;
        if (eVar != null) {
            eVar.a(this.h.i);
            this.f915b.b(this.h.h);
        }
    }

    public void b(int i, int i2) {
        if (i != this.f || i2 != this.g) {
            c(i, i2);
        }
    }

    public int a(int i) {
        if (this.h == null) {
            return i;
        }
        f fVar = this.f914a;
        if (fVar != null) {
            i = fVar.a(i);
        }
        x xVar = this.c;
        if (xVar != null) {
            i = xVar.a(i);
        }
        e eVar = this.f915b;
        return eVar != null ? eVar.a(i) : i;
    }

    public void a() {
        b();
    }
}
