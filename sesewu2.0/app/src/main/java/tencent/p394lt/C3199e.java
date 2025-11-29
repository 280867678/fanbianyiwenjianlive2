package tencent.p394lt;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import tencent.p363kt.C3002e;
import tencent.p549qt.FileSystem;
import tencent.p580rt.C5248f;
import tencent.p583s1.outline;
import tencent.p704vt.AbstractC5977y;
import tencent.p704vt.BufferedSink;
import tencent.p704vt.C5973p;
import tencent.p704vt.Okio;
import tencent.p704vt.RealBufferedSink;
import tencent.p704vt.RealBufferedSource;
import tencent.p704vt.Sink;

/* compiled from: DiskLruCache.java */
/* renamed from: tencent.lt.e */
/* loaded from: classes.dex */
public final class C3199e implements Closeable, Flushable {

    /* renamed from: u */
    public static final Pattern f13573u = Pattern.compile("[a-z0-9_-]{1,120}");

    /* renamed from: a */
    public final FileSystem f13574a;

    /* renamed from: b */
    public final File f13575b;

    /* renamed from: c */
    public final File f13576c;

    /* renamed from: d */
    public final File f13577d;

    /* renamed from: e */
    public final File f13578e;

    /* renamed from: f */
    public final int f13579f;

    /* renamed from: g */
    public long f13580g;

    /* renamed from: h */
    public final int f13581h;

    /* renamed from: j */
    public BufferedSink f13583j;

    /* renamed from: l */
    public int f13585l;

    /* renamed from: m */
    public boolean f13586m;

    /* renamed from: n */
    public boolean f13587n;

    /* renamed from: o */
    public boolean f13588o;

    /* renamed from: p */
    public boolean f13589p;

    /* renamed from: q */
    public boolean f13590q;

    /* renamed from: s */
    public final Executor f13592s;

    /* renamed from: i */
    public long f13582i = 0;

    /* renamed from: k */
    public final LinkedHashMap<String, C3204d> f13584k = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: r */
    public long f13591r = 0;

    /* renamed from: t */
    public final Runnable f13593t = new RunnableC3200a();

    /* compiled from: DiskLruCache.java */
    /* renamed from: tencent.lt.e$a */
    /* loaded from: classes.dex */
    public class RunnableC3200a implements Runnable {
        public RunnableC3200a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (C3199e.this) {
                C3199e eVar = C3199e.this;
                if (!(!eVar.f13587n) && !eVar.f13588o) {
                    try {
                        eVar.m7098o0();
                    } catch (IOException unused) {
                        C3199e.this.f13589p = true;
                    }
                    try {
                        if (C3199e.this.m7106W()) {
                            C3199e.this.m7100m0();
                            C3199e.this.f13585l = 0;
                        }
                    } catch (IOException unused2) {
                        C3199e eVar2 = C3199e.this;
                        eVar2.f13590q = true;
                        Logger logger = Okio.f22808a;
                        eVar2.f13583j = new RealBufferedSink(new C5973p());
                    }
                }
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: tencent.lt.e$b */
    /* loaded from: classes.dex */
    public class C3201b extends FaultHidingSink {
        public C3201b(Sink xVar) {
            super(xVar);
        }

        @Override // tencent.p394lt.FaultHidingSink
        /* renamed from: b */
        public void mo7087b(IOException iOException) {
            C3199e.this.f13586m = true;
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: tencent.lt.e$c */
    /* loaded from: classes.dex */
    public final class C3202c {

        /* renamed from: a */
        public final C3204d f13594a;

        /* renamed from: b */
        public final boolean[] f13595b;

        /* renamed from: c */
        public boolean f13596c;

        /* compiled from: DiskLruCache.java */
        /* renamed from: tencent.lt.e$c$a */
        /* loaded from: classes.dex */
        public class C3203a extends FaultHidingSink {
            public C3203a(Sink xVar) {
                super(xVar);
            }

            @Override // tencent.p394lt.FaultHidingSink
            /* renamed from: b */
            public void mo7087b(IOException iOException) {
                synchronized (C3199e.this) {
                    C3202c.this.m7092c();
                }
            }
        }

        public C3202c(C3204d dVar) {
            this.f13594a = dVar;
            this.f13595b = dVar.f13601e ? null : new boolean[C3199e.this.f13581h];
        }

        /* renamed from: a */
        public void m7094a() {
            synchronized (C3199e.this) {
                if (!this.f13596c) {
                    if (this.f13594a.f13602f == this) {
                        C3199e.this.m7095s(this, false);
                    }
                    this.f13596c = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        /* renamed from: b */
        public void m7093b() {
            synchronized (C3199e.this) {
                if (!this.f13596c) {
                    if (this.f13594a.f13602f == this) {
                        C3199e.this.m7095s(this, true);
                    }
                    this.f13596c = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        /* renamed from: c */
        public void m7092c() {
            if (this.f13594a.f13602f == this) {
                int i = 0;
                while (true) {
                    C3199e eVar = C3199e.this;
                    if (i < eVar.f13581h) {
                        try {
                            ((FileSystem.C4717a) eVar.f13574a).m4471a(this.f13594a.f13600d[i]);
                        } catch (IOException unused) {
                        }
                        i++;
                    } else {
                        this.f13594a.f13602f = null;
                        return;
                    }
                }
            }
        }

        /* renamed from: d */
        public Sink m7091d(int i) {
            Sink xVar;
            File file;
            synchronized (C3199e.this) {
                if (!this.f13596c) {
                    C3204d dVar = this.f13594a;
                    if (dVar.f13602f != this) {
                        Logger logger = Okio.f22808a;
                        return new C5973p();
                    }
                    if (!dVar.f13601e) {
                        this.f13595b[i] = true;
                    }
                    File file2 = dVar.f13600d[i];
                    try {
                        Objects.requireNonNull((FileSystem.C4717a) C3199e.this.f13574a);
                        try {
                            xVar = Okio.m2099c(file2);
                        } catch (FileNotFoundException unused) {
                            file.getParentFile().mkdirs();
                            xVar = Okio.m2099c(file);
                        }
                        return new C3203a(xVar);
                    } catch (FileNotFoundException unused2) {
                        Logger logger2 = Okio.f22808a;
                        return new C5973p();
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: tencent.lt.e$d */
    /* loaded from: classes.dex */
    public final class C3204d {

        /* renamed from: a */
        public final String f13597a;

        /* renamed from: b */
        public final long[] f13598b;

        /* renamed from: c */
        public final File[] f13599c;

        /* renamed from: d */
        public final File[] f13600d;

        /* renamed from: e */
        public boolean f13601e;

        /* renamed from: f */
        public C3202c f13602f;

        /* renamed from: g */
        public long f13603g;

        public C3204d(String str) {
            this.f13597a = str;
            int i = C3199e.this.f13581h;
            this.f13598b = new long[i];
            this.f13599c = new File[i];
            this.f13600d = new File[i];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i2 = 0; i2 < C3199e.this.f13581h; i2++) {
                sb.append(i2);
                this.f13599c[i2] = new File(C3199e.this.f13575b, sb.toString());
                sb.append(".tmp");
                this.f13600d[i2] = new File(C3199e.this.f13575b, sb.toString());
                sb.setLength(length);
            }
        }

        /* renamed from: a */
        public final IOException m7090a(String[] strArr) {
            StringBuilder T = outline.m3646T("unexpected journal line: ");
            T.append(Arrays.toString(strArr));
            throw new IOException(T.toString());
        }

        /* renamed from: b */
        public C3205e m7089b() {
            if (Thread.holdsLock(C3199e.this)) {
                AbstractC5977y[] yVarArr = new AbstractC5977y[C3199e.this.f13581h];
                long[] jArr = (long[]) this.f13598b.clone();
                int i = 0;
                int i2 = 0;
                while (true) {
                    try {
                        C3199e eVar = C3199e.this;
                        if (i2 >= eVar.f13581h) {
                            return new C3205e(this.f13597a, this.f13603g, yVarArr, jArr);
                        }
                        yVarArr[i2] = ((FileSystem.C4717a) eVar.f13574a).m4468d(this.f13599c[i2]);
                        i2++;
                    } catch (FileNotFoundException unused) {
                        while (true) {
                            C3199e eVar2 = C3199e.this;
                            if (i >= eVar2.f13581h || yVarArr[i] == null) {
                                try {
                                    eVar2.m7099n0(this);
                                    return null;
                                } catch (IOException unused2) {
                                    return null;
                                }
                            } else {
                                C3002e.m7303e(yVarArr[i]);
                                i++;
                            }
                        }
                    }
                }
            } else {
                throw new AssertionError();
            }
        }

        /* renamed from: c */
        public void m7088c(BufferedSink gVar) {
            for (long j : this.f13598b) {
                gVar.writeByte(32).mo2087c0(j);
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: tencent.lt.e$e */
    /* loaded from: classes.dex */
    public final class C3205e implements Closeable {

        /* renamed from: a */
        public final String f13604a;

        /* renamed from: b */
        public final long f13605b;

        /* renamed from: c */
        public final AbstractC5977y[] f13606c;

        public C3205e(String str, long j, AbstractC5977y[] yVarArr, long[] jArr) {
            this.f13604a = str;
            this.f13605b = j;
            this.f13606c = yVarArr;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (AbstractC5977y yVar : this.f13606c) {
                C3002e.m7303e(yVar);
            }
        }
    }

    public C3199e(FileSystem aVar, File file, int i, int i2, long j, Executor executor) {
        this.f13574a = aVar;
        this.f13575b = file;
        this.f13579f = i;
        this.f13576c = new File(file, "journal");
        this.f13577d = new File(file, "journal.tmp");
        this.f13578e = new File(file, "journal.bkp");
        this.f13581h = i2;
        this.f13580g = j;
        this.f13592s = executor;
    }

    /* renamed from: b */
    public static /* synthetic */ void m7104b(Throwable th, AutoCloseable autoCloseable) {
        if (th != null) {
            try {
                autoCloseable.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
        } else {
            autoCloseable.close();
        }
    }

    /* renamed from: Q */
    public synchronized C3202c m7109Q(String str, long j) {
        m7107T();
        m7096q();
        m7097p0(str);
        C3204d dVar = this.f13584k.get(str);
        if (j != -1 && (dVar == null || dVar.f13603g != j)) {
            return null;
        }
        if (dVar != null && dVar.f13602f != null) {
            return null;
        }
        if (!this.f13589p && !this.f13590q) {
            this.f13583j.mo2088b0("DIRTY").writeByte(32).mo2088b0(str).writeByte(10);
            this.f13583j.flush();
            if (this.f13586m) {
                return null;
            }
            if (dVar == null) {
                dVar = new C3204d(str);
                this.f13584k.put(str, dVar);
            }
            C3202c cVar = new C3202c(dVar);
            dVar.f13602f = cVar;
            return cVar;
        }
        this.f13592s.execute(this.f13593t);
        return null;
    }

    /* renamed from: S */
    public synchronized C3205e m7108S(String str) {
        m7107T();
        m7096q();
        m7097p0(str);
        C3204d dVar = this.f13584k.get(str);
        if (dVar != null && dVar.f13601e) {
            C3205e b = dVar.m7089b();
            if (b == null) {
                return null;
            }
            this.f13585l++;
            this.f13583j.mo2088b0("READ").writeByte(32).mo2088b0(str).writeByte(10);
            if (m7106W()) {
                this.f13592s.execute(this.f13593t);
            }
            return b;
        }
        return null;
    }

    /* renamed from: T */
    public synchronized void m7107T() {
        if (!this.f13587n) {
            FileSystem aVar = this.f13574a;
            File file = this.f13578e;
            Objects.requireNonNull((FileSystem.C4717a) aVar);
            if (file.exists()) {
                FileSystem aVar2 = this.f13574a;
                File file2 = this.f13576c;
                Objects.requireNonNull((FileSystem.C4717a) aVar2);
                if (file2.exists()) {
                    ((FileSystem.C4717a) this.f13574a).m4471a(this.f13578e);
                } else {
                    ((FileSystem.C4717a) this.f13574a).m4469c(this.f13578e, this.f13576c);
                }
            }
            FileSystem aVar3 = this.f13574a;
            File file3 = this.f13576c;
            Objects.requireNonNull((FileSystem.C4717a) aVar3);
            if (file3.exists()) {
                try {
                    m7102k0();
                    m7103d0();
                    this.f13587n = true;
                    return;
                } catch (IOException e) {
                    C5248f fVar = C5248f.f20090a;
                    fVar.mo3678n(5, "DiskLruCache " + this.f13575b + " is corrupt: " + e.getMessage() + ", removing", e);
                    close();
                    ((FileSystem.C4717a) this.f13574a).m4470b(this.f13575b);
                    this.f13588o = false;
                }
            }
            m7100m0();
            this.f13587n = true;
        }
    }

    /* renamed from: W */
    public boolean m7106W() {
        int i = this.f13585l;
        return i >= 2000 && i >= this.f13584k.size();
    }

    /* renamed from: a0 */
    public final BufferedSink m7105a0() {
        Sink xVar;
        FileSystem aVar = this.f13574a;
        File file = this.f13576c;
        Objects.requireNonNull((FileSystem.C4717a) aVar);
        try {
            xVar = Okio.m2101a(file);
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            xVar = Okio.m2101a(file);
        }
        C3201b bVar = new C3201b(xVar);
        Logger logger = Okio.f22808a;
        return new RealBufferedSink(bVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f13587n && !this.f13588o) {
            for (C3204d dVar : (C3204d[]) this.f13584k.values().toArray(new C3204d[this.f13584k.size()])) {
                C3202c cVar = dVar.f13602f;
                if (cVar != null) {
                    cVar.m7094a();
                }
            }
            m7098o0();
            this.f13583j.close();
            this.f13583j = null;
            this.f13588o = true;
            return;
        }
        this.f13588o = true;
    }

    /* renamed from: d0 */
    public final void m7103d0() {
        ((FileSystem.C4717a) this.f13574a).m4471a(this.f13577d);
        Iterator<C3204d> it = this.f13584k.values().iterator();
        while (it.hasNext()) {
            C3204d next = it.next();
            int i = 0;
            if (next.f13602f == null) {
                while (i < this.f13581h) {
                    this.f13582i += next.f13598b[i];
                    i++;
                }
            } else {
                next.f13602f = null;
                while (i < this.f13581h) {
                    ((FileSystem.C4717a) this.f13574a).m4471a(next.f13599c[i]);
                    ((FileSystem.C4717a) this.f13574a).m4471a(next.f13600d[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.f13587n) {
            m7096q();
            m7098o0();
            this.f13583j.flush();
        }
    }

    /* renamed from: k0 */
    public final void m7102k0() {
        RealBufferedSource tVar = new RealBufferedSource(((FileSystem.C4717a) this.f13574a).m4468d(this.f13576c));
        th = null;
        try {
            String u = tVar.mo2066u();
            String u2 = tVar.mo2066u();
            String u3 = tVar.mo2066u();
            String u4 = tVar.mo2066u();
            String u5 = tVar.mo2066u();
            if (!"libcore.io.DiskLruCache".equals(u) || !"1".equals(u2) || !Integer.toString(this.f13579f).equals(u3) || !Integer.toString(this.f13581h).equals(u4) || !"".equals(u5)) {
                throw new IOException("unexpected journal header: [" + u + ", " + u2 + ", " + u4 + ", " + u5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m7101l0(tVar.mo2066u());
                    i++;
                } catch (EOFException unused) {
                    this.f13585l = i - this.f13584k.size();
                    if (!tVar.mo2084A()) {
                        m7100m0();
                    } else {
                        this.f13583j = m7105a0();
                    }
                    return;
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* renamed from: l0 */
    public final void m7101l0(String str) {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                str2 = str.substring(i);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.f13584k.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            C3204d dVar = this.f13584k.get(str2);
            if (dVar == null) {
                dVar = new C3204d(str2);
                this.f13584k.put(str2, dVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                dVar.f13601e = true;
                dVar.f13602f = null;
                if (split.length == C3199e.this.f13581h) {
                    for (int i2 = 0; i2 < split.length; i2++) {
                        try {
                            dVar.f13598b[i2] = Long.parseLong(split[i2]);
                        } catch (NumberFormatException unused) {
                            dVar.m7090a(split);
                            throw null;
                        }
                    }
                    return;
                }
                dVar.m7090a(split);
                throw null;
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f13602f = new C3202c(dVar);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                throw new IOException(outline.m3662D("unexpected journal line: ", str));
            }
        } else {
            throw new IOException(outline.m3662D("unexpected journal line: ", str));
        }
    }

    /* renamed from: m0 */
    public synchronized void m7100m0() {
        Sink xVar;
        BufferedSink gVar = this.f13583j;
        if (gVar != null) {
            gVar.close();
        }
        FileSystem aVar = this.f13574a;
        File file = this.f13577d;
        Objects.requireNonNull((FileSystem.C4717a) aVar);
        try {
            xVar = Okio.m2099c(file);
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            xVar = Okio.m2099c(file);
        }
        Logger logger = Okio.f22808a;
        RealBufferedSink sVar = new RealBufferedSink(xVar);
        sVar.mo2088b0("libcore.io.DiskLruCache").writeByte(10);
        sVar.mo2088b0("1").writeByte(10);
        sVar.mo2087c0(this.f13579f);
        sVar.writeByte(10);
        sVar.mo2087c0(this.f13581h);
        sVar.writeByte(10);
        sVar.writeByte(10);
        for (C3204d dVar : this.f13584k.values()) {
            if (dVar.f13602f != null) {
                sVar.mo2088b0("DIRTY").writeByte(32);
                sVar.mo2088b0(dVar.f13597a);
                sVar.writeByte(10);
            } else {
                sVar.mo2088b0("CLEAN").writeByte(32);
                sVar.mo2088b0(dVar.f13597a);
                dVar.m7088c(sVar);
                sVar.writeByte(10);
            }
        }
        m7104b(null, sVar);
        FileSystem aVar2 = this.f13574a;
        File file2 = this.f13576c;
        Objects.requireNonNull((FileSystem.C4717a) aVar2);
        if (file2.exists()) {
            ((FileSystem.C4717a) this.f13574a).m4469c(this.f13576c, this.f13578e);
        }
        ((FileSystem.C4717a) this.f13574a).m4469c(this.f13577d, this.f13576c);
        ((FileSystem.C4717a) this.f13574a).m4471a(this.f13578e);
        this.f13583j = m7105a0();
        this.f13586m = false;
        this.f13590q = false;
    }

    /* renamed from: n0 */
    public boolean m7099n0(C3204d dVar) {
        C3202c cVar = dVar.f13602f;
        if (cVar != null) {
            cVar.m7092c();
        }
        for (int i = 0; i < this.f13581h; i++) {
            ((FileSystem.C4717a) this.f13574a).m4471a(dVar.f13599c[i]);
            long j = this.f13582i;
            long[] jArr = dVar.f13598b;
            this.f13582i = j - jArr[i];
            jArr[i] = 0;
        }
        this.f13585l++;
        this.f13583j.mo2088b0("REMOVE").writeByte(32).mo2088b0(dVar.f13597a).writeByte(10);
        this.f13584k.remove(dVar.f13597a);
        if (m7106W()) {
            this.f13592s.execute(this.f13593t);
        }
        return true;
    }

    /* renamed from: o0 */
    public void m7098o0() {
        while (this.f13582i > this.f13580g) {
            m7099n0(this.f13584k.values().iterator().next());
        }
        this.f13589p = false;
    }

    /* renamed from: p0 */
    public final void m7097p0(String str) {
        if (!f13573u.matcher(str).matches()) {
            throw new IllegalArgumentException(outline.m3661E("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\""));
        }
    }

    /* renamed from: q */
    public final synchronized void m7096q() {
        try {
            synchronized (this) {
            }
        } catch (Throwable th) {
            throw th;
        }
        if (this.f13588o) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: s */
    public synchronized void m7095s(C3202c cVar, boolean z) {
        C3204d dVar = cVar.f13594a;
        if (dVar.f13602f == cVar) {
            if (z && !dVar.f13601e) {
                for (int i = 0; i < this.f13581h; i++) {
                    if (cVar.f13595b[i]) {
                        FileSystem aVar = this.f13574a;
                        File file = dVar.f13600d[i];
                        Objects.requireNonNull((FileSystem.C4717a) aVar);
                        if (!file.exists()) {
                            cVar.m7094a();
                            return;
                        }
                    } else {
                        cVar.m7094a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    }
                }
            }
            for (int i2 = 0; i2 < this.f13581h; i2++) {
                File file2 = dVar.f13600d[i2];
                if (z) {
                    Objects.requireNonNull((FileSystem.C4717a) this.f13574a);
                    if (file2.exists()) {
                        File file3 = dVar.f13599c[i2];
                        ((FileSystem.C4717a) this.f13574a).m4469c(file2, file3);
                        long j = dVar.f13598b[i2];
                        Objects.requireNonNull((FileSystem.C4717a) this.f13574a);
                        long length = file3.length();
                        dVar.f13598b[i2] = length;
                        this.f13582i = (this.f13582i - j) + length;
                    }
                } else {
                    ((FileSystem.C4717a) this.f13574a).m4471a(file2);
                }
            }
            this.f13585l++;
            dVar.f13602f = null;
            if (dVar.f13601e || z) {
                dVar.f13601e = true;
                this.f13583j.mo2088b0("CLEAN").writeByte(32);
                this.f13583j.mo2088b0(dVar.f13597a);
                dVar.m7088c(this.f13583j);
                this.f13583j.writeByte(10);
                if (z) {
                    long j2 = this.f13591r;
                    this.f13591r = 1 + j2;
                    dVar.f13603g = j2;
                }
            } else {
                this.f13584k.remove(dVar.f13597a);
                this.f13583j.mo2088b0("REMOVE").writeByte(32);
                this.f13583j.mo2088b0(dVar.f13597a);
                this.f13583j.writeByte(10);
            }
            this.f13583j.flush();
            if (this.f13582i > this.f13580g || m7106W()) {
                this.f13592s.execute(this.f13593t);
            }
            return;
        }
        throw new IllegalStateException();
    }
}
