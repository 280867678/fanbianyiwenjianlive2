package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.util.IntList;

/* renamed from: com.android.dx.ssa.BasicRegisterMapper */
/* loaded from: classes.dex */
public class BasicRegisterMapper extends RegisterMapper {

    /* renamed from: a */
    public final IntList f10930a;

    /* renamed from: b */
    public int f10931b;

    public BasicRegisterMapper(int i) {
        this.f10930a = new IntList(i);
    }

    @Override // com.android.p331dx.ssa.RegisterMapper
    /* renamed from: a */
    public int mo33451a() {
        return this.f10931b;
    }

    @Override // com.android.p331dx.ssa.RegisterMapper
    /* renamed from: a */
    public RegisterSpec mo33450a(RegisterSpec registerSpec) {
        int i;
        if (registerSpec == null) {
            return null;
        }
        try {
            i = this.f10930a.get(registerSpec.m33959j());
        } catch (IndexOutOfBoundsException unused) {
            i = -1;
        }
        if (i >= 0) {
            return registerSpec.m33967c(i);
        }
        throw new RuntimeException("no mapping specified for register");
    }

    /* renamed from: a */
    public int m33703a(int i) {
        if (i >= this.f10930a.size()) {
            return -1;
        }
        return this.f10930a.get(i);
    }

    /* renamed from: a */
    public void mo33658a(int i, int i2, int i3) {
        if (i >= this.f10930a.size()) {
            for (int size = i - this.f10930a.size(); size >= 0; size--) {
                this.f10930a.m33300c(-1);
            }
        }
        this.f10930a.m33299c(i, i2);
        int i4 = i2 + i3;
        if (this.f10931b < i4) {
            this.f10931b = i4;
        }
    }
}
