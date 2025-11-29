package com.bumptech.glide.p288n;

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
public final class C3860a implements Closeable {

    /* renamed from: a */
    private final File f14735a;

    /* renamed from: b */
    private final File f14736b;

    /* renamed from: c */
    private final File f14737c;

    /* renamed from: d */
    private final File f14738d;

    /* renamed from: e */
    private final int f14739e;

    /* renamed from: f */
    private long f14740f;

    /* renamed from: g */
    private final int f14741g;

    /* renamed from: i */
    private Writer f14743i;

    /* renamed from: k */
    private int f14745k;

    /* renamed from: h */
    private long f14742h = 0;

    /* renamed from: j */
    private final LinkedHashMap<String, C3864d> f14744j = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: l */
    private long f14746l = 0;

    /* renamed from: m */
    final ThreadPoolExecutor f14747m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC3862b(null));

    /* renamed from: n */
    private final Callable<Void> f14748n = new CallableC3861a();

    /* renamed from: com.bumptech.glide.n.a$a */
    /* loaded from: classes.dex */
    public class CallableC3861a implements Callable<Void> {
        CallableC3861a() {
            C3860a.this = r1;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            synchronized (C3860a.this) {
                if (C3860a.this.f14743i == null) {
                    return null;
                }
                C3860a.this.m17066X();
                if (C3860a.this.m17059P()) {
                    C3860a.this.m17064U();
                    C3860a.this.f14745k = 0;
                }
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.n.a$b */
    /* loaded from: classes.dex */
    public static final class ThreadFactoryC3862b implements ThreadFactory {
        private ThreadFactoryC3862b() {
        }

        /* synthetic */ ThreadFactoryC3862b(CallableC3861a callableC3861a) {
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
    public final class C3863c {

        /* renamed from: a */
        private final C3864d f14750a;

        /* renamed from: b */
        private final boolean[] f14751b;

        /* renamed from: c */
        private boolean f14752c;

        private C3863c(C3864d c3864d) {
            C3860a.this = r1;
            this.f14750a = c3864d;
            this.f14751b = c3864d.f14758e ? null : new boolean[r1.f14741g];
        }

        /* synthetic */ C3863c(C3860a c3860a, C3864d c3864d, CallableC3861a callableC3861a) {
            this(c3864d);
        }

        /* renamed from: a */
        public void mo13557a() {
            C3860a.this.m17055I(this, false);
        }

        /* renamed from: b */
        public void mo13558b() {
            if (!this.f14752c) {
                try {
                    mo13557a();
                } catch (IOException unused) {
                }
            }
        }

        /* renamed from: e */
        public void mo13559e() {
            C3860a.this.m17055I(this, true);
            this.f14752c = true;
        }

        /* renamed from: f */
        public File mo13560f(int i) {
            File mo13562k;
            synchronized (C3860a.this) {
                if (this.f14750a.f14759f != this) {
                    throw new IllegalStateException();
                }
                if (!this.f14750a.f14758e) {
                    this.f14751b[i] = true;
                }
                mo13562k = this.f14750a.mo13562k(i);
                C3860a.this.f14735a.mkdirs();
            }
            return mo13562k;
        }
    }

    /* renamed from: com.bumptech.glide.n.a$d */
    /* loaded from: classes.dex */
    public final class C3864d {

        /* renamed from: a */
        private final String f14754a;

        /* renamed from: b */
        private final long[] f14755b;

        /* renamed from: c */
        File[] f14756c;

        /* renamed from: d */
        File[] f14757d;

        /* renamed from: e */
        private boolean f14758e;

        /* renamed from: f */
        private C3863c f14759f;

        /* renamed from: g */
        private long f14760g;

        private C3864d(String str) {
            C3860a.this = r7;
            this.f14754a = str;
            this.f14755b = new long[r7.f14741g];
            this.f14756c = new File[r7.f14741g];
            this.f14757d = new File[r7.f14741g];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < r7.f14741g; i++) {
                sb.append(i);
                this.f14756c[i] = new File(r7.f14735a, sb.toString());
                sb.append(".tmp");
                this.f14757d[i] = new File(r7.f14735a, sb.toString());
                sb.setLength(length);
            }
        }

        /* synthetic */ C3864d(C3860a c3860a, String str, CallableC3861a callableC3861a) {
            this(str);
        }

        /* renamed from: m */
        private IOException m17090m(String[] strArr) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: n */
        public void m17091n(String[] strArr) {
            if (strArr.length == C3860a.this.f14741g) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.f14755b[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw m17090m(strArr);
                    }
                }
                return;
            }
            throw m17090m(strArr);
        }

        /* renamed from: j */
        public File mo13561j(int i) {
            return this.f14756c[i];
        }

        /* renamed from: k */
        public File mo13562k(int i) {
            return this.f14757d[i];
        }

        /* renamed from: l */
        public String mo13563l() {
            long[] jArr;
            StringBuilder sb = new StringBuilder();
            for (long j : this.f14755b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }
    }

    /* renamed from: com.bumptech.glide.n.a$e */
    /* loaded from: classes.dex */
    public final class C3865e {

        /* renamed from: a */
        private final String f14762a;

        /* renamed from: b */
        private final long f14763b;

        /* renamed from: c */
        private final long[] f14764c;

        /* renamed from: d */
        private final File[] f14765d;

        private C3865e(String str, long j, File[] fileArr, long[] jArr) {
            C3860a.this = r1;
            this.f14762a = str;
            this.f14763b = j;
            this.f14765d = fileArr;
            this.f14764c = jArr;
        }

        /* synthetic */ C3865e(C3860a c3860a, String str, long j, File[] fileArr, long[] jArr, CallableC3861a callableC3861a) {
            this(str, j, fileArr, jArr);
        }

        /* renamed from: a */
        public File mo13564a(int i) {
            return this.f14765d[i];
        }
    }

    private C3860a(File file, int i, int i2, long j) {
        this.f14735a = file;
        this.f14739e = i;
        this.f14736b = new File(file, "journal");
        this.f14737c = new File(file, "journal.tmp");
        this.f14738d = new File(file, "journal.bkp");
        this.f14741g = i2;
        this.f14740f = j;
    }

    /* renamed from: G */
    private void m17053G() {
        if (this.f14743i != null) {
            return;
        }
        throw new IllegalStateException("cache is closed");
    }

    @TargetApi(26)
    /* renamed from: H */
    private static void m17054H(Writer writer) {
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
    public synchronized void m17055I(C3863c c3863c, boolean z) {
        C3864d c3864d = c3863c.f14750a;
        if (c3864d.f14759f == c3863c) {
            if (z && !c3864d.f14758e) {
                for (int i = 0; i < this.f14741g; i++) {
                    if (!c3863c.f14751b[i]) {
                        c3863c.mo13557a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!c3864d.mo13562k(i).exists()) {
                        c3863c.mo13557a();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.f14741g; i2++) {
                File mo13562k = c3864d.mo13562k(i2);
                if (!z) {
                    m17056K(mo13562k);
                } else if (mo13562k.exists()) {
                    File mo13561j = c3864d.mo13561j(i2);
                    mo13562k.renameTo(mo13561j);
                    long j = c3864d.f14755b[i2];
                    long length = mo13561j.length();
                    c3864d.f14755b[i2] = length;
                    this.f14742h = (this.f14742h - j) + length;
                }
            }
            this.f14745k++;
            c3864d.f14759f = null;
            if (c3864d.f14758e || z) {
                c3864d.f14758e = true;
                this.f14743i.append((CharSequence) "CLEAN");
                this.f14743i.append(' ');
                this.f14743i.append((CharSequence) c3864d.f14754a);
                this.f14743i.append((CharSequence) c3864d.mo13563l());
                this.f14743i.append('\n');
                if (z) {
                    long j2 = this.f14746l;
                    this.f14746l = 1 + j2;
                    c3864d.f14760g = j2;
                }
            } else {
                this.f14744j.remove(c3864d.f14754a);
                this.f14743i.append((CharSequence) "REMOVE");
                this.f14743i.append(' ');
                this.f14743i.append((CharSequence) c3864d.f14754a);
                this.f14743i.append('\n');
            }
            m17058N(this.f14743i);
            if (this.f14742h > this.f14740f || m17059P()) {
                this.f14747m.submit(this.f14748n);
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: K */
    private static void m17056K(File file) {
        if (!file.exists() || file.delete()) {
            return;
        }
        throw new IOException();
    }

    /* renamed from: M */
    private synchronized C3863c m17057M(String str, long j) {
        m17053G();
        C3864d c3864d = this.f14744j.get(str);
        if (j == -1 || (c3864d != null && c3864d.f14760g == j)) {
            if (c3864d == null) {
                c3864d = new C3864d(this, str, null);
                this.f14744j.put(str, c3864d);
            } else if (c3864d.f14759f != null) {
                return null;
            }
            C3863c c3863c = new C3863c(this, c3864d, null);
            c3864d.f14759f = c3863c;
            this.f14743i.append((CharSequence) "DIRTY");
            this.f14743i.append(' ');
            this.f14743i.append((CharSequence) str);
            this.f14743i.append('\n');
            m17058N(this.f14743i);
            return c3863c;
        }
        return null;
    }

    @TargetApi(26)
    /* renamed from: N */
    private static void m17058N(Writer writer) {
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
    public boolean m17059P() {
        int i = this.f14745k;
        return i >= 2000 && i >= this.f14744j.size();
    }

    /* renamed from: Q */
    public static C3860a m17060Q(File file, int i, int i2, long j) {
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
                    m17065W(file2, file3, false);
                }
            }
            C3860a c3860a = new C3860a(file, i, i2, j);
            if (c3860a.f14736b.exists()) {
                try {
                    c3860a.m17062S();
                    c3860a.m17061R();
                    return c3860a;
                } catch (IOException e) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    c3860a.mo13549J();
                }
            }
            file.mkdirs();
            C3860a c3860a2 = new C3860a(file, i, i2, j);
            c3860a2.m17064U();
            return c3860a2;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /* renamed from: R */
    private void m17061R() {
        m17056K(this.f14737c);
        Iterator<C3864d> it = this.f14744j.values().iterator();
        while (it.hasNext()) {
            C3864d next = it.next();
            int i = 0;
            if (next.f14759f == null) {
                while (i < this.f14741g) {
                    this.f14742h += next.f14755b[i];
                    i++;
                }
            } else {
                next.f14759f = null;
                while (i < this.f14741g) {
                    m17056K(next.mo13561j(i));
                    m17056K(next.mo13562k(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: S */
    private void m17062S() {
        C3866b c3866b = new C3866b(new FileInputStream(this.f14736b), C3868c.f14773a);
        try {
            String mo13565B = c3866b.mo13565B();
            String mo13565B2 = c3866b.mo13565B();
            String mo13565B3 = c3866b.mo13565B();
            String mo13565B4 = c3866b.mo13565B();
            String mo13565B5 = c3866b.mo13565B();
            if (!"libcore.io.DiskLruCache".equals(mo13565B) || !SdkVersion.MINI_VERSION.equals(mo13565B2) || !Integer.toString(this.f14739e).equals(mo13565B3) || !Integer.toString(this.f14741g).equals(mo13565B4) || !"".equals(mo13565B5)) {
                throw new IOException("unexpected journal header: [" + mo13565B + ", " + mo13565B2 + ", " + mo13565B4 + ", " + mo13565B5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m17063T(c3866b.mo13565B());
                    i++;
                } catch (EOFException unused) {
                    this.f14745k = i - this.f14744j.size();
                    if (c3866b.mo13567l()) {
                        m17064U();
                    } else {
                        this.f14743i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f14736b, true), C3868c.f14773a));
                    }
                    C3868c.m17100a(c3866b);
                    return;
                }
            }
        } catch (Throwable th) {
            C3868c.m17100a(c3866b);
            throw th;
        }
    }

    /* renamed from: T */
    private void m17063T(String str) {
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
                this.f14744j.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i, indexOf2);
        }
        C3864d c3864d = this.f14744j.get(substring);
        if (c3864d == null) {
            c3864d = new C3864d(this, substring, null);
            this.f14744j.put(substring, c3864d);
        }
        if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
            String[] split = str.substring(indexOf2 + 1).split(" ");
            c3864d.f14758e = true;
            c3864d.f14759f = null;
            c3864d.m17091n(split);
        } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
            c3864d.f14759f = new C3863c(this, c3864d, null);
        } else if (indexOf2 == -1 && indexOf == 4 && str.startsWith("READ")) {
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    /* renamed from: U */
    public synchronized void m17064U() {
        Writer writer = this.f14743i;
        if (writer != null) {
            m17054H(writer);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f14737c), C3868c.f14773a));
        bufferedWriter.write("libcore.io.DiskLruCache");
        bufferedWriter.write("\n");
        bufferedWriter.write(SdkVersion.MINI_VERSION);
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f14739e));
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f14741g));
        bufferedWriter.write("\n");
        bufferedWriter.write("\n");
        for (C3864d c3864d : this.f14744j.values()) {
            bufferedWriter.write(c3864d.f14759f != null ? "DIRTY " + c3864d.f14754a + '\n' : "CLEAN " + c3864d.f14754a + c3864d.mo13563l() + '\n');
        }
        m17054H(bufferedWriter);
        if (this.f14736b.exists()) {
            m17065W(this.f14736b, this.f14738d, true);
        }
        m17065W(this.f14737c, this.f14736b, false);
        this.f14738d.delete();
        this.f14743i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f14736b, true), C3868c.f14773a));
    }

    /* renamed from: W */
    private static void m17065W(File file, File file2, boolean z) {
        if (z) {
            m17056K(file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        throw new IOException();
    }

    /* renamed from: X */
    public void m17066X() {
        while (this.f14742h > this.f14740f) {
            mo13552V(this.f14744j.entrySet().iterator().next().getKey());
        }
    }

    /* renamed from: J */
    public void mo13549J() {
        close();
        C3868c.m17101b(this.f14735a);
    }

    /* renamed from: L */
    public C3863c mo13550L(String str) {
        return m17057M(str, -1L);
    }

    /* renamed from: O */
    public synchronized C3865e mo13551O(String str) {
        m17053G();
        C3864d c3864d = this.f14744j.get(str);
        if (c3864d == null) {
            return null;
        }
        if (!c3864d.f14758e) {
            return null;
        }
        for (File file : c3864d.f14756c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f14745k++;
        this.f14743i.append((CharSequence) "READ");
        this.f14743i.append(' ');
        this.f14743i.append((CharSequence) str);
        this.f14743i.append('\n');
        if (m17059P()) {
            this.f14747m.submit(this.f14748n);
        }
        return new C3865e(this, str, c3864d.f14760g, c3864d.f14756c, c3864d.f14755b, null);
    }

    /* renamed from: V */
    public synchronized boolean mo13552V(String str) {
        m17053G();
        C3864d c3864d = this.f14744j.get(str);
        if (c3864d != null && c3864d.f14759f == null) {
            for (int i = 0; i < this.f14741g; i++) {
                File mo13561j = c3864d.mo13561j(i);
                if (mo13561j.exists() && !mo13561j.delete()) {
                    throw new IOException("failed to delete " + mo13561j);
                }
                this.f14742h -= c3864d.f14755b[i];
                c3864d.f14755b[i] = 0;
            }
            this.f14745k++;
            this.f14743i.append((CharSequence) "REMOVE");
            this.f14743i.append(' ');
            this.f14743i.append((CharSequence) str);
            this.f14743i.append('\n');
            this.f14744j.remove(str);
            if (m17059P()) {
                this.f14747m.submit(this.f14748n);
            }
            return true;
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f14743i == null) {
            return;
        }
        Iterator it = new ArrayList(this.f14744j.values()).iterator();
        while (it.hasNext()) {
            C3864d c3864d = (C3864d) it.next();
            if (c3864d.f14759f != null) {
                c3864d.f14759f.mo13557a();
            }
        }
        m17066X();
        m17054H(this.f14743i);
        this.f14743i = null;
    }
}
