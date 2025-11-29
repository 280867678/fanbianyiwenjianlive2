package i.b.a;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PendingPost.java */
/* loaded from: classes.dex */
final class h {

    /* renamed from: d  reason: collision with root package name */
    private static final List<h> f12632d = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    Object f12633a;

    /* renamed from: b  reason: collision with root package name */
    n f12634b;

    /* renamed from: c  reason: collision with root package name */
    h f12635c;

    private h(Object obj, n nVar) {
        this.f12633a = obj;
        this.f12634b = nVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static h a(n nVar, Object obj) {
        synchronized (f12632d) {
            int size = f12632d.size();
            if (size <= 0) {
                return new h(obj, nVar);
            }
            h remove = f12632d.remove(size - 1);
            remove.f12633a = obj;
            remove.f12634b = nVar;
            remove.f12635c = null;
            return remove;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(h hVar) {
        hVar.f12633a = null;
        hVar.f12634b = null;
        hVar.f12635c = null;
        synchronized (f12632d) {
            if (f12632d.size() < 10000) {
                f12632d.add(hVar);
            }
        }
    }
}
