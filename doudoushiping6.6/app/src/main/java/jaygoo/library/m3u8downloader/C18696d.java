package jaygoo.library.m3u8downloader;

import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.tencent.ijk.media.player.IjkMediaMeta;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import jaygoo.library.m3u8downloader.bean.C18694c;
import jaygoo.library.m3u8downloader.bean.M3U8;
import jaygoo.library.m3u8downloader.bean.M3U8Key;
import jaygoo.library.m3u8downloader.p476b.C18688b;
import jaygoo.library.m3u8downloader.p476b.C18690d;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: jaygoo.library.m3u8downloader.d */
/* loaded from: classes.dex */
public class C18696d {

    /* renamed from: a */
    private static final int f59459a = 1001;

    /* renamed from: b */
    private static final int f59460b = 1002;

    /* renamed from: c */
    private static final int f59461c = 1003;

    /* renamed from: d */
    private static final int f59462d = 1004;

    /* renamed from: g */
    private int f59465g;

    /* renamed from: h */
    private int f59466h;

    /* renamed from: i */
    private int f59467i;

    /* renamed from: e */
    private String f59463e = null;

    /* renamed from: f */
    private final String f59464f = "local.m3u8";

    /* renamed from: j */
    private Map<String, AbstractC18714l> f59468j = new HashMap();

    /* renamed from: k */
    private Map<String, ExecutorService> f59469k = new HashMap();

    /* renamed from: l */
    private Map<String, Boolean> f59470l = new HashMap();

    /* renamed from: m */
    private Map<String, C18715m> f59471m = new HashMap();

    public C18696d() {
        this.f59465g = 2;
        this.f59466h = 1800000;
        this.f59467i = 10000;
        this.f59467i = C18707f.m14765c();
        this.f59466h = C18707f.m14763d();
        this.f59465g = C18707f.m14767b();
    }

    /* renamed from: a */
    public void m14805a(String str, String str2, long j, String str3, AbstractC18714l lVar) {
        this.f59468j.put(str2, lVar);
        this.f59471m.put(str2, new C18715m(new Handler.Callback() { // from class: jaygoo.library.m3u8downloader.d.1
            @Override // android.os.Handler.Callback
            public synchronized boolean handleMessage(Message message) {
                M3U8 m3u8 = (M3U8) message.getData().getSerializable(IjkMediaMeta.IJKM_KEY_M3U8);
                String string = message.getData().getString("url");
                long j2 = message.getData().getLong("itemFileSize");
                AbstractC18714l lVar2 = (AbstractC18714l) C18696d.this.f59468j.get(string);
                switch (message.what) {
                    case 1001:
                        lVar2.mo14735a((Throwable) message.obj);
                        break;
                    case 1002:
                        lVar2.mo14736a(m3u8.getFileSize(), j2, 0, 0);
                        break;
                    case 1003:
                        lVar2.mo14734a(m3u8);
                        break;
                    case 1004:
                        lVar2.mo14738a((int) m3u8.getFileSize(), 0);
                        break;
                }
                return true;
            }
        }));
        String b = C18690d.m14865b(str);
        C18688b.m14882a("start download ,SaveDir: " + b);
        m14806a(str2, j, str3, b);
    }

    /* renamed from: a */
    public void m14807a(String str) {
        this.f59463e = str;
    }

    /* renamed from: a */
    public String m14808a() {
        return this.f59463e;
    }

    /* renamed from: a */
    private void m14806a(final String str, final long j, String str2, final String str3) {
        final AbstractC18714l lVar = this.f59468j.get(str);
        C18709h.m14755a().m14754a(str2, j, new AbstractC18713k() { // from class: jaygoo.library.m3u8downloader.d.2
            /* JADX WARN: Type inference failed for: r0v0, types: [jaygoo.library.m3u8downloader.d$2$1] */
            @Override // jaygoo.library.m3u8downloader.AbstractC18713k
            /* renamed from: a */
            public void mo14740a(final M3U8 m3u8) {
                new Thread() { // from class: jaygoo.library.m3u8downloader.d.2.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            C18696d.this.m14803a(m3u8, str, str3);
                            ExecutorService executorService = (ExecutorService) C18696d.this.f59469k.get(str);
                            if (executorService != null) {
                                executorService.shutdown();
                            }
                            while (executorService != null && !executorService.isTerminated()) {
                                Thread.sleep(100L);
                            }
                            if (((Boolean) C18696d.this.f59470l.get(str)).booleanValue()) {
                                C18696d.this.f59470l.put(str, false);
                                File a = C18690d.m14875a(new File(str3), "local.m3u8", m3u8, j);
                                m3u8.setM3u8FilePath(a.getPath());
                                m3u8.setDirFilePath(str3);
                                Message obtain = Message.obtain();
                                obtain.what = 1003;
                                Bundle bundle = new Bundle();
                                bundle.putSerializable(IjkMediaMeta.IJKM_KEY_M3U8, m3u8);
                                bundle.putLong("itemFileSize", a.length());
                                bundle.putString("url", str);
                                obtain.setData(bundle);
                                ((C18715m) C18696d.this.f59471m.get(str)).m14729a(obtain);
                            }
                        } catch (InterruptedIOException unused) {
                        } catch (IOException e) {
                            C18696d.this.m14804a(e, str, m3u8, 0);
                        } catch (Exception e2) {
                            C18696d.this.m14804a(e2, str, m3u8, 0);
                        }
                    }
                }.start();
            }

            @Override // jaygoo.library.m3u8downloader.AbstractC18713k, jaygoo.library.m3u8downloader.AbstractC18681a
            /* renamed from: a */
            public void mo14739a() {
                lVar.mo14739a();
            }

            @Override // jaygoo.library.m3u8downloader.AbstractC18713k, jaygoo.library.m3u8downloader.AbstractC18681a
            /* renamed from: a */
            public void mo14735a(Throwable th) {
                C18696d.this.m14804a(th, str, (M3U8) null, 0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14803a(final M3U8 m3u8, final String str, String str2) {
        final File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        C18688b.m14882a("executor is shutDown ! Downloading !");
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(this.f59465g);
        this.f59469k.put(str, newFixedThreadPool);
        final String basePath = m3u8.getBasePath();
        this.f59470l.put(str, true);
        final M3U8Key m3U8Key = m3u8.getM3U8Key();
        long j = 100;
        if (m3U8Key != null) {
            if ((Environment.getExternalStorageDirectory().getFreeSpace() / 1024) / 1024 < 100) {
                m14804a(new Throwable("磁盘容量不足，请清理空间再试"), str, m3u8, 0);
                return;
            }
            newFixedThreadPool.execute(new Runnable() { // from class: jaygoo.library.m3u8downloader.d.3
                /* JADX WARN: Code restructure failed: missing block: B:105:?, code lost:
                    return;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:106:?, code lost:
                    return;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:40:0x00ab, code lost:
                    if (r4 == null) goto L65;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:41:0x00ad, code lost:
                    r4.close();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:50:0x00c6, code lost:
                    if (r4 == null) goto L65;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:57:0x00db, code lost:
                    if (r4 == null) goto L65;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:64:0x00f0, code lost:
                    if (r4 == null) goto L65;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:66:0x00f5, code lost:
                    java.lang.Thread.sleep(500);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:67:0x00f9, code lost:
                    r0 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:68:0x00fa, code lost:
                    r0.printStackTrace();
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        Method dump skipped, instructions count: 273
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: jaygoo.library.m3u8downloader.C18696d.RunnableC187003.run():void");
                }
            });
        }
        for (final C18694c cVar : m3u8.getTsList()) {
            if ((Environment.getExternalStorageDirectory().getFreeSpace() / 1024) / 1024 < j) {
                m14804a(new Throwable("磁盘容量不足，请清理空间再试"), str, m3u8, 0);
                return;
            } else {
                newFixedThreadPool.execute(new Runnable() { // from class: jaygoo.library.m3u8downloader.d.4
                    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e7, code lost:
                        if (r4 == null) goto L64;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e9, code lost:
                        r4.close();
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:49:0x0103, code lost:
                        if (r4 == null) goto L64;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:56:0x0118, code lost:
                        if (r4 == null) goto L64;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:63:0x012d, code lost:
                        if (r4 == null) goto L64;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:65:0x0132, code lost:
                        java.lang.Thread.sleep(500);
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:66:0x0136, code lost:
                        r0 = move-exception;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:67:0x0137, code lost:
                        r0.printStackTrace();
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:68:0x013a, code lost:
                        r2.m14826a(r1.length());
                        r0 = ((java.lang.Boolean) r9.f59491f.f59470l.get(r5)).booleanValue();
                        r0 = r0;
                        r4 = r4;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:69:0x0155, code lost:
                        if (r0 != false) goto L70;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:70:0x0157, code lost:
                        r0 = (jaygoo.library.m3u8downloader.C18715m) r9.f59491f.f59471m.get(r5);
                        r2 = android.os.Message.obtain();
                        r2.what = 1002;
                        r3 = new android.os.Bundle();
                        r3.putSerializable(com.tencent.ijk.media.player.IjkMediaMeta.IJKM_KEY_M3U8, r6);
                        r3.putString("url", r5);
                        r4 = r1.length();
                        r3.putLong("itemFileSize", r4);
                        r2.setData(r3);
                        r0.m14729a(r2);
                        r0 = r0;
                        r4 = r4;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:79:0x01a7, code lost:
                        return;
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v15, types: [jaygoo.library.m3u8downloader.m] */
                    /* JADX WARN: Type inference failed for: r4v40 */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void run() {
                        /*
                            Method dump skipped, instructions count: 424
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: jaygoo.library.m3u8downloader.C18696d.RunnableC187014.run():void");
                    }
                });
                j = 100;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14804a(Throwable th, String str, M3U8 m3u8, int i) {
        if (!"Task running".equals(th.getMessage())) {
            m14799b(str);
        }
        if ("thread interrupted".equals(th.getMessage())) {
            Log.e("lynn", "thread interrupted");
            return;
        }
        Message obtain = Message.obtain();
        obtain.obj = th;
        obtain.what = 1001;
        Bundle bundle = new Bundle();
        bundle.putSerializable(IjkMediaMeta.IJKM_KEY_M3U8, m3u8);
        bundle.putString("url", str);
        bundle.putInt("itemFileSize", i);
        obtain.setData(bundle);
        this.f59471m.get(str).m14729a(obtain);
    }

    /* renamed from: b */
    public void m14799b(String str) {
        this.f59470l.put(str, false);
        ExecutorService executorService = this.f59469k.get(str);
        if (executorService != null) {
            executorService.shutdownNow();
        }
    }

    /* renamed from: c */
    public File m14797c(String str) {
        try {
            return new File(C18690d.m14865b(str), "local.m3u8");
        } catch (Exception e) {
            C18688b.m14881b(e.getMessage());
            return null;
        }
    }
}
