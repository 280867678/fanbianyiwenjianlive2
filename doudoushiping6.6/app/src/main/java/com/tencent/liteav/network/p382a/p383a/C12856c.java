package com.tencent.liteav.network.p382a.p383a;

import com.tencent.liteav.network.p382a.AbstractC12859c;
import com.tencent.liteav.network.p382a.C12852a;
import com.tencent.liteav.network.p382a.C12857b;
import com.tencent.liteav.network.p382a.C12860d;
import com.tencent.liteav.network.p382a.C12862e;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Random;

/* renamed from: com.tencent.liteav.network.a.a.c */
/* loaded from: classes5.dex */
public final class C12856c implements AbstractC12859c {

    /* renamed from: b */
    private static final Random f44786b = new Random();

    /* renamed from: a */
    final InetAddress f44787a;

    /* renamed from: c */
    private final int f44788c;

    public C12856c(InetAddress inetAddress) {
        this(inetAddress, 10);
    }

    public C12856c(InetAddress inetAddress, int i) {
        this.f44787a = inetAddress;
        this.f44788c = i;
    }

    @Override // com.tencent.liteav.network.p382a.AbstractC12859c
    /* renamed from: a */
    public C12862e[] mo28169a(C12857b bVar, C12860d dVar) throws IOException {
        int nextInt;
        synchronized (f44786b) {
            nextInt = f44786b.nextInt() & 255;
        }
        byte[] a = m28172a(C12855b.m28178a(bVar.f44789a, nextInt));
        if (a != null) {
            return C12855b.m28177a(a, nextInt, bVar.f44789a);
        }
        throw new C12852a(bVar.f44789a, "cant get answer");
    }

    /* renamed from: a */
    private byte[] m28172a(byte[] bArr) throws IOException {
        Throwable th;
        DatagramSocket datagramSocket;
        try {
            datagramSocket = new DatagramSocket();
        } catch (Throwable th2) {
            th = th2;
            datagramSocket = null;
        }
        try {
            DatagramPacket datagramPacket = new DatagramPacket(bArr, bArr.length, this.f44787a, 53);
            datagramSocket.setSoTimeout(this.f44788c * 1000);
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
