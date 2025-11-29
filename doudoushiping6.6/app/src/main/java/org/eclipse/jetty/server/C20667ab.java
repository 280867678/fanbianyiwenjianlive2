package org.eclipse.jetty.server;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Properties;
import org.eclipse.jetty.util.p579h.C20943c;

/* renamed from: org.eclipse.jetty.server.ab */
/* loaded from: classes.dex */
public class C20667ab {

    /* renamed from: a */
    private boolean f64216a;

    /* renamed from: b */
    private int f64217b;

    /* renamed from: c */
    private String f64218c;

    /* renamed from: d */
    private boolean f64219d;

    /* renamed from: e */
    private ServerSocket f64220e;

    /* renamed from: f */
    private C20670b f64221f;

    /* renamed from: org.eclipse.jetty.server.ab$a */
    /* loaded from: classes.dex */
    static class C20669a {

        /* renamed from: a */
        static C20667ab f64222a = new C20667ab();

        C20669a() {
        }
    }

    /* renamed from: a */
    public static C20667ab m5101a() {
        return C20669a.f64222a;
    }

    /* renamed from: org.eclipse.jetty.server.ab$b */
    /* loaded from: classes.dex */
    public class C20670b extends Thread {
        public C20670b() {
            setDaemon(true);
            setName("ShutdownMonitor");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Socket socket;
            Throwable th;
            Exception e;
            LineNumberReader lineNumberReader;
            if (C20667ab.this.f64220e != null) {
                while (C20667ab.this.f64220e != null) {
                    Socket socket2 = null;
                    try {
                        socket = C20667ab.this.f64220e.accept();
                        try {
                            try {
                                lineNumberReader = new LineNumberReader(new InputStreamReader(socket.getInputStream()));
                            } catch (Throwable th2) {
                                th = th2;
                                C20667ab.this.m5095a(socket);
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            C20667ab.this.m5097a(e);
                            System.err.println(e.toString());
                            C20667ab.this.m5095a(socket);
                        }
                    } catch (Exception e3) {
                        e = e3;
                        socket = null;
                    } catch (Throwable th3) {
                        th = th3;
                        socket = null;
                    }
                    if (!C20667ab.this.f64218c.equals(lineNumberReader.readLine())) {
                        System.err.println("Ignoring command with incorrect key");
                        C20667ab.this.m5095a(socket);
                    } else {
                        OutputStream outputStream = socket.getOutputStream();
                        String readLine = lineNumberReader.readLine();
                        C20667ab.this.m5098a("command=%s", readLine);
                        if ("stop".equals(readLine)) {
                            C20667ab.this.m5098a("Issuing graceful shutdown..", new Object[0]);
                            C20943c.m3149a().run();
                            C20667ab.this.m5098a("Informing client that we are stopped.", new Object[0]);
                            outputStream.write("Stopped\r\n".getBytes("UTF-8"));
                            outputStream.flush();
                            C20667ab.this.m5098a("Shutting down monitor", new Object[0]);
                            C20667ab.this.m5095a(socket);
                            C20667ab.this.m5096a(C20667ab.this.f64220e);
                            C20667ab.this.f64220e = null;
                            if (C20667ab.this.f64219d) {
                                C20667ab.this.m5098a("Killing JVM", new Object[0]);
                                System.exit(0);
                            }
                        } else {
                            if ("status".equals(readLine)) {
                                outputStream.write("OK\r\n".getBytes("UTF-8"));
                                outputStream.flush();
                            }
                            socket2 = socket;
                        }
                        C20667ab.this.m5095a(socket2);
                    }
                }
            }
        }

        @Override // java.lang.Thread
        public void start() {
            if (isAlive()) {
                System.err.printf("ShutdownMonitorThread already started", new Object[0]);
                return;
            }
            m5074a();
            if (C20667ab.this.f64220e != null) {
                if (C20667ab.this.f64216a) {
                    System.err.println("Starting ShutdownMonitorThread");
                }
                super.start();
            }
        }

        /* renamed from: a */
        private void m5074a() {
            if (C20667ab.this.f64217b >= 0) {
                try {
                    try {
                        C20667ab.this.f64220e = new ServerSocket(C20667ab.this.f64217b, 1, InetAddress.getByName("127.0.0.1"));
                        if (C20667ab.this.f64217b == 0) {
                            C20667ab.this.f64217b = C20667ab.this.f64220e.getLocalPort();
                            System.out.printf("STOP.PORT=%d%n", Integer.valueOf(C20667ab.this.f64217b));
                        }
                        if (C20667ab.this.f64218c == null) {
                            C20667ab abVar = C20667ab.this;
                            double random = Math.random() * 9.223372036854776E18d;
                            double hashCode = hashCode();
                            Double.isNaN(hashCode);
                            double d = random + hashCode;
                            double currentTimeMillis = System.currentTimeMillis();
                            Double.isNaN(currentTimeMillis);
                            abVar.f64218c = Long.toString((long) (d + currentTimeMillis), 36);
                            System.out.printf("STOP.KEY=%s%n", C20667ab.this.f64218c);
                        }
                        C20667ab abVar2 = C20667ab.this;
                        abVar2.m5098a("STOP.PORT=%d", Integer.valueOf(abVar2.f64217b));
                        C20667ab abVar3 = C20667ab.this;
                        abVar3.m5098a("STOP.KEY=%s", abVar3.f64218c);
                        C20667ab abVar4 = C20667ab.this;
                        abVar4.m5098a("%s", abVar4.f64220e);
                    } catch (Exception e) {
                        C20667ab.this.m5097a(e);
                        System.err.println("Error binding monitor port " + C20667ab.this.f64217b + ": " + e.toString());
                        C20667ab.this.f64220e = null;
                        C20667ab abVar5 = C20667ab.this;
                        abVar5.m5098a("STOP.PORT=%d", Integer.valueOf(abVar5.f64217b));
                        C20667ab abVar6 = C20667ab.this;
                        abVar6.m5098a("STOP.KEY=%s", abVar6.f64218c);
                        C20667ab abVar7 = C20667ab.this;
                        abVar7.m5098a("%s", abVar7.f64220e);
                    }
                } catch (Throwable th) {
                    C20667ab abVar8 = C20667ab.this;
                    abVar8.m5098a("STOP.PORT=%d", Integer.valueOf(abVar8.f64217b));
                    C20667ab abVar9 = C20667ab.this;
                    abVar9.m5098a("STOP.KEY=%s", abVar9.f64218c);
                    C20667ab abVar10 = C20667ab.this;
                    abVar10.m5098a("%s", abVar10.f64220e);
                    throw th;
                }
            } else if (C20667ab.this.f64216a) {
                System.err.println("ShutdownMonitor not in use (port < 0): " + C20667ab.this.f64217b);
            }
        }
    }

    private C20667ab() {
        Properties properties = System.getProperties();
        this.f64216a = properties.containsKey("DEBUG");
        this.f64217b = Integer.parseInt(properties.getProperty("STOP.PORT", "-1"));
        this.f64218c = properties.getProperty("STOP.KEY", null);
        this.f64219d = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5096a(ServerSocket serverSocket) {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5095a(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5098a(String str, Object... objArr) {
        if (this.f64216a) {
            PrintStream printStream = System.err;
            printStream.printf("[ShutdownMonitor] " + str + "%n", objArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5097a(Throwable th) {
        if (this.f64216a) {
            th.printStackTrace(System.err);
        }
    }

    /* renamed from: b */
    public String m5086b() {
        return this.f64218c;
    }

    /* renamed from: c */
    public int m5082c() {
        return this.f64217b;
    }

    /* renamed from: d */
    public ServerSocket m5080d() {
        return this.f64220e;
    }

    /* renamed from: e */
    public boolean m5078e() {
        return this.f64219d;
    }

    /* renamed from: a */
    public void m5087a(boolean z) {
        this.f64216a = z;
    }

    /* renamed from: b */
    public void m5083b(boolean z) {
        synchronized (this) {
            if (this.f64221f != null && this.f64221f.isAlive()) {
                throw new IllegalStateException("ShutdownMonitorThread already started");
            }
            this.f64219d = z;
        }
    }

    /* renamed from: a */
    public void m5099a(String str) {
        synchronized (this) {
            if (this.f64221f != null && this.f64221f.isAlive()) {
                throw new IllegalStateException("ShutdownMonitorThread already started");
            }
            this.f64218c = str;
        }
    }

    /* renamed from: a */
    public void m5100a(int i) {
        synchronized (this) {
            if (this.f64221f != null && this.f64221f.isAlive()) {
                throw new IllegalStateException("ShutdownMonitorThread already started");
            }
            this.f64217b = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public void m5076f() throws Exception {
        synchronized (this) {
            if (this.f64221f == null || !this.f64221f.isAlive()) {
                this.f64221f = new C20670b();
                C20670b bVar = this.f64221f;
                if (bVar != null) {
                    bVar.start();
                    return;
                }
                return;
            }
            System.err.printf("ShutdownMonitorThread already started", new Object[0]);
        }
    }

    /* renamed from: g */
    protected boolean m5075g() {
        boolean z;
        synchronized (this) {
            z = this.f64221f != null && this.f64221f.isAlive();
        }
        return z;
    }

    public String toString() {
        return String.format("%s[port=%d]", getClass().getName(), Integer.valueOf(this.f64217b));
    }
}
