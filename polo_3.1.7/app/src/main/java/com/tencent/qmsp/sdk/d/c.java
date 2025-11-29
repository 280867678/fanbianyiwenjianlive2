package com.tencent.qmsp.sdk.d;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.tencent.qmsp.sdk.a.f;
import com.tencent.qmsp.sdk.b.e;
import com.tencent.qmsp.sdk.d.d;
import com.tencent.qmsp.sdk.f.g;
import com.tencent.qmsp.sdk.f.k;
import com.tencent.qmsp.sdk.f.m;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class c implements Handler.Callback {

    /* renamed from: h  reason: collision with root package name */
    public SharedPreferences f6559h;

    /* renamed from: i  reason: collision with root package name */
    public com.tencent.qmsp.sdk.d.b f6560i;

    /* renamed from: a  reason: collision with root package name */
    public ConcurrentHashMap<String, com.tencent.qmsp.sdk.b.b> f6552a = new ConcurrentHashMap<>();

    /* renamed from: c  reason: collision with root package name */
    public final Object f6554c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public int f6555d = 0;

    /* renamed from: e  reason: collision with root package name */
    public d.b f6556e = null;

    /* renamed from: f  reason: collision with root package name */
    public String f6557f = "";

    /* renamed from: g  reason: collision with root package name */
    public String f6558g = "";
    public int j = 0;

    /* renamed from: b  reason: collision with root package name */
    public Handler f6553b = new Handler(com.tencent.qmsp.sdk.app.b.e().b(), this);

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.a();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements e {
        public b() {
        }

        @Override // com.tencent.qmsp.sdk.b.e
        public void a(int i2, JSONObject jSONObject) {
            if (i2 == 161 && jSONObject != null) {
                c.this.a(i2, jSONObject);
            }
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.d.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0048c {

        /* renamed from: a  reason: collision with root package name */
        public int f6563a;

        /* renamed from: b  reason: collision with root package name */
        public int f6564b;

        /* renamed from: c  reason: collision with root package name */
        public String f6565c;

        /* renamed from: d  reason: collision with root package name */
        public String f6566d;

        /* renamed from: e  reason: collision with root package name */
        public String f6567e;

        /* renamed from: f  reason: collision with root package name */
        public String f6568f;

        /* renamed from: g  reason: collision with root package name */
        public int f6569g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f6570h;

        /* renamed from: i  reason: collision with root package name */
        public int f6571i;
        public long j;
        public int k;

        public C0048c(int i2, int i3, String str, String str2, String str3, String str4, int i4, boolean z, int i5, long j, int i6) {
            this.f6563a = i2;
            this.f6564b = i3;
            this.f6565c = str;
            this.f6566d = str2;
            this.f6567e = str3;
            this.f6568f = str4;
            this.f6569g = i4;
            this.f6570h = z;
            this.f6571i = i5;
            this.j = j;
            this.k = i6;
        }

        public String toString() {
            return "filePath=" + this.f6565c + ",fileName=" + this.f6566d + ",fileId=" + this.f6564b + ",fileUrl=" + this.f6567e + ",fileHash=" + this.f6568f + ",fileVersion=" + this.f6569g + ",zipFlag=" + this.f6570h + ",startTime=" + this.j + ",tryTimes=" + this.f6571i + ",downloadFlag=" + this.k;
        }
    }

    public c(Context context) {
        this.f6559h = null;
        this.f6560i = null;
        this.f6559h = context.getSharedPreferences(a(d.f6573b), 0);
        this.f6560i = new com.tencent.qmsp.sdk.d.b();
    }

    private int a(int i2, String str) {
        String a2;
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (i2 == 0) {
            g.a("Qp.QUM", 1, "No matched update from server.");
            return -1;
        } else if (this.f6559h.getInt(a(d.f6575d), 0) < i2) {
            return 0;
        } else {
            String c2 = c();
            if (new File(c2).exists() && (a2 = com.tencent.qmsp.sdk.d.a.a(c2)) != null && a2.equalsIgnoreCase(str)) {
                return (a2 == null || !a2.equalsIgnoreCase(str)) ? -1 : 1;
            }
            return 0;
        }
    }

    private String a(byte[] bArr) {
        return k.a(bArr);
    }

    private void a(int i2, int i3) {
        String appID;
        try {
            JSONObject a2 = com.tencent.qmsp.sdk.a.d.a(2);
            if (a2 != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(com.tencent.qmsp.sdk.a.e.a(20), i2);
                jSONObject.put(com.tencent.qmsp.sdk.a.e.a(21), i3);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(com.tencent.qmsp.sdk.a.e.a(15), a2);
                jSONObject2.put(com.tencent.qmsp.sdk.a.e.a(16), jSONObject);
                StringBuilder sb = new StringBuilder();
                sb.append("[SFU] request : ");
                sb.append(jSONObject2.toString());
                g.d("Qp.QUM", 0, sb.toString());
                com.tencent.qmsp.sdk.b.g b2 = com.tencent.qmsp.sdk.b.g.b();
                appID = e.u.d.a.a.a.getAppID();
                b2.a(2, appID, 2, jSONObject2, new b());
                a("0X80078AA", i2, this.j, "", "");
                g.a("Qp.QUM", 1, String.format("[SFU] send update query: fileid=%d, localversion=%d", Integer.valueOf(i2), Integer.valueOf(i3)));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void a(String str, int i2, int i3, String str2, String str3) {
        String format = String.format("%d", Integer.valueOf(i2));
        d.b bVar = this.f6556e;
        int i4 = bVar != null ? (int) bVar.f6589b : 0;
        d.b bVar2 = this.f6556e;
        String format2 = bVar2 != null ? String.format("%d", Long.valueOf(bVar2.f6588a)) : "";
        g.a("Qp.QUM", 1, String.format("[SFU] report: actiontype=%s, actionname=%s, actionfrom=%d, actionresult=%d, sectionId=%s, reportId=%s, fileInfo: %s", str, str, Integer.valueOf(i4), Integer.valueOf(this.f6555d), format2, format, "", ""));
        com.tencent.qmsp.sdk.a.g gVar = new com.tencent.qmsp.sdk.a.g();
        try {
            gVar.a(str).a(format).a(format2).a(this.f6555d).a(i3).a(str2).a(str3);
            f.a(gVar.toString(), 2);
        } catch (Exception e2) {
            e2.printStackTrace();
            g.b(g.f6612a, 0, "onReport error! <JsonObject userData>!");
        }
    }

    private void a(boolean z, com.tencent.qmsp.sdk.b.b bVar) {
        int i2;
        if (!z || bVar == null) {
            a(3);
            return;
        }
        File file = new File(bVar.f6443b);
        C0048c cVar = (C0048c) bVar.a();
        if (!file.exists() || cVar == null) {
            a(3);
            return;
        }
        g.a("Qp.QUM", 1, String.format("[SFU] http download complete: %s, %s", bVar.f6443b, cVar.f6567e));
        int i3 = cVar.f6563a;
        if (i3 == 1) {
            File file2 = new File(c());
            new File(bVar.f6443b).renameTo(file2);
            a("0X80078AC", cVar.f6569g, this.j, "", "");
            if (this.f6560i.a(file2.toString())) {
                this.f6559h.edit().putInt(a(d.f6575d), cVar.f6569g).commit();
                if (this.f6560i.a().isEmpty()) {
                    g.a("Qp.QUM", 1, "[SFU] config ok but without any sections");
                    i2 = 16;
                } else {
                    i2 = 5;
                }
            } else {
                a("0X80078AD", cVar.f6569g, this.j, cVar.f6566d, cVar.f6567e);
                g.a("Qp.QUM", 1, "[SFU] invalid config (sig not accepted)");
                a(1);
                return;
            }
        } else if (i3 == 2) {
            a("0X80078AE", cVar.f6569g, this.j, "", "");
            i2 = 7;
        } else {
            return;
        }
        b(i2);
    }

    private boolean a(C0048c cVar) {
        Context context;
        if (cVar == null) {
            return false;
        }
        if (cVar.f6563a == 2 && cVar.k != 1) {
            context = e.u.d.a.a.a.getContext();
            if (!com.tencent.qmsp.sdk.f.f.b(context)) {
                g.a("Qp.QUM", 1, "[SFU] donot download file because not using wifi");
                com.tencent.qmsp.sdk.a.a.a(3, 3);
                return false;
            }
        }
        if (cVar.f6571i < 3 && this.f6552a.contains(cVar.f6568f.toLowerCase())) {
            return false;
        }
        com.tencent.qmsp.sdk.b.b bVar = new com.tencent.qmsp.sdk.b.b();
        bVar.f6442a = cVar.f6567e;
        bVar.f6443b = cVar.f6565c + cVar.f6566d;
        bVar.f6445d = cVar.f6566d;
        bVar.f6444c = cVar.f6565c;
        cVar.f6571i = cVar.f6571i + 1;
        bVar.a(cVar);
        this.f6552a.put(cVar.f6568f.toLowerCase(), bVar);
        try {
            com.tencent.qmsp.sdk.b.d.a(bVar);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        g.a("Qp.QUM", 1, String.format("[SFU] begin http download %s", cVar.f6567e));
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x008b, code lost:
        if (r11.r == r5) goto L_0x0026;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(com.tencent.qmsp.sdk.d.d.b r11) {
        /*
            r10 = this;
            java.lang.String r0 = "Qp.QUM"
            r1 = 0
            r2 = 1
            if (r11 == 0) goto L_0x008e
            java.lang.Object[] r3 = new java.lang.Object[r2]
            long r4 = r11.f6588a
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r3[r1] = r4
            java.lang.String r4 = "[SFU] backup: sid=%d"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            com.tencent.qmsp.sdk.f.g.a(r0, r2, r3)
            long r3 = r11.r
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x0028
            java.lang.String r11 = "[SFU] no files need to backup"
            com.tencent.qmsp.sdk.f.g.a(r0, r2, r11)
        L_0x0026:
            r11 = 1
            goto L_0x008f
        L_0x0028:
            if (r7 <= 0) goto L_0x008e
            java.lang.String r3 = r10.f(r11)
            r4 = 0
        L_0x002f:
            java.util.List<com.tencent.qmsp.sdk.d.d$a> r7 = r11.q
            int r7 = r7.size()
            if (r4 >= r7) goto L_0x0069
            java.util.List<com.tencent.qmsp.sdk.d.d$a> r7 = r11.q
            java.lang.Object r7 = r7.get(r4)
            com.tencent.qmsp.sdk.d.d$a r7 = (com.tencent.qmsp.sdk.d.d.a) r7
            int r8 = r7.j
            if (r2 != r8) goto L_0x0066
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r3)
            java.lang.String r9 = r7.f6581c
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            java.io.File r9 = new java.io.File
            java.lang.String r7 = r7.f6584f
            r9.<init>(r7)
            java.io.File r7 = new java.io.File
            r7.<init>(r8)
            r10.a(r9, r7)
            r7 = 1
            long r5 = r5 + r7
        L_0x0066:
            int r4 = r4 + 1
            goto L_0x002f
        L_0x0069:
            r3 = 2
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.Long r4 = java.lang.Long.valueOf(r5)
            r3[r1] = r4
            java.util.List<com.tencent.qmsp.sdk.d.d$a> r4 = r11.q
            int r4 = r4.size()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3[r2] = r4
            java.lang.String r4 = "[SFU] backup %d files of %d"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            com.tencent.qmsp.sdk.f.g.a(r0, r2, r3)
            long r3 = r11.r
            int r11 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r11 != 0) goto L_0x008e
            goto L_0x0026
        L_0x008e:
            r11 = 0
        L_0x008f:
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r11)
            r3[r1] = r4
            java.lang.String r1 = "[SFU] backup result: %b"
            java.lang.String r1 = java.lang.String.format(r1, r3)
            com.tencent.qmsp.sdk.f.g.a(r0, r2, r1)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.d.c.a(com.tencent.qmsp.sdk.d.d$b):boolean");
    }

    private boolean a(File file, File file2) {
        Throwable th;
        FileOutputStream fileOutputStream;
        IOException e2;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                if (!file2.exists()) {
                    File file3 = new File(file2.getParent());
                    if (!file3.exists() && !file3.mkdirs()) {
                        return false;
                    }
                } else if (!file2.delete()) {
                    return false;
                }
                fileOutputStream = new FileOutputStream(file2);
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                } catch (IOException e3) {
                    e2 = e3;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e4) {
            e2 = e4;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
        try {
            byte[] a2 = com.tencent.qmsp.sdk.f.a.a().a(4096);
            while (true) {
                int read = bufferedInputStream.read(a2);
                if (read == -1) {
                    break;
                }
                fileOutputStream.write(a2, 0, read);
                fileOutputStream.flush();
            }
            com.tencent.qmsp.sdk.f.a.a().a(a2);
            try {
                fileOutputStream.close();
            } catch (IOException unused) {
            }
            try {
                bufferedInputStream.close();
            } catch (IOException unused2) {
            }
            return true;
        } catch (IOException e5) {
            e2 = e5;
            bufferedInputStream2 = bufferedInputStream;
            e2.printStackTrace();
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                }
            }
            if (bufferedInputStream2 != null) {
                try {
                    bufferedInputStream2.close();
                } catch (IOException unused4) {
                }
            }
            return false;
        } catch (Throwable th4) {
            th = th4;
            bufferedInputStream2 = bufferedInputStream;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused5) {
                }
            }
            if (bufferedInputStream2 != null) {
                try {
                    bufferedInputStream2.close();
                } catch (IOException unused6) {
                }
            }
            throw th;
        }
    }

    private void b() {
        try {
            this.f6559h.edit().putLong(a(d.f6574c), System.currentTimeMillis()).commit();
            b(2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x012a, code lost:
        if (e(r12.f6556e) == false) goto L_0x012c;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b(int r13) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.d.c.b(int):void");
    }

    private void b(com.tencent.qmsp.sdk.b.c cVar) {
        if (cVar != null) {
            int i2 = cVar.f6447a;
            if (i2 == 2) {
                g.a("Qp.QUM", 1, String.format("[SFU] http download error=%d", Integer.valueOf(i2)));
                return;
            }
            C0048c cVar2 = (C0048c) cVar.f6448b.a();
            if (cVar2 != null) {
                boolean z = cVar.f6447a == 0;
                if (!z) {
                    try {
                        if (cVar2.f6571i < 3) {
                            g.a("Qp.QUM", 1, String.format("[SFU] retried to download, retry=%d, result=%b, url=%s", Integer.valueOf(cVar2.f6571i), Boolean.valueOf(z), cVar2.f6567e));
                            a(cVar2);
                            return;
                        }
                        File file = new File(cVar.f6448b.f6443b);
                        if (file.exists()) {
                            file.delete();
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return;
                    }
                }
                this.f6552a.remove(cVar2.f6568f.toLowerCase());
                a(z, cVar.f6448b);
            }
        }
    }

    private void b(d.b bVar) {
        if (bVar != null) {
            g.a("Qp.QUM", 1, String.format("[SFU] cleanup: sid=%d", Long.valueOf(bVar.f6588a)));
            com.tencent.qmsp.sdk.f.d.a(g(bVar), false);
        }
    }

    private String c() {
        return e() + a(d.f6572a);
    }

    private void c(int i2) {
        this.f6555d = i2;
    }

    private boolean c(d.b bVar) {
        return true;
    }

    private boolean d() {
        boolean z;
        this.f6556e = null;
        List<d.b> a2 = this.f6560i.a();
        int i2 = 0;
        while (true) {
            if (i2 >= a2.size()) {
                z = false;
                break;
            }
            d.b bVar = a2.get(i2);
            if (!bVar.a()) {
                if (bVar.m && bVar.l && bVar.n) {
                    this.f6556e = bVar;
                    c(0);
                    g.a("Qp.QUM", 1, String.format("[SFU] next update: sid=%d", Long.valueOf(this.f6556e.f6588a)));
                    z = true;
                    break;
                }
                g.d("Qp.QUM", 1, String.format("[SFU] not matched section: sid=%d, os: %b, qq:%b, cpu:%b", Long.valueOf(bVar.f6588a), Boolean.valueOf(bVar.m), Boolean.valueOf(bVar.l), Boolean.valueOf(bVar.n)));
                bVar.b();
            }
            i2++;
        }
        g.a("Qp.QUM", 1, String.format("[SFU] get next section result? %b", Boolean.valueOf(z)));
        return z;
    }

    private boolean d(d.b bVar) {
        if (bVar == null) {
            return false;
        }
        g.a("Qp.QUM", 1, String.format("[SFU] download package: sid=%d", Long.valueOf(bVar.f6588a)));
        return a(new C0048c(2, 0, g(bVar), bVar.f6590c, bVar.f6592e, bVar.f6591d, 0, true, 0, System.currentTimeMillis(), bVar.u));
    }

    private String e() {
        String c2 = com.tencent.qmsp.sdk.a.b.c();
        File file = new File(c2);
        if (!file.exists()) {
            file.mkdirs();
        }
        return c2;
    }

    private boolean e(d.b bVar) {
        if (bVar == null) {
            return false;
        }
        g.a("Qp.QUM", 1, String.format("[SFU] get different: sid=%d", Long.valueOf(bVar.f6588a)));
        List<d.a> list = bVar.o;
        for (int i2 = 0; i2 < list.size(); i2++) {
            d.a aVar = list.get(i2);
            if (!new File(aVar.f6584f).exists()) {
                aVar.j = 2;
                bVar.q.add(aVar);
            } else {
                String a2 = com.tencent.qmsp.sdk.d.a.a(aVar.f6584f);
                if (a2 == null || !a2.equalsIgnoreCase(aVar.f6580b)) {
                    aVar.j = 1;
                    if (a2 == null) {
                        a2 = "";
                    }
                    aVar.f6581c = a2;
                    bVar.q.add(aVar);
                    bVar.r++;
                }
            }
        }
        g.a("Qp.QUM", 1, String.format("[SFU] need to update %d files of %d", Integer.valueOf(bVar.q.size()), Integer.valueOf(bVar.o.size())));
        return !bVar.q.isEmpty();
    }

    private String f(d.b bVar) {
        String str = g(bVar) + "bak" + File.separator;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    private boolean f() {
        boolean z;
        List<d.b> a2 = this.f6560i.a();
        int i2 = 0;
        while (true) {
            if (i2 >= a2.size()) {
                z = true;
                break;
            } else if (!a2.get(i2).a()) {
                z = false;
                break;
            } else {
                i2++;
            }
        }
        Object[] objArr = new Object[1];
        objArr[0] = z ? "yes" : "no";
        g.a("Qp.QUM", 1, String.format("[SFU] all complete: %s", objArr));
        return z;
    }

    private String g(d.b bVar) {
        String str = e() + bVar.f6588a + File.separator;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    private void g() {
        g.a("Qp.QUM", 1, "[SFU] all sections update complete");
        try {
            if (!TextUtils.isEmpty(this.f6557f)) {
                com.tencent.qmsp.sdk.c.f.i().e();
                this.f6559h.edit().putString(a(d.f6576e), this.f6557f).putString(a(d.f6577f), this.f6558g).commit();
                a("0X80078B6", 0, this.j, this.f6557f, this.f6558g);
            }
            g.a("Qp.QUM", 1, String.format("[SFU] notify update complete: %s", this.f6557f));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private String h(d.b bVar) {
        return g(bVar) + bVar.f6590c;
    }

    private void h() {
        synchronized (this.f6554c) {
            a("0X80078B5", 0, this.j, "", "");
            this.f6556e = null;
            g.a("Qp.QUM", 1, "[SFU] update ended");
        }
    }

    private void i() {
        a(1, this.f6559h.getInt(a(d.f6575d), 0));
        this.f6559h.edit().remove(a(d.f6576e)).commit();
    }

    private void i(d.b bVar) {
        if (bVar != null) {
            g.a("Qp.QUM", 1, String.format("[SFU] update complete: sid=%d", Long.valueOf(bVar.f6588a)));
            bVar.b();
            if (j()) {
                this.f6557f += String.format("#%d#", Long.valueOf(bVar.f6589b));
                this.f6558g += String.format("#%d#", Long.valueOf(bVar.f6588a));
            }
            a("0X80078B4", 0, this.j, "", "");
        }
    }

    private boolean j() {
        return this.f6555d == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a5, code lost:
        if (r5 == r14.p.size()) goto L_0x0026;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean j(com.tencent.qmsp.sdk.d.d.b r14) {
        /*
            r13 = this;
            java.lang.String r0 = "Qp.QUM"
            r1 = 0
            r2 = 1
            if (r14 == 0) goto L_0x00a9
            java.lang.Object[] r3 = new java.lang.Object[r2]
            long r4 = r14.f6588a
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r3[r1] = r4
            java.lang.String r4 = "[SFU] rollback: sid=%d"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            com.tencent.qmsp.sdk.f.g.a(r0, r2, r3)
            java.util.List<com.tencent.qmsp.sdk.d.d$a> r3 = r14.p
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x0029
            java.lang.String r14 = "[SFU] no files need to rollback"
            com.tencent.qmsp.sdk.f.g.a(r0, r2, r14)
        L_0x0026:
            r14 = 1
            goto L_0x00aa
        L_0x0029:
            java.lang.String r3 = r13.f(r14)
            r4 = 0
            r5 = r4
            r4 = 0
        L_0x0031:
            java.util.List<com.tencent.qmsp.sdk.d.d$a> r7 = r14.p
            int r7 = r7.size()
            if (r4 >= r7) goto L_0x009c
            java.util.List<com.tencent.qmsp.sdk.d.d$a> r7 = r14.p
            java.lang.Object r7 = r7.get(r4)
            com.tencent.qmsp.sdk.d.d$a r7 = (com.tencent.qmsp.sdk.d.d.a) r7
            java.io.File r8 = new java.io.File
            java.lang.String r9 = r7.f6584f
            r8.<init>(r9)
            java.io.File r9 = new java.io.File
            java.lang.String r10 = r7.f6585g
            r9.<init>(r10)
            boolean r10 = r9.exists()
            r11 = 1
            if (r10 == 0) goto L_0x0061
            boolean r10 = r9.delete()
            if (r10 != 0) goto L_0x0060
            r9.deleteOnExit()
        L_0x0060:
            long r5 = r5 + r11
        L_0x0061:
            int r9 = r7.j
            r10 = 2
            if (r9 != r10) goto L_0x0076
            boolean r9 = r8.exists()
            if (r9 == 0) goto L_0x0076
            boolean r9 = r8.delete()
            if (r9 != 0) goto L_0x0075
            r8.deleteOnExit()
        L_0x0075:
            long r5 = r5 + r11
        L_0x0076:
            java.io.File r9 = new java.io.File
            java.lang.String r7 = r7.f6581c
            r9.<init>(r3, r7)
            boolean r7 = r9.exists()
            if (r7 == 0) goto L_0x0099
            boolean r7 = r9.canRead()
            if (r7 == 0) goto L_0x0099
            boolean r7 = r8.exists()
            if (r7 == 0) goto L_0x0099
            boolean r7 = r8.canWrite()
            if (r7 == 0) goto L_0x0099
            r13.a(r9, r8)
            long r5 = r5 + r11
        L_0x0099:
            int r4 = r4 + 1
            goto L_0x0031
        L_0x009c:
            java.util.List<com.tencent.qmsp.sdk.d.d$a> r14 = r14.p
            int r14 = r14.size()
            long r3 = (long) r14
            int r14 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r14 != 0) goto L_0x00a9
            goto L_0x0026
        L_0x00a9:
            r14 = 0
        L_0x00aa:
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r14)
            r3[r1] = r4
            java.lang.String r1 = "[SFU] rollback result: %b"
            java.lang.String r1 = java.lang.String.format(r1, r3)
            com.tencent.qmsp.sdk.f.g.a(r0, r2, r1)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.d.c.j(com.tencent.qmsp.sdk.d.d$b):boolean");
    }

    private boolean k(d.b bVar) {
        boolean z;
        if (bVar != null) {
            g.a("Qp.QUM", 1, String.format("[SFU] unzip package: sid=%d", Long.valueOf(bVar.f6588a)));
            String g2 = g(bVar);
            File file = new File(g2);
            if (!file.exists()) {
                file.mkdir();
            }
            if (m.a(h(bVar), g2) == 0) {
                z = true;
                g.a("Qp.QUM", 1, String.format("[SFU] unzip result: %b", Boolean.valueOf(z)));
                return z;
            }
        }
        z = false;
        g.a("Qp.QUM", 1, String.format("[SFU] unzip result: %b", Boolean.valueOf(z)));
        return z;
    }

    private boolean l(d.b bVar) {
        boolean z;
        if (bVar != null && !bVar.q.isEmpty()) {
            g.a("Qp.QUM", 1, String.format("[SFU] do update files: sid=%d", Long.valueOf(bVar.f6588a)));
            String g2 = g(bVar);
            int i2 = 0;
            while (true) {
                if (i2 >= bVar.q.size()) {
                    break;
                }
                d.a aVar = bVar.q.get(i2);
                File file = new File(g2, aVar.f6580b);
                File file2 = new File(aVar.f6584f);
                if (file.exists() && file.canRead()) {
                    boolean a2 = a(file, file2);
                    if (!a2) {
                        String str = aVar.f6584f + ".1";
                        File file3 = new File(str);
                        aVar.j = 3;
                        aVar.f6585g = str;
                        a2 = a(file, file3);
                        g.a("Qp.QUM", 1, String.format("[SFU] copied failed, renamed to: %s", aVar.f6585g));
                        if (a2) {
                            this.f6559h.edit().putString(aVar.f6584f, aVar.f6585g).commit();
                        }
                    }
                    if (!a2) {
                        a("0X80078B2", (int) aVar.f6586h, this.j, aVar.f6579a, aVar.f6580b);
                        g.a("Qp.QUM", 1, String.format("[SFU] failed copied: %s", aVar.f6584f));
                        break;
                    }
                    g.a("Qp.QUM", 1, String.format("[SFU] success copied: %s", aVar.f6584f));
                    bVar.p.add(aVar);
                    bVar.s++;
                } else {
                    g.a("Qp.QUM", 1, String.format("[SFU] copied failed, src not existed or cannot read: %s", file.toString()));
                }
                i2++;
            }
            g.a("Qp.QUM", 1, String.format("[SFU] update %d files of %d", Long.valueOf(bVar.s), Integer.valueOf(bVar.q.size())));
            if (bVar.s == bVar.q.size()) {
                z = true;
                g.a("Qp.QUM", 1, String.format("[SFU] update result: %b", Boolean.valueOf(z)));
                return z;
            }
        }
        z = false;
        g.a("Qp.QUM", 1, String.format("[SFU] update result: %b", Boolean.valueOf(z)));
        return z;
    }

    private boolean m(d.b bVar) {
        boolean z;
        if (bVar != null) {
            g.a("Qp.QUM", 1, String.format("[SFU] verify: sid=%d", Long.valueOf(bVar.f6588a)));
            if (bVar.q.isEmpty()) {
                g.a("Qp.QUM", 1, String.format("[SFU] no diff: sid=%d", Long.valueOf(bVar.f6588a)));
            } else {
                for (int i2 = 0; i2 < bVar.q.size(); i2++) {
                    d.a aVar = bVar.q.get(i2);
                    String a2 = com.tencent.qmsp.sdk.d.a.a(TextUtils.isEmpty(aVar.f6585g) ? aVar.f6584f : aVar.f6585g);
                    if (a2 == null || !a2.equalsIgnoreCase(aVar.f6580b)) {
                        g.a("Qp.QUM", 1, String.format("[SFU] not matched: %s!=%s, sid=%d", a2, aVar.f6580b, Long.valueOf(bVar.f6588a)));
                    }
                }
            }
            z = true;
            g.a("Qp.QUM", 1, String.format("[SFU] verify result: %b", Boolean.valueOf(z)));
            return z;
        }
        z = false;
        g.a("Qp.QUM", 1, String.format("[SFU] verify result: %b", Boolean.valueOf(z)));
        return z;
    }

    private boolean n(d.b bVar) {
        boolean z;
        if (bVar != null) {
            g.a("Qp.QUM", 1, String.format("[SFU] verify package: sid=%d", Long.valueOf(bVar.f6588a)));
            String a2 = com.tencent.qmsp.sdk.d.a.a(h(bVar));
            if (a2 == null) {
                return false;
            }
            z = a2.equalsIgnoreCase(bVar.f6591d);
        } else {
            z = false;
        }
        g.a("Qp.QUM", 1, String.format("[SFU] verify result: %b", Boolean.valueOf(z)));
        return z;
    }

    public void a() {
        boolean taskStatus;
        AtomicInteger atomUpdateInterval;
        AtomicInteger atomUpdateInterval2;
        AtomicInteger atomUpdateInterval3;
        AtomicInteger atomUpdateInterval4;
        taskStatus = e.u.d.a.a.a.getTaskStatus();
        if (!taskStatus) {
            g.a("Qp.QUM", 1, "[SFU] Plugin Update Task Finish！");
        } else if (!com.tencent.qmsp.sdk.c.f.i().a(1001).booleanValue()) {
            atomUpdateInterval4 = e.u.d.a.a.a.getAtomUpdateInterval();
            a(atomUpdateInterval4.get());
        } else {
            long j = 0;
            long j2 = this.f6559h.getLong(a(d.f6574c), 0L);
            long currentTimeMillis = System.currentTimeMillis() - j2;
            if (currentTimeMillis >= 0) {
                j = currentTimeMillis;
            }
            atomUpdateInterval = e.u.d.a.a.a.getAtomUpdateInterval();
            long j3 = atomUpdateInterval.get();
            g.a("Qp.QUM", 2, String.format("[SFU] startSFU last time: %d, interval: %d", Long.valueOf(j2), Long.valueOf(j)));
            atomUpdateInterval2 = e.u.d.a.a.a.getAtomUpdateInterval();
            if (j >= atomUpdateInterval2.get()) {
                b();
            } else {
                atomUpdateInterval3 = e.u.d.a.a.a.getAtomUpdateInterval();
                j3 = atomUpdateInterval3.get() - j;
                g.a("Qp.QUM", 0, "[SFU] next time: " + j3);
            }
            a(j3);
        }
    }

    public void a(int i2) {
        g.b("Qp.QUM", 2, String.format("[SFU] update error: %d", Integer.valueOf(i2)));
        switch (i2) {
            case 1:
                File file = new File(c());
                if (file.exists()) {
                    file.delete();
                    break;
                }
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
                c(i2);
                break;
        }
        b(1);
    }

    public void a(int i2, Object obj) {
        String str;
        try {
            JSONObject jSONObject = (JSONObject) obj;
            StringBuilder sb = new StringBuilder();
            sb.append("[SFU] rcv : ");
            sb.append(obj);
            boolean z = false;
            g.a("Qp.QUM", 0, sb.toString());
            if (jSONObject != null) {
                int optInt = jSONObject.optInt("st");
                this.j = Integer.valueOf(jSONObject.optString("tsi")).intValue();
                a("0X80078B8", optInt, this.j, "", "");
                if (optInt == 0) {
                    int optInt2 = jSONObject.optInt("sc");
                    int optInt3 = jSONObject.optInt("fi");
                    int optInt4 = jSONObject.optInt("fv");
                    String str2 = (String) jSONObject.opt("fh");
                    String str3 = (String) jSONObject.opt("fu");
                    int optInt5 = jSONObject.optInt("zf");
                    boolean z2 = optInt5 == 1;
                    int a2 = a(optInt4, str2);
                    int i3 = 5;
                    g.a("Qp.QUM", 1, String.format("[SFU] resp: cmd=%d, status=%d, fileid=%d, fileversion=%d, md5=%s, url=%s, zipped: %d", Integer.valueOf(optInt2), Integer.valueOf(optInt), Integer.valueOf(optInt3), Integer.valueOf(optInt4), str2, str3, Integer.valueOf(optInt5)));
                    if (a2 == 0) {
                        a("0X80078AB", optInt3, this.j, "", "");
                        g.a("Qp.QUM", 1, String.format("Need to update config file, fileid=%d", Integer.valueOf(optInt3)));
                        z = a(new C0048c(1, optInt3, e(), a(d.f6572a), str3, str2, optInt4, z2, 0, System.currentTimeMillis(), 1));
                    } else if (a2 != 1) {
                        str = "[SFU] NO Need UPDATE";
                    } else if (this.f6560i.a(new File(c()).toString())) {
                        if (this.f6560i.a().isEmpty()) {
                            i3 = 16;
                        }
                        b(i3);
                        z = true;
                    }
                } else {
                    str = String.format("[SFU] Server replied with error, status=%d", Integer.valueOf(optInt));
                }
                g.a("Qp.QUM", 1, str);
            }
            if (!z) {
                b(17);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            b(17);
        }
    }

    public void a(long j) {
        com.tencent.qmsp.sdk.c.f.i().c().postDelayed(new a(), j);
    }

    public void a(com.tencent.qmsp.sdk.b.c cVar) {
        Handler handler = this.f6553b;
        if (handler != null) {
            handler.obtainMessage(1052688, cVar).sendToTarget();
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1052688) {
            return false;
        }
        b((com.tencent.qmsp.sdk.b.c) message.obj);
        return false;
    }
}
