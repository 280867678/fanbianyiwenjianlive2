package p468j.p469a.p470a.p472i;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import org.greenrobot.greendao.database.AbstractC8188a;
import p468j.p469a.p470a.AbstractC7981a;
import p468j.p469a.p470a.C7984d;
import p468j.p469a.p470a.C7987g;
import p468j.p469a.p470a.p471h.AbstractC7988a;
import p468j.p469a.p470a.p471h.C7989b;
import p468j.p469a.p470a.p471h.C7990c;
import p468j.p469a.p470a.p471h.EnumC7991d;

/* renamed from: j.a.a.i.a */
/* loaded from: classes2.dex */
public final class C7992a implements Cloneable {

    /* renamed from: a */
    public final AbstractC8188a f31223a;

    /* renamed from: b */
    public final String f31224b;

    /* renamed from: c */
    public final C7987g[] f31225c;

    /* renamed from: d */
    public final String[] f31226d;

    /* renamed from: e */
    public final String[] f31227e;

    /* renamed from: f */
    public final String[] f31228f;

    /* renamed from: g */
    public final C7987g f31229g;

    /* renamed from: h */
    public final boolean f31230h;

    /* renamed from: i */
    public final C7997e f31231i;

    /* renamed from: j */
    private AbstractC7988a<?, ?> f31232j;

    public C7992a(C7992a c7992a) {
        this.f31223a = c7992a.f31223a;
        this.f31224b = c7992a.f31224b;
        this.f31225c = c7992a.f31225c;
        this.f31226d = c7992a.f31226d;
        this.f31227e = c7992a.f31227e;
        this.f31228f = c7992a.f31228f;
        this.f31229g = c7992a.f31229g;
        this.f31231i = c7992a.f31231i;
        this.f31230h = c7992a.f31230h;
    }

    public C7992a(AbstractC8188a abstractC8188a, Class<? extends AbstractC7981a<?, ?>> cls) {
        this.f31223a = abstractC8188a;
        try {
            C7987g c7987g = null;
            this.f31224b = (String) cls.getField("TABLENAME").get(null);
            C7987g[] m454d = m454d(cls);
            this.f31225c = m454d;
            this.f31226d = new String[m454d.length];
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            boolean z = false;
            C7987g c7987g2 = null;
            for (int i = 0; i < m454d.length; i++) {
                C7987g c7987g3 = m454d[i];
                String str = c7987g3.f31218e;
                this.f31226d[i] = str;
                if (c7987g3.f31217d) {
                    arrayList.add(str);
                    c7987g2 = c7987g3;
                } else {
                    arrayList2.add(str);
                }
            }
            this.f31228f = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            this.f31227e = strArr;
            c7987g = strArr.length == 1 ? c7987g2 : c7987g;
            this.f31229g = c7987g;
            this.f31231i = new C7997e(abstractC8188a, this.f31224b, this.f31226d, strArr);
            if (c7987g != null) {
                Class<?> cls2 = c7987g.f31215b;
                if (cls2.equals(Long.TYPE) || cls2.equals(Long.class) || cls2.equals(Integer.TYPE) || cls2.equals(Integer.class) || cls2.equals(Short.TYPE) || cls2.equals(Short.class) || cls2.equals(Byte.TYPE) || cls2.equals(Byte.class)) {
                    z = true;
                }
            }
            this.f31230h = z;
        } catch (Exception e) {
            throw new C7984d("Could not init DAOConfig", e);
        }
    }

    /* renamed from: d */
    private static C7987g[] m454d(Class<? extends AbstractC7981a<?, ?>> cls) {
        Field[] declaredFields = Class.forName(cls.getName() + "$Properties").getDeclaredFields();
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 9) == 9) {
                Object obj = field.get(null);
                if (obj instanceof C7987g) {
                    arrayList.add((C7987g) obj);
                }
            }
        }
        C7987g[] c7987gArr = new C7987g[arrayList.size()];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C7987g c7987g = (C7987g) it.next();
            int i = c7987g.f31214a;
            if (c7987gArr[i] != null) {
                throw new C7984d("Duplicate property ordinals");
            }
            c7987gArr[i] = c7987g;
        }
        return c7987gArr;
    }

    /* renamed from: a */
    public C7992a clone() {
        return new C7992a(this);
    }

    /* renamed from: b */
    public AbstractC7988a<?, ?> m456b() {
        return this.f31232j;
    }

    /* renamed from: c */
    public void m455c(EnumC7991d enumC7991d) {
        AbstractC7988a<?, ?> c7989b;
        if (enumC7991d == EnumC7991d.None) {
            c7989b = null;
        } else if (enumC7991d != EnumC7991d.Session) {
            throw new IllegalArgumentException("Unsupported type: " + enumC7991d);
        } else {
            c7989b = this.f31230h ? new C7989b<>() : new C7990c<>();
        }
        this.f31232j = c7989b;
    }
}
