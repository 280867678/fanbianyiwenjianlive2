package com.p232b;

import com.p416ut.device.AidConstants;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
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
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* compiled from: DiskLruCache.java */
/* renamed from: com.b.aj */
/* loaded from: classes.dex */
public final class C2526aj implements Closeable {

    /* renamed from: c */
    private final File f12445c;

    /* renamed from: d */
    private final File f12446d;

    /* renamed from: e */
    private final File f12447e;

    /* renamed from: f */
    private final File f12448f;

    /* renamed from: h */
    private long f12450h;

    /* renamed from: k */
    private Writer f12453k;

    /* renamed from: n */
    private int f12456n;

    /* renamed from: o */
    private AbstractC2534ak f12457o;

    /* renamed from: a */
    static final Pattern f12441a = Pattern.compile("[a-z0-9_-]{1,120}");

    /* renamed from: q */
    private static final ThreadFactory f12443q = new ThreadFactory() { // from class: com.b.aj.1

        /* renamed from: a */
        private final AtomicInteger f12460a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "disklrucache#" + this.f12460a.getAndIncrement());
        }
    };

    /* renamed from: b */
    static ThreadPoolExecutor f12442b = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), f12443q);

    /* renamed from: s */
    private static final OutputStream f12444s = new OutputStream() { // from class: com.b.aj.3
        @Override // java.io.OutputStream
        public final void write(int i) throws IOException {
        }
    };

    /* renamed from: j */
    private long f12452j = 0;

    /* renamed from: l */
    private int f12454l = AidConstants.EVENT_REQUEST_STARTED;

    /* renamed from: m */
    private final LinkedHashMap<String, C2533c> f12455m = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: p */
    private long f12458p = 0;

    /* renamed from: r */
    private final Callable<Void> f12459r = new Callable<Void>() { // from class: com.b.aj.2
        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public Void call() throws Exception {
            synchronized (C2526aj.this) {
                if (C2526aj.this.f12453k == null) {
                    return null;
                }
                C2526aj.this.m12497l();
                if (C2526aj.this.m12499j()) {
                    C2526aj.this.m12500i();
                    C2526aj.this.f12456n = 0;
                }
                return null;
            }
        }
    };

    /* renamed from: g */
    private final int f12449g = 1;

    /* renamed from: i */
    private final int f12451i = 1;

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.b.aj$a */
    /* loaded from: classes.dex */
    public final class C2530a {

        /* renamed from: b */
        private final C2533c f12463b;

        /* renamed from: c */
        private final boolean[] f12464c;

        /* renamed from: d */
        private boolean f12465d;

        /* renamed from: e */
        private boolean f12466e;

        /* compiled from: DiskLruCache.java */
        /* renamed from: com.b.aj$a$a */
        /* loaded from: classes.dex */
        private class C2531a extends FilterOutputStream {
            private C2531a(OutputStream outputStream) {
                super(outputStream);
            }

            /* synthetic */ C2531a(C2530a aVar, OutputStream outputStream, byte b) {
                this(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                try {
                    this.out.close();
                } catch (IOException unused) {
                    C2530a.this.f12465d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public final void flush() {
                try {
                    this.out.flush();
                } catch (IOException unused) {
                    C2530a.this.f12465d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int i) {
                try {
                    this.out.write(i);
                } catch (IOException unused) {
                    C2530a.this.f12465d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] bArr, int i, int i2) {
                try {
                    this.out.write(bArr, i, i2);
                } catch (IOException unused) {
                    C2530a.this.f12465d = true;
                }
            }
        }

        private C2530a(C2533c cVar) {
            this.f12463b = cVar;
            this.f12464c = cVar.f12476d ? null : new boolean[C2526aj.this.f12451i];
        }

        /* synthetic */ C2530a(C2526aj ajVar, C2533c cVar, byte b) {
            this(cVar);
        }

        /* renamed from: a */
        public final OutputStream m12495a() throws IOException {
            FileOutputStream fileOutputStream;
            C2531a aVar;
            if (C2526aj.this.f12451i > 0) {
                synchronized (C2526aj.this) {
                    if (this.f12463b.f12477e == this) {
                        if (!this.f12463b.f12476d) {
                            this.f12464c[0] = true;
                        }
                        File b = this.f12463b.m12481b(0);
                        try {
                            fileOutputStream = new FileOutputStream(b);
                        } catch (FileNotFoundException unused) {
                            C2526aj.this.f12445c.mkdirs();
                            try {
                                fileOutputStream = new FileOutputStream(b);
                            } catch (FileNotFoundException unused2) {
                                return C2526aj.f12444s;
                            }
                        }
                        aVar = new C2531a(this, fileOutputStream, (byte) 0);
                    } else {
                        throw new IllegalStateException();
                    }
                }
                return aVar;
            }
            throw new IllegalArgumentException("Expected index 0 to be greater than 0 and less than the maximum value count of " + C2526aj.this.f12451i);
        }

        /* renamed from: b */
        public final void m12493b() throws IOException {
            if (this.f12465d) {
                C2526aj.this.m12524a(this, false);
                C2526aj.this.m12512c(this.f12463b.f12474b);
            } else {
                C2526aj.this.m12524a(this, true);
            }
            this.f12466e = true;
        }

        /* renamed from: c */
        public final void m12491c() throws IOException {
            C2526aj.this.m12524a(this, false);
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.b.aj$b */
    /* loaded from: classes.dex */
    public final class C2532b implements Closeable {

        /* renamed from: b */
        private final String f12469b;

        /* renamed from: c */
        private final long f12470c;

        /* renamed from: d */
        private final InputStream[] f12471d;

        /* renamed from: e */
        private final long[] f12472e;

        private C2532b(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.f12469b = str;
            this.f12470c = j;
            this.f12471d = inputStreamArr;
            this.f12472e = jArr;
        }

        /* synthetic */ C2532b(C2526aj ajVar, String str, long j, InputStream[] inputStreamArr, long[] jArr, byte b) {
            this(str, j, inputStreamArr, jArr);
        }

        /* renamed from: a */
        public final InputStream m12489a() {
            return this.f12471d[0];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            for (InputStream inputStream : this.f12471d) {
                C2537am.m12472a(inputStream);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskLruCache.java */
    /* renamed from: com.b.aj$c */
    /* loaded from: classes.dex */
    public final class C2533c {

        /* renamed from: b */
        private final String f12474b;

        /* renamed from: c */
        private final long[] f12475c;

        /* renamed from: d */
        private boolean f12476d;

        /* renamed from: e */
        private C2530a f12477e;

        /* renamed from: f */
        private long f12478f;

        private C2533c(String str) {
            this.f12474b = str;
            this.f12475c = new long[C2526aj.this.f12451i];
        }

        /* synthetic */ C2533c(C2526aj ajVar, String str, byte b) {
            this(str);
        }

        /* renamed from: a */
        private static IOException m12482a(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: a */
        static /* synthetic */ void m12483a(C2533c cVar, String[] strArr) throws IOException {
            if (strArr.length == C2526aj.this.f12451i) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        cVar.f12475c[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw m12482a(strArr);
                    }
                }
                return;
            }
            throw m12482a(strArr);
        }

        /* renamed from: a */
        public final File m12487a(int i) {
            File file = C2526aj.this.f12445c;
            return new File(file, this.f12474b + "." + i);
        }

        /* renamed from: a */
        public final String m12488a() throws IOException {
            long[] jArr;
            StringBuilder sb = new StringBuilder();
            for (long j : this.f12475c) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* renamed from: b */
        public final File m12481b(int i) {
            File file = C2526aj.this.f12445c;
            return new File(file, this.f12474b + "." + i + ".tmp");
        }
    }

    private C2526aj(File file, long j) {
        this.f12445c = file;
        this.f12446d = new File(file, "journal");
        this.f12447e = new File(file, "journal.tmp");
        this.f12448f = new File(file, "journal.bkp");
        this.f12450h = j;
    }

    /* renamed from: a */
    public static C2526aj m12520a(File file, long j) throws IOException {
        if (j > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    m12519a(file2, file3, false);
                }
            }
            C2526aj ajVar = new C2526aj(file, j);
            if (ajVar.f12446d.exists()) {
                try {
                    ajVar.m12503g();
                    ajVar.m12501h();
                    ajVar.f12453k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(ajVar.f12446d, true), C2537am.f12485a));
                    return ajVar;
                } catch (Throwable unused) {
                    ajVar.m12511d();
                }
            }
            file.mkdirs();
            C2526aj ajVar2 = new C2526aj(file, j);
            ajVar2.m12500i();
            return ajVar2;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /* renamed from: a */
    public static void m12526a() {
        ThreadPoolExecutor threadPoolExecutor = f12442b;
        if (threadPoolExecutor != null && !threadPoolExecutor.isShutdown()) {
            f12442b.shutdown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m12524a(C2530a aVar, boolean z) throws IOException {
        C2533c cVar = aVar.f12463b;
        if (cVar.f12477e == aVar) {
            if (z && !cVar.f12476d) {
                for (int i = 0; i < this.f12451i; i++) {
                    if (!aVar.f12464c[i]) {
                        aVar.m12491c();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!cVar.m12481b(i).exists()) {
                        aVar.m12491c();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.f12451i; i2++) {
                File b = cVar.m12481b(i2);
                if (!z) {
                    m12521a(b);
                } else if (b.exists()) {
                    File a = cVar.m12487a(i2);
                    b.renameTo(a);
                    long j = cVar.f12475c[i2];
                    long length = a.length();
                    cVar.f12475c[i2] = length;
                    this.f12452j = (this.f12452j - j) + length;
                }
            }
            this.f12456n++;
            cVar.f12477e = null;
            if (cVar.f12476d || z) {
                cVar.f12476d = true;
                this.f12453k.write("CLEAN " + cVar.f12474b + cVar.m12488a() + '\n');
                if (z) {
                    long j2 = this.f12458p;
                    this.f12458p = 1 + j2;
                    cVar.f12478f = j2;
                }
            } else {
                this.f12455m.remove(cVar.f12474b);
                this.f12453k.write("REMOVE " + cVar.f12474b + '\n');
            }
            this.f12453k.flush();
            if (this.f12452j > this.f12450h || m12499j()) {
                m12505f().submit(this.f12459r);
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    private static void m12521a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    private static void m12519a(File file, File file2, boolean z) throws IOException {
        if (z) {
            m12521a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* renamed from: d */
    private synchronized C2530a m12509d(String str) throws IOException {
        m12498k();
        m12506e(str);
        C2533c cVar = this.f12455m.get(str);
        if (cVar == null) {
            cVar = new C2533c(this, str, (byte) 0);
            this.f12455m.put(str, cVar);
        } else if (cVar.f12477e != null) {
            return null;
        }
        C2530a aVar = new C2530a(this, cVar, (byte) 0);
        cVar.f12477e = aVar;
        Writer writer = this.f12453k;
        writer.write("DIRTY " + str + '\n');
        this.f12453k.flush();
        return aVar;
    }

    /* renamed from: e */
    private static void m12506e(String str) {
        if (!f12441a.matcher(str).matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
        }
    }

    /* renamed from: f */
    private static ThreadPoolExecutor m12505f() {
        try {
            if (f12442b == null || f12442b.isShutdown()) {
                f12442b = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(256), f12443q);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f12442b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f3, code lost:
        throw new java.io.IOException("unexpected journal line: " + r3);
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m12503g() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2526aj.m12503g():void");
    }

    /* renamed from: h */
    private void m12501h() throws IOException {
        m12521a(this.f12447e);
        Iterator<C2533c> it2 = this.f12455m.values().iterator();
        while (it2.hasNext()) {
            C2533c next = it2.next();
            int i = 0;
            if (next.f12477e == null) {
                while (i < this.f12451i) {
                    this.f12452j += next.f12475c[i];
                    i++;
                }
            } else {
                next.f12477e = null;
                while (i < this.f12451i) {
                    m12521a(next.m12487a(i));
                    m12521a(next.m12481b(i));
                    i++;
                }
                it2.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public synchronized void m12500i() throws IOException {
        if (this.f12453k != null) {
            this.f12453k.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f12447e), C2537am.f12485a));
        bufferedWriter.write("libcore.io.DiskLruCache");
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        bufferedWriter.write("1");
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        bufferedWriter.write(Integer.toString(this.f12449g));
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        bufferedWriter.write(Integer.toString(this.f12451i));
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        for (C2533c cVar : this.f12455m.values()) {
            bufferedWriter.write(cVar.f12477e != null ? "DIRTY " + cVar.f12474b + '\n' : "CLEAN " + cVar.f12474b + cVar.m12488a() + '\n');
        }
        bufferedWriter.close();
        if (this.f12446d.exists()) {
            m12519a(this.f12446d, this.f12448f, true);
        }
        m12519a(this.f12447e, this.f12446d, false);
        this.f12448f.delete();
        this.f12453k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f12446d, true), C2537am.f12485a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public boolean m12499j() {
        int i = this.f12456n;
        return i >= 2000 && i >= this.f12455m.size();
    }

    /* renamed from: k */
    private void m12498k() {
        if (this.f12453k == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m12497l() throws IOException {
        while (true) {
            if (this.f12452j > this.f12450h || this.f12455m.size() > this.f12454l) {
                m12512c(this.f12455m.entrySet().iterator().next().getKey());
                AbstractC2534ak akVar = this.f12457o;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public final synchronized C2532b m12518a(String str) throws IOException {
        m12498k();
        m12506e(str);
        C2533c cVar = this.f12455m.get(str);
        if (cVar == null) {
            return null;
        }
        if (!cVar.f12476d) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.f12451i];
        for (int i = 0; i < this.f12451i; i++) {
            try {
                inputStreamArr[i] = new FileInputStream(cVar.m12487a(i));
            } catch (FileNotFoundException unused) {
                for (int i2 = 0; i2 < this.f12451i && inputStreamArr[i2] != null; i2++) {
                    C2537am.m12472a(inputStreamArr[i2]);
                }
                return null;
            }
        }
        this.f12456n++;
        this.f12453k.append((CharSequence) ("READ " + str + '\n'));
        if (m12499j()) {
            m12505f().submit(this.f12459r);
        }
        return new C2532b(this, str, cVar.f12478f, inputStreamArr, cVar.f12475c, (byte) 0);
    }

    /* renamed from: a */
    public final void m12525a(int i) {
        if (i < 10) {
            i = 10;
        } else if (i > 10000) {
            i = 10000;
        }
        this.f12454l = i;
    }

    /* renamed from: b */
    public final C2530a m12515b(String str) throws IOException {
        return m12509d(str);
    }

    /* renamed from: b */
    public final File m12517b() {
        return this.f12445c;
    }

    /* renamed from: c */
    public final synchronized void m12514c() throws IOException {
        m12498k();
        m12497l();
        this.f12453k.flush();
    }

    /* renamed from: c */
    public final synchronized boolean m12512c(String str) throws IOException {
        m12498k();
        m12506e(str);
        C2533c cVar = this.f12455m.get(str);
        if (cVar != null && cVar.f12477e == null) {
            for (int i = 0; i < this.f12451i; i++) {
                File a = cVar.m12487a(i);
                if (a.exists() && !a.delete()) {
                    throw new IOException("failed to delete " + a);
                }
                this.f12452j -= cVar.f12475c[i];
                cVar.f12475c[i] = 0;
            }
            this.f12456n++;
            this.f12453k.append((CharSequence) ("REMOVE " + str + '\n'));
            this.f12455m.remove(str);
            if (m12499j()) {
                m12505f().submit(this.f12459r);
            }
            return true;
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        if (this.f12453k != null) {
            Iterator it2 = new ArrayList(this.f12455m.values()).iterator();
            while (it2.hasNext()) {
                C2533c cVar = (C2533c) it2.next();
                if (cVar.f12477e != null) {
                    cVar.f12477e.m12491c();
                }
            }
            m12497l();
            this.f12453k.close();
            this.f12453k = null;
        }
    }

    /* renamed from: d */
    public final void m12511d() throws IOException {
        close();
        C2537am.m12471a(this.f12445c);
    }
}
