package d.e.b.j.f;

import com.duoduo.util.v0.a;
import d.e.b.j.f.a;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;

/* compiled from: HttpGetProxyUtils.java */
/* loaded from: classes.dex */
public class d {
    public static final String TAG = "HttpGetProxy";

    /* renamed from: a  reason: collision with root package name */
    private Socket f8177a;

    /* renamed from: b  reason: collision with root package name */
    private SocketAddress f8178b;

    /* renamed from: c  reason: collision with root package name */
    private String f8179c;

    /* renamed from: d  reason: collision with root package name */
    private String f8180d;

    public d(Socket socket, SocketAddress socketAddress) {
        this.f8177a = null;
        this.f8180d = null;
        this.f8177a = socket;
        this.f8178b = socketAddress;
        SocketAddress socketAddress2 = this.f8178b;
        if (socketAddress2 != null) {
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddress2;
            this.f8179c = inetSocketAddress.getHostName();
            this.f8180d = String.format("GET http://%s:%d", this.f8179c, Integer.valueOf(inetSocketAddress.getPort()));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0065, code lost:
        if (r3 != null) goto L_0x0054;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(java.lang.String r8, long r9) {
        /*
            r7 = this;
            r0 = 0
            if (r8 != 0) goto L_0x0004
            return r0
        L_0x0004:
            r1 = 1024(0x400, float:1.435E-42)
            byte[] r1 = new byte[r1]     // Catch: Exception -> 0x0069
            java.io.File r2 = new java.io.File
            r2.<init>(r8)
            boolean r8 = r2.exists()
            if (r8 != 0) goto L_0x0014
            return r0
        L_0x0014:
            long r3 = r2.length()
            int r8 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r8 <= 0) goto L_0x001d
            return r0
        L_0x001d:
            long r3 = r2.length()
            r5 = 102400(0x19000, double:5.05923E-319)
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 >= 0) goto L_0x0029
            return r0
        L_0x0029:
            r8 = 0
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: all -> 0x005a, Exception -> 0x0063
            r3.<init>(r2)     // Catch: all -> 0x005a, Exception -> 0x0063
            r4 = 0
            int r8 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r8 <= 0) goto L_0x0038
            r3.skip(r9)     // Catch: all -> 0x0058, Exception -> 0x0064
        L_0x0038:
            r8 = 0
        L_0x0039:
            int r9 = r3.read(r1)     // Catch: all -> 0x0058, Exception -> 0x0065
            r10 = -1
            if (r9 == r10) goto L_0x004b
            java.net.Socket r10 = r7.f8177a     // Catch: all -> 0x0058, Exception -> 0x0065
            java.io.OutputStream r10 = r10.getOutputStream()     // Catch: all -> 0x0058, Exception -> 0x0065
            r10.write(r1, r0, r9)     // Catch: all -> 0x0058, Exception -> 0x0065
            int r8 = r8 + r9
            goto L_0x0039
        L_0x004b:
            java.net.Socket r9 = r7.f8177a     // Catch: all -> 0x0058, Exception -> 0x0065
            java.io.OutputStream r9 = r9.getOutputStream()     // Catch: all -> 0x0058, Exception -> 0x0065
            r9.flush()     // Catch: all -> 0x0058, Exception -> 0x0065
        L_0x0054:
            r3.close()     // Catch: IOException -> 0x0068
            goto L_0x0068
        L_0x0058:
            r8 = move-exception
            goto L_0x005d
        L_0x005a:
            r9 = move-exception
            r3 = r8
            r8 = r9
        L_0x005d:
            if (r3 == 0) goto L_0x0062
            r3.close()     // Catch: IOException -> 0x0062
        L_0x0062:
            throw r8
        L_0x0063:
            r3 = r8
        L_0x0064:
            r8 = 0
        L_0x0065:
            if (r3 == 0) goto L_0x0068
            goto L_0x0054
        L_0x0068:
            return r8
        L_0x0069:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.b.j.f.d.a(java.lang.String, long):int");
    }

    public int a(File file, long j2) throws Exception {
        Throwable th;
        Exception e2;
        a.a(TAG, "sendPrebufferToMP, rangge:" + j2);
        try {
            byte[] bArr = new byte[1024];
            if (file == null || !file.exists() || j2 > file.length() || file.length() < 102400) {
                return 0;
            }
            FileInputStream fileInputStream = null;
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                    if (j2 > 0) {
                        try {
                            fileInputStream.skip(j2);
                        } catch (Exception e3) {
                            e2 = e3;
                            e2.printStackTrace();
                            a.b(TAG, "sendPrebufferToMP exception");
                            throw e2;
                        } catch (Throwable th2) {
                            th = th2;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                            throw th;
                        }
                    }
                    int i2 = 0;
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        this.f8177a.getOutputStream().write(bArr, 0, read);
                        i2 += read;
                    }
                    this.f8177a.getOutputStream().flush();
                    try {
                        fileInputStream.close();
                    } catch (IOException unused2) {
                    }
                    return i2;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e4) {
                e2 = e4;
            }
        } catch (Exception unused3) {
            return 0;
        }
    }

    public a.b a(Socket socket, e eVar) throws IOException {
        byte[] bArr = new byte[1024];
        a.b bVar = null;
        while (true) {
            int read = socket.getInputStream().read(bArr);
            if (read == -1) {
                break;
            }
            bVar = eVar.a(bArr, read);
            if (bVar != null) {
                byte[] bArr2 = bVar.f8149b;
                if (bArr2 != null) {
                    try {
                        a(bArr2);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
        return bVar;
    }

    public void a(byte[] bArr, int i2) throws IOException {
        this.f8177a.getOutputStream().write(bArr, 0, i2);
        this.f8177a.getOutputStream().flush();
    }

    public void a(byte[] bArr) throws IOException {
        if (bArr.length != 0) {
            this.f8177a.getOutputStream().write(bArr);
            this.f8177a.getOutputStream().flush();
        }
    }

    public Socket a(String str) throws IOException {
        Socket socket = new Socket();
        socket.connect(this.f8178b);
        socket.getOutputStream().write(str.getBytes());
        socket.getOutputStream().flush();
        return socket;
    }
}
