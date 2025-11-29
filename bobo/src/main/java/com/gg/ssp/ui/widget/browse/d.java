package com.gg.ssp.ui.widget.browse;

import android.text.TextUtils;
import java.util.List;

/* compiled from: BridgeWebView */
class d implements h {
    final /* synthetic */ BridgeWebView a;

    d(BridgeWebView bridgeWebView) {
        this.a = bridgeWebView;
    }

    @Override // com.gg.ssp.ui.widget.browse.h
    public void a(String str) {
        h hVar;
        a aVar;
        try {
            List<l> f = l.f(str);
            if (!(f == null || f.size() == 0)) {
                for (int i = 0; i < f.size(); i++) {
                    l lVar = f.get(i);
                    String a2 = lVar.a();
                    if (!TextUtils.isEmpty(a2)) {
                        this.a.a.get(a2).a(lVar.b());
                        this.a.a.remove(a2);
                    } else {
                        String c = lVar.c();
                        if (!TextUtils.isEmpty(c)) {
                            hVar = new e(this, c);
                        } else {
                            hVar = new f(this);
                        }
                        if (!TextUtils.isEmpty(lVar.e())) {
                            aVar = this.a.b.get(lVar.e());
                        } else {
                            aVar = this.a.c;
                        }
                        if (aVar != null) {
                            aVar.a(lVar.d(), hVar);
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
