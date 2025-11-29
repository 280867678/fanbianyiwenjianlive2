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
public final class C2429g {

    /* renamed from: a */
    private final File f10410a;

    /* renamed from: b */
    private final File f10411b;

    /* renamed from: c.i.a.a.p2.g$a */
    /* loaded from: classes.dex */
    private static final class C2430a extends OutputStream {

        /* renamed from: a */
        private final FileOutputStream f10412a;

        /* renamed from: b */
        private boolean f10413b = false;

        public C2430a(File file) {
            this.f10412a = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f10413b) {
                return;
            }
            this.f10413b = true;
            flush();
            try {
                this.f10412a.getFD().sync();
            } catch (IOException e) {
                C2467u.m12055i("AtomicFile", "Failed to sync file descriptor:", e);
            }
            this.f10412a.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            this.f10412a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            this.f10412a.write(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            this.f10412a.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            this.f10412a.write(bArr, i, i2);
        }
    }

    public C2429g(File file) {
        this.f10410a = file;
        this.f10411b = new File(String.valueOf(file.getPath()).concat(".bak"));
    }

    /* renamed from: e */
    private void m11772e() {
        if (this.f10411b.exists()) {
            this.f10410a.delete();
            this.f10411b.renameTo(this.f10410a);
        }
    }

    /* renamed from: a */
    public void mo8910a() {
        this.f10410a.delete();
        this.f10411b.delete();
    }

    /* renamed from: b */
    public void mo8911b(OutputStream outputStream) {
        outputStream.close();
        this.f10411b.delete();
    }

    /* renamed from: c */
    public boolean mo8912c() {
        return this.f10410a.exists() || this.f10411b.exists();
    }

    /* renamed from: d */
    public InputStream mo8913d() {
        m11772e();
        return new FileInputStream(this.f10410a);
    }

    /* renamed from: f */
    public OutputStream mo8914f() {
        if (this.f10410a.exists()) {
            if (this.f10411b.exists()) {
                this.f10410a.delete();
            } else if (!this.f10410a.renameTo(this.f10411b)) {
                String valueOf = String.valueOf(this.f10410a);
                String valueOf2 = String.valueOf(this.f10411b);
                StringBuilder sb = new StringBuilder(valueOf.length() + 37 + valueOf2.length());
                sb.append("Couldn't rename file ");
                sb.append(valueOf);
                sb.append(" to backup file ");
                sb.append(valueOf2);
                C2467u.m12054h("AtomicFile", sb.toString());
            }
        }
        try {
            return new C2430a(this.f10410a);
        } catch (FileNotFoundException e) {
            File parentFile = this.f10410a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                String valueOf3 = String.valueOf(this.f10410a);
                StringBuilder sb2 = new StringBuilder(valueOf3.length() + 16);
                sb2.append("Couldn't create ");
                sb2.append(valueOf3);
                throw new IOException(sb2.toString(), e);
            }
            try {
                return new C2430a(this.f10410a);
            } catch (FileNotFoundException e2) {
                String valueOf4 = String.valueOf(this.f10410a);
                StringBuilder sb3 = new StringBuilder(valueOf4.length() + 16);
                sb3.append("Couldn't create ");
                sb3.append(valueOf4);
                throw new IOException(sb3.toString(), e2);
            }
        }
    }
}
