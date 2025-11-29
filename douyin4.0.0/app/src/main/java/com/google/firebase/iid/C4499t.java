package com.google.firebase.iid;

import android.util.Log;
import android.util.Pair;
import androidx.p013b.ArrayMap;
import com.google.android.gms.tasks.AbstractC4181c;
import com.google.android.gms.tasks.AbstractC4189k;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.firebase.iid.t */
/* loaded from: classes2.dex */
public final class C4499t {

    /* renamed from: a */
    private final Executor f25248a;
    @GuardedBy("this")

    /* renamed from: b */
    private final Map<Pair<String, String>, AbstractC4189k<AbstractC4451a>> f25249b = new ArrayMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4499t(Executor executor) {
        this.f25248a = executor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final synchronized AbstractC4189k<AbstractC4451a> m16508a(String str, String str2, AbstractC4500u uVar) {
        final Pair pair = new Pair(str, str2);
        AbstractC4189k<AbstractC4451a> kVar = this.f25249b.get(pair);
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
        AbstractC4189k b = uVar.mo16507a().mo18156b(this.f25248a, new AbstractC4181c(this, pair) { // from class: com.google.firebase.iid.v

            /* renamed from: a */
            private final C4499t f25250a;

            /* renamed from: b */
            private final Pair f25251b;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25250a = this;
                this.f25251b = pair;
            }

            @Override // com.google.android.gms.tasks.AbstractC4181c
            /* renamed from: a */
            public final Object mo16506a(AbstractC4189k kVar2) {
                return this.f25250a.m16509a(this.f25251b, kVar2);
            }
        });
        this.f25249b.put(pair, b);
        return b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final /* synthetic */ AbstractC4189k m16509a(Pair pair, AbstractC4189k kVar) throws Exception {
        synchronized (this) {
            this.f25249b.remove(pair);
        }
        return kVar;
    }
}
