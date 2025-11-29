package com.gen.mh.webapp_extensions.utils;

import android.os.Handler;
import cn.jiguang.net.HttpUtils;
import com.gen.mh.webapps.utils.Request;
import com.yalantis.ucrop.view.CropImageView;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class g {
    URL a;
    e b;
    long d;
    long e;
    String f;
    int c = 0;
    ArrayList<d> g = new ArrayList<>();
    ArrayList<d> h = new ArrayList<>();
    Handler i = new Handler();
    int j = 0;
    boolean k = false;
    boolean l = false;
    Runnable m = new c();

    /* loaded from: classes.dex */
    class a implements Request.RequestListener {
        a() {
        }

        @Override // com.gen.mh.webapps.utils.Request.RequestListener
        public void onComplete(int i, byte[] bArr) {
        }

        @Override // com.gen.mh.webapps.utils.Request.RequestListener
        public void onFail(int i, String str) {
        }

        @Override // com.gen.mh.webapps.utils.Request.RequestListener
        public void onProgress(long j, long j2) {
        }

        @Override // com.gen.mh.webapps.utils.Request.RequestListener
        public boolean onReceiveResponse(Request.Response response) {
            long parseLong;
            e eVar;
            try {
                parseLong = Long.parseLong(response.headers.get("Content-Length").get(0));
            } catch (Exception e) {
                e.printStackTrace();
                e eVar2 = g.this.b;
                if (eVar2 != null) {
                    eVar2.a("不能获取文件信息");
                }
            }
            if (parseLong > 0) {
                g.this.d = parseLong;
                g.this.c = (int) (parseLong / 262144);
                if (parseLong % 262144 > 0) {
                    g.this.c++;
                }
                if (g.this.c != 0) {
                    g.this.b();
                } else if (g.this.b != null) {
                    eVar = g.this.b;
                }
                return false;
            }
            if (g.this.b != null) {
                eVar = g.this.b;
            }
            return false;
            eVar.a("不能获取文件信息");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Request.RequestListener {
        final /* synthetic */ d a;
        final /* synthetic */ String b;

        b(d dVar, String str) {
            this.a = dVar;
            this.b = str;
        }

        @Override // com.gen.mh.webapps.utils.Request.RequestListener
        public void onComplete(int i, byte[] bArr) {
            if (bArr.length == this.a.a()) {
                synchronized (g.this) {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(this.b);
                        fileOutputStream.write(bArr);
                        fileOutputStream.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    g.this.g.remove(this.a);
                    g.this.e += bArr.length;
                }
                g.this.c();
                return;
            }
            onFail(CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION, "长度不对");
        }

        @Override // com.gen.mh.webapps.utils.Request.RequestListener
        public void onFail(int i, String str) {
            boolean z;
            synchronized (g.this) {
                g.this.g.remove(this.a);
                z = true;
                g.this.j++;
                if (g.this.j <= 5) {
                    d dVar = new d(g.this);
                    dVar.setUrl(this.a.getUrl());
                    dVar.setMethod(this.a.getMethod());
                    dVar.setRequestHeaders("Range", this.a.getRequestHeader("Range"));
                    dVar.a(this.a.a());
                    dVar.setRequestListener(this.a.getRequestListener());
                    g.this.h.add(dVar);
                    z = false;
                } else {
                    g.this.h.clear();
                    Iterator<d> it2 = g.this.g.iterator();
                    while (it2.hasNext()) {
                        it2.next().cancel();
                    }
                    g.this.g.clear();
                }
            }
            g gVar = g.this;
            if (z) {
                gVar.d();
            } else {
                gVar.c();
            }
        }

        @Override // com.gen.mh.webapps.utils.Request.RequestListener
        public void onProgress(long j, long j2) {
            this.a.b(j);
            g.this.l = true;
        }

        @Override // com.gen.mh.webapps.utils.Request.RequestListener
        public boolean onReceiveResponse(Request.Response response) {
            return true;
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = g.this;
            if (!gVar.k) {
                if (gVar.l && gVar.b != null) {
                    long j = gVar.e;
                    synchronized (gVar) {
                        int size = g.this.g.size();
                        for (int i = 0; i < size; i++) {
                            j += g.this.g.get(i).b();
                        }
                    }
                    g gVar2 = g.this;
                    gVar2.b.a(j, gVar2.d);
                }
                g gVar3 = g.this;
                gVar3.i.postDelayed(gVar3.m, 200L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends Request {
        private long a;
        private long b;

        d(g gVar) {
        }

        public long a() {
            return this.a;
        }

        public void a(long j) {
            this.a = j;
        }

        public long b() {
            return this.b;
        }

        public void b(long j) {
            this.b = j;
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        void a(long j, long j2);

        void a(g gVar);

        void a(String str);
    }

    public g(URL url, String str) {
        this.a = url;
        this.f = str;
    }

    public void a() {
        Request request = new Request();
        request.setUrl(this.a);
        request.setMethod("HEAD");
        request.setRequestHeaders("Range", "bytes=0-");
        request.setRequestListener(new a());
        request.start();
    }

    public void a(e eVar) {
        this.b = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void b() {
        int i;
        File file = new File(this.f);
        if (file.exists()) {
            if (!file.isDirectory()) {
                file.delete();
            }
            this.e = 0L;
            for (i = 0; i < this.c; i++) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.f);
                sb.append(HttpUtils.PATHS_SEPARATOR);
                long j = i;
                sb.append(34816 + j);
                String sb2 = sb.toString();
                File file2 = new File(sb2);
                if (file2.exists()) {
                    this.e += file2.length();
                } else {
                    d dVar = new d(this);
                    dVar.setUrl(this.a);
                    dVar.setMethod("GET");
                    long j2 = j * 262144;
                    long min = Math.min((i + 1) * 262144, this.d) - 1;
                    dVar.setRequestHeaders("Range", "bytes=" + j2 + "-" + min);
                    dVar.a((min - j2) + 1);
                    dVar.setRequestListener(new b(dVar, sb2));
                    this.h.add(dVar);
                }
            }
            c();
            this.i.postDelayed(this.m, 200L);
        }
        file.mkdirs();
        this.e = 0L;
        while (i < this.c) {
        }
        c();
        this.i.postDelayed(this.m, 200L);
    }

    void c() {
        e eVar;
        synchronized (this) {
            if (!this.k) {
                if (this.h.size() != 0) {
                    while (this.g.size() < 5 && this.h.size() > 0) {
                        d dVar = this.h.get(0);
                        this.h.remove(0);
                        this.g.add(dVar);
                        dVar.start();
                    }
                } else if (this.g.size() == 0) {
                    this.k = true;
                }
                if (this.k && (eVar = this.b) != null) {
                    eVar.a(this);
                }
            }
        }
    }

    void d() {
        synchronized (this) {
            if (!this.k) {
                this.k = true;
                e eVar = this.b;
                if (eVar != null) {
                    eVar.a("下载失败");
                }
            }
        }
    }

    public byte[] e() {
        if (!this.k) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i = 0; i < this.c; i++) {
            try {
                FileInputStream fileInputStream = new FileInputStream(this.f + HttpUtils.PATHS_SEPARATOR + (i + 34816));
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read > 0) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                }
                fileInputStream.close();
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return byteArray;
    }

    public void f() {
        synchronized (this) {
            if (!this.k) {
                this.k = true;
                Iterator<d> it2 = this.g.iterator();
                while (it2.hasNext()) {
                    it2.next().cancel();
                }
                this.g.clear();
                this.h.clear();
            }
        }
    }
}
