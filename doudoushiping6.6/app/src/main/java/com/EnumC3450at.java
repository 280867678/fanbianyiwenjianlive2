package com;

/* compiled from: ۢۢۢۖۖۢۖۢۖۖۖۖۢۢۖۢۖۖۖۖۖۢۢۖۢۖۢۖۢۖ */
/* renamed from: com.at */
/* loaded from: classes6.dex */
public enum EnumC3450at {
    SingleVerify(1),
    DrainageGroup(2),
    LoginVerify(4),
    Notice(8),
    Update(16),
    Custom(32);
    

    /* renamed from: a */
    public static final EnumC3450at[] f10304a = values();
    public final int type;

    EnumC3450at(int i) {
        this.type = i;
    }

    public static EnumC3450at[] getFlags(int i) {
        EnumC3450at[] atVarArr;
        int i2 = 0;
        for (EnumC3450at atVar : f10304a) {
            if ((atVar.type & i) != 0) {
                i2++;
            }
        }
        EnumC3450at[] atVarArr2 = new EnumC3450at[i2];
        int i3 = 0;
        for (EnumC3450at atVar2 : f10304a) {
            if ((atVar2.type & i) != 0) {
                i3++;
                atVarArr2[i3] = atVar2;
            }
        }
        return atVarArr2;
    }

    public int getType() {
        return this.type;
    }

    public boolean isSet(long j) {
        return (j & ((long) this.type)) != 0;
    }
}
