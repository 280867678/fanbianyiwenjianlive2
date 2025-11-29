package p067e.p068a.p097w;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import p067e.p068a.p073n.SdkFilterInputStream;

/* renamed from: e.a.w.j */
/* loaded from: classes.dex */
public class NamespaceRemovingInputStream extends SdkFilterInputStream {

    /* renamed from: b */
    public final byte[] f12092b = new byte[200];

    /* renamed from: c */
    public boolean f12093c = false;

    /* compiled from: NamespaceRemovingInputStream.java */
    /* renamed from: e.a.w.j$a */
    /* loaded from: classes.dex */
    public static final class C3953a {

        /* renamed from: a */
        public String f12094a;

        public C3953a(String str) {
            this.f12094a = str;
        }

        /* renamed from: a */
        public String m10472a() {
            return this.f12094a;
        }

        /* renamed from: b */
        public boolean m10470b(String str) {
            int indexOf = this.f12094a.indexOf(str);
            if (indexOf < 0) {
                return false;
            }
            this.f12094a = this.f12094a.substring(indexOf + str.length());
            return true;
        }

        /* renamed from: c */
        public boolean m10469c(String str) {
            if (!this.f12094a.startsWith(str)) {
                return false;
            }
            while (this.f12094a.startsWith(str)) {
                this.f12094a = this.f12094a.substring(str.length());
            }
            return true;
        }

        /* renamed from: a */
        public boolean m10471a(String str) {
            if (!this.f12094a.startsWith(str)) {
                return false;
            }
            this.f12094a = this.f12094a.substring(str.length());
            return true;
        }
    }

    public NamespaceRemovingInputStream(InputStream inputStream) {
        super(new BufferedInputStream(inputStream));
    }

    /* renamed from: a */
    public final int m10473a(String str) {
        C3953a aVar = new C3953a(str);
        if (!aVar.m10471a("xmlns")) {
            return -1;
        }
        aVar.m10469c(ConstantUtils.PLACEHOLDER_STR_ONE);
        if (!aVar.m10471a("=")) {
            return -1;
        }
        aVar.m10469c(ConstantUtils.PLACEHOLDER_STR_ONE);
        if (aVar.m10471a("\"") && aVar.m10470b("\"")) {
            return str.length() - aVar.m10472a().length();
        }
        return -1;
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        m10812c();
        int read = ((FilterInputStream) this).in.read();
        if (read != 120 || this.f12093c) {
            return read;
        }
        this.f12092b[0] = (byte) read;
        ((FilterInputStream) this).in.mark(this.f12092b.length);
        InputStream inputStream = ((FilterInputStream) this).in;
        byte[] bArr = this.f12092b;
        int read2 = inputStream.read(bArr, 1, bArr.length - 1);
        ((FilterInputStream) this).in.reset();
        int a = m10473a(new String(this.f12092b, 0, read2 + 1, StringUtils.f12095a));
        if (a <= 0) {
            return read;
        }
        for (int i = 0; i < a - 1; i++) {
            ((FilterInputStream) this).in.read();
        }
        int read3 = ((FilterInputStream) this).in.read();
        this.f12093c = true;
        return read3;
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        for (int i3 = 0; i3 < i2; i3++) {
            int read = read();
            if (read != -1) {
                bArr[i3 + i] = (byte) read;
            } else if (i3 == 0) {
                return -1;
            } else {
                return i3;
            }
        }
        return i2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
}
