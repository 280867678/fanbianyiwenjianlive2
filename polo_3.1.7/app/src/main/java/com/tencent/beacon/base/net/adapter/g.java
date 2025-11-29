package com.tencent.beacon.base.net.adapter;

import android.text.TextUtils;
import com.tencent.beacon.base.net.NetException;
import com.tencent.beacon.base.net.RequestType;
import com.tencent.beacon.base.net.a;
import com.tencent.beacon.base.net.a.b;
import com.tencent.beacon.base.net.a.f;
import com.tencent.beacon.base.net.a.k;
import com.tencent.beacon.base.net.b.c;
import com.tencent.beacon.base.net.b.d;
import com.tencent.beacon.base.net.b.e;
import com.tencent.beacon.pack.SocketRequestPackage;
import com.tencent.beacon.pack.SocketResponsePackage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: SocketAdapter.java */
/* loaded from: classes2.dex */
public class g extends c {

    /* renamed from: a  reason: collision with root package name */
    public c<byte[], SocketResponsePackage> f6041a = new e();

    /* renamed from: b  reason: collision with root package name */
    public c<k, SocketRequestPackage> f6042b = new d();

    public static c a() {
        return new g();
    }

    @Override // com.tencent.beacon.base.net.adapter.c
    public void a(f fVar, b<a> bVar) {
    }

    @Override // com.tencent.beacon.base.net.adapter.c
    public void a(k kVar, b<byte[]> bVar) {
        String c2 = kVar.c();
        if (!TextUtils.isEmpty(c2)) {
            String name = kVar.g().name();
            try {
                Socket a2 = a(c2, kVar.e());
                StringBuilder sb = new StringBuilder();
                sb.append("send data size: ");
                sb.append(kVar.b().length);
                com.tencent.beacon.a.e.c.a("SocketAdapter", 0, sb.toString(), new Object[0]);
                a(a2, this.f6042b.a(kVar));
                byte[] a3 = a(a2, kVar.g() == RequestType.EVENT);
                if (a3 != null && a3.length > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("receivedData: ");
                    sb2.append(a3.length);
                    com.tencent.beacon.a.e.c.a("SocketAdapter", 1, sb2.toString(), new Object[0]);
                    SocketResponsePackage a4 = this.f6041a.a(a3);
                    if (a4 == null) {
                        bVar.a(new com.tencent.beacon.base.net.e(name, "402", -1, "responsePackage == null"));
                        return;
                    }
                    com.tencent.beacon.a.e.c.a("SocketAdapter", 2, "socket response code: %s, header: %s, msg: %s", Integer.valueOf(a4.statusCode), a4.header, a4.msg);
                    if (a4.statusCode == 200) {
                        a(bVar, name, a4);
                        return;
                    }
                    int i2 = a4.statusCode;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("responsePackage msg: ");
                    sb3.append(a4.msg);
                    bVar.a(new com.tencent.beacon.base.net.e(name, "402", i2, sb3.toString()));
                    return;
                }
                bVar.a(new com.tencent.beacon.base.net.e(name, "402", -1, "receiveData == null"));
            } catch (ConnectException e2) {
                bVar.a(new com.tencent.beacon.base.net.e(name, "401", -1, " connect time more than 30s", e2));
                com.tencent.beacon.base.net.d.c().b(this);
            } catch (SocketTimeoutException e3) {
                bVar.a(new com.tencent.beacon.base.net.e(name, "401", -1, " request time more than 30s", e3));
                com.tencent.beacon.base.net.d.c().b(this);
            } catch (Throwable th) {
                com.tencent.beacon.a.e.c.b("SocketAdapter socket request error: %s", th.getMessage());
                com.tencent.beacon.a.e.c.a(th);
                bVar.a(new com.tencent.beacon.base.net.e(name, "449", -1, " unknown request error!", th));
                com.tencent.beacon.base.net.d.c().b(this);
            }
        }
    }

    private void a(b<byte[]> bVar, String str, SocketResponsePackage socketResponsePackage) throws NetException {
        String str2 = socketResponsePackage.msg;
        if (str2 == null || !str2.equals("decrypt Data fail!")) {
            bVar.a((b<byte[]>) socketResponsePackage.body);
        } else {
            bVar.a(new com.tencent.beacon.base.net.e(str, "405", socketResponsePackage.statusCode, "server encrypt-status error!"));
        }
    }

    private byte[] a(Socket socket, boolean z) throws Throwable {
        Throwable th;
        InputStream inputStream;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            inputStream = socket.getInputStream();
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream2.write(bArr, 0, read);
                    }
                    byteArrayOutputStream2.flush();
                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                    if (!z) {
                        ByteBuffer allocate = ByteBuffer.allocate(byteArray.length - 4);
                        allocate.put(byteArray, 2, byteArray.length - 4);
                        byteArray = allocate.array();
                    }
                    byteArrayOutputStream2.close();
                    inputStream.close();
                    com.tencent.beacon.a.e.b.a(inputStream, byteArrayOutputStream2);
                    return byteArray;
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        com.tencent.beacon.a.e.c.a(th);
                        com.tencent.beacon.a.e.b.a(inputStream, byteArrayOutputStream);
                        throw th;
                    } catch (Throwable th3) {
                        com.tencent.beacon.a.e.b.a(inputStream, byteArrayOutputStream);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
        }
    }

    private void a(Socket socket, SocketRequestPackage socketRequestPackage) throws IOException {
        com.tencent.beacon.pack.b bVar = new com.tencent.beacon.pack.b();
        socketRequestPackage.writeTo(bVar);
        OutputStream outputStream = socket.getOutputStream();
        byte[] b2 = bVar.b();
        outputStream.write(a(b2, b2.length));
        outputStream.flush();
    }

    private byte[] a(byte[] bArr, int i2) {
        int i3 = i2 + 4;
        ByteBuffer allocate = ByteBuffer.allocate(i3);
        allocate.order(ByteOrder.BIG_ENDIAN);
        allocate.putShort((short) (i3 & 65535));
        allocate.put(bArr);
        allocate.put((byte) 13);
        allocate.put((byte) 10);
        if (i2 >= 65532) {
            com.tencent.beacon.a.e.c.b("[Error] send bytes exceed 64kB will failure!", new Object[0]);
        }
        return allocate.array();
    }

    private Socket a(String str, int i2) throws IOException {
        com.tencent.beacon.a.e.c.a("SocketAdapter", "create socket domain: %s, port: %d", str, Integer.valueOf(i2));
        Socket socket = new Socket(InetAddress.getByName(str).getHostAddress(), i2);
        socket.setSoTimeout(30000);
        return socket;
    }
}
