package com.kwad.components.ad.interstitial.c;

import android.content.DialogInterface;
import com.kwad.components.ad.interstitial.a.b;
import com.kwad.components.ad.interstitial.b.c;
import com.kwad.components.core.page.widget.a;
import com.kwad.sdk.core.report.f;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a {
    public static boolean a(final c cVar) {
        if (cVar.c != null && cVar.c.getOwnerActivity() != null) {
            AdInfo i = d.i(cVar.f1682a);
            int a2 = b.a();
            int b2 = b.b();
            if (a2 > com.kwad.sdk.core.response.a.a.aG(i) && b2 < com.kwad.sdk.core.response.a.a.aH(i)) {
                if (com.kwad.sdk.core.response.a.a.aI(i) == 2) {
                    com.kwad.components.ad.interstitial.widget.d.a(cVar);
                    return true;
                } else if (com.kwad.sdk.core.response.a.a.aI(i) == 1) {
                    new com.kwad.components.core.page.widget.a(cVar.c.getOwnerActivity(), com.kwad.sdk.core.response.a.a.aJ(i), new a.AbstractC0287a() { // from class: com.kwad.components.ad.interstitial.c.a.1
                        @Override // com.kwad.components.core.page.widget.a.AbstractC0287a
                        public final void a(DialogInterface dialogInterface) {
                            dialogInterface.dismiss();
                            com.kwad.sdk.core.report.a.b(c.this.f1682a, (JSONObject) null, new f().e(8));
                        }

                        @Override // com.kwad.components.core.page.widget.a.AbstractC0287a
                        public final void b(DialogInterface dialogInterface) {
                            dialogInterface.dismiss();
                            com.kwad.sdk.core.report.a.a(c.this.f1682a, new f().c(151).e(8));
                            c.this.c.dismiss();
                        }

                        @Override // com.kwad.components.core.page.widget.a.AbstractC0287a
                        public final void c(DialogInterface dialogInterface) {
                        }
                    }).show();
                    com.kwad.sdk.core.report.a.c(cVar.f1682a, new JSONObject(), new f().c(149).e(8));
                    return true;
                }
            }
        }
        return false;
    }
}
