package com.tencent.bugly.crashreport.crash;

/* renamed from: com.tencent.bugly.crashreport.crash.a */
/* loaded from: classes5.dex */
public final class C12220a implements Comparable<C12220a> {

    /* renamed from: a */
    public long f41556a = -1;

    /* renamed from: b */
    public long f41557b = -1;

    /* renamed from: c */
    public String f41558c = null;

    /* renamed from: d */
    public boolean f41559d = false;

    /* renamed from: e */
    public boolean f41560e = false;

    /* renamed from: f */
    public int f41561f = 0;

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(C12220a aVar) {
        C12220a aVar2 = aVar;
        if (aVar2 == null) {
            return 1;
        }
        long j = this.f41557b - aVar2.f41557b;
        if (j <= 0) {
            return j < 0 ? -1 : 0;
        }
        return 1;
    }
}
