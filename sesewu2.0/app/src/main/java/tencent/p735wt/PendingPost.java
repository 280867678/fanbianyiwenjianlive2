package tencent.p735wt;

import java.util.ArrayList;
import java.util.List;

/* renamed from: tencent.wt.j */
/* loaded from: classes.dex */
public final class PendingPost {

    /* renamed from: d */
    public static final List<PendingPost> f23984d = new ArrayList();

    /* renamed from: a */
    public Object f23985a;

    /* renamed from: b */
    public Subscription f23986b;

    /* renamed from: c */
    public PendingPost f23987c;

    public PendingPost(Object obj, Subscription qVar) {
        this.f23985a = obj;
        this.f23986b = qVar;
    }

    /* renamed from: a */
    public static PendingPost m1711a(Subscription qVar, Object obj) {
        List<PendingPost> list = f23984d;
        synchronized (list) {
            int size = list.size();
            if (size <= 0) {
                return new PendingPost(obj, qVar);
            }
            PendingPost remove = list.remove(size - 1);
            remove.f23985a = obj;
            remove.f23986b = qVar;
            remove.f23987c = null;
            return remove;
        }
    }
}
