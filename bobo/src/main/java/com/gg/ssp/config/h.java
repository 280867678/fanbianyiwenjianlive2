package com.gg.ssp.config;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Timer;

/* compiled from: SspReport */
public class h {
    private static h a;
    private Timer b;
    private LinkedList<String> c;
    private Map<String, Integer> d = new HashMap();

    public static h a() {
        if (a == null) {
            synchronized (h.class) {
                if (a == null) {
                    h hVar = new h();
                    a = hVar;
                    return hVar;
                }
            }
        }
        return a;
    }

    public void a(String str) {
        if (this.c == null) {
            this.c = new LinkedList<>();
        }
        if (str != null) {
            this.c.add(str);
        }
        b();
        if (this.b == null) {
            this.b = new Timer();
            this.b.schedule(new i(this), 30000, 30000);
        }
    }

    public void a(List<String> list) {
        if (this.c == null) {
            this.c = new LinkedList<>();
        }
        if (list != null) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    a(str);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void b() {
        c.a.execute(new j(this));
    }

    public void a(String str, boolean z) {
        String b2 = a.b();
        if (!TextUtils.isEmpty(b2) && !TextUtils.isEmpty(str)) {
            c.a.execute(new k(this, b2, str, z));
        }
    }
}
