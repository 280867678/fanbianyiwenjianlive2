package com.gg.ssp.config;

import com.gg.ssp.net.e;
import org.json.JSONObject;

/* access modifiers changed from: package-private */
/* compiled from: SspReport */
public class k implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ boolean c;
    final /* synthetic */ h d;

    k(h hVar, String str, String str2, boolean z) {
        this.d = hVar;
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public void run() {
        JSONObject a2 = e.a(this.a, a.b(this.b, this.c));
        if (a2 != null) {
            a2.optInt("jsonObject");
        }
    }
}
