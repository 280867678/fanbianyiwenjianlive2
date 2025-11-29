package com.bumptech.glide.disklrucache;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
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

/* loaded from: classes.dex */
public final class DiskLruCache implements Closeable {

    /* renamed from: a */
    public final File f11287a;

    /* renamed from: b */
    public final File f11288b;

    /* renamed from: c */
    public final File f11289c;

    /* renamed from: d */
    public final File f11290d;

    /* renamed from: e */
    public final int f11291e;

    /* renamed from: f */
    public long f11292f;

    /* renamed from: g */
    public final int f11293g;

    /* renamed from: i */
    public Writer f11295i;

    /* renamed from: k */
    public int f11297k;

    /* renamed from: h */
    public long f11294h = 0;

    /* renamed from: j */
    public final LinkedHashMap<String, Entry> f11296j = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: l */
    public long f11298l = 0;

    /* renamed from: m */
    public final ThreadPoolExecutor f11299m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DiskLruCacheThreadFactory());

    /* renamed from: n */
    public final Callable<Void> f11300n = new Callable<Void>() { // from class: com.bumptech.glide.disklrucache.DiskLruCache.1
        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            synchronized (DiskLruCache.this) {
                if (DiskLruCache.this.f11295i == null) {
                    return null;
                }
                DiskLruCache.this.m33106g();
                if (DiskLruCache.this.m33116c()) {
                    DiskLruCache.this.m33109f();
                    DiskLruCache.this.f11297k = 0;
                }
                return null;
            }
        }
    };

    /* loaded from: classes.dex */
    private static final class DiskLruCacheThreadFactory implements ThreadFactory {
        public DiskLruCacheThreadFactory() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    /* loaded from: classes.dex */
    public final class Editor {

        /* renamed from: a */
        public final Entry f11301a;

        /* renamed from: b */
        public final boolean[] f11302b;

        /* renamed from: c */
        public boolean f11303c;

        /* renamed from: c */
        public void m33099c() throws IOException {
            DiskLruCache.this.m33129a(this, true);
            this.f11303c = true;
        }

        public Editor(Entry entry) {
            this.f11301a = entry;
            this.f11302b = entry.f11308e ? null : new boolean[DiskLruCache.this.f11293g];
        }

        /* renamed from: a */
        public File m33103a(int i) throws IOException {
            File b;
            synchronized (DiskLruCache.this) {
                if (this.f11301a.f11309f == this) {
                    if (!this.f11301a.f11308e) {
                        this.f11302b[i] = true;
                    }
                    b = this.f11301a.m33090b(i);
                    DiskLruCache.this.f11287a.mkdirs();
                } else {
                    throw new IllegalStateException();
                }
            }
            return b;
        }

        /* renamed from: b */
        public void m33101b() {
            if (!this.f11303c) {
                try {
                    m33104a();
                } catch (IOException unused) {
                }
            }
        }

        /* renamed from: a */
        public void m33104a() throws IOException {
            DiskLruCache.this.m33129a(this, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class Entry {

        /* renamed from: a */
        public final String f11304a;

        /* renamed from: b */
        public final long[] f11305b;

        /* renamed from: c */
        public File[] f11306c;

        /* renamed from: d */
        public File[] f11307d;

        /* renamed from: e */
        public boolean f11308e;

        /* renamed from: f */
        public Editor f11309f;

        /* renamed from: g */
        public long f11310g;

        public Entry(String str) {
            this.f11304a = str;
            this.f11305b = new long[DiskLruCache.this.f11293g];
            this.f11306c = new File[DiskLruCache.this.f11293g];
            this.f11307d = new File[DiskLruCache.this.f11293g];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < DiskLruCache.this.f11293g; i++) {
                sb.append(i);
                this.f11306c[i] = new File(DiskLruCache.this.f11287a, sb.toString());
                sb.append(".tmp");
                this.f11307d[i] = new File(DiskLruCache.this.f11287a, sb.toString());
                sb.setLength(length);
            }
        }

        /* renamed from: b */
        public final void m33088b(String[] strArr) throws IOException {
            if (strArr.length == DiskLruCache.this.f11293g) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.f11305b[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        m33091a(strArr);
                        throw null;
                    }
                }
                return;
            }
            m33091a(strArr);
            throw null;
        }

        /* renamed from: a */
        public String m33098a() throws IOException {
            long[] jArr;
            StringBuilder sb = new StringBuilder();
            for (long j : this.f11305b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* renamed from: b */
        public File m33090b(int i) {
            return this.f11307d[i];
        }

        /* renamed from: a */
        public final IOException m33091a(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: a */
        public File m33097a(int i) {
            return this.f11306c[i];
        }
    }

    /* loaded from: classes.dex */
    public final class Value {

        /* renamed from: a */
        public final String f11311a;

        /* renamed from: b */
        public final long f11312b;

        /* renamed from: c */
        public final long[] f11313c;

        /* renamed from: d */
        public final File[] f11314d;

        /* renamed from: a */
        public File m33084a(int i) {
            return this.f11314d[i];
        }

        public Value(String str, long j, File[] fileArr, long[] jArr) {
            this.f11311a = str;
            this.f11312b = j;
            this.f11314d = fileArr;
            this.f11313c = jArr;
        }
    }

    public DiskLruCache(File file, int i, int i2, long j) {
        this.f11287a = file;
        this.f11291e = i;
        this.f11288b = new File(file, "journal");
        this.f11289c = new File(file, "journal.tmp");
        this.f11290d = new File(file, "journal.bkp");
        this.f11293g = i2;
        this.f11292f = j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.f11295i != null) {
            Iterator it = new ArrayList(this.f11296j.values()).iterator();
            while (it.hasNext()) {
                Entry entry = (Entry) it.next();
                if (entry.f11309f != null) {
                    entry.f11309f.m33104a();
                }
            }
            m33106g();
            m33122a(this.f11295i);
            this.f11295i = null;
        }
    }

    /* renamed from: g */
    public synchronized boolean m33105g(String str) throws IOException {
        m33130a();
        Entry entry = this.f11296j.get(str);
        if (entry != null && entry.f11309f == null) {
            for (int i = 0; i < this.f11293g; i++) {
                File a = entry.m33097a(i);
                if (a.exists() && !a.delete()) {
                    throw new IOException("failed to delete " + a);
                }
                this.f11294h -= entry.f11305b[i];
                entry.f11305b[i] = 0;
            }
            this.f11297k++;
            this.f11295i.append((CharSequence) "REMOVE");
            this.f11295i.append(' ');
            this.f11295i.append((CharSequence) str);
            this.f11295i.append('\n');
            this.f11296j.remove(str);
            if (m33116c()) {
                this.f11299m.submit(this.f11300n);
            }
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public void m33119b() throws IOException {
        close();
        Util.m33078a(this.f11287a);
    }

    /* renamed from: c */
    public final boolean m33116c() {
        int i = this.f11297k;
        return i >= 2000 && i >= this.f11296j.size();
    }

    /* renamed from: d */
    public final void m33114d() throws IOException {
        m33125a(this.f11289c);
        Iterator<Entry> it = this.f11296j.values().iterator();
        while (it.hasNext()) {
            Entry next = it.next();
            int i = 0;
            if (next.f11309f == null) {
                while (i < this.f11293g) {
                    this.f11294h += next.f11305b[i];
                    i++;
                }
            } else {
                next.f11309f = null;
                while (i < this.f11293g) {
                    m33125a(next.m33097a(i));
                    m33125a(next.m33090b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: e */
    public final void m33112e() throws IOException {
        StrictLineReader strictLineReader = new StrictLineReader(new FileInputStream(this.f11288b), Util.f11320a);
        try {
            String c = strictLineReader.m33080c();
            String c2 = strictLineReader.m33080c();
            String c3 = strictLineReader.m33080c();
            String c4 = strictLineReader.m33080c();
            String c5 = strictLineReader.m33080c();
            if (!"libcore.io.DiskLruCache".equals(c) || !"1".equals(c2) || !Integer.toString(this.f11291e).equals(c3) || !Integer.toString(this.f11293g).equals(c4) || !"".equals(c5)) {
                throw new IOException("unexpected journal header: [" + c + ", " + c2 + ", " + c4 + ", " + c5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m33107f(strictLineReader.m33080c());
                    i++;
                } catch (EOFException unused) {
                    this.f11297k = i - this.f11296j.size();
                    if (strictLineReader.m33081b()) {
                        m33109f();
                    } else {
                        this.f11295i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f11288b, true), Util.f11320a));
                    }
                    Util.m33079a(strictLineReader);
                    return;
                }
            }
        } catch (Throwable th) {
            Util.m33079a(strictLineReader);
            throw th;
        }
    }

    /* renamed from: f */
    public final void m33107f(String str) throws IOException {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                str2 = str.substring(i);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.f11296j.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            Entry entry = this.f11296j.get(str2);
            if (entry == null) {
                entry = new Entry(str2);
                this.f11296j.put(str2, entry);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                entry.f11308e = true;
                entry.f11309f = null;
                entry.m33088b(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                entry.f11309f = new Editor(entry);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    /* renamed from: a */
    public static DiskLruCache m33124a(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    m33123a(file2, file3, false);
                }
            }
            DiskLruCache diskLruCache = new DiskLruCache(file, i, i2, j);
            if (diskLruCache.f11288b.exists()) {
                try {
                    diskLruCache.m33112e();
                    diskLruCache.m33114d();
                    return diskLruCache;
                } catch (IOException e) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    diskLruCache.m33119b();
                }
            }
            file.mkdirs();
            DiskLruCache diskLruCache2 = new DiskLruCache(file, i, i2, j);
            diskLruCache2.m33109f();
            return diskLruCache2;
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    @TargetApi(26)
    /* renamed from: b */
    public static void m33117b(Writer writer) throws IOException {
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

    /* renamed from: g */
    public final void m33106g() throws IOException {
        while (this.f11294h > this.f11292f) {
            m33105g(this.f11296j.entrySet().iterator().next().getKey());
        }
    }

    /* renamed from: f */
    public final synchronized void m33109f() throws IOException {
        if (this.f11295i != null) {
            m33122a(this.f11295i);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f11289c), Util.f11320a));
        bufferedWriter.write("libcore.io.DiskLruCache");
        bufferedWriter.write("\n");
        bufferedWriter.write("1");
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f11291e));
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f11293g));
        bufferedWriter.write("\n");
        bufferedWriter.write("\n");
        for (Entry entry : this.f11296j.values()) {
            if (entry.f11309f != null) {
                bufferedWriter.write("DIRTY " + entry.f11304a + '\n');
            } else {
                bufferedWriter.write("CLEAN " + entry.f11304a + entry.m33098a() + '\n');
            }
        }
        m33122a(bufferedWriter);
        if (this.f11288b.exists()) {
            m33123a(this.f11288b, this.f11290d, true);
        }
        m33123a(this.f11289c, this.f11288b, false);
        this.f11290d.delete();
        this.f11295i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f11288b, true), Util.f11320a));
    }

    /* renamed from: e */
    public synchronized Value m33110e(String str) throws IOException {
        m33130a();
        Entry entry = this.f11296j.get(str);
        if (entry == null) {
            return null;
        }
        if (!entry.f11308e) {
            return null;
        }
        for (File file : entry.f11306c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f11297k++;
        this.f11295i.append((CharSequence) "READ");
        this.f11295i.append(' ');
        this.f11295i.append((CharSequence) str);
        this.f11295i.append('\n');
        if (m33116c()) {
            this.f11299m.submit(this.f11300n);
        }
        return new Value(str, entry.f11310g, entry.f11306c, entry.f11305b);
    }

    /* renamed from: a */
    public static void m33125a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    public static void m33123a(File file, File file2, boolean z) throws IOException {
        if (z) {
            m33125a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    public Editor m33121a(String str) throws IOException {
        return m33120a(str, -1L);
    }

    /* renamed from: a */
    public final synchronized Editor m33120a(String str, long j) throws IOException {
        m33130a();
        Entry entry = this.f11296j.get(str);
        if (j != -1 && (entry == null || entry.f11310g != j)) {
            return null;
        }
        if (entry == null) {
            entry = new Entry(str);
            this.f11296j.put(str, entry);
        } else if (entry.f11309f != null) {
            return null;
        }
        Editor editor = new Editor(entry);
        entry.f11309f = editor;
        this.f11295i.append((CharSequence) "DIRTY");
        this.f11295i.append(' ');
        this.f11295i.append((CharSequence) str);
        this.f11295i.append('\n');
        m33117b(this.f11295i);
        return editor;
    }

    /* renamed from: a */
    public final synchronized void m33129a(Editor editor, boolean z) throws IOException {
        Entry entry = editor.f11301a;
        if (entry.f11309f == editor) {
            if (z && !entry.f11308e) {
                for (int i = 0; i < this.f11293g; i++) {
                    if (!editor.f11302b[i]) {
                        editor.m33104a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!entry.m33090b(i).exists()) {
                        editor.m33104a();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.f11293g; i2++) {
                File b = entry.m33090b(i2);
                if (!z) {
                    m33125a(b);
                } else if (b.exists()) {
                    File a = entry.m33097a(i2);
                    b.renameTo(a);
                    long j = entry.f11305b[i2];
                    long length = a.length();
                    entry.f11305b[i2] = length;
                    this.f11294h = (this.f11294h - j) + length;
                }
            }
            this.f11297k++;
            entry.f11309f = null;
            if (entry.f11308e || z) {
                entry.f11308e = true;
                this.f11295i.append((CharSequence) "CLEAN");
                this.f11295i.append(' ');
                this.f11295i.append((CharSequence) entry.f11304a);
                this.f11295i.append((CharSequence) entry.m33098a());
                this.f11295i.append('\n');
                if (z) {
                    long j2 = this.f11298l;
                    this.f11298l = 1 + j2;
                    entry.f11310g = j2;
                }
            } else {
                this.f11296j.remove(entry.f11304a);
                this.f11295i.append((CharSequence) "REMOVE");
                this.f11295i.append(' ');
                this.f11295i.append((CharSequence) entry.f11304a);
                this.f11295i.append('\n');
            }
            m33117b(this.f11295i);
            if (this.f11294h > this.f11292f || m33116c()) {
                this.f11299m.submit(this.f11300n);
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public final void m33130a() {
        if (this.f11295i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @TargetApi(26)
    /* renamed from: a */
    public static void m33122a(Writer writer) throws IOException {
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
}
