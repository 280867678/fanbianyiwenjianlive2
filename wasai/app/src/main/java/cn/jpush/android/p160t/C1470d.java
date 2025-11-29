package cn.jpush.android.p160t;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p157q.C1408b;
import cn.jpush.android.p159s.C1428d;
import cn.jpush.android.p159s.C1443j;
import cn.jpush.android.p159s.C1446l;
import cn.jpush.android.p163v.C1505b;
import cn.jpush.android.p163v.C1508c;

/* renamed from: cn.jpush.android.t.d */
/* loaded from: classes.dex */
public class C1470d extends C1467b {

    /* renamed from: c */
    private C1446l f7096c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1470d(C1443j jVar, C1508c cVar) {
        super(jVar, cVar);
    }

    @Override // cn.jpush.android.p160t.C1467b
    /* renamed from: a */
    public void mo17843a(final Context context) {
        final View c = m17852c();
        C1443j d = m17850d();
        if (d != null && c != null) {
            final C1505b bVar = (C1505b) this.f7091a;
            boolean z = true;
            if (bVar != null) {
                C1428d.m18062a(context, c, bVar.m17711a() == 53 ? 2 : 1, 1000L, new C1428d.AbstractC1431a() { // from class: cn.jpush.android.t.d.1
                    @Override // cn.jpush.android.p159s.C1428d.AbstractC1431a
                    /* renamed from: a */
                    public void mo17844a() {
                        Logger.m18398d("InAppFloatBindingWrapper", "in-app float message show success use animation");
                    }
                });
            }
            if (bVar == null || !bVar.m17690s().f6709bm) {
                z = false;
            }
            Logger.m18398d("InAppFloatBindingWrapper", "message is fixed: " + z + ", float auto dismiss time: " + d.m17957i());
            if (!z) {
                C1446l lVar = this.f7096c;
                if (lVar == null) {
                    lVar = new C1446l();
                }
                this.f7096c = lVar;
                this.f7096c.m17919a(new C1446l.AbstractC1448a() { // from class: cn.jpush.android.t.d.2
                    @Override // cn.jpush.android.p159s.C1446l.AbstractC1448a
                    /* renamed from: a */
                    public void mo17845a() {
                        try {
                            Logger.m18398d("InAppFloatBindingWrapper", "dismiss timer reach, dismiss in-app message, message to user: " + bVar.m17690s().f6654aK);
                            if (bVar != null) {
                                C1408b.m18192a(context, "cn.jpush.android.intent.IN_APP_MSG_DISMISS_INTERVAL", bVar.m17690s(), false);
                                C1428d.m18061b(context, c, bVar.m17711a() == 53 ? 2 : 1, 1000L, new C1428d.AbstractC1431a() { // from class: cn.jpush.android.t.d.2.1
                                    @Override // cn.jpush.android.p159s.C1428d.AbstractC1431a
                                    /* renamed from: a */
                                    public void mo17844a() {
                                        if (C1470d.this.f7092b != null) {
                                            bVar.f7256u = 2;
                                            C1470d.this.f7092b.mo17848a(context, c, bVar);
                                        }
                                    }
                                });
                            }
                        } catch (Throwable th) {
                            Logger.m18388w("InAppFloatBindingWrapper", "in-app slide to dismiss error." + th.getMessage());
                        }
                    }
                }, d.m17957i(), 1000L);
            }
            super.mo17843a(context);
        }
    }

    @Override // cn.jpush.android.p160t.C1467b
    /* renamed from: b */
    public void mo17846b(Context context) {
        WebView webView = (WebView) m17852c();
        m17850d();
    }
}
