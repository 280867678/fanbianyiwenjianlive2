package d.e.b.j.f;

import android.text.TextUtils;
import com.duoduo.data.model.Video;
import d.e.b.j.d.d;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.URI;

/* compiled from: HttpGetProxy.java */
/* loaded from: classes.dex */
public class c {
    public static final String TAG = "Video_HttpGetProxy";

    /* renamed from: b  reason: collision with root package name */
    private String f8163b;

    /* renamed from: c  reason: collision with root package name */
    private int f8164c;

    /* renamed from: d  reason: collision with root package name */
    private String f8165d;

    /* renamed from: e  reason: collision with root package name */
    private ServerSocket f8166e;

    /* renamed from: f  reason: collision with root package name */
    private SocketAddress f8167f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f8168g;

    /* renamed from: i  reason: collision with root package name */
    private d f8170i;

    /* renamed from: j  reason: collision with root package name */
    private Video f8171j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f8172k;

    /* renamed from: a  reason: collision with root package name */
    private int f8162a = -1;

    /* renamed from: h  reason: collision with root package name */
    private b f8169h = null;

    /* compiled from: HttpGetProxy.java */
    /* loaded from: classes.dex */
    class a extends Thread {
        a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            c.this.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HttpGetProxy.java */
    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        private Socket f8174a;

        /* renamed from: b  reason: collision with root package name */
        private Socket f8175b = null;

        b(Socket socket) {
            this.f8174a = socket;
        }

        void a() {
            try {
                if (this.f8174a != null) {
                    this.f8174a.close();
                    this.f8174a = null;
                }
                if (this.f8175b != null) {
                    this.f8175b.close();
                    this.f8175b = null;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:101:0x04dd  */
        /* JADX WARN: Type inference failed for: r11v1 */
        /* JADX WARN: Type inference failed for: r11v16 */
        /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r11v8 */
        /* JADX WARN: Type inference failed for: r5v13 */
        /* JADX WARN: Type inference failed for: r5v4, types: [d.e.b.j.f.a$a] */
        /* JADX WARN: Type inference failed for: r5v5 */
        /* JADX WARN: Type inference failed for: r5v6 */
        /* JADX WARN: Type inference failed for: r5v8 */
        /* JADX WARN: Type inference failed for: r5v9 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void b() {
            /*
                Method dump skipped, instructions count: 1256
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: d.e.b.j.f.c.b.b():void");
        }
    }

    public c(d dVar) {
        this.f8166e = null;
        try {
            this.f8170i = dVar;
            this.f8165d = d.e.b.j.f.a.LOCAL_IP_ADDRESS;
            this.f8166e = new ServerSocket(0, 1, InetAddress.getByName(this.f8165d));
            this.f8164c = this.f8166e.getLocalPort();
            new a().start();
            this.f8168g = true;
        } catch (Exception unused) {
            this.f8168g = false;
        }
    }

    private boolean c() {
        return this.f8168g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File d() {
        d dVar = this.f8170i;
        if (dVar != null) {
            return dVar.c(this.f8171j);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        d dVar = this.f8170i;
        if (dVar != null) {
            return dVar.b(this.f8171j);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        d dVar = this.f8170i;
        if (dVar != null) {
            dVar.d(this.f8171j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        d dVar = this.f8170i;
        if (dVar != null) {
            dVar.a(this.f8171j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        while (this.f8166e != null) {
            try {
                com.duoduo.util.v0.a.b(TAG, "......accept...........");
                Socket accept = this.f8166e.accept();
                com.duoduo.util.v0.a.b(TAG, "......after accept...........");
                if (this.f8169h != null) {
                    com.duoduo.util.v0.a.b(TAG, "......close Sockets...........");
                    this.f8169h.a();
                }
                com.duoduo.util.v0.a.b(TAG, "......started...........");
                this.f8169h = new b(accept);
                this.f8169h.b();
            } catch (IOException unused) {
                b bVar = this.f8169h;
                if (bVar != null) {
                    bVar.a();
                    this.f8169h = null;
                }
                com.duoduo.util.v0.a.c(TAG, "......return...........");
                return;
            } catch (Throwable unused2) {
                b bVar2 = this.f8169h;
                if (bVar2 != null) {
                    bVar2.a();
                    this.f8169h = null;
                    return;
                }
                return;
            }
        }
        b bVar3 = this.f8169h;
        if (bVar3 != null) {
            bVar3.a();
            this.f8169h = null;
        }
        com.duoduo.util.v0.a.c(TAG, "......break...........");
    }

    public synchronized void b() {
        this.f8168g = false;
        this.f8170i = null;
        if (this.f8169h != null) {
            this.f8169h.a();
            this.f8169h = null;
        }
        if (this.f8166e != null) {
            try {
                this.f8166e.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            this.f8166e = null;
        }
    }

    public String a(String str) {
        URI uri;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (!c()) {
            return str;
        }
        try {
            uri = URI.create(str);
        } catch (Exception unused) {
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        this.f8163b = uri.getHost();
        if (TextUtils.isEmpty(this.f8163b)) {
            return null;
        }
        if (uri.getPort() != -1) {
            this.f8167f = new InetSocketAddress(this.f8163b, uri.getPort());
            this.f8162a = uri.getPort();
            return str.replace(this.f8163b + ":" + uri.getPort(), this.f8165d + ":" + this.f8164c);
        }
        this.f8167f = new InetSocketAddress(this.f8163b, 80);
        this.f8162a = -1;
        return str.replace(this.f8163b, this.f8165d + ":" + this.f8164c);
    }

    public void a(Video video, boolean z) {
        this.f8171j = video;
        this.f8172k = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte[] bArr, int i2, long j2) {
        d dVar = this.f8170i;
        if (dVar != null) {
            dVar.a(this.f8171j, bArr, i2, j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, long j2) {
        d dVar = this.f8170i;
        if (dVar != null) {
            dVar.a(this.f8171j, i2, j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte[] bArr, long j2, long j3) {
        d dVar = this.f8170i;
        if (dVar != null) {
            dVar.a(this.f8171j, bArr, j2, j3);
        }
    }

    public void a() {
        if (this.f8169h != null) {
            com.duoduo.util.v0.a.a(TAG, "closeProxySockets");
            this.f8169h.a();
        }
    }
}
