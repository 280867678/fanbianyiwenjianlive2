package tencent.p558r7;

import android.content.SharedPreferences;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.i4 */
/* loaded from: classes.dex */
public final class C4865i4 {

    /* renamed from: a */
    public final String f18936a;

    /* renamed from: b */
    public final boolean f18937b;

    /* renamed from: c */
    public boolean f18938c;

    /* renamed from: d */
    public boolean f18939d;

    /* renamed from: e */
    public final /* synthetic */ C4925n4 f18940e;

    public C4865i4(C4925n4 n4Var, String str, boolean z) {
        this.f18940e = n4Var;
        C5817h0.m2436n(str);
        this.f18936a = str;
        this.f18937b = z;
    }

    /* renamed from: a */
    public final void m4180a(boolean z) {
        SharedPreferences.Editor edit = this.f18940e.m4051o().edit();
        edit.putBoolean(this.f18936a, z);
        edit.apply();
        this.f18939d = z;
    }

    /* renamed from: b */
    public final boolean m4179b() {
        if (!this.f18938c) {
            this.f18938c = true;
            this.f18939d = this.f18940e.m4051o().getBoolean(this.f18936a, this.f18937b);
        }
        return this.f18939d;
    }
}
