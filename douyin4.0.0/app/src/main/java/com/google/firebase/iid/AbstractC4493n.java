package com.google.firebase.iid;

import android.os.Bundle;
import android.util.Log;
import com.alipay.sdk.util.C1705g;
import com.google.android.gms.tasks.C4190l;

/* renamed from: com.google.firebase.iid.n */
/* loaded from: classes2.dex */
abstract class AbstractC4493n<T> {

    /* renamed from: a */
    final int f25237a;

    /* renamed from: b */
    final C4190l<T> f25238b = new C4190l<>();

    /* renamed from: c */
    final int f25239c;

    /* renamed from: d */
    final Bundle f25240d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC4493n(int i, int i2, Bundle bundle) {
        this.f25237a = i;
        this.f25239c = i2;
        this.f25240d = bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo16519a(Bundle bundle);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract boolean mo16520a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m16521a(T t) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String valueOf = String.valueOf(this);
            String valueOf2 = String.valueOf(t);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 16 + String.valueOf(valueOf2).length());
            sb.append("Finishing ");
            sb.append(valueOf);
            sb.append(" with ");
            sb.append(valueOf2);
            Log.d("MessengerIpcClient", sb.toString());
        }
        this.f25238b.m18149a((C4190l<T>) t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m16522a(zzam zzamVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String valueOf = String.valueOf(this);
            String valueOf2 = String.valueOf(zzamVar);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 14 + String.valueOf(valueOf2).length());
            sb.append("Failing ");
            sb.append(valueOf);
            sb.append(" with ");
            sb.append(valueOf2);
            Log.d("MessengerIpcClient", sb.toString());
        }
        this.f25238b.m18150a(zzamVar);
    }

    public String toString() {
        int i = this.f25239c;
        int i2 = this.f25237a;
        boolean a = mo16520a();
        StringBuilder sb = new StringBuilder(55);
        sb.append("Request { what=");
        sb.append(i);
        sb.append(" id=");
        sb.append(i2);
        sb.append(" oneWay=");
        sb.append(a);
        sb.append(C1705g.f11538d);
        return sb.toString();
    }
}
