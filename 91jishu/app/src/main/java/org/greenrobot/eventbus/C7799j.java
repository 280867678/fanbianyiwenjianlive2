package org.greenrobot.eventbus;

import java.util.ArrayList;
import java.util.List;

/* renamed from: org.greenrobot.eventbus.j */
/* loaded from: classes2.dex */
final class C7799j {

    /* renamed from: a */
    private static final List<C7799j> f30780a = new ArrayList();

    /* renamed from: b */
    Object f30781b;

    /* renamed from: c */
    C7807q f30782c;

    /* renamed from: d */
    C7799j f30783d;

    private C7799j(Object obj, C7807q c7807q) {
        this.f30781b = obj;
        this.f30782c = c7807q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C7799j m152a(C7807q c7807q, Object obj) {
        List<C7799j> list = f30780a;
        synchronized (list) {
            int size = list.size();
            if (size > 0) {
                C7799j remove = list.remove(size - 1);
                remove.f30781b = obj;
                remove.f30782c = c7807q;
                remove.f30783d = null;
                return remove;
            }
            return new C7799j(obj, c7807q);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m151b(C7799j c7799j) {
        c7799j.f30781b = null;
        c7799j.f30782c = null;
        c7799j.f30783d = null;
        List<C7799j> list = f30780a;
        synchronized (list) {
            if (list.size() < 10000) {
                list.add(c7799j);
            }
        }
    }
}
