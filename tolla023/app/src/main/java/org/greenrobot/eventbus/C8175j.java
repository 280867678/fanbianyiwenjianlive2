package org.greenrobot.eventbus;

import java.util.ArrayList;
import java.util.List;

/* renamed from: org.greenrobot.eventbus.j */
/* loaded from: classes2.dex */
final class C8175j {

    /* renamed from: a */
    private static final List<C8175j> f31678a = new ArrayList();

    /* renamed from: b */
    Object f31679b;

    /* renamed from: c */
    C8183q f31680c;

    /* renamed from: d */
    C8175j f31681d;

    private C8175j(Object obj, C8183q c8183q) {
        this.f31679b = obj;
        this.f31680c = c8183q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C8175j m152a(C8183q c8183q, Object obj) {
        List<C8175j> list = f31678a;
        synchronized (list) {
            int size = list.size();
            if (size > 0) {
                C8175j remove = list.remove(size - 1);
                remove.f31679b = obj;
                remove.f31680c = c8183q;
                remove.f31681d = null;
                return remove;
            }
            return new C8175j(obj, c8183q);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m151b(C8175j c8175j) {
        c8175j.f31679b = null;
        c8175j.f31680c = null;
        c8175j.f31681d = null;
        List<C8175j> list = f31678a;
        synchronized (list) {
            if (list.size() < 10000) {
                list.add(c8175j);
            }
        }
    }
}
