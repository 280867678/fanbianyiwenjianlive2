package com.bumptech.glide.p292n;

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
public final class C3951a implements Closeable {

    /* renamed from: a */
    private final File f14914a;

    /* renamed from: b */
    private final File f14915b;

    /* renamed from: c */
    private final File f14916c;

    /* renamed from: d */
    private final File f14917d;

    /* renamed from: e */
    private final int f14918e;

    /* renamed from: f */
    private long f14919f;

    /* renamed from: g */
    private final int f14920g;

    /* renamed from: i */
    private Writer f14922i;

    /* renamed from: k */
    private int f14924k;

    /* renamed from: h */
    private long f14921h = 0;

    /* renamed from: j */
    private final LinkedHashMap<String, C3955d> f14923j = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: l */
    private long f14925l = 0;

    /* renamed from: m */
    final ThreadPoolExecutor f14926m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC3953b(null));

    /* renamed from: n */
    private final Callable<Void> f14927n = new CallableC3952a();

    /* renamed from: com.bumptech.glide.n.a$a */
    /* loaded from: classes.dex */
    public class CallableC3952a implements Callable<Void> {
        CallableC3952a() {
            C3951a.this = r1;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            synchronized (C3951a.this) {
                if (C3951a.this.f14922i == null) {
                    return null;
                }
                C3951a.this.m14144Z();
                if (C3951a.this.m14152R()) {
                    C3951a.this.m14147W();
                    C3951a.this.f14924k = 0;
                }
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.n.a$b */
    /* loaded from: classes.dex */
    public static final class ThreadFactoryC3953b implements ThreadFactory {
        private ThreadFactoryC3953b() {
        }

        /* synthetic */ ThreadFactoryC3953b(CallableC3952a callableC3952a) {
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
    public final class C3954c {

        /* renamed from: a */
        private final C3955d f14929a;

        /* renamed from: b */
        private final boolean[] f14930b;

        /* renamed from: c */
        private boolean f14931c;

        private C3954c(C3955d c3955d) {
            C3951a.this = r1;
            this.f14929a = c3955d;
            this.f14930b = c3955d.f14937e ? null : new boolean[r1.f14920g];
        }

        /* synthetic */ C3954c(C3951a c3951a, C3955d c3955d, CallableC3952a callableC3952a) {
            this(c3955d);
        }

        /* renamed from: a */
        public void m14139a() {
            C3951a.this.m14159K(this, false);
        }

        /* renamed from: b */
        public void m14138b() {
            if (!this.f14931c) {
                try {
                    m14139a();
                } catch (IOException unused) {
                }
            }
        }

        /* renamed from: e */
        public void m14135e() {
            C3951a.this.m14159K(this, true);
            this.f14931c = true;
        }

        /* renamed from: f */
        public File m14134f(int i) {
            File m14123k;
            synchronized (C3951a.this) {
                if (this.f14929a.f14938f != this) {
                    throw new IllegalStateException();
                }
                if (!this.f14929a.f14937e) {
                    this.f14930b[i] = true;
                }
                m14123k = this.f14929a.m14123k(i);
                C3951a.this.f14914a.mkdirs();
            }
            return m14123k;
        }
    }

    /* renamed from: com.bumptech.glide.n.a$d */
    /* loaded from: classes.dex */
    public final class C3955d {

        /* renamed from: a */
        private final String f14933a;

        /* renamed from: b */
        private final long[] f14934b;

        /* renamed from: c */
        File[] f14935c;

        /* renamed from: d */
        File[] f14936d;

        /* renamed from: e */
        private boolean f14937e;

        /* renamed from: f */
        private C3954c f14938f;

        /* renamed from: g */
        private long f14939g;

        private C3955d(String str) {
            C3951a.this = r7;
            this.f14933a = str;
            this.f14934b = new long[r7.f14920g];
            this.f14935c = new File[r7.f14920g];
            this.f14936d = new File[r7.f14920g];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < r7.f14920g; i++) {
                sb.append(i);
                this.f14935c[i] = new File(r7.f14914a, sb.toString());
                sb.append(".tmp");
                this.f14936d[i] = new File(r7.f14914a, sb.toString());
                sb.setLength(length);
            }
        }

        /* synthetic */ C3955d(C3951a c3951a, String str, CallableC3952a callableC3952a) {
            this(str);
        }

        /* renamed from: m */
        private IOException m14121m(String[] strArr) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: n */
        public void m14120n(String[] strArr) {
            if (strArr.length == C3951a.this.f14920g) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.f14934b[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw m14121m(strArr);
                    }
                }
                return;
            }
            throw m14121m(strArr);
        }

        /* renamed from: j */
        public File m14124j(int i) {
            return this.f14935c[i];
        }

        /* renamed from: k */
        public File m14123k(int i) {
            return this.f14936d[i];
        }

        /* renamed from: l */
        public String m14122l() {
            long[] jArr;
            StringBuilder sb = new StringBuilder();
            for (long j : this.f14934b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }
    }

    /* renamed from: com.bumptech.glide.n.a$e */
    /* loaded from: classes.dex */
    public final class C3956e {

        /* renamed from: a */
        private final String f14941a;

        /* renamed from: b */
        private final long f14942b;

        /* renamed from: c */
        private final long[] f14943c;

        /* renamed from: d */
        private final File[] f14944d;

        private C3956e(String str, long j, File[] fileArr, long[] jArr) {
            C3951a.this = r1;
            this.f14941a = str;
            this.f14942b = j;
            this.f14944d = fileArr;
            this.f14943c = jArr;
        }

        /* synthetic */ C3956e(C3951a c3951a, String str, long j, File[] fileArr, long[] jArr, CallableC3952a callableC3952a) {
            this(str, j, fileArr, jArr);
        }

        /* renamed from: a */
        public File m14119a(int i) {
            return this.f14944d[i];
        }
    }

    private C3951a(File file, int i, int i2, long j) {
        this.f14914a = file;
        this.f14918e = i;
        this.f14915b = new File(file, "journal");
        this.f14916c = new File(file, "journal.tmp");
        this.f14917d = new File(file, "journal.bkp");
        this.f14920g = i2;
        this.f14919f = j;
    }

    /* renamed from: I */
    private void m14161I() {
        if (this.f14922i != null) {
            return;
        }
        throw new IllegalStateException("cache is closed");
    }

    @TargetApi(26)
    /* renamed from: J */
    private static void m14160J(Writer writer) {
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

    /* renamed from: K */
    public synchronized void m14159K(C3954c c3954c, boolean z) {
        C3955d c3955d = c3954c.f14929a;
        if (c3955d.f14938f == c3954c) {
            if (z && !c3955d.f14937e) {
                for (int i = 0; i < this.f14920g; i++) {
                    if (!c3954c.f14930b[i]) {
                        c3954c.m14139a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!c3955d.m14123k(i).exists()) {
                        c3954c.m14139a();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.f14920g; i2++) {
                File m14123k = c3955d.m14123k(i2);
                if (!z) {
                    m14157M(m14123k);
                } else if (m14123k.exists()) {
                    File m14124j = c3955d.m14124j(i2);
                    m14123k.renameTo(m14124j);
                    long j = c3955d.f14934b[i2];
                    long length = m14124j.length();
                    c3955d.f14934b[i2] = length;
                    this.f14921h = (this.f14921h - j) + length;
                }
            }
            this.f14924k++;
            c3955d.f14938f = null;
            if (c3955d.f14937e || z) {
                c3955d.f14937e = true;
                this.f14922i.append((CharSequence) "CLEAN");
                this.f14922i.append(' ');
                this.f14922i.append((CharSequence) c3955d.f14933a);
                this.f14922i.append((CharSequence) c3955d.m14122l());
                this.f14922i.append('\n');
                if (z) {
                    long j2 = this.f14925l;
                    this.f14925l = 1 + j2;
                    c3955d.f14939g = j2;
                }
            } else {
                this.f14923j.remove(c3955d.f14933a);
                this.f14922i.append((CharSequence) "REMOVE");
                this.f14922i.append(' ');
                this.f14922i.append((CharSequence) c3955d.f14933a);
                this.f14922i.append('\n');
            }
            m14154P(this.f14922i);
            if (this.f14921h > this.f14919f || m14152R()) {
                this.f14926m.submit(this.f14927n);
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: M */
    private static void m14157M(File file) {
        if (!file.exists() || file.delete()) {
            return;
        }
        throw new IOException();
    }

    /* renamed from: O */
    private synchronized C3954c m14155O(String str, long j) {
        m14161I();
        C3955d c3955d = this.f14923j.get(str);
        if (j == -1 || (c3955d != null && c3955d.f14939g == j)) {
            if (c3955d == null) {
                c3955d = new C3955d(this, str, null);
                this.f14923j.put(str, c3955d);
            } else if (c3955d.f14938f != null) {
                return null;
            }
            C3954c c3954c = new C3954c(this, c3955d, null);
            c3955d.f14938f = c3954c;
            this.f14922i.append((CharSequence) "DIRTY");
            this.f14922i.append(' ');
            this.f14922i.append((CharSequence) str);
            this.f14922i.append('\n');
            m14154P(this.f14922i);
            return c3954c;
        }
        return null;
    }

    @TargetApi(26)
    /* renamed from: P */
    private static void m14154P(Writer writer) {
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

    /* renamed from: R */
    public boolean m14152R() {
        int i = this.f14924k;
        return i >= 2000 && i >= this.f14923j.size();
    }

    /* renamed from: S */
    public static C3951a m14151S(File file, int i, int i2, long j) {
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
                    m14145Y(file2, file3, false);
                }
            }
            C3951a c3951a = new C3951a(file, i, i2, j);
            if (c3951a.f14915b.exists()) {
                try {
                    c3951a.m14149U();
                    c3951a.m14150T();
                    return c3951a;
                } catch (IOException e) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    c3951a.m14158L();
                }
            }
            file.mkdirs();
            C3951a c3951a2 = new C3951a(file, i, i2, j);
            c3951a2.m14147W();
            return c3951a2;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /* renamed from: T */
    private void m14150T() {
        m14157M(this.f14916c);
        Iterator<C3955d> it = this.f14923j.values().iterator();
        while (it.hasNext()) {
            C3955d next = it.next();
            int i = 0;
            if (next.f14938f == null) {
                while (i < this.f14920g) {
                    this.f14921h += next.f14934b[i];
                    i++;
                }
            } else {
                next.f14938f = null;
                while (i < this.f14920g) {
                    m14157M(next.m14124j(i));
                    m14157M(next.m14123k(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: U */
    private void m14149U() {
        C3957b c3957b = new C3957b(new FileInputStream(this.f14915b), C3959c.f14952a);
        try {
            String m14118D = c3957b.m14118D();
            String m14118D2 = c3957b.m14118D();
            String m14118D3 = c3957b.m14118D();
            String m14118D4 = c3957b.m14118D();
            String m14118D5 = c3957b.m14118D();
            if (!"libcore.io.DiskLruCache".equals(m14118D) || !SdkVersion.MINI_VERSION.equals(m14118D2) || !Integer.toString(this.f14918e).equals(m14118D3) || !Integer.toString(this.f14920g).equals(m14118D4) || !"".equals(m14118D5)) {
                throw new IOException("unexpected journal header: [" + m14118D + ", " + m14118D2 + ", " + m14118D4 + ", " + m14118D5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m14148V(c3957b.m14118D());
                    i++;
                } catch (EOFException unused) {
                    this.f14924k = i - this.f14923j.size();
                    if (c3957b.m14115n()) {
                        m14147W();
                    } else {
                        this.f14922i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f14915b, true), C3959c.f14952a));
                    }
                    C3959c.m14114a(c3957b);
                    return;
                }
            }
        } catch (Throwable th) {
            C3959c.m14114a(c3957b);
            throw th;
        }
    }

    /* renamed from: V */
    private void m14148V(String str) {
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
                this.f14923j.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i, indexOf2);
        }
        C3955d c3955d = this.f14923j.get(substring);
        if (c3955d == null) {
            c3955d = new C3955d(this, substring, null);
            this.f14923j.put(substring, c3955d);
        }
        if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
            String[] split = str.substring(indexOf2 + 1).split(" ");
            c3955d.f14937e = true;
            c3955d.f14938f = null;
            c3955d.m14120n(split);
        } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
            c3955d.f14938f = new C3954c(this, c3955d, null);
        } else if (indexOf2 == -1 && indexOf == 4 && str.startsWith("READ")) {
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    /* renamed from: W */
    public synchronized void m14147W() {
        Writer writer = this.f14922i;
        if (writer != null) {
            m14160J(writer);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f14916c), C3959c.f14952a));
        bufferedWriter.write("libcore.io.DiskLruCache");
        bufferedWriter.write("\n");
        bufferedWriter.write(SdkVersion.MINI_VERSION);
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f14918e));
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f14920g));
        bufferedWriter.write("\n");
        bufferedWriter.write("\n");
        for (C3955d c3955d : this.f14923j.values()) {
            bufferedWriter.write(c3955d.f14938f != null ? "DIRTY " + c3955d.f14933a + '\n' : "CLEAN " + c3955d.f14933a + c3955d.m14122l() + '\n');
        }
        m14160J(bufferedWriter);
        if (this.f14915b.exists()) {
            m14145Y(this.f14915b, this.f14917d, true);
        }
        m14145Y(this.f14916c, this.f14915b, false);
        this.f14917d.delete();
        this.f14922i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f14915b, true), C3959c.f14952a));
    }

    /* renamed from: Y */
    private static void m14145Y(File file, File file2, boolean z) {
        if (z) {
            m14157M(file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        throw new IOException();
    }

    /* renamed from: Z */
    public void m14144Z() {
        while (this.f14921h > this.f14919f) {
            m14146X(this.f14923j.entrySet().iterator().next().getKey());
        }
    }

    /* renamed from: L */
    public void m14158L() {
        close();
        C3959c.m14113b(this.f14914a);
    }

    /* renamed from: N */
    public C3954c m14156N(String str) {
        return m14155O(str, -1L);
    }

    /* renamed from: Q */
    public synchronized C3956e m14153Q(String str) {
        m14161I();
        C3955d c3955d = this.f14923j.get(str);
        if (c3955d == null) {
            return null;
        }
        if (!c3955d.f14937e) {
            return null;
        }
        for (File file : c3955d.f14935c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f14924k++;
        this.f14922i.append((CharSequence) "READ");
        this.f14922i.append(' ');
        this.f14922i.append((CharSequence) str);
        this.f14922i.append('\n');
        if (m14152R()) {
            this.f14926m.submit(this.f14927n);
        }
        return new C3956e(this, str, c3955d.f14939g, c3955d.f14935c, c3955d.f14934b, null);
    }

    /* renamed from: X */
    public synchronized boolean m14146X(String str) {
        m14161I();
        C3955d c3955d = this.f14923j.get(str);
        if (c3955d != null && c3955d.f14938f == null) {
            for (int i = 0; i < this.f14920g; i++) {
                File m14124j = c3955d.m14124j(i);
                if (m14124j.exists() && !m14124j.delete()) {
                    throw new IOException("failed to delete " + m14124j);
                }
                this.f14921h -= c3955d.f14934b[i];
                c3955d.f14934b[i] = 0;
            }
            this.f14924k++;
            this.f14922i.append((CharSequence) "REMOVE");
            this.f14922i.append(' ');
            this.f14922i.append((CharSequence) str);
            this.f14922i.append('\n');
            this.f14923j.remove(str);
            if (m14152R()) {
                this.f14926m.submit(this.f14927n);
            }
            return true;
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f14922i == null) {
            return;
        }
        Iterator it = new ArrayList(this.f14923j.values()).iterator();
        while (it.hasNext()) {
            C3955d c3955d = (C3955d) it.next();
            if (c3955d.f14938f != null) {
                c3955d.f14938f.m14139a();
            }
        }
        m14144Z();
        m14160J(this.f14922i);
        this.f14922i = null;
    }
}
