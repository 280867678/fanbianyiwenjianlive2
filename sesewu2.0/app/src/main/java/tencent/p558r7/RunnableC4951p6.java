package tencent.p558r7;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.p6 */
/* loaded from: classes.dex */
public final class RunnableC4951p6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4904l7 f19295a;

    public RunnableC4951p6(C4904l7 l7Var) {
        this.f19295a = l7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5015ua uaVar = this.f19295a.f19069n;
        uaVar.f19471a.mo4177a().mo4266h();
        if (uaVar.m3918b()) {
            if (uaVar.m3917c()) {
                uaVar.f19471a.m4158t().f19229u.m4054b(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1L);
                uaVar.f19471a.m4156v().m4101p("auto", "_cmpx", bundle);
            } else {
                String a = uaVar.f19471a.m4158t().f19229u.m4055a();
                if (TextUtils.isEmpty(a)) {
                    uaVar.f19471a.mo4174d().f19579g.m3909a("Cache still valid but referrer not found");
                } else {
                    long a2 = ((uaVar.f19471a.m4158t().f19230v.m4119a() / 3600000) - 1) * 3600000;
                    Uri parse = Uri.parse(a);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(parse.getPath(), bundle2);
                    for (String str : parse.getQueryParameterNames()) {
                        bundle2.putString(str, parse.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", a2);
                    Object obj = pair.first;
                    uaVar.f19471a.m4156v().m4101p(obj == null ? "app" : (String) obj, "_cmp", (Bundle) pair.second);
                }
                uaVar.f19471a.m4158t().f19229u.m4054b(null);
            }
            uaVar.f19471a.m4158t().f19230v.m4118b(0L);
        }
    }
}
