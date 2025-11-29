package com;

import java.io.IOException;

/* compiled from: ۢۖۢۢۢۢۖۢۢۖۢۢۖۢۢۢۖۢۢۖۢۢۖۖۖۢۢۖۖۢ */
/* renamed from: com.qV */
/* loaded from: classes6.dex */
public class C11389qV implements AbstractC2608ak {

    /* renamed from: a */
    public final /* synthetic */ AbstractC2608ak f38990a;

    /* renamed from: b */
    public final /* synthetic */ C3992cm f38991b;

    public C11389qV(C3992cm cmVar, AbstractC2608ak akVar) {
        this.f38991b = cmVar;
        this.f38990a = akVar;
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public long mo26140b(C13445tf tfVar, long j) {
        this.f38991b.m57174f();
        try {
            try {
                long b = this.f38990a.mo26140b(tfVar, j);
                this.f38991b.m57175a(true);
                return b;
            } catch (IOException e) {
                C3992cm cmVar = this.f38991b;
                if (!cmVar.m57173g()) {
                    throw e;
                }
                throw cmVar.mo52380a(e);
            }
        } catch (Throwable th) {
            this.f38991b.m57175a(false);
            throw th;
        }
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public C3991cl mo26143b() {
        return this.f38991b;
    }

    @Override // com.AbstractC2608ak, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            try {
                this.f38990a.close();
                this.f38991b.m57175a(true);
            } catch (IOException e) {
                C3992cm cmVar = this.f38991b;
                if (cmVar.m57173g()) {
                    throw cmVar.mo52380a(e);
                }
            }
        } catch (Throwable th) {
            this.f38991b.m57175a(false);
            throw th;
        }
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("AsyncTimeout.source(");
        a.append(this.f38990a);
        a.append(")");
        return a.toString();
    }
}
