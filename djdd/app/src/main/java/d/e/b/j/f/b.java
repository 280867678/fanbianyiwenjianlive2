package d.e.b.j.f;

import java.io.File;

/* compiled from: DownloadThread.java */
/* loaded from: classes.dex */
public class b extends Thread {

    /* renamed from: a  reason: collision with root package name */
    private String f8154a;

    /* renamed from: b  reason: collision with root package name */
    private String f8155b;

    /* renamed from: c  reason: collision with root package name */
    private long f8156c;

    /* renamed from: d  reason: collision with root package name */
    private int f8157d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f8158e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f8159f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f8160g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f8161h;

    public b(String str, String str2, int i2) {
        this.f8154a = str;
        this.f8155b = str2;
        File file = new File(this.f8155b);
        if (file.exists()) {
            this.f8156c = file.length();
        } else {
            this.f8156c = 0L;
        }
        this.f8157d = i2;
        this.f8158e = false;
        this.f8159f = false;
        this.f8160g = false;
        this.f8161h = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.FileOutputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void g() {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.b.j.f.b.g():void");
    }

    public long a() {
        return this.f8156c;
    }

    public boolean b() {
        long j2 = this.f8156c;
        return j2 != 0 && j2 >= ((long) this.f8157d);
    }

    public boolean c() {
        return this.f8159f;
    }

    public boolean d() {
        return this.f8161h;
    }

    public void e() {
        if (!this.f8160g) {
            start();
            this.f8160g = true;
        }
    }

    public void f() {
        this.f8158e = true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.f8159f = true;
        g();
    }
}
