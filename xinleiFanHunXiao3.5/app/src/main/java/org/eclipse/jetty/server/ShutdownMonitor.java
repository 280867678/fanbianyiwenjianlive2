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
import org.eclipse.jetty.util.thread.ShutdownThread;

/* loaded from: classes12.dex */
public class ShutdownMonitor {
    private boolean DEBUG;
    private boolean exitVm;
    private String key;
    private int port;
    private ServerSocket serverSocket;
    private ShutdownMonitorThread thread;

    /* renamed from: org.eclipse.jetty.server.ShutdownMonitor$Holder */
    /* loaded from: classes12.dex */
    static class C9717Holder {
        static ShutdownMonitor instance = new ShutdownMonitor();

        C9717Holder() {
        }
    }

    public static ShutdownMonitor getInstance() {
        return C9717Holder.instance;
    }

    /* loaded from: classes12.dex */
    public class ShutdownMonitorThread extends Thread {
        public ShutdownMonitorThread() {
            setDaemon(true);
            setName("ShutdownMonitor");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Socket socket;
            Throwable th;
            Exception e;
            LineNumberReader lineNumberReader;
            if (ShutdownMonitor.this.serverSocket != null) {
                while (ShutdownMonitor.this.serverSocket != null) {
                    Socket socket2 = null;
                    try {
                        socket = ShutdownMonitor.this.serverSocket.accept();
                        try {
                            try {
                                lineNumberReader = new LineNumberReader(new InputStreamReader(socket.getInputStream()));
                            } catch (Throwable th2) {
                                th = th2;
                                ShutdownMonitor.this.close(socket);
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            ShutdownMonitor.this.debug(e);
                            System.err.println(e.toString());
                            ShutdownMonitor.this.close(socket);
                        }
                    } catch (Exception e3) {
                        e = e3;
                        socket = null;
                    } catch (Throwable th3) {
                        th = th3;
                        socket = null;
                    }
                    if (!ShutdownMonitor.this.key.equals(lineNumberReader.readLine())) {
                        System.err.println("Ignoring command with incorrect key");
                        ShutdownMonitor.this.close(socket);
                    } else {
                        OutputStream outputStream = socket.getOutputStream();
                        String readLine = lineNumberReader.readLine();
                        ShutdownMonitor.this.debug("command=%s", readLine);
                        if ("stop".equals(readLine)) {
                            ShutdownMonitor.this.debug("Issuing graceful shutdown..", new Object[0]);
                            ShutdownThread.getInstance().run();
                            ShutdownMonitor.this.debug("Informing client that we are stopped.", new Object[0]);
                            outputStream.write("Stopped\r\n".getBytes("UTF-8"));
                            outputStream.flush();
                            ShutdownMonitor.this.debug("Shutting down monitor", new Object[0]);
                            ShutdownMonitor.this.close(socket);
                            ShutdownMonitor.this.close(ShutdownMonitor.this.serverSocket);
                            ShutdownMonitor.this.serverSocket = null;
                            if (ShutdownMonitor.this.exitVm) {
                                ShutdownMonitor.this.debug("Killing JVM", new Object[0]);
                                System.exit(0);
                            }
                        } else {
                            if ("status".equals(readLine)) {
                                outputStream.write("OK\r\n".getBytes("UTF-8"));
                                outputStream.flush();
                            }
                            socket2 = socket;
                        }
                        ShutdownMonitor.this.close(socket2);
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
            startListenSocket();
            if (ShutdownMonitor.this.serverSocket != null) {
                if (ShutdownMonitor.this.DEBUG) {
                    System.err.println("Starting ShutdownMonitorThread");
                }
                super.start();
            }
        }

        private void startListenSocket() {
            if (ShutdownMonitor.this.port >= 0) {
                try {
                    try {
                        ShutdownMonitor.this.serverSocket = new ServerSocket(ShutdownMonitor.this.port, 1, InetAddress.getByName("127.0.0.1"));
                        if (ShutdownMonitor.this.port == 0) {
                            ShutdownMonitor.this.port = ShutdownMonitor.this.serverSocket.getLocalPort();
                            System.out.printf("STOP.PORT=%d%n", Integer.valueOf(ShutdownMonitor.this.port));
                        }
                        if (ShutdownMonitor.this.key == null) {
                            ShutdownMonitor shutdownMonitor = ShutdownMonitor.this;
                            double random = Math.random() * 9.223372036854776E18d;
                            double hashCode = hashCode();
                            Double.isNaN(hashCode);
                            double d = random + hashCode;
                            double currentTimeMillis = System.currentTimeMillis();
                            Double.isNaN(currentTimeMillis);
                            shutdownMonitor.key = Long.toString((long) (d + currentTimeMillis), 36);
                            System.out.printf("STOP.KEY=%s%n", ShutdownMonitor.this.key);
                        }
                        ShutdownMonitor shutdownMonitor2 = ShutdownMonitor.this;
                        shutdownMonitor2.debug("STOP.PORT=%d", Integer.valueOf(shutdownMonitor2.port));
                        ShutdownMonitor shutdownMonitor3 = ShutdownMonitor.this;
                        shutdownMonitor3.debug("STOP.KEY=%s", shutdownMonitor3.key);
                        ShutdownMonitor shutdownMonitor4 = ShutdownMonitor.this;
                        shutdownMonitor4.debug("%s", shutdownMonitor4.serverSocket);
                    } catch (Exception e) {
                        ShutdownMonitor.this.debug(e);
                        System.err.println("Error binding monitor port " + ShutdownMonitor.this.port + ": " + e.toString());
                        ShutdownMonitor.this.serverSocket = null;
                        ShutdownMonitor shutdownMonitor5 = ShutdownMonitor.this;
                        shutdownMonitor5.debug("STOP.PORT=%d", Integer.valueOf(shutdownMonitor5.port));
                        ShutdownMonitor shutdownMonitor6 = ShutdownMonitor.this;
                        shutdownMonitor6.debug("STOP.KEY=%s", shutdownMonitor6.key);
                        ShutdownMonitor shutdownMonitor7 = ShutdownMonitor.this;
                        shutdownMonitor7.debug("%s", shutdownMonitor7.serverSocket);
                    }
                } catch (Throwable th) {
                    ShutdownMonitor shutdownMonitor8 = ShutdownMonitor.this;
                    shutdownMonitor8.debug("STOP.PORT=%d", Integer.valueOf(shutdownMonitor8.port));
                    ShutdownMonitor shutdownMonitor9 = ShutdownMonitor.this;
                    shutdownMonitor9.debug("STOP.KEY=%s", shutdownMonitor9.key);
                    ShutdownMonitor shutdownMonitor10 = ShutdownMonitor.this;
                    shutdownMonitor10.debug("%s", shutdownMonitor10.serverSocket);
                    throw th;
                }
            } else if (ShutdownMonitor.this.DEBUG) {
                System.err.println("ShutdownMonitor not in use (port < 0): " + ShutdownMonitor.this.port);
            }
        }
    }

    private ShutdownMonitor() {
        Properties properties = System.getProperties();
        this.DEBUG = properties.containsKey("DEBUG");
        this.port = Integer.parseInt(properties.getProperty("STOP.PORT", "-1"));
        this.key = properties.getProperty("STOP.KEY", null);
        this.exitVm = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void close(ServerSocket serverSocket) {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void close(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void debug(String str, Object... objArr) {
        if (this.DEBUG) {
            PrintStream printStream = System.err;
            printStream.printf("[ShutdownMonitor] " + str + "%n", objArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void debug(Throwable th) {
        if (this.DEBUG) {
            th.printStackTrace(System.err);
        }
    }

    public String getKey() {
        return this.key;
    }

    public int getPort() {
        return this.port;
    }

    public ServerSocket getServerSocket() {
        return this.serverSocket;
    }

    public boolean isExitVm() {
        return this.exitVm;
    }

    public void setDebug(boolean z) {
        this.DEBUG = z;
    }

    public void setExitVm(boolean z) {
        synchronized (this) {
            if (this.thread != null && this.thread.isAlive()) {
                throw new IllegalStateException("ShutdownMonitorThread already started");
            }
            this.exitVm = z;
        }
    }

    public void setKey(String str) {
        synchronized (this) {
            if (this.thread != null && this.thread.isAlive()) {
                throw new IllegalStateException("ShutdownMonitorThread already started");
            }
            this.key = str;
        }
    }

    public void setPort(int i) {
        synchronized (this) {
            if (this.thread != null && this.thread.isAlive()) {
                throw new IllegalStateException("ShutdownMonitorThread already started");
            }
            this.port = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void start() throws Exception {
        synchronized (this) {
            if (this.thread == null || !this.thread.isAlive()) {
                this.thread = new ShutdownMonitorThread();
                ShutdownMonitorThread shutdownMonitorThread = this.thread;
                if (shutdownMonitorThread != null) {
                    shutdownMonitorThread.start();
                    return;
                }
                return;
            }
            System.err.printf("ShutdownMonitorThread already started", new Object[0]);
        }
    }

    protected boolean isAlive() {
        boolean z;
        synchronized (this) {
            z = this.thread != null && this.thread.isAlive();
        }
        return z;
    }

    public String toString() {
        return String.format("%s[port=%d]", ShutdownMonitor.class.getName(), Integer.valueOf(this.port));
    }
}
