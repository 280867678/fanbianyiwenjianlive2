package d.c.b.a.b;

import a.b.a.h0;
import a.b.a.t;
import android.text.TextUtils;
import d.c.b.a.e.b;
import d.c.b.a.e.c;
import d.c.b.a.e.h;
import d.c.b.a.e.m;
import d.c.b.a.e.p;
import f.d.h.a;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* compiled from: FileRequest.java */
/* loaded from: classes.dex */
public class c extends d.c.b.a.e.c<File> {
    private File v;
    private File w;
    private final Object x = new Object();
    @h0
    @t("mLock")
    private p.a<File> y;

    /* compiled from: FileRequest.java */
    /* loaded from: classes.dex */
    public interface a extends p.a<File> {
        void a(long j2, long j3);
    }

    public c(String str, String str2, p.a<File> aVar) {
        super(str2, aVar);
        this.y = aVar;
        this.v = new File(str);
        this.w = new File(str + ".tmp");
        try {
            if (!(this.v == null || this.v.getParentFile() == null || this.v.getParentFile().exists())) {
                this.v.getParentFile().mkdirs();
            }
        } catch (Throwable unused) {
        }
        setRetryPolicy(new h(25000, 1, 1.0f));
        setShouldCache(false);
    }

    private boolean b(b bVar) {
        return TextUtils.equals(a(bVar, a.b.CONTENT_ENCODING), "gzip");
    }

    private boolean c(b bVar) {
        if (TextUtils.equals(a(bVar, "Accept-Ranges"), "bytes")) {
            return true;
        }
        String a2 = a(bVar, "Content-Range");
        return a2 != null && a2.startsWith("bytes");
    }

    private void h() {
        try {
            this.v.delete();
        } catch (Throwable unused) {
        }
        try {
            this.v.delete();
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.c.b.a.e.c
    public p<File> a(m mVar) {
        if (isCanceled()) {
            h();
            return p.a(new d.c.b.a.f.a("Request was Canceled!"));
        } else if (!this.w.canRead() || this.w.length() <= 0) {
            h();
            return p.a(new d.c.b.a.f.a("Download temporary file was invalid!"));
        } else if (this.w.renameTo(this.v)) {
            return p.a(null, d.c.b.a.d.b.a(mVar));
        } else {
            h();
            return p.a(new d.c.b.a.f.a("Can't rename the download temporary file!"));
        }
    }

    @Override // d.c.b.a.e.c
    public void cancel() {
        super.cancel();
        synchronized (this.x) {
            this.y = null;
        }
    }

    public File f() {
        return this.v;
    }

    public File g() {
        return this.w;
    }

    @Override // d.c.b.a.e.c
    public Map<String, String> getHeaders() throws d.c.b.a.f.b {
        HashMap hashMap = new HashMap();
        hashMap.put("Range", "bytes=" + this.w.length() + "-");
        hashMap.put(d.g.a.a.a.HEADER_ACCEPT_ENCODING, "identity");
        return hashMap;
    }

    @Override // d.c.b.a.e.c
    public c.EnumC0190c getPriority() {
        return c.EnumC0190c.LOW;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0146 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] a(d.c.b.a.e.b r19) throws java.io.IOException, d.c.b.a.f.g {
        /*
            Method dump skipped, instructions count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d.c.b.a.b.c.a(d.c.b.a.e.b):byte[]");
    }

    private String a(b bVar, String str) {
        if (bVar == null || bVar.c() == null || bVar.c().isEmpty()) {
            return null;
        }
        for (d.c.b.a.e.a aVar : bVar.c()) {
            if (aVar != null && TextUtils.equals(aVar.a(), str)) {
                return aVar.b();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.c.b.a.e.c
    public void a(p<File> pVar) {
        p.a<File> aVar;
        synchronized (this.x) {
            aVar = this.y;
        }
        if (aVar != null) {
            aVar.a(p.a(this.v, pVar.f7463b));
        }
    }

    @Override // d.c.b.a.e.c
    protected void a(long j2, long j3) {
        p.a<File> aVar;
        synchronized (this.x) {
            aVar = this.y;
        }
        if (aVar instanceof a) {
            ((a) aVar).a(j2, j3);
        }
    }
}
