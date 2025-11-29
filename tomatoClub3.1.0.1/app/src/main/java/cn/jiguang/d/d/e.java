package cn.jiguang.d.d;

import cn.jiguang.e.c;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* loaded from: classes.dex */
final class e extends Thread {
    private String a;
    private InetAddress b = null;

    public e(String str) {
        this.a = null;
        this.a = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized InetAddress a() {
        return this.b;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        String str;
        try {
            this.b = InetAddress.getByName(this.a);
        } catch (UnknownHostException e) {
            th = e;
            str = "Unknown host exception!";
            c.a("ConnectingHelper", str, th);
        } catch (Throwable th) {
            th = th;
            str = "The failure appears to have been a lack of INTERNET !";
            c.a("ConnectingHelper", str, th);
        }
    }
}
