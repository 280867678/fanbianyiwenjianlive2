package h.a.a;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PendingPost.java */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: d  reason: collision with root package name */
    public static final List<i> f14675d = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public Object f14676a;

    /* renamed from: b  reason: collision with root package name */
    public p f14677b;

    /* renamed from: c  reason: collision with root package name */
    public i f14678c;

    public i(Object obj, p pVar) {
        this.f14676a = obj;
        this.f14677b = pVar;
    }

    public static i a(p pVar, Object obj) {
        synchronized (f14675d) {
            int size = f14675d.size();
            if (size <= 0) {
                return new i(obj, pVar);
            }
            i remove = f14675d.remove(size - 1);
            remove.f14676a = obj;
            remove.f14677b = pVar;
            remove.f14678c = null;
            return remove;
        }
    }

    public static void a(i iVar) {
        iVar.f14676a = null;
        iVar.f14677b = null;
        iVar.f14678c = null;
        synchronized (f14675d) {
            if (f14675d.size() < 10000) {
                f14675d.add(iVar);
            }
        }
    }
}
