package com.tencent.bugly.crashreport.crash;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.crashreport.crash.a */
/* loaded from: classes.dex */
public final class C3895a implements Comparable<C3895a> {

    /* renamed from: a */
    public long f18216a = -1;

    /* renamed from: b */
    public long f18217b = -1;

    /* renamed from: c */
    public String f18218c = null;

    /* renamed from: d */
    public boolean f18219d = false;

    /* renamed from: e */
    public boolean f18220e = false;

    /* renamed from: f */
    public int f18221f = 0;

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(C3895a aVar) {
        int i;
        C3895a aVar2 = aVar;
        if (aVar2 == null || this.f18217b - aVar2.f18217b > 0) {
            return 1;
        }
        return i < 0 ? -1 : 0;
    }
}
