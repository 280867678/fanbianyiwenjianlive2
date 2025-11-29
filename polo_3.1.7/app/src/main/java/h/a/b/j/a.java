package h.a.b.j;

import h.a.b.f;
import h.a.b.i.b;
import h.a.b.i.c;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.identityscope.IdentityScopeType;

/* compiled from: DaoConfig.java */
/* loaded from: classes2.dex */
public final class a implements Cloneable {

    /* renamed from: b  reason: collision with root package name */
    public final h.a.b.h.a f14732b;

    /* renamed from: c  reason: collision with root package name */
    public final String f14733c;

    /* renamed from: d  reason: collision with root package name */
    public final f[] f14734d;

    /* renamed from: e  reason: collision with root package name */
    public final String[] f14735e;

    /* renamed from: f  reason: collision with root package name */
    public final String[] f14736f;

    /* renamed from: g  reason: collision with root package name */
    public final String[] f14737g;

    /* renamed from: h  reason: collision with root package name */
    public final f f14738h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f14739i;
    public final e j;
    public h.a.b.i.a<?, ?> k;

    public a(h.a.b.h.a aVar, Class<? extends h.a.b.a<?, ?>> cls) {
        this.f14732b = aVar;
        try {
            f fVar = null;
            this.f14733c = (String) cls.getField("TABLENAME").get(null);
            f[] a2 = a(cls);
            this.f14734d = a2;
            this.f14735e = new String[a2.length];
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            f fVar2 = null;
            for (int i2 = 0; i2 < a2.length; i2++) {
                f fVar3 = a2[i2];
                String str = fVar3.f14723e;
                this.f14735e[i2] = str;
                if (fVar3.f14722d) {
                    arrayList.add(str);
                    fVar2 = fVar3;
                } else {
                    arrayList2.add(str);
                }
            }
            this.f14737g = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            this.f14736f = (String[]) arrayList.toArray(new String[arrayList.size()]);
            boolean z = true;
            this.f14738h = this.f14736f.length == 1 ? fVar2 : fVar;
            this.j = new e(aVar, this.f14733c, this.f14735e, this.f14736f);
            if (this.f14738h != null) {
                Class<?> cls2 = this.f14738h.f14720b;
                if (!cls2.equals(Long.TYPE) && !cls2.equals(Long.class) && !cls2.equals(Integer.TYPE) && !cls2.equals(Integer.class) && !cls2.equals(Short.TYPE) && !cls2.equals(Short.class) && !cls2.equals(Byte.TYPE) && !cls2.equals(Byte.class)) {
                    z = false;
                }
                this.f14739i = z;
                return;
            }
            this.f14739i = false;
        } catch (Exception e2) {
            throw new DaoException("Could not init DAOConfig", e2);
        }
    }

    public static f[] a(Class<? extends h.a.b.a<?, ?>> cls) throws ClassNotFoundException, IllegalArgumentException, IllegalAccessException {
        Field[] declaredFields = Class.forName(cls.getName() + "$Properties").getDeclaredFields();
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 9) == 9) {
                Object obj = field.get(null);
                if (obj instanceof f) {
                    arrayList.add((f) obj);
                }
            }
        }
        f[] fVarArr = new f[arrayList.size()];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            int i2 = fVar.f14719a;
            if (fVarArr[i2] == null) {
                fVarArr[i2] = fVar;
            } else {
                throw new DaoException("Duplicate property ordinals");
            }
        }
        return fVarArr;
    }

    public a clone() {
        return new a(this);
    }

    public h.a.b.i.a<?, ?> a() {
        return this.k;
    }

    public void a(IdentityScopeType identityScopeType) {
        if (identityScopeType == IdentityScopeType.None) {
            this.k = null;
        } else if (identityScopeType != IdentityScopeType.Session) {
            throw new IllegalArgumentException("Unsupported type: " + identityScopeType);
        } else if (this.f14739i) {
            this.k = new b();
        } else {
            this.k = new c();
        }
    }

    public a(a aVar) {
        this.f14732b = aVar.f14732b;
        this.f14733c = aVar.f14733c;
        this.f14734d = aVar.f14734d;
        this.f14735e = aVar.f14735e;
        this.f14736f = aVar.f14736f;
        this.f14737g = aVar.f14737g;
        this.f14738h = aVar.f14738h;
        this.j = aVar.j;
        this.f14739i = aVar.f14739i;
    }
}
