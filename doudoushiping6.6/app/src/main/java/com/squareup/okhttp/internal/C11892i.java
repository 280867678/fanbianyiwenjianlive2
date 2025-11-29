package com.squareup.okhttp.internal;

import com.google.android.exoplayer2.C6011c;
import com.squareup.okhttp.internal.p331a.C11856k;
import com.squareup.okhttp.internal.spdy.C11897c;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import okio.AbstractC20204w;
import okio.ByteString;
import okio.C20173c;

/* renamed from: com.squareup.okhttp.internal.i */
/* loaded from: classes5.dex */
public final class C11892i {

    /* renamed from: a */
    public static final byte[] f40399a = new byte[0];

    /* renamed from: b */
    public static final String[] f40400b = new String[0];

    /* renamed from: c */
    public static final Charset f40401c = Charset.forName(C6011c.f17781i);

    /* renamed from: d */
    public static final Charset f40402d = Charset.forName("UTF-8");

    /* renamed from: e */
    private static final C11856k f40403e = new C11856k(0);

    private C11892i() {
    }

    /* renamed from: a */
    public static int m32357a(URI uri) {
        return m32361a(uri.getScheme(), uri.getPort());
    }

    /* renamed from: a */
    public static int m32356a(URL url) {
        return m32361a(url.getProtocol(), url.getPort());
    }

    /* renamed from: a */
    private static int m32361a(String str, int i) {
        return i != -1 ? i : m32362a(str);
    }

    /* renamed from: a */
    public static int m32362a(String str) {
        if ("http".equals(str)) {
            return 80;
        }
        return "https".equals(str) ? 443 : -1;
    }

    /* renamed from: a */
    public static void m32367a(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: a */
    public static boolean m32363a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    public static void m32366a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m32358a(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m32359a(ServerSocket serverSocket) {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m32365a(Closeable closeable, Closeable closeable2) throws IOException {
        Throwable th;
        try {
            closeable.close();
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            closeable2.close();
        } catch (Throwable th3) {
            th = th3;
            if (th == null) {
            }
        }
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            } else if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            } else if (th instanceof Error) {
                throw ((Error) th);
            } else {
                throw new AssertionError(th);
            }
        }
    }

    /* renamed from: a */
    public static void m32364a(File file) throws IOException {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    m32364a(file2);
                }
                if (!file2.delete()) {
                    throw new IOException("failed to delete file: " + file2);
                }
            }
            return;
        }
        throw new IOException("not a readable directory: " + file);
    }

    /* renamed from: a */
    public static boolean m32354a(AbstractC20204w wVar, int i) throws IOException {
        long nanoTime = System.nanoTime();
        C20173c cVar = new C20173c();
        while (TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime) < i) {
            if (wVar.mo345b(cVar, 2048L) == -1) {
                return true;
            }
            cVar.m7447x();
        }
        return false;
    }

    /* renamed from: b */
    public static String m32351b(String str) {
        try {
            return ByteString.m7513of(MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"))).hex();
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    /* renamed from: a */
    public static <T> List<T> m32355a(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    /* renamed from: a */
    public static <T> List<T> m32353a(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    /* renamed from: a */
    public static ThreadFactory m32360a(final String str, final boolean z) {
        return new ThreadFactory() { // from class: com.squareup.okhttp.internal.i.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, str);
                thread.setDaemon(z);
                return thread;
            }
        };
    }

    /* renamed from: a */
    public static List<C11897c> m32352a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length / 2);
        for (int i = 0; i < strArr.length; i += 2) {
            arrayList.add(new C11897c(strArr[i], strArr[i + 1]));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static C11856k m32368a() {
        return f40403e;
    }
}
