package com;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import arm.w6;
import com.tomatolive.library.utils.ConstantUtils;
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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: ۢۖۖۖۢۖۢۖۢۢۢۢۢۢۖۖۖۢۖۖۢۖۖۢۢۖۢۢۢۢ */
/* renamed from: com.rj */
/* loaded from: classes6.dex */
public final class C11456rj implements Closeable {

    /* renamed from: a */
    public final File f39186a;

    /* renamed from: b */
    public final File f39187b;

    /* renamed from: c */
    public final File f39188c;

    /* renamed from: d */
    public final File f39189d;

    /* renamed from: e */
    public final int f39190e;

    /* renamed from: f */
    public long f39191f;

    /* renamed from: g */
    public final int f39192g;

    /* renamed from: i */
    public Writer f39194i;

    /* renamed from: k */
    public int f39196k;

    /* renamed from: h */
    public long f39193h = 0;

    /* renamed from: j */
    public final LinkedHashMap<String, w6.d> f39195j = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: l */
    public long f39197l = 0;

    /* renamed from: m */
    public final ThreadPoolExecutor f39198m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC11452rf(null));

    /* renamed from: n */
    public final Callable<Void> f39199n = new CallableC11451re(this);

    public C11456rj(File file, int i, int i2, long j) {
        this.f39186a = file;
        this.f39190e = i;
        this.f39187b = new File(file, "journal");
        this.f39188c = new File(file, "journal.tmp");
        this.f39189d = new File(file, "journal.bkp");
        this.f39192g = i2;
        this.f39191f = j;
    }

    /* renamed from: a */
    public static void m33528a(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    public static void m33526a(File file, File file2, boolean z) {
        if (z) {
            m33528a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    /* renamed from: a */
    public static void m33525a(Writer writer) {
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

    @TargetApi(26)
    /* renamed from: b */
    public static void m33523b(Writer writer) {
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

    /* renamed from: a */
    public final synchronized void m33529a(C11453rg rgVar, boolean z) {
        C11454rh rhVar = rgVar.f39173a;
        if (rhVar.f39182f == rgVar) {
            if (z && !rhVar.f39181e) {
                for (int i = 0; i < this.f39192g; i++) {
                    if (!rgVar.f39174b[i]) {
                        rgVar.m33533a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!rhVar.f39180d[i].exists()) {
                        rgVar.m33533a();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.f39192g; i2++) {
                File file = rhVar.f39180d[i2];
                if (!z) {
                    m33528a(file);
                } else if (file.exists()) {
                    File file2 = rhVar.f39179c[i2];
                    file.renameTo(file2);
                    long j = rhVar.f39178b[i2];
                    long length = file2.length();
                    rhVar.f39178b[i2] = length;
                    this.f39193h = (this.f39193h - j) + length;
                }
            }
            this.f39196k++;
            rhVar.f39182f = null;
            if (rhVar.f39181e || z) {
                rhVar.f39181e = true;
                this.f39194i.append((CharSequence) "CLEAN");
                this.f39194i.append(' ');
                this.f39194i.append((CharSequence) rhVar.f39177a);
                this.f39194i.append((CharSequence) rhVar.m33531a());
                this.f39194i.append('\n');
                if (z) {
                    long j2 = this.f39197l;
                    this.f39197l = 1 + j2;
                    rhVar.f39183g = j2;
                }
            } else {
                this.f39195j.remove(rhVar.f39177a);
                this.f39194i.append((CharSequence) "REMOVE");
                this.f39194i.append(' ');
                this.f39194i.append((CharSequence) rhVar.f39177a);
                this.f39194i.append('\n');
            }
            m33523b(this.f39194i);
            if (this.f39193h > this.f39191f || m33518k()) {
                this.f39198m.submit(this.f39199n);
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: b */
    public synchronized C11455ri m33522b(String str) {
        m33519j();
        C11454rh rhVar = this.f39195j.get(str);
        if (rhVar == null) {
            return null;
        }
        if (!rhVar.f39181e) {
            return null;
        }
        for (File file : rhVar.f39179c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f39196k++;
        this.f39194i.append((CharSequence) "READ");
        this.f39194i.append(' ');
        this.f39194i.append((CharSequence) str);
        this.f39194i.append('\n');
        if (m33518k()) {
            this.f39198m.submit(this.f39199n);
        }
        return new C11455ri(this, str, rhVar.f39183g, rhVar.f39179c, rhVar.f39178b, null);
    }

    /* renamed from: c */
    public final void m33521c(String str) {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                str2 = str.substring(i);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.f39195j.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            w6.d dVar = (C11454rh) this.f39195j.get(str2);
            if (dVar == null) {
                dVar = new C11454rh(this, str2, null);
                this.f39195j.put(str2, dVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(ConstantUtils.PLACEHOLDER_STR_ONE);
                dVar.f39181e = true;
                dVar.f39182f = null;
                if (split.length == dVar.f39184h.f39192g) {
                    for (int i2 = 0; i2 < split.length; i2++) {
                        try {
                            dVar.f39178b[i2] = Long.parseLong(split[i2]);
                        } catch (NumberFormatException unused) {
                            dVar.m33530a(split);
                            throw null;
                        }
                    }
                    return;
                }
                dVar.m33530a(split);
                throw null;
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f39182f = new C11453rg(this, dVar, null);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                throw new IOException(C7565hQ.m44560a("unexpected journal line: ", str));
            }
        } else {
            throw new IOException(C7565hQ.m44560a("unexpected journal line: ", str));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f39194i != null) {
            Iterator it2 = new ArrayList(this.f39195j.values()).iterator();
            while (it2.hasNext()) {
                C11454rh rhVar = (C11454rh) it2.next();
                if (rhVar.f39182f != null) {
                    rhVar.f39182f.m33533a();
                }
            }
            m33514o();
            m33525a(this.f39194i);
            this.f39194i = null;
        }
    }

    /* renamed from: d */
    public synchronized boolean m33520d(String str) {
        m33519j();
        C11454rh rhVar = this.f39195j.get(str);
        if (rhVar != null && rhVar.f39182f == null) {
            for (int i = 0; i < this.f39192g; i++) {
                File file = rhVar.f39179c[i];
                if (file.exists() && !file.delete()) {
                    throw new IOException("failed to delete " + file);
                }
                this.f39193h -= rhVar.f39178b[i];
                rhVar.f39178b[i] = 0;
            }
            this.f39196k++;
            this.f39194i.append((CharSequence) "REMOVE");
            this.f39194i.append(' ');
            this.f39194i.append((CharSequence) str);
            this.f39194i.append('\n');
            this.f39195j.remove(str);
            if (m33518k()) {
                this.f39198m.submit(this.f39199n);
            }
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public final void m33519j() {
        if (this.f39194i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: k */
    public final boolean m33518k() {
        int i = this.f39196k;
        return i >= 2000 && i >= this.f39195j.size();
    }

    /* renamed from: l */
    public final void m33517l() {
        m33528a(this.f39188c);
        Iterator<w6.d> it2 = this.f39195j.values().iterator();
        while (it2.hasNext()) {
            C11454rh next = it2.next();
            int i = 0;
            if (next.f39182f == null) {
                while (i < this.f39192g) {
                    this.f39193h += next.f39178b[i];
                    i++;
                }
            } else {
                next.f39182f = null;
                while (i < this.f39192g) {
                    m33528a(next.f39179c[i]);
                    m33528a(next.f39180d[i]);
                    i++;
                }
                it2.remove();
            }
        }
    }

    /* renamed from: m */
    public final void m33516m() {
        C11429rI rIVar = new C11429rI(new FileInputStream(this.f39187b), C11488sO.f39323a);
        try {
            String k = rIVar.m33577k();
            String k2 = rIVar.m33577k();
            String k3 = rIVar.m33577k();
            String k4 = rIVar.m33577k();
            String k5 = rIVar.m33577k();
            if (!"libcore.io.DiskLruCache".equals(k) || !"1".equals(k2) || !Integer.toString(this.f39190e).equals(k3) || !Integer.toString(this.f39192g).equals(k4) || !"".equals(k5)) {
                throw new IOException("unexpected journal header: [" + k + ", " + k2 + ", " + k4 + ", " + k5 + "]");
            }
            boolean z = false;
            int i = 0;
            while (true) {
                try {
                    m33521c(rIVar.m33577k());
                    i++;
                } catch (EOFException unused) {
                    this.f39196k = i - this.f39195j.size();
                    if (rIVar.f39135e == -1) {
                        z = true;
                    }
                    if (z) {
                        m33515n();
                    } else {
                        this.f39194i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f39187b, true), C11488sO.f39323a));
                    }
                    try {
                        rIVar.close();
                        return;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                rIVar.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    /* renamed from: n */
    public final synchronized void m33515n() {
        C11454rh next;
        String str;
        if (this.f39194i != null) {
            m33525a(this.f39194i);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f39188c), C11488sO.f39323a));
        bufferedWriter.write("libcore.io.DiskLruCache");
        bufferedWriter.write("\n");
        bufferedWriter.write("1");
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f39190e));
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f39192g));
        bufferedWriter.write("\n");
        bufferedWriter.write("\n");
        Iterator<w6.d> it2 = this.f39195j.values().iterator();
        while (it2.hasNext()) {
            if (it2.next().f39182f != null) {
                str = "DIRTY " + next.f39177a + '\n';
            } else {
                str = "CLEAN " + next.f39177a + next.m33531a() + '\n';
            }
            bufferedWriter.write(str);
        }
        m33525a(bufferedWriter);
        if (this.f39187b.exists()) {
            m33526a(this.f39187b, this.f39189d, true);
        }
        m33526a(this.f39188c, this.f39187b, false);
        this.f39189d.delete();
        this.f39194i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f39187b, true), C11488sO.f39323a));
    }

    /* renamed from: o */
    public final void m33514o() {
        while (this.f39193h > this.f39191f) {
            m33520d(this.f39195j.entrySet().iterator().next().getKey());
        }
    }

    /* renamed from: a */
    public final synchronized C11453rg m33524a(String str, long j) {
        m33519j();
        w6.d dVar = (C11454rh) this.f39195j.get(str);
        if (j != -1 && (dVar == null || dVar.f39183g != j)) {
            return null;
        }
        if (dVar == null) {
            dVar = new C11454rh(this, str, null);
            this.f39195j.put(str, dVar);
        } else if (dVar.f39182f != null) {
            return null;
        }
        C11453rg rgVar = new C11453rg(this, dVar, null);
        dVar.f39182f = rgVar;
        this.f39194i.append((CharSequence) "DIRTY");
        this.f39194i.append(' ');
        this.f39194i.append((CharSequence) str);
        this.f39194i.append('\n');
        m33523b(this.f39194i);
        return rgVar;
    }

    /* renamed from: a */
    public static C11456rj m33527a(File file, int i, int i2, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    m33526a(file2, file3, false);
                }
            }
            C11456rj rjVar = new C11456rj(file, i, i2, j);
            if (rjVar.f39187b.exists()) {
                try {
                    rjVar.m33516m();
                    rjVar.m33517l();
                    return rjVar;
                } catch (IOException e) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    rjVar.close();
                    C11488sO.m33446a(rjVar.f39186a);
                }
            }
            file.mkdirs();
            C11456rj rjVar2 = new C11456rj(file, i, i2, j);
            rjVar2.m33515n();
            return rjVar2;
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }
}
