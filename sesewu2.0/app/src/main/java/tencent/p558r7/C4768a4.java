package tencent.p558r7;

import android.os.Bundle;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.a4 */
/* loaded from: classes.dex */
public final class C4768a4 {

    /* renamed from: a */
    public final String f18640a;

    /* renamed from: b */
    public final String f18641b;

    /* renamed from: c */
    public final long f18642c;

    /* renamed from: d */
    public final Bundle f18643d;

    public C4768a4(String str, String str2, Bundle bundle, long j) {
        this.f18640a = str;
        this.f18641b = str2;
        this.f18643d = bundle;
        this.f18642c = j;
    }

    /* renamed from: b */
    public static C4768a4 m4384b(C5016v vVar) {
        return new C4768a4(vVar.f19472a, vVar.f19474c, vVar.f19473b.m3940w(), vVar.f19475d);
    }

    /* renamed from: a */
    public final C5016v m4385a() {
        return new C5016v(this.f18640a, new C4992t(new Bundle(this.f18643d)), this.f18641b, this.f18642c);
    }

    public final String toString() {
        String str = this.f18641b;
        String str2 = this.f18640a;
        String obj = this.f18643d.toString();
        StringBuilder X = outline.m3642X("origin=", str, ",name=", str2, ",params=");
        X.append(obj);
        return X.toString();
    }
}
