package tencent.p558r7;

import android.content.SharedPreferences;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.k4 */
/* loaded from: classes.dex */
public final class C4889k4 {

    /* renamed from: a */
    public final String f19015a;

    /* renamed from: b */
    public final long f19016b;

    /* renamed from: c */
    public boolean f19017c;

    /* renamed from: d */
    public long f19018d;

    /* renamed from: e */
    public final /* synthetic */ C4925n4 f19019e;

    public C4889k4(C4925n4 n4Var, String str, long j) {
        this.f19019e = n4Var;
        C5817h0.m2436n(str);
        this.f19015a = str;
        this.f19016b = j;
    }

    /* renamed from: a */
    public final long m4119a() {
        if (!this.f19017c) {
            this.f19017c = true;
            this.f19018d = this.f19019e.m4051o().getLong(this.f19015a, this.f19016b);
        }
        return this.f19018d;
    }

    /* renamed from: b */
    public final void m4118b(long j) {
        SharedPreferences.Editor edit = this.f19019e.m4051o().edit();
        edit.putLong(this.f19015a, j);
        edit.apply();
        this.f19018d = j;
    }
}
