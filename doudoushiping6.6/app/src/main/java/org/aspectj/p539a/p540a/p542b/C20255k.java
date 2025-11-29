package org.aspectj.p539a.p540a.p542b;

import com.tomatolive.library.utils.ConstantUtils;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import org.aspectj.lang.reflect.AbstractC20334c;
import org.aspectj.lang.reflect.AbstractC20348q;
import org.aspectj.lang.reflect.C20335d;

/* renamed from: org.aspectj.a.a.b.k */
/* loaded from: classes.dex */
public class C20255k extends C20253i implements AbstractC20348q {

    /* renamed from: b */
    private String f62543b;

    /* renamed from: c */
    private Method f62544c;

    /* renamed from: d */
    private int f62545d;

    /* renamed from: e */
    private AbstractC20334c<?>[] f62546e;

    /* renamed from: f */
    private Type[] f62547f;

    /* renamed from: g */
    private AbstractC20334c<?> f62548g;

    /* renamed from: h */
    private Type f62549h;

    /* renamed from: i */
    private AbstractC20334c<?>[] f62550i;

    public C20255k(AbstractC20334c<?> cVar, String str, int i, String str2, Method method) {
        super(cVar, str, i);
        this.f62545d = 1;
        this.f62543b = str2;
        this.f62544c = method;
    }

    public C20255k(AbstractC20334c<?> cVar, AbstractC20334c<?> cVar2, Method method, int i) {
        super(cVar, cVar2, i);
        this.f62545d = 1;
        this.f62545d = 0;
        this.f62543b = method.getName();
        this.f62544c = method;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20348q
    /* renamed from: a */
    public String mo6917a() {
        return this.f62543b;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20348q
    /* renamed from: b */
    public AbstractC20334c<?> mo6916b() {
        return C20335d.m6950a(this.f62544c.getReturnType());
    }

    @Override // org.aspectj.lang.reflect.AbstractC20348q
    /* renamed from: c */
    public Type mo6915c() {
        Type genericReturnType = this.f62544c.getGenericReturnType();
        return genericReturnType instanceof Class ? C20335d.m6950a((Class) genericReturnType) : genericReturnType;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20348q
    /* renamed from: g */
    public AbstractC20334c<?>[] mo6914g() {
        Class<?>[] parameterTypes = this.f62544c.getParameterTypes();
        int length = parameterTypes.length;
        int i = this.f62545d;
        AbstractC20334c<?>[] cVarArr = new AbstractC20334c[length - i];
        while (i < parameterTypes.length) {
            cVarArr[i - this.f62545d] = C20335d.m6950a(parameterTypes[i]);
            i++;
        }
        return cVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.aspectj.lang.reflect.AbstractC20348q
    /* renamed from: h */
    public Type[] mo6913h() {
        Type[] genericParameterTypes = this.f62544c.getGenericParameterTypes();
        int length = genericParameterTypes.length;
        int i = this.f62545d;
        AbstractC20334c[] cVarArr = new AbstractC20334c[length - i];
        while (i < genericParameterTypes.length) {
            if (genericParameterTypes[i] instanceof Class) {
                cVarArr[i - this.f62545d] = C20335d.m6950a((Class) genericParameterTypes[i]);
            } else {
                cVarArr[i - this.f62545d] = genericParameterTypes[i];
            }
            i++;
        }
        return cVarArr;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20348q
    /* renamed from: i */
    public TypeVariable<Method>[] mo6912i() {
        return this.f62544c.getTypeParameters();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20348q
    /* renamed from: j */
    public AbstractC20334c<?>[] mo6911j() {
        Class<?>[] exceptionTypes = this.f62544c.getExceptionTypes();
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
        stringBuffer.append(mo6916b().toString());
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuffer.append(this.f62536a);
        stringBuffer.append(".");
        stringBuffer.append(mo6917a());
        stringBuffer.append("(");
        AbstractC20334c<?>[] g = mo6914g();
        for (int i = 0; i < g.length - 1; i++) {
            stringBuffer.append(g[i].toString());
            stringBuffer.append(", ");
        }
        if (g.length > 0) {
            stringBuffer.append(g[g.length - 1].toString());
        }
        stringBuffer.append(")");
        return stringBuffer.toString();
    }
}
