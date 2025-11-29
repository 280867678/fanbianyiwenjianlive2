package e.t.a.d.v.g;

import android.content.SharedPreferences;
import e.t.a.d.v.g.d;
import java.util.concurrent.Future;

/* compiled from: PersistentAppStartTime.java */
/* loaded from: classes2.dex */
public class c extends d<Long> {

    /* compiled from: PersistentAppStartTime.java */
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

    public c(Future<SharedPreferences> future) {
        super(future, "app_start_time", new a());
    }
}
