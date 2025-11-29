package androidx.core.net;

import android.net.TrafficStats;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import java.net.DatagramSocket;
import java.net.Socket;
import java.net.SocketException;

/* renamed from: androidx.core.net.b */
/* loaded from: classes.dex */
public final class TrafficStatsCompat {
    @Deprecated
    /* renamed from: a */
    public static void m39321a() {
        TrafficStats.clearThreadStatsTag();
    }

    @Deprecated
    /* renamed from: b */
    public static int m39316b() {
        return TrafficStats.getThreadStatsTag();
    }

    @Deprecated
    /* renamed from: a */
    public static void m39320a(int i) {
        TrafficStats.incrementOperationCount(i);
    }

    @Deprecated
    /* renamed from: a */
    public static void m39319a(int i, int i2) {
        TrafficStats.incrementOperationCount(i, i2);
    }

    @Deprecated
    /* renamed from: b */
    public static void m39315b(int i) {
        TrafficStats.setThreadStatsTag(i);
    }

    @Deprecated
    /* renamed from: a */
    public static void m39317a(Socket socket) throws SocketException {
        TrafficStats.tagSocket(socket);
    }

    @Deprecated
    /* renamed from: b */
    public static void m39313b(Socket socket) throws SocketException {
        TrafficStats.untagSocket(socket);
    }

    /* renamed from: a */
    public static void m39318a(@NonNull DatagramSocket datagramSocket) throws SocketException {
        if (Build.VERSION.SDK_INT >= 24) {
            TrafficStats.tagDatagramSocket(datagramSocket);
            return;
        }
        ParcelFileDescriptor fromDatagramSocket = ParcelFileDescriptor.fromDatagramSocket(datagramSocket);
        TrafficStats.tagSocket(new DatagramSocketWrapper(datagramSocket, fromDatagramSocket.getFileDescriptor()));
        fromDatagramSocket.detachFd();
    }

    /* renamed from: b */
    public static void m39314b(@NonNull DatagramSocket datagramSocket) throws SocketException {
        if (Build.VERSION.SDK_INT >= 24) {
            TrafficStats.untagDatagramSocket(datagramSocket);
            return;
        }
        ParcelFileDescriptor fromDatagramSocket = ParcelFileDescriptor.fromDatagramSocket(datagramSocket);
        TrafficStats.untagSocket(new DatagramSocketWrapper(datagramSocket, fromDatagramSocket.getFileDescriptor()));
        fromDatagramSocket.detachFd();
    }

    private TrafficStatsCompat() {
    }
}
