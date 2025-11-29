package com.tencent.liteav.beauty.p369b;

import android.util.Log;
import com.tencent.liteav.p380k.C12792f;
import com.tencent.liteav.p380k.C12802n;

/* renamed from: com.tencent.liteav.beauty.b.o */
/* loaded from: classes5.dex */
public class C12525o {

    /* renamed from: e */
    private static String f43085e = "GridShape";

    /* renamed from: a */
    private C12792f f43086a = null;

    /* renamed from: b */
    private C12511e f43087b = null;

    /* renamed from: c */
    private C12538x f43088c = null;

    /* renamed from: d */
    private C12493aa f43089d = null;

    /* renamed from: f */
    private int f43090f = 0;

    /* renamed from: g */
    private int f43091g = 0;

    /* renamed from: h */
    private C12802n.C12806c f43092h = null;

    /* renamed from: a */
    public boolean m29679a(int i, int i2) {
        return m29675c(i, i2);
    }

    /* renamed from: c */
    private boolean m29675c(int i, int i2) {
        if (this.f43086a == null) {
            this.f43086a = new C12792f();
            this.f43086a.mo28355a(true);
            if (!this.f43086a.mo29655c()) {
                Log.e(f43085e, "mDissolveBlendFilter init Failed!");
                return false;
            }
        }
        C12792f fVar = this.f43086a;
        if (fVar != null) {
            fVar.mo28335a(i, i2);
        }
        if (this.f43087b == null) {
            this.f43087b = new C12511e();
            this.f43087b.mo28355a(true);
            if (!this.f43087b.mo29655c()) {
                Log.e(f43085e, "mDissolveBlendFilter init Failed!");
                return false;
            }
        }
        C12511e eVar = this.f43087b;
        if (eVar != null) {
            eVar.mo28335a(i, i2);
        }
        if (this.f43088c == null) {
            this.f43088c = new C12538x();
            this.f43088c.mo28355a(true);
            if (!this.f43088c.mo29655c()) {
                Log.e(f43085e, "mRotateScaleFilter init Failed!");
                return false;
            }
        }
        C12538x xVar = this.f43088c;
        if (xVar != null) {
            xVar.mo28335a(i, i2);
        }
        return true;
    }

    /* renamed from: b */
    private void m29677b() {
        C12792f fVar = this.f43086a;
        if (fVar != null) {
            fVar.mo28353e();
            this.f43086a = null;
        }
        C12511e eVar = this.f43087b;
        if (eVar != null) {
            eVar.mo28353e();
            this.f43087b = null;
        }
        C12538x xVar = this.f43088c;
        if (xVar != null) {
            xVar.mo28353e();
            this.f43088c = null;
        }
    }

    /* renamed from: a */
    public void m29678a(C12802n.C12806c cVar) {
        this.f43092h = cVar;
        C12792f fVar = this.f43086a;
        if (fVar != null) {
            fVar.m28344a(this.f43092h);
        }
        C12538x xVar = this.f43088c;
        if (xVar != null) {
            xVar.m29650a(this.f43092h.f44572d);
        }
        C12511e eVar = this.f43087b;
        if (eVar != null) {
            eVar.m29703a(this.f43092h.f44577i);
            this.f43087b.m29701b(this.f43092h.f44576h);
        }
    }

    /* renamed from: b */
    public void m29676b(int i, int i2) {
        if (i != this.f43090f || i2 != this.f43091g) {
            m29675c(i, i2);
        }
    }

    /* renamed from: a */
    public int m29680a(int i) {
        if (this.f43092h == null) {
            return i;
        }
        C12792f fVar = this.f43086a;
        if (fVar != null) {
            i = fVar.mo29296a(i);
        }
        C12538x xVar = this.f43088c;
        if (xVar != null) {
            i = xVar.mo29296a(i);
        }
        C12511e eVar = this.f43087b;
        return eVar != null ? eVar.mo29296a(i) : i;
    }

    /* renamed from: a */
    public void m29681a() {
        m29677b();
    }
}
