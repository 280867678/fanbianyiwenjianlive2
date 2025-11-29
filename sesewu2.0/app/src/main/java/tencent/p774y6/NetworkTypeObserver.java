package tencent.p774y6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: tencent.y6.z */
/* loaded from: classes.dex */
public final class NetworkTypeObserver {

    /* renamed from: e */
    public static NetworkTypeObserver f26417e;

    /* renamed from: a */
    public final Handler f26418a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public final CopyOnWriteArrayList<WeakReference<AbstractC6972b>> f26419b = new CopyOnWriteArrayList<>();

    /* renamed from: c */
    public final Object f26420c = new Object();

    /* renamed from: d */
    public int f26421d = 0;

    /* compiled from: NetworkTypeObserver.java */
    /* renamed from: tencent.y6.z$b */
    /* loaded from: classes.dex */
    public interface AbstractC6972b {
        /* renamed from: a */
        void mo558a(int i);
    }

    /* compiled from: NetworkTypeObserver.java */
    /* renamed from: tencent.y6.z$c */
    /* loaded from: classes.dex */
    public final class C6973c extends BroadcastReceiver {
        public C6973c(C6971a aVar) {
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x006c A[Catch: RuntimeException -> 0x0079, TryCatch #0 {RuntimeException -> 0x0079, blocks: (B:31:0x0055, B:33:0x006c, B:34:0x0070, B:35:0x0075), top: B:41:0x0055 }] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0070 A[Catch: RuntimeException -> 0x0079, TryCatch #0 {RuntimeException -> 0x0079, blocks: (B:31:0x0055, B:33:0x006c, B:34:0x0070, B:35:0x0075), top: B:41:0x0055 }] */
        @Override // android.content.BroadcastReceiver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onReceive(android.content.Context r10, android.content.Intent r11) {
            /*
                r9 = this;
                java.lang.String r11 = "connectivity"
                java.lang.Object r11 = r10.getSystemService(r11)
                android.net.ConnectivityManager r11 = (android.net.ConnectivityManager) r11
                r0 = 29
                r1 = 5
                r2 = 1
                r3 = 0
                if (r11 != 0) goto L10
                goto L4e
            L10:
                android.net.NetworkInfo r11 = r11.getActiveNetworkInfo()     // Catch: java.lang.SecurityException -> L4e
                if (r11 == 0) goto L4c
                boolean r4 = r11.isConnected()
                if (r4 != 0) goto L1d
                goto L4c
            L1d:
                int r4 = r11.getType()
                r5 = 2
                r6 = 9
                r7 = 6
                r8 = 4
                if (r4 == 0) goto L37
                if (r4 == r2) goto L4f
                if (r4 == r8) goto L37
                if (r4 == r1) goto L37
                if (r4 == r7) goto L46
                if (r4 == r6) goto L35
                r5 = 8
                goto L4f
            L35:
                r5 = 7
                goto L4f
            L37:
                int r11 = r11.getSubtype()
                switch(r11) {
                    case 1: goto L4a;
                    case 2: goto L4a;
                    case 3: goto L48;
                    case 4: goto L48;
                    case 5: goto L48;
                    case 6: goto L48;
                    case 7: goto L48;
                    case 8: goto L48;
                    case 9: goto L48;
                    case 10: goto L48;
                    case 11: goto L48;
                    case 12: goto L48;
                    case 13: goto L46;
                    case 14: goto L48;
                    case 15: goto L48;
                    case 16: goto L3e;
                    case 17: goto L48;
                    case 18: goto L4f;
                    case 19: goto L3e;
                    case 20: goto L40;
                    default: goto L3e;
                }
            L3e:
                r5 = r7
                goto L4f
            L40:
                int r11 = tencent.p774y6.C6958m0.f26345a
                if (r11 < r0) goto L4e
                r5 = r6
                goto L4f
            L46:
                r5 = r1
                goto L4f
            L48:
                r5 = r8
                goto L4f
            L4a:
                r5 = 3
                goto L4f
            L4c:
                r5 = r2
                goto L4f
            L4e:
                r5 = r3
            L4f:
                if (r5 != r1) goto L79
                int r11 = tencent.p774y6.C6958m0.f26345a
                if (r11 < r0) goto L79
                java.lang.String r0 = "phone"
                java.lang.Object r10 = r10.getSystemService(r0)     // Catch: java.lang.RuntimeException -> L79
                android.telephony.TelephonyManager r10 = (android.telephony.TelephonyManager) r10     // Catch: java.lang.RuntimeException -> L79
                java.util.Objects.requireNonNull(r10)     // Catch: java.lang.RuntimeException -> L79
                tencent.y6.z$d r0 = new tencent.y6.z$d     // Catch: java.lang.RuntimeException -> L79
                tencent.y6.z r1 = tencent.p774y6.NetworkTypeObserver.this     // Catch: java.lang.RuntimeException -> L79
                r4 = 0
                r0.<init>(r4)     // Catch: java.lang.RuntimeException -> L79
                r1 = 31
                if (r11 >= r1) goto L70
                r10.listen(r0, r2)     // Catch: java.lang.RuntimeException -> L79
                goto L75
            L70:
                r11 = 1048576(0x100000, float:1.469368E-39)
                r10.listen(r0, r11)     // Catch: java.lang.RuntimeException -> L79
            L75:
                r10.listen(r0, r3)     // Catch: java.lang.RuntimeException -> L79
                return
            L79:
                tencent.y6.z r10 = tencent.p774y6.NetworkTypeObserver.this
                tencent.p774y6.NetworkTypeObserver.m559a(r10, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p774y6.NetworkTypeObserver.C6973c.onReceive(android.content.Context, android.content.Intent):void");
        }
    }

    /* compiled from: NetworkTypeObserver.java */
    /* renamed from: tencent.y6.z$d */
    /* loaded from: classes.dex */
    public class C6974d extends PhoneStateListener {
        public C6974d(C6971a aVar) {
        }

        @Override // android.telephony.PhoneStateListener
        public void onServiceStateChanged(ServiceState serviceState) {
            String serviceState2 = serviceState == null ? "" : serviceState.toString();
            NetworkTypeObserver.m559a(NetworkTypeObserver.this, serviceState2.contains("nrState=CONNECTED") || serviceState2.contains("nrState=NOT_RESTRICTED") ? 10 : 5);
        }
    }

    public NetworkTypeObserver(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new C6973c(null), intentFilter);
    }

    /* renamed from: a */
    public static void m559a(NetworkTypeObserver zVar, int i) {
        synchronized (zVar.f26420c) {
            if (zVar.f26421d != i) {
                zVar.f26421d = i;
                Iterator<WeakReference<AbstractC6972b>> it = zVar.f26419b.iterator();
                while (it.hasNext()) {
                    WeakReference<AbstractC6972b> next = it.next();
                    AbstractC6972b bVar = next.get();
                    if (bVar != null) {
                        bVar.mo558a(i);
                    } else {
                        zVar.f26419b.remove(next);
                    }
                }
            }
        }
    }
}
