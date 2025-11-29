package com.duoduo.util;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: KwThreadPool.java */
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    private static final int f5028a = 3;

    /* renamed from: b  reason: collision with root package name */
    private static volatile int f5029b;

    /* renamed from: c  reason: collision with root package name */
    private static c[] f5030c = new c[3];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: KwThreadPool.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
        /* renamed from: ًٌٌٌٍٍَُُُِِِْْْْْْٖٖٖٟٟٞٛ٘ٚٞٔ٘ٞٙٚٛ٘ٚٗٛ٘  reason: not valid java name and contains not printable characters */
        private static int m4123(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 754349306;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍٍَُُُِِّّّّّْْْْٟٜٖٟٟٕٜٜ٘ٝٝٞٛٛٛٚٚٗٚٞٙ  reason: not valid java name and contains not printable characters */
        private static String m4124(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 8726));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 38077));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 23614));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* compiled from: KwThreadPool.java */
    /* loaded from: classes.dex */
    public enum b {
        NORMAL,
        NET,
        IMMEDIATELY;

        /* renamed from: ًًًٌٌٍٍِِِّّْْٖٖٜٜٜٜٟٜ٘ٛٛٞٗٚٚٓٗٙٝٞٛٗٙ٘ٔٙ  reason: not valid java name and contains not printable characters */
        private static String m4125(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 15236));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 60838));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 37065));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٍِِِِّّْْْٕٟٟٕٜٕٟٟٖٕٟٖٙٝٙٔ٘ٚٞٙٛٛٞٗٓٚ٘ٛٝ  reason: not valid java name and contains not printable characters */
        private static int m4126(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 627825054;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: KwThreadPool.java */
    /* loaded from: classes.dex */
    public static final class c extends Thread {

        /* renamed from: a  reason: collision with root package name */
        private volatile Runnable f5032a;

        /* renamed from: b  reason: collision with root package name */
        private volatile int f5033b;

        /* renamed from: c  reason: collision with root package name */
        private volatile boolean f5034c;

        private c() {
        }

        /* renamed from: ًًًًٌٌٌٌَُُُِّّٜٖٖٖٖٜٟٕٜٝٓٛٝٙٙٚٙٓ٘ٞٝٔٓ٘ٞ  reason: not valid java name and contains not printable characters */
        private static String m4127(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 17797));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 8546));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 65438));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍَََُُُُُّّٖٕٖٟٛٞٗٚٚٔٞٝٝٔٔٔٝٛٞٓٔ٘ٝٗ٘ٚ  reason: not valid java name and contains not printable characters */
        private static int m4128(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1723413395);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(Runnable runnable, int i2) {
            this.f5032a = runnable;
            setName(m4127("䗎ℕￊﾗ䗷ℇ\uffffﾛ䗕ℍ\ufff1ﾓ").intern());
            this.f5033b = i2;
            if (!this.f5034c) {
                start();
                this.f5034c = true;
                return;
            }
            synchronized (this) {
                notify();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
            wait();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r3 = this;
            L_0x0000:
                int r0 = r3.f5033b
                android.os.Process.setThreadPriority(r0)
                java.lang.Runnable r0 = r3.f5032a
                r0.run()
                int r0 = com.duoduo.util.w.a()
                r1 = 3
                if (r0 < r1) goto L_0x0012
                goto L_0x0035
            L_0x0012:
                monitor-enter(r3)
                com.duoduo.util.w$c[] r0 = com.duoduo.util.w.c()     // Catch: all -> 0x003c
                monitor-enter(r0)     // Catch: all -> 0x003c
                int r2 = com.duoduo.util.w.a()     // Catch: all -> 0x0039
                if (r2 < r1) goto L_0x0021
                monitor-exit(r0)     // Catch: all -> 0x0039
                monitor-exit(r3)     // Catch: all -> 0x003c
                goto L_0x0035
            L_0x0021:
                com.duoduo.util.w$c[] r1 = com.duoduo.util.w.c()     // Catch: all -> 0x0039
                int r2 = com.duoduo.util.w.a()     // Catch: all -> 0x0039
                r1[r2] = r3     // Catch: all -> 0x0039
                com.duoduo.util.w.b()     // Catch: all -> 0x0039
                monitor-exit(r0)     // Catch: all -> 0x0039
                r3.wait()     // Catch: InterruptedException -> 0x0034, all -> 0x003c
                monitor-exit(r3)     // Catch: all -> 0x003c
                goto L_0x0000
            L_0x0034:
                monitor-exit(r3)     // Catch: all -> 0x003c
            L_0x0035:
                r0 = 0
                r3.f5034c = r0
                return
            L_0x0039:
                r1 = move-exception
                monitor-exit(r0)     // Catch: all -> 0x0039
                throw r1     // Catch: all -> 0x003c
            L_0x003c:
                r0 = move-exception
                monitor-exit(r3)     // Catch: all -> 0x003c
                goto L_0x0040
            L_0x003f:
                throw r0
            L_0x0040:
                goto L_0x003f
            */
            throw new UnsupportedOperationException("Method not decompiled: com.duoduo.util.w.c.run():void");
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    private w() {
    }

    static /* synthetic */ int b() {
        int i2 = f5029b + 1;
        f5029b = i2;
        return i2;
    }

    private static c d() {
        if (f5029b == 0) {
            return new c(null);
        }
        synchronized (f5030c) {
            if (f5029b == 0) {
                return new c(null);
            }
            f5029b--;
            c cVar = f5030c[f5029b];
            f5030c[f5029b] = null;
            return cVar;
        }
    }

    /* renamed from: ًًٌٌٌٍٍََََِْْْْٖٕٜٖٖٖٟٖٔٝ٘ٛٙٛ٘ٞٓٛٛٚٛ٘ٗٗ  reason: not valid java name and contains not printable characters */
    private static int m4121(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1308851072;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٍٍٍََُُُِِّّّْْٜٖٖٜٕٜٙٞٝٝٙٚٙٛٝٞٝٙٙٚٚٛٞٓ  reason: not valid java name and contains not printable characters */
    private static String m4122(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 35199));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7215));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 18248));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static void a(b bVar, Runnable runnable) {
        b bVar2 = b.NET;
        d().a(runnable, 0);
    }
}
