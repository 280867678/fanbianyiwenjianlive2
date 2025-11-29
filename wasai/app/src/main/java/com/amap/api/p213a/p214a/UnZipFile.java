package com.amap.api.p213a.p214a;

import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* renamed from: com.amap.api.a.a.be */
/* loaded from: classes.dex */
public class UnZipFile {

    /* renamed from: a */
    private C1999b f8736a;

    /* compiled from: UnZipFile.java */
    /* renamed from: com.amap.api.a.a.be$a */
    /* loaded from: classes.dex */
    public static class C1998a {

        /* renamed from: a */
        public boolean f8738a = false;
    }

    /* compiled from: UnZipFile.java */
    /* renamed from: com.amap.api.a.a.be$c */
    /* loaded from: classes.dex */
    public interface AbstractC2000c {
        /* renamed from: a */
        void mo15980a();

        /* renamed from: a */
        void mo15979a(long j);
    }

    public UnZipFile(IUnzipItem baVar, IUnZipListener azVar) {
        this.f8736a = new C1999b(baVar, azVar);
    }

    /* renamed from: a */
    public void m15995a() {
        C1999b bVar = this.f8736a;
        if (bVar != null) {
            bVar.m15981f();
        }
    }

    /* renamed from: b */
    public void m15988b() {
        C1999b bVar = this.f8736a;
        if (bVar != null) {
            m15994a(bVar);
        }
    }

    /* renamed from: a */
    private static void m15994a(C1999b bVar) {
        if (bVar != null) {
            final IUnZipListener d = bVar.m15983d();
            if (d != null) {
                d.mo16020q();
            }
            String a = bVar.m15987a();
            String b = bVar.m15985b();
            if (!TextUtils.isEmpty(a) && !TextUtils.isEmpty(b)) {
                File file = new File(a);
                if (file.exists()) {
                    File file2 = new File(b);
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    AbstractC2000c cVar = new AbstractC2000c() { // from class: com.amap.api.a.a.be.1
                        @Override // com.amap.api.p213a.p214a.UnZipFile.AbstractC2000c
                        /* renamed from: a */
                        public void mo15979a(long j) {
                            try {
                                if (IUnZipListener.this != null) {
                                    IUnZipListener.this.mo16022a(j);
                                }
                            } catch (Exception unused) {
                            }
                        }

                        @Override // com.amap.api.p213a.p214a.UnZipFile.AbstractC2000c
                        /* renamed from: a */
                        public void mo15980a() {
                            IUnZipListener azVar = IUnZipListener.this;
                            if (azVar != null) {
                                azVar.mo16019r();
                            }
                        }
                    };
                    try {
                        if (bVar.m15982e().f8738a && d != null) {
                            d.mo16018s();
                        }
                        m15992a(file, file2, cVar, bVar);
                        if (bVar.m15982e().f8738a) {
                            if (d != null) {
                                d.mo16018s();
                            }
                        } else if (d != null) {
                            d.mo16021b(bVar.m15984c());
                        }
                    } catch (Throwable unused) {
                        if (bVar.m15982e().f8738a) {
                            if (d != null) {
                                d.mo16018s();
                            }
                        } else if (d != null) {
                            d.mo16019r();
                        }
                    }
                } else if (bVar.m15982e().f8738a) {
                    if (d != null) {
                        d.mo16018s();
                    }
                } else if (d != null) {
                    d.mo16019r();
                }
            } else if (bVar.m15982e().f8738a) {
                if (d != null) {
                    d.mo16018s();
                }
            } else if (d != null) {
                d.mo16019r();
            }
        }
    }

    /* renamed from: a */
    private static void m15992a(File file, File file2, AbstractC2000c cVar, C1999b bVar) throws Exception {
        StringBuffer stringBuffer = new StringBuffer();
        C1998a e = bVar.m15982e();
        long j = 0;
        if (cVar != null) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                CheckedInputStream checkedInputStream = new CheckedInputStream(fileInputStream, new CRC32());
                ZipInputStream zipInputStream = new ZipInputStream(checkedInputStream);
                while (true) {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry != null) {
                        if (e != null && e.f8738a) {
                            zipInputStream.closeEntry();
                            zipInputStream.close();
                            checkedInputStream.close();
                            fileInputStream.close();
                            break;
                        }
                        if (!nextEntry.isDirectory()) {
                            if (!m15989a(nextEntry.getName())) {
                                cVar.mo15980a();
                                break;
                            } else {
                                stringBuffer.append(nextEntry.getName());
                                stringBuffer.append(";");
                            }
                        }
                        j += nextEntry.getSize();
                        zipInputStream.closeEntry();
                    } else {
                        break;
                    }
                }
                bVar.m15986a(stringBuffer.toString());
                zipInputStream.close();
                checkedInputStream.close();
                fileInputStream.close();
                j = j;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else {
            j = 0;
        }
        FileInputStream fileInputStream2 = new FileInputStream(file);
        CheckedInputStream checkedInputStream2 = new CheckedInputStream(fileInputStream2, new CRC32());
        ZipInputStream zipInputStream2 = new ZipInputStream(checkedInputStream2);
        m15990a(file2, zipInputStream2, j, cVar, e);
        zipInputStream2.close();
        checkedInputStream2.close();
        fileInputStream2.close();
    }

    /* renamed from: a */
    private static void m15990a(File file, ZipInputStream zipInputStream, long j, AbstractC2000c cVar, C1998a aVar) throws Exception {
        int i = 0;
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                return;
            }
            if (aVar == null || !aVar.f8738a) {
                String str = file.getPath() + File.separator + nextEntry.getName();
                if (m15989a(nextEntry.getName())) {
                    File file2 = new File(str);
                    m15993a(file2);
                    if (nextEntry.isDirectory()) {
                        file2.mkdirs();
                    } else {
                        i += m15991a(file2, zipInputStream, i, j, cVar, aVar);
                    }
                    zipInputStream.closeEntry();
                } else if (cVar != null) {
                    cVar.mo15980a();
                    return;
                } else {
                    return;
                }
            } else {
                zipInputStream.closeEntry();
                return;
            }
        }
    }

    /* renamed from: a */
    private static boolean m15989a(String str) {
        return !str.contains("..") && !str.contains("/") && !str.contains("\\") && !str.contains("%");
    }

    /* renamed from: a */
    private static int m15991a(File file, ZipInputStream zipInputStream, long j, long j2, AbstractC2000c cVar, C1998a aVar) throws Exception {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
        byte[] bArr = new byte[1024];
        int i = 0;
        while (true) {
            int read = zipInputStream.read(bArr, 0, 1024);
            if (read == -1) {
                bufferedOutputStream.close();
                return i;
            } else if (aVar == null || !aVar.f8738a) {
                bufferedOutputStream.write(bArr, 0, read);
                i += read;
                if (j2 > 0 && cVar != null) {
                    long j3 = ((i + j) * 100) / j2;
                    if (aVar == null || !aVar.f8738a) {
                        cVar.mo15979a(j3);
                    }
                }
            } else {
                bufferedOutputStream.close();
                return i;
            }
        }
    }

    /* renamed from: a */
    private static void m15993a(File file) {
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            m15993a(parentFile);
            parentFile.mkdir();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UnZipFile.java */
    /* renamed from: com.amap.api.a.a.be$b */
    /* loaded from: classes.dex */
    public static class C1999b {

        /* renamed from: a */
        private String f8739a;

        /* renamed from: b */
        private String f8740b;

        /* renamed from: c */
        private IUnZipListener f8741c;

        /* renamed from: d */
        private C1998a f8742d = new C1998a();

        /* renamed from: e */
        private String f8743e;

        public C1999b(IUnzipItem baVar, IUnZipListener azVar) {
            this.f8741c = null;
            this.f8739a = baVar.mo16015B();
            this.f8740b = baVar.mo16014C();
            this.f8741c = azVar;
        }

        /* renamed from: a */
        public void m15986a(String str) {
            if (str.length() > 1) {
                this.f8743e = str;
            }
        }

        /* renamed from: a */
        public String m15987a() {
            return this.f8739a;
        }

        /* renamed from: b */
        public String m15985b() {
            return this.f8740b;
        }

        /* renamed from: c */
        public String m15984c() {
            return this.f8743e;
        }

        /* renamed from: d */
        public IUnZipListener m15983d() {
            return this.f8741c;
        }

        /* renamed from: e */
        public C1998a m15982e() {
            return this.f8742d;
        }

        /* renamed from: f */
        public void m15981f() {
            this.f8742d.f8738a = true;
        }
    }
}
