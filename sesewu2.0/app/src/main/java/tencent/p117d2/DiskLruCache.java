package tencent.p117d2;

import android.annotation.TargetApi;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import tencent.p583s1.outline;

/* renamed from: tencent.d2.a */
/* loaded from: classes.dex */
public final class DiskLruCache implements Closeable {

    /* renamed from: a */
    public final File f7156a;

    /* renamed from: b */
    public final File f7157b;

    /* renamed from: c */
    public final File f7158c;

    /* renamed from: d */
    public final File f7159d;

    /* renamed from: e */
    public final int f7160e;

    /* renamed from: f */
    public long f7161f;

    /* renamed from: g */
    public final int f7162g;

    /* renamed from: i */
    public Writer f7164i;

    /* renamed from: k */
    public int f7166k;

    /* renamed from: h */
    public long f7163h = 0;

    /* renamed from: j */
    public final LinkedHashMap<String, C1471d> f7165j = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: l */
    public long f7167l = 0;

    /* renamed from: m */
    public final ThreadPoolExecutor f7168m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC1469b(null));

    /* renamed from: n */
    public final Callable<Void> f7169n = new CallableC1468a();

    /* compiled from: DiskLruCache.java */
    /* renamed from: tencent.d2.a$a */
    /* loaded from: classes.dex */
    public class CallableC1468a implements Callable<Void> {
        public CallableC1468a() {
        }

        @Override // java.util.concurrent.Callable
        public Void call() {
            synchronized (DiskLruCache.this) {
                DiskLruCache aVar = DiskLruCache.this;
                if (aVar.f7164i == null) {
                    return null;
                }
                aVar.m9276p0();
                if (DiskLruCache.this.m9284a0()) {
                    DiskLruCache.this.m9278n0();
                    DiskLruCache.this.f7166k = 0;
                }
                return null;
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: tencent.d2.a$b */
    /* loaded from: classes.dex */
    public static final class ThreadFactoryC1469b implements ThreadFactory {
        public ThreadFactoryC1469b(CallableC1468a aVar) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: tencent.d2.a$c */
    /* loaded from: classes.dex */
    public final class C1470c {

        /* renamed from: a */
        public final C1471d f7170a;

        /* renamed from: b */
        public final boolean[] f7171b;

        /* renamed from: c */
        public boolean f7172c;

        public C1470c(C1471d dVar, CallableC1468a aVar) {
            this.f7170a = dVar;
            this.f7171b = dVar.f7177e ? null : new boolean[DiskLruCache.this.f7162g];
        }

        /* renamed from: a */
        public void m9273a() {
            DiskLruCache.m9283b(DiskLruCache.this, this, false);
        }

        /* renamed from: b */
        public File m9272b(int i) {
            File file;
            synchronized (DiskLruCache.this) {
                C1471d dVar = this.f7170a;
                if (dVar.f7178f == this) {
                    if (!dVar.f7177e) {
                        this.f7171b[i] = true;
                    }
                    file = dVar.f7176d[i];
                    DiskLruCache.this.f7156a.mkdirs();
                } else {
                    throw new IllegalStateException();
                }
            }
            return file;
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: tencent.d2.a$d */
    /* loaded from: classes.dex */
    public final class C1471d {

        /* renamed from: a */
        public final String f7173a;

        /* renamed from: b */
        public final long[] f7174b;

        /* renamed from: c */
        public File[] f7175c;

        /* renamed from: d */
        public File[] f7176d;

        /* renamed from: e */
        public boolean f7177e;

        /* renamed from: f */
        public C1470c f7178f;

        /* renamed from: g */
        public long f7179g;

        public C1471d(String str, CallableC1468a aVar) {
            this.f7173a = str;
            int i = DiskLruCache.this.f7162g;
            this.f7174b = new long[i];
            this.f7175c = new File[i];
            this.f7176d = new File[i];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i2 = 0; i2 < DiskLruCache.this.f7162g; i2++) {
                sb.append(i2);
                this.f7175c[i2] = new File(DiskLruCache.this.f7156a, sb.toString());
                sb.append(".tmp");
                this.f7176d[i2] = new File(DiskLruCache.this.f7156a, sb.toString());
                sb.setLength(length);
            }
        }

        /* renamed from: a */
        public String m9271a() {
            long[] jArr;
            StringBuilder sb = new StringBuilder();
            for (long j : this.f7174b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* renamed from: b */
        public final IOException m9270b(String[] strArr) {
            StringBuilder T = outline.m3646T("unexpected journal line: ");
            T.append(Arrays.toString(strArr));
            throw new IOException(T.toString());
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: tencent.d2.a$e */
    /* loaded from: classes.dex */
    public final class C1472e {

        /* renamed from: a */
        public final File[] f7180a;

        public C1472e(DiskLruCache aVar, String str, long j, File[] fileArr, long[] jArr, CallableC1468a aVar2) {
            this.f7180a = fileArr;
        }
    }

    public DiskLruCache(File file, int i, int i2, long j) {
        this.f7156a = file;
        this.f7160e = i;
        this.f7157b = new File(file, "journal");
        this.f7158c = new File(file, "journal.tmp");
        this.f7159d = new File(file, "journal.bkp");
        this.f7162g = i2;
        this.f7161f = j;
    }

    /* renamed from: Q */
    public static void m9288Q(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    /* renamed from: T */
    public static void m9286T(Writer writer) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* renamed from: b */
    public static void m9283b(DiskLruCache aVar, C1470c cVar, boolean z) {
        synchronized (aVar) {
            C1471d dVar = cVar.f7170a;
            if (dVar.f7178f == cVar) {
                if (z && !dVar.f7177e) {
                    for (int i = 0; i < aVar.f7162g; i++) {
                        if (!cVar.f7171b[i]) {
                            cVar.m9273a();
                            throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                        } else if (!dVar.f7176d[i].exists()) {
                            cVar.m9273a();
                            return;
                        }
                    }
                }
                for (int i2 = 0; i2 < aVar.f7162g; i2++) {
                    File file = dVar.f7176d[i2];
                    if (!z) {
                        m9288Q(file);
                    } else if (file.exists()) {
                        File file2 = dVar.f7175c[i2];
                        file.renameTo(file2);
                        long j = dVar.f7174b[i2];
                        long length = file2.length();
                        dVar.f7174b[i2] = length;
                        aVar.f7163h = (aVar.f7163h - j) + length;
                    }
                }
                aVar.f7166k++;
                dVar.f7178f = null;
                if (dVar.f7177e || z) {
                    dVar.f7177e = true;
                    aVar.f7164i.append((CharSequence) "CLEAN");
                    aVar.f7164i.append(' ');
                    aVar.f7164i.append((CharSequence) dVar.f7173a);
                    aVar.f7164i.append((CharSequence) dVar.m9271a());
                    aVar.f7164i.append('\n');
                    if (z) {
                        long j2 = aVar.f7167l;
                        aVar.f7167l = 1 + j2;
                        dVar.f7179g = j2;
                    }
                } else {
                    aVar.f7165j.remove(dVar.f7173a);
                    aVar.f7164i.append((CharSequence) "REMOVE");
                    aVar.f7164i.append(' ');
                    aVar.f7164i.append((CharSequence) dVar.f7173a);
                    aVar.f7164i.append('\n');
                }
                m9286T(aVar.f7164i);
                if (aVar.f7163h > aVar.f7161f || aVar.m9284a0()) {
                    aVar.f7168m.submit(aVar.f7169n);
                }
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: d0 */
    public static DiskLruCache m9282d0(File file, int i, int i2, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    m9277o0(file2, file3, false);
                }
            }
            DiskLruCache aVar = new DiskLruCache(file, i, i2, j);
            if (aVar.f7157b.exists()) {
                try {
                    aVar.m9280l0();
                    aVar.m9281k0();
                    return aVar;
                } catch (IOException e) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    aVar.close();
                    Util.m9267a(aVar.f7156a);
                }
            }
            file.mkdirs();
            DiskLruCache aVar2 = new DiskLruCache(file, i, i2, j);
            aVar2.m9278n0();
            return aVar2;
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    /* renamed from: o0 */
    public static void m9277o0(File file, File file2, boolean z) {
        if (z) {
            m9288Q(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    /* renamed from: s */
    public static void m9274s(Writer writer) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* renamed from: S */
    public C1470c m9287S(String str) {
        synchronized (this) {
            m9275q();
            C1471d dVar = this.f7165j.get(str);
            if (dVar == null) {
                dVar = new C1471d(str, null);
                this.f7165j.put(str, dVar);
            } else if (dVar.f7178f != null) {
                return null;
            }
            C1470c cVar = new C1470c(dVar, null);
            dVar.f7178f = cVar;
            this.f7164i.append((CharSequence) "DIRTY");
            this.f7164i.append(' ');
            this.f7164i.append((CharSequence) str);
            this.f7164i.append('\n');
            m9286T(this.f7164i);
            return cVar;
        }
    }

    /* renamed from: W */
    public synchronized C1472e m9285W(String str) {
        m9275q();
        C1471d dVar = this.f7165j.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f7177e) {
            return null;
        }
        for (File file : dVar.f7175c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f7166k++;
        this.f7164i.append((CharSequence) "READ");
        this.f7164i.append(' ');
        this.f7164i.append((CharSequence) str);
        this.f7164i.append('\n');
        if (m9284a0()) {
            this.f7168m.submit(this.f7169n);
        }
        return new C1472e(this, str, dVar.f7179g, dVar.f7175c, dVar.f7174b, null);
    }

    /* renamed from: a0 */
    public final boolean m9284a0() {
        int i = this.f7166k;
        return i >= 2000 && i >= this.f7165j.size();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f7164i != null) {
            Iterator it = new ArrayList(this.f7165j.values()).iterator();
            while (it.hasNext()) {
                C1470c cVar = ((C1471d) it.next()).f7178f;
                if (cVar != null) {
                    cVar.m9273a();
                }
            }
            m9276p0();
            m9274s(this.f7164i);
            this.f7164i = null;
        }
    }

    /* renamed from: k0 */
    public final void m9281k0() {
        m9288Q(this.f7158c);
        Iterator<C1471d> it = this.f7165j.values().iterator();
        while (it.hasNext()) {
            C1471d next = it.next();
            int i = 0;
            if (next.f7178f == null) {
                while (i < this.f7162g) {
                    this.f7163h += next.f7174b[i];
                    i++;
                }
            } else {
                next.f7178f = null;
                while (i < this.f7162g) {
                    m9288Q(next.f7175c[i]);
                    m9288Q(next.f7176d[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: l0 */
    public final void m9280l0() {
        StrictLineReader bVar = new StrictLineReader(new FileInputStream(this.f7157b), Util.f7186a);
        try {
            String q = bVar.m9268q();
            String q2 = bVar.m9268q();
            String q3 = bVar.m9268q();
            String q4 = bVar.m9268q();
            String q5 = bVar.m9268q();
            if (!"libcore.io.DiskLruCache".equals(q) || !"1".equals(q2) || !Integer.toString(this.f7160e).equals(q3) || !Integer.toString(this.f7162g).equals(q4) || !"".equals(q5)) {
                throw new IOException("unexpected journal header: [" + q + ", " + q2 + ", " + q4 + ", " + q5 + "]");
            }
            boolean z = false;
            int i = 0;
            while (true) {
                try {
                    m9279m0(bVar.m9268q());
                    i++;
                } catch (EOFException unused) {
                    this.f7166k = i - this.f7165j.size();
                    if (bVar.f7185e == -1) {
                        z = true;
                    }
                    if (z) {
                        m9278n0();
                    } else {
                        this.f7164i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f7157b, true), Util.f7186a));
                    }
                    try {
                        bVar.close();
                        return;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                bVar.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    /* renamed from: m0 */
    public final void m9279m0(String str) {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                str2 = str.substring(i);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.f7165j.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            C1471d dVar = this.f7165j.get(str2);
            if (dVar == null) {
                dVar = new C1471d(str2, null);
                this.f7165j.put(str2, dVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                dVar.f7177e = true;
                dVar.f7178f = null;
                if (split.length == DiskLruCache.this.f7162g) {
                    for (int i2 = 0; i2 < split.length; i2++) {
                        try {
                            dVar.f7174b[i2] = Long.parseLong(split[i2]);
                        } catch (NumberFormatException unused) {
                            dVar.m9270b(split);
                            throw null;
                        }
                    }
                    return;
                }
                dVar.m9270b(split);
                throw null;
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f7178f = new C1470c(dVar, null);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                throw new IOException(outline.m3662D("unexpected journal line: ", str));
            }
        } else {
            throw new IOException(outline.m3662D("unexpected journal line: ", str));
        }
    }

    /* renamed from: n0 */
    public final synchronized void m9278n0() {
        Writer writer = this.f7164i;
        if (writer != null) {
            m9274s(writer);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f7158c), Util.f7186a));
        bufferedWriter.write("libcore.io.DiskLruCache");
        bufferedWriter.write("\n");
        bufferedWriter.write("1");
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f7160e));
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f7162g));
        bufferedWriter.write("\n");
        bufferedWriter.write("\n");
        for (C1471d dVar : this.f7165j.values()) {
            if (dVar.f7178f != null) {
                bufferedWriter.write("DIRTY " + dVar.f7173a + '\n');
            } else {
                bufferedWriter.write("CLEAN " + dVar.f7173a + dVar.m9271a() + '\n');
            }
        }
        m9274s(bufferedWriter);
        if (this.f7157b.exists()) {
            m9277o0(this.f7157b, this.f7159d, true);
        }
        m9277o0(this.f7158c, this.f7157b, false);
        this.f7159d.delete();
        this.f7164i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f7157b, true), Util.f7186a));
    }

    /* renamed from: p0 */
    public final void m9276p0() {
        while (this.f7163h > this.f7161f) {
            String key = this.f7165j.entrySet().iterator().next().getKey();
            synchronized (this) {
                m9275q();
                C1471d dVar = this.f7165j.get(key);
                if (dVar != null && dVar.f7178f == null) {
                    for (int i = 0; i < this.f7162g; i++) {
                        File file = dVar.f7175c[i];
                        if (file.exists() && !file.delete()) {
                            throw new IOException("failed to delete " + file);
                        }
                        long j = this.f7163h;
                        long[] jArr = dVar.f7174b;
                        this.f7163h = j - jArr[i];
                        jArr[i] = 0;
                    }
                    this.f7166k++;
                    this.f7164i.append((CharSequence) "REMOVE");
                    this.f7164i.append(' ');
                    this.f7164i.append((CharSequence) key);
                    this.f7164i.append('\n');
                    this.f7165j.remove(key);
                    if (m9284a0()) {
                        this.f7168m.submit(this.f7169n);
                    }
                }
            }
        }
    }

    /* renamed from: q */
    public final void m9275q() {
        if (this.f7164i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }
}
