package com.bumptech.glide.p287n;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import com.umeng.commonsdk.statistics.SdkVersion;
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

/* renamed from: com.bumptech.glide.n.a */
/* loaded from: classes.dex */
public final class C3878a implements Closeable {

    /* renamed from: a */
    private final File f14741a;

    /* renamed from: b */
    private final File f14742b;

    /* renamed from: c */
    private final File f14743c;

    /* renamed from: d */
    private final File f14744d;

    /* renamed from: e */
    private final int f14745e;

    /* renamed from: f */
    private long f14746f;

    /* renamed from: g */
    private final int f14747g;

    /* renamed from: i */
    private Writer f14749i;

    /* renamed from: k */
    private int f14751k;

    /* renamed from: h */
    private long f14748h = 0;

    /* renamed from: j */
    private final LinkedHashMap<String, C3882d> f14750j = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: l */
    private long f14752l = 0;

    /* renamed from: m */
    final ThreadPoolExecutor f14753m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC3880b(null));

    /* renamed from: n */
    private final Callable<Void> f14754n = new CallableC3879a();

    /* renamed from: com.bumptech.glide.n.a$a */
    /* loaded from: classes.dex */
    public class CallableC3879a implements Callable<Void> {
        CallableC3879a() {
            C3878a.this = r1;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            synchronized (C3878a.this) {
                if (C3878a.this.f14749i == null) {
                    return null;
                }
                C3878a.this.m13233X();
                if (C3878a.this.m13241P()) {
                    C3878a.this.m13236U();
                    C3878a.this.f14751k = 0;
                }
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.n.a$b */
    /* loaded from: classes.dex */
    public static final class ThreadFactoryC3880b implements ThreadFactory {
        private ThreadFactoryC3880b() {
        }

        /* synthetic */ ThreadFactoryC3880b(CallableC3879a callableC3879a) {
            this();
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    /* renamed from: com.bumptech.glide.n.a$c */
    /* loaded from: classes.dex */
    public final class C3881c {

        /* renamed from: a */
        private final C3882d f14756a;

        /* renamed from: b */
        private final boolean[] f14757b;

        /* renamed from: c */
        private boolean f14758c;

        private C3881c(C3882d c3882d) {
            C3878a.this = r1;
            this.f14756a = c3882d;
            this.f14757b = c3882d.f14764e ? null : new boolean[r1.f14747g];
        }

        /* synthetic */ C3881c(C3878a c3878a, C3882d c3882d, CallableC3879a callableC3879a) {
            this(c3882d);
        }

        /* renamed from: a */
        public void m13228a() {
            C3878a.this.m13248I(this, false);
        }

        /* renamed from: b */
        public void m13227b() {
            if (!this.f14758c) {
                try {
                    m13228a();
                } catch (IOException unused) {
                }
            }
        }

        /* renamed from: e */
        public void m13224e() {
            C3878a.this.m13248I(this, true);
            this.f14758c = true;
        }

        /* renamed from: f */
        public File m13223f(int i) {
            File m13212k;
            synchronized (C3878a.this) {
                if (this.f14756a.f14765f != this) {
                    throw new IllegalStateException();
                }
                if (!this.f14756a.f14764e) {
                    this.f14757b[i] = true;
                }
                m13212k = this.f14756a.m13212k(i);
                C3878a.this.f14741a.mkdirs();
            }
            return m13212k;
        }
    }

    /* renamed from: com.bumptech.glide.n.a$d */
    /* loaded from: classes.dex */
    public final class C3882d {

        /* renamed from: a */
        private final String f14760a;

        /* renamed from: b */
        private final long[] f14761b;

        /* renamed from: c */
        File[] f14762c;

        /* renamed from: d */
        File[] f14763d;

        /* renamed from: e */
        private boolean f14764e;

        /* renamed from: f */
        private C3881c f14765f;

        /* renamed from: g */
        private long f14766g;

        private C3882d(String str) {
            C3878a.this = r7;
            this.f14760a = str;
            this.f14761b = new long[r7.f14747g];
            this.f14762c = new File[r7.f14747g];
            this.f14763d = new File[r7.f14747g];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < r7.f14747g; i++) {
                sb.append(i);
                this.f14762c[i] = new File(r7.f14741a, sb.toString());
                sb.append(".tmp");
                this.f14763d[i] = new File(r7.f14741a, sb.toString());
                sb.setLength(length);
            }
        }

        /* synthetic */ C3882d(C3878a c3878a, String str, CallableC3879a callableC3879a) {
            this(str);
        }

        /* renamed from: m */
        private IOException m13210m(String[] strArr) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: n */
        public void m13209n(String[] strArr) {
            if (strArr.length == C3878a.this.f14747g) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.f14761b[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw m13210m(strArr);
                    }
                }
                return;
            }
            throw m13210m(strArr);
        }

        /* renamed from: j */
        public File m13213j(int i) {
            return this.f14762c[i];
        }

        /* renamed from: k */
        public File m13212k(int i) {
            return this.f14763d[i];
        }

        /* renamed from: l */
        public String m13211l() {
            long[] jArr;
            StringBuilder sb = new StringBuilder();
            for (long j : this.f14761b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }
    }

    /* renamed from: com.bumptech.glide.n.a$e */
    /* loaded from: classes.dex */
    public final class C3883e {

        /* renamed from: a */
        private final String f14768a;

        /* renamed from: b */
        private final long f14769b;

        /* renamed from: c */
        private final long[] f14770c;

        /* renamed from: d */
        private final File[] f14771d;

        private C3883e(String str, long j, File[] fileArr, long[] jArr) {
            C3878a.this = r1;
            this.f14768a = str;
            this.f14769b = j;
            this.f14771d = fileArr;
            this.f14770c = jArr;
        }

        /* synthetic */ C3883e(C3878a c3878a, String str, long j, File[] fileArr, long[] jArr, CallableC3879a callableC3879a) {
            this(str, j, fileArr, jArr);
        }

        /* renamed from: a */
        public File m13208a(int i) {
            return this.f14771d[i];
        }
    }

    private C3878a(File file, int i, int i2, long j) {
        this.f14741a = file;
        this.f14745e = i;
        this.f14742b = new File(file, "journal");
        this.f14743c = new File(file, "journal.tmp");
        this.f14744d = new File(file, "journal.bkp");
        this.f14747g = i2;
        this.f14746f = j;
    }

    /* renamed from: G */
    private void m13250G() {
        if (this.f14749i != null) {
            return;
        }
        throw new IllegalStateException("cache is closed");
    }

    @TargetApi(26)
    /* renamed from: H */
    private static void m13249H(Writer writer) {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* renamed from: I */
    public synchronized void m13248I(C3881c c3881c, boolean z) {
        C3882d c3882d = c3881c.f14756a;
        if (c3882d.f14765f == c3881c) {
            if (z && !c3882d.f14764e) {
                for (int i = 0; i < this.f14747g; i++) {
                    if (!c3881c.f14757b[i]) {
                        c3881c.m13228a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!c3882d.m13212k(i).exists()) {
                        c3881c.m13228a();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.f14747g; i2++) {
                File m13212k = c3882d.m13212k(i2);
                if (!z) {
                    m13246K(m13212k);
                } else if (m13212k.exists()) {
                    File m13213j = c3882d.m13213j(i2);
                    m13212k.renameTo(m13213j);
                    long j = c3882d.f14761b[i2];
                    long length = m13213j.length();
                    c3882d.f14761b[i2] = length;
                    this.f14748h = (this.f14748h - j) + length;
                }
            }
            this.f14751k++;
            c3882d.f14765f = null;
            if (c3882d.f14764e || z) {
                c3882d.f14764e = true;
                this.f14749i.append((CharSequence) "CLEAN");
                this.f14749i.append(' ');
                this.f14749i.append((CharSequence) c3882d.f14760a);
                this.f14749i.append((CharSequence) c3882d.m13211l());
                this.f14749i.append('\n');
                if (z) {
                    long j2 = this.f14752l;
                    this.f14752l = 1 + j2;
                    c3882d.f14766g = j2;
                }
            } else {
                this.f14750j.remove(c3882d.f14760a);
                this.f14749i.append((CharSequence) "REMOVE");
                this.f14749i.append(' ');
                this.f14749i.append((CharSequence) c3882d.f14760a);
                this.f14749i.append('\n');
            }
            m13243N(this.f14749i);
            if (this.f14748h > this.f14746f || m13241P()) {
                this.f14753m.submit(this.f14754n);
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: K */
    private static void m13246K(File file) {
        if (!file.exists() || file.delete()) {
            return;
        }
        throw new IOException();
    }

    /* renamed from: M */
    private synchronized C3881c m13244M(String str, long j) {
        m13250G();
        C3882d c3882d = this.f14750j.get(str);
        if (j == -1 || (c3882d != null && c3882d.f14766g == j)) {
            if (c3882d == null) {
                c3882d = new C3882d(this, str, null);
                this.f14750j.put(str, c3882d);
            } else if (c3882d.f14765f != null) {
                return null;
            }
            C3881c c3881c = new C3881c(this, c3882d, null);
            c3882d.f14765f = c3881c;
            this.f14749i.append((CharSequence) "DIRTY");
            this.f14749i.append(' ');
            this.f14749i.append((CharSequence) str);
            this.f14749i.append('\n');
            m13243N(this.f14749i);
            return c3881c;
        }
        return null;
    }

    @TargetApi(26)
    /* renamed from: N */
    private static void m13243N(Writer writer) {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* renamed from: P */
    public boolean m13241P() {
        int i = this.f14751k;
        return i >= 2000 && i >= this.f14750j.size();
    }

    /* renamed from: Q */
    public static C3878a m13240Q(File file, int i, int i2, long j) {
        if (j > 0) {
            if (i2 <= 0) {
                throw new IllegalArgumentException("valueCount <= 0");
            }
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    m13234W(file2, file3, false);
                }
            }
            C3878a c3878a = new C3878a(file, i, i2, j);
            if (c3878a.f14742b.exists()) {
                try {
                    c3878a.m13238S();
                    c3878a.m13239R();
                    return c3878a;
                } catch (IOException e) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    c3878a.m13247J();
                }
            }
            file.mkdirs();
            C3878a c3878a2 = new C3878a(file, i, i2, j);
            c3878a2.m13236U();
            return c3878a2;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /* renamed from: R */
    private void m13239R() {
        m13246K(this.f14743c);
        Iterator<C3882d> it = this.f14750j.values().iterator();
        while (it.hasNext()) {
            C3882d next = it.next();
            int i = 0;
            if (next.f14765f == null) {
                while (i < this.f14747g) {
                    this.f14748h += next.f14761b[i];
                    i++;
                }
            } else {
                next.f14765f = null;
                while (i < this.f14747g) {
                    m13246K(next.m13213j(i));
                    m13246K(next.m13212k(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: S */
    private void m13238S() {
        C3884b c3884b = new C3884b(new FileInputStream(this.f14742b), C3886c.f14779a);
        try {
            String m13207B = c3884b.m13207B();
            String m13207B2 = c3884b.m13207B();
            String m13207B3 = c3884b.m13207B();
            String m13207B4 = c3884b.m13207B();
            String m13207B5 = c3884b.m13207B();
            if (!"libcore.io.DiskLruCache".equals(m13207B) || !SdkVersion.MINI_VERSION.equals(m13207B2) || !Integer.toString(this.f14745e).equals(m13207B3) || !Integer.toString(this.f14747g).equals(m13207B4) || !"".equals(m13207B5)) {
                throw new IOException("unexpected journal header: [" + m13207B + ", " + m13207B2 + ", " + m13207B4 + ", " + m13207B5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m13237T(c3884b.m13207B());
                    i++;
                } catch (EOFException unused) {
                    this.f14751k = i - this.f14750j.size();
                    if (c3884b.m13204l()) {
                        m13236U();
                    } else {
                        this.f14749i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f14742b, true), C3886c.f14779a));
                    }
                    C3886c.m13203a(c3884b);
                    return;
                }
            }
        } catch (Throwable th) {
            C3886c.m13203a(c3884b);
            throw th;
        }
    }

    /* renamed from: T */
    private void m13237T(String str) {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = indexOf + 1;
        int indexOf2 = str.indexOf(32, i);
        if (indexOf2 == -1) {
            substring = str.substring(i);
            if (indexOf == 6 && str.startsWith("REMOVE")) {
                this.f14750j.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i, indexOf2);
        }
        C3882d c3882d = this.f14750j.get(substring);
        if (c3882d == null) {
            c3882d = new C3882d(this, substring, null);
            this.f14750j.put(substring, c3882d);
        }
        if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
            String[] split = str.substring(indexOf2 + 1).split(" ");
            c3882d.f14764e = true;
            c3882d.f14765f = null;
            c3882d.m13209n(split);
        } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
            c3882d.f14765f = new C3881c(this, c3882d, null);
        } else if (indexOf2 == -1 && indexOf == 4 && str.startsWith("READ")) {
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    /* renamed from: U */
    public synchronized void m13236U() {
        Writer writer = this.f14749i;
        if (writer != null) {
            m13249H(writer);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f14743c), C3886c.f14779a));
        bufferedWriter.write("libcore.io.DiskLruCache");
        bufferedWriter.write("\n");
        bufferedWriter.write(SdkVersion.MINI_VERSION);
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f14745e));
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f14747g));
        bufferedWriter.write("\n");
        bufferedWriter.write("\n");
        for (C3882d c3882d : this.f14750j.values()) {
            bufferedWriter.write(c3882d.f14765f != null ? "DIRTY " + c3882d.f14760a + '\n' : "CLEAN " + c3882d.f14760a + c3882d.m13211l() + '\n');
        }
        m13249H(bufferedWriter);
        if (this.f14742b.exists()) {
            m13234W(this.f14742b, this.f14744d, true);
        }
        m13234W(this.f14743c, this.f14742b, false);
        this.f14744d.delete();
        this.f14749i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f14742b, true), C3886c.f14779a));
    }

    /* renamed from: W */
    private static void m13234W(File file, File file2, boolean z) {
        if (z) {
            m13246K(file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        throw new IOException();
    }

    /* renamed from: X */
    public void m13233X() {
        while (this.f14748h > this.f14746f) {
            m13235V(this.f14750j.entrySet().iterator().next().getKey());
        }
    }

    /* renamed from: J */
    public void m13247J() {
        close();
        C3886c.m13202b(this.f14741a);
    }

    /* renamed from: L */
    public C3881c m13245L(String str) {
        return m13244M(str, -1L);
    }

    /* renamed from: O */
    public synchronized C3883e m13242O(String str) {
        m13250G();
        C3882d c3882d = this.f14750j.get(str);
        if (c3882d == null) {
            return null;
        }
        if (!c3882d.f14764e) {
            return null;
        }
        for (File file : c3882d.f14762c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f14751k++;
        this.f14749i.append((CharSequence) "READ");
        this.f14749i.append(' ');
        this.f14749i.append((CharSequence) str);
        this.f14749i.append('\n');
        if (m13241P()) {
            this.f14753m.submit(this.f14754n);
        }
        return new C3883e(this, str, c3882d.f14766g, c3882d.f14762c, c3882d.f14761b, null);
    }

    /* renamed from: V */
    public synchronized boolean m13235V(String str) {
        m13250G();
        C3882d c3882d = this.f14750j.get(str);
        if (c3882d != null && c3882d.f14765f == null) {
            for (int i = 0; i < this.f14747g; i++) {
                File m13213j = c3882d.m13213j(i);
                if (m13213j.exists() && !m13213j.delete()) {
                    throw new IOException("failed to delete " + m13213j);
                }
                this.f14748h -= c3882d.f14761b[i];
                c3882d.f14761b[i] = 0;
            }
            this.f14751k++;
            this.f14749i.append((CharSequence) "REMOVE");
            this.f14749i.append(' ');
            this.f14749i.append((CharSequence) str);
            this.f14749i.append('\n');
            this.f14750j.remove(str);
            if (m13241P()) {
                this.f14753m.submit(this.f14754n);
            }
            return true;
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f14749i == null) {
            return;
        }
        Iterator it = new ArrayList(this.f14750j.values()).iterator();
        while (it.hasNext()) {
            C3882d c3882d = (C3882d) it.next();
            if (c3882d.f14765f != null) {
                c3882d.f14765f.m13228a();
            }
        }
        m13233X();
        m13249H(this.f14749i);
        this.f14749i = null;
    }
}
