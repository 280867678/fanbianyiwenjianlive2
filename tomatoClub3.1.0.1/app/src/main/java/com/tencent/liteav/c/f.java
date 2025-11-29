package com.tencent.liteav.c;

import com.tencent.liteav.i.a;
import java.util.List;

/* compiled from: RepeatPlayConfig.java */
/* loaded from: classes2.dex */
public class f {
    private static f a;
    private List<a.h> b;

    public static f a() {
        if (a == null) {
            synchronized (g.class) {
                if (a == null) {
                    a = new f();
                }
            }
        }
        return a;
    }

    public a.h b() {
        List<a.h> list = this.b;
        if (list == null || list.size() == 0) {
            return null;
        }
        return this.b.get(0);
    }

    public void c() {
        List<a.h> list = this.b;
        if (list != null) {
            list.clear();
        }
        this.b = null;
    }

    public void a(List<a.h> list) {
        this.b = list;
    }
}
