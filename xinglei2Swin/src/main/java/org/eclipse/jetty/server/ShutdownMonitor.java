package org.eclipse.jetty.server;

import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Properties;
import org.eclipse.jetty.util.thread.ShutdownThread;

public class ShutdownMonitor {
    private boolean DEBUG;
    private boolean exitVm;
    private String key;
    private int port;
    private ServerSocket serverSocket;
    private ShutdownMonitorThread thread;

    static class Holder {
        static ShutdownMonitor instance = new ShutdownMonitor();

        Holder() {
        }
    }

    public class ShutdownMonitorThread extends Thread {
        public ShutdownMonitorThread() {
            setDaemon(true);
            setName("ShutdownMonitor");
        }

        public void run() {
            Socket accept;
            Throwable e;
            Throwable th;
            if (ShutdownMonitor.this.serverSocket != null) {
                while (ShutdownMonitor.this.serverSocket != null) {
                    Socket socket = null;
                    try {
                        accept = ShutdownMonitor.this.serverSocket.accept();
                        try {
                            LineNumberReader lineNumberReader = new LineNumberReader(new InputStreamReader(accept.getInputStream()));
                            if (ShutdownMonitor.this.key.equals(lineNumberReader.readLine())) {
                                OutputStream outputStream = accept.getOutputStream();
                                String readLine = lineNumberReader.readLine();
                                ShutdownMonitor.this.debug("command=%s", readLine);
                                String str = "UTF-8";
                                if ("stop".equals(readLine)) {
                                    ShutdownMonitor.this.debug("Issuing graceful shutdown..", new Object[0]);
                                    ShutdownThread.getInstance().run();
                                    ShutdownMonitor.this.debug("Informing client that we are stopped.", new Object[0]);
                                    outputStream.write("Stopped\r\n".getBytes(str));
                                    outputStream.flush();
                                    ShutdownMonitor.this.debug("Shutting down monitor", new Object[0]);
                                    ShutdownMonitor.this.close(accept);
                                    ShutdownMonitor.this.close(ShutdownMonitor.this.serverSocket);
                                    ShutdownMonitor.this.serverSocket = null;
                                    if (ShutdownMonitor.this.exitVm) {
                                        ShutdownMonitor.this.debug("Killing JVM", new Object[0]);
                                        System.exit(0);
                                    }
                                } else {
                                    if ("status".equals(readLine)) {
                                        outputStream.write("OK\r\n".getBytes(str));
                                        outputStream.flush();
                                    }
                                    socket = accept;
                                }
                                ShutdownMonitor.this.close(socket);
                            } else {
                                System.err.println("Ignoring command with incorrect key");
                                ShutdownMonitor.this.close(accept);
                            }
                        } catch (Exception e2) {
                            e = e2;
                            try {
                                ShutdownMonitor.this.debug(e);
                                System.err.println(e.toString());
                                ShutdownMonitor.this.close(accept);
                            } catch (Throwable th2) {
                                e = th2;
                            }
                        }
                    } catch (Throwable e3) {
                        th = e3;
                        accept = null;
                        e = th;
                        ShutdownMonitor.this.debug(e);
                        System.err.println(e.toString());
                        ShutdownMonitor.this.close(accept);
                    } catch (Throwable e32) {
                        th = e32;
                        accept = null;
                        e = th;
                    }
                }
                return;
            }
            return;
            ShutdownMonitor.this.close(accept);
            throw e;
        }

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
            String str = "%s";
            String str2 = "STOP.KEY=%s";
            String str3 = "STOP.PORT=%d";
            if (ShutdownMonitor.this.port < 0) {
                if (ShutdownMonitor.this.DEBUG) {
                    PrintStream printStream = System.err;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("ShutdownMonitor not in use (port < 0): ");
                    stringBuilder.append(ShutdownMonitor.this.port);
                    printStream.println(stringBuilder.toString());
                }
                return;
            }
            try {
                ShutdownMonitor.this.serverSocket = new ServerSocket(ShutdownMonitor.this.port, 1, InetAddress.getByName("127.0.0.1"));
                if (ShutdownMonitor.this.port == 0) {
                    ShutdownMonitor.this.port = ShutdownMonitor.this.serverSocket.getLocalPort();
                    System.out.printf("STOP.PORT=%d%n", new Object[]{Integer.valueOf(ShutdownMonitor.this.port)});
                }
                if (ShutdownMonitor.this.key == null) {
                    ShutdownMonitor shutdownMonitor = ShutdownMonitor.this;
                    double random = Math.random() * 9.223372036854776E18d;
                    double hashCode = (double) hashCode();
                    Double.isNaN(hashCode);
                    random += hashCode;
                    hashCode = (double) System.currentTimeMillis();
                    Double.isNaN(hashCode);
                    shutdownMonitor.key = Long.toString((long) (random + hashCode), 36);
                    System.out.printf("STOP.KEY=%s%n", new Object[]{ShutdownMonitor.this.key});
                }
                ShutdownMonitor.this.debug(str3, Integer.valueOf(ShutdownMonitor.this.port));
                ShutdownMonitor.this.debug(str2, ShutdownMonitor.this.key);
                ShutdownMonitor.this.debug(str, ShutdownMonitor.this.serverSocket);
            } catch (Throwable e) {
                ShutdownMonitor.this.debug(e);
                PrintStream printStream2 = System.err;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Error binding monitor port ");
                stringBuilder2.append(ShutdownMonitor.this.port);
                stringBuilder2.append(": ");
                stringBuilder2.append(e.toString());
                printStream2.println(stringBuilder2.toString());
                ShutdownMonitor.this.serverSocket = null;
                ShutdownMonitor.this.debug(str3, Integer.valueOf(ShutdownMonitor.this.port));
                ShutdownMonitor.this.debug(str2, ShutdownMonitor.this.key);
                ShutdownMonitor.this.debug(str, ShutdownMonitor.this.serverSocket);
            } catch (Throwable th) {
                ShutdownMonitor.this.debug(str3, Integer.valueOf(ShutdownMonitor.this.port));
                ShutdownMonitor.this.debug(str2, ShutdownMonitor.this.key);
                ShutdownMonitor.this.debug(str, ShutdownMonitor.this.serverSocket);
            }
        }
    }

    public static ShutdownMonitor getInstance() {
        return Holder.instance;
    }

    private ShutdownMonitor() {
        Properties properties = System.getProperties();
        this.DEBUG = properties.containsKey("DEBUG");
        this.port = Integer.parseInt(properties.getProperty("STOP.PORT", "-1"));
        this.key = properties.getProperty("STOP.KEY", null);
        this.exitVm = true;
    }

    private void close(java.net.ServerSocket r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        if (r1 != 0) goto L_0x0003;
    L_0x0002:
        return;
    L_0x0003:
        r1.close();	 Catch:{ IOException -> 0x0006 }
    L_0x0006:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.ShutdownMonitor.close(java.net.ServerSocket):void");
    }

    private void close(java.net.Socket r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        if (r1 != 0) goto L_0x0003;
    L_0x0002:
        return;
    L_0x0003:
        r1.close();	 Catch:{ IOException -> 0x0006 }
    L_0x0006:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.ShutdownMonitor.close(java.net.Socket):void");
    }

    private void debug(String str, Object... objArr) {
        if (this.DEBUG) {
            PrintStream printStream = System.err;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[ShutdownMonitor] ");
            stringBuilder.append(str);
            stringBuilder.append("%n");
            printStream.printf(stringBuilder.toString(), objArr);
        }
    }

    private void debug(Throwable th) {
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
            if (this.thread != null) {
                if (this.thread.isAlive()) {
                    throw new IllegalStateException("ShutdownMonitorThread already started");
                }
            }
            this.exitVm = z;
        }
    }

    public void setKey(String str) {
        synchronized (this) {
            if (this.thread != null) {
                if (this.thread.isAlive()) {
                    throw new IllegalStateException("ShutdownMonitorThread already started");
                }
            }
            this.key = str;
        }
    }

    public void setPort(int i) {
        synchronized (this) {
            if (this.thread != null) {
                if (this.thread.isAlive()) {
                    throw new IllegalStateException("ShutdownMonitorThread already started");
                }
            }
            this.port = i;
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected void start() throws java.lang.Exception {
        /*
        r3 = this;
        monitor-enter(r3);
        r0 = r3.thread;	 Catch:{ all -> 0x0029 }
        if (r0 == 0) goto L_0x0019;
    L_0x0005:
        r0 = r3.thread;	 Catch:{ all -> 0x0029 }
        r0 = r0.isAlive();	 Catch:{ all -> 0x0029 }
        if (r0 == 0) goto L_0x0019;
    L_0x000d:
        r0 = java.lang.System.err;	 Catch:{ all -> 0x0029 }
        r1 = "ShutdownMonitorThread already started";
        r2 = 0;
        r2 = new java.lang.Object[r2];	 Catch:{ all -> 0x0029 }
        r0.printf(r1, r2);	 Catch:{ all -> 0x0029 }
        monitor-exit(r3);	 Catch:{ all -> 0x0029 }
        return;
    L_0x0019:
        r0 = new org.eclipse.jetty.server.ShutdownMonitor$ShutdownMonitorThread;	 Catch:{ all -> 0x0029 }
        r0.<init>();	 Catch:{ all -> 0x0029 }
        r3.thread = r0;	 Catch:{ all -> 0x0029 }
        r0 = r3.thread;	 Catch:{ all -> 0x0029 }
        monitor-exit(r3);	 Catch:{ all -> 0x0029 }
        if (r0 == 0) goto L_0x0028;
    L_0x0025:
        r0.start();
    L_0x0028:
        return;
    L_0x0029:
        r0 = move-exception;
        monitor-exit(r3);	 Catch:{ all -> 0x0029 }
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.ShutdownMonitor.start():void");
    }

    protected boolean isAlive() {
        boolean z;
        synchronized (this) {
            z = this.thread != null && this.thread.isAlive();
        }
        return z;
    }

    public String toString() {
        return String.format("%s[port=%d]", new Object[]{ShutdownMonitor.class.getName(), Integer.valueOf(this.port)});
    }
}
