package com.android.p331dx.rop.code;

/* renamed from: com.android.dx.rop.code.ConservativeTranslationAdvice */
/* loaded from: classes.dex */
public final class ConservativeTranslationAdvice implements TranslationAdvice {

    /* renamed from: a */
    public static final ConservativeTranslationAdvice f10483a = new ConservativeTranslationAdvice();

    @Override // com.android.p331dx.rop.code.TranslationAdvice
    /* renamed from: a */
    public int mo33846a() {
        return Integer.MAX_VALUE;
    }

    @Override // com.android.p331dx.rop.code.TranslationAdvice
    /* renamed from: a */
    public boolean mo33845a(Rop rop, RegisterSpec registerSpec, RegisterSpec registerSpec2) {
        return false;
    }

    @Override // com.android.p331dx.rop.code.TranslationAdvice
    /* renamed from: a */
    public boolean mo33844a(Rop rop, RegisterSpecList registerSpecList) {
        return false;
    }
}
