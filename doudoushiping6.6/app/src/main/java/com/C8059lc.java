package com;

import arm.tg;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ۖۢۖۖۖۢۢۖۖۖۢۖۖۢۖۖۖۖۢۖۖۢۖۖۢۢۢۢۢۢ */
/* renamed from: com.lc */
/* loaded from: classes6.dex */
public final class C8059lc extends C7606hq {

    /* renamed from: m */
    public static final Writer f26204m = new C8058lb();

    /* renamed from: n */
    public static final C11496sW f26205n = new C11496sW("closed");

    /* renamed from: k */
    public String f26207k;

    /* renamed from: j */
    public final List<tg> f26206j = new ArrayList();

    /* renamed from: l */
    public AbstractC8512mz f26208l = C11372qE.f38928a;

    public C8059lc() {
        super(f26204m);
    }

    @Override // com.C7606hq
    /* renamed from: a */
    public C7606hq mo43529a(boolean z) {
        m43532a(new C11496sW(Boolean.valueOf(z)));
        return this;
    }

    /* renamed from: a */
    public final void m43532a(AbstractC8512mz mzVar) {
        if (this.f26207k != null) {
            if (mzVar != null) {
                if (!(mzVar instanceof C11372qE) || this.f25367g) {
                    ((C11464rr) mo43520p()).f39215a.put(this.f26207k, mzVar);
                }
                this.f26207k = null;
                return;
            }
            throw null;
        } else if (this.f26206j.isEmpty()) {
            this.f26208l = mzVar;
        } else {
            AbstractC8512mz p = mo43520p();
            if (p instanceof C8084mA) {
                C8084mA mAVar = (C8084mA) p;
                if (mAVar != null) {
                    if (mzVar == null) {
                        mzVar = C11372qE.f38928a;
                    }
                    mAVar.f26295a.add(mzVar);
                    return;
                }
                throw null;
            }
            throw new IllegalStateException();
        }
    }

    @Override // com.C7606hq
    /* renamed from: b */
    public C7606hq mo43528b(String str) {
        if (this.f26206j.isEmpty() || this.f26207k != null) {
            throw new IllegalStateException();
        } else if (mo43520p() instanceof C11464rr) {
            this.f26207k = str;
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // com.C7606hq, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f26206j.isEmpty()) {
            this.f26206j.add(f26205n);
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // com.C7606hq
    /* renamed from: d */
    public C7606hq mo43527d(String str) {
        if (str == null) {
            m43532a(C11372qE.f38928a);
            return this;
        }
        m43532a(new C11496sW(str));
        return this;
    }

    @Override // com.C7606hq
    /* renamed from: e */
    public C7606hq mo43526e(long j) {
        m43532a(new C11496sW(Long.valueOf(j)));
        return this;
    }

    @Override // com.C7606hq, java.io.Flushable
    public void flush() {
    }

    @Override // com.C7606hq
    /* renamed from: k */
    public C7606hq mo43525k() {
        tg mAVar = new C8084mA();
        m43532a((AbstractC8512mz) mAVar);
        this.f26206j.add(mAVar);
        return this;
    }

    @Override // com.C7606hq
    /* renamed from: l */
    public C7606hq mo43524l() {
        tg rrVar = new C11464rr();
        m43532a((AbstractC8512mz) rrVar);
        this.f26206j.add(rrVar);
        return this;
    }

    @Override // com.C7606hq
    /* renamed from: m */
    public C7606hq mo43523m() {
        if (this.f26206j.isEmpty() || this.f26207k != null) {
            throw new IllegalStateException();
        } else if (mo43520p() instanceof C8084mA) {
            List<tg> list = this.f26206j;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // com.C7606hq
    /* renamed from: n */
    public C7606hq mo43522n() {
        if (this.f26206j.isEmpty() || this.f26207k != null) {
            throw new IllegalStateException();
        } else if (mo43520p() instanceof C11464rr) {
            List<tg> list = this.f26206j;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // com.C7606hq
    /* renamed from: o */
    public C7606hq mo43521o() {
        m43532a(C11372qE.f38928a);
        return this;
    }

    @Override // com.C7606hq
    /* renamed from: p */
    public final AbstractC8512mz mo43520p() {
        List<tg> list = this.f26206j;
        return list.get(list.size() - 1);
    }

    @Override // com.C7606hq
    /* renamed from: a */
    public C7606hq mo43531a(Boolean bool) {
        if (bool == null) {
            m43532a(C11372qE.f38928a);
            return this;
        }
        m43532a(new C11496sW(bool));
        return this;
    }

    @Override // com.C7606hq
    /* renamed from: a */
    public C7606hq mo43530a(Number number) {
        if (number == null) {
            m43532a(C11372qE.f38928a);
            return this;
        }
        if (!this.f25365e) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m43532a(new C11496sW(number));
        return this;
    }
}
