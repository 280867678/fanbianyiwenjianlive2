package tencent.p186f7;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.d0 */
/* loaded from: classes.dex */
public final class ServiceConnectionC1873d0 implements ServiceConnection {

    /* renamed from: a */
    public final Map<ServiceConnection, ServiceConnection> f8991a = new HashMap();

    /* renamed from: b */
    public int f8992b = 2;

    /* renamed from: c */
    public boolean f8993c;

    /* renamed from: d */
    public IBinder f8994d;

    /* renamed from: e */
    public final C1871c0 f8995e;

    /* renamed from: f */
    public ComponentName f8996f;

    /* renamed from: g */
    public final /* synthetic */ C1878f0 f8997g;

    public ServiceConnectionC1873d0(C1878f0 f0Var, C1871c0 c0Var) {
        this.f8997g = f0Var;
        this.f8995e = c0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m8672a(java.lang.String r10, java.util.concurrent.Executor r11) {
        /*
            r9 = this;
            r0 = 3
            r9.f8992b = r0
            tencent.f7.f0 r0 = r9.f8997g
            tencent.h7.a r1 = r0.f9006g
            android.content.Context r2 = r0.f9003d
            tencent.f7.c0 r0 = r9.f8995e
            java.lang.String r3 = "ConnectionStatusConfig"
            java.lang.String r4 = r0.f8973a
            r5 = 0
            if (r4 == 0) goto L79
            boolean r4 = r0.f8976d
            if (r4 == 0) goto L67
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r6 = r0.f8973a
            java.lang.String r7 = "serviceActionBundleKey"
            r4.putString(r7, r6)
            android.content.ContentResolver r6 = r2.getContentResolver()     // Catch: java.lang.IllegalArgumentException -> L2f
            android.net.Uri r7 = tencent.p186f7.C1871c0.f8972e     // Catch: java.lang.IllegalArgumentException -> L2f
            java.lang.String r8 = "serviceIntentCall"
            android.os.Bundle r4 = r6.call(r7, r8, r5, r4)     // Catch: java.lang.IllegalArgumentException -> L2f
            goto L3e
        L2f:
            r4 = move-exception
            java.lang.String r4 = r4.toString()
            java.lang.String r6 = "Dynamic intent resolution failed: "
            java.lang.String r4 = r6.concat(r4)
            android.util.Log.w(r3, r4)
            r4 = r5
        L3e:
            if (r4 != 0) goto L41
            goto L4a
        L41:
            java.lang.String r5 = "serviceResponseIntentKey"
            android.os.Parcelable r4 = r4.getParcelable(r5)
            r5 = r4
            android.content.Intent r5 = (android.content.Intent) r5
        L4a:
            if (r5 != 0) goto L67
            java.lang.String r4 = r0.f8973a
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r6 = "Dynamic lookup for intent failed for action: "
            int r7 = r4.length()
            if (r7 == 0) goto L5f
            java.lang.String r4 = r6.concat(r4)
            goto L64
        L5f:
            java.lang.String r4 = new java.lang.String
            r4.<init>(r6)
        L64:
            android.util.Log.w(r3, r4)
        L67:
            if (r5 == 0) goto L6a
            goto L82
        L6a:
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r4 = r0.f8973a
            r3.<init>(r4)
            java.lang.String r0 = r0.f8974b
            android.content.Intent r0 = r3.setPackage(r0)
            r4 = r0
            goto L83
        L79:
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            android.content.Intent r5 = r0.setComponent(r5)
        L82:
            r4 = r5
        L83:
            tencent.f7.c0 r0 = r9.f8995e
            int r6 = r0.f8975c
            r7 = 1
            r3 = r10
            r5 = r9
            r8 = r11
            boolean r10 = r1.m8321d(r2, r3, r4, r5, r6, r7, r8)
            r9.f8993c = r10
            if (r10 == 0) goto Laa
            tencent.f7.f0 r10 = r9.f8997g
            android.os.Handler r10 = r10.f9004e
            tencent.f7.c0 r11 = r9.f8995e
            r0 = 1
            android.os.Message r10 = r10.obtainMessage(r0, r11)
            tencent.f7.f0 r11 = r9.f8997g
            android.os.Handler r11 = r11.f9004e
            tencent.f7.f0 r0 = r9.f8997g
            long r0 = r0.f9008i
            r11.sendMessageDelayed(r10, r0)
            return
        Laa:
            r10 = 2
            r9.f8992b = r10
            tencent.f7.f0 r10 = r9.f8997g     // Catch: java.lang.IllegalArgumentException -> Lb6
            tencent.h7.a r11 = r10.f9006g     // Catch: java.lang.IllegalArgumentException -> Lb6
            android.content.Context r10 = r10.f9003d     // Catch: java.lang.IllegalArgumentException -> Lb6
            r11.m8322c(r10, r9)     // Catch: java.lang.IllegalArgumentException -> Lb6
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p186f7.ServiceConnectionC1873d0.m8672a(java.lang.String, java.util.concurrent.Executor):void");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f8997g.f9002c) {
            this.f8997g.f9004e.removeMessages(1, this.f8995e);
            this.f8994d = iBinder;
            this.f8996f = componentName;
            for (ServiceConnection serviceConnection : this.f8991a.values()) {
                serviceConnection.onServiceConnected(componentName, iBinder);
            }
            this.f8992b = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f8997g.f9002c) {
            this.f8997g.f9004e.removeMessages(1, this.f8995e);
            this.f8994d = null;
            this.f8996f = componentName;
            for (ServiceConnection serviceConnection : this.f8991a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.f8992b = 2;
        }
    }
}
