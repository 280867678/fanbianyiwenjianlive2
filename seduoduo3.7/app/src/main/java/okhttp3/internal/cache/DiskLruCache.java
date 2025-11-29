package okhttp3.internal.cache;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import okhttp3.internal.Util;
import okhttp3.internal.p392io.FileSystem;
import okhttp3.internal.platform.Platform;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* loaded from: classes3.dex */
public final class DiskLruCache implements Closeable, Flushable {

    /* renamed from: a */
    public static final Pattern f41723a = Pattern.compile("[a-z0-9_-]{1,120}");

    /* renamed from: b */
    public final FileSystem f41724b;

    /* renamed from: c */
    public final File f41725c;

    /* renamed from: d */
    public final File f41726d;

    /* renamed from: e */
    public final File f41727e;

    /* renamed from: f */
    public final File f41728f;

    /* renamed from: g */
    public final int f41729g;

    /* renamed from: h */
    public long f41730h;

    /* renamed from: i */
    public final int f41731i;

    /* renamed from: k */
    public BufferedSink f41733k;

    /* renamed from: m */
    public int f41735m;

    /* renamed from: n */
    public boolean f41736n;

    /* renamed from: o */
    public boolean f41737o;

    /* renamed from: p */
    public boolean f41738p;

    /* renamed from: q */
    public boolean f41739q;

    /* renamed from: r */
    public boolean f41740r;

    /* renamed from: t */
    public final Executor f41742t;

    /* renamed from: j */
    public long f41732j = 0;

    /* renamed from: l */
    public final LinkedHashMap<String, Entry> f41734l = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: s */
    public long f41741s = 0;

    /* renamed from: u */
    public final Runnable f41743u = new Runnable() { // from class: okhttp3.internal.cache.DiskLruCache.1
        @Override // java.lang.Runnable
        public void run() {
            synchronized (DiskLruCache.this) {
                if (!(!DiskLruCache.this.f41737o) && !DiskLruCache.this.f41738p) {
                    try {
                        DiskLruCache.this.m3004i();
                    } catch (IOException unused) {
                        DiskLruCache.this.f41739q = true;
                    }
                    try {
                        if (DiskLruCache.this.m3013d()) {
                            DiskLruCache.this.m3006h();
                            DiskLruCache.this.f41735m = 0;
                        }
                    } catch (IOException unused2) {
                        DiskLruCache.this.f41740r = true;
                        DiskLruCache.this.f41733k = Okio.m2499a(Okio.m2507a());
                    }
                }
            }
        }
    };

    /* renamed from: okhttp3.internal.cache.DiskLruCache$3 */
    /* loaded from: classes3.dex */
    public class C52413 implements Iterator<Snapshot> {

        /* renamed from: a */
        public final Iterator<Entry> f41744a;

        /* renamed from: b */
        public Snapshot f41745b;

        /* renamed from: c */
        public Snapshot f41746c;
        public final /* synthetic */ DiskLruCache this$0;

        @Override // java.util.Iterator
        public boolean hasNext() {
            Snapshot a;
            if (this.f41745b != null) {
                return true;
            }
            synchronized (this.this$0) {
                if (this.this$0.f41738p) {
                    return false;
                }
                while (this.f41744a.hasNext()) {
                    Entry next = this.f41744a.next();
                    if (next.f41754e && (a = next.m2999a()) != null) {
                        this.f41745b = a;
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            Snapshot snapshot = this.f41746c;
            if (snapshot != null) {
                try {
                    this.this$0.m3007g(snapshot.f41757a);
                } catch (IOException unused) {
                } catch (Throwable th) {
                    this.f41746c = null;
                    throw th;
                }
                this.f41746c = null;
                return;
            }
            throw new IllegalStateException("remove() before next()");
        }

        @Override // java.util.Iterator
        public Snapshot next() {
            if (hasNext()) {
                this.f41746c = this.f41745b;
                this.f41745b = null;
                return this.f41746c;
            }
            throw new NoSuchElementException();
        }
    }

    /* loaded from: classes3.dex */
    public final class Snapshot implements Closeable {

        /* renamed from: a */
        public final String f41757a;

        /* renamed from: b */
        public final long f41758b;

        /* renamed from: c */
        public final Source[] f41759c;

        /* renamed from: d */
        public final long[] f41760d;

        public Snapshot(String str, long j, Source[] sourceArr, long[] jArr) {
            this.f41757a = str;
            this.f41758b = j;
            this.f41759c = sourceArr;
            this.f41760d = jArr;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (Source source : this.f41759c) {
                Util.m3071a(source);
            }
        }

        /* renamed from: a */
        public Editor m2995a() throws IOException {
            return DiskLruCache.this.m3020a(this.f41757a, this.f41758b);
        }

        /* renamed from: a */
        public Source m2994a(int i) {
            return this.f41759c[i];
        }
    }

    public DiskLruCache(FileSystem fileSystem, File file, int i, int i2, long j, Executor executor) {
        this.f41724b = fileSystem;
        this.f41725c = file;
        this.f41729g = i;
        this.f41726d = new File(file, "journal");
        this.f41727e = new File(file, "journal.tmp");
        this.f41728f = new File(file, "journal.bkp");
        this.f41731i = i2;
        this.f41730h = j;
        this.f41742t = executor;
    }

    /* renamed from: a */
    public static DiskLruCache m3016a(FileSystem fileSystem, File file, int i, int i2, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            return new DiskLruCache(fileSystem, file, i, i2, j, new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Util.m3062a("OkHttp DiskLruCache", true)));
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    /* renamed from: b */
    public void m3015b() throws IOException {
        close();
        this.f41724b.mo2654a(this.f41725c);
    }

    /* renamed from: c */
    public synchronized void m3014c() throws IOException {
        if (!this.f41737o) {
            if (this.f41724b.mo2652b(this.f41728f)) {
                if (this.f41724b.mo2652b(this.f41726d)) {
                    this.f41724b.mo2647g(this.f41728f);
                } else {
                    this.f41724b.mo2653a(this.f41728f, this.f41726d);
                }
            }
            if (this.f41724b.mo2652b(this.f41726d)) {
                try {
                    m3008g();
                    m3010f();
                    this.f41737o = true;
                    return;
                } catch (IOException e) {
                    Platform d = Platform.m2614d();
                    d.mo2632a(5, "DiskLruCache " + this.f41725c + " is corrupt: " + e.getMessage() + ", removing", e);
                    m3015b();
                    this.f41738p = false;
                }
            }
            m3006h();
            this.f41737o = true;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        Entry[] entryArr;
        if (this.f41737o && !this.f41738p) {
            for (Entry entry : (Entry[]) this.f41734l.values().toArray(new Entry[this.f41734l.size()])) {
                if (entry.f41755f != null) {
                    entry.f41755f.m3003a();
                }
            }
            m3004i();
            this.f41733k.close();
            this.f41733k = null;
            this.f41738p = true;
            return;
        }
        this.f41738p = true;
    }

    /* renamed from: d */
    public boolean m3013d() {
        int i = this.f41735m;
        return i >= 2000 && i >= this.f41734l.size();
    }

    /* renamed from: e */
    public final BufferedSink m3012e() throws FileNotFoundException {
        return Okio.m2499a(new FaultHidingSink(this.f41724b.mo2651c(this.f41726d)) { // from class: okhttp3.internal.cache.DiskLruCache.2
            @Override // okhttp3.internal.cache.FaultHidingSink
            /* renamed from: a */
            public void mo2992a(IOException iOException) {
                DiskLruCache.this.f41736n = true;
            }
        });
    }

    /* renamed from: f */
    public final void m3009f(String str) throws IOException {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                str2 = str.substring(i);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.f41734l.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            Entry entry = this.f41734l.get(str2);
            if (entry == null) {
                entry = new Entry(str2);
                this.f41734l.put(str2, entry);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                entry.f41754e = true;
                entry.f41755f = null;
                entry.m2996b(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                entry.f41755f = new Editor(entry);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.f41737o) {
            m3022a();
            m3004i();
            this.f41733k.flush();
        }
    }

    /* renamed from: g */
    public final void m3008g() throws IOException {
        BufferedSource a = Okio.m2498a(this.f41724b.mo2649e(this.f41726d));
        try {
            String p = a.mo2464p();
            String p2 = a.mo2464p();
            String p3 = a.mo2464p();
            String p4 = a.mo2464p();
            String p5 = a.mo2464p();
            if (!"libcore.io.DiskLruCache".equals(p) || !"1".equals(p2) || !Integer.toString(this.f41729g).equals(p3) || !Integer.toString(this.f41731i).equals(p4) || !"".equals(p5)) {
                throw new IOException("unexpected journal header: [" + p + ", " + p2 + ", " + p4 + ", " + p5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m3009f(a.mo2464p());
                    i++;
                } catch (EOFException unused) {
                    this.f41735m = i - this.f41734l.size();
                    if (!a.mo2461s()) {
                        m3006h();
                    } else {
                        this.f41733k = m3012e();
                    }
                    if (a == null) {
                        return;
                    }
                    return;
                }
            }
        } finally {
            if (a != null) {
                m3019a((Throwable) null, a);
            }
        }
    }

    /* renamed from: h */
    public synchronized void m3006h() throws IOException {
        if (this.f41733k != null) {
            this.f41733k.close();
        }
        BufferedSink a = Okio.m2499a(this.f41724b.mo2648f(this.f41727e));
        a.mo2482b("libcore.io.DiskLruCache").writeByte(10);
        a.mo2482b("1").writeByte(10);
        a.mo2481d(this.f41729g).writeByte(10);
        a.mo2481d(this.f41731i).writeByte(10);
        a.writeByte(10);
        for (Entry entry : this.f41734l.values()) {
            if (entry.f41755f != null) {
                a.mo2482b("DIRTY").writeByte(32);
                a.mo2482b(entry.f41750a);
                a.writeByte(10);
            } else {
                a.mo2482b("CLEAN").writeByte(32);
                a.mo2482b(entry.f41750a);
                entry.m2998a(a);
                a.writeByte(10);
            }
        }
        if (a != null) {
            m3019a((Throwable) null, a);
        }
        if (this.f41724b.mo2652b(this.f41726d)) {
            this.f41724b.mo2653a(this.f41726d, this.f41728f);
        }
        this.f41724b.mo2653a(this.f41727e, this.f41726d);
        this.f41724b.mo2647g(this.f41728f);
        this.f41733k = m3012e();
        this.f41736n = false;
        this.f41740r = false;
    }

    /* renamed from: i */
    public void m3004i() throws IOException {
        while (this.f41732j > this.f41730h) {
            m3017a(this.f41734l.values().iterator().next());
        }
        this.f41739q = false;
    }

    public synchronized boolean isClosed() {
        return this.f41738p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public final class Entry {

        /* renamed from: a */
        public final String f41750a;

        /* renamed from: b */
        public final long[] f41751b;

        /* renamed from: c */
        public final File[] f41752c;

        /* renamed from: d */
        public final File[] f41753d;

        /* renamed from: e */
        public boolean f41754e;

        /* renamed from: f */
        public Editor f41755f;

        /* renamed from: g */
        public long f41756g;

        public Entry(String str) {
            this.f41750a = str;
            int i = DiskLruCache.this.f41731i;
            this.f41751b = new long[i];
            this.f41752c = new File[i];
            this.f41753d = new File[i];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i2 = 0; i2 < DiskLruCache.this.f41731i; i2++) {
                sb.append(i2);
                this.f41752c[i2] = new File(DiskLruCache.this.f41725c, sb.toString());
                sb.append(".tmp");
                this.f41753d[i2] = new File(DiskLruCache.this.f41725c, sb.toString());
                sb.setLength(length);
            }
        }

        /* renamed from: a */
        public void m2998a(BufferedSink bufferedSink) throws IOException {
            for (long j : this.f41751b) {
                bufferedSink.writeByte(32).mo2481d(j);
            }
        }

        /* renamed from: b */
        public void m2996b(String[] strArr) throws IOException {
            if (strArr.length == DiskLruCache.this.f41731i) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.f41751b[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        m2997a(strArr);
                        throw null;
                    }
                }
                return;
            }
            m2997a(strArr);
            throw null;
        }

        /* renamed from: a */
        public final IOException m2997a(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: a */
        public Snapshot m2999a() {
            if (Thread.holdsLock(DiskLruCache.this)) {
                Source[] sourceArr = new Source[DiskLruCache.this.f41731i];
                long[] jArr = (long[]) this.f41751b.clone();
                for (int i = 0; i < DiskLruCache.this.f41731i; i++) {
                    try {
                        sourceArr[i] = DiskLruCache.this.f41724b.mo2649e(this.f41752c[i]);
                    } catch (FileNotFoundException unused) {
                        for (int i2 = 0; i2 < DiskLruCache.this.f41731i && sourceArr[i2] != null; i2++) {
                            Util.m3071a(sourceArr[i2]);
                        }
                        try {
                            DiskLruCache.this.m3017a(this);
                            return null;
                        } catch (IOException unused2) {
                            return null;
                        }
                    }
                }
                return new Snapshot(this.f41750a, this.f41756g, sourceArr, jArr);
            }
            throw new AssertionError();
        }
    }

    /* renamed from: e */
    public synchronized Snapshot m3011e(String str) throws IOException {
        m3014c();
        m3022a();
        m3005h(str);
        Entry entry = this.f41734l.get(str);
        if (entry != null && entry.f41754e) {
            Snapshot a = entry.m2999a();
            if (a == null) {
                return null;
            }
            this.f41735m++;
            this.f41733k.mo2482b("READ").writeByte(32).mo2482b(str).writeByte(10);
            if (m3013d()) {
                this.f41742t.execute(this.f41743u);
            }
            return a;
        }
        return null;
    }

    /* renamed from: a */
    public static /* synthetic */ void m3019a(Throwable th, AutoCloseable autoCloseable) {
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

    /* renamed from: a */
    public Editor m3021a(String str) throws IOException {
        return m3020a(str, -1L);
    }

    /* renamed from: a */
    public synchronized Editor m3020a(String str, long j) throws IOException {
        m3014c();
        m3022a();
        m3005h(str);
        Entry entry = this.f41734l.get(str);
        if (j != -1 && (entry == null || entry.f41756g != j)) {
            return null;
        }
        if (entry != null && entry.f41755f != null) {
            return null;
        }
        if (!this.f41739q && !this.f41740r) {
            this.f41733k.mo2482b("DIRTY").writeByte(32).mo2482b(str).writeByte(10);
            this.f41733k.flush();
            if (this.f41736n) {
                return null;
            }
            if (entry == null) {
                entry = new Entry(str);
                this.f41734l.put(str, entry);
            }
            Editor editor = new Editor(entry);
            entry.f41755f = editor;
            return editor;
        }
        this.f41742t.execute(this.f41743u);
        return null;
    }

    /* loaded from: classes3.dex */
    public final class Editor {

        /* renamed from: a */
        public final Entry f41747a;

        /* renamed from: b */
        public final boolean[] f41748b;

        /* renamed from: c */
        public boolean f41749c;

        public Editor(Entry entry) {
            this.f41747a = entry;
            this.f41748b = entry.f41754e ? null : new boolean[DiskLruCache.this.f41731i];
        }

        /* renamed from: a */
        public Sink m3002a(int i) {
            synchronized (DiskLruCache.this) {
                if (this.f41749c) {
                    throw new IllegalStateException();
                } else if (this.f41747a.f41755f != this) {
                    return Okio.m2507a();
                } else {
                    if (!this.f41747a.f41754e) {
                        this.f41748b[i] = true;
                    }
                    try {
                        return new FaultHidingSink(DiskLruCache.this.f41724b.mo2648f(this.f41747a.f41753d[i])) { // from class: okhttp3.internal.cache.DiskLruCache.Editor.1
                            @Override // okhttp3.internal.cache.FaultHidingSink
                            /* renamed from: a */
                            public void mo2992a(IOException iOException) {
                                synchronized (DiskLruCache.this) {
                                    Editor.this.m3000c();
                                }
                            }
                        };
                    } catch (FileNotFoundException unused) {
                        return Okio.m2507a();
                    }
                }
            }
        }

        /* renamed from: b */
        public void m3001b() throws IOException {
            synchronized (DiskLruCache.this) {
                if (!this.f41749c) {
                    if (this.f41747a.f41755f == this) {
                        DiskLruCache.this.m3018a(this, true);
                    }
                    this.f41749c = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        /* renamed from: c */
        public void m3000c() {
            if (this.f41747a.f41755f == this) {
                int i = 0;
                while (true) {
                    DiskLruCache diskLruCache = DiskLruCache.this;
                    if (i < diskLruCache.f41731i) {
                        try {
                            diskLruCache.f41724b.mo2647g(this.f41747a.f41753d[i]);
                        } catch (IOException unused) {
                        }
                        i++;
                    } else {
                        this.f41747a.f41755f = null;
                        return;
                    }
                }
            }
        }

        /* renamed from: a */
        public void m3003a() throws IOException {
            synchronized (DiskLruCache.this) {
                if (!this.f41749c) {
                    if (this.f41747a.f41755f == this) {
                        DiskLruCache.this.m3018a(this, false);
                    }
                    this.f41749c = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }
    }

    /* renamed from: f */
    public final void m3010f() throws IOException {
        this.f41724b.mo2647g(this.f41727e);
        Iterator<Entry> it = this.f41734l.values().iterator();
        while (it.hasNext()) {
            Entry next = it.next();
            int i = 0;
            if (next.f41755f == null) {
                while (i < this.f41731i) {
                    this.f41732j += next.f41751b[i];
                    i++;
                }
            } else {
                next.f41755f = null;
                while (i < this.f41731i) {
                    this.f41724b.mo2647g(next.f41752c[i]);
                    this.f41724b.mo2647g(next.f41753d[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: g */
    public synchronized boolean m3007g(String str) throws IOException {
        m3014c();
        m3022a();
        m3005h(str);
        Entry entry = this.f41734l.get(str);
        if (entry == null) {
            return false;
        }
        boolean a = m3017a(entry);
        if (a && this.f41732j <= this.f41730h) {
            this.f41739q = false;
        }
        return a;
    }

    /* renamed from: a */
    public synchronized void m3018a(Editor editor, boolean z) throws IOException {
        Entry entry = editor.f41747a;
        if (entry.f41755f == editor) {
            if (z && !entry.f41754e) {
                for (int i = 0; i < this.f41731i; i++) {
                    if (!editor.f41748b[i]) {
                        editor.m3003a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!this.f41724b.mo2652b(entry.f41753d[i])) {
                        editor.m3003a();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.f41731i; i2++) {
                File file = entry.f41753d[i2];
                if (!z) {
                    this.f41724b.mo2647g(file);
                } else if (this.f41724b.mo2652b(file)) {
                    File file2 = entry.f41752c[i2];
                    this.f41724b.mo2653a(file, file2);
                    long j = entry.f41751b[i2];
                    long d = this.f41724b.mo2650d(file2);
                    entry.f41751b[i2] = d;
                    this.f41732j = (this.f41732j - j) + d;
                }
            }
            this.f41735m++;
            entry.f41755f = null;
            if (entry.f41754e || z) {
                entry.f41754e = true;
                this.f41733k.mo2482b("CLEAN").writeByte(32);
                this.f41733k.mo2482b(entry.f41750a);
                entry.m2998a(this.f41733k);
                this.f41733k.writeByte(10);
                if (z) {
                    long j2 = this.f41741s;
                    this.f41741s = 1 + j2;
                    entry.f41756g = j2;
                }
            } else {
                this.f41734l.remove(entry.f41750a);
                this.f41733k.mo2482b("REMOVE").writeByte(32);
                this.f41733k.mo2482b(entry.f41750a);
                this.f41733k.writeByte(10);
            }
            this.f41733k.flush();
            if (this.f41732j > this.f41730h || m3013d()) {
                this.f41742t.execute(this.f41743u);
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: h */
    public final void m3005h(String str) {
        if (!f41723a.matcher(str).matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
        }
    }

    /* renamed from: a */
    public boolean m3017a(Entry entry) throws IOException {
        Editor editor = entry.f41755f;
        if (editor != null) {
            editor.m3000c();
        }
        for (int i = 0; i < this.f41731i; i++) {
            this.f41724b.mo2647g(entry.f41752c[i]);
            long j = this.f41732j;
            long[] jArr = entry.f41751b;
            this.f41732j = j - jArr[i];
            jArr[i] = 0;
        }
        this.f41735m++;
        this.f41733k.mo2482b("REMOVE").writeByte(32).mo2482b(entry.f41750a).writeByte(10);
        this.f41734l.remove(entry.f41750a);
        if (m3013d()) {
            this.f41742t.execute(this.f41743u);
        }
        return true;
    }

    /* renamed from: a */
    public final synchronized void m3022a() {
        if (isClosed()) {
            throw new IllegalStateException("cache is closed");
        }
    }
}
