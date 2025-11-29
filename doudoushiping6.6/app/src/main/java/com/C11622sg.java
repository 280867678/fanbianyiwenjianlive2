package com;

import arm.eh;
import java.lang.Enum;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ۢۢۢۢۖۢۖۖۢۢۢۢۢۖۖۢۢۢۢۖۖۖۢۢۢۢۢۖۢۢ */
/* renamed from: com.sg */
/* loaded from: classes6.dex */
public final class C11622sg<T extends Enum<T>> extends eh<T> {

    /* renamed from: a */
    public final Map<String, T> f39717a = new HashMap();

    /* renamed from: b */
    public final Map<T, String> f39718b = new HashMap();

    public C11622sg(Class<T> cls) {
        T[] enumConstants;
        try {
            for (T t : cls.getEnumConstants()) {
                String name = t.name();
                AbstractC4679fU fUVar = (AbstractC4679fU) cls.getField(name).getAnnotation(AbstractC4679fU.class);
                if (fUVar != null) {
                    name = fUVar.value();
                    for (String str : fUVar.alternate()) {
                        this.f39717a.put(str, t);
                    }
                }
                this.f39717a.put(name, t);
                this.f39718b.put(t, name);
            }
        } catch (NoSuchFieldException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: a */
    public Object m33163a(C4682fX fXVar) {
        if (fXVar.mo43601A() != EnumC5175gF.NULL) {
            return this.f39717a.get(fXVar.mo43582y());
        }
        fXVar.mo43583x();
        return null;
    }

    /* renamed from: a */
    public void m33162a(C7606hq hqVar, Object obj) {
        Enum r3 = (Enum) obj;
        hqVar.mo43527d(r3 == null ? null : this.f39718b.get(r3));
    }
}
