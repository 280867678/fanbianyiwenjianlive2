package jaygoo.library.m3u8downloader;

import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jaygoo.library.m3u8downloader.bean.C18692a;
import jaygoo.library.m3u8downloader.bean.M3U8;
import jaygoo.library.m3u8downloader.p475a.C18685b;
import jaygoo.library.m3u8downloader.p476b.C18688b;
import jaygoo.library.m3u8downloader.p476b.C18690d;

/* renamed from: jaygoo.library.m3u8downloader.e */
/* loaded from: classes.dex */
public class C18702e {

    /* renamed from: a */
    private long f59492a;

    /* renamed from: b */
    private C18695c f59493b;

    /* renamed from: c */
    private C18696d f59494c;

    /* renamed from: d */
    private Map<String, AbstractC18712j> f59495d;

    /* renamed from: e */
    private C18685b f59496e;

    private C18702e() {
        this.f59495d = new HashMap();
        this.f59493b = new C18695c();
        this.f59494c = new C18696d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jaygoo.library.m3u8downloader.e$a */
    /* loaded from: classes.dex */
    public static class C18706a {

        /* renamed from: a */
        static C18702e f59510a = new C18702e();

        private C18706a() {
        }
    }

    /* renamed from: a */
    public static C18702e m14791a() {
        return C18706a.f59510a;
    }

    /* renamed from: d */
    private boolean m14777d() {
        boolean z;
        if (System.currentTimeMillis() - this.f59492a <= 100) {
            z = true;
            C18688b.m14882a("is too quickly click!");
        } else {
            z = false;
        }
        this.f59492a = System.currentTimeMillis();
        return z;
    }

    /* renamed from: a */
    private void m14785a(C18692a aVar, String str) {
        aVar.m14842a(-1);
        AbstractC18712j jVar = this.f59495d.get(str);
        if (jVar != null) {
            jVar.mo14744b(aVar);
        }
    }

    /* renamed from: a */
    public void m14789a(String str, long j, String str2, long j2, String str3, AbstractC18712j jVar) {
        if (!TextUtils.isEmpty(str2)) {
            C18692a aVar = new C18692a(str2);
            aVar.m14840a(str3);
            aVar.m14835c(str);
            this.f59495d.put(str2, jVar);
            if (this.f59493b.m14811c(aVar)) {
                C18692a a = this.f59493b.m14817a(str2);
                a.m14840a(str3);
                if (a.m14832f() == 3 || a.m14832f() == 4) {
                    m14784a(a, str2, j, j2);
                } else {
                    m14781b(str2);
                }
            } else {
                this.f59493b.m14816a(aVar);
                m14784a(aVar, str2, j, j2);
            }
        }
    }

    /* renamed from: a */
    public String m14790a(String str) {
        this.f59496e = new C18685b();
        String a = this.f59496e.m14892a(str);
        this.f59496e.m14891c();
        return a;
    }

    /* renamed from: b */
    public void m14782b() {
        C18685b bVar = this.f59496e;
        if (bVar != null) {
            bVar.m14890d();
            this.f59496e = null;
        }
    }

    /* renamed from: b */
    public void m14781b(String str) {
        C18692a a;
        if (!TextUtils.isEmpty(str) && (a = this.f59493b.m14817a(str)) != null) {
            a.m14842a(3);
            AbstractC18712j jVar = this.f59495d.get(str);
            if (jVar != null) {
                jVar.mo14743c(a);
            }
            if (str.equals(a.m14833e())) {
                this.f59494c.m14799b(str);
            }
        }
    }

    /* renamed from: c */
    public void m14778c(String str) {
        C18692a a;
        if (!TextUtils.isEmpty(str) && (a = this.f59493b.m14817a(str)) != null) {
            this.f59493b.m14813b(a);
        }
    }

    /* renamed from: a */
    public void m14787a(List<String> list) {
        C18692a a;
        if (!(list == null || list.size() == 0)) {
            for (String str : list) {
                if (this.f59493b.m14811c(new C18692a(str)) && (a = this.f59493b.m14817a(str)) != null) {
                    a.m14842a(3);
                    AbstractC18712j jVar = this.f59495d.get(str);
                    if (jVar != null) {
                        jVar.mo14743c(a);
                    }
                    if (a.equals(a)) {
                        this.f59494c.m14799b(str);
                    }
                    this.f59493b.m14813b(a);
                }
            }
        }
    }

    /* renamed from: d */
    public boolean m14776d(String str) {
        try {
            return this.f59494c.m14797c(str).exists();
        } catch (Exception e) {
            C18688b.m14881b(e.getMessage());
            return false;
        }
    }

    /* renamed from: e */
    public String m14775e(String str) {
        return this.f59494c.m14797c(str).getPath();
    }

    /* renamed from: f */
    public void m14774f(String str) {
        this.f59494c.m14807a(str);
    }

    /* renamed from: c */
    public String m14779c() {
        return this.f59494c.m14808a();
    }

    /* renamed from: a */
    private void m14784a(final C18692a aVar, final String str, final long j, long j2) {
        if (aVar != null) {
            m14785a(aVar, str);
            if (aVar.m14832f() == 3) {
                C18688b.m14882a("start download task, but task has pause: " + aVar.m14833e());
                return;
            }
            try {
                C18688b.m14882a("====== start downloading ===== " + aVar.m14833e());
                final AbstractC18712j jVar = this.f59495d.get(str);
                this.f59494c.m14805a(aVar.m14829i(), aVar.m14833e(), j2, aVar.m14844a(), new AbstractC18714l() { // from class: jaygoo.library.m3u8downloader.e.1

                    /* renamed from: f */
                    private long f59502f;

                    /* renamed from: g */
                    private float f59503g;

                    @Override // jaygoo.library.m3u8downloader.AbstractC18714l
                    /* renamed from: a */
                    public void mo14738a(int i, int i2) {
                        C18688b.m14882a("onStartDownload: " + i + "|" + i2);
                        aVar.m14842a(1);
                        this.f59503g = (((float) i2) * 1.0f) / ((float) i);
                    }

                    @Override // jaygoo.library.m3u8downloader.AbstractC18714l
                    /* renamed from: a */
                    public void mo14736a(long j3, long j4, int i, int i2) {
                        C18688b.m14882a("onDownloading: " + j3 + "|" + j4 + "|" + i + "|" + i2);
                        this.f59503g = (((float) i2) * 1.0f) / ((float) i);
                        if (jVar != null) {
                            M3U8 m3u8 = new M3U8();
                            m3u8.setFileSize(j);
                            aVar.m14839a(m3u8);
                            jVar.mo14746a(aVar, j4, i, i2);
                        }
                    }

                    @Override // jaygoo.library.m3u8downloader.AbstractC18714l
                    /* renamed from: a */
                    public void mo14734a(M3U8 m3u8) {
                        C18702e.this.f59494c.m14799b(str);
                        aVar.m14839a(m3u8);
                        aVar.m14842a(2);
                        AbstractC18712j jVar2 = jVar;
                        if (jVar2 != null) {
                            jVar2.mo14747a(aVar);
                        }
                        C18688b.m14882a("m3u8 Downloader onSuccess: " + m3u8);
                    }

                    @Override // jaygoo.library.m3u8downloader.AbstractC18714l
                    /* renamed from: a */
                    public void mo14737a(long j3) {
                        if (j3 - this.f59502f > 0) {
                            aVar.m14843a(this.f59503g);
                            aVar.m14841a(j3 - this.f59502f);
                            AbstractC18712j jVar2 = jVar;
                            if (jVar2 != null) {
                                jVar2.mo14742d(aVar);
                            }
                            this.f59502f = j3;
                        }
                    }

                    @Override // jaygoo.library.m3u8downloader.AbstractC18714l, jaygoo.library.m3u8downloader.AbstractC18681a
                    /* renamed from: a */
                    public void mo14739a() {
                        aVar.m14842a(1);
                        AbstractC18712j jVar2 = jVar;
                        if (jVar2 != null) {
                            jVar2.mo14741e(aVar);
                        }
                        C18688b.m14882a("onDownloadPrepare: " + aVar.m14833e());
                    }

                    @Override // jaygoo.library.m3u8downloader.AbstractC18714l, jaygoo.library.m3u8downloader.AbstractC18681a
                    /* renamed from: a */
                    public void mo14735a(Throwable th) {
                        C18688b.m14881b("onError2222: " + th.getMessage());
                        if (th.getMessage() != null && th.getMessage().contains("ENOSPC")) {
                            aVar.m14842a(6);
                        } else if (th.getMessage() != null && th.getMessage().contains("ThreadPoolExecutor")) {
                            aVar.m14842a(4);
                            AbstractC18712j jVar2 = jVar;
                            if (jVar2 != null) {
                                jVar2.mo14743c(aVar);
                                return;
                            }
                        } else if (th.getMessage() == null || !th.getMessage().contains("No such file or directory")) {
                            aVar.m14842a(4);
                        } else {
                            aVar.m14842a(4);
                            AbstractC18712j jVar3 = jVar;
                            if (jVar3 != null) {
                                jVar3.mo14743c(aVar);
                                return;
                            }
                        }
                        AbstractC18712j jVar4 = jVar;
                        if (jVar4 != null) {
                            jVar4.mo14745a(aVar, th);
                        }
                    }
                });
            } catch (Exception e) {
                C18688b.m14881b("startDownloadTask Error:" + e.getMessage());
            }
        }
    }

    /* renamed from: g */
    public void m14773g(String str) {
        m14781b(str);
    }

    /* renamed from: b */
    public void m14780b(List<String> list) {
        m14787a(list);
    }

    /* renamed from: a */
    public void m14788a(final String str, @AbstractC0209ag final AbstractC18711i iVar) {
        m14781b(str);
        if (iVar != null) {
            iVar.mo14739a();
        }
        new Thread(new Runnable() { // from class: jaygoo.library.m3u8downloader.e.2
            @Override // java.lang.Runnable
            public void run() {
                boolean a = C18690d.m14876a(new File(C18690d.m14865b(str)));
                AbstractC18711i iVar2 = iVar;
                if (iVar2 == null) {
                    return;
                }
                if (a) {
                    iVar2.m14749b();
                } else {
                    iVar2.m14748c();
                }
            }
        }).start();
    }

    /* renamed from: a */
    public void m14786a(final List<String> list, @AbstractC0209ag final AbstractC18711i iVar) {
        m14787a(list);
        if (iVar != null) {
            iVar.mo14739a();
        }
        new Thread(new Runnable() { // from class: jaygoo.library.m3u8downloader.e.3
            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                loop0: while (true) {
                    z = true;
                    for (String str : list) {
                        if (!z || !C18690d.m14876a(new File(C18690d.m14865b(str)))) {
                            z = false;
                        }
                    }
                }
                AbstractC18711i iVar2 = iVar;
                if (iVar2 == null) {
                    return;
                }
                if (z) {
                    iVar2.m14749b();
                } else {
                    iVar2.m14748c();
                }
            }
        }).start();
    }
}
