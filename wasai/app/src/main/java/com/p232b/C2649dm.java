package com.p232b;

import android.content.Context;
import android.text.TextUtils;
import com.p232b.C2542aq;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Map;

/* compiled from: SDKCoordinatorDownload.java */
@Deprecated
/* renamed from: com.b.dm */
/* loaded from: classes.dex */
public class C2649dm extends Thread implements C2542aq.AbstractC2543a {

    /* renamed from: h */
    private static String f13229h = "sodownload";

    /* renamed from: i */
    private static String f13230i = "sofail";

    /* renamed from: a */
    protected C2650a f13231a;

    /* renamed from: b */
    protected RandomAccessFile f13232b;

    /* renamed from: c */
    protected String f13233c;

    /* renamed from: d */
    protected String f13234d;

    /* renamed from: e */
    protected String f13235e;

    /* renamed from: f */
    protected Context f13236f;

    /* renamed from: g */
    private C2542aq f13237g;

    /* compiled from: SDKCoordinatorDownload.java */
    /* renamed from: com.b.dm$a */
    /* loaded from: classes.dex */
    public static class C2650a extends AbstractC2547as {

        /* renamed from: a */
        private String f13238a;

        C2650a(String str) {
            this.f13238a = str;
        }

        @Override // com.p232b.AbstractC2547as
        /* renamed from: a */
        public final Map<String, String> mo11581a() {
            return null;
        }

        @Override // com.p232b.AbstractC2547as
        /* renamed from: b */
        public final Map<String, String> mo11580b() {
            return null;
        }

        @Override // com.p232b.AbstractC2547as
        /* renamed from: c */
        public final String mo11579c() {
            return this.f13238a;
        }
    }

    public C2649dm(Context context, String str, String str2, String str3) {
        this.f13236f = context;
        this.f13235e = str3;
        this.f13233c = m11756a(context, str + "temp.so");
        this.f13234d = m11756a(context, "libwgs2gcj.so");
        this.f13231a = new C2650a(str2);
        this.f13237g = new C2542aq(this.f13231a);
    }

    /* renamed from: a */
    public static String m11756a(Context context, String str) {
        return context.getFilesDir().getAbsolutePath() + File.separator + "libso" + File.separator + str;
    }

    /* renamed from: a */
    public void mo11757a() {
        C2650a aVar = this.f13231a;
        if (aVar != null && !TextUtils.isEmpty(aVar.mo11579c()) && this.f13231a.mo11579c().contains("libJni_wgs2gcj.so")) {
            String c = this.f13231a.mo11579c();
            Context context = this.f13236f;
            if (c.contains(C2653do.m11733a()) && !new File(this.f13234d).exists()) {
                start();
            }
        }
    }

    @Override // com.p232b.C2542aq.AbstractC2543a
    /* renamed from: a */
    public final void mo11608a(byte[] bArr, long j) {
        try {
            if (this.f13232b == null) {
                File file = new File(this.f13233c);
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                try {
                    this.f13232b = new RandomAccessFile(file, "rw");
                } catch (FileNotFoundException e) {
                    C2664k.m11672b(e, "sdl", "oDd");
                    m11755b();
                }
            }
            if (this.f13232b != null) {
                try {
                    this.f13232b.seek(j);
                    this.f13232b.write(bArr);
                } catch (IOException e2) {
                    m11755b();
                    C2664k.m11672b(e2, "sdl", "oDd");
                }
            }
        } catch (Throwable th) {
            m11755b();
            C2664k.m11672b(th, "sdl", "oDd");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final void m11755b() {
        File file = new File(this.f13233c);
        if (file.exists()) {
            file.delete();
        }
    }

    @Override // com.p232b.C2542aq.AbstractC2543a
    /* renamed from: c */
    public final void mo11605c() {
        try {
            if (this.f13232b != null) {
                this.f13232b.close();
            }
            m11755b();
            File file = new File(m11756a(this.f13236f, "tempfile"));
            if (!file.exists()) {
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdir();
                }
                file.createNewFile();
            }
        } catch (Throwable th) {
            C2664k.m11672b(th, "sdl", "oe");
        }
    }

    /* renamed from: d */
    public void mo11603d() {
        try {
            if (this.f13232b != null) {
                this.f13232b.close();
            }
            String a = C2647dk.m11771a(this.f13233c);
            if (a == null || !a.equalsIgnoreCase(this.f13235e)) {
                m11755b();
            } else if (new File(this.f13234d).exists()) {
                m11755b();
            } else {
                new File(this.f13233c).renameTo(new File(this.f13234d));
            }
        } catch (Throwable th) {
            m11755b();
            File file = new File(this.f13234d);
            if (file.exists()) {
                file.delete();
            }
            C2664k.m11672b(th, "sdl", "ofs");
        }
    }

    @Override // com.p232b.C2542aq.AbstractC2543a
    /* renamed from: e */
    public final void mo11601e() {
        m11755b();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            File file = new File(m11756a(this.f13236f, "tempfile"));
            if (file.exists()) {
                file.delete();
            }
            this.f13237g.m12460a(this);
        } catch (Throwable th) {
            C2664k.m11672b(th, "sdl", "run");
            m11755b();
        }
    }
}
