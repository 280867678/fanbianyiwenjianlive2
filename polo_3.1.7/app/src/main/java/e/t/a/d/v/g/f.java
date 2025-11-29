package e.t.a.d.v.g;

import android.content.SharedPreferences;
import e.t.a.d.v.g.d;
import java.util.concurrent.Future;

/* compiled from: PersistentSessionIntervalTime.java */
/* loaded from: classes2.dex */
public class f extends d<Integer> {

    /* compiled from: PersistentSessionIntervalTime.java */
    /* loaded from: classes2.dex */
    public class a implements d.a<Integer> {
        public String a(Integer num) {
            return num == null ? "" : num.toString();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // e.t.a.d.v.g.d.a
        public Integer create() {
            return 30000;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // e.t.a.d.v.g.d.a
        public Integer load(String str) {
            return Integer.valueOf(str);
        }
    }

    public f(Future<SharedPreferences> future) {
        super(future, "session_interval_time", new a());
    }
}
