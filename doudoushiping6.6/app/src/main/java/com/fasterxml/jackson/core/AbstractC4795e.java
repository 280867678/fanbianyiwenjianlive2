package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.p168io.C4814a;
import kotlin.text.C19749ac;
import org.slf4j.AbstractC21529c;

/* renamed from: com.fasterxml.jackson.core.e */
/* loaded from: classes3.dex */
public abstract class AbstractC4795e {

    /* renamed from: a */
    protected static final int f14251a = 0;

    /* renamed from: b */
    protected static final int f14252b = 1;

    /* renamed from: c */
    protected static final int f14253c = 2;

    /* renamed from: d */
    protected int f14254d;

    /* renamed from: e */
    protected int f14255e;

    /* renamed from: a */
    public abstract AbstractC4795e mo52526a();

    /* renamed from: a */
    public void mo52524a(Object obj) {
    }

    /* renamed from: k */
    public abstract String mo52522k();

    /* renamed from: m */
    public Object mo52520m() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4795e() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4795e(AbstractC4795e eVar) {
        this.f14254d = eVar.f14254d;
        this.f14255e = eVar.f14255e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4795e(int i, int i2) {
        this.f14254d = i;
        this.f14255e = i2;
    }

    /* renamed from: b */
    public final boolean m54244b() {
        return this.f14254d == 1;
    }

    /* renamed from: c */
    public final boolean m54242c() {
        return this.f14254d == 0;
    }

    /* renamed from: d */
    public final boolean m54241d() {
        return this.f14254d == 2;
    }

    @Deprecated
    /* renamed from: e */
    public final String m54240e() {
        int i = this.f14254d;
        return i != 0 ? i != 1 ? i != 2 ? "?" : "OBJECT" : "ARRAY" : AbstractC21529c.f66674a;
    }

    /* renamed from: f */
    public String m54239f() {
        int i = this.f14254d;
        return i != 0 ? i != 1 ? i != 2 ? "?" : "Object" : "Array" : "root";
    }

    /* renamed from: g */
    public final int m54238g() {
        return this.f14255e + 1;
    }

    /* renamed from: h */
    public final int m54237h() {
        int i = this.f14255e;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    /* renamed from: i */
    public boolean m54236i() {
        return this.f14255e >= 0;
    }

    /* renamed from: j */
    public boolean m54235j() {
        int i = this.f14254d;
        if (i == 2) {
            return mo52521l();
        }
        if (i == 1) {
            return m54236i();
        }
        return false;
    }

    /* renamed from: l */
    public boolean mo52521l() {
        return mo52522k() != null;
    }

    /* renamed from: n */
    public C4781d m54234n() {
        return C4781d.m54666a(this, false);
    }

    /* renamed from: a */
    public C4781d m54245a(boolean z) {
        return C4781d.m54666a(this, z);
    }

    /* renamed from: b */
    public JsonLocation mo54243b(Object obj) {
        return JsonLocation.f13921NA;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        int i = this.f14254d;
        if (i == 0) {
            sb.append("/");
        } else if (i != 1) {
            sb.append('{');
            String k = mo52522k();
            if (k != null) {
                sb.append(C19749ac.f60351a);
                C4814a.m54128a(sb, k);
                sb.append(C19749ac.f60351a);
            } else {
                sb.append('?');
            }
            sb.append('}');
        } else {
            sb.append('[');
            sb.append(m54237h());
            sb.append(']');
        }
        return sb.toString();
    }
}
