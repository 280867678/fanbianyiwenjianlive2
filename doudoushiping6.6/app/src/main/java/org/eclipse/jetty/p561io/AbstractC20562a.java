package org.eclipse.jetty.p561io;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.C20599j;
import org.eclipse.jetty.util.C20976v;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.io.a */
/* loaded from: classes.dex */
public abstract class AbstractC20562a implements AbstractC20592e {

    /* renamed from: a */
    protected static final String f63825a = "IMMUTABLE";

    /* renamed from: b */
    protected static final String f63826b = "READONLY";

    /* renamed from: c */
    protected static final String f63827c = "READWRITE";

    /* renamed from: d */
    protected static final String f63828d = "VOLATILE";

    /* renamed from: o */
    static final /* synthetic */ boolean f63829o = !AbstractC20562a.class.desiredAssertionStatus();

    /* renamed from: u */
    private static final AbstractC20904e f63830u = C20902d.m3444a(AbstractC20562a.class);

    /* renamed from: v */
    private static final boolean f63831v = Boolean.getBoolean("org.eclipse.jetty.io.AbstractBuffer.boundsChecking");

    /* renamed from: e */
    protected int f63832e;

    /* renamed from: f */
    protected boolean f63833f;

    /* renamed from: g */
    protected int f63834g;

    /* renamed from: h */
    protected int f63835h;

    /* renamed from: i */
    protected int f63836i;

    /* renamed from: j */
    protected int f63837j;

    /* renamed from: k */
    protected int f63838k;

    /* renamed from: l */
    protected int f63839l;

    /* renamed from: m */
    protected String f63840m;

    /* renamed from: n */
    protected C20613t f63841n;

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: f */
    public AbstractC20592e mo5356f() {
        return this;
    }

    public AbstractC20562a(int i, boolean z) {
        if (i != 0 || !z) {
            mo5448e(-1);
            this.f63832e = i;
            this.f63833f = z;
            return;
        }
        throw new IllegalArgumentException("IMMUTABLE && VOLATILE");
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public byte[] mo5463a() {
        byte[] bArr = new byte[mo5441o()];
        byte[] A = mo5365A();
        if (A != null) {
            System.arraycopy(A, mo5444j(), bArr, 0, bArr.length);
        } else {
            mo5358b(mo5444j(), bArr, 0, mo5441o());
        }
        return bArr;
    }

    /* renamed from: a */
    public C20599j m5591a(int i) {
        AbstractC20592e f = mo5356f();
        if ((this instanceof AbstractC20592e.AbstractC20593a) || (f instanceof AbstractC20592e.AbstractC20593a)) {
            return new C20599j.C20600a(mo5463a(), 0, mo5441o(), i);
        }
        return new C20599j(mo5463a(), 0, mo5441o(), i);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: b */
    public AbstractC20592e mo5457b() {
        return !mo5351n() ? this : m5591a(this.f63832e);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: c */
    public AbstractC20592e mo5453c() {
        return mo5442l() ? this : m5591a(0);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: d */
    public AbstractC20592e mo5451d() {
        return mo5352m() ? this : new C20613t(this, mo5439q(), mo5444j(), mo5437s(), 1);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: e */
    public AbstractC20592e mo5449e() {
        if (!mo5442l()) {
            return this;
        }
        AbstractC20592e f = mo5356f();
        if (f.mo5352m()) {
            return m5591a(2);
        }
        return new C20613t(f, mo5439q(), mo5444j(), mo5437s(), this.f63832e);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: g */
    public void mo5355g() {
        mo5448e(-1);
        mo5450d(0);
        mo5447f(0);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: h */
    public void mo5354h() {
        if (!mo5352m()) {
            int q = mo5439q() >= 0 ? mo5439q() : mo5444j();
            if (q > 0) {
                byte[] A = mo5365A();
                int s = mo5437s() - q;
                if (s > 0) {
                    if (A != null) {
                        System.arraycopy(mo5365A(), q, mo5365A(), 0, s);
                    } else {
                        mo5361a(0, mo5362a(q, s));
                    }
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
        throw new IllegalStateException(f63826b);
    }

    public boolean equals(Object obj) {
        int i;
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof AbstractC20592e)) {
            return false;
        }
        AbstractC20592e eVar = (AbstractC20592e) obj;
        if ((this instanceof AbstractC20592e.AbstractC20593a) || (eVar instanceof AbstractC20592e.AbstractC20593a)) {
            return mo5405a(eVar);
        }
        if (eVar.mo5441o() != mo5441o()) {
            return false;
        }
        int i2 = this.f63836i;
        if (i2 != 0 && (obj instanceof AbstractC20562a) && (i = ((AbstractC20562a) obj).f63836i) != 0 && i2 != i) {
            return false;
        }
        int j = mo5444j();
        int s = eVar.mo5437s();
        int s2 = mo5437s();
        while (true) {
            int i3 = s2 - 1;
            if (s2 <= j) {
                return true;
            }
            s--;
            if (mo5353i(i3) != eVar.mo5353i(s)) {
                return false;
            }
            s2 = i3;
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public boolean mo5405a(AbstractC20592e eVar) {
        int i;
        if (eVar == this) {
            return true;
        }
        if (eVar.mo5441o() != mo5441o()) {
            return false;
        }
        int i2 = this.f63836i;
        if (i2 != 0 && (eVar instanceof AbstractC20562a) && (i = ((AbstractC20562a) eVar).f63836i) != 0 && i2 != i) {
            return false;
        }
        int j = mo5444j();
        int s = eVar.mo5437s();
        byte[] A = mo5365A();
        byte[] A2 = eVar.mo5365A();
        if (A != null && A2 != null) {
            int s2 = mo5437s();
            while (true) {
                int i3 = s2 - 1;
                if (s2 <= j) {
                    break;
                }
                byte b = A[i3];
                s--;
                byte b2 = A2[s];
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
                s2 = i3;
            }
        } else {
            int s3 = mo5437s();
            while (true) {
                int i4 = s3 - 1;
                if (s3 <= j) {
                    break;
                }
                byte i5 = mo5353i(i4);
                s--;
                byte i6 = eVar.mo5353i(s);
                if (i5 != i6) {
                    if (97 <= i5 && i5 <= 122) {
                        i5 = (byte) ((i5 - 97) + 65);
                    }
                    if (97 <= i6 && i6 <= 122) {
                        i6 = (byte) ((i6 - 97) + 65);
                    }
                    if (i5 != i6) {
                        return false;
                    }
                }
                s3 = i4;
            }
        }
        return true;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: i */
    public byte mo5404i() {
        int i = this.f63834g;
        this.f63834g = i + 1;
        return mo5353i(i);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public int mo5458a(byte[] bArr, int i, int i2) {
        int j = mo5444j();
        int o = mo5441o();
        if (o == 0) {
            return -1;
        }
        if (i2 > o) {
            i2 = o;
        }
        int b = mo5358b(j, bArr, i, i2);
        if (b > 0) {
            mo5450d(j + b);
        }
        return b;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: b */
    public AbstractC20592e mo5456b(int i) {
        int j = mo5444j();
        AbstractC20592e a = mo5362a(j, i);
        mo5450d(j + i);
        return a;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: j */
    public final int mo5444j() {
        return this.f63834g;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: k */
    public boolean mo5443k() {
        return this.f63835h > this.f63834g;
    }

    public int hashCode() {
        if (!(this.f63836i != 0 && this.f63837j == this.f63834g && this.f63838k == this.f63835h)) {
            int j = mo5444j();
            byte[] A = mo5365A();
            if (A != null) {
                int s = mo5437s();
                while (true) {
                    int i = s - 1;
                    if (s <= j) {
                        break;
                    }
                    byte b = A[i];
                    if (97 <= b && b <= 122) {
                        b = (byte) ((b - 97) + 65);
                    }
                    this.f63836i = (this.f63836i * 31) + b;
                    s = i;
                }
            } else {
                int s2 = mo5437s();
                while (true) {
                    int i2 = s2 - 1;
                    if (s2 <= j) {
                        break;
                    }
                    byte i3 = mo5353i(i2);
                    if (97 <= i3 && i3 <= 122) {
                        i3 = (byte) ((i3 - 97) + 65);
                    }
                    this.f63836i = (this.f63836i * 31) + i3;
                    s2 = i2;
                }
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
    /* renamed from: l */
    public boolean mo5442l() {
        return this.f63832e <= 0;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: m */
    public boolean mo5352m() {
        return this.f63832e <= 1;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: n */
    public boolean mo5351n() {
        return this.f63833f;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: o */
    public int mo5441o() {
        return this.f63835h - this.f63834g;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: p */
    public void mo5440p() {
        mo5448e(this.f63834g - 1);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: c */
    public void mo5452c(int i) {
        mo5448e(this.f63834g + i);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: q */
    public int mo5439q() {
        return this.f63839l;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: r */
    public byte mo5438r() {
        return mo5353i(this.f63834g);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public AbstractC20592e mo5362a(int i, int i2) {
        C20613t tVar = this.f63841n;
        if (tVar == null) {
            this.f63841n = new C20613t(this, -1, i, i + i2, mo5352m() ? 1 : 2);
        } else {
            tVar.m5357c(mo5356f());
            this.f63841n.mo5448e(-1);
            this.f63841n.mo5450d(0);
            this.f63841n.mo5447f(i2 + i);
            this.f63841n.mo5450d(i);
        }
        return this.f63841n;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public int mo5361a(int i, AbstractC20592e eVar) {
        int i2 = 0;
        this.f63836i = 0;
        int o = eVar.mo5441o();
        if (i + o > mo5364B()) {
            o = mo5364B() - i;
        }
        byte[] A = eVar.mo5365A();
        byte[] A2 = mo5365A();
        if (A != null && A2 != null) {
            System.arraycopy(A, eVar.mo5444j(), A2, i, o);
        } else if (A != null) {
            int j = eVar.mo5444j();
            while (i2 < o) {
                i++;
                j++;
                mo5363a(i, A[j]);
                i2++;
            }
        } else if (A2 != null) {
            int j2 = eVar.mo5444j();
            while (i2 < o) {
                i++;
                j2++;
                A2[i] = eVar.mo5353i(j2);
                i2++;
            }
        } else {
            int j3 = eVar.mo5444j();
            while (i2 < o) {
                i++;
                j3++;
                mo5363a(i, eVar.mo5353i(j3));
                i2++;
            }
        }
        return o;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public int mo5360a(int i, byte[] bArr, int i2, int i3) {
        this.f63836i = 0;
        if (i + i3 > mo5364B()) {
            i3 = mo5364B() - i;
        }
        byte[] A = mo5365A();
        if (A != null) {
            System.arraycopy(bArr, i2, A, i, i3);
        } else {
            for (int i4 = 0; i4 < i3; i4++) {
                i++;
                i2++;
                mo5363a(i, bArr[i2]);
            }
        }
        return i3;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: b */
    public int mo5455b(AbstractC20592e eVar) {
        int s = mo5437s();
        int a = mo5361a(s, eVar);
        mo5447f(s + a);
        return a;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public void mo5462a(byte b) {
        int s = mo5437s();
        mo5363a(s, b);
        mo5447f(s + 1);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: b */
    public int mo5454b(byte[] bArr, int i, int i2) {
        int s = mo5437s();
        int a = mo5360a(s, bArr, i, i2);
        mo5447f(s + a);
        return a;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public int mo5459a(byte[] bArr) {
        int s = mo5437s();
        int a = mo5360a(s, bArr, 0, bArr.length);
        mo5447f(s + a);
        return a;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: s */
    public final int mo5437s() {
        return this.f63835h;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: t */
    public void mo5436t() {
        if (mo5439q() >= 0) {
            mo5450d(mo5439q());
        }
    }

    /* renamed from: u */
    public void m5590u() {
        mo5450d(0);
        mo5448e(-1);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: d */
    public void mo5450d(int i) {
        this.f63834g = i;
        this.f63836i = 0;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: e */
    public void mo5448e(int i) {
        this.f63839l = i;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: f */
    public void mo5447f(int i) {
        this.f63835h = i;
        this.f63836i = 0;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: g */
    public int mo5446g(int i) {
        if (mo5441o() < i) {
            i = mo5441o();
        }
        mo5450d(mo5444j() + i);
        return i;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: v */
    public AbstractC20592e mo5435v() {
        return mo5362a(mo5444j(), mo5441o());
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: w */
    public AbstractC20592e mo5434w() {
        return mo5445h((mo5444j() - mo5439q()) - 1);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: h */
    public AbstractC20592e mo5445h(int i) {
        if (mo5439q() < 0) {
            return null;
        }
        AbstractC20592e a = mo5362a(mo5439q(), i);
        mo5448e(-1);
        return a;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: x */
    public int mo5403x() {
        return mo5364B() - this.f63835h;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: y */
    public String mo5433y() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append(super.hashCode());
        sb.append(C16737c.f52602r);
        sb.append(mo5356f().hashCode());
        sb.append(",m=");
        sb.append(mo5439q());
        sb.append(",g=");
        sb.append(mo5444j());
        sb.append(",p=");
        sb.append(mo5437s());
        sb.append(",c=");
        sb.append(mo5364B());
        sb.append("]={");
        if (mo5439q() >= 0) {
            for (int q = mo5439q(); q < mo5444j(); q++) {
                C20976v.m2951a(mo5353i(q), (Appendable) sb);
            }
            sb.append("}{");
        }
        int i = 0;
        int j = mo5444j();
        while (j < mo5437s()) {
            C20976v.m2951a(mo5353i(j), (Appendable) sb);
            i++;
            if (i == 50 && mo5437s() - j > 20) {
                sb.append(" ... ");
                j = mo5437s() - 20;
            }
            j++;
        }
        sb.append('}');
        return sb.toString();
    }

    public String toString() {
        if (!mo5442l()) {
            return new String(mo5463a(), 0, mo5441o());
        }
        if (this.f63840m == null) {
            this.f63840m = new String(mo5463a(), 0, mo5441o());
        }
        return this.f63840m;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public String mo5461a(String str) {
        try {
            byte[] A = mo5365A();
            if (A != null) {
                return new String(A, mo5444j(), mo5441o(), str);
            }
            return new String(mo5463a(), 0, mo5441o(), str);
        } catch (Exception e) {
            f63830u.mo3407a(e);
            return new String(mo5463a(), 0, mo5441o());
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public String mo5460a(Charset charset) {
        try {
            byte[] A = mo5365A();
            if (A != null) {
                return new String(A, mo5444j(), mo5441o(), charset);
            }
            return new String(mo5463a(), 0, mo5441o(), charset);
        } catch (Exception e) {
            f63830u.mo3407a(e);
            return new String(mo5463a(), 0, mo5441o());
        }
    }

    /* renamed from: z */
    public String m5589z() {
        return getClass() + "@" + super.hashCode();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public void mo5406a(OutputStream outputStream) throws IOException {
        byte[] A = mo5365A();
        if (A != null) {
            outputStream.write(A, mo5444j(), mo5441o());
        } else {
            int o = mo5441o();
            int i = 1024;
            if (o <= 1024) {
                i = o;
            }
            byte[] bArr = new byte[i];
            int i2 = this.f63834g;
            while (o > 0) {
                int b = mo5358b(i2, bArr, 0, o > bArr.length ? bArr.length : o);
                outputStream.write(bArr, 0, b);
                i2 += b;
                o -= b;
            }
        }
        mo5355g();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20592e
    /* renamed from: a */
    public int mo5407a(InputStream inputStream, int i) throws IOException {
        byte[] A = mo5365A();
        int x = mo5403x();
        if (x <= i) {
            i = x;
        }
        if (A != null) {
            int read = inputStream.read(A, this.f63835h, i);
            if (read > 0) {
                this.f63835h += read;
            }
            return read;
        }
        int i2 = 1024;
        if (i <= 1024) {
            i2 = i;
        }
        byte[] bArr = new byte[i2];
        while (i > 0) {
            int read2 = inputStream.read(bArr, 0, bArr.length);
            if (read2 < 0) {
                return -1;
            }
            int b = mo5454b(bArr, 0, read2);
            if (f63829o || read2 == b) {
                i -= read2;
            } else {
                throw new AssertionError();
            }
        }
        return 0;
    }
}
