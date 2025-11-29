package org.aspectj.p543b.p546b;

import com.xiaomi.mipush.sdk.C16737c;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Hashtable;
import java.util.StringTokenizer;
import org.aspectj.lang.AbstractC20324c;
import org.aspectj.lang.AbstractC20328e;
import org.aspectj.lang.reflect.AbstractC20332ac;
import org.aspectj.lang.reflect.AbstractC20333b;
import org.aspectj.lang.reflect.AbstractC20336e;
import org.aspectj.lang.reflect.AbstractC20338g;
import org.aspectj.lang.reflect.AbstractC20343l;
import org.aspectj.lang.reflect.AbstractC20344m;
import org.aspectj.lang.reflect.AbstractC20349r;
import org.aspectj.lang.reflect.AbstractC20351t;
import org.aspectj.lang.reflect.AbstractC20357z;
import org.aspectj.p543b.p546b.C20292h;

/* renamed from: org.aspectj.b.b.e */
/* loaded from: classes.dex */
public final class C20289e {

    /* renamed from: f */
    static Class f62597f;

    /* renamed from: a */
    Class f62599a;

    /* renamed from: b */
    ClassLoader f62600b;

    /* renamed from: c */
    String f62601c;

    /* renamed from: d */
    int f62602d = 0;

    /* renamed from: e */
    static Hashtable f62596e = new Hashtable();

    /* renamed from: g */
    private static Object[] f62598g = new Object[0];

    static {
        f62596e.put("void", Void.TYPE);
        f62596e.put("boolean", Boolean.TYPE);
        f62596e.put("byte", Byte.TYPE);
        f62596e.put("char", Character.TYPE);
        f62596e.put("short", Short.TYPE);
        f62596e.put("int", Integer.TYPE);
        f62596e.put("long", Long.TYPE);
        f62596e.put("float", Float.TYPE);
        f62596e.put("double", Double.TYPE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Class m7177a(String str, ClassLoader classLoader) {
        if (str.equals("*")) {
            return null;
        }
        Class cls = (Class) f62596e.get(str);
        if (cls != null) {
            return cls;
        }
        try {
            if (classLoader == null) {
                return Class.forName(str);
            }
            return Class.forName(str, false, classLoader);
        } catch (ClassNotFoundException unused) {
            Class cls2 = f62597f;
            if (cls2 != null) {
                return cls2;
            }
            Class i = m7147i("java.lang.ClassNotFoundException");
            f62597f = i;
            return i;
        }
    }

    /* renamed from: i */
    static Class m7147i(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public C20289e(String str, Class cls) {
        this.f62601c = str;
        this.f62599a = cls;
        this.f62600b = cls.getClassLoader();
    }

    /* renamed from: a */
    public AbstractC20324c.AbstractC20326b m7170a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i) {
        AbstractC20351t a = m7172a(str2, str3, str4, str5, str6, str7, str8);
        int i2 = this.f62602d;
        this.f62602d = i2 + 1;
        return new C20292h.C20294b(i2, str, a, m7185a(i, -1));
    }

    /* renamed from: a */
    public AbstractC20324c.AbstractC20326b m7171a(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i) {
        AbstractC20351t a = m7172a(str2, str3, str4, str5, str6, "", str7);
        int i2 = this.f62602d;
        this.f62602d = i2 + 1;
        return new C20292h.C20294b(i2, str, a, m7185a(i, -1));
    }

    /* renamed from: a */
    public AbstractC20324c.AbstractC20326b m7167a(String str, AbstractC20328e eVar, AbstractC20357z zVar) {
        int i = this.f62602d;
        this.f62602d = i + 1;
        return new C20292h.C20294b(i, str, eVar, zVar);
    }

    /* renamed from: a */
    public AbstractC20324c.AbstractC20326b m7168a(String str, AbstractC20328e eVar, int i, int i2) {
        int i3 = this.f62602d;
        this.f62602d = i3 + 1;
        return new C20292h.C20294b(i3, str, eVar, m7185a(i, i2));
    }

    /* renamed from: a */
    public AbstractC20324c.AbstractC20326b m7169a(String str, AbstractC20328e eVar, int i) {
        int i2 = this.f62602d;
        this.f62602d = i2 + 1;
        return new C20292h.C20294b(i2, str, eVar, m7185a(i, -1));
    }

    /* renamed from: b */
    public AbstractC20324c.AbstractC20325a m7154b(String str, AbstractC20328e eVar, AbstractC20357z zVar) {
        int i = this.f62602d;
        this.f62602d = i + 1;
        return new C20292h.C20293a(i, str, eVar, zVar);
    }

    /* renamed from: b */
    public AbstractC20324c.AbstractC20325a m7155b(String str, AbstractC20328e eVar, int i, int i2) {
        int i3 = this.f62602d;
        this.f62602d = i3 + 1;
        return new C20292h.C20293a(i3, str, eVar, m7185a(i, i2));
    }

    /* renamed from: b */
    public AbstractC20324c.AbstractC20325a m7156b(String str, AbstractC20328e eVar, int i) {
        int i2 = this.f62602d;
        this.f62602d = i2 + 1;
        return new C20292h.C20293a(i2, str, eVar, m7185a(i, -1));
    }

    /* renamed from: a */
    public static AbstractC20324c.AbstractC20326b m7166a(Member member) {
        String str;
        AbstractC20328e eVar;
        if (member instanceof Method) {
            Method method = (Method) member;
            C20297k kVar = new C20297k(method.getModifiers(), method.getName(), method.getDeclaringClass(), method.getParameterTypes(), new String[method.getParameterTypes().length], method.getExceptionTypes(), method.getReturnType());
            str = AbstractC20324c.f62663a;
            eVar = kVar;
        } else if (member instanceof Constructor) {
            Constructor constructor = (Constructor) member;
            eVar = new C20288d(constructor.getModifiers(), constructor.getDeclaringClass(), constructor.getParameterTypes(), new String[constructor.getParameterTypes().length], constructor.getExceptionTypes());
            str = AbstractC20324c.f62665c;
        } else {
            throw new IllegalArgumentException("member must be either a method or constructor");
        }
        return new C20292h.C20293a(-1, str, eVar, null);
    }

    /* renamed from: a */
    public static AbstractC20324c m7165a(AbstractC20324c.AbstractC20326b bVar, Object obj, Object obj2) {
        return new C20292h(bVar, obj, obj2, f62598g);
    }

    /* renamed from: a */
    public static AbstractC20324c m7164a(AbstractC20324c.AbstractC20326b bVar, Object obj, Object obj2, Object obj3) {
        return new C20292h(bVar, obj, obj2, new Object[]{obj3});
    }

    /* renamed from: a */
    public static AbstractC20324c m7163a(AbstractC20324c.AbstractC20326b bVar, Object obj, Object obj2, Object obj3, Object obj4) {
        return new C20292h(bVar, obj, obj2, new Object[]{obj3, obj4});
    }

    /* renamed from: a */
    public static AbstractC20324c m7162a(AbstractC20324c.AbstractC20326b bVar, Object obj, Object obj2, Object[] objArr) {
        return new C20292h(bVar, obj, obj2, objArr);
    }

    /* renamed from: a */
    public AbstractC20351t m7178a(String str) {
        C20297k kVar = new C20297k(str);
        kVar.m7141a(this.f62600b);
        return kVar;
    }

    /* renamed from: a */
    public AbstractC20351t m7172a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        int parseInt = Integer.parseInt(str, 16);
        Class a = m7177a(str3, this.f62600b);
        StringTokenizer stringTokenizer = new StringTokenizer(str4, C16737c.f52579I);
        int countTokens = stringTokenizer.countTokens();
        Class[] clsArr = new Class[countTokens];
        for (int i = 0; i < countTokens; i++) {
            clsArr[i] = m7177a(stringTokenizer.nextToken(), this.f62600b);
        }
        StringTokenizer stringTokenizer2 = new StringTokenizer(str5, C16737c.f52579I);
        int countTokens2 = stringTokenizer2.countTokens();
        String[] strArr = new String[countTokens2];
        for (int i2 = 0; i2 < countTokens2; i2++) {
            strArr[i2] = stringTokenizer2.nextToken();
        }
        StringTokenizer stringTokenizer3 = new StringTokenizer(str6, C16737c.f52579I);
        int countTokens3 = stringTokenizer3.countTokens();
        Class[] clsArr2 = new Class[countTokens3];
        for (int i3 = 0; i3 < countTokens3; i3++) {
            clsArr2[i3] = m7177a(stringTokenizer3.nextToken(), this.f62600b);
        }
        return new C20297k(parseInt, str2, a, clsArr, strArr, clsArr2, m7177a(str7, this.f62600b));
    }

    /* renamed from: a */
    public AbstractC20351t m7181a(int i, String str, Class cls, Class[] clsArr, String[] strArr, Class[] clsArr2, Class cls2) {
        C20297k kVar = new C20297k(i, str, cls, clsArr, strArr, clsArr2, cls2);
        kVar.m7141a(this.f62600b);
        return kVar;
    }

    /* renamed from: b */
    public AbstractC20338g m7158b(String str) {
        C20288d dVar = new C20288d(str);
        dVar.m7141a(this.f62600b);
        return dVar;
    }

    /* renamed from: a */
    public AbstractC20338g m7173a(String str, String str2, String str3, String str4, String str5) {
        int parseInt = Integer.parseInt(str, 16);
        Class a = m7177a(str2, this.f62600b);
        StringTokenizer stringTokenizer = new StringTokenizer(str3, C16737c.f52579I);
        int countTokens = stringTokenizer.countTokens();
        Class[] clsArr = new Class[countTokens];
        for (int i = 0; i < countTokens; i++) {
            clsArr[i] = m7177a(stringTokenizer.nextToken(), this.f62600b);
        }
        StringTokenizer stringTokenizer2 = new StringTokenizer(str4, C16737c.f52579I);
        int countTokens2 = stringTokenizer2.countTokens();
        String[] strArr = new String[countTokens2];
        for (int i2 = 0; i2 < countTokens2; i2++) {
            strArr[i2] = stringTokenizer2.nextToken();
        }
        StringTokenizer stringTokenizer3 = new StringTokenizer(str5, C16737c.f52579I);
        int countTokens3 = stringTokenizer3.countTokens();
        Class[] clsArr2 = new Class[countTokens3];
        for (int i3 = 0; i3 < countTokens3; i3++) {
            clsArr2[i3] = m7177a(stringTokenizer3.nextToken(), this.f62600b);
        }
        C20288d dVar = new C20288d(parseInt, a, clsArr, strArr, clsArr2);
        dVar.m7141a(this.f62600b);
        return dVar;
    }

    /* renamed from: a */
    public AbstractC20338g m7183a(int i, Class cls, Class[] clsArr, String[] strArr, Class[] clsArr2) {
        C20288d dVar = new C20288d(i, cls, clsArr, strArr, clsArr2);
        dVar.m7141a(this.f62600b);
        return dVar;
    }

    /* renamed from: c */
    public AbstractC20343l m7153c(String str) {
        C20290f fVar = new C20290f(str);
        fVar.m7141a(this.f62600b);
        return fVar;
    }

    /* renamed from: a */
    public AbstractC20343l m7174a(String str, String str2, String str3, String str4) {
        C20290f fVar = new C20290f(Integer.parseInt(str, 16), str2, m7177a(str3, this.f62600b), m7177a(str4, this.f62600b));
        fVar.m7141a(this.f62600b);
        return fVar;
    }

    /* renamed from: a */
    public AbstractC20343l m7182a(int i, String str, Class cls, Class cls2) {
        C20290f fVar = new C20290f(i, str, cls, cls2);
        fVar.m7141a(this.f62600b);
        return fVar;
    }

    /* renamed from: d */
    public AbstractC20333b m7152d(String str) {
        C20285a aVar = new C20285a(str);
        aVar.m7141a(this.f62600b);
        return aVar;
    }

    /* renamed from: b */
    public AbstractC20333b m7157b(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        int parseInt = Integer.parseInt(str, 16);
        Class a = m7177a(str3, this.f62600b);
        StringTokenizer stringTokenizer = new StringTokenizer(str4, C16737c.f52579I);
        int countTokens = stringTokenizer.countTokens();
        Class[] clsArr = new Class[countTokens];
        for (int i = 0; i < countTokens; i++) {
            clsArr[i] = m7177a(stringTokenizer.nextToken(), this.f62600b);
        }
        StringTokenizer stringTokenizer2 = new StringTokenizer(str5, C16737c.f52579I);
        int countTokens2 = stringTokenizer2.countTokens();
        String[] strArr = new String[countTokens2];
        for (int i2 = 0; i2 < countTokens2; i2++) {
            strArr[i2] = stringTokenizer2.nextToken();
        }
        StringTokenizer stringTokenizer3 = new StringTokenizer(str6, C16737c.f52579I);
        int countTokens3 = stringTokenizer3.countTokens();
        Class[] clsArr2 = new Class[countTokens3];
        for (int i3 = 0; i3 < countTokens3; i3++) {
            clsArr2[i3] = m7177a(stringTokenizer3.nextToken(), this.f62600b);
        }
        C20285a aVar = new C20285a(parseInt, str2, a, clsArr, strArr, clsArr2, m7177a(str7, this.f62600b));
        aVar.m7141a(this.f62600b);
        return aVar;
    }

    /* renamed from: b */
    public AbstractC20333b m7160b(int i, String str, Class cls, Class[] clsArr, String[] strArr, Class[] clsArr2, Class cls2) {
        C20285a aVar = new C20285a(i, str, cls, clsArr, strArr, clsArr2, cls2);
        aVar.m7141a(this.f62600b);
        return aVar;
    }

    /* renamed from: e */
    public AbstractC20344m m7151e(String str) {
        C20291g gVar = new C20291g(str);
        gVar.m7141a(this.f62600b);
        return gVar;
    }

    /* renamed from: a */
    public AbstractC20344m m7176a(String str, String str2) {
        C20291g gVar = new C20291g(Integer.parseInt(str, 16), m7177a(str2, this.f62600b));
        gVar.m7141a(this.f62600b);
        return gVar;
    }

    /* renamed from: a */
    public AbstractC20344m m7184a(int i, Class cls) {
        C20291g gVar = new C20291g(i, cls);
        gVar.m7141a(this.f62600b);
        return gVar;
    }

    /* renamed from: f */
    public AbstractC20336e m7150f(String str) {
        C20286b bVar = new C20286b(str);
        bVar.m7141a(this.f62600b);
        return bVar;
    }

    /* renamed from: a */
    public AbstractC20336e m7175a(String str, String str2, String str3) {
        C20286b bVar = new C20286b(m7177a(str, this.f62600b), m7177a(new StringTokenizer(str2, C16737c.f52579I).nextToken(), this.f62600b), new StringTokenizer(str3, C16737c.f52579I).nextToken());
        bVar.m7141a(this.f62600b);
        return bVar;
    }

    /* renamed from: a */
    public AbstractC20336e m7179a(Class cls, Class cls2, String str) {
        C20286b bVar = new C20286b(cls, cls2, str);
        bVar.m7141a(this.f62600b);
        return bVar;
    }

    /* renamed from: g */
    public AbstractC20349r m7149g(String str) {
        C20295i iVar = new C20295i(str);
        iVar.m7141a(this.f62600b);
        return iVar;
    }

    /* renamed from: a */
    public AbstractC20349r m7186a() {
        C20295i iVar = new C20295i(m7177a("Ljava/lang/Object;", this.f62600b));
        iVar.m7141a(this.f62600b);
        return iVar;
    }

    /* renamed from: a */
    public AbstractC20349r m7180a(Class cls) {
        C20295i iVar = new C20295i(cls);
        iVar.m7141a(this.f62600b);
        return iVar;
    }

    /* renamed from: h */
    public AbstractC20332ac m7148h(String str) {
        C20303o oVar = new C20303o(str);
        oVar.m7141a(this.f62600b);
        return oVar;
    }

    /* renamed from: b */
    public AbstractC20332ac m7161b() {
        C20303o oVar = new C20303o(m7177a("Ljava/lang/Object;", this.f62600b));
        oVar.m7141a(this.f62600b);
        return oVar;
    }

    /* renamed from: b */
    public AbstractC20332ac m7159b(Class cls) {
        C20303o oVar = new C20303o(cls);
        oVar.m7141a(this.f62600b);
        return oVar;
    }

    /* renamed from: a */
    public AbstractC20357z m7185a(int i, int i2) {
        return new C20301m(this.f62599a, this.f62601c, i);
    }
}
