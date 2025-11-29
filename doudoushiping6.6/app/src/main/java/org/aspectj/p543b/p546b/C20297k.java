package org.aspectj.p543b.p546b;

import com.tomatolive.library.utils.ConstantUtils;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;
import org.aspectj.lang.reflect.AbstractC20351t;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.aspectj.b.b.k */
/* loaded from: classes.dex */
public class C20297k extends AbstractC20287c implements AbstractC20351t {

    /* renamed from: a */
    Class f62616a;

    /* renamed from: o */
    private Method f62617o;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20297k(int i, String str, Class cls, Class[] clsArr, String[] strArr, Class[] clsArr2, Class cls2) {
        super(i, str, cls, clsArr, strArr, clsArr2);
        this.f62616a = cls2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20297k(String str) {
        super(str);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20351t
    /* renamed from: g */
    public Class mo6910g() {
        if (this.f62616a == null) {
            this.f62616a = m7133c(6);
        }
        return this.f62616a;
    }

    @Override // org.aspectj.p543b.p546b.AbstractC20298l
    /* renamed from: a */
    protected String mo7114a(C20302n nVar) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(nVar.m7123a(mo7033d()));
        if (nVar.f62638b) {
            stringBuffer.append(nVar.m7122a(mo6910g()));
        }
        if (nVar.f62638b) {
            stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        stringBuffer.append(nVar.m7121a(mo7032e(), mo7031f()));
        stringBuffer.append(".");
        stringBuffer.append(mo7034c());
        nVar.m7116b(stringBuffer, mo6947i());
        nVar.m7115c(stringBuffer, mo6945k());
        return stringBuffer.toString();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20351t
    /* renamed from: h */
    public Method mo6909h() {
        if (this.f62617o == null) {
            Class e = mo7032e();
            try {
                this.f62617o = e.getDeclaredMethod(mo7034c(), mo6947i());
            } catch (NoSuchMethodException unused) {
                HashSet hashSet = new HashSet();
                hashSet.add(e);
                this.f62617o = m7144a(e, mo7034c(), mo6947i(), hashSet);
            }
        }
        return this.f62617o;
    }

    /* renamed from: a */
    private Method m7144a(Class cls, String str, Class[] clsArr, Set set) {
        if (cls == null) {
            return null;
        }
        if (!set.contains(cls)) {
            set.add(cls);
            try {
                return cls.getDeclaredMethod(str, clsArr);
            } catch (NoSuchMethodException unused) {
            }
        }
        Method a = m7144a(cls.getSuperclass(), str, clsArr, set);
        if (a != null) {
            return a;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        if (interfaces != null) {
            for (Class<?> cls2 : interfaces) {
                Method a2 = m7144a(cls2, str, clsArr, set);
                if (a2 != null) {
                    return a2;
                }
            }
        }
        return null;
    }
}
