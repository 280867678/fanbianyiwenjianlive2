package com.squareup.okhttp.internal;

import com.tomatolive.library.utils.ConstantUtils;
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
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import okio.AbstractC20177d;
import okio.AbstractC20178e;
import okio.C20173c;
import okio.C20188o;

/* renamed from: com.squareup.okhttp.internal.b */
/* loaded from: classes5.dex */
public final class C11862b implements Closeable {

    /* renamed from: a */
    static final String f40301a = "journal";

    /* renamed from: b */
    static final String f40302b = "journal.tmp";

    /* renamed from: c */
    static final String f40303c = "journal.bkp";

    /* renamed from: d */
    static final String f40304d = "libcore.io.DiskLruCache";

    /* renamed from: e */
    static final String f40305e = "1";

    /* renamed from: f */
    static final long f40306f = -1;

    /* renamed from: i */
    private static final String f40308i = "CLEAN";

    /* renamed from: j */
    private static final String f40309j = "DIRTY";

    /* renamed from: k */
    private static final String f40310k = "REMOVE";

    /* renamed from: l */
    private static final String f40311l = "READ";

    /* renamed from: m */
    private final File f40314m;

    /* renamed from: n */
    private final File f40315n;

    /* renamed from: o */
    private final File f40316o;

    /* renamed from: p */
    private final File f40317p;

    /* renamed from: q */
    private final int f40318q;

    /* renamed from: r */
    private long f40319r;

    /* renamed from: s */
    private final int f40320s;

    /* renamed from: u */
    private AbstractC20177d f40322u;

    /* renamed from: w */
    private int f40324w;

    /* renamed from: g */
    static final Pattern f40307g = Pattern.compile("[a-z0-9_-]{1,64}");

    /* renamed from: z */
    private static final OutputStream f40312z = new OutputStream() { // from class: com.squareup.okhttp.internal.b.2
        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
        }
    };

    /* renamed from: t */
    private long f40321t = 0;

    /* renamed from: v */
    private final LinkedHashMap<String, C11867b> f40323v = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: x */
    private long f40325x = 0;

    /* renamed from: h */
    final ThreadPoolExecutor f40313h = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), C11892i.m32360a("OkHttp DiskLruCache", true));

    /* renamed from: y */
    private final Runnable f40326y = new Runnable() { // from class: com.squareup.okhttp.internal.b.1
        @Override // java.lang.Runnable
        public void run() {
            synchronized (C11862b.this) {
                if (C11862b.this.f40322u != null) {
                    try {
                        C11862b.this.m32469m();
                        if (C11862b.this.m32471k()) {
                            C11862b.this.m32472j();
                            C11862b.this.f40324w = 0;
                        }
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    };

    private C11862b(File file, int i, int i2, long j) {
        this.f40314m = file;
        this.f40318q = i;
        this.f40315n = new File(file, f40301a);
        this.f40316o = new File(file, f40302b);
        this.f40317p = new File(file, f40303c);
        this.f40320s = i2;
        this.f40319r = j;
    }

    /* renamed from: a */
    public static C11862b m32495a(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            File file2 = new File(file, f40303c);
            if (file2.exists()) {
                File file3 = new File(file, f40301a);
                if (file3.exists()) {
                    file2.delete();
                } else {
                    m32494a(file2, file3, false);
                }
            }
            C11862b bVar = new C11862b(file, i, i2, j);
            if (bVar.f40315n.exists()) {
                try {
                    bVar.m32474h();
                    bVar.m32473i();
                    bVar.f40322u = C20188o.m7402a(C20188o.m7407a(new FileOutputStream(bVar.f40315n, true)));
                    return bVar;
                } catch (IOException e) {
                    C11886g a = C11886g.m32386a();
                    a.m32385a("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    bVar.m32477f();
                }
            }
            file.mkdirs();
            C11862b bVar2 = new C11862b(file, i, i2, j);
            bVar2.m32472j();
            return bVar2;
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    /* renamed from: h */
    private void m32474h() throws IOException {
        AbstractC20178e a = C20188o.m7401a(C20188o.m7410a(this.f40315n));
        try {
            String u = a.mo7326u();
            String u2 = a.mo7326u();
            String u3 = a.mo7326u();
            String u4 = a.mo7326u();
            String u5 = a.mo7326u();
            if (!f40304d.equals(u) || !"1".equals(u2) || !Integer.toString(this.f40318q).equals(u3) || !Integer.toString(this.f40320s).equals(u4) || !"".equals(u5)) {
                throw new IOException("unexpected journal header: [" + u + ", " + u2 + ", " + u4 + ", " + u5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m32481d(a.mo7326u());
                    i++;
                } catch (EOFException unused) {
                    this.f40324w = i - this.f40323v.size();
                    C11892i.m32366a(a);
                    return;
                }
            }
        } catch (Throwable th) {
            C11892i.m32366a(a);
            throw th;
        }
    }

    /* renamed from: d */
    private void m32481d(String str) throws IOException {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                str2 = str.substring(i);
                if (indexOf == 6 && str.startsWith(f40310k)) {
                    this.f40323v.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            C11867b bVar = this.f40323v.get(str2);
            if (bVar == null) {
                bVar = new C11867b(str2);
                this.f40323v.put(str2, bVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith(f40308i)) {
                String[] split = str.substring(indexOf2 + 1).split(ConstantUtils.PLACEHOLDER_STR_ONE);
                bVar.f40337d = true;
                bVar.f40338e = null;
                bVar.m32450a(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith(f40309j)) {
                bVar.f40338e = new C11865a(bVar);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith(f40311l)) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    /* renamed from: i */
    private void m32473i() throws IOException {
        m32496a(this.f40316o);
        Iterator<C11867b> it2 = this.f40323v.values().iterator();
        while (it2.hasNext()) {
            C11867b next = it2.next();
            int i = 0;
            if (next.f40338e == null) {
                while (i < this.f40320s) {
                    this.f40321t += next.f40336c[i];
                    i++;
                }
            } else {
                next.f40338e = null;
                while (i < this.f40320s) {
                    m32496a(next.m32456a(i));
                    m32496a(next.m32449b(i));
                    i++;
                }
                it2.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public synchronized void m32472j() throws IOException {
        if (this.f40322u != null) {
            this.f40322u.close();
        }
        AbstractC20177d a = C20188o.m7402a(C20188o.m7407a(new FileOutputStream(this.f40316o)));
        a.mo7384b(f40304d).mo7371m(10);
        a.mo7384b("1").mo7371m(10);
        a.mo7384b(Integer.toString(this.f40318q)).mo7371m(10);
        a.mo7384b(Integer.toString(this.f40320s)).mo7371m(10);
        a.mo7371m(10);
        for (C11867b bVar : this.f40323v.values()) {
            if (bVar.f40338e != null) {
                a.mo7384b(f40309j).mo7371m(32);
                a.mo7384b(bVar.f40335b);
                a.mo7371m(10);
            } else {
                a.mo7384b(f40308i).mo7371m(32);
                a.mo7384b(bVar.f40335b);
                a.mo7384b(bVar.m32457a());
                a.mo7371m(10);
            }
        }
        a.close();
        if (this.f40315n.exists()) {
            m32494a(this.f40315n, this.f40317p, true);
        }
        m32494a(this.f40316o, this.f40315n, false);
        this.f40317p.delete();
        this.f40322u = C20188o.m7402a(C20188o.m7407a(new FileOutputStream(this.f40315n, true)));
    }

    /* renamed from: a */
    private static void m32496a(File file) throws IOException {
        if (!file.delete() && file.exists()) {
            throw new IOException("failed to delete " + file);
        }
    }

    /* renamed from: a */
    private static void m32494a(File file, File file2, boolean z) throws IOException {
        if (z) {
            m32496a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    public synchronized C11868c m32492a(String str) throws IOException {
        m32470l();
        m32478e(str);
        C11867b bVar = this.f40323v.get(str);
        if (bVar == null) {
            return null;
        }
        if (!bVar.f40337d) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.f40320s];
        for (int i = 0; i < this.f40320s; i++) {
            try {
                inputStreamArr[i] = new FileInputStream(bVar.m32456a(i));
            } catch (FileNotFoundException unused) {
                for (int i2 = 0; i2 < this.f40320s && inputStreamArr[i2] != null; i2++) {
                    C11892i.m32366a(inputStreamArr[i2]);
                }
                return null;
            }
        }
        this.f40324w++;
        this.f40322u.mo7384b(f40311l).mo7371m(32).mo7384b(str).mo7371m(10);
        if (m32471k()) {
            this.f40313h.execute(this.f40326y);
        }
        return new C11868c(str, bVar.f40339f, inputStreamArr, bVar.f40336c);
    }

    /* renamed from: b */
    public C11865a m32487b(String str) throws IOException {
        return m32491a(str, -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized C11865a m32491a(String str, long j) throws IOException {
        m32470l();
        m32478e(str);
        C11867b bVar = this.f40323v.get(str);
        if (j != -1 && (bVar == null || bVar.f40339f != j)) {
            return null;
        }
        if (bVar == null) {
            bVar = new C11867b(str);
            this.f40323v.put(str, bVar);
        } else if (bVar.f40338e != null) {
            return null;
        }
        C11865a aVar = new C11865a(bVar);
        bVar.f40338e = aVar;
        this.f40322u.mo7384b(f40309j).mo7371m(32).mo7384b(str).mo7371m(10);
        this.f40322u.flush();
        return aVar;
    }

    /* renamed from: a */
    public File m32503a() {
        return this.f40314m;
    }

    /* renamed from: b */
    public synchronized long m32490b() {
        return this.f40319r;
    }

    /* renamed from: a */
    public synchronized void m32502a(long j) {
        this.f40319r = j;
        this.f40313h.execute(this.f40326y);
    }

    /* renamed from: c */
    public synchronized long m32486c() {
        return this.f40321t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m32501a(C11865a aVar, boolean z) throws IOException {
        C11867b bVar = aVar.f40329b;
        if (bVar.f40338e == aVar) {
            if (z && !bVar.f40337d) {
                for (int i = 0; i < this.f40320s; i++) {
                    if (!aVar.f40330c[i]) {
                        aVar.m32463b();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!bVar.m32449b(i).exists()) {
                        aVar.m32463b();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.f40320s; i2++) {
                File b = bVar.m32449b(i2);
                if (!z) {
                    m32496a(b);
                } else if (b.exists()) {
                    File a = bVar.m32456a(i2);
                    b.renameTo(a);
                    long j = bVar.f40336c[i2];
                    long length = a.length();
                    bVar.f40336c[i2] = length;
                    this.f40321t = (this.f40321t - j) + length;
                }
            }
            this.f40324w++;
            bVar.f40338e = null;
            if (bVar.f40337d || z) {
                bVar.f40337d = true;
                this.f40322u.mo7384b(f40308i).mo7371m(32);
                this.f40322u.mo7384b(bVar.f40335b);
                this.f40322u.mo7384b(bVar.m32457a());
                this.f40322u.mo7371m(10);
                if (z) {
                    long j2 = this.f40325x;
                    this.f40325x = 1 + j2;
                    bVar.f40339f = j2;
                }
            } else {
                this.f40323v.remove(bVar.f40335b);
                this.f40322u.mo7384b(f40310k).mo7371m(32);
                this.f40322u.mo7384b(bVar.f40335b);
                this.f40322u.mo7371m(10);
            }
            this.f40322u.flush();
            if (this.f40321t > this.f40319r || m32471k()) {
                this.f40313h.execute(this.f40326y);
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public boolean m32471k() {
        int i = this.f40324w;
        return i >= 2000 && i >= this.f40323v.size();
    }

    /* renamed from: c */
    public synchronized boolean m32484c(String str) throws IOException {
        m32470l();
        m32478e(str);
        C11867b bVar = this.f40323v.get(str);
        if (bVar != null && bVar.f40338e == null) {
            for (int i = 0; i < this.f40320s; i++) {
                m32496a(bVar.m32456a(i));
                this.f40321t -= bVar.f40336c[i];
                bVar.f40336c[i] = 0;
            }
            this.f40324w++;
            this.f40322u.mo7384b(f40310k).mo7371m(32).mo7384b(str).mo7371m(10);
            this.f40323v.remove(str);
            if (m32471k()) {
                this.f40313h.execute(this.f40326y);
            }
            return true;
        }
        return false;
    }

    /* renamed from: d */
    public boolean m32483d() {
        return this.f40322u == null;
    }

    /* renamed from: l */
    private void m32470l() {
        if (this.f40322u == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: e */
    public synchronized void m32480e() throws IOException {
        m32470l();
        m32469m();
        this.f40322u.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.f40322u != null) {
            for (Object obj : this.f40323v.values().toArray()) {
                C11867b bVar = (C11867b) obj;
                if (bVar.f40338e != null) {
                    bVar.f40338e.m32463b();
                }
            }
            m32469m();
            this.f40322u.close();
            this.f40322u = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m32469m() throws IOException {
        while (this.f40321t > this.f40319r) {
            m32484c(this.f40323v.entrySet().iterator().next().getKey());
        }
    }

    /* renamed from: f */
    public void m32477f() throws IOException {
        close();
        C11892i.m32364a(this.f40314m);
    }

    /* renamed from: e */
    private void m32478e(String str) {
        if (!f40307g.matcher(str).matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + "\"");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m32488b(InputStream inputStream) throws IOException {
        try {
            C20173c cVar = new C20173c();
            cVar.mo7386a(C20188o.m7409a(inputStream));
            return cVar.mo7328s();
        } finally {
            C11892i.m32366a(inputStream);
        }
    }

    /* renamed from: com.squareup.okhttp.internal.b$c */
    /* loaded from: classes5.dex */
    public final class C11868c implements Closeable {

        /* renamed from: b */
        private final String f40341b;

        /* renamed from: c */
        private final long f40342c;

        /* renamed from: d */
        private final InputStream[] f40343d;

        /* renamed from: e */
        private final long[] f40344e;

        private C11868c(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.f40341b = str;
            this.f40342c = j;
            this.f40343d = inputStreamArr;
            this.f40344e = jArr;
        }

        /* renamed from: a */
        public C11865a m32443a() throws IOException {
            return C11862b.this.m32491a(this.f40341b, this.f40342c);
        }

        /* renamed from: a */
        public InputStream m32441a(int i) {
            return this.f40343d[i];
        }

        /* renamed from: b */
        public String m32435b(int i) throws IOException {
            return C11862b.m32488b(m32441a(i));
        }

        /* renamed from: c */
        public long m32433c(int i) {
            return this.f40344e[i];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.f40343d) {
                C11892i.m32366a(inputStream);
            }
        }
    }

    /* renamed from: com.squareup.okhttp.internal.b$a */
    /* loaded from: classes5.dex */
    public final class C11865a {

        /* renamed from: b */
        private final C11867b f40329b;

        /* renamed from: c */
        private final boolean[] f40330c;

        /* renamed from: d */
        private boolean f40331d;

        /* renamed from: e */
        private boolean f40332e;

        private C11865a(C11867b bVar) {
            this.f40329b = bVar;
            this.f40330c = bVar.f40337d ? null : new boolean[C11862b.this.f40320s];
        }

        /* renamed from: a */
        public InputStream m32468a(int i) throws IOException {
            synchronized (C11862b.this) {
                if (this.f40329b.f40338e != this) {
                    throw new IllegalStateException();
                } else if (!this.f40329b.f40337d) {
                    return null;
                } else {
                    try {
                        return new FileInputStream(this.f40329b.m32456a(i));
                    } catch (FileNotFoundException unused) {
                        return null;
                    }
                }
            }
        }

        /* renamed from: b */
        public String m32462b(int i) throws IOException {
            InputStream a = m32468a(i);
            if (a != null) {
                return C11862b.m32488b(a);
            }
            return null;
        }

        /* renamed from: c */
        public OutputStream m32459c(int i) throws IOException {
            FileOutputStream fileOutputStream;
            C11866a aVar;
            synchronized (C11862b.this) {
                if (this.f40329b.f40338e == this) {
                    if (!this.f40329b.f40337d) {
                        this.f40330c[i] = true;
                    }
                    File b = this.f40329b.m32449b(i);
                    try {
                        fileOutputStream = new FileOutputStream(b);
                    } catch (FileNotFoundException unused) {
                        C11862b.this.f40314m.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(b);
                        } catch (FileNotFoundException unused2) {
                            return C11862b.f40312z;
                        }
                    }
                    aVar = new C11866a(fileOutputStream);
                } else {
                    throw new IllegalStateException();
                }
            }
            return aVar;
        }

        /* renamed from: a */
        public void m32467a(int i, String str) throws IOException {
            AbstractC20177d a = C20188o.m7402a(C20188o.m7407a(m32459c(i)));
            a.mo7384b(str);
            a.close();
        }

        public void a() throws IOException {
            if (this.f40331d) {
                C11862b.this.m32501a(this, false);
                C11862b.this.m32484c(this.f40329b.f40335b);
            } else {
                C11862b.this.m32501a(this, true);
            }
            this.f40332e = true;
        }

        /* renamed from: b */
        public void m32463b() throws IOException {
            C11862b.this.m32501a(this, false);
        }

        /* renamed from: c */
        public void m32460c() {
            if (!this.f40332e) {
                try {
                    m32463b();
                } catch (IOException unused) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.squareup.okhttp.internal.b$a$a */
        /* loaded from: classes5.dex */
        public class C11866a extends FilterOutputStream {
            private C11866a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) {
                try {
                    this.out.write(i);
                } catch (IOException unused) {
                    C11865a.this.f40331d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                try {
                    this.out.write(bArr, i, i2);
                } catch (IOException unused) {
                    C11865a.this.f40331d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    this.out.close();
                } catch (IOException unused) {
                    C11865a.this.f40331d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    this.out.flush();
                } catch (IOException unused) {
                    C11865a.this.f40331d = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.squareup.okhttp.internal.b$b */
    /* loaded from: classes5.dex */
    public final class C11867b {

        /* renamed from: b */
        private final String f40335b;

        /* renamed from: c */
        private final long[] f40336c;

        /* renamed from: d */
        private boolean f40337d;

        /* renamed from: e */
        private C11865a f40338e;

        /* renamed from: f */
        private long f40339f;

        private C11867b(String str) {
            this.f40335b = str;
            this.f40336c = new long[C11862b.this.f40320s];
        }

        /* renamed from: a */
        public String m32457a() throws IOException {
            long[] jArr;
            StringBuilder sb = new StringBuilder();
            for (long j : this.f40336c) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m32450a(String[] strArr) throws IOException {
            if (strArr.length == C11862b.this.f40320s) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.f40336c[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw m32447b(strArr);
                    }
                }
                return;
            }
            throw m32447b(strArr);
        }

        /* renamed from: b */
        private IOException m32447b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: a */
        public File m32456a(int i) {
            File file = C11862b.this.f40314m;
            return new File(file, this.f40335b + "." + i);
        }

        /* renamed from: b */
        public File m32449b(int i) {
            File file = C11862b.this.f40314m;
            return new File(file, this.f40335b + "." + i + ".tmp");
        }
    }
}
