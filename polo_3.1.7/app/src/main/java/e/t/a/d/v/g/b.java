package e.t.a.d.v.g;

import android.content.SharedPreferences;
import e.t.a.d.v.g.d;
import java.util.concurrent.Future;

/* compiled from: PersistentAppPaused.java */
/* loaded from: classes2.dex */
public class b extends d<Long> {

    /* compiled from: PersistentAppPaused.java */
    /* loaded from: classes2.dex */
    public class a implements d.a<Long> {
        public String a(Long l) {
            return l == null ? create().toString() : String.valueOf(l);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // e.t.a.d.v.g.d.a
        public Long create() {
            return 0L;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // e.t.a.d.v.g.d.a
        public Long load(String str) {
            return Long.valueOf(str);
        }
    }

    public b(Future<SharedPreferences> future) {
        super(future, "app_end_time", new a());
    }
}
