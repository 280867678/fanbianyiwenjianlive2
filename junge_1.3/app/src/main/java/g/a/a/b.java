package g.a.a;

import g.a.a.i.d;
import g.a.a.j.a;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class b {
    public final Map<Class<? extends a<?, ?>>, a> daoConfigMap = new HashMap();
    public final g.a.a.h.a db;
    public final int schemaVersion;

    public b(g.a.a.h.a aVar, int i) {
        this.db = aVar;
        this.schemaVersion = i;
    }

    public g.a.a.h.a getDatabase() {
        return this.db;
    }

    public int getSchemaVersion() {
        return this.schemaVersion;
    }

    public abstract c newSession();

    public abstract c newSession(d dVar);

    public void registerDaoClass(Class<? extends a<?, ?>> cls) {
        this.daoConfigMap.put(cls, new a(this.db, cls));
    }
}
