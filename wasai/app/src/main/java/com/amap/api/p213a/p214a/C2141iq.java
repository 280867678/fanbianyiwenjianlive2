package com.amap.api.p213a.p214a;

import com.p416ut.device.AidConstants;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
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
/* renamed from: com.amap.api.a.a.iq */
/* loaded from: classes.dex */
public final class C2141iq implements Closeable {

    /* renamed from: c */
    private final File f10239c;

    /* renamed from: d */
    private final File f10240d;

    /* renamed from: e */
    private final File f10241e;

    /* renamed from: f */
    private final File f10242f;

    /* renamed from: g */
    private final int f10243g;

    /* renamed from: h */
    private long f10244h;

    /* renamed from: i */
    private final int f10245i;

    /* renamed from: k */
    private Writer f10247k;

    /* renamed from: n */
    private int f10250n;

    /* renamed from: o */
    private FileOperationListener f10251o;

    /* renamed from: a */
    static final Pattern f10235a = Pattern.compile("[a-z0-9_-]{1,120}");

    /* renamed from: q */
    private static final ThreadFactory f10237q = new ThreadFactory() { // from class: com.amap.api.a.a.iq.1

        /* renamed from: a */
        private final AtomicInteger f10254a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "disklrucache#" + this.f10254a.getAndIncrement());
        }
    };

    /* renamed from: b */
    static ThreadPoolExecutor f10236b = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), f10237q);

    /* renamed from: s */
    private static final OutputStream f10238s = new OutputStream() { // from class: com.amap.api.a.a.iq.3
        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
        }
    };

    /* renamed from: j */
    private long f10246j = 0;

    /* renamed from: l */
    private int f10248l = AidConstants.EVENT_REQUEST_STARTED;

    /* renamed from: m */
    private final LinkedHashMap<String, C2148c> f10249m = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: p */
    private long f10252p = 0;

    /* renamed from: r */
    private final Callable<Void> f10253r = new Callable<Void>() { // from class: com.amap.api.a.a.iq.2
        /* renamed from: a */
        public Void call() throws Exception {
            synchronized (C2141iq.this) {
                if (C2141iq.this.f10247k == null) {
                    return null;
                }
                C2141iq.this.m14457m();
                if (C2141iq.this.m14459k()) {
                    C2141iq.this.m14460j();
                    C2141iq.this.f10250n = 0;
                }
                return null;
            }
        }
    };

    /* renamed from: a */
    public void m14487a(int i) {
        if (i < 10) {
            i = 10;
        } else if (i > 10000) {
            i = 10000;
        }
        this.f10248l = i;
    }

    /* renamed from: a */
    public static void m14488a() {
        ThreadPoolExecutor threadPoolExecutor = f10236b;
        if (threadPoolExecutor != null && !threadPoolExecutor.isShutdown()) {
            f10236b.shutdown();
        }
    }

    /* renamed from: b */
    public static ThreadPoolExecutor m14477b() {
        try {
            if (f10236b == null || f10236b.isShutdown()) {
                f10236b = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(256), f10237q);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f10236b;
    }

    private C2141iq(File file, int i, int i2, long j) {
        this.f10239c = file;
        this.f10243g = i;
        this.f10240d = new File(file, "journal");
        this.f10241e = new File(file, "journal.tmp");
        this.f10242f = new File(file, "journal.bkp");
        this.f10245i = i2;
        this.f10244h = j;
    }

    /* renamed from: a */
    public static C2141iq m14481a(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    m14480a(file2, file3, false);
                }
            }
            C2141iq iqVar = new C2141iq(file, i, i2, j);
            if (iqVar.f10240d.exists()) {
                try {
                    iqVar.m14462h();
                    iqVar.m14461i();
                    iqVar.f10247k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(iqVar.f10240d, true), C2150it.f10279a));
                    return iqVar;
                } catch (Throwable unused) {
                    iqVar.m14465f();
                }
            }
            file.mkdirs();
            C2141iq iqVar2 = new C2141iq(file, i, i2, j);
            iqVar2.m14460j();
            return iqVar2;
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    /* renamed from: h */
    private void m14462h() throws IOException {
        StrictLineReader isVar = new StrictLineReader(new FileInputStream(this.f10240d), C2150it.f10279a);
        try {
            String a = isVar.m14433a();
            String a2 = isVar.m14433a();
            String a3 = isVar.m14433a();
            String a4 = isVar.m14433a();
            String a5 = isVar.m14433a();
            if (!"libcore.io.DiskLruCache".equals(a) || !"1".equals(a2) || !Integer.toString(this.f10243g).equals(a3) || !Integer.toString(this.f10245i).equals(a4) || !"".equals(a5)) {
                throw new IOException("unexpected journal header: [" + a + ", " + a2 + ", " + a4 + ", " + a5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m14469d(isVar.m14433a());
                    i++;
                } catch (EOFException unused) {
                    this.f10250n = i - this.f10249m.size();
                    C2150it.m14430a(isVar);
                    return;
                }
            }
        } catch (Throwable th) {
            C2150it.m14430a(isVar);
            throw th;
        }
    }

    /* renamed from: d */
    private void m14469d(String str) throws IOException {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                str2 = str.substring(i);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.f10249m.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            C2148c cVar = this.f10249m.get(str2);
            if (cVar == null) {
                cVar = new C2148c(str2);
                this.f10249m.put(str2, cVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                cVar.f10270d = true;
                cVar.f10271e = null;
                cVar.m14441a(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                cVar.f10271e = new C2145a(cVar);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    /* renamed from: i */
    private void m14461i() throws IOException {
        m14482a(this.f10241e);
        Iterator<C2148c> it2 = this.f10249m.values().iterator();
        while (it2.hasNext()) {
            C2148c next = it2.next();
            int i = 0;
            if (next.f10271e == null) {
                while (i < this.f10245i) {
                    this.f10246j += next.f10269c[i];
                    i++;
                }
            } else {
                next.f10271e = null;
                while (i < this.f10245i) {
                    m14482a(next.m14447a(i));
                    m14482a(next.m14440b(i));
                    i++;
                }
                it2.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public synchronized void m14460j() throws IOException {
        if (this.f10247k != null) {
            this.f10247k.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f10241e), C2150it.f10279a));
        bufferedWriter.write("libcore.io.DiskLruCache");
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        bufferedWriter.write("1");
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        bufferedWriter.write(Integer.toString(this.f10243g));
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        bufferedWriter.write(Integer.toString(this.f10245i));
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        for (C2148c cVar : this.f10249m.values()) {
            if (cVar.f10271e != null) {
                bufferedWriter.write("DIRTY " + cVar.f10268b + '\n');
            } else {
                bufferedWriter.write("CLEAN " + cVar.f10268b + cVar.m14448a() + '\n');
            }
        }
        bufferedWriter.close();
        if (this.f10240d.exists()) {
            m14480a(this.f10240d, this.f10242f, true);
        }
        m14480a(this.f10241e, this.f10240d, false);
        this.f10242f.delete();
        this.f10247k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f10240d, true), C2150it.f10279a));
    }

    /* renamed from: a */
    private static void m14482a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    private static void m14480a(File file, File file2, boolean z) throws IOException {
        if (z) {
            m14482a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    public synchronized C2147b m14479a(String str) throws IOException {
        m14458l();
        m14466e(str);
        C2148c cVar = this.f10249m.get(str);
        if (cVar == null) {
            return null;
        }
        if (!cVar.f10270d) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.f10245i];
        for (int i = 0; i < this.f10245i; i++) {
            try {
                inputStreamArr[i] = new FileInputStream(cVar.m14447a(i));
            } catch (FileNotFoundException unused) {
                for (int i2 = 0; i2 < this.f10245i && inputStreamArr[i2] != null; i2++) {
                    C2150it.m14430a(inputStreamArr[i2]);
                }
                return null;
            }
        }
        this.f10250n++;
        this.f10247k.append((CharSequence) ("READ " + str + '\n'));
        if (m14459k()) {
            m14477b().submit(this.f10253r);
        }
        return new C2147b(str, cVar.f10272f, inputStreamArr, cVar.f10269c);
    }

    /* renamed from: b */
    public C2145a m14475b(String str) throws IOException {
        return m14478a(str, -1L);
    }

    /* renamed from: a */
    private synchronized C2145a m14478a(String str, long j) throws IOException {
        m14458l();
        m14466e(str);
        C2148c cVar = this.f10249m.get(str);
        if (j != -1 && (cVar == null || cVar.f10272f != j)) {
            return null;
        }
        if (cVar == null) {
            cVar = new C2148c(str);
            this.f10249m.put(str, cVar);
        } else if (cVar.f10271e != null) {
            return null;
        }
        C2145a aVar = new C2145a(cVar);
        cVar.f10271e = aVar;
        Writer writer = this.f10247k;
        writer.write("DIRTY " + str + '\n');
        this.f10247k.flush();
        return aVar;
    }

    /* renamed from: c */
    public File m14474c() {
        return this.f10239c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m14486a(C2145a aVar, boolean z) throws IOException {
        C2148c cVar = aVar.f10257b;
        if (cVar.f10271e == aVar) {
            if (z && !cVar.f10270d) {
                for (int i = 0; i < this.f10245i; i++) {
                    if (!aVar.f10258c[i]) {
                        aVar.m14451b();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!cVar.m14440b(i).exists()) {
                        aVar.m14451b();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.f10245i; i2++) {
                File b = cVar.m14440b(i2);
                if (!z) {
                    m14482a(b);
                } else if (b.exists()) {
                    File a = cVar.m14447a(i2);
                    b.renameTo(a);
                    long j = cVar.f10269c[i2];
                    long length = a.length();
                    cVar.f10269c[i2] = length;
                    this.f10246j = (this.f10246j - j) + length;
                }
            }
            this.f10250n++;
            cVar.f10271e = null;
            if (cVar.f10270d || z) {
                cVar.f10270d = true;
                this.f10247k.write("CLEAN " + cVar.f10268b + cVar.m14448a() + '\n');
                if (z) {
                    long j2 = this.f10252p;
                    this.f10252p = 1 + j2;
                    cVar.f10272f = j2;
                }
            } else {
                this.f10249m.remove(cVar.f10268b);
                this.f10247k.write("REMOVE " + cVar.f10268b + '\n');
            }
            this.f10247k.flush();
            if (this.f10246j > this.f10244h || m14459k()) {
                m14477b().submit(this.f10253r);
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public boolean m14459k() {
        int i = this.f10250n;
        return i >= 2000 && i >= this.f10249m.size();
    }

    /* renamed from: c */
    public synchronized boolean m14472c(String str) throws IOException {
        m14458l();
        m14466e(str);
        C2148c cVar = this.f10249m.get(str);
        if (cVar != null && cVar.f10271e == null) {
            for (int i = 0; i < this.f10245i; i++) {
                File a = cVar.m14447a(i);
                if (a.exists() && !a.delete()) {
                    throw new IOException("failed to delete " + a);
                }
                this.f10246j -= cVar.f10269c[i];
                cVar.f10269c[i] = 0;
            }
            this.f10250n++;
            this.f10247k.append((CharSequence) ("REMOVE " + str + '\n'));
            this.f10249m.remove(str);
            if (m14459k()) {
                m14477b().submit(this.f10253r);
            }
            return true;
        }
        return false;
    }

    /* renamed from: d */
    public synchronized boolean m14471d() {
        return this.f10247k == null;
    }

    /* renamed from: l */
    private void m14458l() {
        if (this.f10247k == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: e */
    public synchronized void m14468e() throws IOException {
        m14458l();
        m14457m();
        this.f10247k.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.f10247k != null) {
            Iterator it2 = new ArrayList(this.f10249m.values()).iterator();
            while (it2.hasNext()) {
                C2148c cVar = (C2148c) it2.next();
                if (cVar.f10271e != null) {
                    cVar.f10271e.m14451b();
                }
            }
            m14457m();
            this.f10247k.close();
            this.f10247k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m14457m() throws IOException {
        while (true) {
            if (this.f10246j > this.f10244h || this.f10249m.size() > this.f10248l) {
                String key = this.f10249m.entrySet().iterator().next().getKey();
                m14472c(key);
                FileOperationListener irVar = this.f10251o;
                if (irVar != null) {
                    irVar.m14434a(key);
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: f */
    public void m14465f() throws IOException {
        close();
        C2150it.m14429a(this.f10239c);
    }

    /* renamed from: e */
    private void m14466e(String str) {
        if (!f10235a.matcher(str).matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.amap.api.a.a.iq$b */
    /* loaded from: classes.dex */
    public final class C2147b implements Closeable {

        /* renamed from: b */
        private final String f10263b;

        /* renamed from: c */
        private final long f10264c;

        /* renamed from: d */
        private final InputStream[] f10265d;

        /* renamed from: e */
        private final long[] f10266e;

        private C2147b(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.f10263b = str;
            this.f10264c = j;
            this.f10265d = inputStreamArr;
            this.f10266e = jArr;
        }

        /* renamed from: a */
        public InputStream m14449a(int i) {
            return this.f10265d[i];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.f10265d) {
                C2150it.m14430a(inputStream);
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.amap.api.a.a.iq$a */
    /* loaded from: classes.dex */
    public final class C2145a {

        /* renamed from: b */
        private final C2148c f10257b;

        /* renamed from: c */
        private final boolean[] f10258c;

        /* renamed from: d */
        private boolean f10259d;

        /* renamed from: e */
        private boolean f10260e;

        private C2145a(C2148c cVar) {
            this.f10257b = cVar;
            this.f10258c = cVar.f10270d ? null : new boolean[C2141iq.this.f10245i];
        }

        /* renamed from: a */
        public OutputStream m14454a(int i) throws IOException {
            FileOutputStream fileOutputStream;
            C2146a aVar;
            if (i < 0 || i >= C2141iq.this.f10245i) {
                throw new IllegalArgumentException("Expected index " + i + " to be greater than 0 and less than the maximum value count of " + C2141iq.this.f10245i);
            }
            synchronized (C2141iq.this) {
                if (this.f10257b.f10271e == this) {
                    if (!this.f10257b.f10270d) {
                        this.f10258c[i] = true;
                    }
                    File b = this.f10257b.m14440b(i);
                    try {
                        fileOutputStream = new FileOutputStream(b);
                    } catch (FileNotFoundException unused) {
                        C2141iq.this.f10239c.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(b);
                        } catch (FileNotFoundException unused2) {
                            return C2141iq.f10238s;
                        }
                    }
                    aVar = new C2146a(fileOutputStream);
                } else {
                    throw new IllegalStateException();
                }
            }
            return aVar;
        }

        /* renamed from: a */
        public void m14455a() throws IOException {
            if (this.f10259d) {
                C2141iq.this.m14486a(this, false);
                C2141iq.this.m14472c(this.f10257b.f10268b);
            } else {
                C2141iq.this.m14486a(this, true);
            }
            this.f10260e = true;
        }

        /* renamed from: b */
        public void m14451b() throws IOException {
            C2141iq.this.m14486a(this, false);
        }

        /* compiled from: DiskLruCache.java */
        /* renamed from: com.amap.api.a.a.iq$a$a */
        /* loaded from: classes.dex */
        private class C2146a extends FilterOutputStream {
            private C2146a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) {
                try {
                    this.out.write(i);
                } catch (IOException unused) {
                    C2145a.this.f10259d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                try {
                    this.out.write(bArr, i, i2);
                } catch (IOException unused) {
                    C2145a.this.f10259d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    this.out.close();
                } catch (IOException unused) {
                    C2145a.this.f10259d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    this.out.flush();
                } catch (IOException unused) {
                    C2145a.this.f10259d = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskLruCache.java */
    /* renamed from: com.amap.api.a.a.iq$c */
    /* loaded from: classes.dex */
    public final class C2148c {

        /* renamed from: b */
        private final String f10268b;

        /* renamed from: c */
        private final long[] f10269c;

        /* renamed from: d */
        private boolean f10270d;

        /* renamed from: e */
        private C2145a f10271e;

        /* renamed from: f */
        private long f10272f;

        private C2148c(String str) {
            this.f10268b = str;
            this.f10269c = new long[C2141iq.this.f10245i];
        }

        /* renamed from: a */
        public String m14448a() throws IOException {
            long[] jArr;
            StringBuilder sb = new StringBuilder();
            for (long j : this.f10269c) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m14441a(String[] strArr) throws IOException {
            if (strArr.length == C2141iq.this.f10245i) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.f10269c[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw m14438b(strArr);
                    }
                }
                return;
            }
            throw m14438b(strArr);
        }

        /* renamed from: b */
        private IOException m14438b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: a */
        public File m14447a(int i) {
            File file = C2141iq.this.f10239c;
            return new File(file, this.f10268b + "." + i);
        }

        /* renamed from: b */
        public File m14440b(int i) {
            File file = C2141iq.this.f10239c;
            return new File(file, this.f10268b + "." + i + ".tmp");
        }
    }
}
