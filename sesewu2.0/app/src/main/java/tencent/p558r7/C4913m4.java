package tencent.p558r7;

import android.content.SharedPreferences;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.m4 */
/* loaded from: classes.dex */
public final class C4913m4 {

    /* renamed from: a */
    public final String f19096a;

    /* renamed from: b */
    public boolean f19097b;

    /* renamed from: c */
    public String f19098c;

    /* renamed from: d */
    public final /* synthetic */ C4925n4 f19099d;

    public C4913m4(C4925n4 n4Var, String str) {
        this.f19099d = n4Var;
        C5817h0.m2436n(str);
        this.f19096a = str;
    }

    /* renamed from: a */
    public final String m4055a() {
        if (!this.f19097b) {
            this.f19097b = true;
            this.f19098c = this.f19099d.m4051o().getString(this.f19096a, null);
        }
        return this.f19098c;
    }

    /* renamed from: b */
    public final void m4054b(String str) {
        SharedPreferences.Editor edit = this.f19099d.m4051o().edit();
        edit.putString(this.f19096a, str);
        edit.apply();
        this.f19098c = str;
    }
}
