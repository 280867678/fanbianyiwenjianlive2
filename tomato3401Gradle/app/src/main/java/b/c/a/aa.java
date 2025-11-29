package b.c.a;

import android.os.Environment;
import b.b.a.C0121d;
import b.b.a.K;
import b.b.a.c.b;
import b.b.a.c.c.i;
import b.b.a.c.c.j;
import b.b.a.c.c.n;
import b.b.a.c.c.s;
import b.b.a.l;
import com.tencent.smtt.sdk.TbsListener;
import com.tomatolive.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class aa implements s {
    public int d;
    public String e;
    public Pattern f;
    public String k;
    public int l = 0;
    public RunnableC0135g g = new RunnableC0135g(this);
    public AtomicBoolean h = new AtomicBoolean(true);
    public String i = null;
    public b j = null;

    /* renamed from: b  reason: collision with root package name */
    public l f177b = null;
    public Object c = new Object();

    public static /* synthetic */ void a(Exception exc) {
    }

    public static /* synthetic */ void b(Exception exc) {
    }

    public int a() {
        return this.g.f();
    }

    @Override // b.b.a.c.c.s
    public void a(j jVar, n nVar) {
        String path = jVar.getPath();
        if (!a(path)) {
            nVar.a(TbsListener.ErrorCode.INFO_DISABLE_X5);
        } else if (!this.h.get()) {
            nVar.a(500);
        } else {
            synchronized (this.c) {
                l socket = nVar.getSocket();
                if (socket != this.f177b) {
                    this.f177b = socket;
                }
            }
            String substring = path.substring(this.e.length() - 2);
            if (substring.toLowerCase().endsWith(".m3u8")) {
                synchronized (this) {
                    this.k = substring;
                    StringBuilder sb = new StringBuilder();
                    sb.append("new m3u8 request------->");
                    sb.append(jVar.i().toString());
                    sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    sb.append(Thread.currentThread().getId());
                    LogUtil.d(LogUtil.TAG_IPFS_SDK, sb.toString());
                    this.g.b(substring);
                    if (this.i == null) {
                        try {
                            wait(5000L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    if (this.i == null) {
                        this.k = null;
                        nVar.a(500);
                        return;
                    }
                    this.k = null;
                    int length = this.i.getBytes().length;
                    b bVar = new b();
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                    String format = String.format("bytes %d-%d/%d", 0, Integer.valueOf(length - 1), Integer.valueOf(length));
                    bVar.a("Content-Length", String.valueOf(length));
                    bVar.a("Content-Range", format);
                    bVar.a("Accept-Ranges", "bytes");
                    bVar.a("Date", simpleDateFormat.format(new Date()));
                    a(nVar, TbsListener.ErrorCode.UNZIP_IO_ERROR, bVar);
                    K.a(nVar.getSocket(), this.i.getBytes(), $$Lambda$2oMGfNVJiZLY0YAdi8UGIHQyrAw.INSTANCE);
                    this.i = null;
                    return;
                }
            }
            String str = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "dump/" + substring;
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "new file request------->fileName = " + substring + " \nheaders = " + jVar.i().toString() + " \nthreadid = " + Thread.currentThread().getId());
            synchronized (this) {
                this.k = substring;
                this.g.a(substring, jVar.i().a());
                if (this.j == null) {
                    try {
                        wait(5000L);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                }
                if (this.j == null) {
                    this.k = null;
                    nVar.a(500);
                    return;
                }
                this.k = null;
                a(nVar, TbsListener.ErrorCode.UNZIP_IO_ERROR, this.j);
                LogUtil.d(LogUtil.TAG_IPFS_SDK, "send header done!!!!!!!!!!!!!!");
                this.j = null;
                nVar.getSocket().a(new Z(this));
                ((C0121d) nVar.getSocket()).b(4);
            }
        }
    }

    public void a(n nVar, int i, b bVar) {
        String e = bVar.e(String.format(Locale.ENGLISH, "%s %s %s", "HTTP/1.1", Integer.valueOf(i), i.a((int) TbsListener.ErrorCode.UNZIP_IO_ERROR)));
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "------------------------------------------------------------------->New header: " + e);
        K.a(nVar.getSocket(), e.getBytes(), $$Lambda$nKl4qsPAAPvP7gzT7FyOIa0jrxY.INSTANCE);
    }

    public void a(U u, b.c.a.d.i iVar) {
        String m = u.m();
        this.d = this.d;
        this.e = m;
        this.f = Pattern.compile("^" + m);
        this.d = this.d;
        this.g.p();
        this.g.o();
        this.g.a(u, iVar);
    }

    public void a(String str, b bVar) {
        synchronized (this) {
            if (str != null) {
                if (this.k != null && this.k.compareTo(str) == 0) {
                    this.j = bVar;
                    LogUtil.d(LogUtil.TAG_IPFS_SDK, "Wake up replyHeaders");
                    notify();
                }
            }
        }
    }

    public void a(String str, String str2) {
        synchronized (this) {
            if (str != null) {
                if (this.k != null && this.k.compareTo(str) == 0) {
                    this.i = str2;
                    LogUtil.d(LogUtil.TAG_IPFS_SDK, "RelayM3U8File done!");
                    notify();
                }
            }
        }
    }

    public void a(boolean z) {
        this.h.set(z);
        this.g.a(z);
    }

    public boolean a(String str) {
        Pattern pattern = this.f;
        return pattern != null && pattern.matcher(str).matches();
    }

    public void b() {
        this.g.k();
    }

    public boolean b(String str) {
        synchronized (this) {
            if (str != null) {
                try {
                    if (this.k != null && this.k.compareTo(str) == 0) {
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return false;
        }
    }

    public void c() {
        LogUtil.d(LogUtil.TAG_IPFS_SDK_CZ, "proxy handler begin stop");
        synchronized (this.c) {
            this.f = null;
            this.f177b = null;
            this.g.q();
        }
    }
}
