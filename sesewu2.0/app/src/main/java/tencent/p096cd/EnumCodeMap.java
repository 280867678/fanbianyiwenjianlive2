package tencent.p096cd;

import android.util.SparseArray;
import java.lang.Enum;
import tencent.p096cd.EnumCode;
import tencent.p583s1.outline;

/* renamed from: tencent.cd.b */
/* loaded from: classes.dex */
public class EnumCodeMap<T extends Enum<T> & EnumCode> {

    /* renamed from: a */
    public final SparseArray<T> f6799a;

    public EnumCodeMap(Class<T> cls) {
        Enum[] enumArr;
        SparseArray<T> sparseArray = new SparseArray<>();
        for (Enum r3 : (Enum[]) cls.getEnumConstants()) {
            sparseArray.put(((EnumCode) r3).mo4490a(), r3);
        }
        this.f6799a = sparseArray;
    }

    /* JADX WARN: Incorrect return type in method signature: (I)TT; */
    /* renamed from: a */
    public Enum m9377a(int i) {
        Enum r0 = (Enum) this.f6799a.get(i);
        if (r0 != null) {
            return r0;
        }
        throw new IllegalArgumentException(outline.m3595w("code=", i));
    }
}
