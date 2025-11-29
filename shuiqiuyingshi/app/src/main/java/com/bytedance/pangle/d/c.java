package com.bytedance.pangle.d;

import com.bytedance.pangle.util.f;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class c implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private final FileInputStream f894a;

    /* renamed from: b  reason: collision with root package name */
    private a f895b;
    private b[] c;
    private C0017c[] d;
    private final Map<String, C0017c> e = new HashMap();

    public static boolean a(File file) {
        try {
            f.a(new c(file));
            return true;
        } catch (IOException unused) {
            f.a((Closeable) null);
            return false;
        } catch (Throwable th) {
            f.a((Closeable) null);
            throw th;
        }
    }

    private c(File file) {
        C0017c[] c0017cArr;
        this.f895b = null;
        this.c = null;
        this.d = null;
        FileInputStream fileInputStream = new FileInputStream(file);
        this.f894a = fileInputStream;
        FileChannel channel = fileInputStream.getChannel();
        this.f895b = new a(channel, (byte) 0);
        ByteBuffer allocate = ByteBuffer.allocate(128);
        allocate.limit(this.f895b.j);
        allocate.order(this.f895b.f896a[5] == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
        channel.position(this.f895b.f);
        this.c = new b[this.f895b.k];
        for (int i = 0; i < this.c.length; i++) {
            b(channel, allocate, "failed to read phdr.");
            this.c[i] = new b(allocate, this.f895b.f896a[4], (byte) 0);
        }
        channel.position(this.f895b.g);
        allocate.limit(this.f895b.l);
        this.d = new C0017c[this.f895b.m];
        for (int i2 = 0; i2 < this.d.length; i2++) {
            b(channel, allocate, "failed to read shdr.");
            this.d[i2] = new C0017c(allocate, this.f895b.f896a[4], (byte) 0);
        }
        if (this.f895b.n > 0) {
            C0017c c0017c = this.d[this.f895b.n];
            ByteBuffer allocate2 = ByteBuffer.allocate((int) c0017c.f);
            this.f894a.getChannel().position(c0017c.e);
            b(this.f894a.getChannel(), allocate2, "failed to read section: " + c0017c.k);
            for (C0017c c0017c2 : this.d) {
                allocate2.position(c0017c2.f900a);
                c0017c2.k = a(allocate2);
                this.e.put(c0017c2.k, c0017c2);
            }
        }
    }

    private static String a(ByteBuffer byteBuffer) {
        byte[] array = byteBuffer.array();
        int position = byteBuffer.position();
        while (byteBuffer.hasRemaining() && array[byteBuffer.position()] != 0) {
            byteBuffer.position(byteBuffer.position() + 1);
        }
        byteBuffer.position(byteBuffer.position() + 1);
        return new String(array, position, (byteBuffer.position() - position) - 1, Charset.forName("ASCII"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(FileChannel fileChannel, ByteBuffer byteBuffer, String str) {
        byteBuffer.rewind();
        int read = fileChannel.read(byteBuffer);
        if (read != byteBuffer.limit()) {
            throw new IOException(str + " Rest bytes insufficient, expect to read " + byteBuffer.limit() + " bytes but only " + read + " bytes were read.");
        }
        byteBuffer.flip();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f894a.close();
        this.e.clear();
        this.c = null;
        this.d = null;
    }

    /* loaded from: classes7.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        public final byte[] f896a;

        /* renamed from: b  reason: collision with root package name */
        public final short f897b;
        public final short c;
        public final int d;
        public final long e;
        public final long f;
        public final long g;
        public final int h;
        public final short i;
        public final short j;
        public final short k;
        public final short l;
        public final short m;
        public final short n;

        /* synthetic */ a(FileChannel fileChannel, byte b2) {
            this(fileChannel);
        }

        private a(FileChannel fileChannel) {
            byte[] bArr = new byte[16];
            this.f896a = bArr;
            fileChannel.position(0L);
            fileChannel.read(ByteBuffer.wrap(bArr));
            if (bArr[0] != Byte.MAX_VALUE || bArr[1] != 69 || bArr[2] != 76 || bArr[3] != 70) {
                throw new IOException(String.format("bad elf magic: %x %x %x %x.", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[2]), Byte.valueOf(bArr[3])));
            }
            byte b2 = bArr[4];
            c.a(b2, 2, "bad elf class: " + ((int) bArr[4]));
            byte b3 = bArr[5];
            c.a(b3, 2, "bad elf data encoding: " + ((int) bArr[5]));
            ByteBuffer allocate = ByteBuffer.allocate(bArr[4] == 1 ? 36 : 48);
            allocate.order(bArr[5] == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
            c.b(fileChannel, allocate, "failed to read rest part of ehdr.");
            this.f897b = allocate.getShort();
            this.c = allocate.getShort();
            int i = allocate.getInt();
            this.d = i;
            c.a(i, 1, "bad elf version: " + i);
            byte b4 = bArr[4];
            if (b4 == 1) {
                this.e = allocate.getInt();
                this.f = allocate.getInt();
                this.g = allocate.getInt();
            } else if (b4 == 2) {
                this.e = allocate.getLong();
                this.f = allocate.getLong();
                this.g = allocate.getLong();
            } else {
                throw new IOException("Unexpected elf class: " + ((int) bArr[4]));
            }
            this.h = allocate.getInt();
            this.i = allocate.getShort();
            this.j = allocate.getShort();
            this.k = allocate.getShort();
            this.l = allocate.getShort();
            this.m = allocate.getShort();
            this.n = allocate.getShort();
        }
    }

    /* loaded from: classes7.dex */
    static class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f898a;

        /* renamed from: b  reason: collision with root package name */
        public final int f899b;
        public final long c;
        public final long d;
        public final long e;
        public final long f;
        public final long g;
        public final long h;

        /* synthetic */ b(ByteBuffer byteBuffer, int i, byte b2) {
            this(byteBuffer, i);
        }

        private b(ByteBuffer byteBuffer, int i) {
            if (i == 1) {
                this.f898a = byteBuffer.getInt();
                this.c = byteBuffer.getInt();
                this.d = byteBuffer.getInt();
                this.e = byteBuffer.getInt();
                this.f = byteBuffer.getInt();
                this.g = byteBuffer.getInt();
                this.f899b = byteBuffer.getInt();
                this.h = byteBuffer.getInt();
            } else if (i == 2) {
                this.f898a = byteBuffer.getInt();
                this.f899b = byteBuffer.getInt();
                this.c = byteBuffer.getLong();
                this.d = byteBuffer.getLong();
                this.e = byteBuffer.getLong();
                this.f = byteBuffer.getLong();
                this.g = byteBuffer.getLong();
                this.h = byteBuffer.getLong();
            } else {
                throw new IOException("Unexpected elf class: ".concat(String.valueOf(i)));
            }
        }
    }

    /* renamed from: com.bytedance.pangle.d.c$c  reason: collision with other inner class name */
    /* loaded from: classes7.dex */
    static class C0017c {

        /* renamed from: a  reason: collision with root package name */
        public final int f900a;

        /* renamed from: b  reason: collision with root package name */
        public final int f901b;
        public final long c;
        public final long d;
        public final long e;
        public final long f;
        public final int g;
        public final int h;
        public final long i;
        public final long j;
        public String k;

        /* synthetic */ C0017c(ByteBuffer byteBuffer, int i, byte b2) {
            this(byteBuffer, i);
        }

        private C0017c(ByteBuffer byteBuffer, int i) {
            if (i == 1) {
                this.f900a = byteBuffer.getInt();
                this.f901b = byteBuffer.getInt();
                this.c = byteBuffer.getInt();
                this.d = byteBuffer.getInt();
                this.e = byteBuffer.getInt();
                this.f = byteBuffer.getInt();
                this.g = byteBuffer.getInt();
                this.h = byteBuffer.getInt();
                this.i = byteBuffer.getInt();
                this.j = byteBuffer.getInt();
            } else if (i == 2) {
                this.f900a = byteBuffer.getInt();
                this.f901b = byteBuffer.getInt();
                this.c = byteBuffer.getLong();
                this.d = byteBuffer.getLong();
                this.e = byteBuffer.getLong();
                this.f = byteBuffer.getLong();
                this.g = byteBuffer.getInt();
                this.h = byteBuffer.getInt();
                this.i = byteBuffer.getLong();
                this.j = byteBuffer.getLong();
            } else {
                throw new IOException("Unexpected elf class: ".concat(String.valueOf(i)));
            }
            this.k = null;
        }
    }

    static /* synthetic */ void a(int i, int i2, String str) {
        if (i <= 0 || i > i2) {
            throw new IOException(str);
        }
    }
}
