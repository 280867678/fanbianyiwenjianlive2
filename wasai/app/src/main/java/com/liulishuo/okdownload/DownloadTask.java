package com.liulishuo.okdownload;

import android.net.Uri;
import com.liulishuo.okdownload.p380a.C3609c;
import com.liulishuo.okdownload.p380a.IdentifiedTask;
import com.liulishuo.okdownload.p380a.p381a.BreakpointInfo;
import com.liulishuo.okdownload.p380a.p385e.DownloadStrategy;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.liulishuo.okdownload.c */
/* loaded from: classes.dex */
public class DownloadTask extends IdentifiedTask implements Comparable<DownloadTask> {

    /* renamed from: a */
    private final int f16914a;

    /* renamed from: b */
    private final String f16915b;

    /* renamed from: c */
    private final Uri f16916c;

    /* renamed from: d */
    private final Map<String, List<String>> f16917d;

    /* renamed from: e */
    private BreakpointInfo f16918e;

    /* renamed from: g */
    private final int f16919g;

    /* renamed from: h */
    private final int f16920h;

    /* renamed from: i */
    private final int f16921i;

    /* renamed from: j */
    private final int f16922j;

    /* renamed from: k */
    private final int f16923k;

    /* renamed from: l */
    private final Integer f16924l;

    /* renamed from: m */
    private final Boolean f16925m;

    /* renamed from: n */
    private final boolean f16926n;

    /* renamed from: o */
    private final boolean f16927o;

    /* renamed from: p */
    private final int f16928p;

    /* renamed from: q */
    private volatile DownloadListener f16929q;

    /* renamed from: r */
    private final boolean f16930r;

    /* renamed from: s */
    private final AtomicLong f16931s = new AtomicLong();

    /* renamed from: t */
    private final boolean f16932t;

    /* renamed from: u */
    private final DownloadStrategy.C3632a f16933u;

    /* renamed from: v */
    private final File f16934v;

    /* renamed from: w */
    private final File f16935w;

    /* renamed from: x */
    private File f16936x;

    /* renamed from: y */
    private String f16937y;

    public DownloadTask(String str, Uri uri, int i, int i2, int i3, int i4, int i5, boolean z, int i6, Map<String, List<String>> map, String str2, boolean z2, boolean z3, Boolean bool, Integer num, Boolean bool2) {
        Boolean bool3;
        String str3 = str2;
        this.f16915b = str;
        this.f16916c = uri;
        this.f16919g = i;
        this.f16920h = i2;
        this.f16921i = i3;
        this.f16922j = i4;
        this.f16923k = i5;
        this.f16927o = z;
        this.f16928p = i6;
        this.f16917d = map;
        this.f16926n = z2;
        this.f16930r = z3;
        this.f16924l = num;
        this.f16925m = bool2;
        if (C3609c.m7260b(uri)) {
            File file = new File(uri.getPath());
            if (bool != null) {
                if (bool.booleanValue()) {
                    if (!file.exists() || !file.isFile()) {
                        if (!C3609c.m7267a((CharSequence) str2)) {
                            C3609c.m7265a("DownloadTask", "Discard filename[" + str3 + "] because you set filenameFromResponse=true");
                            str3 = null;
                        }
                        this.f16935w = file;
                        bool3 = bool;
                    } else {
                        throw new IllegalArgumentException("If you want filename from response please make sure you provide path is directory " + file.getPath());
                    }
                } else if (file.exists() && file.isDirectory() && C3609c.m7267a((CharSequence) str2)) {
                    throw new IllegalArgumentException("If you don't want filename from response please make sure you have already provided valid filename or not directory path " + file.getPath());
                } else if (C3609c.m7267a((CharSequence) str2)) {
                    str3 = file.getName();
                    this.f16935w = C3609c.m7268a(file);
                    bool3 = bool;
                } else {
                    this.f16935w = file;
                    bool3 = bool;
                }
            } else if (!file.exists() || !file.isDirectory()) {
                bool3 = false;
                if (file.exists()) {
                    if (C3609c.m7267a((CharSequence) str2) || file.getName().equals(str3)) {
                        str3 = file.getName();
                        this.f16935w = C3609c.m7268a(file);
                    } else {
                        throw new IllegalArgumentException("Uri already provided filename!");
                    }
                } else if (C3609c.m7267a((CharSequence) str2)) {
                    str3 = file.getName();
                    this.f16935w = C3609c.m7268a(file);
                } else {
                    this.f16935w = file;
                }
            } else {
                bool3 = true;
                this.f16935w = file;
            }
            this.f16932t = bool3.booleanValue();
        } else {
            this.f16932t = false;
            this.f16935w = new File(uri.getPath());
        }
        if (C3609c.m7267a((CharSequence) str3)) {
            this.f16933u = new DownloadStrategy.C3632a();
            this.f16934v = this.f16935w;
        } else {
            this.f16933u = new DownloadStrategy.C3632a(str3);
            this.f16936x = new File(this.f16935w, str3);
            this.f16934v = this.f16936x;
        }
        this.f16914a = OkDownload.m7017j().m7024c().mo7290b(this);
    }

    /* renamed from: a */
    public boolean m7067a() {
        return this.f16932t;
    }

    /* renamed from: b */
    public Map<String, List<String>> m7060b() {
        return this.f16917d;
    }

    @Override // com.liulishuo.okdownload.p380a.IdentifiedTask
    /* renamed from: c */
    public int mo7037c() {
        return this.f16914a;
    }

    @Override // com.liulishuo.okdownload.p380a.IdentifiedTask
    /* renamed from: d */
    public String mo7036d() {
        return this.f16933u.m7116a();
    }

    /* renamed from: e */
    public boolean m7057e() {
        return this.f16926n;
    }

    /* renamed from: f */
    public boolean m7056f() {
        return this.f16930r;
    }

    /* renamed from: g */
    public DownloadStrategy.C3632a m7055g() {
        return this.f16933u;
    }

    /* renamed from: h */
    public Uri m7054h() {
        return this.f16916c;
    }

    @Override // com.liulishuo.okdownload.p380a.IdentifiedTask
    /* renamed from: i */
    public String mo7035i() {
        return this.f16915b;
    }

    /* renamed from: a */
    public void m7061a(String str) {
        this.f16937y = str;
    }

    /* renamed from: j */
    public String m7053j() {
        return this.f16937y;
    }

    @Override // com.liulishuo.okdownload.p380a.IdentifiedTask
    /* renamed from: k */
    protected File mo7034k() {
        return this.f16934v;
    }

    @Override // com.liulishuo.okdownload.p380a.IdentifiedTask
    /* renamed from: l */
    public File mo7033l() {
        return this.f16935w;
    }

    /* renamed from: m */
    public File m7052m() {
        String a = this.f16933u.m7116a();
        if (a == null) {
            return null;
        }
        if (this.f16936x == null) {
            this.f16936x = new File(this.f16935w, a);
        }
        return this.f16936x;
    }

    /* renamed from: n */
    public int m7051n() {
        return this.f16920h;
    }

    /* renamed from: o */
    public int m7050o() {
        return this.f16921i;
    }

    /* renamed from: p */
    public int m7049p() {
        return this.f16922j;
    }

    /* renamed from: q */
    public int m7048q() {
        return this.f16923k;
    }

    /* renamed from: r */
    public boolean m7047r() {
        return this.f16927o;
    }

    /* renamed from: s */
    public int m7046s() {
        return this.f16928p;
    }

    /* renamed from: t */
    public Integer m7045t() {
        return this.f16924l;
    }

    /* renamed from: u */
    public Boolean m7044u() {
        return this.f16925m;
    }

    /* renamed from: v */
    long m7043v() {
        return this.f16931s.get();
    }

    /* renamed from: a */
    void m7065a(long j) {
        this.f16931s.set(j);
    }

    /* renamed from: a */
    void m7064a(BreakpointInfo bVar) {
        this.f16918e = bVar;
    }

    /* renamed from: a */
    public void m7063a(DownloadListener aVar) {
        this.f16929q = aVar;
        OkDownload.m7017j().m7027a().m7226a(this);
    }

    /* renamed from: w */
    public DownloadListener m7042w() {
        return this.f16929q;
    }

    /* renamed from: x */
    public int m7041x() {
        return this.f16919g;
    }

    /* renamed from: a */
    public int compareTo(DownloadTask cVar) {
        return cVar.m7041x() - m7041x();
    }

    /* compiled from: DownloadTask.java */
    /* renamed from: com.liulishuo.okdownload.c$a */
    /* loaded from: classes.dex */
    public static class C3644a {

        /* renamed from: a */
        final String f16938a;

        /* renamed from: b */
        final Uri f16939b;

        /* renamed from: c */
        private volatile Map<String, List<String>> f16940c;

        /* renamed from: d */
        private int f16941d;

        /* renamed from: k */
        private String f16948k;

        /* renamed from: n */
        private Boolean f16951n;

        /* renamed from: o */
        private Integer f16952o;

        /* renamed from: p */
        private Boolean f16953p;

        /* renamed from: e */
        private int f16942e = 4096;

        /* renamed from: f */
        private int f16943f = 16384;

        /* renamed from: g */
        private int f16944g = 65536;

        /* renamed from: h */
        private int f16945h = 2000;

        /* renamed from: i */
        private boolean f16946i = true;

        /* renamed from: j */
        private int f16947j = 3000;

        /* renamed from: l */
        private boolean f16949l = true;

        /* renamed from: m */
        private boolean f16950m = false;

        public C3644a(String str, File file) {
            this.f16938a = str;
            this.f16939b = Uri.fromFile(file);
        }

        /* renamed from: a */
        public C3644a m7039a(int i) {
            this.f16952o = Integer.valueOf(i);
            return this;
        }

        /* renamed from: b */
        public C3644a m7038b(int i) {
            this.f16947j = i;
            return this;
        }

        /* renamed from: a */
        public DownloadTask m7040a() {
            return new DownloadTask(this.f16938a, this.f16939b, this.f16941d, this.f16942e, this.f16943f, this.f16944g, this.f16945h, this.f16946i, this.f16947j, this.f16940c, this.f16948k, this.f16949l, this.f16950m, this.f16951n, this.f16952o, this.f16953p);
        }
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if (!(obj instanceof DownloadTask)) {
            return false;
        }
        DownloadTask cVar = (DownloadTask) obj;
        if (cVar.f16914a == this.f16914a) {
            return true;
        }
        return m7325a((IdentifiedTask) cVar);
    }

    public int hashCode() {
        return (this.f16915b + this.f16934v.toString() + this.f16933u.m7116a()).hashCode();
    }

    public String toString() {
        return super.toString() + "@" + this.f16914a + "@" + this.f16915b + "@" + this.f16935w.toString() + "/" + this.f16933u.m7116a();
    }

    /* renamed from: a */
    public C3645b m7066a(int i) {
        return new C3645b(i, this);
    }

    /* compiled from: DownloadTask.java */
    /* renamed from: com.liulishuo.okdownload.c$c */
    /* loaded from: classes.dex */
    public static class C3646c {
        /* renamed from: a */
        public static long m7032a(DownloadTask cVar) {
            return cVar.m7043v();
        }

        /* renamed from: a */
        public static void m7031a(DownloadTask cVar, long j) {
            cVar.m7065a(j);
        }

        /* renamed from: a */
        public static void m7030a(DownloadTask cVar, BreakpointInfo bVar) {
            cVar.m7064a(bVar);
        }
    }

    /* compiled from: DownloadTask.java */
    /* renamed from: com.liulishuo.okdownload.c$b */
    /* loaded from: classes.dex */
    public static class C3645b extends IdentifiedTask {

        /* renamed from: a */
        final int f16954a;

        /* renamed from: b */
        final String f16955b;

        /* renamed from: c */
        final File f16956c;

        /* renamed from: d */
        final String f16957d;

        /* renamed from: e */
        final File f16958e;

        public C3645b(int i, DownloadTask cVar) {
            this.f16954a = i;
            this.f16955b = cVar.f16915b;
            this.f16958e = cVar.mo7033l();
            this.f16956c = cVar.f16934v;
            this.f16957d = cVar.mo7036d();
        }

        @Override // com.liulishuo.okdownload.p380a.IdentifiedTask
        /* renamed from: c */
        public int mo7037c() {
            return this.f16954a;
        }

        @Override // com.liulishuo.okdownload.p380a.IdentifiedTask
        /* renamed from: i */
        public String mo7035i() {
            return this.f16955b;
        }

        @Override // com.liulishuo.okdownload.p380a.IdentifiedTask
        /* renamed from: k */
        protected File mo7034k() {
            return this.f16956c;
        }

        @Override // com.liulishuo.okdownload.p380a.IdentifiedTask
        /* renamed from: l */
        public File mo7033l() {
            return this.f16958e;
        }

        @Override // com.liulishuo.okdownload.p380a.IdentifiedTask
        /* renamed from: d */
        public String mo7036d() {
            return this.f16957d;
        }
    }
}
