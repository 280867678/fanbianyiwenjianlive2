package com;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import arm.bc;
import arm.j7;
import arm.k7;
import arm.p7;
import arm.q6;
import arm.t8;
import arm.ve;
import java.util.Map;

/* compiled from: ۖۖۢۢۢۢۖۖۢۢۢۖۢۖۖۢۖۢۢۖۖۢۢۢۖۢۢۖۖۢ */
/* renamed from: com.ot */
/* loaded from: classes6.dex */
public abstract class AbstractC11196ot<T extends ve<T>> implements Cloneable {

    /* renamed from: a */
    public int f38300a;

    /* renamed from: e */
    public Drawable f38304e;

    /* renamed from: f */
    public int f38305f;

    /* renamed from: g */
    public Drawable f38306g;

    /* renamed from: h */
    public int f38307h;

    /* renamed from: m */
    public boolean f38312m;

    /* renamed from: o */
    public Drawable f38314o;

    /* renamed from: p */
    public int f38315p;

    /* renamed from: t */
    public boolean f38319t;

    /* renamed from: u */
    public Resources.Theme f38320u;

    /* renamed from: v */
    public boolean f38321v;

    /* renamed from: w */
    public boolean f38322w;

    /* renamed from: x */
    public boolean f38323x;

    /* renamed from: z */
    public boolean f38325z;

    /* renamed from: b */
    public float f38301b = 1.0f;

    /* renamed from: c */
    public AbstractC11198ov f38302c = AbstractC11198ov.f38337c;

    /* renamed from: d */
    public EnumC8499mm f38303d = EnumC8499mm.NORMAL;

    /* renamed from: i */
    public boolean f38308i = true;

    /* renamed from: j */
    public int f38309j = -1;

    /* renamed from: k */
    public int f38310k = -1;

    /* renamed from: l */
    public AbstractC4545dz f38311l = C8001kX.f26113b;

    /* renamed from: n */
    public boolean f38313n = true;

    /* renamed from: q */
    public C7637iC f38316q = new C7637iC();

    /* renamed from: r */
    public Map<Class<?>, p7<?>> f38317r = new C8557nr();

    /* renamed from: s */
    public Class<?> f38318s = Object.class;

    /* renamed from: y */
    public boolean f38324y = true;

    /* renamed from: b */
    public static boolean m34274b(int i, int i2) {
        return (i & i2) != 0;
    }

    /* renamed from: a */
    public T m34288a() {
        if (!this.f38319t || this.f38321v) {
            this.f38321v = true;
            this.f38319t = true;
            return this;
        }
        throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
    }

    /* renamed from: a */
    public T m34286a(int i, int i2) {
        if (this.f38321v) {
            return clone().m34286a(i, i2);
        }
        this.f38310k = i;
        this.f38309j = i2;
        this.f38300a |= 512;
        m34271c();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public T m34284a(p7<Bitmap> p7Var, boolean z) {
        if (this.f38321v) {
            return clone().m34284a(p7Var, z);
        }
        C4362dB dBVar = new C4362dB(p7Var, z);
        m34277a(Bitmap.class, p7Var, z);
        m34277a(Drawable.class, dBVar, z);
        m34277a(BitmapDrawable.class, dBVar, z);
        m34277a(C4366dF.class, new C4665fG(p7Var), z);
        m34271c();
        return this;
    }

    /* renamed from: a */
    public T m34280a(ve<?> veVar) {
        if (this.f38321v) {
            return clone().m34280a(veVar);
        }
        if (m34274b(veVar.f38300a, 2)) {
            this.f38301b = veVar.f38301b;
        }
        if (m34274b(veVar.f38300a, 262144)) {
            this.f38322w = veVar.f38322w;
        }
        if (m34274b(veVar.f38300a, 1048576)) {
            this.f38325z = veVar.f38325z;
        }
        if (m34274b(veVar.f38300a, 4)) {
            this.f38302c = veVar.f38302c;
        }
        if (m34274b(veVar.f38300a, 8)) {
            this.f38303d = veVar.f38303d;
        }
        if (m34274b(veVar.f38300a, 16)) {
            this.f38304e = veVar.f38304e;
            this.f38305f = 0;
            this.f38300a &= -33;
        }
        if (m34274b(veVar.f38300a, 32)) {
            this.f38305f = veVar.f38305f;
            this.f38304e = null;
            this.f38300a &= -17;
        }
        if (m34274b(veVar.f38300a, 64)) {
            this.f38306g = veVar.f38306g;
            this.f38307h = 0;
            this.f38300a &= -129;
        }
        if (m34274b(veVar.f38300a, 128)) {
            this.f38307h = veVar.f38307h;
            this.f38306g = null;
            this.f38300a &= -65;
        }
        if (m34274b(veVar.f38300a, 256)) {
            this.f38308i = veVar.f38308i;
        }
        if (m34274b(veVar.f38300a, 512)) {
            this.f38310k = veVar.f38310k;
            this.f38309j = veVar.f38309j;
        }
        if (m34274b(veVar.f38300a, 1024)) {
            this.f38311l = veVar.f38311l;
        }
        if (m34274b(veVar.f38300a, 4096)) {
            this.f38318s = veVar.f38318s;
        }
        if (m34274b(veVar.f38300a, 8192)) {
            this.f38314o = veVar.f38314o;
            this.f38315p = 0;
            this.f38300a &= -16385;
        }
        if (m34274b(veVar.f38300a, 16384)) {
            this.f38315p = veVar.f38315p;
            this.f38314o = null;
            this.f38300a &= -8193;
        }
        if (m34274b(veVar.f38300a, 32768)) {
            this.f38320u = veVar.f38320u;
        }
        if (m34274b(veVar.f38300a, 65536)) {
            this.f38313n = veVar.f38313n;
        }
        if (m34274b(veVar.f38300a, 131072)) {
            this.f38312m = veVar.f38312m;
        }
        if (m34274b(veVar.f38300a, 2048)) {
            this.f38317r.putAll(veVar.f38317r);
            this.f38324y = veVar.f38324y;
        }
        if (m34274b(veVar.f38300a, 524288)) {
            this.f38323x = veVar.f38323x;
        }
        if (!this.f38313n) {
            this.f38317r.clear();
            int i = this.f38300a & (-2049);
            this.f38300a = i;
            this.f38312m = false;
            this.f38300a = i & (-131073);
            this.f38324y = true;
        }
        this.f38300a |= veVar.f38300a;
        this.f38316q.m44260a(veVar.f38316q);
        m34271c();
        return this;
    }

    /* renamed from: a */
    public T m34276a(boolean z) {
        if (this.f38321v) {
            return clone().m34276a(true);
        }
        this.f38308i = !z;
        this.f38300a |= 256;
        m34271c();
        return this;
    }

    /* renamed from: a */
    public final boolean m34287a(int i) {
        return m34274b(this.f38300a, i);
    }

    /* renamed from: b */
    public T m34275b() {
        return m34273b((bc) AbstractC2388aH.f4493c, (p7<Bitmap>) new C11491sR());
    }

    /* renamed from: b */
    public final T m34273b(bc bcVar, p7<Bitmap> p7Var) {
        if (this.f38321v) {
            return clone().m34273b(bcVar, p7Var);
        }
        k7 k7Var = AbstractC2388aH.f4496f;
        C11458rl.m33503a(bcVar, "Argument must not be null");
        m34282a((k7<k7>) k7Var, (k7) bcVar);
        return m34284a(p7Var, true);
    }

    /* renamed from: b */
    public T m34272b(boolean z) {
        if (this.f38321v) {
            return clone().m34272b(z);
        }
        this.f38325z = z;
        this.f38300a |= 1048576;
        m34271c();
        return this;
    }

    /* renamed from: c */
    public final T m34271c() {
        if (!this.f38319t) {
            return this;
        }
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    public T clone() {
        try {
            AbstractC11196ot otVar = (AbstractC11196ot) super.clone();
            C7637iC iCVar = new C7637iC();
            otVar.f38316q = iCVar;
            iCVar.m44260a(this.f38316q);
            C8557nr nrVar = new C8557nr();
            otVar.f38317r = nrVar;
            nrVar.putAll(this.f38317r);
            otVar.f38319t = false;
            otVar.f38321v = false;
            return otVar;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AbstractC11196ot)) {
            return false;
        }
        AbstractC11196ot otVar = (AbstractC11196ot) obj;
        return Float.compare(otVar.f38301b, this.f38301b) == 0 && this.f38305f == otVar.f38305f && C12065tH.m31481b(this.f38304e, otVar.f38304e) && this.f38307h == otVar.f38307h && C12065tH.m31481b(this.f38306g, otVar.f38306g) && this.f38315p == otVar.f38315p && C12065tH.m31481b(this.f38314o, otVar.f38314o) && this.f38308i == otVar.f38308i && this.f38309j == otVar.f38309j && this.f38310k == otVar.f38310k && this.f38312m == otVar.f38312m && this.f38313n == otVar.f38313n && this.f38322w == otVar.f38322w && this.f38323x == otVar.f38323x && this.f38302c.equals(otVar.f38302c) && this.f38303d == otVar.f38303d && this.f38316q.equals(otVar.f38316q) && this.f38317r.equals(otVar.f38317r) && this.f38318s.equals(otVar.f38318s) && C12065tH.m31481b(this.f38311l, otVar.f38311l) && C12065tH.m31481b(this.f38320u, otVar.f38320u);
    }

    public int hashCode() {
        return C12065tH.m31486a(this.f38320u, C12065tH.m31486a(this.f38311l, C12065tH.m31486a(this.f38318s, C12065tH.m31486a(this.f38317r, C12065tH.m31486a(this.f38316q, C12065tH.m31486a(this.f38303d, C12065tH.m31486a(this.f38302c, (((((((((((((C12065tH.m31486a(this.f38314o, (C12065tH.m31486a(this.f38306g, (C12065tH.m31486a(this.f38304e, (C12065tH.m31491a(this.f38301b) * 31) + this.f38305f) * 31) + this.f38307h) * 31) + this.f38315p) * 31) + (this.f38308i ? 1 : 0)) * 31) + this.f38309j) * 31) + this.f38310k) * 31) + (this.f38312m ? 1 : 0)) * 31) + (this.f38313n ? 1 : 0)) * 31) + (this.f38322w ? 1 : 0)) * 31) + (this.f38323x ? 1 : 0))))))));
    }

    /* renamed from: a */
    public T m34278a(Class<?> cls) {
        if (this.f38321v) {
            return clone().m34278a(cls);
        }
        C11458rl.m33503a(cls, "Argument must not be null");
        this.f38318s = cls;
        this.f38300a |= 4096;
        m34271c();
        return this;
    }

    /* renamed from: a */
    public T m34279a(t8 t8Var) {
        if (this.f38321v) {
            return clone().m34279a(t8Var);
        }
        C11458rl.m33503a(t8Var, "Argument must not be null");
        this.f38302c = t8Var;
        this.f38300a |= 4;
        m34271c();
        return this;
    }

    /* renamed from: a */
    public final T m34285a(bc bcVar, p7<Bitmap> p7Var) {
        if (this.f38321v) {
            return clone().m34285a(bcVar, p7Var);
        }
        k7 k7Var = AbstractC2388aH.f4496f;
        C11458rl.m33503a(bcVar, "Argument must not be null");
        m34282a((k7<k7>) k7Var, (k7) bcVar);
        return m34284a(p7Var, false);
    }

    /* renamed from: a */
    public T m34281a(q6 q6Var) {
        if (this.f38321v) {
            return clone().m34281a(q6Var);
        }
        C11458rl.m33503a(q6Var, "Argument must not be null");
        this.f38303d = q6Var;
        this.f38300a |= 8;
        m34271c();
        return this;
    }

    /* renamed from: a */
    public <Y> T m34282a(k7<Y> k7Var, Y y) {
        if (this.f38321v) {
            return clone().m34282a(k7Var, y);
        }
        C11458rl.m33503a(k7Var, "Argument must not be null");
        C11458rl.m33503a(y, "Argument must not be null");
        this.f38316q.f25467b.put(k7Var, y);
        m34271c();
        return this;
    }

    /* renamed from: a */
    public T m34283a(j7 j7Var) {
        if (this.f38321v) {
            return clone().m34283a(j7Var);
        }
        C11458rl.m33503a(j7Var, "Argument must not be null");
        this.f38311l = j7Var;
        this.f38300a |= 1024;
        m34271c();
        return this;
    }

    /* renamed from: a */
    public <Y> T m34277a(Class<Y> cls, p7<Y> p7Var, boolean z) {
        if (this.f38321v) {
            return clone().m34277a(cls, p7Var, z);
        }
        C11458rl.m33503a(cls, "Argument must not be null");
        C11458rl.m33503a(p7Var, "Argument must not be null");
        this.f38317r.put(cls, p7Var);
        int i = this.f38300a | 2048;
        this.f38300a = i;
        this.f38313n = true;
        int i2 = i | 65536;
        this.f38300a = i2;
        this.f38324y = false;
        if (z) {
            this.f38300a = i2 | 131072;
            this.f38312m = true;
        }
        m34271c();
        return this;
    }
}
