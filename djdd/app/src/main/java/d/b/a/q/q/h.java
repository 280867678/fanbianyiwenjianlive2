package d.b.a.q.q;

import d.b.a.q.q.j;
import java.util.Collections;
import java.util.Map;

/* compiled from: Headers.java */
/* loaded from: classes.dex */
public interface h {
    @Deprecated
    public static final h NONE = new a();
    public static final h DEFAULT = new j.a().a();

    /* compiled from: Headers.java */
    /* loaded from: classes.dex */
    class a implements h {
        a() {
        }

        @Override // d.b.a.q.q.h
        public Map<String, String> a() {
            return Collections.emptyMap();
        }
    }

    Map<String, String> a();
}
