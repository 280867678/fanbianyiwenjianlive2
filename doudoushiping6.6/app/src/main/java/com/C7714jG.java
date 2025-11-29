package com;

import arm.eh;
import arm.gh;
import arm.gj;
import arm.og;
import arm.qh;

/* compiled from: ۢۢۖۖۢۢۖۖۖۖۢۖۢۢۢۢۢۢۢۖۢۖۖۖۖۖۢۖۖۢ */
/* renamed from: com.jG */
/* loaded from: classes6.dex */
public final class C7714jG implements AbstractC2409ac {

    /* renamed from: a */
    public final C8087mD f25658a;

    public C7714jG(C8087mD mDVar) {
        this.f25658a = mDVar;
    }

    @Override // com.AbstractC2409ac
    /* renamed from: a */
    public <T> eh<T> mo31479a(og ogVar, gj<T> gjVar) {
        AbstractC5136fj fjVar = (AbstractC5136fj) gjVar.f15153a.getAnnotation(AbstractC5136fj.class);
        if (fjVar == null) {
            return null;
        }
        return (eh<T>) m44017a(this.f25658a, ogVar, gjVar, fjVar);
    }

    /* renamed from: a */
    public eh<?> m44017a(qh qhVar, og ogVar, gj<?> gjVar, gh ghVar) {
        eh<?> ehVar;
        Object a = qhVar.m43469a(new C5138fl(ghVar.value())).m57201a();
        if (a instanceof AbstractC2405aY) {
            ehVar = (AbstractC2405aY) a;
        } else if (a instanceof AbstractC2409ac) {
            ehVar = ((AbstractC2409ac) a).mo31479a(ogVar, gjVar);
        } else {
            boolean z = a instanceof AbstractC2407aa;
            if (z || (a instanceof AbstractC8539nZ)) {
                AbstractC8539nZ nZVar = null;
                AbstractC2407aa aaVar = z ? (AbstractC2407aa) a : null;
                if (a instanceof AbstractC8539nZ) {
                    nZVar = (AbstractC8539nZ) a;
                }
                ehVar = new C11377qJ<>(aaVar, nZVar, ogVar, gjVar, null);
            } else {
                StringBuilder a2 = C7565hQ.m44562a("Invalid attempt to bind an instance of ");
                a2.append(a.getClass().getName());
                a2.append(" as a @JsonAdapter for ");
                a2.append(gjVar.toString());
                a2.append(". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
                throw new IllegalArgumentException(a2.toString());
            }
        }
        return (ehVar == null || !ghVar.nullSafe()) ? ehVar : new C3957cX(ehVar);
    }
}
