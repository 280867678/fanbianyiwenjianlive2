package org.greenrobot.eventbus;

import java.util.ArrayList;
import java.util.List;

/* renamed from: org.greenrobot.eventbus.j */
/* loaded from: classes2.dex */
final class C7772j {

    /* renamed from: a */
    private static final List<C7772j> f27931a = new ArrayList();

    /* renamed from: b */
    Object f27932b;

    /* renamed from: c */
    C7780q f27933c;

    /* renamed from: d */
    C7772j f27934d;

    private C7772j(Object obj, C7780q c7780q) {
        this.f27932b = obj;
        this.f27933c = c7780q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C7772j m32715a(C7780q c7780q, Object obj) {
        List<C7772j> list = f27931a;
        synchronized (list) {
            int size = list.size();
            if (size > 0) {
                C7772j remove = list.remove(size - 1);
                remove.f27932b = obj;
                remove.f27933c = c7780q;
                remove.f27934d = null;
                return remove;
            }
            return new C7772j(obj, c7780q);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m32716b(C7772j c7772j) {
        c7772j.f27932b = null;
        c7772j.f27933c = null;
        c7772j.f27934d = null;
        List<C7772j> list = f27931a;
        synchronized (list) {
            if (list.size() < 10000) {
                list.add(c7772j);
            }
        }
    }
}
