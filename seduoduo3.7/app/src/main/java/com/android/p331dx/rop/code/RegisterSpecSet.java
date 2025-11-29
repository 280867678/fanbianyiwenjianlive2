package com.android.p331dx.rop.code;

import com.android.p331dx.util.MutabilityControl;

/* renamed from: com.android.dx.rop.code.RegisterSpecSet */
/* loaded from: classes.dex */
public final class RegisterSpecSet extends MutabilityControl {

    /* renamed from: b */
    public static final RegisterSpecSet f10541b = new RegisterSpecSet(0);

    /* renamed from: c */
    public final RegisterSpec[] f10542c;

    /* renamed from: d */
    public int f10543d;

    public RegisterSpecSet(int i) {
        super(i != 0);
        this.f10542c = new RegisterSpec[i];
        this.f10543d = 0;
    }

    /* renamed from: a */
    public RegisterSpec m33928a(RegisterSpec registerSpec) {
        int length = this.f10542c.length;
        for (int i = 0; i < length; i++) {
            RegisterSpec registerSpec2 = this.f10542c[i];
            if (registerSpec2 != null && registerSpec.m33965c(registerSpec2)) {
                return registerSpec2;
            }
        }
        return null;
    }

    /* renamed from: b */
    public RegisterSpec m33925b(RegisterSpec registerSpec) {
        return get(registerSpec.m33959j());
    }

    /* renamed from: c */
    public void m33923c(RegisterSpec registerSpec) {
        int i;
        RegisterSpec registerSpec2;
        m33272k();
        if (registerSpec != null) {
            this.f10543d = -1;
            try {
                int j = registerSpec.m33959j();
                this.f10542c[j] = registerSpec;
                if (j > 0 && (registerSpec2 = this.f10542c[j - 1]) != null && registerSpec2.m33980a() == 2) {
                    this.f10542c[i] = null;
                }
                if (registerSpec.m33980a() == 2) {
                    this.f10542c[j + 1] = null;
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new IllegalArgumentException("spec.getReg() out of range");
            }
        } else {
            throw new NullPointerException("spec == null");
        }
    }

    /* renamed from: d */
    public void m33922d(RegisterSpec registerSpec) {
        try {
            this.f10542c[registerSpec.m33959j()] = null;
            this.f10543d = -1;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new IllegalArgumentException("bogus reg");
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RegisterSpecSet)) {
            return false;
        }
        RegisterSpecSet registerSpecSet = (RegisterSpecSet) obj;
        RegisterSpec[] registerSpecArr = registerSpecSet.f10542c;
        int length = this.f10542c.length;
        if (!(length == registerSpecArr.length && size() == registerSpecSet.size())) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            RegisterSpec registerSpec = this.f10542c[i];
            RegisterSpec registerSpec2 = registerSpecArr[i];
            if (registerSpec != registerSpec2 && (registerSpec == null || !registerSpec.equals(registerSpec2))) {
                return false;
            }
        }
        return true;
    }

    public RegisterSpec get(int i) {
        try {
            return this.f10542c[i];
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new IllegalArgumentException("bogus reg");
        }
    }

    public int hashCode() {
        int length = this.f10542c.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            RegisterSpec registerSpec = this.f10542c[i2];
            i = (i * 31) + (registerSpec == null ? 0 : registerSpec.hashCode());
        }
        return i;
    }

    /* renamed from: q */
    public int m33921q() {
        return this.f10542c.length;
    }

    /* renamed from: r */
    public RegisterSpecSet m33920r() {
        int length = this.f10542c.length;
        RegisterSpecSet registerSpecSet = new RegisterSpecSet(length);
        for (int i = 0; i < length; i++) {
            RegisterSpec registerSpec = this.f10542c[i];
            if (registerSpec != null) {
                registerSpecSet.m33923c(registerSpec);
            }
        }
        registerSpecSet.f10543d = this.f10543d;
        return registerSpecSet;
    }

    public int size() {
        int i = this.f10543d;
        if (i >= 0) {
            return i;
        }
        int length = this.f10542c.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (this.f10542c[i3] != null) {
                i2++;
            }
        }
        this.f10543d = i2;
        return i2;
    }

    public String toString() {
        int length = this.f10542c.length;
        StringBuilder sb = new StringBuilder(length * 25);
        sb.append('{');
        boolean z = false;
        for (int i = 0; i < length; i++) {
            RegisterSpec registerSpec = this.f10542c[i];
            if (registerSpec != null) {
                if (z) {
                    sb.append(", ");
                } else {
                    z = true;
                }
                sb.append(registerSpec);
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: a */
    public RegisterSpec m33929a(LocalItem localItem) {
        int length = this.f10542c.length;
        for (int i = 0; i < length; i++) {
            RegisterSpec registerSpec = this.f10542c[i];
            if (registerSpec != null && localItem.equals(registerSpec.m33961h())) {
                return registerSpec;
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m33927a(RegisterSpecSet registerSpecSet) {
        int q = registerSpecSet.m33921q();
        for (int i = 0; i < q; i++) {
            RegisterSpec registerSpec = registerSpecSet.get(i);
            if (registerSpec != null) {
                m33923c(registerSpec);
            }
        }
    }

    /* renamed from: a */
    public void m33926a(RegisterSpecSet registerSpecSet, boolean z) {
        RegisterSpec a;
        m33272k();
        RegisterSpec[] registerSpecArr = registerSpecSet.f10542c;
        int length = this.f10542c.length;
        int min = Math.min(length, registerSpecArr.length);
        this.f10543d = -1;
        for (int i = 0; i < min; i++) {
            RegisterSpec registerSpec = this.f10542c[i];
            if (!(registerSpec == null || (a = registerSpec.m33973a(registerSpecArr[i], z)) == registerSpec)) {
                this.f10542c[i] = a;
            }
        }
        while (min < length) {
            this.f10542c[min] = null;
            min++;
        }
    }

    /* renamed from: c */
    public RegisterSpecSet m33924c(int i) {
        int length = this.f10542c.length;
        RegisterSpecSet registerSpecSet = new RegisterSpecSet(length + i);
        for (int i2 = 0; i2 < length; i2++) {
            RegisterSpec registerSpec = this.f10542c[i2];
            if (registerSpec != null) {
                registerSpecSet.m33923c(registerSpec.m33970b(i));
            }
        }
        registerSpecSet.f10543d = this.f10543d;
        if (m33274i()) {
            registerSpecSet.mo33273j();
        }
        return registerSpecSet;
    }
}
