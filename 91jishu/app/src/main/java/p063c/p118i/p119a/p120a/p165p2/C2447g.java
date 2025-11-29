package p063c.p118i.p119a.p120a.p165p2;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: c.i.a.a.p2.g */
/* loaded from: classes.dex */
public final class C2447g {

    /* renamed from: a */
    private final File f10416a;

    /* renamed from: b */
    private final File f10417b;

    /* renamed from: c.i.a.a.p2.g$a */
    /* loaded from: classes.dex */
    private static final class C2448a extends OutputStream {

        /* renamed from: a */
        private final FileOutputStream f10418a;

        /* renamed from: b */
        private boolean f10419b = false;

        public C2448a(File file) {
            this.f10418a = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f10419b) {
                return;
            }
            this.f10419b = true;
            flush();
            try {
                this.f10418a.getFD().sync();
            } catch (IOException e) {
                C2485u.m17295i("AtomicFile", "Failed to sync file descriptor:", e);
            }
            this.f10418a.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            this.f10418a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            this.f10418a.write(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            this.f10418a.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            this.f10418a.write(bArr, i, i2);
        }
    }

    public C2447g(File file) {
        this.f10416a = file;
        this.f10417b = new File(String.valueOf(file.getPath()).concat(".bak"));
    }

    /* renamed from: e */
    private void m17550e() {
        if (this.f10417b.exists()) {
            this.f10416a.delete();
            this.f10417b.renameTo(this.f10416a);
        }
    }

    /* renamed from: a */
    public void m17554a() {
        this.f10416a.delete();
        this.f10417b.delete();
    }

    /* renamed from: b */
    public void m17553b(OutputStream outputStream) {
        outputStream.close();
        this.f10417b.delete();
    }

    /* renamed from: c */
    public boolean m17552c() {
        return this.f10416a.exists() || this.f10417b.exists();
    }

    /* renamed from: d */
    public InputStream m17551d() {
        m17550e();
        return new FileInputStream(this.f10416a);
    }

    /* renamed from: f */
    public OutputStream m17549f() {
        if (this.f10416a.exists()) {
            if (this.f10417b.exists()) {
                this.f10416a.delete();
            } else if (!this.f10416a.renameTo(this.f10417b)) {
                String valueOf = String.valueOf(this.f10416a);
                String valueOf2 = String.valueOf(this.f10417b);
                StringBuilder sb = new StringBuilder(valueOf.length() + 37 + valueOf2.length());
                sb.append("Couldn't rename file ");
                sb.append(valueOf);
                sb.append(" to backup file ");
                sb.append(valueOf2);
                C2485u.m17296h("AtomicFile", sb.toString());
            }
        }
        try {
            return new C2448a(this.f10416a);
        } catch (FileNotFoundException e) {
            File parentFile = this.f10416a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                String valueOf3 = String.valueOf(this.f10416a);
                StringBuilder sb2 = new StringBuilder(valueOf3.length() + 16);
                sb2.append("Couldn't create ");
                sb2.append(valueOf3);
                throw new IOException(sb2.toString(), e);
            }
            try {
                return new C2448a(this.f10416a);
            } catch (FileNotFoundException e2) {
                String valueOf4 = String.valueOf(this.f10416a);
                StringBuilder sb3 = new StringBuilder(valueOf4.length() + 16);
                sb3.append("Couldn't create ");
                sb3.append(valueOf4);
                throw new IOException(sb3.toString(), e2);
            }
        }
    }
}
