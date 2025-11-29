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
    public static void m35547a() {
        TrafficStats.clearThreadStatsTag();
    }

    @Deprecated
    /* renamed from: b */
    public static int m35542b() {
        return TrafficStats.getThreadStatsTag();
    }

    @Deprecated
    /* renamed from: a */
    public static void m35546a(int i) {
        TrafficStats.incrementOperationCount(i);
    }

    @Deprecated
    /* renamed from: a */
    public static void m35545a(int i, int i2) {
        TrafficStats.incrementOperationCount(i, i2);
    }

    @Deprecated
    /* renamed from: b */
    public static void m35541b(int i) {
        TrafficStats.setThreadStatsTag(i);
    }

    @Deprecated
    /* renamed from: a */
    public static void m35543a(Socket socket) throws SocketException {
        TrafficStats.tagSocket(socket);
    }

    @Deprecated
    /* renamed from: b */
    public static void m35539b(Socket socket) throws SocketException {
        TrafficStats.untagSocket(socket);
    }

    /* renamed from: a */
    public static void m35544a(@NonNull DatagramSocket datagramSocket) throws SocketException {
        if (Build.VERSION.SDK_INT >= 24) {
            TrafficStats.tagDatagramSocket(datagramSocket);
            return;
        }
        ParcelFileDescriptor fromDatagramSocket = ParcelFileDescriptor.fromDatagramSocket(datagramSocket);
        TrafficStats.tagSocket(new DatagramSocketWrapper(datagramSocket, fromDatagramSocket.getFileDescriptor()));
        fromDatagramSocket.detachFd();
    }

    /* renamed from: b */
    public static void m35540b(@NonNull DatagramSocket datagramSocket) throws SocketException {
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
