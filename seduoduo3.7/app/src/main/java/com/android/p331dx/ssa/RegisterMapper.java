package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.RegisterSpecSet;

/* renamed from: com.android.dx.ssa.RegisterMapper */
/* loaded from: classes.dex */
public abstract class RegisterMapper {
    /* renamed from: a */
    public abstract int mo33451a();

    /* renamed from: a */
    public abstract RegisterSpec mo33450a(RegisterSpec registerSpec);

    /* renamed from: a */
    public final RegisterSpecList m33606a(RegisterSpecList registerSpecList) {
        int size = registerSpecList.size();
        RegisterSpecList registerSpecList2 = new RegisterSpecList(size);
        for (int i = 0; i < size; i++) {
            registerSpecList2.m33948a(i, mo33450a(registerSpecList.get(i)));
        }
        registerSpecList2.mo33273j();
        return registerSpecList2.equals(registerSpecList) ? registerSpecList : registerSpecList2;
    }

    /* renamed from: a */
    public final RegisterSpecSet m33605a(RegisterSpecSet registerSpecSet) {
        int q = registerSpecSet.m33921q();
        RegisterSpecSet registerSpecSet2 = new RegisterSpecSet(mo33451a());
        for (int i = 0; i < q; i++) {
            RegisterSpec registerSpec = registerSpecSet.get(i);
            if (registerSpec != null) {
                registerSpecSet2.m33923c(mo33450a(registerSpec));
            }
        }
        registerSpecSet2.mo33273j();
        return registerSpecSet2.equals(registerSpecSet) ? registerSpecSet : registerSpecSet2;
    }
}
