package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fo */
/* loaded from: classes.dex */
final class RunnableC3998fo implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzan f23035a;

    /* renamed from: b */
    private final /* synthetic */ String f23036b;

    /* renamed from: c */
    private final /* synthetic */ BinderC3991fh f23037c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3998fo(BinderC3991fh fhVar, zzan zzanVar, String str) {
        this.f23037c = fhVar;
        this.f23035a = zzanVar;
        this.f23036b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4103jl jlVar;
        C4103jl jlVar2;
        jlVar = this.f23037c.f23012a;
        jlVar.m18554o();
        jlVar2 = this.f23037c.f23012a;
        jlVar2.m18587a(this.f23035a, this.f23036b);
    }
}
