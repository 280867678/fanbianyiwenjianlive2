package com.google.firebase.iid;

import android.util.Log;
import android.util.Pair;
import androidx.p013b.ArrayMap;
import com.google.android.gms.tasks.AbstractC3818c;
import com.google.android.gms.tasks.AbstractC3826k;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.firebase.iid.t */
/* loaded from: classes.dex */
public final class C4136t {

    /* renamed from: a */
    private final Executor f23222a;
    @GuardedBy("this")

    /* renamed from: b */
    private final Map<Pair<String, String>, AbstractC3826k<AbstractC4088a>> f23223b = new ArrayMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4136t(Executor executor) {
        this.f23222a = executor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final synchronized AbstractC3826k<AbstractC4088a> m13923a(String str, String str2, AbstractC4137u uVar) {
        final Pair pair = new Pair(str, str2);
        AbstractC3826k<AbstractC4088a> kVar = this.f23223b.get(pair);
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
        AbstractC3826k b = uVar.mo13922a().mo15571b(this.f23222a, new AbstractC3818c(this, pair) { // from class: com.google.firebase.iid.v

            /* renamed from: a */
            private final C4136t f23224a;

            /* renamed from: b */
            private final Pair f23225b;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23224a = this;
                this.f23225b = pair;
            }

            @Override // com.google.android.gms.tasks.AbstractC3818c
            /* renamed from: a */
            public final Object mo13921a(AbstractC3826k kVar2) {
                return this.f23224a.m13924a(this.f23225b, kVar2);
            }
        });
        this.f23223b.put(pair, b);
        return b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final /* synthetic */ AbstractC3826k m13924a(Pair pair, AbstractC3826k kVar) throws Exception {
        synchronized (this) {
            this.f23223b.remove(pair);
        }
        return kVar;
    }
}
