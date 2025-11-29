package com.amap.api.p215b.p216a;

import android.content.Context;
import android.content.SharedPreferences;
import com.amap.api.p215b.p216a.C2249au;
import com.amap.api.p215b.p216a.C2256ay;
import com.amap.api.p215b.p216a.C2281bj;
import java.io.File;
import java.io.RandomAccessFile;

/* compiled from: DexDownLoad.java */
/* renamed from: com.amap.api.b.a.ap */
/* loaded from: classes.dex */
public class C2242ap implements C2281bj.AbstractC2282a {

    /* renamed from: a */
    private C2244aq f11015a;

    /* renamed from: b */
    private C2281bj f11016b;

    /* renamed from: c */
    private C2366r f11017c;

    /* renamed from: d */
    private String f11018d;

    /* renamed from: e */
    private RandomAccessFile f11019e;

    /* renamed from: f */
    private Context f11020f;

    @Override // com.amap.api.p215b.p216a.C2281bj.AbstractC2282a
    /* renamed from: d */
    public void mo13413d() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DexDownLoad.java */
    /* renamed from: com.amap.api.b.a.ap$a */
    /* loaded from: classes.dex */
    public class RunnableC2243a implements Runnable {

        /* renamed from: b */
        private int f11022b;

        /* renamed from: c */
        private C2236aj f11023c;

        /* renamed from: d */
        private String f11024d;

        RunnableC2243a(int i) {
            this.f11022b = i;
        }

        RunnableC2243a(C2236aj ajVar, int i) {
            this.f11022b = i;
            this.f11023c = ajVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            switch (this.f11022b) {
                case 0:
                    try {
                        if (C2242ap.this.m13592b()) {
                            C2300bu buVar = new C2300bu(C2242ap.this.f11020f, C2242ap.this.f11017c.m13116a(), C2242ap.this.f11017c.m13112b(), "O008");
                            buVar.m13362a("{\"param_int_first\":0}");
                            C2301bv.m13357a(buVar, C2242ap.this.f11020f);
                            C2242ap.this.f11016b.m13417a(C2242ap.this);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        C2261ba.m13494a(th, "dDownLoad", "run()");
                        return;
                    }
                case 1:
                case 2:
                    try {
                        C2249au.m13569a(C2242ap.this.f11020f, this.f11023c, C2242ap.this.f11017c, C2242ap.this.f11018d, C2242ap.this.f11015a.f11028d);
                        C2249au.m13567a(C2242ap.this.f11020f, C2242ap.this.f11017c);
                        return;
                    } catch (Throwable th2) {
                        C2261ba.m13494a(th2, "dDownLoad", "onFinish2");
                        return;
                    }
                case 3:
                    try {
                        C2249au.m13569a(C2242ap.this.f11020f, this.f11023c, C2242ap.this.f11017c, C2242ap.this.f11018d, this.f11024d);
                        C2249au.m13567a(C2242ap.this.f11020f, C2242ap.this.f11017c);
                        return;
                    } catch (Throwable th3) {
                        C2261ba.m13494a(th3, "dDownLoad", "processDownloadedFile()");
                        return;
                    }
                default:
                    return;
            }
        }
    }

    public C2242ap(Context context, C2244aq aqVar, C2366r rVar) {
        try {
            this.f11020f = context.getApplicationContext();
            this.f11017c = rVar;
            if (aqVar != null) {
                this.f11015a = aqVar;
                this.f11016b = new C2281bj(new C2248at(this.f11015a));
                this.f11018d = C2249au.m13564a(context, this.f11015a.f11025a);
            }
        } catch (Throwable th) {
            C2261ba.m13494a(th, "dDownLoad", "DexDownLoad()");
        }
    }

    /* renamed from: a */
    public void m13596a() {
        try {
            C2258az.m13510b().m13513a().submit(new RunnableC2243a(0));
        } catch (Throwable th) {
            C2261ba.m13494a(th, "dDownLoad", "startDownload()");
        }
    }

    /* renamed from: b */
    boolean m13592b() {
        C2244aq aqVar = this.f11015a;
        boolean z = aqVar != null && aqVar.m13583d();
        try {
            if (!C2261ba.m13497a(this.f11017c, this.f11015a) || !C2261ba.m13498a(this.f11015a) || !C2261ba.m13501a(this.f11020f, z) || C2261ba.m13503a(this.f11020f, this.f11015a, this.f11017c) || !C2261ba.m13502a(this.f11020f, this.f11017c, this.f11015a)) {
                return false;
            }
            C2249au.m13559b(this.f11020f, this.f11017c.m13116a());
            return true;
        } catch (Throwable th) {
            C2261ba.m13494a(th, "dDownLoad", "isNeedDownload()");
            return false;
        }
    }

    @Override // com.amap.api.p215b.p216a.C2281bj.AbstractC2282a
    /* renamed from: a */
    public void mo13415a(byte[] bArr, long j) {
        try {
            if (this.f11019e == null) {
                File file = new File(this.f11018d);
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                this.f11019e = new RandomAccessFile(file, "rw");
            }
            this.f11019e.seek(j);
            this.f11019e.write(bArr);
        } catch (Throwable th) {
            C2261ba.m13494a(th, "dDownLoad", "onDownload()");
        }
    }

    @Override // com.amap.api.p215b.p216a.C2281bj.AbstractC2282a
    /* renamed from: a */
    public void mo13416a(Throwable th) {
        try {
            C2261ba.m13496a(this.f11019e);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // com.amap.api.p215b.p216a.C2281bj.AbstractC2282a
    /* renamed from: c */
    public void mo13414c() {
        try {
            if (this.f11019e != null) {
                C2261ba.m13496a(this.f11019e);
                String b = this.f11015a.m13585b();
                if (C2261ba.m13492b(this.f11018d, b)) {
                    m13593a(b);
                    C2300bu buVar = new C2300bu(this.f11020f, this.f11017c.m13116a(), this.f11017c.m13112b(), "O008");
                    buVar.m13362a("{\"param_int_first\":1}");
                    C2301bv.m13357a(buVar, this.f11020f);
                } else {
                    new File(this.f11018d).delete();
                }
            }
        } catch (Throwable th) {
            C2261ba.m13494a(th, "dDownLoad", "onFinish()");
        }
    }

    /* renamed from: a */
    private void m13593a(String str) {
        String c = this.f11015a.m13584c();
        C2236aj ajVar = new C2236aj(this.f11020f, C2253aw.m13546c());
        C2249au.C2251a.m13555a(ajVar, new C2256ay.C2257a(this.f11015a.f11025a, str, this.f11015a.f11026b, c, this.f11015a.f11028d).m13519a("copy").m13521a(), C2256ay.m13530a(this.f11015a.f11025a, this.f11015a.f11026b, c, this.f11015a.f11028d));
        m13595a(this.f11020f, this.f11015a.f11026b);
        try {
            C2258az.m13510b().m13513a().submit(new RunnableC2243a(ajVar, 2));
        } catch (Throwable th) {
            C2261ba.m13494a(th, "dDownLoad", "onFinish1");
        }
    }

    /* renamed from: a */
    private void m13595a(Context context, String str) {
        try {
            SharedPreferences.Editor edit = context.getSharedPreferences(str, 0).edit();
            edit.clear();
            edit.commit();
        } catch (Throwable th) {
            C2261ba.m13494a(th, "dDownLoad", "clearMarker()");
        }
    }
}
