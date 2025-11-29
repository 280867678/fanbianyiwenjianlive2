package e.t.a.d.v.g;

import android.content.SharedPreferences;
import e.t.a.d.v.g.d;
import java.util.concurrent.Future;

/* compiled from: PersistentRemoteSDKConfig.java */
/* loaded from: classes2.dex */
public class e extends d<String> {

    /* compiled from: PersistentRemoteSDKConfig.java */
    /* loaded from: classes2.dex */
    public class a implements d.a<String> {
        @Override // e.t.a.d.v.g.d.a
        public /* bridge */ /* synthetic */ String a(String str) {
            String str2 = str;
            a2(str2);
            return str2;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public String a2(String str) {
            return str;
        }

        @Override // e.t.a.d.v.g.d.a
        public String create() {
            return null;
        }

        @Override // e.t.a.d.v.g.d.a
        /* renamed from: load  reason: avoid collision after fix types in other method */
        public String load2(String str) {
            return str;
        }
    }

    public e(Future<SharedPreferences> future) {
        super(future, "sensorsdata_sdk_configuration", new a());
    }
}
