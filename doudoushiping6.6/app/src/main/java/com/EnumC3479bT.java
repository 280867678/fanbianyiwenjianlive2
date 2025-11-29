package com;

import arm.ch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* compiled from: ۢۖۢۢۖۖۖۖۢۖۢۢۖۢۢۖۖۖۢۢۢۢۢۖۢۖۢۢۖۖ */
/* renamed from: com.bT */
/* loaded from: classes6.dex */
public abstract class EnumC3479bT extends Enum<ch> {
    public static final EnumC3479bT DEFAULT = new C3480bU("DEFAULT", 0);
    public static final EnumC3479bT STRING;

    /* renamed from: a */
    public static final /* synthetic */ EnumC3479bT[] f10383a;

    static {
        EnumC3479bT bVVar = new EnumC3479bT("STRING", 1) { // from class: com.bV
            @Override // com.EnumC3479bT
            public AbstractC8512mz serialize(Long l) {
                return new C11496sW(String.valueOf(l));
            }
        };
        STRING = bVVar;
        f10383a = new EnumC3479bT[]{DEFAULT, bVVar};
    }

    public /* synthetic */ EnumC3479bT(String str, int i, C3480bU bUVar) {
    }

    public static EnumC3479bT valueOf(String str) {
        return (EnumC3479bT) Enum.valueOf(EnumC3479bT.class, str);
    }

    public static EnumC3479bT[] values() {
        return (EnumC3479bT[]) f10383a.clone();
    }

    public abstract AbstractC8512mz serialize(Long l);
}
