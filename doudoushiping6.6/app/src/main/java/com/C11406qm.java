package com;

import java.io.IOException;

/* compiled from: ۖۖۢۖۢۖۖۢۖۢۖۖۢۢۖۢۢۖۢۖۖۢۖۖۢۖۖۖۢۖ */
/* renamed from: com.qm */
/* loaded from: classes6.dex */
public class C11406qm implements AbstractC3988ci {

    /* renamed from: a */
    public final /* synthetic */ AbstractC3988ci f39059a;

    /* renamed from: b */
    public final /* synthetic */ C3992cm f39060b;

    public C11406qm(C3992cm cmVar, AbstractC3988ci ciVar) {
        this.f39060b = cmVar;
        this.f39059a = ciVar;
    }

    @Override // com.AbstractC3988ci
    /* renamed from: a */
    public void mo26149a(C13445tf tfVar, long j) {
        C8514nA.m42203a(tfVar.f47023b, 0L, j);
        while (true) {
            long j2 = 0;
            if (j > 0) {
                C7957jg jgVar = tfVar.f47022a;
                while (true) {
                    if (j2 >= 65536) {
                        break;
                    }
                    C7957jg jgVar2 = tfVar.f47022a;
                    j2 += jgVar2.f26008c - jgVar2.f26007b;
                    if (j2 >= j) {
                        j2 = j;
                        break;
                    }
                    jgVar = jgVar.f26011f;
                }
                boolean z = false;
                this.f39060b.m57174f();
                try {
                    try {
                        this.f39059a.mo26149a(tfVar, j2);
                        j -= j2;
                        z = true;
                    } catch (IOException e) {
                        C3992cm cmVar = this.f39060b;
                        if (cmVar.m57173g()) {
                            throw cmVar.mo52380a(e);
                        }
                        throw e;
                    }
                } finally {
                    this.f39060b.m57175a(z);
                }
            } else {
                return;
            }
        }
    }

    @Override // com.AbstractC3988ci
    /* renamed from: b */
    public C3991cl mo33664b() {
        return this.f39060b;
    }

    @Override // com.AbstractC3988ci, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f39060b.m57174f();
        try {
            try {
                this.f39059a.close();
                this.f39060b.m57175a(true);
            } catch (IOException e) {
                C3992cm cmVar = this.f39060b;
                if (cmVar.m57173g()) {
                    throw cmVar.mo52380a(e);
                }
            }
        } catch (Throwable th) {
            this.f39060b.m57175a(false);
            throw th;
        }
    }

    @Override // com.AbstractC3988ci, java.io.Flushable
    public void flush() {
        this.f39060b.m57174f();
        try {
            try {
                this.f39059a.flush();
                this.f39060b.m57175a(true);
            } catch (IOException e) {
                C3992cm cmVar = this.f39060b;
                if (cmVar.m57173g()) {
                    throw cmVar.mo52380a(e);
                }
            }
        } catch (Throwable th) {
            this.f39060b.m57175a(false);
            throw th;
        }
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("AsyncTimeout.sink(");
        a.append(this.f39059a);
        a.append(")");
        return a.toString();
    }
}
