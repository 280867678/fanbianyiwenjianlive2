package com.google.firebase.iid;

import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import b.b.a;
import com.google.android.gms.tasks.k;
import com.google.android.gms.tasks.l;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class d0 {
    @GuardedBy("this")

    /* renamed from: a  reason: collision with root package name */
    private int f7108a = 0;
    @GuardedBy("this")

    /* renamed from: b  reason: collision with root package name */
    private final Map<Integer, l<Void>> f7109b = new a();
    @GuardedBy("itself")

    /* renamed from: c  reason: collision with root package name */
    private final z f7110c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d0(z zVar) {
        this.f7110c = zVar;
    }

    @Nullable
    @GuardedBy("this")
    private final String b() {
        String a2;
        synchronized (this.f7110c) {
            a2 = this.f7110c.a();
        }
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        String[] split = a2.split(",");
        if (split.length <= 1 || TextUtils.isEmpty(split[1])) {
            return null;
        }
        return split[1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized k<Void> a(String str) {
        String a2;
        l<Void> lVar;
        synchronized (this.f7110c) {
            a2 = this.f7110c.a();
            z zVar = this.f7110c;
            StringBuilder sb = new StringBuilder(String.valueOf(a2).length() + 1 + String.valueOf(str).length());
            sb.append(a2);
            sb.append(",");
            sb.append(str);
            zVar.a(sb.toString());
        }
        lVar = new l<>();
        this.f7109b.put(Integer.valueOf(this.f7108a + (TextUtils.isEmpty(a2) ? 0 : a2.split(",").length - 1)), lVar);
        return lVar.a();
    }

    private final synchronized boolean b(String str) {
        synchronized (this.f7110c) {
            String a2 = this.f7110c.a();
            String valueOf = String.valueOf(str);
            if (!a2.startsWith(valueOf.length() != 0 ? ",".concat(valueOf) : new String(","))) {
                return false;
            }
            String valueOf2 = String.valueOf(str);
            this.f7110c.a(a2.substring((valueOf2.length() != 0 ? ",".concat(valueOf2) : new String(",")).length()));
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized boolean a() {
        return b() != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000c, code lost:
        if (com.google.firebase.iid.FirebaseInstanceId.r() == false) goto L_0x0015;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
        android.util.Log.d("FirebaseInstanceId", "topic sync succeeded");
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
        return true;
     */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(com.google.firebase.iid.FirebaseInstanceId r5) {
        /*
            r4 = this;
        L_0x0000:
            monitor-enter(r4)
            java.lang.String r0 = r4.b()     // Catch: all -> 0x0042
            r1 = 1
            if (r0 != 0) goto L_0x0017
            boolean r5 = com.google.firebase.iid.FirebaseInstanceId.r()     // Catch: all -> 0x0042
            if (r5 == 0) goto L_0x0015
            java.lang.String r5 = "FirebaseInstanceId"
            java.lang.String r0 = "topic sync succeeded"
            android.util.Log.d(r5, r0)     // Catch: all -> 0x0042
        L_0x0015:
            monitor-exit(r4)     // Catch: all -> 0x0042
            return r1
        L_0x0017:
            monitor-exit(r4)     // Catch: all -> 0x0042
            boolean r2 = a(r5, r0)
            if (r2 != 0) goto L_0x0020
            r5 = 0
            return r5
        L_0x0020:
            monitor-enter(r4)
            java.util.Map<java.lang.Integer, com.google.android.gms.tasks.l<java.lang.Void>> r2 = r4.f7109b     // Catch: all -> 0x003f
            int r3 = r4.f7108a     // Catch: all -> 0x003f
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: all -> 0x003f
            java.lang.Object r2 = r2.remove(r3)     // Catch: all -> 0x003f
            com.google.android.gms.tasks.l r2 = (com.google.android.gms.tasks.l) r2     // Catch: all -> 0x003f
            r4.b(r0)     // Catch: all -> 0x003f
            int r0 = r4.f7108a     // Catch: all -> 0x003f
            int r0 = r0 + r1
            r4.f7108a = r0     // Catch: all -> 0x003f
            monitor-exit(r4)     // Catch: all -> 0x003f
            if (r2 == 0) goto L_0x0000
            r0 = 0
            r2.a(r0)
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.iid.d0.a(com.google.firebase.iid.FirebaseInstanceId):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
        if (r4 == 1) goto L_0x0038;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
        r7.c(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
        if (com.google.firebase.iid.FirebaseInstanceId.r() == false) goto L_0x0075;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
        android.util.Log.d("FirebaseInstanceId", "unsubscribe operation succeeded");
     */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean a(com.google.firebase.iid.FirebaseInstanceId r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "FirebaseInstanceId"
            java.lang.String r1 = "!"
            java.lang.String[] r8 = r8.split(r1)
            int r1 = r8.length
            r2 = 1
            r3 = 2
            if (r1 != r3) goto L_0x0075
            r1 = 0
            r3 = r8[r1]
            r8 = r8[r2]
            r4 = -1
            int r5 = r3.hashCode()     // Catch: IOException -> 0x0056
            r6 = 83
            if (r5 == r6) goto L_0x002a
            r6 = 85
            if (r5 == r6) goto L_0x0020
            goto L_0x0033
        L_0x0020:
            java.lang.String r5 = "U"
            boolean r3 = r3.equals(r5)     // Catch: IOException -> 0x0056
            if (r3 == 0) goto L_0x0033
            r4 = 1
            goto L_0x0033
        L_0x002a:
            java.lang.String r5 = "S"
            boolean r3 = r3.equals(r5)     // Catch: IOException -> 0x0056
            if (r3 == 0) goto L_0x0033
            r4 = 0
        L_0x0033:
            if (r4 == 0) goto L_0x0047
            if (r4 == r2) goto L_0x0038
            goto L_0x0075
        L_0x0038:
            r7.c(r8)     // Catch: IOException -> 0x0056
            boolean r7 = com.google.firebase.iid.FirebaseInstanceId.r()     // Catch: IOException -> 0x0056
            if (r7 == 0) goto L_0x0075
            java.lang.String r7 = "unsubscribe operation succeeded"
            android.util.Log.d(r0, r7)     // Catch: IOException -> 0x0056
            goto L_0x0075
        L_0x0047:
            r7.b(r8)     // Catch: IOException -> 0x0056
            boolean r7 = com.google.firebase.iid.FirebaseInstanceId.r()     // Catch: IOException -> 0x0056
            if (r7 == 0) goto L_0x0075
            java.lang.String r7 = "subscribe operation succeeded"
            android.util.Log.d(r0, r7)     // Catch: IOException -> 0x0056
            goto L_0x0075
        L_0x0056:
            r7 = move-exception
            java.lang.String r8 = "Topic sync failed: "
            java.lang.String r7 = r7.getMessage()
            java.lang.String r7 = java.lang.String.valueOf(r7)
            int r2 = r7.length()
            if (r2 == 0) goto L_0x006c
            java.lang.String r7 = r8.concat(r7)
            goto L_0x0071
        L_0x006c:
            java.lang.String r7 = new java.lang.String
            r7.<init>(r8)
        L_0x0071:
            android.util.Log.e(r0, r7)
            return r1
        L_0x0075:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.iid.d0.a(com.google.firebase.iid.FirebaseInstanceId, java.lang.String):boolean");
    }
}
