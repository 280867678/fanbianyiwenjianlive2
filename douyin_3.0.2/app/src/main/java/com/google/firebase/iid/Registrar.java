package com.google.firebase.iid;

import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.C4034c;
import com.google.firebase.components.AbstractC4054i;
import com.google.firebase.components.C4042b;
import com.google.firebase.components.C4063o;
import com.google.firebase.iid.p218a.AbstractC4089a;
import com.google.firebase.p211a.AbstractC4010d;
import com.google.firebase.p217g.AbstractC4082g;
import com.google.firebase.p217g.C4081f;
import java.util.Arrays;
import java.util.List;

@Keep
@KeepForSdk
/* loaded from: classes.dex */
public final class Registrar implements AbstractC4054i {
    @Override // com.google.firebase.components.AbstractC4054i
    @Keep
    public final List<C4042b<?>> getComponents() {
        return Arrays.asList(C4042b.m14191a(FirebaseInstanceId.class).m14171a(C4063o.m14133b(C4034c.class)).m14171a(C4063o.m14133b(AbstractC4010d.class)).m14171a(C4063o.m14133b(AbstractC4082g.class)).m14172a(C4135s.f23221a).m14175a().m14167c(), C4042b.m14191a(AbstractC4089a.class).m14171a(C4063o.m14133b(FirebaseInstanceId.class)).m14172a(C4134r.f23220a).m14167c(), C4081f.m14094a("fire-iid", "18.0.0"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.firebase.iid.Registrar$a */
    /* loaded from: classes.dex */
    public static class C4087a implements AbstractC4089a {

        /* renamed from: a */
        private final FirebaseInstanceId f23132a;

        public C4087a(FirebaseInstanceId firebaseInstanceId) {
            this.f23132a = firebaseInstanceId;
        }

        @Override // com.google.firebase.iid.p218a.AbstractC4089a
        /* renamed from: a */
        public final String mo14024a() {
            return this.f23132a.m14052c();
        }

        @Override // com.google.firebase.iid.p218a.AbstractC4089a
        /* renamed from: b */
        public final String mo14023b() {
            return this.f23132a.m14044g();
        }
    }
}
