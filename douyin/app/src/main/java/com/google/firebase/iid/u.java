package com.google.firebase.iid;

import android.util.Log;
import android.util.Pair;
import b.b.a;
import com.google.android.gms.tasks.c;
import com.google.android.gms.tasks.k;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f7146a;
    @GuardedBy("this")

    /* renamed from: b  reason: collision with root package name */
    private final Map<Pair<String, String>, k<a>> f7147b = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(Executor executor) {
        this.f7146a = executor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized k<a> a(String str, String str2, v vVar) {
        final Pair pair = new Pair(str, str2);
        k<a> kVar = this.f7147b.get(pair);
        if (kVar != null) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String valueOf = String.valueOf(pair);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 29);
                sb.append("Joining ongoing request for: ");
                sb.append(valueOf);
                Log.d("FirebaseInstanceId", sb.toString());
            }
            return kVar;
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String valueOf2 = String.valueOf(pair);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 24);
            sb2.append("Making new request for: ");
            sb2.append(valueOf2);
            Log.d("FirebaseInstanceId", sb2.toString());
        }
        k b2 = vVar.t().b(this.f7146a, new c(this, pair) { // from class: com.google.firebase.iid.w

            /* renamed from: a  reason: collision with root package name */
            private final u f7153a;

            /* renamed from: b  reason: collision with root package name */
            private final Pair f7154b;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7153a = this;
                this.f7154b = pair;
            }

            @Override // com.google.android.gms.tasks.c
            public final Object a(k kVar2) {
                return this.f7153a.a(this.f7154b, kVar2);
            }
        });
        this.f7147b.put(pair, b2);
        return b2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ k a(Pair pair, k kVar) throws Exception {
        synchronized (this) {
            this.f7147b.remove(pair);
        }
        return kVar;
    }
}
