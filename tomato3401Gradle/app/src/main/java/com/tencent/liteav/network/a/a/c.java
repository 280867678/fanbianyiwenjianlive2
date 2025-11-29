package com.tencent.liteav.network.a.a;

import com.tencent.liteav.network.a.a;
import com.tencent.liteav.network.a.b;
import com.tencent.liteav.network.a.d;
import com.tencent.liteav.network.a.e;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Random;

/* compiled from: Resolver.java */
/* loaded from: classes3.dex */
public final class c implements com.tencent.liteav.network.a.c {

    /* renamed from: b  reason: collision with root package name */
    private static final Random f1321b = new Random();

    /* renamed from: a  reason: collision with root package name */
    final InetAddress f1322a;
    private final int c;

    public c(InetAddress inetAddress) {
        this(inetAddress, 10);
    }

    public c(InetAddress inetAddress, int i) {
        this.f1322a = inetAddress;
        this.c = i;
    }

    @Override // com.tencent.liteav.network.a.c
    public e[] a(b bVar, d dVar) throws IOException {
        int nextInt;
        synchronized (f1321b) {
            nextInt = f1321b.nextInt() & 255;
        }
        byte[] a2 = a(b.a(bVar.f1323a, nextInt));
        if (a2 != null) {
            return b.a(a2, nextInt, bVar.f1323a);
        }
        throw new a(bVar.f1323a, "cant get answer");
    }

    private byte[] a(byte[] bArr) throws IOException {
        Throwable th;
        DatagramSocket datagramSocket;
        try {
            datagramSocket = new DatagramSocket();
        } catch (Throwable th2) {
            th = th2;
            datagramSocket = null;
        }
        try {
            DatagramPacket datagramPacket = new DatagramPacket(bArr, bArr.length, this.f1322a, 53);
            datagramSocket.setSoTimeout(this.c * 1000);
            datagramSocket.send(datagramPacket);
            DatagramPacket datagramPacket2 = new DatagramPacket(new byte[1500], 1500);
            datagramSocket.receive(datagramPacket2);
            byte[] data = datagramPacket2.getData();
            datagramSocket.close();
            return data;
        } catch (Throwable th3) {
            th = th3;
            if (datagramSocket != null) {
                datagramSocket.close();
            }
            throw th;
        }
    }
}
