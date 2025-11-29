package e.t.a.d.v.g;

import android.content.SharedPreferences;
import e.t.a.d.v.g.d;
import java.util.concurrent.Future;

/* compiled from: PersistentAppEndData.java */
/* loaded from: classes2.dex */
public class a extends d<String> {

    /* compiled from: PersistentAppEndData.java */
    /* renamed from: e.t.a.d.v.g.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0125a implements d.a<String> {
        @Override // e.t.a.d.v.g.d.a
        public String create() {
            return "";
        }

        @Override // e.t.a.d.v.g.d.a
        /* renamed from: load  reason: avoid collision after fix types in other method */
        public String load2(String str) {
            return str;
        }

        public String a(String str) {
            return str == null ? create() : str;
        }
    }

    public a(Future<SharedPreferences> future) {
        super(future, "app_end_data", new C0125a());
    }
}
