package com.amap.api.p215b.p216a;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* renamed from: com.amap.api.b.a.cr */
/* loaded from: classes.dex */
public class ManifestConfig {

    /* renamed from: a */
    public static C2366r f11237a;

    /* renamed from: b */
    private static ManifestConfig f11238b;

    /* renamed from: c */
    private static Context f11239c;

    /* renamed from: d */
    private HandlerC2327a f11240d;

    /* renamed from: e */
    private HandlerThread f11241e = new HandlerThread("manifestThread") { // from class: com.amap.api.b.a.cr.1
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0098, code lost:
            if (r9.f11242a.f11240d != null) goto L_0x00ad;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00b8, code lost:
            java.lang.Thread.sleep(10000);
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00bc, code lost:
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00bd, code lost:
            r0.printStackTrace();
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00c0, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
            return;
         */
        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r9 = this;
                java.lang.String r0 = "run"
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                java.lang.String r2 = "ManifestConfigThread"
                r1.setName(r2)
                android.os.Message r1 = new android.os.Message
                r1.<init>()
                r2 = 3
                android.content.Context r3 = com.amap.api.p215b.p216a.ManifestConfig.m13295a()     // Catch: Throwable -> 0x009d
                r4 = 0
                com.amap.api.b.a.r r5 = com.amap.api.p215b.p216a.C2324cn.m13322a(r4)     // Catch: Throwable -> 0x009d
                java.lang.String r6 = "11K;001"
                r7 = 0
                com.amap.api.b.a.k$a r3 = com.amap.api.p215b.p216a.C2345k.m13226a(r3, r5, r6, r7)     // Catch: Throwable -> 0x009d
                if (r3 == 0) goto L_0x0036
                com.amap.api.b.a.k$a$a r5 = r3.f11340x     // Catch: Throwable -> 0x009d
                if (r5 == 0) goto L_0x0036
                com.amap.api.b.a.cs r5 = new com.amap.api.b.a.cs     // Catch: Throwable -> 0x009d
                com.amap.api.b.a.k$a$a r6 = r3.f11340x     // Catch: Throwable -> 0x009d
                boolean r6 = r6.f11344b     // Catch: Throwable -> 0x009d
                com.amap.api.b.a.k$a$a r8 = r3.f11340x     // Catch: Throwable -> 0x009d
                boolean r8 = r8.f11343a     // Catch: Throwable -> 0x009d
                r5.<init>(r6, r8)     // Catch: Throwable -> 0x009d
                r1.obj = r5     // Catch: Throwable -> 0x009d
            L_0x0036:
                if (r3 == 0) goto L_0x0090
                com.amap.api.b.a.k$a$d r5 = r3.f11341y     // Catch: Throwable -> 0x009d
                if (r5 == 0) goto L_0x0090
                com.amap.api.b.a.k$a$d r3 = r3.f11341y     // Catch: Throwable -> 0x009d
                if (r3 == 0) goto L_0x0080
                java.lang.String r5 = r3.f11354b     // Catch: Throwable -> 0x009d
                java.lang.String r6 = r3.f11353a     // Catch: Throwable -> 0x009d
                java.lang.String r3 = r3.f11355c     // Catch: Throwable -> 0x009d
                boolean r8 = android.text.TextUtils.isEmpty(r5)     // Catch: Throwable -> 0x009d
                if (r8 != 0) goto L_0x006f
                boolean r8 = android.text.TextUtils.isEmpty(r6)     // Catch: Throwable -> 0x009d
                if (r8 != 0) goto L_0x006f
                boolean r8 = android.text.TextUtils.isEmpty(r3)     // Catch: Throwable -> 0x009d
                if (r8 == 0) goto L_0x0059
                goto L_0x006f
            L_0x0059:
                com.amap.api.b.a.aq r7 = new com.amap.api.b.a.aq     // Catch: Throwable -> 0x009d
                r7.<init>(r6, r5, r3)     // Catch: Throwable -> 0x009d
                com.amap.api.b.a.ap r3 = new com.amap.api.b.a.ap     // Catch: Throwable -> 0x009d
                android.content.Context r5 = com.amap.api.p215b.p216a.ManifestConfig.m13295a()     // Catch: Throwable -> 0x009d
                com.amap.api.b.a.r r4 = com.amap.api.p215b.p216a.C2324cn.m13322a(r4)     // Catch: Throwable -> 0x009d
                r3.<init>(r5, r7, r4)     // Catch: Throwable -> 0x009d
                r3.m13596a()     // Catch: Throwable -> 0x009d
                goto L_0x0090
            L_0x006f:
                com.amap.api.b.a.ap r3 = new com.amap.api.b.a.ap     // Catch: Throwable -> 0x009d
                android.content.Context r5 = com.amap.api.p215b.p216a.ManifestConfig.m13295a()     // Catch: Throwable -> 0x009d
                com.amap.api.b.a.r r4 = com.amap.api.p215b.p216a.C2324cn.m13322a(r4)     // Catch: Throwable -> 0x009d
                r3.<init>(r5, r7, r4)     // Catch: Throwable -> 0x009d
                r3.m13596a()     // Catch: Throwable -> 0x009d
                goto L_0x0090
            L_0x0080:
                com.amap.api.b.a.ap r3 = new com.amap.api.b.a.ap     // Catch: Throwable -> 0x009d
                android.content.Context r5 = com.amap.api.p215b.p216a.ManifestConfig.m13295a()     // Catch: Throwable -> 0x009d
                com.amap.api.b.a.r r4 = com.amap.api.p215b.p216a.C2324cn.m13322a(r4)     // Catch: Throwable -> 0x009d
                r3.<init>(r5, r7, r4)     // Catch: Throwable -> 0x009d
                r3.m13596a()     // Catch: Throwable -> 0x009d
            L_0x0090:
                r1.what = r2
                com.amap.api.b.a.cr r0 = com.amap.api.p215b.p216a.ManifestConfig.this
                com.amap.api.b.a.cr$a r0 = com.amap.api.p215b.p216a.ManifestConfig.m13293a(r0)
                if (r0 == 0) goto L_0x00b6
                goto L_0x00ad
            L_0x009b:
                r0 = move-exception
                goto L_0x00c1
            L_0x009d:
                r3 = move-exception
                java.lang.String r4 = "ManifestConfig"
                com.amap.api.p215b.p216a.C2325co.m13318a(r3, r4, r0)     // Catch: all -> 0x009b
                r1.what = r2
                com.amap.api.b.a.cr r0 = com.amap.api.p215b.p216a.ManifestConfig.this
                com.amap.api.b.a.cr$a r0 = com.amap.api.p215b.p216a.ManifestConfig.m13293a(r0)
                if (r0 == 0) goto L_0x00b6
            L_0x00ad:
                com.amap.api.b.a.cr r0 = com.amap.api.p215b.p216a.ManifestConfig.this
                com.amap.api.b.a.cr$a r0 = com.amap.api.p215b.p216a.ManifestConfig.m13293a(r0)
                r0.sendMessage(r1)
            L_0x00b6:
                r0 = 10000(0x2710, double:4.9407E-320)
                java.lang.Thread.sleep(r0)     // Catch: InterruptedException -> 0x00bc
                goto L_0x00c0
            L_0x00bc:
                r0 = move-exception
                r0.printStackTrace()
            L_0x00c0:
                return
            L_0x00c1:
                r1.what = r2
                com.amap.api.b.a.cr r2 = com.amap.api.p215b.p216a.ManifestConfig.this
                com.amap.api.b.a.cr$a r2 = com.amap.api.p215b.p216a.ManifestConfig.m13293a(r2)
                if (r2 == 0) goto L_0x00d4
                com.amap.api.b.a.cr r2 = com.amap.api.p215b.p216a.ManifestConfig.this
                com.amap.api.b.a.cr$a r2 = com.amap.api.p215b.p216a.ManifestConfig.m13293a(r2)
                r2.sendMessage(r1)
            L_0x00d4:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p215b.p216a.ManifestConfig.HandlerThreadC23261.run():void");
        }
    };

    private ManifestConfig(Context context) {
        f11239c = context;
        f11237a = C2324cn.m13322a(false);
        try {
            this.f11240d = new HandlerC2327a(Looper.getMainLooper());
            this.f11241e.start();
        } catch (Throwable th) {
            C2325co.m13318a(th, "ManifestConfig", "ManifestConfig");
        }
    }

    /* renamed from: a */
    public static ManifestConfig m13294a(Context context) {
        if (f11238b == null) {
            f11238b = new ManifestConfig(context);
        }
        return f11238b;
    }

    /* compiled from: ManifestConfig.java */
    /* renamed from: com.amap.api.b.a.cr$a */
    /* loaded from: classes.dex */
    class HandlerC2327a extends Handler {

        /* renamed from: a */
        String f11243a = "handleMessage";

        public HandlerC2327a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message != null && message.what == 3) {
                try {
                    ManifestResult csVar = (ManifestResult) message.obj;
                    if (csVar == null) {
                        csVar = new ManifestResult(false, false);
                    }
                    C2226ae.m13675a(ManifestConfig.f11239c, C2324cn.m13322a(csVar.m13292a()));
                    ManifestConfig.f11237a = C2324cn.m13322a(csVar.m13292a());
                } catch (Throwable th) {
                    C2325co.m13318a(th, "ManifestConfig", this.f11243a);
                }
            }
        }
    }
}
