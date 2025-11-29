package tencent.p558r7;

import androidx.recyclerview.widget.RecyclerView;
import tencent.p310j7.C2600a;
import tencent.p310j7.C2601b;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.q4 */
/* loaded from: classes.dex */
public final class C4961q4 {

    /* renamed from: a */
    public final C4866i5 f19312a;

    public C4961q4(C4859ha haVar) {
        this.f19312a = haVar.f18915l;
    }

    /* renamed from: a */
    public final boolean m3955a() {
        try {
            C2600a a = C2601b.m7801a(this.f19312a.f18949a);
            if (a != null) {
                return a.f11596a.getPackageManager().getPackageInfo("com.android.vending", RecyclerView.AbstractC0155d0.FLAG_IGNORE).versionCode >= 80837300;
            }
            this.f19312a.mo4174d().f19586n.m3909a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e) {
            this.f19312a.mo4174d().f19586n.m3908b("Failed to retrieve Play Store version for Install Referrer", e);
            return false;
        }
    }
}
