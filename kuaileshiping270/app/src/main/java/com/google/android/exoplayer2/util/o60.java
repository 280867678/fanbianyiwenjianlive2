package com.google.android.exoplayer2.util;

import com.bumptech.glide.disklrucache.DiskLruCache;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* loaded from: classes5.dex */
public final class o60 implements Closeable, Flushable {
    public static final Pattern OooOo = Pattern.compile("[a-z0-9_-]{1,120}");
    public final int OooO;
    public final c80 OooO0Oo;
    public final File OooO0o;
    public final File OooO0o0;
    public final File OooO0oO;
    public final File OooO0oo;
    public long OooOO0;
    public final int OooOO0O;
    public BufferedSink OooOOO0;
    public int OooOOOO;
    public boolean OooOOOo;
    public boolean OooOOo;
    public boolean OooOOo0;
    public boolean OooOOoo;
    public boolean OooOo00;
    public final Executor OooOo0O;
    public long OooOO0o = 0;
    public final LinkedHashMap<String, OooO0o> OooOOO = new LinkedHashMap<>(0, 0.75f, true);
    public long OooOo0 = 0;
    public final Runnable OooOo0o = new OooO00o();

    /* loaded from: classes5.dex */
    public final class OooO implements Closeable {
        public final String OooO0Oo;
        public final Source[] OooO0o;
        public final long OooO0o0;

        public OooO(String str, long j, Source[] sourceArr, long[] jArr) {
            this.OooO0Oo = str;
            this.OooO0o0 = j;
            this.OooO0o = sourceArr;
        }

        @Nullable
        public OooO0OO OooO00o() throws IOException {
            return o60.this.OooOO0(this.OooO0Oo, this.OooO0o0);
        }

        public Source OooO0O0(int i) {
            return this.OooO0o[i];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (Source source : this.OooO0o) {
                j60.OooO0o(source);
            }
        }
    }

    /* loaded from: classes5.dex */
    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (o60.this) {
                if (!(!o60.this.OooOOo0) && !o60.this.OooOOo) {
                    try {
                        o60.this.OooOo0O();
                    } catch (IOException unused) {
                        o60.this.OooOOoo = true;
                    }
                    try {
                        if (o60.this.OooOOO()) {
                            o60.this.OooOOoo();
                            o60.this.OooOOOO = 0;
                        }
                    } catch (IOException unused2) {
                        o60.this.OooOo00 = true;
                        o60.this.OooOOO0 = Okio.buffer(Okio.blackhole());
                    }
                }
            }
        }
    }

    /* loaded from: classes5.dex */
    public class OooO0O0 extends p60 {
        public OooO0O0(Sink sink) {
            super(sink);
        }

        @Override // com.google.android.exoplayer2.util.p60
        public void OooO00o(IOException iOException) {
            o60.this.OooOOOo = true;
        }
    }

    /* loaded from: classes5.dex */
    public final class OooO0OO {
        public final OooO0o OooO00o;
        public final boolean[] OooO0O0;
        public boolean OooO0OO;

        /* loaded from: classes5.dex */
        public class OooO00o extends p60 {
            public OooO00o(Sink sink) {
                super(sink);
            }

            @Override // com.google.android.exoplayer2.util.p60
            public void OooO00o(IOException iOException) {
                synchronized (o60.this) {
                    OooO0OO.this.OooO0OO();
                }
            }
        }

        public OooO0OO(OooO0o oooO0o) {
            this.OooO00o = oooO0o;
            this.OooO0O0 = oooO0o.OooO0o0 ? null : new boolean[o60.this.OooOO0O];
        }

        public void OooO00o() throws IOException {
            synchronized (o60.this) {
                if (!this.OooO0OO) {
                    if (this.OooO00o.OooO0o == this) {
                        o60.this.OooO0OO(this, false);
                    }
                    this.OooO0OO = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        public void OooO0O0() throws IOException {
            synchronized (o60.this) {
                if (!this.OooO0OO) {
                    if (this.OooO00o.OooO0o == this) {
                        o60.this.OooO0OO(this, true);
                    }
                    this.OooO0OO = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        public void OooO0OO() {
            if (this.OooO00o.OooO0o == this) {
                int i = 0;
                while (true) {
                    o60 o60Var = o60.this;
                    if (i < o60Var.OooOO0O) {
                        try {
                            o60Var.OooO0Oo.OooO0o(this.OooO00o.OooO0Oo[i]);
                        } catch (IOException unused) {
                        }
                        i++;
                    } else {
                        this.OooO00o.OooO0o = null;
                        return;
                    }
                }
            }
        }

        public Sink OooO0Oo(int i) {
            synchronized (o60.this) {
                if (this.OooO0OO) {
                    throw new IllegalStateException();
                } else if (this.OooO00o.OooO0o != this) {
                    return Okio.blackhole();
                } else {
                    if (!this.OooO00o.OooO0o0) {
                        this.OooO0O0[i] = true;
                    }
                    try {
                        return new OooO00o(o60.this.OooO0Oo.OooO0O0(this.OooO00o.OooO0Oo[i]));
                    } catch (FileNotFoundException unused) {
                        return Okio.blackhole();
                    }
                }
            }
        }
    }

    /* loaded from: classes5.dex */
    public final class OooO0o {
        public final String OooO00o;
        public final long[] OooO0O0;
        public final File[] OooO0OO;
        public final File[] OooO0Oo;
        public OooO0OO OooO0o;
        public boolean OooO0o0;
        public long OooO0oO;

        public OooO0o(String str) {
            this.OooO00o = str;
            int i = o60.this.OooOO0O;
            this.OooO0O0 = new long[i];
            this.OooO0OO = new File[i];
            this.OooO0Oo = new File[i];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i2 = 0; i2 < o60.this.OooOO0O; i2++) {
                sb.append(i2);
                this.OooO0OO[i2] = new File(o60.this.OooO0o0, sb.toString());
                sb.append(".tmp");
                this.OooO0Oo[i2] = new File(o60.this.OooO0o0, sb.toString());
                sb.setLength(length);
            }
        }

        public final IOException OooO00o(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public void OooO0O0(String[] strArr) throws IOException {
            if (strArr.length == o60.this.OooOO0O) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.OooO0O0[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        OooO00o(strArr);
                        throw null;
                    }
                }
                return;
            }
            OooO00o(strArr);
            throw null;
        }

        public OooO OooO0OO() {
            if (Thread.holdsLock(o60.this)) {
                Source[] sourceArr = new Source[o60.this.OooOO0O];
                long[] jArr = (long[]) this.OooO0O0.clone();
                for (int i = 0; i < o60.this.OooOO0O; i++) {
                    try {
                        sourceArr[i] = o60.this.OooO0Oo.OooO00o(this.OooO0OO[i]);
                    } catch (FileNotFoundException unused) {
                        for (int i2 = 0; i2 < o60.this.OooOO0O && sourceArr[i2] != null; i2++) {
                            j60.OooO0o(sourceArr[i2]);
                        }
                        try {
                            o60.this.OooOo0(this);
                            return null;
                        } catch (IOException unused2) {
                            return null;
                        }
                    }
                }
                return new OooO(this.OooO00o, this.OooO0oO, sourceArr, jArr);
            }
            throw new AssertionError();
        }

        public void OooO0Oo(BufferedSink bufferedSink) throws IOException {
            for (long j : this.OooO0O0) {
                bufferedSink.writeByte(32).writeDecimalLong(j);
            }
        }
    }

    public o60(c80 c80Var, File file, int i, int i2, long j, Executor executor) {
        this.OooO0Oo = c80Var;
        this.OooO0o0 = file;
        this.OooO = i;
        this.OooO0o = new File(file, DiskLruCache.JOURNAL_FILE);
        this.OooO0oO = new File(file, DiskLruCache.JOURNAL_FILE_TEMP);
        this.OooO0oo = new File(file, DiskLruCache.JOURNAL_FILE_BACKUP);
        this.OooOO0O = i2;
        this.OooOO0 = j;
        this.OooOo0O = executor;
    }

    public static /* synthetic */ void OooO00o(Throwable th, AutoCloseable autoCloseable) {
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

    public static o60 OooO0Oo(c80 c80Var, File file, int i, int i2, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            return new o60(c80Var, file, i, i2, j, new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), j60.Oooo00o("OkHttp DiskLruCache", true)));
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    public final synchronized void OooO0O0() {
        if (isClosed()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public synchronized void OooO0OO(OooO0OO oooO0OO, boolean z) throws IOException {
        OooO0o oooO0o = oooO0OO.OooO00o;
        if (oooO0o.OooO0o == oooO0OO) {
            if (z && !oooO0o.OooO0o0) {
                for (int i = 0; i < this.OooOO0O; i++) {
                    if (!oooO0OO.OooO0O0[i]) {
                        oooO0OO.OooO00o();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!this.OooO0Oo.OooO0Oo(oooO0o.OooO0Oo[i])) {
                        oooO0OO.OooO00o();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.OooOO0O; i2++) {
                File file = oooO0o.OooO0Oo[i2];
                if (!z) {
                    this.OooO0Oo.OooO0o(file);
                } else if (this.OooO0Oo.OooO0Oo(file)) {
                    File file2 = oooO0o.OooO0OO[i2];
                    this.OooO0Oo.OooO0o0(file, file2);
                    long j = oooO0o.OooO0O0[i2];
                    long OooO0oo = this.OooO0Oo.OooO0oo(file2);
                    oooO0o.OooO0O0[i2] = OooO0oo;
                    this.OooOO0o = (this.OooOO0o - j) + OooO0oo;
                }
            }
            this.OooOOOO++;
            oooO0o.OooO0o = null;
            if (oooO0o.OooO0o0 || z) {
                oooO0o.OooO0o0 = true;
                this.OooOOO0.writeUtf8(DiskLruCache.CLEAN).writeByte(32);
                this.OooOOO0.writeUtf8(oooO0o.OooO00o);
                oooO0o.OooO0Oo(this.OooOOO0);
                this.OooOOO0.writeByte(10);
                if (z) {
                    long j2 = this.OooOo0;
                    this.OooOo0 = 1 + j2;
                    oooO0o.OooO0oO = j2;
                }
            } else {
                this.OooOOO.remove(oooO0o.OooO00o);
                this.OooOOO0.writeUtf8(DiskLruCache.REMOVE).writeByte(32);
                this.OooOOO0.writeUtf8(oooO0o.OooO00o);
                this.OooOOO0.writeByte(10);
            }
            this.OooOOO0.flush();
            if (this.OooOO0o > this.OooOO0 || OooOOO()) {
                this.OooOo0O.execute(this.OooOo0o);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public void OooO0o0() throws IOException {
        close();
        this.OooO0Oo.OooO0OO(this.OooO0o0);
    }

    @Nullable
    public OooO0OO OooO0oo(String str) throws IOException {
        return OooOO0(str, -1L);
    }

    public synchronized OooO0OO OooOO0(String str, long j) throws IOException {
        OooOOO0();
        OooO0O0();
        OooOo0o(str);
        OooO0o oooO0o = this.OooOOO.get(str);
        if (j != -1 && (oooO0o == null || oooO0o.OooO0oO != j)) {
            return null;
        }
        if (oooO0o != null && oooO0o.OooO0o != null) {
            return null;
        }
        if (!this.OooOOoo && !this.OooOo00) {
            this.OooOOO0.writeUtf8(DiskLruCache.DIRTY).writeByte(32).writeUtf8(str).writeByte(10);
            this.OooOOO0.flush();
            if (this.OooOOOo) {
                return null;
            }
            if (oooO0o == null) {
                oooO0o = new OooO0o(str);
                this.OooOOO.put(str, oooO0o);
            }
            OooO0OO oooO0OO = new OooO0OO(oooO0o);
            oooO0o.OooO0o = oooO0OO;
            return oooO0OO;
        }
        this.OooOo0O.execute(this.OooOo0o);
        return null;
    }

    public synchronized OooO OooOO0o(String str) throws IOException {
        OooOOO0();
        OooO0O0();
        OooOo0o(str);
        OooO0o oooO0o = this.OooOOO.get(str);
        if (oooO0o != null && oooO0o.OooO0o0) {
            OooO OooO0OO2 = oooO0o.OooO0OO();
            if (OooO0OO2 == null) {
                return null;
            }
            this.OooOOOO++;
            this.OooOOO0.writeUtf8(DiskLruCache.READ).writeByte(32).writeUtf8(str).writeByte(10);
            if (OooOOO()) {
                this.OooOo0O.execute(this.OooOo0o);
            }
            return OooO0OO2;
        }
        return null;
    }

    public boolean OooOOO() {
        int i = this.OooOOOO;
        return i >= 2000 && i >= this.OooOOO.size();
    }

    public synchronized void OooOOO0() throws IOException {
        if (!this.OooOOo0) {
            if (this.OooO0Oo.OooO0Oo(this.OooO0oo)) {
                if (this.OooO0Oo.OooO0Oo(this.OooO0o)) {
                    this.OooO0Oo.OooO0o(this.OooO0oo);
                } else {
                    this.OooO0Oo.OooO0o0(this.OooO0oo, this.OooO0o);
                }
            }
            if (this.OooO0Oo.OooO0Oo(this.OooO0o)) {
                try {
                    OooOOo0();
                    OooOOOo();
                    this.OooOOo0 = true;
                    return;
                } catch (IOException e) {
                    i80 OooOOO0 = i80.OooOOO0();
                    OooOOO0.OooOo0(5, "DiskLruCache " + this.OooO0o0 + " is corrupt: " + e.getMessage() + ", removing", e);
                    OooO0o0();
                    this.OooOOo = false;
                }
            }
            OooOOoo();
            this.OooOOo0 = true;
        }
    }

    public final BufferedSink OooOOOO() throws FileNotFoundException {
        return Okio.buffer(new OooO0O0(this.OooO0Oo.OooO0oO(this.OooO0o)));
    }

    public final void OooOOOo() throws IOException {
        this.OooO0Oo.OooO0o(this.OooO0oO);
        Iterator<OooO0o> it = this.OooOOO.values().iterator();
        while (it.hasNext()) {
            OooO0o next = it.next();
            int i = 0;
            if (next.OooO0o == null) {
                while (i < this.OooOO0O) {
                    this.OooOO0o += next.OooO0O0[i];
                    i++;
                }
            } else {
                next.OooO0o = null;
                while (i < this.OooOO0O) {
                    this.OooO0Oo.OooO0o(next.OooO0OO[i]);
                    this.OooO0Oo.OooO0o(next.OooO0Oo[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void OooOOo(String str) throws IOException {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                str2 = str.substring(i);
                if (indexOf == 6 && str.startsWith(DiskLruCache.REMOVE)) {
                    this.OooOOO.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            OooO0o oooO0o = this.OooOOO.get(str2);
            if (oooO0o == null) {
                oooO0o = new OooO0o(str2);
                this.OooOOO.put(str2, oooO0o);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith(DiskLruCache.CLEAN)) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                oooO0o.OooO0o0 = true;
                oooO0o.OooO0o = null;
                oooO0o.OooO0O0(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith(DiskLruCache.DIRTY)) {
                oooO0o.OooO0o = new OooO0OO(oooO0o);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith(DiskLruCache.READ)) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    public final void OooOOo0() throws IOException {
        BufferedSource buffer = Okio.buffer(this.OooO0Oo.OooO00o(this.OooO0o));
        try {
            String readUtf8LineStrict = buffer.readUtf8LineStrict();
            String readUtf8LineStrict2 = buffer.readUtf8LineStrict();
            String readUtf8LineStrict3 = buffer.readUtf8LineStrict();
            String readUtf8LineStrict4 = buffer.readUtf8LineStrict();
            String readUtf8LineStrict5 = buffer.readUtf8LineStrict();
            if (!DiskLruCache.MAGIC.equals(readUtf8LineStrict) || !"1".equals(readUtf8LineStrict2) || !Integer.toString(this.OooO).equals(readUtf8LineStrict3) || !Integer.toString(this.OooOO0O).equals(readUtf8LineStrict4) || !"".equals(readUtf8LineStrict5)) {
                throw new IOException("unexpected journal header: [" + readUtf8LineStrict + ", " + readUtf8LineStrict2 + ", " + readUtf8LineStrict4 + ", " + readUtf8LineStrict5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    OooOOo(buffer.readUtf8LineStrict());
                    i++;
                } catch (EOFException unused) {
                    this.OooOOOO = i - this.OooOOO.size();
                    if (!buffer.exhausted()) {
                        OooOOoo();
                    } else {
                        this.OooOOO0 = OooOOOO();
                    }
                    if (buffer != null) {
                        OooO00o(null, buffer);
                        return;
                    }
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (buffer != null) {
                    OooO00o(th, buffer);
                }
                throw th2;
            }
        }
    }

    public synchronized void OooOOoo() throws IOException {
        if (this.OooOOO0 != null) {
            this.OooOOO0.close();
        }
        BufferedSink buffer = Okio.buffer(this.OooO0Oo.OooO0O0(this.OooO0oO));
        buffer.writeUtf8(DiskLruCache.MAGIC).writeByte(10);
        buffer.writeUtf8("1").writeByte(10);
        buffer.writeDecimalLong(this.OooO).writeByte(10);
        buffer.writeDecimalLong(this.OooOO0O).writeByte(10);
        buffer.writeByte(10);
        for (OooO0o oooO0o : this.OooOOO.values()) {
            if (oooO0o.OooO0o != null) {
                buffer.writeUtf8(DiskLruCache.DIRTY).writeByte(32);
                buffer.writeUtf8(oooO0o.OooO00o);
                buffer.writeByte(10);
            } else {
                buffer.writeUtf8(DiskLruCache.CLEAN).writeByte(32);
                buffer.writeUtf8(oooO0o.OooO00o);
                oooO0o.OooO0Oo(buffer);
                buffer.writeByte(10);
            }
        }
        if (buffer != null) {
            OooO00o(null, buffer);
        }
        if (this.OooO0Oo.OooO0Oo(this.OooO0o)) {
            this.OooO0Oo.OooO0o0(this.OooO0o, this.OooO0oo);
        }
        this.OooO0Oo.OooO0o0(this.OooO0oO, this.OooO0o);
        this.OooO0Oo.OooO0o(this.OooO0oo);
        this.OooOOO0 = OooOOOO();
        this.OooOOOo = false;
        this.OooOo00 = false;
    }

    public boolean OooOo0(OooO0o oooO0o) throws IOException {
        OooO0OO oooO0OO = oooO0o.OooO0o;
        if (oooO0OO != null) {
            oooO0OO.OooO0OO();
        }
        for (int i = 0; i < this.OooOO0O; i++) {
            this.OooO0Oo.OooO0o(oooO0o.OooO0OO[i]);
            long j = this.OooOO0o;
            long[] jArr = oooO0o.OooO0O0;
            this.OooOO0o = j - jArr[i];
            jArr[i] = 0;
        }
        this.OooOOOO++;
        this.OooOOO0.writeUtf8(DiskLruCache.REMOVE).writeByte(32).writeUtf8(oooO0o.OooO00o).writeByte(10);
        this.OooOOO.remove(oooO0o.OooO00o);
        if (OooOOO()) {
            this.OooOo0O.execute(this.OooOo0o);
        }
        return true;
    }

    public synchronized boolean OooOo00(String str) throws IOException {
        OooOOO0();
        OooO0O0();
        OooOo0o(str);
        OooO0o oooO0o = this.OooOOO.get(str);
        if (oooO0o == null) {
            return false;
        }
        boolean OooOo0 = OooOo0(oooO0o);
        if (OooOo0 && this.OooOO0o <= this.OooOO0) {
            this.OooOOoo = false;
        }
        return OooOo0;
    }

    public void OooOo0O() throws IOException {
        while (this.OooOO0o > this.OooOO0) {
            OooOo0(this.OooOOO.values().iterator().next());
        }
        this.OooOOoo = false;
    }

    public final void OooOo0o(String str) {
        if (!OooOo.matcher(str).matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        OooO0o[] oooO0oArr;
        if (this.OooOOo0 && !this.OooOOo) {
            for (OooO0o oooO0o : (OooO0o[]) this.OooOOO.values().toArray(new OooO0o[this.OooOOO.size()])) {
                if (oooO0o.OooO0o != null) {
                    oooO0o.OooO0o.OooO00o();
                }
            }
            OooOo0O();
            this.OooOOO0.close();
            this.OooOOO0 = null;
            this.OooOOo = true;
            return;
        }
        this.OooOOo = true;
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.OooOOo0) {
            OooO0O0();
            OooOo0O();
            this.OooOOO0.flush();
        }
    }

    public synchronized boolean isClosed() {
        return this.OooOOo;
    }
}
