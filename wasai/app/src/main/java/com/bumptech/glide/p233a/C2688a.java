package com.bumptech.glide.p233a;

import com.tencent.qcloud.core.util.IOUtils;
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

/* compiled from: DiskLruCache.java */
/* renamed from: com.bumptech.glide.a.a */
/* loaded from: classes.dex */
public final class C2688a implements Closeable {

    /* renamed from: b */
    private final File f13364b;

    /* renamed from: c */
    private final File f13365c;

    /* renamed from: d */
    private final File f13366d;

    /* renamed from: e */
    private final File f13367e;

    /* renamed from: f */
    private final int f13368f;

    /* renamed from: g */
    private long f13369g;

    /* renamed from: h */
    private final int f13370h;

    /* renamed from: j */
    private Writer f13372j;

    /* renamed from: l */
    private int f13374l;

    /* renamed from: i */
    private long f13371i = 0;

    /* renamed from: k */
    private final LinkedHashMap<String, C2692c> f13373k = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: m */
    private long f13375m = 0;

    /* renamed from: a */
    final ThreadPoolExecutor f13363a = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC2690a());

    /* renamed from: n */
    private final Callable<Void> f13376n = new Callable<Void>() { // from class: com.bumptech.glide.a.a.1
        /* renamed from: a */
        public Void call() throws Exception {
            synchronized (C2688a.this) {
                if (C2688a.this.f13372j == null) {
                    return null;
                }
                C2688a.this.m11553g();
                if (C2688a.this.m11557e()) {
                    C2688a.this.m11560d();
                    C2688a.this.f13374l = 0;
                }
                return null;
            }
        }
    };

    private C2688a(File file, int i, int i2, long j) {
        this.f13364b = file;
        this.f13368f = i;
        this.f13365c = new File(file, "journal");
        this.f13366d = new File(file, "journal.tmp");
        this.f13367e = new File(file, "journal.bkp");
        this.f13370h = i2;
        this.f13369g = j;
    }

    /* renamed from: a */
    public static C2688a m11570a(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    m11569a(file2, file3, false);
                }
            }
            C2688a aVar = new C2688a(file, i, i2, j);
            if (aVar.f13365c.exists()) {
                try {
                    aVar.m11566b();
                    aVar.m11563c();
                    return aVar;
                } catch (IOException e) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    aVar.m11576a();
                }
            }
            file.mkdirs();
            C2688a aVar2 = new C2688a(file, i, i2, j);
            aVar2.m11560d();
            return aVar2;
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    /* renamed from: b */
    private void m11566b() throws IOException {
        C2694b bVar = new C2694b(new FileInputStream(this.f13365c), C2696c.f13401a);
        try {
            String a = bVar.m11530a();
            String a2 = bVar.m11530a();
            String a3 = bVar.m11530a();
            String a4 = bVar.m11530a();
            String a5 = bVar.m11530a();
            if (!"libcore.io.DiskLruCache".equals(a) || !"1".equals(a2) || !Integer.toString(this.f13368f).equals(a3) || !Integer.toString(this.f13370h).equals(a4) || !"".equals(a5)) {
                throw new IOException("unexpected journal header: [" + a + ", " + a2 + ", " + a4 + ", " + a5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m11558d(bVar.m11530a());
                    i++;
                } catch (EOFException unused) {
                    this.f13374l = i - this.f13373k.size();
                    if (bVar.m11528b()) {
                        m11560d();
                    } else {
                        this.f13372j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f13365c, true), C2696c.f13401a));
                    }
                    C2696c.m11526a(bVar);
                    return;
                }
            }
        } catch (Throwable th) {
            C2696c.m11526a(bVar);
            throw th;
        }
    }

    /* renamed from: d */
    private void m11558d(String str) throws IOException {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                str2 = str.substring(i);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.f13373k.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            C2692c cVar = this.f13373k.get(str2);
            if (cVar == null) {
                cVar = new C2692c(str2);
                this.f13373k.put(str2, cVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                cVar.f13387f = true;
                cVar.f13388g = null;
                cVar.m11538a(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                cVar.f13388g = new C2691b(cVar);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    /* renamed from: c */
    private void m11563c() throws IOException {
        m11571a(this.f13366d);
        Iterator<C2692c> it2 = this.f13373k.values().iterator();
        while (it2.hasNext()) {
            C2692c next = it2.next();
            int i = 0;
            if (next.f13388g == null) {
                while (i < this.f13370h) {
                    this.f13371i += next.f13386e[i];
                    i++;
                }
            } else {
                next.f13388g = null;
                while (i < this.f13370h) {
                    m11571a(next.m11544a(i));
                    m11571a(next.m11537b(i));
                    i++;
                }
                it2.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public synchronized void m11560d() throws IOException {
        if (this.f13372j != null) {
            this.f13372j.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f13366d), C2696c.f13401a));
        bufferedWriter.write("libcore.io.DiskLruCache");
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        bufferedWriter.write("1");
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        bufferedWriter.write(Integer.toString(this.f13368f));
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        bufferedWriter.write(Integer.toString(this.f13370h));
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        for (C2692c cVar : this.f13373k.values()) {
            if (cVar.f13388g != null) {
                bufferedWriter.write("DIRTY " + cVar.f13385d + '\n');
            } else {
                bufferedWriter.write("CLEAN " + cVar.f13385d + cVar.m11545a() + '\n');
            }
        }
        bufferedWriter.close();
        if (this.f13365c.exists()) {
            m11569a(this.f13365c, this.f13367e, true);
        }
        m11569a(this.f13366d, this.f13365c, false);
        this.f13367e.delete();
        this.f13372j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f13365c, true), C2696c.f13401a));
    }

    /* renamed from: a */
    private static void m11571a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    private static void m11569a(File file, File file2, boolean z) throws IOException {
        if (z) {
            m11571a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    public synchronized C2693d m11568a(String str) throws IOException {
        m11555f();
        C2692c cVar = this.f13373k.get(str);
        if (cVar == null) {
            return null;
        }
        if (!cVar.f13387f) {
            return null;
        }
        for (File file : cVar.f13382a) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f13374l++;
        this.f13372j.append((CharSequence) "READ");
        this.f13372j.append(' ');
        this.f13372j.append((CharSequence) str);
        this.f13372j.append('\n');
        if (m11557e()) {
            this.f13363a.submit(this.f13376n);
        }
        return new C2693d(str, cVar.f13389h, cVar.f13382a, cVar.f13386e);
    }

    /* renamed from: b */
    public C2691b m11564b(String str) throws IOException {
        return m11567a(str, -1L);
    }

    /* renamed from: a */
    private synchronized C2691b m11567a(String str, long j) throws IOException {
        m11555f();
        C2692c cVar = this.f13373k.get(str);
        if (j != -1 && (cVar == null || cVar.f13389h != j)) {
            return null;
        }
        if (cVar == null) {
            cVar = new C2692c(str);
            this.f13373k.put(str, cVar);
        } else if (cVar.f13388g != null) {
            return null;
        }
        C2691b bVar = new C2691b(cVar);
        cVar.f13388g = bVar;
        this.f13372j.append((CharSequence) "DIRTY");
        this.f13372j.append(' ');
        this.f13372j.append((CharSequence) str);
        this.f13372j.append('\n');
        this.f13372j.flush();
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m11575a(C2691b bVar, boolean z) throws IOException {
        C2692c cVar = bVar.f13379b;
        if (cVar.f13388g == bVar) {
            if (z && !cVar.f13387f) {
                for (int i = 0; i < this.f13370h; i++) {
                    if (!bVar.f13380c[i]) {
                        bVar.m11548b();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!cVar.m11537b(i).exists()) {
                        bVar.m11548b();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.f13370h; i2++) {
                File b = cVar.m11537b(i2);
                if (!z) {
                    m11571a(b);
                } else if (b.exists()) {
                    File a = cVar.m11544a(i2);
                    b.renameTo(a);
                    long j = cVar.f13386e[i2];
                    long length = a.length();
                    cVar.f13386e[i2] = length;
                    this.f13371i = (this.f13371i - j) + length;
                }
            }
            this.f13374l++;
            cVar.f13388g = null;
            if (cVar.f13387f || z) {
                cVar.f13387f = true;
                this.f13372j.append((CharSequence) "CLEAN");
                this.f13372j.append(' ');
                this.f13372j.append((CharSequence) cVar.f13385d);
                this.f13372j.append((CharSequence) cVar.m11545a());
                this.f13372j.append('\n');
                if (z) {
                    long j2 = this.f13375m;
                    this.f13375m = 1 + j2;
                    cVar.f13389h = j2;
                }
            } else {
                this.f13373k.remove(cVar.f13385d);
                this.f13372j.append((CharSequence) "REMOVE");
                this.f13372j.append(' ');
                this.f13372j.append((CharSequence) cVar.f13385d);
                this.f13372j.append('\n');
            }
            this.f13372j.flush();
            if (this.f13371i > this.f13369g || m11557e()) {
                this.f13363a.submit(this.f13376n);
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public boolean m11557e() {
        int i = this.f13374l;
        return i >= 2000 && i >= this.f13373k.size();
    }

    /* renamed from: c */
    public synchronized boolean m11561c(String str) throws IOException {
        m11555f();
        C2692c cVar = this.f13373k.get(str);
        if (cVar != null && cVar.f13388g == null) {
            for (int i = 0; i < this.f13370h; i++) {
                File a = cVar.m11544a(i);
                if (a.exists() && !a.delete()) {
                    throw new IOException("failed to delete " + a);
                }
                this.f13371i -= cVar.f13386e[i];
                cVar.f13386e[i] = 0;
            }
            this.f13374l++;
            this.f13372j.append((CharSequence) "REMOVE");
            this.f13372j.append(' ');
            this.f13372j.append((CharSequence) str);
            this.f13372j.append('\n');
            this.f13373k.remove(str);
            if (m11557e()) {
                this.f13363a.submit(this.f13376n);
            }
            return true;
        }
        return false;
    }

    /* renamed from: f */
    private void m11555f() {
        if (this.f13372j == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.f13372j != null) {
            Iterator it2 = new ArrayList(this.f13373k.values()).iterator();
            while (it2.hasNext()) {
                C2692c cVar = (C2692c) it2.next();
                if (cVar.f13388g != null) {
                    cVar.f13388g.m11548b();
                }
            }
            m11553g();
            this.f13372j.close();
            this.f13372j = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m11553g() throws IOException {
        while (this.f13371i > this.f13369g) {
            m11561c(this.f13373k.entrySet().iterator().next().getKey());
        }
    }

    /* renamed from: a */
    public void m11576a() throws IOException {
        close();
        C2696c.m11525a(this.f13364b);
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.bumptech.glide.a.a$d */
    /* loaded from: classes.dex */
    public final class C2693d {

        /* renamed from: b */
        private final String f13391b;

        /* renamed from: c */
        private final long f13392c;

        /* renamed from: d */
        private final long[] f13393d;

        /* renamed from: e */
        private final File[] f13394e;

        private C2693d(String str, long j, File[] fileArr, long[] jArr) {
            this.f13391b = str;
            this.f13392c = j;
            this.f13394e = fileArr;
            this.f13393d = jArr;
        }

        /* renamed from: a */
        public File m11531a(int i) {
            return this.f13394e[i];
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.bumptech.glide.a.a$b */
    /* loaded from: classes.dex */
    public final class C2691b {

        /* renamed from: b */
        private final C2692c f13379b;

        /* renamed from: c */
        private final boolean[] f13380c;

        /* renamed from: d */
        private boolean f13381d;

        private C2691b(C2692c cVar) {
            this.f13379b = cVar;
            this.f13380c = cVar.f13387f ? null : new boolean[C2688a.this.f13370h];
        }

        /* renamed from: a */
        public File m11550a(int i) throws IOException {
            File b;
            synchronized (C2688a.this) {
                if (this.f13379b.f13388g == this) {
                    if (!this.f13379b.f13387f) {
                        this.f13380c[i] = true;
                    }
                    b = this.f13379b.m11537b(i);
                    if (!C2688a.this.f13364b.exists()) {
                        C2688a.this.f13364b.mkdirs();
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
            return b;
        }

        /* renamed from: a */
        public void m11551a() throws IOException {
            C2688a.this.m11575a(this, true);
            this.f13381d = true;
        }

        /* renamed from: b */
        public void m11548b() throws IOException {
            C2688a.this.m11575a(this, false);
        }

        /* renamed from: c */
        public void m11546c() {
            if (!this.f13381d) {
                try {
                    m11548b();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskLruCache.java */
    /* renamed from: com.bumptech.glide.a.a$c */
    /* loaded from: classes.dex */
    public final class C2692c {

        /* renamed from: a */
        File[] f13382a;

        /* renamed from: b */
        File[] f13383b;

        /* renamed from: d */
        private final String f13385d;

        /* renamed from: e */
        private final long[] f13386e;

        /* renamed from: f */
        private boolean f13387f;

        /* renamed from: g */
        private C2691b f13388g;

        /* renamed from: h */
        private long f13389h;

        private C2692c(String str) {
            this.f13385d = str;
            this.f13386e = new long[C2688a.this.f13370h];
            this.f13382a = new File[C2688a.this.f13370h];
            this.f13383b = new File[C2688a.this.f13370h];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < C2688a.this.f13370h; i++) {
                sb.append(i);
                this.f13382a[i] = new File(C2688a.this.f13364b, sb.toString());
                sb.append(".tmp");
                this.f13383b[i] = new File(C2688a.this.f13364b, sb.toString());
                sb.setLength(length);
            }
        }

        /* renamed from: a */
        public String m11545a() throws IOException {
            long[] jArr;
            StringBuilder sb = new StringBuilder();
            for (long j : this.f13386e) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m11538a(String[] strArr) throws IOException {
            if (strArr.length == C2688a.this.f13370h) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.f13386e[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw m11535b(strArr);
                    }
                }
                return;
            }
            throw m11535b(strArr);
        }

        /* renamed from: b */
        private IOException m11535b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: a */
        public File m11544a(int i) {
            return this.f13382a[i];
        }

        /* renamed from: b */
        public File m11537b(int i) {
            return this.f13383b[i];
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.bumptech.glide.a.a$a */
    /* loaded from: classes.dex */
    private static final class ThreadFactoryC2690a implements ThreadFactory {
        private ThreadFactoryC2690a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }
}
