package com.google.firebase.iid;

import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.e;
import com.google.firebase.components.i;
import com.google.firebase.components.o;
import com.google.firebase.d;
import com.google.firebase.o.f;
import com.google.firebase.o.g;
import java.util.Arrays;
import java.util.List;

@Keep
@KeepForSdk
/* loaded from: classes.dex */
public final class Registrar implements i {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a implements com.google.firebase.iid.d.a {

        /* renamed from: a  reason: collision with root package name */
        private final FirebaseInstanceId f7097a;

        public a(FirebaseInstanceId firebaseInstanceId) {
            this.f7097a = firebaseInstanceId;
        }

        @Override // com.google.firebase.iid.d.a
        public final String a() {
            return this.f7097a.c();
        }

        @Override // com.google.firebase.iid.d.a
        public final String b() {
            return this.f7097a.e();
        }
    }

    @Override // com.google.firebase.components.i
    @Keep
    public final List<e<?>> getComponents() {
        return Arrays.asList(e.a(FirebaseInstanceId.class).a(o.c(d.class)).a(o.c(com.google.firebase.i.d.class)).a(o.c(g.class)).a(t.f7145a).a().b(), e.a(com.google.firebase.iid.d.a.class).a(o.c(FirebaseInstanceId.class)).a(s.f7143a).b(), f.a("fire-iid", "18.0.0"));
    }
}
