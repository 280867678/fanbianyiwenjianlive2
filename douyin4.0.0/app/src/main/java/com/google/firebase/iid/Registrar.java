package com.google.firebase.iid;

import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.C4397c;
import com.google.firebase.components.AbstractC4417i;
import com.google.firebase.components.C4405b;
import com.google.firebase.components.C4426o;
import com.google.firebase.iid.p238a.AbstractC4452a;
import com.google.firebase.p231a.AbstractC4373d;
import com.google.firebase.p237g.AbstractC4445g;
import com.google.firebase.p237g.C4444f;
import java.util.Arrays;
import java.util.List;

@Keep
@KeepForSdk
/* loaded from: classes2.dex */
public final class Registrar implements AbstractC4417i {
    @Override // com.google.firebase.components.AbstractC4417i
    @Keep
    public final List<C4405b<?>> getComponents() {
        return Arrays.asList(C4405b.m16776a(FirebaseInstanceId.class).m16756a(C4426o.m16718b(C4397c.class)).m16756a(C4426o.m16718b(AbstractC4373d.class)).m16756a(C4426o.m16718b(AbstractC4445g.class)).m16757a(C4498s.f25247a).m16760a().m16752c(), C4405b.m16776a(AbstractC4452a.class).m16756a(C4426o.m16718b(FirebaseInstanceId.class)).m16757a(C4497r.f25246a).m16752c(), C4444f.m16679a("fire-iid", "18.0.0"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.firebase.iid.Registrar$a */
    /* loaded from: classes2.dex */
    public static class C4450a implements AbstractC4452a {

        /* renamed from: a */
        private final FirebaseInstanceId f25158a;

        public C4450a(FirebaseInstanceId firebaseInstanceId) {
            this.f25158a = firebaseInstanceId;
        }

        @Override // com.google.firebase.iid.p238a.AbstractC4452a
        /* renamed from: a */
        public final String mo16609a() {
            return this.f25158a.m16637c();
        }

        @Override // com.google.firebase.iid.p238a.AbstractC4452a
        /* renamed from: b */
        public final String mo16608b() {
            return this.f25158a.m16629g();
        }
    }
}
