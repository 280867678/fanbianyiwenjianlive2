package com.amap.api.p215b.p216a;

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
/* renamed from: com.amap.api.b.a.bc */
/* loaded from: classes.dex */
public final class C2265bc implements Closeable {

    /* renamed from: c */
    private final File f11094c;

    /* renamed from: d */
    private final File f11095d;

    /* renamed from: e */
    private final File f11096e;

    /* renamed from: f */
    private final File f11097f;

    /* renamed from: g */
    private final int f11098g;

    /* renamed from: h */
    private long f11099h;

    /* renamed from: i */
    private final int f11100i;

    /* renamed from: k */
    private Writer f11102k;

    /* renamed from: n */
    private int f11105n;

    /* renamed from: o */
    private AbstractC2273bd f11106o;

    /* renamed from: a */
    static final Pattern f11090a = Pattern.compile("[a-z0-9_-]{1,120}");

    /* renamed from: q */
    private static final ThreadFactory f11092q = new ThreadFactory() { // from class: com.amap.api.b.a.bc.1

        /* renamed from: a */
        private final AtomicInteger f11109a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "disklrucache#" + this.f11109a.getAndIncrement());
        }
    };

    /* renamed from: b */
    static ThreadPoolExecutor f11091b = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), f11092q);

    /* renamed from: s */
    private static final OutputStream f11093s = new OutputStream() { // from class: com.amap.api.b.a.bc.3
        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
        }
    };

    /* renamed from: j */
    private long f11101j = 0;

    /* renamed from: l */
    private int f11103l = AidConstants.EVENT_REQUEST_STARTED;

    /* renamed from: m */
    private final LinkedHashMap<String, C2272c> f11104m = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: p */
    private long f11107p = 0;

    /* renamed from: r */
    private final Callable<Void> f11108r = new Callable<Void>() { // from class: com.amap.api.b.a.bc.2
        /* renamed from: a */
        public Void call() throws Exception {
            synchronized (C2265bc.this) {
                if (C2265bc.this.f11102k == null) {
                    return null;
                }
                C2265bc.this.m13459k();
                if (C2265bc.this.m13461i()) {
                    C2265bc.this.m13462h();
                    C2265bc.this.f11105n = 0;
                }
                return null;
            }
        }
    };

    /* renamed from: a */
    public void m13487a(int i) {
        if (i < 10) {
            i = 10;
        } else if (i > 10000) {
            i = 10000;
        }
        this.f11103l = i;
    }

    /* renamed from: a */
    public static ThreadPoolExecutor m13488a() {
        try {
            if (f11091b == null || f11091b.isShutdown()) {
                f11091b = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(256), f11092q);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f11091b;
    }

    private C2265bc(File file, int i, int i2, long j) {
        this.f11094c = file;
        this.f11098g = i;
        this.f11095d = new File(file, "journal");
        this.f11096e = new File(file, "journal.tmp");
        this.f11097f = new File(file, "journal.bkp");
        this.f11100i = i2;
        this.f11099h = j;
    }

    /* renamed from: a */
    public static C2265bc m13481a(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    m13480a(file2, file3, false);
                }
            }
            C2265bc bcVar = new C2265bc(file, i, i2, j);
            if (bcVar.f11095d.exists()) {
                try {
                    bcVar.m13465f();
                    bcVar.m13463g();
                    bcVar.f11102k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(bcVar.f11095d, true), C2276bf.f11134a));
                    return bcVar;
                } catch (Throwable unused) {
                    bcVar.m13471d();
                }
            }
            file.mkdirs();
            C2265bc bcVar2 = new C2265bc(file, i, i2, j);
            bcVar2.m13462h();
            return bcVar2;
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    /* renamed from: f */
    private void m13465f() throws IOException {
        C2274be beVar = new C2274be(new FileInputStream(this.f11095d), C2276bf.f11134a);
        try {
            String a = beVar.m13435a();
            String a2 = beVar.m13435a();
            String a3 = beVar.m13435a();
            String a4 = beVar.m13435a();
            String a5 = beVar.m13435a();
            if (!"libcore.io.DiskLruCache".equals(a) || !"1".equals(a2) || !Integer.toString(this.f11098g).equals(a3) || !Integer.toString(this.f11100i).equals(a4) || !"".equals(a5)) {
                throw new IOException("unexpected journal header: [" + a + ", " + a2 + ", " + a4 + ", " + a5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m13469d(beVar.m13435a());
                    i++;
                } catch (EOFException unused) {
                    this.f11105n = i - this.f11104m.size();
                    C2276bf.m13432a(beVar);
                    return;
                }
            }
        } catch (Throwable th) {
            C2276bf.m13432a(beVar);
            throw th;
        }
    }

    /* renamed from: d */
    private void m13469d(String str) throws IOException {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                str2 = str.substring(i);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.f11104m.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            C2272c cVar = this.f11104m.get(str2);
            if (cVar == null) {
                cVar = new C2272c(str2);
                this.f11104m.put(str2, cVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                cVar.f11125d = true;
                cVar.f11126e = null;
                cVar.m13443a(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                cVar.f11126e = new C2269a(cVar);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    /* renamed from: g */
    private void m13463g() throws IOException {
        m13482a(this.f11096e);
        Iterator<C2272c> it2 = this.f11104m.values().iterator();
        while (it2.hasNext()) {
            C2272c next = it2.next();
            int i = 0;
            if (next.f11126e == null) {
                while (i < this.f11100i) {
                    this.f11101j += next.f11124c[i];
                    i++;
                }
            } else {
                next.f11126e = null;
                while (i < this.f11100i) {
                    m13482a(next.m13449a(i));
                    m13482a(next.m13442b(i));
                    i++;
                }
                it2.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public synchronized void m13462h() throws IOException {
        if (this.f11102k != null) {
            this.f11102k.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f11096e), C2276bf.f11134a));
        bufferedWriter.write("libcore.io.DiskLruCache");
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        bufferedWriter.write("1");
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        bufferedWriter.write(Integer.toString(this.f11098g));
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        bufferedWriter.write(Integer.toString(this.f11100i));
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
        for (C2272c cVar : this.f11104m.values()) {
            if (cVar.f11126e != null) {
                bufferedWriter.write("DIRTY " + cVar.f11123b + '\n');
            } else {
                bufferedWriter.write("CLEAN " + cVar.f11123b + cVar.m13450a() + '\n');
            }
        }
        bufferedWriter.close();
        if (this.f11095d.exists()) {
            m13480a(this.f11095d, this.f11097f, true);
        }
        m13480a(this.f11096e, this.f11095d, false);
        this.f11097f.delete();
        this.f11102k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f11095d, true), C2276bf.f11134a));
    }

    /* renamed from: a */
    private static void m13482a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    private static void m13480a(File file, File file2, boolean z) throws IOException {
        if (z) {
            m13482a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    public synchronized C2271b m13479a(String str) throws IOException {
        m13460j();
        m13466e(str);
        C2272c cVar = this.f11104m.get(str);
        if (cVar == null) {
            return null;
        }
        if (!cVar.f11125d) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.f11100i];
        for (int i = 0; i < this.f11100i; i++) {
            try {
                inputStreamArr[i] = new FileInputStream(cVar.m13449a(i));
            } catch (FileNotFoundException unused) {
                for (int i2 = 0; i2 < this.f11100i && inputStreamArr[i2] != null; i2++) {
                    C2276bf.m13432a(inputStreamArr[i2]);
                }
                return null;
            }
        }
        this.f11105n++;
        this.f11102k.append((CharSequence) ("READ " + str + '\n'));
        if (m13461i()) {
            m13488a().submit(this.f11108r);
        }
        return new C2271b(str, cVar.f11127f, inputStreamArr, cVar.f11124c);
    }

    /* renamed from: b */
    public C2269a m13475b(String str) throws IOException {
        return m13478a(str, -1L);
    }

    /* renamed from: a */
    private synchronized C2269a m13478a(String str, long j) throws IOException {
        m13460j();
        m13466e(str);
        C2272c cVar = this.f11104m.get(str);
        if (j != -1 && (cVar == null || cVar.f11127f != j)) {
            return null;
        }
        if (cVar == null) {
            cVar = new C2272c(str);
            this.f11104m.put(str, cVar);
        } else if (cVar.f11126e != null) {
            return null;
        }
        C2269a aVar = new C2269a(cVar);
        cVar.f11126e = aVar;
        Writer writer = this.f11102k;
        writer.write("DIRTY " + str + '\n');
        this.f11102k.flush();
        return aVar;
    }

    /* renamed from: b */
    public File m13477b() {
        return this.f11094c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m13486a(C2269a aVar, boolean z) throws IOException {
        C2272c cVar = aVar.f11112b;
        if (cVar.f11126e == aVar) {
            if (z && !cVar.f11125d) {
                for (int i = 0; i < this.f11100i; i++) {
                    if (!aVar.f11113c[i]) {
                        aVar.m13453b();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!cVar.m13442b(i).exists()) {
                        aVar.m13453b();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.f11100i; i2++) {
                File b = cVar.m13442b(i2);
                if (!z) {
                    m13482a(b);
                } else if (b.exists()) {
                    File a = cVar.m13449a(i2);
                    b.renameTo(a);
                    long j = cVar.f11124c[i2];
                    long length = a.length();
                    cVar.f11124c[i2] = length;
                    this.f11101j = (this.f11101j - j) + length;
                }
            }
            this.f11105n++;
            cVar.f11126e = null;
            if (cVar.f11125d || z) {
                cVar.f11125d = true;
                this.f11102k.write("CLEAN " + cVar.f11123b + cVar.m13450a() + '\n');
                if (z) {
                    long j2 = this.f11107p;
                    this.f11107p = 1 + j2;
                    cVar.f11127f = j2;
                }
            } else {
                this.f11104m.remove(cVar.f11123b);
                this.f11102k.write("REMOVE " + cVar.f11123b + '\n');
            }
            this.f11102k.flush();
            if (this.f11101j > this.f11099h || m13461i()) {
                m13488a().submit(this.f11108r);
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public boolean m13461i() {
        int i = this.f11105n;
        return i >= 2000 && i >= this.f11104m.size();
    }

    /* renamed from: c */
    public synchronized boolean m13472c(String str) throws IOException {
        m13460j();
        m13466e(str);
        C2272c cVar = this.f11104m.get(str);
        if (cVar != null && cVar.f11126e == null) {
            for (int i = 0; i < this.f11100i; i++) {
                File a = cVar.m13449a(i);
                if (a.exists() && !a.delete()) {
                    throw new IOException("failed to delete " + a);
                }
                this.f11101j -= cVar.f11124c[i];
                cVar.f11124c[i] = 0;
            }
            this.f11105n++;
            this.f11102k.append((CharSequence) ("REMOVE " + str + '\n'));
            this.f11104m.remove(str);
            if (m13461i()) {
                m13488a().submit(this.f11108r);
            }
            return true;
        }
        return false;
    }

    /* renamed from: j */
    private void m13460j() {
        if (this.f11102k == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: c */
    public synchronized void m13474c() throws IOException {
        m13460j();
        m13459k();
        this.f11102k.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.f11102k != null) {
            Iterator it2 = new ArrayList(this.f11104m.values()).iterator();
            while (it2.hasNext()) {
                C2272c cVar = (C2272c) it2.next();
                if (cVar.f11126e != null) {
                    cVar.f11126e.m13453b();
                }
            }
            m13459k();
            this.f11102k.close();
            this.f11102k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m13459k() throws IOException {
        while (true) {
            if (this.f11101j > this.f11099h || this.f11104m.size() > this.f11103l) {
                String key = this.f11104m.entrySet().iterator().next().getKey();
                m13472c(key);
                AbstractC2273bd bdVar = this.f11106o;
                if (bdVar != null) {
                    bdVar.m13436a(key);
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: d */
    public void m13471d() throws IOException {
        close();
        C2276bf.m13431a(this.f11094c);
    }

    /* renamed from: e */
    private void m13466e(String str) {
        if (!f11090a.matcher(str).matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.amap.api.b.a.bc$b */
    /* loaded from: classes.dex */
    public final class C2271b implements Closeable {

        /* renamed from: b */
        private final String f11118b;

        /* renamed from: c */
        private final long f11119c;

        /* renamed from: d */
        private final InputStream[] f11120d;

        /* renamed from: e */
        private final long[] f11121e;

        private C2271b(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.f11118b = str;
            this.f11119c = j;
            this.f11120d = inputStreamArr;
            this.f11121e = jArr;
        }

        /* renamed from: a */
        public InputStream m13451a(int i) {
            return this.f11120d[i];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.f11120d) {
                C2276bf.m13432a(inputStream);
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.amap.api.b.a.bc$a */
    /* loaded from: classes.dex */
    public final class C2269a {

        /* renamed from: b */
        private final C2272c f11112b;

        /* renamed from: c */
        private final boolean[] f11113c;

        /* renamed from: d */
        private boolean f11114d;

        /* renamed from: e */
        private boolean f11115e;

        private C2269a(C2272c cVar) {
            this.f11112b = cVar;
            this.f11113c = cVar.f11125d ? null : new boolean[C2265bc.this.f11100i];
        }

        /* renamed from: a */
        public OutputStream m13456a(int i) throws IOException {
            FileOutputStream fileOutputStream;
            C2270a aVar;
            if (i < 0 || i >= C2265bc.this.f11100i) {
                throw new IllegalArgumentException("Expected index " + i + " to be greater than 0 and less than the maximum value count of " + C2265bc.this.f11100i);
            }
            synchronized (C2265bc.this) {
                if (this.f11112b.f11126e == this) {
                    if (!this.f11112b.f11125d) {
                        this.f11113c[i] = true;
                    }
                    File b = this.f11112b.m13442b(i);
                    try {
                        fileOutputStream = new FileOutputStream(b);
                    } catch (FileNotFoundException unused) {
                        C2265bc.this.f11094c.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(b);
                        } catch (FileNotFoundException unused2) {
                            return C2265bc.f11093s;
                        }
                    }
                    aVar = new C2270a(fileOutputStream);
                } else {
                    throw new IllegalStateException();
                }
            }
            return aVar;
        }

        /* renamed from: a */
        public void m13457a() throws IOException {
            if (this.f11114d) {
                C2265bc.this.m13486a(this, false);
                C2265bc.this.m13472c(this.f11112b.f11123b);
            } else {
                C2265bc.this.m13486a(this, true);
            }
            this.f11115e = true;
        }

        /* renamed from: b */
        public void m13453b() throws IOException {
            C2265bc.this.m13486a(this, false);
        }

        /* compiled from: DiskLruCache.java */
        /* renamed from: com.amap.api.b.a.bc$a$a */
        /* loaded from: classes.dex */
        private class C2270a extends FilterOutputStream {
            private C2270a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) {
                try {
                    this.out.write(i);
                } catch (IOException unused) {
                    C2269a.this.f11114d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                try {
                    this.out.write(bArr, i, i2);
                } catch (IOException unused) {
                    C2269a.this.f11114d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    this.out.close();
                } catch (IOException unused) {
                    C2269a.this.f11114d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    this.out.flush();
                } catch (IOException unused) {
                    C2269a.this.f11114d = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskLruCache.java */
    /* renamed from: com.amap.api.b.a.bc$c */
    /* loaded from: classes.dex */
    public final class C2272c {

        /* renamed from: b */
        private final String f11123b;

        /* renamed from: c */
        private final long[] f11124c;

        /* renamed from: d */
        private boolean f11125d;

        /* renamed from: e */
        private C2269a f11126e;

        /* renamed from: f */
        private long f11127f;

        private C2272c(String str) {
            this.f11123b = str;
            this.f11124c = new long[C2265bc.this.f11100i];
        }

        /* renamed from: a */
        public String m13450a() throws IOException {
            long[] jArr;
            StringBuilder sb = new StringBuilder();
            for (long j : this.f11124c) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m13443a(String[] strArr) throws IOException {
            if (strArr.length == C2265bc.this.f11100i) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.f11124c[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw m13440b(strArr);
                    }
                }
                return;
            }
            throw m13440b(strArr);
        }

        /* renamed from: b */
        private IOException m13440b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: a */
        public File m13449a(int i) {
            File file = C2265bc.this.f11094c;
            return new File(file, this.f11123b + "." + i);
        }

        /* renamed from: b */
        public File m13442b(int i) {
            File file = C2265bc.this.f11094c;
            return new File(file, this.f11123b + "." + i + ".tmp");
        }
    }
}
