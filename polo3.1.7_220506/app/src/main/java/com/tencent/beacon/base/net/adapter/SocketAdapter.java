package com.tencent.beacon.base.net.adapter;

import android.text.TextUtils;
import com.tencent.beacon.base.net.BResponse;
import com.tencent.beacon.base.net.BeaconNet;
import com.tencent.beacon.base.net.NetException;
import com.tencent.beacon.base.net.NetFailure;
import com.tencent.beacon.base.net.RequestType;
import com.tencent.beacon.base.net.p031a.Callback;
import com.tencent.beacon.base.net.p031a.HttpRequestEntity;
import com.tencent.beacon.base.net.p031a.JceRequestEntity;
import com.tencent.beacon.base.net.p032b.Converter;
import com.tencent.beacon.base.net.p032b.SocketRequestConverter;
import com.tencent.beacon.base.net.p032b.SocketResponseConverter;
import com.tencent.beacon.p023a.p028e.CoreUtils;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.pack.JceOutputStream;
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

/* renamed from: com.tencent.beacon.base.net.adapter.g */
/* loaded from: classes2.dex */
public class SocketAdapter extends NetAdapter {

    /* renamed from: a */
    public Converter<byte[], SocketResponsePackage> f9951a = new SocketResponseConverter();

    /* renamed from: b */
    public Converter<JceRequestEntity, SocketRequestPackage> f9952b = new SocketRequestConverter();

    /* renamed from: a */
    public static NetAdapter m12829a() {
        return new SocketAdapter();
    }

    @Override // com.tencent.beacon.base.net.adapter.NetAdapter
    /* renamed from: a */
    public void mo12827a(HttpRequestEntity fVar, Callback<BResponse> bVar) {
    }

    @Override // com.tencent.beacon.base.net.adapter.NetAdapter
    /* renamed from: a */
    public void mo12826a(JceRequestEntity kVar, Callback<byte[]> bVar) {
        String c = kVar.m12852c();
        if (!TextUtils.isEmpty(c)) {
            String name = kVar.m12848g().name();
            try {
                Socket a = m12825a(c, kVar.m12850e());
                StringBuilder sb = new StringBuilder();
                sb.append("send data size: ");
                sb.append(kVar.m12853b().length);
                ELog.m12911a("SocketAdapter", 0, sb.toString(), new Object[0]);
                m12824a(a, this.f9952b.mo12671a(kVar));
                byte[] a2 = m12823a(a, kVar.m12848g() == RequestType.EVENT);
                if (a2 != null && a2.length > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("receivedData: ");
                    sb2.append(a2.length);
                    ELog.m12911a("SocketAdapter", 1, sb2.toString(), new Object[0]);
                    SocketResponsePackage a3 = this.f9951a.mo12671a(a2);
                    if (a3 == null) {
                        bVar.mo985a(new NetFailure(name, "402", -1, "responsePackage == null"));
                        return;
                    }
                    ELog.m12911a("SocketAdapter", 2, "socket response code: %s, header: %s, msg: %s", Integer.valueOf(a3.statusCode), a3.header, a3.msg);
                    if (a3.statusCode == 200) {
                        m12828a(bVar, name, a3);
                        return;
                    }
                    int i = a3.statusCode;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("responsePackage msg: ");
                    sb3.append(a3.msg);
                    bVar.mo985a(new NetFailure(name, "402", i, sb3.toString()));
                    return;
                }
                bVar.mo985a(new NetFailure(name, "402", -1, "receiveData == null"));
            } catch (ConnectException e) {
                bVar.mo985a(new NetFailure(name, "401", -1, " connect time more than 30s", e));
                BeaconNet.m12758c().m12759b(this);
            } catch (SocketTimeoutException e2) {
                bVar.mo985a(new NetFailure(name, "401", -1, " request time more than 30s", e2));
                BeaconNet.m12758c().m12759b(this);
            } catch (Throwable th) {
                ELog.m12904b("SocketAdapter socket request error: %s", th.getMessage());
                ELog.m12908a(th);
                bVar.mo985a(new NetFailure(name, "449", -1, " unknown request error!", th));
                BeaconNet.m12758c().m12759b(this);
            }
        }
    }

    /* renamed from: a */
    private void m12828a(Callback<byte[]> bVar, String str, SocketResponsePackage socketResponsePackage) throws NetException {
        String str2 = socketResponsePackage.msg;
        if (str2 == null || !str2.equals("decrypt Data fail!")) {
            bVar.mo983a((Callback<byte[]>) socketResponsePackage.body);
        } else {
            bVar.mo985a(new NetFailure(str, "405", socketResponsePackage.statusCode, "server encrypt-status error!"));
        }
    }

    /* renamed from: a */
    private byte[] m12823a(Socket socket, boolean z) throws Throwable {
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
                    CoreUtils.m12923a(inputStream, byteArrayOutputStream2);
                    return byteArray;
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        ELog.m12908a(th);
                        CoreUtils.m12923a(inputStream, byteArrayOutputStream);
                        throw th;
                    } catch (Throwable th3) {
                        CoreUtils.m12923a(inputStream, byteArrayOutputStream);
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

    /* renamed from: a */
    private void m12824a(Socket socket, SocketRequestPackage socketRequestPackage) throws IOException {
        JceOutputStream bVar = new JceOutputStream();
        socketRequestPackage.writeTo(bVar);
        OutputStream outputStream = socket.getOutputStream();
        byte[] b = bVar.m12549b();
        outputStream.write(m12822a(b, b.length));
        outputStream.flush();
    }

    /* renamed from: a */
    private byte[] m12822a(byte[] bArr, int i) {
        int i2 = i + 4;
        ByteBuffer allocate = ByteBuffer.allocate(i2);
        allocate.order(ByteOrder.BIG_ENDIAN);
        allocate.putShort((short) (i2 & 65535));
        allocate.put(bArr);
        allocate.put((byte) 13);
        allocate.put((byte) 10);
        if (i >= 65532) {
            ELog.m12904b("[Error] send bytes exceed 64kB will failure!", new Object[0]);
        }
        return allocate.array();
    }

    /* renamed from: a */
    private Socket m12825a(String str, int i) throws IOException {
        ELog.m12910a("SocketAdapter", "create socket domain: %s, port: %d", str, Integer.valueOf(i));
        Socket socket = new Socket(InetAddress.getByName(str).getHostAddress(), i);
        socket.setSoTimeout(30000);
        return socket;
    }
}
