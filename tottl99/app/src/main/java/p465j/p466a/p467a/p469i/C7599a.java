package p465j.p466a.p467a.p469i;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import org.greenrobot.greendao.database.AbstractC7784a;
import p465j.p466a.p467a.AbstractC7588a;
import p465j.p466a.p467a.C7591d;
import p465j.p466a.p467a.C7594g;
import p465j.p466a.p467a.p468h.AbstractC7595a;
import p465j.p466a.p467a.p468h.C7596b;
import p465j.p466a.p467a.p468h.C7597c;
import p465j.p466a.p467a.p468h.EnumC7598d;

/* renamed from: j.a.a.i.a */
/* loaded from: classes2.dex */
public final class C7599a implements Cloneable {

    /* renamed from: a */
    public final AbstractC7784a f27502a;

    /* renamed from: b */
    public final String f27503b;

    /* renamed from: c */
    public final C7594g[] f27504c;

    /* renamed from: d */
    public final String[] f27505d;

    /* renamed from: e */
    public final String[] f27506e;

    /* renamed from: f */
    public final String[] f27507f;

    /* renamed from: g */
    public final C7594g f27508g;

    /* renamed from: h */
    public final boolean f27509h;

    /* renamed from: i */
    public final C7604e f27510i;

    /* renamed from: j */
    private AbstractC7595a<?, ?> f27511j;

    public C7599a(C7599a c7599a) {
        this.f27502a = c7599a.f27502a;
        this.f27503b = c7599a.f27503b;
        this.f27504c = c7599a.f27504c;
        this.f27505d = c7599a.f27505d;
        this.f27506e = c7599a.f27506e;
        this.f27507f = c7599a.f27507f;
        this.f27508g = c7599a.f27508g;
        this.f27510i = c7599a.f27510i;
        this.f27509h = c7599a.f27509h;
    }

    public C7599a(AbstractC7784a abstractC7784a, Class<? extends AbstractC7588a<?, ?>> cls) {
        this.f27502a = abstractC7784a;
        try {
            C7594g c7594g = null;
            this.f27503b = (String) cls.getField("TABLENAME").get(null);
            C7594g[] m32349d = m32349d(cls);
            this.f27504c = m32349d;
            this.f27505d = new String[m32349d.length];
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            boolean z = false;
            C7594g c7594g2 = null;
            for (int i = 0; i < m32349d.length; i++) {
                C7594g c7594g3 = m32349d[i];
                String str = c7594g3.f27497e;
                this.f27505d[i] = str;
                if (c7594g3.f27496d) {
                    arrayList.add(str);
                    c7594g2 = c7594g3;
                } else {
                    arrayList2.add(str);
                }
            }
            this.f27507f = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            this.f27506e = strArr;
            c7594g = strArr.length == 1 ? c7594g2 : c7594g;
            this.f27508g = c7594g;
            this.f27510i = new C7604e(abstractC7784a, this.f27503b, this.f27505d, strArr);
            if (c7594g != null) {
                Class<?> cls2 = c7594g.f27494b;
                if (cls2.equals(Long.TYPE) || cls2.equals(Long.class) || cls2.equals(Integer.TYPE) || cls2.equals(Integer.class) || cls2.equals(Short.TYPE) || cls2.equals(Short.class) || cls2.equals(Byte.TYPE) || cls2.equals(Byte.class)) {
                    z = true;
                }
            }
            this.f27509h = z;
        } catch (Exception e) {
            throw new C7591d("Could not init DAOConfig", e);
        }
    }

    /* renamed from: d */
    private static C7594g[] m32349d(Class<? extends AbstractC7588a<?, ?>> cls) {
        Field[] declaredFields = Class.forName(cls.getName() + "$Properties").getDeclaredFields();
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 9) == 9) {
                Object obj = field.get(null);
                if (obj instanceof C7594g) {
                    arrayList.add((C7594g) obj);
                }
            }
        }
        C7594g[] c7594gArr = new C7594g[arrayList.size()];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C7594g c7594g = (C7594g) it.next();
            int i = c7594g.f27493a;
            if (c7594gArr[i] != null) {
                throw new C7591d("Duplicate property ordinals");
            }
            c7594gArr[i] = c7594g;
        }
        return c7594gArr;
    }

    /* renamed from: a */
    public C7599a clone() {
        return new C7599a(this);
    }

    /* renamed from: b */
    public AbstractC7595a<?, ?> mo26174b() {
        return this.f27511j;
    }

    /* renamed from: c */
    public void mo26175c(EnumC7598d enumC7598d) {
        AbstractC7595a<?, ?> c7596b;
        if (enumC7598d == EnumC7598d.None) {
            c7596b = null;
        } else if (enumC7598d != EnumC7598d.Session) {
            throw new IllegalArgumentException("Unsupported type: " + enumC7598d);
        } else {
            c7596b = this.f27509h ? new C7596b<>() : new C7597c<>();
        }
        this.f27511j = c7596b;
    }
}
