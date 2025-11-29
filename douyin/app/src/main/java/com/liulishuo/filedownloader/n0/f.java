package com.liulishuo.filedownloader.n0;

/* compiled from: FileDownloadProperties.java */
/* loaded from: classes2.dex */
public class f {
    private static final String i = "http.lenient";
    private static final String j = "process.non-separate";
    private static final String k = "download.min-progress-step";
    private static final String l = "download.min-progress-time";
    private static final String m = "download.max-network-thread-count";
    private static final String n = "file.non-pre-allocation";
    private static final String o = "broadcast.completed";
    private static final String p = "download.trial-connection-head-method";
    private static final String q = "true";
    private static final String r = "false";

    /* renamed from: a  reason: collision with root package name */
    public final int f7973a;

    /* renamed from: b  reason: collision with root package name */
    public final long f7974b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f7975c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f7976d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    /* compiled from: FileDownloadProperties.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private static final f f7977a = new f();
    }

    public static f a() {
        return b.f7977a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c7 A[Catch: all -> 0x02a7, TryCatch #1 {all -> 0x02a7, blocks: (B:50:0x00c3, B:52:0x00c7, B:54:0x00cb, B:56:0x00d9), top: B:130:0x00c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d9 A[Catch: all -> 0x02a7, TRY_LEAVE, TryCatch #1 {all -> 0x02a7, blocks: (B:50:0x00c3, B:52:0x00c7, B:54:0x00cb, B:56:0x00d9), top: B:130:0x00c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c8  */
    /* JADX WARN: Type inference failed for: r7v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private f() {
        /*
            Method dump skipped, instructions count: 702
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.n0.f.<init>():void");
    }

    public static int a(int i2) {
        if (i2 > 12) {
            e.e(f.class, "require the count of network thread  is %d, what is more than the max valid count(%d), so adjust to %d auto", Integer.valueOf(i2), 12, 12);
            return 12;
        } else if (i2 >= 1) {
            return i2;
        } else {
            e.e(f.class, "require the count of network thread  is %d, what is less than the min valid count(%d), so adjust to %d auto", Integer.valueOf(i2), 1, 1);
            return 1;
        }
    }
}
