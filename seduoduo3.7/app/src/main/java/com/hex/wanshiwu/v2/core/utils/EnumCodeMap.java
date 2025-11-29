package com.hex.wanshiwu.v2.core.utils;

import android.util.SparseArray;
import androidx.annotation.NonNull;

import java.lang.Enum;

/* renamed from: com.hex.wanshiwu.v2.core.utils.EnumCodeMap */
/* loaded from: classes2.dex */
public class EnumCodeMap<T extends Enum<T> & EnumCode> {
    @NonNull

    /* renamed from: a */
    public final SparseArray<T> f29199a;

    public EnumCodeMap(@NonNull Class<T> cls) {
        this.f29199a = m14512a(cls);
    }

    /* JADX WARN: Incorrect return type in method signature: (I)TT; */
    @NonNull
    /* renamed from: a */
    public Enum m14513a(int i) {
        Enum r0 = (Enum) this.f29199a.get(i);
        if (r0 != null) {
            return r0;
        }
        throw new IllegalArgumentException("code=" + i);
    }

    @NonNull
    /* renamed from: a */
    public final SparseArray<T> m14512a(@NonNull Class<T> cls) {
        Enum[] enumArr;
        SparseArray<T> sparseArray = new SparseArray<>();
        for (Enum r3 : (Enum[]) cls.getEnumConstants()) {
            sparseArray.put(((EnumCode) r3).mo10776c(), r3);
        }
        return sparseArray;
    }

    /* renamed from: a */
    public int m14514a() {
        return this.f29199a.size();
    }
}
