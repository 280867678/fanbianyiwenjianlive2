package com.google.firebase.iid;

import android.os.Bundle;
import android.util.Log;
import com.alipay.sdk.util.C1493g;
import com.google.android.gms.tasks.C3827l;

/* renamed from: com.google.firebase.iid.n */
/* loaded from: classes.dex */
abstract class AbstractC4130n<T> {

    /* renamed from: a */
    final int f23211a;

    /* renamed from: b */
    final C3827l<T> f23212b = new C3827l<>();

    /* renamed from: c */
    final int f23213c;

    /* renamed from: d */
    final Bundle f23214d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC4130n(int i, int i2, Bundle bundle) {
        this.f23211a = i;
        this.f23213c = i2;
        this.f23214d = bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo13934a(Bundle bundle);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract boolean mo13935a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m13936a(T t) {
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
        this.f23212b.m15564a((C3827l<T>) t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m13937a(zzam zzamVar) {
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
        this.f23212b.m15565a(zzamVar);
    }

    public String toString() {
        int i = this.f23213c;
        int i2 = this.f23211a;
        boolean a = mo13935a();
        StringBuilder sb = new StringBuilder(55);
        sb.append("Request { what=");
        sb.append(i);
        sb.append(" id=");
        sb.append(i2);
        sb.append(" oneWay=");
        sb.append(a);
        sb.append(C1493g.f10008d);
        return sb.toString();
    }
}
