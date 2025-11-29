package com.tencent.liteav.c;

import com.tencent.liteav.i.a;
import java.util.List;

/* compiled from: RepeatPlayConfig.java */
/* loaded from: classes3.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private static f f968a;

    /* renamed from: b  reason: collision with root package name */
    private List<a.h> f969b;

    public static f a() {
        if (f968a == null) {
            synchronized (g.class) {
                if (f968a == null) {
                    f968a = new f();
                }
            }
        }
        return f968a;
    }

    public void a(List<a.h> list) {
        this.f969b = list;
    }

    public a.h b() {
        List<a.h> list = this.f969b;
        if (list == null || list.size() == 0) {
            return null;
        }
        return this.f969b.get(0);
    }

    public void c() {
        List<a.h> list = this.f969b;
        if (list != null) {
            list.clear();
        }
        this.f969b = null;
    }
}
