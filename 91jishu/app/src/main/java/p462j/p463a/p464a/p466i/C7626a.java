package p462j.p463a.p464a.p466i;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import org.greenrobot.greendao.database.AbstractC7812a;
import p462j.p463a.p464a.AbstractC7615a;
import p462j.p463a.p464a.C7618d;
import p462j.p463a.p464a.C7621g;
import p462j.p463a.p464a.p465h.AbstractC7622a;
import p462j.p463a.p464a.p465h.C7623b;
import p462j.p463a.p464a.p465h.C7624c;
import p462j.p463a.p464a.p465h.EnumC7625d;

/* renamed from: j.a.a.i.a */
/* loaded from: classes2.dex */
public final class C7626a implements Cloneable {

    /* renamed from: a */
    public final AbstractC7812a f30351a;

    /* renamed from: b */
    public final String f30352b;

    /* renamed from: c */
    public final C7621g[] f30353c;

    /* renamed from: d */
    public final String[] f30354d;

    /* renamed from: e */
    public final String[] f30355e;

    /* renamed from: f */
    public final String[] f30356f;

    /* renamed from: g */
    public final C7621g f30357g;

    /* renamed from: h */
    public final boolean f30358h;

    /* renamed from: i */
    public final C7631e f30359i;

    /* renamed from: j */
    private AbstractC7622a<?, ?> f30360j;

    public C7626a(C7626a c7626a) {
        this.f30351a = c7626a.f30351a;
        this.f30352b = c7626a.f30352b;
        this.f30353c = c7626a.f30353c;
        this.f30354d = c7626a.f30354d;
        this.f30355e = c7626a.f30355e;
        this.f30356f = c7626a.f30356f;
        this.f30357g = c7626a.f30357g;
        this.f30359i = c7626a.f30359i;
        this.f30358h = c7626a.f30358h;
    }

    public C7626a(AbstractC7812a abstractC7812a, Class<? extends AbstractC7615a<?, ?>> cls) {
        this.f30351a = abstractC7812a;
        try {
            C7621g c7621g = null;
            this.f30352b = (String) cls.getField("TABLENAME").get(null);
            C7621g[] m422d = m422d(cls);
            this.f30353c = m422d;
            this.f30354d = new String[m422d.length];
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            boolean z = false;
            C7621g c7621g2 = null;
            for (int i = 0; i < m422d.length; i++) {
                C7621g c7621g3 = m422d[i];
                String str = c7621g3.f30346e;
                this.f30354d[i] = str;
                if (c7621g3.f30345d) {
                    arrayList.add(str);
                    c7621g2 = c7621g3;
                } else {
                    arrayList2.add(str);
                }
            }
            this.f30356f = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            this.f30355e = strArr;
            c7621g = strArr.length == 1 ? c7621g2 : c7621g;
            this.f30357g = c7621g;
            this.f30359i = new C7631e(abstractC7812a, this.f30352b, this.f30354d, strArr);
            if (c7621g != null) {
                Class<?> cls2 = c7621g.f30343b;
                if (cls2.equals(Long.TYPE) || cls2.equals(Long.class) || cls2.equals(Integer.TYPE) || cls2.equals(Integer.class) || cls2.equals(Short.TYPE) || cls2.equals(Short.class) || cls2.equals(Byte.TYPE) || cls2.equals(Byte.class)) {
                    z = true;
                }
            }
            this.f30358h = z;
        } catch (Exception e) {
            throw new C7618d("Could not init DAOConfig", e);
        }
    }

    /* renamed from: d */
    private static C7621g[] m422d(Class<? extends AbstractC7615a<?, ?>> cls) {
        Field[] declaredFields = Class.forName(cls.getName() + "$Properties").getDeclaredFields();
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 9) == 9) {
                Object obj = field.get(null);
                if (obj instanceof C7621g) {
                    arrayList.add((C7621g) obj);
                }
            }
        }
        C7621g[] c7621gArr = new C7621g[arrayList.size()];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C7621g c7621g = (C7621g) it.next();
            int i = c7621g.f30342a;
            if (c7621gArr[i] != null) {
                throw new C7618d("Duplicate property ordinals");
            }
            c7621gArr[i] = c7621g;
        }
        return c7621gArr;
    }

    /* renamed from: a */
    public C7626a clone() {
        return new C7626a(this);
    }

    /* renamed from: b */
    public AbstractC7622a<?, ?> m424b() {
        return this.f30360j;
    }

    /* renamed from: c */
    public void m423c(EnumC7625d enumC7625d) {
        AbstractC7622a<?, ?> c7623b;
        if (enumC7625d == EnumC7625d.None) {
            c7623b = null;
        } else if (enumC7625d != EnumC7625d.Session) {
            throw new IllegalArgumentException("Unsupported type: " + enumC7625d);
        } else {
            c7623b = this.f30358h ? new C7623b<>() : new C7624c<>();
        }
        this.f30360j = c7623b;
    }
}
