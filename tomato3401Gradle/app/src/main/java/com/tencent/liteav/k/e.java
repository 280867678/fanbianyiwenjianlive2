package com.tencent.liteav.k;

import android.util.Log;
import com.tencent.liteav.beauty.b.h;
import com.tencent.liteav.beauty.c;
import com.tencent.liteav.k.n;

/* compiled from: TXCGPUGhostShadowFilter.java */
/* loaded from: classes3.dex */
public class e {
    private static String c = "GhostShadow";

    /* renamed from: b  reason: collision with root package name */
    private h f1236b = null;

    /* renamed from: a  reason: collision with root package name */
    n.f f1235a = null;
    private c d = null;
    private int e = 0;
    private int f = 0;

    public boolean a(int i, int i2) {
        this.e = i;
        this.f = i2;
        return c(i, i2);
    }

    private boolean c(int i, int i2) {
        if (this.f1236b == null) {
            this.f1236b = new h();
            this.f1236b.a(true);
            if (!this.f1236b.c()) {
                Log.e(c, "mDissolveBlendFilter init Failed!");
                return false;
            }
        }
        h hVar = this.f1236b;
        if (hVar != null) {
            hVar.a(i, i2);
        }
        if (this.d == null) {
            this.d = new c();
            if (!this.d.a(i, i2)) {
                Log.e(c, "mDissolveBlendFilter init Failed!");
                return false;
            }
        }
        c cVar = this.d;
        if (cVar != null) {
            cVar.b(i, i2);
        }
        return true;
    }

    private void b() {
        h hVar = this.f1236b;
        if (hVar != null) {
            hVar.e();
            this.f1236b = null;
        }
        c cVar = this.d;
        if (cVar != null) {
            cVar.b();
            this.d = null;
        }
    }

    public void a(n.f fVar) {
        this.f1235a = fVar;
        if (fVar == null) {
            Log.i(c, "GhostShadowParam is null, reset list");
            c cVar = this.d;
            if (cVar != null) {
                cVar.a();
            }
        }
    }

    public int a(int i) {
        int i2;
        if (!a(this.f1235a, this.e, this.f)) {
            return i;
        }
        c cVar = this.d;
        if (cVar == null || (i2 = cVar.a(i)) <= 0) {
            i2 = i;
        }
        h hVar = this.f1236b;
        return hVar != null ? hVar.c(i, i2) : i;
    }

    private boolean a(n.f fVar, int i, int i2) {
        if (fVar == null) {
            return false;
        }
        c cVar = this.d;
        if (cVar == null) {
            return true;
        }
        cVar.b(fVar.f1257a);
        return true;
    }

    public void b(int i, int i2) {
        c(i, i2);
    }

    public void a() {
        b();
    }
}
