package e.a.w;

import com.slzhibo.library.utils.ConstantUtils;
import e.a.n.c;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: NamespaceRemovingInputStream.java */
/* loaded from: classes.dex */
public class j extends c {

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f7850b = new byte[200];

    /* renamed from: c  reason: collision with root package name */
    public boolean f7851c = false;

    /* compiled from: NamespaceRemovingInputStream.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public String f7852a;

        public a(String str) {
            this.f7852a = str;
        }

        public String a() {
            return this.f7852a;
        }

        public boolean b(String str) {
            int indexOf = this.f7852a.indexOf(str);
            if (indexOf < 0) {
                return false;
            }
            this.f7852a = this.f7852a.substring(indexOf + str.length());
            return true;
        }

        public boolean c(String str) {
            if (!this.f7852a.startsWith(str)) {
                return false;
            }
            while (this.f7852a.startsWith(str)) {
                this.f7852a = this.f7852a.substring(str.length());
            }
            return true;
        }

        public boolean a(String str) {
            if (!this.f7852a.startsWith(str)) {
                return false;
            }
            this.f7852a = this.f7852a.substring(str.length());
            return true;
        }
    }

    public j(InputStream inputStream) {
        super(new BufferedInputStream(inputStream));
    }

    public final int a(String str) {
        a aVar = new a(str);
        if (!aVar.a("xmlns")) {
            return -1;
        }
        aVar.c(ConstantUtils.PLACEHOLDER_STR_ONE);
        if (!aVar.a("=")) {
            return -1;
        }
        aVar.c(ConstantUtils.PLACEHOLDER_STR_ONE);
        if (aVar.a("\"") && aVar.b("\"")) {
            return str.length() - aVar.a().length();
        }
        return -1;
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        c();
        int read = ((FilterInputStream) this).in.read();
        if (read != 120 || this.f7851c) {
            return read;
        }
        this.f7850b[0] = (byte) read;
        ((FilterInputStream) this).in.mark(this.f7850b.length);
        InputStream inputStream = ((FilterInputStream) this).in;
        byte[] bArr = this.f7850b;
        int read2 = inputStream.read(bArr, 1, bArr.length - 1);
        ((FilterInputStream) this).in.reset();
        int a2 = a(new String(this.f7850b, 0, read2 + 1, m.f7853a));
        if (a2 <= 0) {
            return read;
        }
        for (int i2 = 0; i2 < a2 - 1; i2++) {
            ((FilterInputStream) this).in.read();
        }
        int read3 = ((FilterInputStream) this).in.read();
        this.f7851c = true;
        return read3;
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        for (int i4 = 0; i4 < i3; i4++) {
            int read = read();
            if (read != -1) {
                bArr[i4 + i2] = (byte) read;
            } else if (i4 == 0) {
                return -1;
            } else {
                return i4;
            }
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
}
