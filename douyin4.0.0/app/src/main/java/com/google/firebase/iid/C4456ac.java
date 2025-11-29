package com.google.firebase.iid;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.exifinterface.media.ExifInterface;
import androidx.p013b.ArrayMap;
import com.google.android.gms.tasks.AbstractC4189k;
import com.google.android.gms.tasks.C4190l;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.firebase.iid.ac */
/* loaded from: classes2.dex */
public final class C4456ac {
    @GuardedBy("this")

    /* renamed from: a */
    private int f25167a = 0;
    @GuardedBy("this")

    /* renamed from: b */
    private final Map<Integer, C4190l<Void>> f25168b = new ArrayMap();
    @GuardedBy("itself")

    /* renamed from: c */
    private final C4504y f25169c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4456ac(C4504y yVar) {
        this.f25169c = yVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final synchronized AbstractC4189k<Void> m16597a(String str) {
        String a;
        C4190l<Void> lVar;
        synchronized (this.f25169c) {
            a = this.f25169c.m16497a();
            C4504y yVar = this.f25169c;
            StringBuilder sb = new StringBuilder(String.valueOf(a).length() + 1 + String.valueOf(str).length());
            sb.append(a);
            sb.append(",");
            sb.append(str);
            yVar.m16496a(sb.toString());
        }
        lVar = new C4190l<>();
        this.f25168b.put(Integer.valueOf(this.f25167a + (TextUtils.isEmpty(a) ? 0 : a.split(",").length - 1)), lVar);
        return lVar.m18152a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final synchronized boolean m16600a() {
        return m16596b() != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000c, code lost:
        if (com.google.firebase.iid.FirebaseInstanceId.m16626j() == false) goto L_0x0015;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
        android.util.Log.d("FirebaseInstanceId", "topic sync succeeded");
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
        return true;
     */
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m16599a(com.google.firebase.iid.FirebaseInstanceId r5) {
        /*
            r4 = this;
        L_0x0000:
            monitor-enter(r4)
            java.lang.String r0 = r4.m16596b()     // Catch: all -> 0x0042
            r1 = 1
            if (r0 != 0) goto L_0x0017
            boolean r5 = com.google.firebase.iid.FirebaseInstanceId.m16626j()     // Catch: all -> 0x0042
            if (r5 == 0) goto L_0x0015
            java.lang.String r5 = "FirebaseInstanceId"
            java.lang.String r0 = "topic sync succeeded"
            android.util.Log.d(r5, r0)     // Catch: all -> 0x0042
        L_0x0015:
            monitor-exit(r4)     // Catch: all -> 0x0042
            return r1
        L_0x0017:
            monitor-exit(r4)     // Catch: all -> 0x0042
            boolean r2 = m16598a(r5, r0)
            if (r2 != 0) goto L_0x0020
            r5 = 0
            return r5
        L_0x0020:
            monitor-enter(r4)
            java.util.Map<java.lang.Integer, com.google.android.gms.tasks.l<java.lang.Void>> r2 = r4.f25168b     // Catch: all -> 0x003f
            int r3 = r4.f25167a     // Catch: all -> 0x003f
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: all -> 0x003f
            java.lang.Object r2 = r2.remove(r3)     // Catch: all -> 0x003f
            com.google.android.gms.tasks.l r2 = (com.google.android.gms.tasks.C4190l) r2     // Catch: all -> 0x003f
            r4.m16595b(r0)     // Catch: all -> 0x003f
            int r0 = r4.f25167a     // Catch: all -> 0x003f
            int r0 = r0 + r1
            r4.f25167a = r0     // Catch: all -> 0x003f
            monitor-exit(r4)     // Catch: all -> 0x003f
            if (r2 == 0) goto L_0x0000
            r0 = 0
            r2.m18149a(r0)
            goto L_0x0000
        L_0x003f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: all -> 0x003f
            throw r5
        L_0x0042:
            r5 = move-exception
            monitor-exit(r4)     // Catch: all -> 0x0042
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.iid.C4456ac.m16599a(com.google.firebase.iid.FirebaseInstanceId):boolean");
    }

    @Nullable
    @GuardedBy("this")
    /* renamed from: b */
    private final String m16596b() {
        String a;
        synchronized (this.f25169c) {
            a = this.f25169c.m16497a();
        }
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        String[] split = a.split(",");
        if (split.length <= 1 || TextUtils.isEmpty(split[1])) {
            return null;
        }
        return split[1];
    }

    /* renamed from: b */
    private final synchronized boolean m16595b(String str) {
        synchronized (this.f25169c) {
            String a = this.f25169c.m16497a();
            String valueOf = String.valueOf(",");
            String valueOf2 = String.valueOf(str);
            if (!a.startsWith(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf))) {
                return false;
            }
            String valueOf3 = String.valueOf(",");
            String valueOf4 = String.valueOf(str);
            this.f25169c.m16496a(a.substring((valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3)).length()));
            return true;
        }
    }

    @WorkerThread
    /* renamed from: a */
    private static boolean m16598a(FirebaseInstanceId firebaseInstanceId, String str) {
        String[] split = str.split("!");
        if (split.length == 2) {
            String str2 = split[0];
            String str3 = split[1];
            char c = 65535;
            try {
                int hashCode = str2.hashCode();
                if (hashCode != 83) {
                    if (hashCode == 85 && str2.equals("U")) {
                        c = 1;
                    }
                } else if (str2.equals(ExifInterface.f6152el)) {
                    c = 0;
                }
                switch (c) {
                    case 0:
                        firebaseInstanceId.m16641b(str3);
                        if (FirebaseInstanceId.m16626j()) {
                            Log.d("FirebaseInstanceId", "subscribe operation succeeded");
                            break;
                        }
                        break;
                    case 1:
                        firebaseInstanceId.m16636c(str3);
                        if (FirebaseInstanceId.m16626j()) {
                            Log.d("FirebaseInstanceId", "unsubscribe operation succeeded");
                            break;
                        }
                        break;
                }
            } catch (IOException e) {
                String valueOf = String.valueOf(e.getMessage());
                Log.e("FirebaseInstanceId", valueOf.length() != 0 ? "Topic sync failed: ".concat(valueOf) : new String("Topic sync failed: "));
                return false;
            }
        }
        return true;
    }
}
