package org.aspectj.p539a.p540a.p542b;

import com.tomatolive.library.utils.ConstantUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import org.aspectj.lang.reflect.AbstractC20334c;
import org.aspectj.lang.reflect.AbstractC20347p;
import org.aspectj.lang.reflect.C20335d;

/* renamed from: org.aspectj.a.a.b.j */
/* loaded from: classes.dex */
public class C20254j extends C20253i implements AbstractC20347p {

    /* renamed from: b */
    private String f62540b;

    /* renamed from: c */
    private AbstractC20334c<?> f62541c;

    /* renamed from: d */
    private Type f62542d;

    public C20254j(AbstractC20334c<?> cVar, String str, int i, String str2, AbstractC20334c<?> cVar2, Type type) {
        super(cVar, str, i);
        this.f62540b = str2;
        this.f62541c = cVar2;
        this.f62542d = type;
    }

    public C20254j(AbstractC20334c<?> cVar, AbstractC20334c<?> cVar2, Field field) {
        super(cVar, cVar2, field.getModifiers());
        this.f62540b = field.getName();
        this.f62541c = C20335d.m6950a(field.getType());
        Type genericType = field.getGenericType();
        if (genericType instanceof Class) {
            this.f62542d = C20335d.m6950a((Class) genericType);
        } else {
            this.f62542d = genericType;
        }
    }

    @Override // org.aspectj.lang.reflect.AbstractC20347p
    /* renamed from: a */
    public String mo6920a() {
        return this.f62540b;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20347p
    /* renamed from: b */
    public AbstractC20334c<?> mo6919b() {
        return this.f62541c;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20347p
    /* renamed from: c */
    public Type mo6918c() {
        return this.f62542d;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Modifier.toString(mo6921f()));
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuffer.append(mo6919b().toString());
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuffer.append(this.f62536a);
        stringBuffer.append(".");
        stringBuffer.append(mo6920a());
        return stringBuffer.toString();
    }
}
