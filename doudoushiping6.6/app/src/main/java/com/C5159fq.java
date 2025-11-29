package com;

import java.io.OutputStream;

/* compiled from: ۢۢۢۖۢۖۢۢۖۖۢۖۖۢۖۢۖۢۢۢۢۖۖۢۖۢۢۖۖۖ */
/* renamed from: com.fq */
/* loaded from: classes6.dex */
public final class C5159fq implements AbstractC3988ci {

    /* renamed from: a */
    public final /* synthetic */ C3991cl f15351a;

    /* renamed from: b */
    public final /* synthetic */ OutputStream f15352b;

    public C5159fq(C3991cl clVar, OutputStream outputStream) {
        this.f15351a = clVar;
        this.f15352b = outputStream;
    }

    @Override // com.AbstractC3988ci
    /* renamed from: a */
    public void mo26149a(C13445tf tfVar, long j) {
        C8514nA.m42203a(tfVar.f47023b, 0L, j);
        while (j > 0) {
            this.f15351a.mo43464e();
            C7957jg jgVar = tfVar.f47022a;
            int min = (int) Math.min(j, jgVar.f26008c - jgVar.f26007b);
            this.f15352b.write(jgVar.f26006a, jgVar.f26007b, min);
            int i = jgVar.f26007b + min;
            jgVar.f26007b = i;
            long j2 = min;
            j -= j2;
            tfVar.f47023b -= j2;
            if (i == jgVar.f26008c) {
                tfVar.f47022a = jgVar.m43707a();
                C7721jN.m44008a(jgVar);
            }
        }
    }

    @Override // com.AbstractC3988ci
    /* renamed from: b */
    public C3991cl mo33664b() {
        return this.f15351a;
    }

    @Override // com.AbstractC3988ci, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f15352b.close();
    }

    @Override // com.AbstractC3988ci, java.io.Flushable
    public void flush() {
        this.f15352b.flush();
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("sink(");
        a.append(this.f15352b);
        a.append(")");
        return a.toString();
    }
}
