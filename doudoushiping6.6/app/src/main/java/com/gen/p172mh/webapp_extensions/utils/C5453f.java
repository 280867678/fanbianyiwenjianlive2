package com.gen.p172mh.webapp_extensions.utils;

import android.os.Handler;
import android.support.p019v4.media.session.PlaybackStateCompat;
import com.gen.p172mh.webapps.listener.IErrorInfo;
import com.gen.p172mh.webapps.modules.C5751a;
import com.gen.p172mh.webapps.modules.LoadErrorInfo;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.Request;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import org.fourthline.cling.model.types.BytesRange;

/* renamed from: com.gen.mh.webapp_extensions.utils.f */
/* loaded from: classes4.dex */
public class C5453f {

    /* renamed from: a */
    URL f15881a;

    /* renamed from: b */
    AbstractC5458b f15882b;

    /* renamed from: e */
    long f15885e;

    /* renamed from: f */
    long f15886f;

    /* renamed from: g */
    String f15887g;

    /* renamed from: c */
    final long f15883c = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;

    /* renamed from: d */
    int f15884d = 0;

    /* renamed from: h */
    ArrayList<C5457a> f15888h = new ArrayList<>();

    /* renamed from: i */
    ArrayList<C5457a> f15889i = new ArrayList<>();

    /* renamed from: j */
    Handler f15890j = new Handler();

    /* renamed from: k */
    final long f15891k = 34816;

    /* renamed from: l */
    int f15892l = 0;

    /* renamed from: m */
    boolean f15893m = false;

    /* renamed from: n */
    boolean f15894n = false;

    /* renamed from: o */
    Runnable f15895o = new Runnable() { // from class: com.gen.mh.webapp_extensions.utils.f.3
        @Override // java.lang.Runnable
        public void run() {
            if (!C5453f.this.f15893m) {
                if (C5453f.this.f15894n && C5453f.this.f15882b != null) {
                    long j = C5453f.this.f15886f;
                    synchronized (C5453f.this) {
                        int size = C5453f.this.f15888h.size();
                        for (int i = 0; i < size; i++) {
                            j += C5453f.this.f15888h.get(i).m52088b();
                        }
                    }
                    C5453f.this.f15882b.mo52086a(j, C5453f.this.f15885e);
                }
                C5453f.this.f15890j.postDelayed(C5453f.this.f15895o, 200L);
            }
        }
    };

    /* renamed from: com.gen.mh.webapp_extensions.utils.f$b */
    /* loaded from: classes4.dex */
    public interface AbstractC5458b {
        /* renamed from: a */
        void mo52086a(long j, long j2);

        /* renamed from: a */
        void mo52085a(C5453f fVar);

        /* renamed from: a */
        void mo52084a(IErrorInfo iErrorInfo);
    }

    public void setOnRequestListener(AbstractC5458b bVar) {
        this.f15882b = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.utils.f$a */
    /* loaded from: classes4.dex */
    public class C5457a extends Request {

        /* renamed from: b */
        private long f15902b;

        /* renamed from: c */
        private long f15903c;

        C5457a() {
        }

        /* renamed from: a */
        public void m52089a(long j) {
            this.f15902b = j;
        }

        /* renamed from: a */
        public long m52090a() {
            return this.f15902b;
        }

        /* renamed from: b */
        public void m52087b(long j) {
            this.f15903c = j;
        }

        /* renamed from: b */
        public long m52088b() {
            return this.f15903c;
        }
    }

    public C5453f(URL url, String str) {
        this.f15881a = url;
        this.f15887g = str;
    }

    /* renamed from: a */
    public void m52096a() {
        Request request = new Request();
        request.setUrl(this.f15881a);
        request.setMethod("HEAD");
        request.setRequestHeaders("Range", "bytes=0-");
        request.setRequestListener(new Request.RequestListener() { // from class: com.gen.mh.webapp_extensions.utils.f.1
            @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
            public void onComplete(int i, byte[] bArr) {
            }

            @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
            public void onProgress(long j, long j2) {
            }

            @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
            public boolean onReceiveResponse(Request.Response response) {
                try {
                    long parseLong = Long.parseLong(response.headers.get("Content-Length").get(0));
                    if (parseLong > 0) {
                        C5453f.this.f15885e = parseLong;
                        C5453f.this.f15884d = (int) (parseLong / PlaybackStateCompat.ACTION_SET_REPEAT_MODE);
                        if (parseLong % PlaybackStateCompat.ACTION_SET_REPEAT_MODE > 0) {
                            C5453f.this.f15884d++;
                        }
                        if (C5453f.this.f15884d != 0) {
                            C5453f.this.m52095b();
                        } else if (C5453f.this.f15882b != null) {
                            C5453f.this.f15882b.mo52084a(LoadErrorInfo.FILE_INFO_FAIL);
                        }
                    } else if (C5453f.this.f15882b != null) {
                        C5453f.this.f15882b.mo52084a(LoadErrorInfo.FILE_INFO_FAIL);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (C5453f.this.f15882b != null) {
                        C5453f.this.f15882b.mo52084a(LoadErrorInfo.FILE_INFO_FAIL);
                    }
                }
                return false;
            }

            @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
            public void onFail(int i, String str) {
                if (C5453f.this.f15882b != null && i != 101 && i != 102) {
                    C5453f.this.f15882b.mo52084a(C5751a.m51518a(i, str));
                }
            }
        });
        request.start();
    }

    /* renamed from: b */
    void m52095b() {
        File file = new File(this.f15887g);
        if (!file.exists()) {
            file.mkdirs();
        } else if (!file.isDirectory()) {
            file.delete();
            file.mkdirs();
        }
        this.f15886f = 0L;
        Logger.m51440i("downLoadZip", "zipUrl = " + this.f15881a);
        for (int i = 0; i < this.f15884d; i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f15887g);
            sb.append("/");
            long j = i;
            sb.append(34816 + j);
            final String sb2 = sb.toString();
            File file2 = new File(sb2);
            if (file2.exists()) {
                this.f15886f += file2.length();
            } else {
                final C5457a aVar = new C5457a();
                aVar.setUrl(this.f15881a);
                aVar.setMethod("GET");
                long j2 = j * PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                long min = Math.min((i + 1) * PlaybackStateCompat.ACTION_SET_REPEAT_MODE, this.f15885e) - 1;
                Logger.m51440i("downLoadZip", "file = " + file2.getAbsoluteFile() + "  block = " + i + "/" + this.f15884d + " start = " + j2 + "  end =" + min);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(BytesRange.PREFIX);
                sb3.append(j2);
                sb3.append(C16737c.f52603s);
                sb3.append(min);
                aVar.setRequestHeaders("Range", sb3.toString());
                aVar.m52089a((min - j2) + 1);
                aVar.setRequestListener(new Request.RequestListener() { // from class: com.gen.mh.webapp_extensions.utils.f.2
                    @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                    public boolean onReceiveResponse(Request.Response response) {
                        return true;
                    }

                    @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                    public void onFail(int i2, String str) {
                        boolean z;
                        synchronized (C5453f.this) {
                            C5453f.this.f15888h.remove(aVar);
                            z = true;
                            C5453f.this.f15892l++;
                            if (C5453f.this.f15892l <= 5) {
                                C5457a aVar2 = new C5457a();
                                aVar2.setUrl(aVar.getUrl());
                                aVar2.setMethod(aVar.getMethod());
                                aVar2.setRequestHeaders("Range", aVar.getRequestHeader("Range"));
                                aVar2.m52089a(aVar.m52090a());
                                aVar2.setRequestListener(aVar.getRequestListener());
                                C5453f.this.f15889i.add(aVar2);
                                z = false;
                            } else {
                                C5453f.this.f15889i.clear();
                                Iterator<C5457a> it2 = C5453f.this.f15888h.iterator();
                                while (it2.hasNext()) {
                                    it2.next().cancel();
                                }
                                C5453f.this.f15888h.clear();
                            }
                        }
                        if (z) {
                            Logger.m51441i("request failed code:" + i2 + " msg:" + str);
                            C5453f.this.m52093d();
                            return;
                        }
                        C5453f.this.m52094c();
                    }

                    @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                    public void onComplete(int i2, byte[] bArr) {
                        if (bArr.length == aVar.m52090a()) {
                            synchronized (C5453f.this) {
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(sb2);
                                    fileOutputStream.write(bArr);
                                    fileOutputStream.close();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                C5453f.this.f15888h.remove(aVar);
                                C5453f.this.f15886f += bArr.length;
                            }
                            C5453f.this.m52094c();
                            return;
                        }
                        onFail(500, "长度不对");
                    }

                    @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                    public void onProgress(long j3, long j4) {
                        aVar.m52087b(j3);
                        C5453f.this.f15894n = true;
                    }
                });
                this.f15889i.add(aVar);
            }
        }
        m52094c();
        this.f15890j.postDelayed(this.f15895o, 200L);
    }

    /* renamed from: c */
    void m52094c() {
        AbstractC5458b bVar;
        synchronized (this) {
            if (!this.f15893m) {
                if (this.f15889i.size() != 0) {
                    while (this.f15888h.size() < 5 && this.f15889i.size() > 0) {
                        C5457a aVar = this.f15889i.get(0);
                        this.f15889i.remove(0);
                        this.f15888h.add(aVar);
                        aVar.start();
                    }
                } else if (this.f15888h.size() == 0) {
                    this.f15893m = true;
                }
                if (this.f15893m && (bVar = this.f15882b) != null) {
                    bVar.mo52085a(this);
                }
            }
        }
    }

    /* renamed from: d */
    void m52093d() {
        synchronized (this) {
            if (!this.f15893m) {
                this.f15893m = true;
                AbstractC5458b bVar = this.f15882b;
                if (bVar != null) {
                    bVar.mo52084a(LoadErrorInfo.DOWNLOAD_ZIP_FAIL);
                }
            }
        }
    }

    /* renamed from: e */
    public byte[] m52092e() {
        if (!this.f15893m) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i = 0; i < this.f15884d; i++) {
            try {
                FileInputStream fileInputStream = new FileInputStream(this.f15887g + "/" + (i + 34816));
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read > 0) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                }
                fileInputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return byteArray;
    }

    /* renamed from: f */
    public void m52091f() {
        synchronized (this) {
            if (!this.f15893m) {
                this.f15893m = true;
                Iterator<C5457a> it2 = this.f15888h.iterator();
                while (it2.hasNext()) {
                    it2.next().cancel();
                }
                this.f15888h.clear();
                this.f15889i.clear();
            }
        }
    }
}
