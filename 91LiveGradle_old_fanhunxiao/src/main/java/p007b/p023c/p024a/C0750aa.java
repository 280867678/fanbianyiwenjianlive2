package p007b.p023c.p024a;

import android.os.Environment;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsListener;
import com.zzz.ipfssdk.LogUtil;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import p007b.p012b.p013a.AbstractC0705l;
import p007b.p012b.p013a.C0601K;
import p007b.p012b.p013a.C0684d;
import p007b.p012b.p013a.p016c.C0642b;
import p007b.p012b.p013a.p016c.p019c.AbstractC0663j;
import p007b.p012b.p013a.p016c.p019c.AbstractC0667n;
import p007b.p012b.p013a.p016c.p019c.AbstractC0676s;
import p007b.p012b.p013a.p016c.p019c.C0662i;
import p007b.p023c.p024a.p028d.C0768i;

/* renamed from: b.c.a.aa */
public class C0750aa implements AbstractC0676s {

    /* renamed from: b */
    public AbstractC0705l f480b = null;

    /* renamed from: c */
    public Object f481c = new Object();

    /* renamed from: d */
    public int f482d;

    /* renamed from: e */
    public String f483e;

    /* renamed from: f */
    public Pattern f484f;

    /* renamed from: g */
    public RunnableC0784g f485g = new RunnableC0784g(this);

    /* renamed from: h */
    public AtomicBoolean f486h = new AtomicBoolean(true);

    /* renamed from: i */
    public String f487i = null;

    /* renamed from: j */
    public C0642b f488j = null;

    /* renamed from: k */
    public String f489k;

    /* renamed from: l */
    public int f490l = 0;

    /* renamed from: a */
    public static /* synthetic */ void m520a(Exception exc) {
    }

    /* renamed from: b */
    public static /* synthetic */ void m522b(Exception exc) {
    }

    /* renamed from: a */
    public int mo11567a() {
        return this.f485g.mo11766f();
    }

    @Override // p007b.p012b.p013a.p016c.p019c.AbstractC0676s
    /* renamed from: a */
    public void mo11403a(AbstractC0663j jVar, AbstractC0667n nVar) {
        String path = jVar.getPath();
        if (!mo11573a(path)) {
            nVar.mo11384a(TbsListener.ErrorCode.INFO_DISABLE_X5);
        } else if (!this.f486h.get()) {
            nVar.mo11384a(500);
        } else {
            synchronized (this.f481c) {
                AbstractC0705l socket = nVar.getSocket();
                if (socket != this.f480b) {
                    this.f480b = socket;
                }
            }
            String substring = path.substring(this.f483e.length() - 2);
            if (substring.toLowerCase().endsWith(".m3u8")) {
                synchronized (this) {
                    this.f489k = substring;
                    LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "new m3u8 request------->" + jVar.mo11372i().toString() + ConstantUtils.PLACEHOLDER_STR_ONE + Thread.currentThread().getId());
                    this.f485g.mo11755b(substring);
                    if (this.f487i == null) {
                        try {
                            wait(5000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    if (this.f487i == null) {
                        this.f489k = null;
                        nVar.mo11384a(500);
                        return;
                    }
                    this.f489k = null;
                    int length = this.f487i.getBytes().length;
                    C0642b bVar = new C0642b();
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                    String format = String.format("bytes %d-%d/%d", 0, Integer.valueOf(length - 1), Integer.valueOf(length));
                    bVar.mo11329a("Content-Length", String.valueOf(length));
                    bVar.mo11329a("Content-Range", format);
                    bVar.mo11329a("Accept-Ranges", "bytes");
                    bVar.mo11329a("Date", simpleDateFormat.format(new Date()));
                    mo11568a(nVar, TbsListener.ErrorCode.UNZIP_IO_ERROR, bVar);
                    C0601K.m95a(nVar.getSocket(), this.f487i.getBytes(), $$Lambda$2oMGfNVJiZLY0YAdi8UGIHQyrAw.INSTANCE);
                    this.f487i = null;
                    return;
                }
            }
            String str = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "dump/" + substring;
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "new file request------->fileName = " + substring + " \nheaders = " + jVar.mo11372i().toString() + " \nthreadid = " + Thread.currentThread().getId());
            synchronized (this) {
                this.f489k = substring;
                this.f485g.mo11745a(substring, jVar.mo11372i().mo11331a());
                if (this.f488j == null) {
                    try {
                        wait(5000);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                }
                if (this.f488j == null) {
                    this.f489k = null;
                    nVar.mo11384a(500);
                    return;
                }
                this.f489k = null;
                mo11568a(nVar, TbsListener.ErrorCode.UNZIP_IO_ERROR, this.f488j);
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "send header done!!!!!!!!!!!!!!");
                this.f488j = null;
                nVar.getSocket().mo11387a(new C0747Z(this));
                ((C0684d) nVar.getSocket()).mo11412b(4);
            }
        }
    }

    /* renamed from: a */
    public void mo11568a(AbstractC0667n nVar, int i, C0642b bVar) {
        String e = bVar.mo11337e(String.format(Locale.ENGLISH, "%s %s %s", "HTTP/1.1", Integer.valueOf(i), C0662i.m215a((int) TbsListener.ErrorCode.UNZIP_IO_ERROR)));
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "------------------------------------------------------------------->New header: " + e);
        C0601K.m95a(nVar.getSocket(), e.getBytes(), $$Lambda$nKl4qsPAAPvP7gzT7FyOIa0jrxY.INSTANCE);
    }

    /* renamed from: a */
    public void mo11569a(C0742U u, C0768i iVar) {
        String m = u.mo11543m();
        this.f482d = this.f482d;
        this.f483e = m;
        this.f484f = Pattern.compile("^" + m);
        this.f482d = this.f482d;
        this.f485g.mo11777p();
        this.f485g.mo11776o();
        this.f485g.mo11736a(u, iVar);
    }

    /* renamed from: a */
    public void mo11570a(String str, C0642b bVar) {
        synchronized (this) {
            if (str != null) {
                if (this.f489k != null && this.f489k.compareTo(str) == 0) {
                    this.f488j = bVar;
                    LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "Wake up replyHeaders");
                    notify();
                }
            }
        }
    }

    /* renamed from: a */
    public void mo11571a(String str, String str2) {
        synchronized (this) {
            if (str != null) {
                if (this.f489k != null && this.f489k.compareTo(str) == 0) {
                    this.f487i = str2;
                    LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "RelayM3U8File done!");
                    notify();
                }
            }
        }
    }

    /* renamed from: a */
    public void mo11572a(boolean z) {
        this.f486h.set(z);
        this.f485g.mo11747a(z);
    }

    /* renamed from: a */
    public boolean mo11573a(String str) {
        Pattern pattern = this.f484f;
        return pattern != null && pattern.matcher(str).matches();
    }

    /* renamed from: b */
    public void mo11574b() {
        this.f485g.mo11772k();
    }

    /* renamed from: b */
    public boolean mo11575b(String str) {
        synchronized (this) {
            if (str != null) {
                try {
                    if (this.f489k != null && this.f489k.compareTo(str) == 0) {
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return false;
        }
    }

    /* renamed from: c */
    public void mo11576c() {
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK_CZ, "proxy handler begin stop");
        synchronized (this.f481c) {
            this.f484f = null;
            this.f480b = null;
            this.f485g.mo11778q();
        }
    }
}
