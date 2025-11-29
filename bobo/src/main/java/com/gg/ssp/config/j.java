package com.gg.ssp.config;

import com.gg.ssp.a.d;
import com.gg.ssp.net.e;
import java.util.HashMap;

/* access modifiers changed from: package-private */
/* compiled from: SspReport */
public class j implements Runnable {
    final /* synthetic */ h a;

    j(h hVar) {
        this.a = hVar;
    }

    public void run() {
        if (this.a.c != null && this.a.c.size() != 0) {
            try {
                String str = (String) this.a.c.getFirst();
                d.a("===event====" + str);
                if (e.b(str) != null) {
                    if (this.a.d.containsKey(str)) {
                        this.a.d.remove(str);
                    }
                    this.a.c.remove(str);
                    return;
                }
                if (this.a.d == null) {
                    this.a.d = new HashMap();
                }
                if (this.a.d.containsKey(str)) {
                    int intValue = ((Integer) this.a.d.get(str)).intValue() + 1;
                    if (intValue >= 2) {
                        this.a.d.remove(str);
                        return;
                    }
                    this.a.d.put(str, Integer.valueOf(intValue));
                } else {
                    this.a.d.put(str, 1);
                }
                this.a.c.remove(str);
                this.a.c.add(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
