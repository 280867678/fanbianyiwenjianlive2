package com.android.p331dx.rop.code;

import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeList;
import com.android.p331dx.util.FixedSizeList;
import java.util.BitSet;

/* renamed from: com.android.dx.rop.code.RegisterSpecList */
/* loaded from: classes.dex */
public final class RegisterSpecList extends FixedSizeList implements TypeList {

    /* renamed from: c */
    public static final RegisterSpecList f10535c = new RegisterSpecList(0);

    /* renamed from: com.android.dx.rop.code.RegisterSpecList$Expander */
    /* loaded from: classes.dex */
    private static class Expander {

        /* renamed from: a */
        public final BitSet f10536a;

        /* renamed from: b */
        public final RegisterSpecList f10537b;

        /* renamed from: c */
        public int f10538c;

        /* renamed from: d */
        public final RegisterSpecList f10539d;

        /* renamed from: e */
        public boolean f10540e;

        public Expander(RegisterSpecList registerSpecList, BitSet bitSet, int i, boolean z) {
            this.f10537b = registerSpecList;
            this.f10536a = bitSet;
            this.f10538c = i;
            this.f10539d = new RegisterSpecList(registerSpecList.size());
            this.f10540e = z;
        }

        /* renamed from: a */
        public final void m33933a(int i) {
            m33932a(i, (RegisterSpec) this.f10537b.m33318c(i));
        }

        /* renamed from: a */
        public final void m33932a(int i, RegisterSpec registerSpec) {
            BitSet bitSet = this.f10536a;
            boolean z = true;
            if (bitSet != null && bitSet.get(i)) {
                z = false;
            }
            if (z) {
                registerSpec = registerSpec.m33967c(this.f10538c);
                if (!this.f10540e) {
                    this.f10538c += registerSpec.m33980a();
                }
            }
            this.f10540e = false;
            this.f10539d.m33322a(i, (Object) registerSpec);
        }

        /* renamed from: a */
        public final RegisterSpecList m33934a() {
            if (this.f10537b.m33274i()) {
                this.f10539d.mo33273j();
            }
            return this.f10539d;
        }
    }

    public RegisterSpecList(int i) {
        super(i);
    }

    /* renamed from: b */
    public RegisterSpecList m33940b(RegisterSpec registerSpec) {
        int size = size();
        RegisterSpecList registerSpecList = new RegisterSpecList(size + 1);
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            registerSpecList.m33322a(i2, m33318c(i));
            i = i2;
        }
        registerSpecList.m33322a(0, (Object) registerSpec);
        if (m33274i()) {
            registerSpecList.mo33273j();
        }
        return registerSpecList;
    }

    /* renamed from: f */
    public int m33939f(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (get(i2).m33959j() == i) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: g */
    public RegisterSpecList m33938g(int i) {
        int size = size();
        if (size == 0) {
            return this;
        }
        RegisterSpecList registerSpecList = new RegisterSpecList(size);
        for (int i2 = 0; i2 < size; i2++) {
            RegisterSpec registerSpec = (RegisterSpec) m33318c(i2);
            if (registerSpec != null) {
                registerSpecList.m33322a(i2, (Object) registerSpec.m33970b(i));
            }
        }
        if (m33274i()) {
            registerSpecList.mo33273j();
        }
        return registerSpecList;
    }

    public RegisterSpec get(int i) {
        return (RegisterSpec) m33318c(i);
    }

    @Override // com.android.p331dx.rop.type.TypeList
    public Type getType(int i) {
        return get(i).getType().getType();
    }

    /* renamed from: r */
    public int m33937r() {
        int size = size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += getType(i2).m33723h();
        }
        return i;
    }

    /* renamed from: s */
    public RegisterSpecList m33936s() {
        int size = size() - 1;
        if (size == 0) {
            return f10535c;
        }
        RegisterSpecList registerSpecList = new RegisterSpecList(size);
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            registerSpecList.m33322a(i, m33318c(i2));
            i = i2;
        }
        if (m33274i()) {
            registerSpecList.mo33273j();
        }
        return registerSpecList;
    }

    /* renamed from: t */
    public RegisterSpecList m33935t() {
        int size = size() - 1;
        if (size == 0) {
            return f10535c;
        }
        RegisterSpecList registerSpecList = new RegisterSpecList(size);
        for (int i = 0; i < size; i++) {
            registerSpecList.m33322a(i, m33318c(i));
        }
        if (m33274i()) {
            registerSpecList.mo33273j();
        }
        return registerSpecList;
    }

    /* renamed from: a */
    public static RegisterSpecList m33946a(RegisterSpec registerSpec) {
        RegisterSpecList registerSpecList = new RegisterSpecList(1);
        registerSpecList.m33948a(0, registerSpec);
        return registerSpecList;
    }

    /* renamed from: a */
    public static RegisterSpecList m33945a(RegisterSpec registerSpec, RegisterSpec registerSpec2) {
        RegisterSpecList registerSpecList = new RegisterSpecList(2);
        registerSpecList.m33948a(0, registerSpec);
        registerSpecList.m33948a(1, registerSpec2);
        return registerSpecList;
    }

    /* renamed from: a */
    public static RegisterSpecList m33944a(RegisterSpec registerSpec, RegisterSpec registerSpec2, RegisterSpec registerSpec3) {
        RegisterSpecList registerSpecList = new RegisterSpecList(3);
        registerSpecList.m33948a(0, registerSpec);
        registerSpecList.m33948a(1, registerSpec2);
        registerSpecList.m33948a(2, registerSpec3);
        return registerSpecList;
    }

    @Override // com.android.p331dx.rop.type.TypeList
    /* renamed from: a */
    public TypeList mo33705a(Type type) {
        throw new UnsupportedOperationException("unsupported");
    }

    /* renamed from: a */
    public void m33948a(int i, RegisterSpec registerSpec) {
        m33322a(i, (Object) registerSpec);
    }

    /* renamed from: a */
    public RegisterSpecList m33941a(BitSet bitSet) {
        int size = size() - bitSet.cardinality();
        if (size == 0) {
            return f10535c;
        }
        RegisterSpecList registerSpecList = new RegisterSpecList(size);
        int i = 0;
        for (int i2 = 0; i2 < size(); i2++) {
            if (!bitSet.get(i2)) {
                registerSpecList.m33322a(i, m33318c(i2));
                i++;
            }
        }
        if (m33274i()) {
            registerSpecList.mo33273j();
        }
        return registerSpecList;
    }

    /* renamed from: a */
    public RegisterSpecList m33947a(int i, boolean z, BitSet bitSet) {
        int size = size();
        if (size == 0) {
            return this;
        }
        Expander expander = new Expander(bitSet, i, z);
        for (int i2 = 0; i2 < size; i2++) {
            expander.m33933a(i2);
        }
        return expander.m33934a();
    }
}
