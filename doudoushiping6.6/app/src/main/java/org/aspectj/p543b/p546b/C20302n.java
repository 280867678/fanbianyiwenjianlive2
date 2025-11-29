package org.aspectj.p543b.p546b;

import com.tomatolive.library.utils.ConstantUtils;
import java.lang.reflect.Modifier;
import kotlin.text.C19749ac;

/* renamed from: org.aspectj.b.b.n */
/* loaded from: classes.dex */
class C20302n {

    /* renamed from: j */
    static C20302n f62634j = new C20302n();

    /* renamed from: k */
    static C20302n f62635k = new C20302n();

    /* renamed from: l */
    static C20302n f62636l = new C20302n();

    /* renamed from: a */
    boolean f62637a = true;

    /* renamed from: b */
    boolean f62638b = true;

    /* renamed from: c */
    boolean f62639c = false;

    /* renamed from: d */
    boolean f62640d = false;

    /* renamed from: e */
    boolean f62641e = false;

    /* renamed from: f */
    boolean f62642f = true;

    /* renamed from: g */
    boolean f62643g = true;

    /* renamed from: h */
    boolean f62644h = true;

    /* renamed from: i */
    int f62645i;

    C20302n() {
    }

    static {
        C20302n nVar = f62634j;
        nVar.f62637a = true;
        nVar.f62638b = false;
        nVar.f62639c = false;
        nVar.f62640d = false;
        nVar.f62641e = true;
        nVar.f62642f = false;
        nVar.f62643g = false;
        nVar.f62645i = 0;
        C20302n nVar2 = f62635k;
        nVar2.f62637a = true;
        nVar2.f62638b = true;
        nVar2.f62639c = false;
        nVar2.f62640d = false;
        nVar2.f62641e = false;
        f62634j.f62645i = 1;
        C20302n nVar3 = f62636l;
        nVar3.f62637a = false;
        nVar3.f62638b = true;
        nVar3.f62639c = false;
        nVar3.f62640d = true;
        nVar3.f62641e = false;
        nVar3.f62644h = false;
        nVar3.f62645i = 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m7119a(String str) {
        int lastIndexOf = str.lastIndexOf(45);
        return lastIndexOf == -1 ? str : str.substring(lastIndexOf + 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m7123a(int i) {
        if (!this.f62640d) {
            return "";
        }
        String modifier = Modifier.toString(i);
        if (modifier.length() == 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(modifier);
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        return stringBuffer.toString();
    }

    /* renamed from: b */
    String m7117b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return lastIndexOf == -1 ? str : str.substring(lastIndexOf + 1);
    }

    /* renamed from: a */
    String m7120a(Class cls, String str, boolean z) {
        if (cls == null) {
            return "ANONYMOUS";
        }
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(m7120a(componentType, componentType.getName(), z));
            stringBuffer.append("[]");
            return stringBuffer.toString();
        } else if (z) {
            return m7117b(str).replace(C19749ac.f60352b, '.');
        } else {
            return str.replace(C19749ac.f60352b, '.');
        }
    }

    /* renamed from: a */
    public String m7122a(Class cls) {
        return m7120a(cls, cls.getName(), this.f62637a);
    }

    /* renamed from: a */
    public String m7121a(Class cls, String str) {
        return m7120a(cls, str, this.f62641e);
    }

    /* renamed from: a */
    public void m7118a(StringBuffer stringBuffer, Class[] clsArr) {
        for (int i = 0; i < clsArr.length; i++) {
            if (i > 0) {
                stringBuffer.append(", ");
            }
            stringBuffer.append(m7122a(clsArr[i]));
        }
    }

    /* renamed from: b */
    public void m7116b(StringBuffer stringBuffer, Class[] clsArr) {
        if (clsArr != null) {
            if (this.f62638b) {
                stringBuffer.append("(");
                m7118a(stringBuffer, clsArr);
                stringBuffer.append(")");
            } else if (clsArr.length == 0) {
                stringBuffer.append("()");
            } else {
                stringBuffer.append("(..)");
            }
        }
    }

    /* renamed from: c */
    public void m7115c(StringBuffer stringBuffer, Class[] clsArr) {
        if (this.f62639c && clsArr != null && clsArr.length != 0) {
            stringBuffer.append(" throws ");
            m7118a(stringBuffer, clsArr);
        }
    }
}
