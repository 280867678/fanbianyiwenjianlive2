package com.xiaomi.push.service;

import com.xiaomi.push.C6535gz;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.ah */
/* loaded from: classes2.dex */
public final class RunnableC6652ah implements Runnable {

    /* renamed from: a */
    final /* synthetic */ List f25855a;

    /* renamed from: a */
    final /* synthetic */ boolean f25856a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6652ah(List list, boolean z) {
        this.f25855a = list;
        this.f25856a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean b;
        int i;
        boolean b2;
        b = C6651ag.m754b("www.baidu.com:80");
        Iterator it2 = this.f25855a.iterator();
        while (true) {
            i = 1;
            if (!it2.hasNext()) {
                break;
            }
            String str = (String) it2.next();
            if (!b) {
                b2 = C6651ag.m754b(str);
                if (!b2) {
                    b = false;
                    if (!b && !this.f25856a) {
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
        C6535gz.m1677a(i);
    }
}
