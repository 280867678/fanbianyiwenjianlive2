package org.greenrobot.eventbus;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.greenrobot.eventbus.i */
/* loaded from: classes3.dex */
public final class C21108i {

    /* renamed from: d */
    private static final List<C21108i> f65539d = new ArrayList();

    /* renamed from: a */
    Object f65540a;

    /* renamed from: b */
    C21116p f65541b;

    /* renamed from: c */
    C21108i f65542c;

    private C21108i(Object obj, C21116p pVar) {
        this.f65540a = obj;
        this.f65541b = pVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C21108i m2853a(C21116p pVar, Object obj) {
        synchronized (f65539d) {
            int size = f65539d.size();
            if (size <= 0) {
                return new C21108i(obj, pVar);
            }
            C21108i remove = f65539d.remove(size - 1);
            remove.f65540a = obj;
            remove.f65541b = pVar;
            remove.f65542c = null;
            return remove;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m2854a(C21108i iVar) {
        iVar.f65540a = null;
        iVar.f65541b = null;
        iVar.f65542c = null;
        synchronized (f65539d) {
            if (f65539d.size() < 10000) {
                f65539d.add(iVar);
            }
        }
    }
}
