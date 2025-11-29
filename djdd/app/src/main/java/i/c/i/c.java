package i.c.i;

import i.c.b;
import i.c.f;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: BasicMarkerFactory.java */
/* loaded from: classes.dex */
public class c implements b {

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentMap<String, f> f12746a = new ConcurrentHashMap();

    @Override // i.c.b
    public f a(String str) {
        if (str != null) {
            f fVar = this.f12746a.get(str);
            if (fVar != null) {
                return fVar;
            }
            b bVar = new b(str);
            f putIfAbsent = this.f12746a.putIfAbsent(str, bVar);
            return putIfAbsent != null ? putIfAbsent : bVar;
        }
        throw new IllegalArgumentException("Marker name cannot be null");
    }

    @Override // i.c.b
    public f b(String str) {
        return new b(str);
    }

    @Override // i.c.b
    public boolean c(String str) {
        return (str == null || this.f12746a.remove(str) == null) ? false : true;
    }

    @Override // i.c.b
    public boolean d(String str) {
        if (str == null) {
            return false;
        }
        return this.f12746a.containsKey(str);
    }
}
