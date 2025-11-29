package org1.greenrobot.eventbus;

import java.util.ArrayList;
import java.util.List;

/* renamed from: h.a.a.i */
/* loaded from: classes2.dex */
public final class PendingPost {

    /* renamed from: d */
    public static final List<PendingPost> f20971d = new ArrayList();

    /* renamed from: a */
    public Object f20972a;

    /* renamed from: b */
    public Subscription f20973b;

    /* renamed from: c */
    public PendingPost f20974c;

    public PendingPost(Object obj, Subscription pVar) {
        this.f20972a = obj;
        this.f20973b = pVar;
    }

    /* renamed from: a */
    public static PendingPost m299a(Subscription pVar, Object obj) {
        synchronized (f20971d) {
            int size = f20971d.size();
            if (size <= 0) {
                return new PendingPost(obj, pVar);
            }
            PendingPost remove = f20971d.remove(size - 1);
            remove.f20972a = obj;
            remove.f20973b = pVar;
            remove.f20974c = null;
            return remove;
        }
    }

    /* renamed from: a */
    public static void m300a(PendingPost iVar) {
        iVar.f20972a = null;
        iVar.f20973b = null;
        iVar.f20974c = null;
        synchronized (f20971d) {
            if (f20971d.size() < 10000) {
                f20971d.add(iVar);
            }
        }
    }
}
