package org.greenrobot.eventbus;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PendingPost.java */
/* loaded from: classes2.dex */
final class i {
    private static final List<i> d = new ArrayList();
    Object a;
    p b;
    i c;

    private i(Object obj, p pVar) {
        this.a = obj;
        this.b = pVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static i a(p pVar, Object obj) {
        synchronized (d) {
            int size = d.size();
            if (size <= 0) {
                return new i(obj, pVar);
            }
            i remove = d.remove(size - 1);
            remove.a = obj;
            remove.b = pVar;
            remove.c = null;
            return remove;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(i iVar) {
        iVar.a = null;
        iVar.b = null;
        iVar.c = null;
        synchronized (d) {
            if (d.size() < 10000) {
                d.add(iVar);
            }
        }
    }
}
