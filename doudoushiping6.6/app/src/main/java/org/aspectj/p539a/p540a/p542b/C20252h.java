package org.aspectj.p539a.p540a.p542b;

import com.tomatolive.library.utils.ConstantUtils;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import org.aspectj.lang.reflect.AbstractC20334c;
import org.aspectj.lang.reflect.AbstractC20345n;
import org.aspectj.lang.reflect.C20335d;

/* renamed from: org.aspectj.a.a.b.h */
/* loaded from: classes.dex */
public class C20252h extends C20253i implements AbstractC20345n {

    /* renamed from: b */
    private Method f62535b;

    public C20252h(AbstractC20334c<?> cVar, String str, int i, Method method) {
        super(cVar, str, i);
        this.f62535b = method;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20345n
    /* renamed from: a */
    public AbstractC20334c<?>[] mo6926a() {
        Class<?>[] parameterTypes = this.f62535b.getParameterTypes();
        AbstractC20334c<?>[] cVarArr = new AbstractC20334c[parameterTypes.length - 1];
        for (int i = 1; i < parameterTypes.length; i++) {
            cVarArr[i - 1] = C20335d.m6950a(parameterTypes[i]);
        }
        return cVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.aspectj.lang.reflect.AbstractC20345n
    /* renamed from: b */
    public Type[] mo6925b() {
        Type[] genericParameterTypes = this.f62535b.getGenericParameterTypes();
        AbstractC20334c[] cVarArr = new AbstractC20334c[genericParameterTypes.length - 1];
        for (int i = 1; i < genericParameterTypes.length; i++) {
            if (genericParameterTypes[i] instanceof Class) {
                cVarArr[i - 1] = C20335d.m6950a((Class) genericParameterTypes[i]);
            } else {
                cVarArr[i - 1] = genericParameterTypes[i];
            }
        }
        return cVarArr;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20345n
    /* renamed from: c */
    public AbstractC20334c<?>[] mo6924c() {
        Class<?>[] exceptionTypes = this.f62535b.getExceptionTypes();
        AbstractC20334c<?>[] cVarArr = new AbstractC20334c[exceptionTypes.length];
        for (int i = 0; i < exceptionTypes.length; i++) {
            cVarArr[i] = C20335d.m6950a(exceptionTypes[i]);
        }
        return cVarArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Modifier.toString(mo6921f()));
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuffer.append(this.f62536a);
        stringBuffer.append(".new");
        stringBuffer.append("(");
        AbstractC20334c<?>[] a = mo6926a();
        for (int i = 0; i < a.length - 1; i++) {
            stringBuffer.append(a[i].toString());
            stringBuffer.append(", ");
        }
        if (a.length > 0) {
            stringBuffer.append(a[a.length - 1].toString());
        }
        stringBuffer.append(")");
        return stringBuffer.toString();
    }
}
