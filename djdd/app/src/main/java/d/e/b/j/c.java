package d.e.b.j;

import android.net.Uri;
import android.text.TextUtils;
import com.ali.auth.third.login.LoginConstants;
import com.duoduo.data.model.Video;
import com.duoduo.util.i;
import com.duoduo.util.p;
import com.duoduo.util.w;
import d.e.a.a.c;
import d.e.b.f.c0.g;
import d.e.b.f.c0.h;
import d.e.b.f.c0.j;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Random;

/* compiled from: VideoCacheMgrImpl.java */
/* loaded from: classes.dex */
public class c implements d.e.b.j.a, d.e.b.j.d.c {
    private static final String A = ".delay";
    private static final long C = 604800000;
    private static boolean D = false;
    private static final String t = "VideoCacheMgrImpl";
    private static final int u = 1;
    private static final int v = 2;
    private static final int w = 3;
    private static final int x = 4;
    private static int y = 4;

    /* renamed from: a  reason: collision with root package name */
    private Video f8099a;

    /* renamed from: b  reason: collision with root package name */
    private String f8100b;

    /* renamed from: c  reason: collision with root package name */
    private Uri f8101c;

    /* renamed from: d  reason: collision with root package name */
    private d.e.b.j.d.d f8102d;

    /* renamed from: e  reason: collision with root package name */
    private d.e.b.j.f.c f8103e;

    /* renamed from: f  reason: collision with root package name */
    private int f8104f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f8105g = false;

    /* renamed from: h  reason: collision with root package name */
    private boolean f8106h = false;

    /* renamed from: i  reason: collision with root package name */
    private boolean f8107i = false;

    /* renamed from: j  reason: collision with root package name */
    private boolean f8108j = false;

    /* renamed from: k  reason: collision with root package name */
    private boolean f8109k = false;
    private boolean l = false;
    private long m = 0;
    private Random n = new Random(System.currentTimeMillis());
    private int o = 0;
    private int p = 0;
    private long q = 0;
    private boolean r = false;
    private int s = -1;
    private static final String z = ".dat";
    private static String[] B = {z};

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoCacheMgrImpl.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f8110a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f8111b;

        a(String str, int i2) {
            this.f8110a = str;
            this.f8111b = i2;
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            com.duoduo.util.v0.a.b(c.t, "threadRequestMVUrl+run");
            String str = this.f8110a;
            if (c.this.o <= 5 && c.this.p <= 10) {
                if (TextUtils.isEmpty(str) || c.this.f8103e == null) {
                    i.b.a.c.e().c(new d.e.b.f.c0.a(1, this.f8111b));
                } else {
                    com.duoduo.util.v0.a.b(c.t, "4.threadRequestMVUrl, online url:" + str);
                    try {
                        if (d.e.b.g.f.b().a("SVideo", "Support302", 1) == 1) {
                            try {
                                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                                httpURLConnection.setInstanceFollowRedirects(false);
                                httpURLConnection.setRequestMethod("HEAD");
                                if (httpURLConnection.getResponseCode() == 302 || httpURLConnection.getResponseCode() == 301) {
                                    str = httpURLConnection.getHeaderField("Location");
                                    com.duoduo.util.v0.a.b(c.t, "cdn url 302跳转，location:" + str);
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        String host = Uri.parse(str).getHost();
                        com.duoduo.util.v0.a.b(c.t, "local host:" + host);
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    String a2 = c.this.f8103e == null ? null : c.this.f8103e.a(str);
                    if (TextUtils.isEmpty(a2)) {
                        i.b.a.c.e().c(new d.e.b.f.c0.a(1, this.f8111b));
                    } else {
                        i.b.a.c.e().c(new d.e.b.f.c0.e(Uri.parse(a2), this.f8111b));
                    }
                }
                return;
            }
            i.b.a.c.e().c(new d.e.b.f.c0.a(3, this.f8111b));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoCacheMgrImpl.java */
    /* loaded from: classes.dex */
    public class b extends c.d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f8113e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f8114f;

        b(String str, String str2) {
            this.f8113e = str;
            this.f8114f = str2;
        }

        @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
        public void a() {
            if ("MP4".equals(this.f8113e)) {
                d.e.b.j.e.b.a().d(c.this.f8099a, "MP4L");
            }
            d.e.b.j.e.b.a().a(c.this.f8099a, this.f8113e, this.f8114f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoCacheMgrImpl.java */
    /* renamed from: d.e.b.j.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0207c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Video f8116a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f8117b;

        /* compiled from: VideoCacheMgrImpl.java */
        /* renamed from: d.e.b.j.c$c$a */
        /* loaded from: classes.dex */
        class a extends c.d {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ String f8119e;

            a(String str) {
                this.f8119e = str;
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public synchronized void a() {
                com.duoduo.util.v0.a.b(c.t, "realStartDownMv+TYPE_DOWN+call");
                if ("MP4".equals(RunnableC0207c.this.f8117b)) {
                    d.e.b.j.e.b.a().d(c.this.f8099a, "MP4L");
                }
                d.e.b.j.e.b.a().a(c.this.f8099a, RunnableC0207c.this.f8117b, this.f8119e);
            }
        }

        RunnableC0207c(Video video, String str) {
            this.f8116a = video;
            this.f8117b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.duoduo.util.v0.a.b(c.t, "realStartDownMv+TYPE_DOWN+run");
            String str = i.a(16) + this.f8116a.f3577a + LoginConstants.UNDER_LINE + this.f8117b + d.e.b.j.d.d.EXT_FINISH;
            d.e.a.a.c.b().a(new a(str));
            c.this.f8107i = false;
            c.this.f8105g = true;
            c.this.f8106h = false;
            i.b.a.c.e().c(new d.e.b.f.c0.i(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoCacheMgrImpl.java */
    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f8121a;

        d(String str) {
            this.f8121a = str;
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            com.duoduo.util.v0.a.b(c.t, "realStartDownMv+TYPE_FINISH_CACHE+run");
            c.this.a(this.f8121a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoCacheMgrImpl.java */
    /* loaded from: classes.dex */
    public class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f8123a;

        e(String str) {
            this.f8123a = str;
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            c.this.a(this.f8123a);
        }
    }

    /* compiled from: VideoCacheMgrImpl.java */
    /* loaded from: classes.dex */
    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            File[] m = p.m(i.a(19));
            if (m != null && m.length > 0) {
                int i2 = 0;
                try {
                    for (int length = m.length - 1; length >= 0; length--) {
                        File file = m[length];
                        if (System.currentTimeMillis() - file.lastModified() > 604800000) {
                            i2++;
                            file.delete();
                        }
                    }
                    com.duoduo.util.v0.a.b(c.t, "-----autoClearOldCacheFiles--count=" + i2);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    private synchronized boolean j(Video video, String str) {
        com.duoduo.util.v0.a.b(t, "realStartDownMv");
        if (!this.l || this.f8109k) {
            int i2 = y;
            if (i2 == 1) {
                com.duoduo.util.v0.a.b(t, "realStartDownMv+TYPE_DOWN");
                if (!d.e.b.j.e.b.a().a(video, str)) {
                    this.f8106h = true;
                    this.f8107i = true;
                    w.a(w.b.NORMAL, new RunnableC0207c(video, str));
                }
            } else if (i2 == 2) {
                com.duoduo.util.v0.a.b(t, "realStartDownMv+TYPE_FINISH_CACHE");
                if (this.f8102d == null) {
                    return false;
                }
                this.f8099a = video;
                this.f8100b = str;
                this.f8108j = true;
                this.f8102d.a(video, str);
                w.a(w.b.NORMAL, new d(str));
            } else if (i2 == 3) {
                com.duoduo.util.v0.a.b(t, "realStartDownMv+TYPE_UNFINISH_CACHE");
                this.f8107i = true;
                this.f8105g = false;
                this.f8106h = true;
                i.b.a.c.e().c(new h());
            } else if (i2 == 4) {
                com.duoduo.util.v0.a.b(t, "realStartDownMv+TYPE_ONLINE_URL");
                if (!this.f8108j) {
                    this.f8107i = true;
                    this.f8105g = false;
                    this.f8106h = true;
                    if (this.f8109k) {
                        i.b.a.c.e().c(new h());
                    }
                } else if (this.f8102d == null) {
                    return false;
                } else {
                    this.f8099a = video;
                    this.f8102d.a(video, str);
                    w.a(w.b.NORMAL, new e(str));
                }
            }
            return true;
        }
        i.b.a.c.e().c(new d.e.b.f.c0.f(4));
        return false;
    }

    @Override // d.e.b.j.a
    public synchronized void e(Video video, String str) {
        com.duoduo.util.v0.a.b(t, "rePlayAndDownMv");
        this.s = -1;
        this.m = 0L;
        if (this.l && this.f8102d != null) {
            this.l = false;
            this.f8102d.a(false);
        }
        d(video, str);
        this.f8107i = true;
        this.f8105g = false;
        j(video, str);
    }

    @Override // d.e.b.j.a
    public boolean f(Video video, String str) {
        com.duoduo.util.v0.a.b(t, "startDownCacheFile");
        if (!this.f8106h) {
            return false;
        }
        if (this.f8107i) {
            return true;
        }
        if (video == null || video.f3577a != this.m) {
            return j(video, str);
        }
        return false;
    }

    @Override // d.e.b.j.a
    public synchronized boolean g(Video video, String str) {
        com.duoduo.util.v0.a.b(t, "continueRequestMVPlayUrl");
        if (this.r) {
            return true;
        }
        com.duoduo.util.v0.a.b(t, "3.continueRequestMVPlayUrl-------------");
        this.r = true;
        this.f8108j = false;
        this.f8099a = video;
        this.f8100b = str;
        try {
            a(true);
            this.f8105g = true;
            this.f8106h = true;
            y = 4;
            if (video.f3577a == this.m) {
                this.f8106h = false;
            } else {
                this.m = 0L;
            }
            a((Boolean) false, video.f3577a);
            a(str, video.f3577a, video.e());
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // d.e.b.j.a
    public int h() {
        return 0;
    }

    @Override // d.e.b.j.a
    public synchronized void h(Video video, String str) {
        com.duoduo.util.v0.a.b(t, "checkCacheFileIsValid");
        if (!(video == null || str == null)) {
            String str2 = null;
            int i2 = y;
            if (i2 == 1) {
                str2 = i.a(16) + video.f3577a + "-" + video.f3583g + d.e.b.j.d.d.EXT_FINISH;
            } else if (i2 == 2) {
                str2 = i(video, d.e.b.j.d.d.EXT_FINISH);
            } else if (i2 == 3) {
                str2 = i(video, d.e.b.j.d.d.EXT_UNFINISH);
            }
            if (str2 != null) {
                File file = new File(str2);
                if (file.exists()) {
                    com.duoduo.util.v0.a.b(t, "--checkCacheFileIsValid-deleted--bad--file---" + str2);
                    file.delete();
                }
            }
        }
    }

    @Override // d.e.b.j.a
    public synchronized boolean i() {
        com.duoduo.util.v0.a.b(t, "canDownCacheFile");
        if (this.f8099a != null && this.f8099a.f3577a == this.m) {
            return false;
        }
        return this.f8106h;
    }

    @Override // d.e.b.j.a
    public synchronized void d(Video video, String str) {
        com.duoduo.util.v0.a.b(t, "asyncRequestMVPlayUrl");
        if (video != null) {
            if (this.f8099a == null || this.f8099a.f3577a != video.f3577a || !this.f8100b.equals(str)) {
                this.f8107i = false;
            }
            this.f8099a = video;
            this.f8100b = str;
            this.r = false;
            this.f8108j = true;
            com.duoduo.util.v0.a.b(t, "Vid:" + video.f3577a + ", fileSize:" + video.f3583g + ", url:" + video.e());
            try {
                a(false);
                if (this.m != video.f3577a) {
                    this.f8102d.a(false);
                }
                this.f8101c = this.f8102d.c();
                if (this.f8101c != null) {
                    Uri uri = this.f8101c;
                    y = 2;
                    this.f8105g = true;
                    this.f8106h = true;
                    com.duoduo.util.v0.a.b(t, "Vid:" + video.f3577a + " 2.本地有完整缓存文件，getFinishedCacheFile:" + this.f8101c.toString());
                    i.b.a.c.e().c(new d.e.b.f.c0.d(uri, true, video.f3577a));
                    i.b.a.c.e().c(new d.e.b.f.c0.b(this.f8099a.f3577a, this.f8104f, 0));
                    return;
                }
                this.f8108j = false;
                y = 4;
                this.f8105g = true;
                this.f8106h = true;
                if (video.f3577a == this.m) {
                    this.f8106h = false;
                } else {
                    this.m = 0L;
                }
                com.duoduo.util.v0.a.b(t, "Vid:" + video.f3577a + " 4.没有下载文件也没有缓存，准备下载");
                a((Boolean) true, (long) video.f3577a);
                a(str, video.f3577a, video.e());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private synchronized void b(String str) {
        p.d(str);
        File file = new File(str);
        if (file.exists()) {
            if (file.isDirectory()) {
                for (File file2 : p.a(str, B)) {
                    b(file2.getPath());
                }
            } else {
                String str2 = this.n.nextInt() + A;
                while (true) {
                    if (!p.p((p.l(str) + File.separator) + str2)) {
                        break;
                    }
                    str2 = this.n.nextInt() + str2;
                }
                file.renameTo(new File(str2));
            }
        }
        com.duoduo.util.v0.a.b(t, "safeDelete");
    }

    @Override // d.e.b.j.a
    public synchronized boolean c(Video video, String str) {
        com.duoduo.util.v0.a.b(t, "breakDownMVFile");
        this.f8107i = false;
        return false;
    }

    private synchronized void a(boolean z2) throws Exception {
        com.duoduo.util.v0.a.b(t, "initProxyCacheObject, bContinuePlay:" + z2);
        if (this.f8102d == null) {
            this.f8102d = new d.e.b.j.d.b(this);
            this.f8103e = new d.e.b.j.f.c(this.f8102d);
        }
        if (this.f8103e != null) {
            this.f8103e.a(this.f8099a, z2);
            this.f8102d.a(this.f8099a, this.f8100b);
            if (!z2) {
                this.f8103e.a();
            }
        } else {
            throw new Exception("create proxy object exception!");
        }
    }

    private synchronized String i(Video video, String str) {
        com.duoduo.util.v0.a.b(t, "getCacheFilePath");
        return i.a(19) + video.f3577a + "-" + video.f3583g + str;
    }

    @Override // d.e.b.j.d.c
    public synchronized void c(d.e.b.j.d.a aVar) {
        com.duoduo.util.v0.a.b(t, "breakDownloadCacheFile");
        this.f8109k = false;
        this.f8107i = false;
    }

    @Override // d.e.b.j.a
    public synchronized void f() {
        com.duoduo.util.v0.a.b(t, "autoClearOldCacheFiles");
        if (!D) {
            D = true;
            w.a(w.b.NORMAL, new f());
        }
    }

    @Override // d.e.b.j.a
    public synchronized boolean c() {
        boolean z2;
        com.duoduo.util.v0.a.b(t, "isCaching");
        if (!this.f8108j) {
            if (!this.f8109k) {
                z2 = false;
            }
        }
        z2 = true;
        return z2;
    }

    @Override // d.e.b.j.a
    public synchronized boolean e() {
        com.duoduo.util.v0.a.b(t, "isDowningMVFile");
        int i2 = y;
        if (i2 == 1 || i2 == 2) {
            return false;
        }
        if (i2 != 3 && i2 != 4) {
            return false;
        }
        return this.f8107i;
    }

    @Override // d.e.b.j.a
    public synchronized void a(Video video, String str, int i2) {
        this.f8104f = i2;
        d(video, str);
    }

    private synchronized void a(Boolean bool, long j2) {
        com.duoduo.util.v0.a.b(t, "addTryTime");
        if (this.q != j2) {
            this.q = j2;
            this.o = 0;
            this.p = 0;
        }
        if (bool.booleanValue()) {
            this.o++;
        } else {
            this.p++;
        }
    }

    @Override // d.e.b.j.a
    public boolean b() {
        com.duoduo.util.v0.a.b(t, "canDragProcess");
        if (this.f8107i) {
            return false;
        }
        int i2 = y;
        if (i2 == 1 || i2 == 2 || this.f8108j) {
            return true;
        }
        return this.f8105g;
    }

    @Override // d.e.b.j.a
    public synchronized boolean b(Video video, String str) {
        com.duoduo.util.v0.a.b(t, "hasCacheFile");
        if (!(video == null || str == null)) {
            boolean exists = new File(i.a(19) + video.f3577a + "-" + video.f3583g + d.e.b.j.d.d.EXT_FINISH).exists();
            if (!exists) {
                exists = new File(i.a(16) + video.f3577a + "-" + video.f3583g + d.e.b.j.d.d.EXT_FINISH).exists();
            }
            return exists;
        }
        return false;
    }

    @Override // d.e.b.j.a
    public synchronized void g() {
        com.duoduo.util.v0.a.b(t, "closeCacheProxyWork");
        if (this.f8102d != null) {
            this.f8102d.b();
            this.f8102d = null;
        }
        if (this.f8103e != null) {
            this.f8103e.b();
            this.f8103e = null;
        }
        this.f8107i = false;
        this.f8105g = false;
        this.f8106h = false;
        this.f8108j = false;
        this.m = 0L;
        this.f8099a = null;
        this.f8101c = null;
    }

    private synchronized void a(String str, int i2, String str2) {
        com.duoduo.util.v0.a.b(t, "threadRequestMVUrl");
        w.a(w.b.NET, new a(str2, i2));
    }

    @Override // d.e.b.j.a
    public synchronized void a() {
        com.duoduo.util.v0.a.b(t, "breakCacheFile");
        if (this.f8102d != null) {
            this.f8102d.a();
        }
        int i2 = y;
        if (i2 == 1) {
            com.duoduo.util.v0.a.b(t, "breakCacheFile+TYPE_DOWN");
            this.f8105g = true;
            this.f8106h = true;
        } else if (i2 == 2) {
            com.duoduo.util.v0.a.b(t, "TYPE_FINISH_CACHE+TYPE_DOWN");
            this.f8105g = true;
            this.f8106h = true;
        } else if (i2 == 3) {
            com.duoduo.util.v0.a.b(t, "TYPE_UNFINISH_CACHE+TYPE_DOWN");
            this.f8105g = true;
            this.f8106h = false;
        } else if (i2 == 4) {
            com.duoduo.util.v0.a.b(t, "TYPE_ONLINE_URL+TYPE_DOWN");
            this.f8105g = true;
            this.f8106h = false;
        }
    }

    @Override // d.e.b.j.a
    public synchronized boolean b(Video video) {
        boolean z2;
        com.duoduo.util.v0.a.b(t, "hasAnyCacheFile");
        if (!b(video, "MP4")) {
            if (!b(video, "MP4L")) {
                z2 = false;
            }
        }
        z2 = true;
        return z2;
    }

    @Override // d.e.b.j.d.c
    public synchronized void b(d.e.b.j.d.a aVar) {
        com.duoduo.util.v0.a.b(t, "startCacheFile");
        this.f8109k = true;
        if (this.f8107i) {
            this.s = 0;
            com.duoduo.util.v0.a.b(t, "---startCacheFile---" + aVar.toString());
            i.b.a.c.e().c(new h());
        }
    }

    @Override // d.e.b.j.a
    public synchronized void d() {
        com.duoduo.util.v0.a.b(t, "clearMvCacheFiles");
        b(i.a(19));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000f, code lost:
        if (r2.f8106h == false) goto L_0x0013;
     */
    @Override // d.e.b.j.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean j() {
        /*
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = "VideoCacheMgrImpl"
            java.lang.String r1 = "isDownedMVFile"
            com.duoduo.util.v0.a.b(r0, r1)     // Catch: all -> 0x0015
            int r0 = d.e.b.j.c.y     // Catch: all -> 0x0015
            r1 = 1
            if (r0 != r1) goto L_0x0012
            boolean r0 = r2.f8106h     // Catch: all -> 0x0015
            if (r0 != 0) goto L_0x0012
            goto L_0x0013
        L_0x0012:
            r1 = 0
        L_0x0013:
            monitor-exit(r2)
            return r1
        L_0x0015:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.b.j.c.j():boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(String str) {
        com.duoduo.util.v0.a.b(t, "CopyFileAndRecordMV");
        String d2 = this.f8102d.d();
        if (!TextUtils.isEmpty(d2)) {
            d.e.a.a.c.b().a(new b(str, d2));
            this.f8107i = false;
            this.f8105g = true;
            this.f8106h = false;
            i.b.a.c.e().c(new d.e.b.f.c0.i(d2));
        } else {
            i.b.a.c.e().c(new d.e.b.f.c0.f(4));
        }
    }

    @Override // d.e.b.j.a
    public synchronized boolean a(Video video) {
        com.duoduo.util.v0.a.b(t, "cancelCacheMvById");
        if (video == null) {
            return false;
        }
        this.m = video.f3577a;
        if (this.f8099a != null && this.f8099a.f3577a == this.m) {
            this.f8106h = false;
            if (this.f8102d != null) {
                this.f8102d.a();
            }
        }
        return true;
    }

    @Override // d.e.b.j.d.c
    public synchronized void a(d.e.b.j.d.a aVar, long j2) {
        com.duoduo.util.v0.a.b(t, "loadOldCacheFile");
        this.f8109k = true;
        i.b.a.c.e().c(new j(j2));
    }

    @Override // d.e.b.j.d.c
    public void a(d.e.b.j.d.a aVar, int i2) {
        if (this.s != i2) {
            this.s = i2;
            com.duoduo.util.v0.a.b(t, "---downloadCacheProcess-------, Id= " + aVar.f8126a + "------, percent= " + i2);
            i.b.a.c.e().c(new g(this.s));
        }
    }

    @Override // d.e.b.j.d.c
    public synchronized void a(d.e.b.j.d.a aVar) {
        com.duoduo.util.v0.a.b(t, "endCacheFile");
        this.f8109k = false;
        if (aVar != null) {
            this.f8108j = aVar.f8129d == aVar.f8130e;
            if (this.f8108j) {
                i.b.a.c.e().c(new d.e.b.f.c0.b(aVar.f8126a, this.f8104f, 0));
                if (this.f8107i) {
                    com.duoduo.util.v0.a.b(t, "---endCacheFile---" + aVar.toString());
                    a(aVar.f8127b);
                    this.f8107i = false;
                }
            }
        }
    }

    @Override // d.e.b.j.d.c
    public synchronized void a(d.e.b.j.d.a aVar, Exception exc) {
        com.duoduo.util.v0.a.b(t, "downloadCacheFailed");
        this.f8109k = false;
        if (!this.l && this.f8107i) {
            i.b.a.c.e().c(new d.e.b.f.c0.f(4));
        }
        this.l = true;
        this.f8107i = false;
        int i2 = y;
        if (i2 == 1) {
            this.f8105g = true;
            this.f8106h = true;
        } else if (i2 == 2) {
            this.f8105g = true;
            this.f8106h = true;
        } else if (i2 == 3) {
            this.f8105g = true;
            this.f8106h = false;
        } else if (i2 == 4) {
            this.f8105g = true;
            this.f8106h = false;
        }
    }

    @Override // d.e.b.j.a
    public synchronized String a(Video video, String str) {
        com.duoduo.util.v0.a.b(t, "getCachedMvFile");
        if (video != null && !TextUtils.isEmpty(str)) {
            String i2 = i(video, d.e.b.j.d.d.EXT_FINISH);
            if (new File(i2).exists()) {
                return i2;
            }
            return null;
        }
        return null;
    }
}
