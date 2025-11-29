package org.aspectj.p539a.p540a.p542b;

import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.lang.reflect.Method;
import java.util.StringTokenizer;
import org.aspectj.lang.reflect.AbstractC20334c;
import org.aspectj.lang.reflect.AbstractC20353v;
import org.aspectj.lang.reflect.AbstractC20355x;
import org.aspectj.lang.reflect.C20335d;

/* renamed from: org.aspectj.a.a.b.o */
/* loaded from: classes.dex */
public class C20260o implements AbstractC20353v {

    /* renamed from: a */
    private final String f62555a;

    /* renamed from: b */
    private final AbstractC20355x f62556b;

    /* renamed from: c */
    private final Method f62557c;

    /* renamed from: d */
    private final AbstractC20334c f62558d;

    /* renamed from: e */
    private String[] f62559e;

    /* JADX INFO: Access modifiers changed from: protected */
    public C20260o(String str, String str2, Method method, AbstractC20334c cVar, String str3) {
        this.f62559e = new String[0];
        this.f62555a = str;
        this.f62556b = new C20259n(str2);
        this.f62557c = method;
        this.f62558d = cVar;
        this.f62559e = m7252a(str3);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20353v
    /* renamed from: a */
    public AbstractC20355x mo6907a() {
        return this.f62556b;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20353v
    /* renamed from: b */
    public String mo6906b() {
        return this.f62555a;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20353v
    /* renamed from: c */
    public int mo6905c() {
        return this.f62557c.getModifiers();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20353v
    /* renamed from: d */
    public AbstractC20334c<?>[] mo6904d() {
        Class<?>[] parameterTypes = this.f62557c.getParameterTypes();
        AbstractC20334c<?>[] cVarArr = new AbstractC20334c[parameterTypes.length];
        for (int i = 0; i < cVarArr.length; i++) {
            cVarArr[i] = C20335d.m6950a(parameterTypes[i]);
        }
        return cVarArr;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20353v
    /* renamed from: e */
    public AbstractC20334c mo6903e() {
        return this.f62558d;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20353v
    /* renamed from: f */
    public String[] mo6902f() {
        return this.f62559e;
    }

    /* renamed from: a */
    private String[] m7252a(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, C16737c.f52602r);
        String[] strArr = new String[stringTokenizer.countTokens()];
        for (int i = 0; i < strArr.length; i++) {
            strArr[i] = stringTokenizer.nextToken().trim();
        }
        return strArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(mo6906b());
        stringBuffer.append("(");
        AbstractC20334c<?>[] d = mo6904d();
        int i = 0;
        while (i < d.length) {
            stringBuffer.append(d[i].mo6995a());
            String[] strArr = this.f62559e;
            if (!(strArr == null || strArr[i] == null)) {
                stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                stringBuffer.append(this.f62559e[i]);
            }
            i++;
            if (i < d.length) {
                stringBuffer.append(C16737c.f52602r);
            }
        }
        stringBuffer.append(") : ");
        stringBuffer.append(mo6907a().mo6900a());
        return stringBuffer.toString();
    }
}
