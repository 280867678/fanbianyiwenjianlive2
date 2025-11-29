package org.eclipse.jetty.p561io;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.util.C20975u;

/* renamed from: org.eclipse.jetty.io.j */
/* loaded from: classes.dex */
public class C20599j extends AbstractC20562a {

    /* renamed from: u */
    static final int f63986u = Integer.getInteger("org.eclipse.jetty.io.ByteArrayBuffer.MAX_WRITE", 131072).intValue();

    /* renamed from: v */
    protected final byte[] f63987v;

    /* JADX INFO: Access modifiers changed from: protected */
    public C20599j(int i, int i2, boolean z) {
        this(new byte[i], 0, 0, i2, z);
    }

    public C20599j(byte[] bArr) {
        this(bArr, 0, bArr.length, 2);
    }

    public C20599j(byte[] bArr, int i, int i2) {
        this(bArr, i, i2, 2);
    }

    public C20599j(byte[] bArr, int i, int i2, int i3) {
        super(2, false);
        this.f63987v = bArr;
        mo5447f(i2 + i);
        mo5450d(i);
        this.f63832e = i3;
    }

    public C20599j(byte[] bArr, int i, int i2, int i3, boolean z) {
        super(2, z);
        this.f63987v = bArr;
        mo5447f(i2 + i);
        mo5450d(i);
        this.f63832e = i3;
    }

    public C20599j(int i) {
        this(new byte[i], 0, 0, 2);
        mo5447f(0);
    }

    public C20599j(String str) {
        super(2, false);
        this.f63987v = C20975u.m2954f(str);
        mo5450d(0);
        mo5447f(this.f63987v.length);
        this.f63832e = 0;
        this.f63840m = str;
    }

    public C20599j(String str, boolean z) {
        super(2, false);
        this.f63987v = C20975u.m2954f(str);
        mo5450d(0);
        mo5447f(this.f63987v.length);
        if (z) {
            this.f63832e = 0;
            this.f63840m = str;
        }
    }

    public C20599j(String str, String str2) throws UnsupportedEncodingException {
        super(2, false);
        this.f63987v = str.getBytes(str2);
        mo5450d(0);
        mo5447f(this.f63987v.length);
        this.f63832e = 0;
        this.f63840m = str;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: A */
    public byte[] mo5365A() {
        return this.f63987v;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: B */
    public int mo5364B() {
        return this.f63987v.length;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: h */
    public void mo5354h() {
        if (!mo5352m()) {
            int q = mo5439q() >= 0 ? mo5439q() : mo5444j();
            if (q > 0) {
                int s = mo5437s() - q;
                if (s > 0) {
                    byte[] bArr = this.f63987v;
                    System.arraycopy(bArr, q, bArr, 0, s);
                }
                if (mo5439q() > 0) {
                    mo5448e(mo5439q() - q);
                }
                mo5450d(mo5444j() - q);
                mo5447f(mo5437s() - q);
                return;
            }
            return;
        }
        throw new IllegalStateException("READONLY");
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof AbstractC20592e)) {
            return false;
        }
        if (obj instanceof AbstractC20592e.AbstractC20593a) {
            return mo5405a((AbstractC20592e) obj);
        }
        AbstractC20592e eVar = (AbstractC20592e) obj;
        if (eVar.mo5441o() != mo5441o()) {
            return false;
        }
        if (this.f63836i != 0 && (obj instanceof AbstractC20562a)) {
            AbstractC20562a aVar = (AbstractC20562a) obj;
            if (!(aVar.f63836i == 0 || this.f63836i == aVar.f63836i)) {
                return false;
            }
        }
        int j = mo5444j();
        int s = eVar.mo5437s();
        int s2 = mo5437s();
        while (true) {
            int i = s2 - 1;
            if (s2 <= j) {
                return true;
            }
            s--;
            if (this.f63987v[i] != eVar.mo5353i(s)) {
                return false;
            }
            s2 = i;
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public boolean mo5405a(AbstractC20592e eVar) {
        if (eVar == this) {
            return true;
        }
        if (eVar == null || eVar.mo5441o() != mo5441o()) {
            return false;
        }
        if (this.f63836i != 0 && (eVar instanceof AbstractC20562a)) {
            AbstractC20562a aVar = (AbstractC20562a) eVar;
            if (!(aVar.f63836i == 0 || this.f63836i == aVar.f63836i)) {
                return false;
            }
        }
        int j = mo5444j();
        int s = eVar.mo5437s();
        byte[] A = eVar.mo5365A();
        if (A != null) {
            int s2 = mo5437s();
            while (true) {
                int i = s2 - 1;
                if (s2 <= j) {
                    break;
                }
                byte b = this.f63987v[i];
                s--;
                byte b2 = A[s];
                if (b != b2) {
                    if (97 <= b && b <= 122) {
                        b = (byte) ((b - 97) + 65);
                    }
                    if (97 <= b2 && b2 <= 122) {
                        b2 = (byte) ((b2 - 97) + 65);
                    }
                    if (b != b2) {
                        return false;
                    }
                }
                s2 = i;
            }
        } else {
            int s3 = mo5437s();
            while (true) {
                int i2 = s3 - 1;
                if (s3 <= j) {
                    break;
                }
                byte b3 = this.f63987v[i2];
                s--;
                byte i3 = eVar.mo5353i(s);
                if (b3 != i3) {
                    if (97 <= b3 && b3 <= 122) {
                        b3 = (byte) ((b3 - 97) + 65);
                    }
                    if (97 <= i3 && i3 <= 122) {
                        i3 = (byte) ((i3 - 97) + 65);
                    }
                    if (b3 != i3) {
                        return false;
                    }
                }
                s3 = i2;
            }
        }
        return true;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: i */
    public byte mo5404i() {
        byte[] bArr = this.f63987v;
        int i = this.f63834g;
        this.f63834g = i + 1;
        return bArr[i];
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a
    public int hashCode() {
        if (!(this.f63836i != 0 && this.f63837j == this.f63834g && this.f63838k == this.f63835h)) {
            int j = mo5444j();
            int s = mo5437s();
            while (true) {
                int i = s - 1;
                if (s <= j) {
                    break;
                }
                byte b = this.f63987v[i];
                if (97 <= b && b <= 122) {
                    b = (byte) ((b - 97) + 65);
                }
                this.f63836i = (this.f63836i * 31) + b;
                s = i;
            }
            if (this.f63836i == 0) {
                this.f63836i = -1;
            }
            this.f63837j = this.f63834g;
            this.f63838k = this.f63835h;
        }
        return this.f63836i;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: i */
    public byte mo5353i(int i) {
        return this.f63987v[i];
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: b */
    public int mo5358b(int i, byte[] bArr, int i2, int i3) {
        if ((i + i3 > mo5364B() && (i3 = mo5364B() - i) == 0) || i3 < 0) {
            return -1;
        }
        System.arraycopy(this.f63987v, i, bArr, i2, i3);
        return i3;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public void mo5363a(int i, byte b) {
        this.f63987v[i] = b;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public int mo5361a(int i, AbstractC20592e eVar) {
        this.f63836i = 0;
        int o = eVar.mo5441o();
        if (i + o > mo5364B()) {
            o = mo5364B() - i;
        }
        byte[] A = eVar.mo5365A();
        if (A != null) {
            System.arraycopy(A, eVar.mo5444j(), this.f63987v, i, o);
        } else {
            int j = eVar.mo5444j();
            for (int i2 = 0; i2 < o; i2++) {
                i++;
                j++;
                this.f63987v[i] = eVar.mo5353i(j);
            }
        }
        return o;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public int mo5360a(int i, byte[] bArr, int i2, int i3) {
        this.f63836i = 0;
        if (i + i3 > mo5364B()) {
            i3 = mo5364B() - i;
        }
        System.arraycopy(bArr, i2, this.f63987v, i, i3);
        return i3;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public void mo5406a(OutputStream outputStream) throws IOException {
        int o = mo5441o();
        int i = f63986u;
        if (i <= 0 || o <= i) {
            outputStream.write(this.f63987v, mo5444j(), o);
        } else {
            int j = mo5444j();
            while (o > 0) {
                int i2 = f63986u;
                if (o <= i2) {
                    i2 = o;
                }
                outputStream.write(this.f63987v, j, i2);
                j += i2;
                o -= i2;
            }
        }
        if (!mo5442l()) {
            mo5355g();
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public int mo5407a(InputStream inputStream, int i) throws IOException {
        if (i < 0 || i > mo5403x()) {
            i = mo5403x();
        }
        int s = mo5437s();
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (i2 < i) {
            i4 = inputStream.read(this.f63987v, s, i3);
            if (i4 < 0) {
                break;
            }
            if (i4 > 0) {
                s += i4;
                i2 += i4;
                i3 -= i4;
                mo5447f(s);
            }
            if (inputStream.available() <= 0) {
                break;
            }
        }
        if (i4 >= 0 || i2 != 0) {
            return i2;
        }
        return -1;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20562a, org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: x */
    public int mo5403x() {
        return this.f63987v.length - this.f63835h;
    }

    /* renamed from: org.eclipse.jetty.io.j$a */
    /* loaded from: classes.dex */
    public static class C20600a extends C20599j implements AbstractC20592e.AbstractC20593a {
        public C20600a(String str) {
            super(str);
        }

        public C20600a(byte[] bArr, int i, int i2, int i3) {
            super(bArr, i, i2, i3);
        }

        @Override // org.eclipse.jetty.p561io.C20599j, org.eclipse.jetty.p561io.AbstractC20562a
        public boolean equals(Object obj) {
            return (obj instanceof AbstractC20592e) && mo5405a((AbstractC20592e) obj);
        }
    }
}
