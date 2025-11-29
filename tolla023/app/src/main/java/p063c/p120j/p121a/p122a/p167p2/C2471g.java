package p063c.p120j.p121a.p122a.p167p2;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: c.j.a.a.p2.g */
/* loaded from: classes.dex */
public final class C2471g {

    /* renamed from: a */
    private final File f10444a;

    /* renamed from: b */
    private final File f10445b;

    /* renamed from: c.j.a.a.p2.g$a */
    /* loaded from: classes.dex */
    private static final class C2472a extends OutputStream {

        /* renamed from: a */
        private final FileOutputStream f10446a;

        /* renamed from: b */
        private boolean f10447b = false;

        public C2472a(File file) {
            this.f10446a = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f10447b) {
                return;
            }
            this.f10447b = true;
            flush();
            try {
                this.f10446a.getFD().sync();
            } catch (IOException e) {
                C2509u.m18302i("AtomicFile", "Failed to sync file descriptor:", e);
            }
            this.f10446a.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            this.f10446a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            this.f10446a.write(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            this.f10446a.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            this.f10446a.write(bArr, i, i2);
        }
    }

    public C2471g(File file) {
        this.f10444a = file;
        this.f10445b = new File(String.valueOf(file.getPath()).concat(".bak"));
    }

    /* renamed from: e */
    private void m18557e() {
        if (this.f10445b.exists()) {
            this.f10444a.delete();
            this.f10445b.renameTo(this.f10444a);
        }
    }

    /* renamed from: a */
    public void m18561a() {
        this.f10444a.delete();
        this.f10445b.delete();
    }

    /* renamed from: b */
    public void m18560b(OutputStream outputStream) {
        outputStream.close();
        this.f10445b.delete();
    }

    /* renamed from: c */
    public boolean m18559c() {
        return this.f10444a.exists() || this.f10445b.exists();
    }

    /* renamed from: d */
    public InputStream m18558d() {
        m18557e();
        return new FileInputStream(this.f10444a);
    }

    /* renamed from: f */
    public OutputStream m18556f() {
        if (this.f10444a.exists()) {
            if (this.f10445b.exists()) {
                this.f10444a.delete();
            } else if (!this.f10444a.renameTo(this.f10445b)) {
                String valueOf = String.valueOf(this.f10444a);
                String valueOf2 = String.valueOf(this.f10445b);
                StringBuilder sb = new StringBuilder(valueOf.length() + 37 + valueOf2.length());
                sb.append("Couldn't rename file ");
                sb.append(valueOf);
                sb.append(" to backup file ");
                sb.append(valueOf2);
                C2509u.m18303h("AtomicFile", sb.toString());
            }
        }
        try {
            return new C2472a(this.f10444a);
        } catch (FileNotFoundException e) {
            File parentFile = this.f10444a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                String valueOf3 = String.valueOf(this.f10444a);
                StringBuilder sb2 = new StringBuilder(valueOf3.length() + 16);
                sb2.append("Couldn't create ");
                sb2.append(valueOf3);
                throw new IOException(sb2.toString(), e);
            }
            try {
                return new C2472a(this.f10444a);
            } catch (FileNotFoundException e2) {
                String valueOf4 = String.valueOf(this.f10444a);
                StringBuilder sb3 = new StringBuilder(valueOf4.length() + 16);
                sb3.append("Couldn't create ");
                sb3.append(valueOf4);
                throw new IOException(sb3.toString(), e2);
            }
        }
    }
}
