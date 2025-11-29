package com.android.p331dx.rop.code;

import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.rop.type.Type;

/* renamed from: com.android.dx.rop.code.DexTranslationAdvice */
/* loaded from: classes.dex */
public final class DexTranslationAdvice implements TranslationAdvice {

    /* renamed from: a */
    public static final DexTranslationAdvice f10485a = new DexTranslationAdvice();

    /* renamed from: b */
    public static final DexTranslationAdvice f10486b = new DexTranslationAdvice(true);

    /* renamed from: c */
    public final boolean f10487c;

    public DexTranslationAdvice() {
        this.f10487c = false;
    }

    @Override // com.android.p331dx.rop.code.TranslationAdvice
    /* renamed from: a */
    public int mo33846a() {
        return 16;
    }

    @Override // com.android.p331dx.rop.code.TranslationAdvice
    /* renamed from: a */
    public boolean mo33845a(Rop rop, RegisterSpec registerSpec, RegisterSpec registerSpec2) {
        if (registerSpec.getType() != Type.f10903g) {
            return false;
        }
        if (registerSpec2.m33958k() instanceof CstInteger) {
            CstInteger cstInteger = (CstInteger) registerSpec2.m33958k();
            switch (rop.m33916d()) {
                case 14:
                case 16:
                case 17:
                case 18:
                case 20:
                case 21:
                case 22:
                    return cstInteger.m33803i();
                case 15:
                    return CstInteger.m33817a(-cstInteger.m33816r()).m33803i();
                case 19:
                default:
                    return false;
                case 23:
                case 24:
                case 25:
                    return cstInteger.m33802j();
            }
        } else if (!(registerSpec.m33958k() instanceof CstInteger) || rop.m33916d() != 15) {
            return false;
        } else {
            return ((CstInteger) registerSpec.m33958k()).m33803i();
        }
    }

    public DexTranslationAdvice(boolean z) {
        this.f10487c = z;
    }

    @Override // com.android.p331dx.rop.code.TranslationAdvice
    /* renamed from: a */
    public boolean mo33844a(Rop rop, RegisterSpecList registerSpecList) {
        return !this.f10487c && rop.m33913g() && m34028a(registerSpecList) >= 6;
    }

    /* renamed from: a */
    public final int m34028a(RegisterSpecList registerSpecList) {
        int size = registerSpecList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += registerSpecList.get(i2).m33980a();
        }
        return i;
    }
}
