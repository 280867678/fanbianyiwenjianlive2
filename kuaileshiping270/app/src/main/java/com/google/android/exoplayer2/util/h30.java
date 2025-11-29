package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final class h30 extends m10 implements g00 {
    public final Throwable OooO0Oo;
    public final String OooO0o0;

    public h30(Throwable th, String str) {
        this.OooO0Oo = th;
        this.OooO0o0 = str;
    }

    @Override // com.google.android.exoplayer2.util.g00
    public /* bridge */ /* synthetic */ void OooO00o(long j, AbstractC1230az azVar) {
        OooOo00(j, azVar);
        throw null;
    }

    @Override // com.google.android.exoplayer2.util.m10
    public m10 OooOOOo() {
        return this;
    }

    public Void OooOOo(AbstractC1582ku kuVar, Runnable runnable) {
        OooOOoo();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
        if (r1 != null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Void OooOOoo() {
        /*
            r4 = this;
            java.lang.Throwable r0 = r4.OooO0Oo
            if (r0 == 0) goto L37
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Module with the Main dispatcher had failed to initialize"
            r0.append(r1)
            java.lang.String r1 = r4.OooO0o0
            if (r1 == 0) goto L26
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = ". "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            if (r1 == 0) goto L26
            goto L28
        L26:
            java.lang.String r1 = ""
        L28:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.Throwable r2 = r4.OooO0Oo
            r1.<init>(r0, r2)
            throw r1
        L37:
            com.google.android.exoplayer2.util.g30.OooO0OO()
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.h30.OooOOoo():java.lang.Void");
    }

    public Void OooOo00(long j, AbstractC1230az<? super C2122zs> azVar) {
        OooOOoo();
        throw null;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public /* bridge */ /* synthetic */ void dispatch(AbstractC1582ku kuVar, Runnable runnable) {
        OooOOo(kuVar, runnable);
        throw null;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public boolean isDispatchNeeded(AbstractC1582ku kuVar) {
        OooOOoo();
        throw null;
    }

    @Override // com.google.android.exoplayer2.util.m10, com.google.android.exoplayer2.util.AbstractC1875sz
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Dispatchers.Main[missing");
        if (this.OooO0Oo != null) {
            str = ", cause=" + this.OooO0Oo;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(']');
        return sb.toString();
    }
}
