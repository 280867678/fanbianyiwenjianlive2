package com.tencent.smtt.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;

public class k implements Runnable {
    public static String a = "TBSFileLock";
    private static Object f = new Object();
    private static Object g = new Object();
    private static HashMap<k, Object> h;
    private static Handler i;
    File b = null;
    RandomAccessFile c = null;
    FileLock d = null;
    long e = 0;

    public k(File file, String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(".");
        stringBuilder.append(str);
        stringBuilder.append(".lock");
        this.b = new File(file, stringBuilder.toString());
    }

    Handler a() {
        if (i == null) {
            synchronized (k.class) {
                if (i == null) {
                    HandlerThread handlerThread = new HandlerThread("QBFileLock.Thread");
                    handlerThread.start();
                    i = new Handler(handlerThread.getLooper());
                }
            }
        }
        return i;
    }

    public synchronized void a(boolean z) {
        String str = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(">>> release lock: ");
        stringBuilder.append(this.b.getName());
        Log.d(str, stringBuilder.toString());
        if (this.d != null) {
            try {
                this.d.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.d = null;
        }
        if (this.c != null) {
            try {
                this.c.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.c = null;
        }
        if (i != null && this.e > 0) {
            i.removeCallbacks(this);
        }
        if (z) {
            d();
        }
    }

    public synchronized void b() {
        try {
            this.c = new RandomAccessFile(this.b, "rw");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.c != null) {
            FileChannel channel = this.c.getChannel();
            if (channel != null) {
                if (this.e > 0) {
                    a().postDelayed(this, this.e);
                }
                FileLock fileLock = null;
                long currentTimeMillis = System.currentTimeMillis();
                do {
                    try {
                        fileLock = channel.lock();
                        if (fileLock != null) {
                            break;
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        Log.d(a, ">>> lock failed, sleep...");
                    }
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e3) {
                        e3.printStackTrace();
                    }
                } while (Math.abs(System.currentTimeMillis() - currentTimeMillis) < 1000);
                Log.d(a, ">>> lock timeout, quit...");
                this.d = fileLock;
                String str = a;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(">>> lock [");
                stringBuilder.append(this.b.getName());
                stringBuilder.append("] cost: ");
                stringBuilder.append(System.currentTimeMillis() - currentTimeMillis);
                Log.d(str, stringBuilder.toString());
            }
        }
        if (this.d != null) {
            c();
        }
    }

    void c() {
        synchronized (g) {
            if (h == null) {
                h = new HashMap();
            }
            h.put(this, f);
        }
    }

    void d() {
        synchronized (g) {
            if (h == null) {
                return;
            }
            h.remove(this);
        }
    }

    public void e() {
        a(true);
    }

    public void run() {
        Log.d(a, ">>> releaseLock on TimeOut");
        e();
    }
}
