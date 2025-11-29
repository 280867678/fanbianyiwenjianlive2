package com.xiaomi.push.service;

import com.xiaomi.push.C16991gh;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.j */
/* loaded from: classes5.dex */
public final class RunnableC17205j implements Runnable {

    /* renamed from: a */
    final /* synthetic */ List f54775a;

    /* renamed from: b */
    final /* synthetic */ boolean f54776b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC17205j(List list, boolean z) {
        this.f54775a = list;
        this.f54776b = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean b;
        int i;
        boolean b2;
        b = C17204i.m19181b("www.baidu.com:80");
        Iterator it2 = this.f54775a.iterator();
        while (true) {
            i = 1;
            if (!it2.hasNext()) {
                break;
            }
            String str = (String) it2.next();
            if (!b) {
                b2 = C17204i.m19181b(str);
                if (!b2) {
                    b = false;
                    if (!b && !this.f54776b) {
                        break;
                    }
                }
            }
            b = true;
            if (!b) {
            }
        }
        if (!b) {
            i = 2;
        }
        C16991gh.m20415a(i);
    }
}
