package org1.greenrobot.greendao.p532j;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.identityscope.IdentityScopeType;
import org1.greenrobot.greendao.AbstractDao;
import org1.greenrobot.greendao.Property;
import org1.greenrobot.greendao.p530h.Database;
import org1.greenrobot.greendao.p531i.IdentityScope;
import org1.greenrobot.greendao.p531i.IdentityScopeLong;
import org1.greenrobot.greendao.p531i.IdentityScopeObject;

/* renamed from: h.a.b.j.a */
/* loaded from: classes2.dex */
public final class DaoConfig implements Cloneable {

    /* renamed from: b */
    public final Database f21028b;

    /* renamed from: c */
    public final String f21029c;

    /* renamed from: d */
    public final Property[] f21030d;

    /* renamed from: e */
    public final String[] f21031e;

    /* renamed from: f */
    public final String[] f21032f;

    /* renamed from: g */
    public final String[] f21033g;

    /* renamed from: h */
    public final Property f21034h;

    /* renamed from: i */
    public final boolean f21035i;

    /* renamed from: j */
    public final TableStatements f21036j;

    /* renamed from: k */
    public IdentityScope<?, ?> f21037k;

    public DaoConfig(Database aVar, Class<? extends AbstractDao<?, ?>> cls) {
        this.f21028b = aVar;
        try {
            Property fVar = null;
            this.f21029c = (String) cls.getField("TABLENAME").get(null);
            Property[] a = m203a(cls);
            this.f21030d = a;
            this.f21031e = new String[a.length];
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Property fVar2 = null;
            for (int i = 0; i < a.length; i++) {
                Property fVar3 = a[i];
                String str = fVar3.f21019e;
                this.f21031e[i] = str;
                if (fVar3.f21018d) {
                    arrayList.add(str);
                    fVar2 = fVar3;
                } else {
                    arrayList2.add(str);
                }
            }
            this.f21033g = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            this.f21032f = (String[]) arrayList.toArray(new String[arrayList.size()]);
            boolean z = true;
            this.f21034h = this.f21032f.length == 1 ? fVar2 : fVar;
            this.f21036j = new TableStatements(aVar, this.f21029c, this.f21031e, this.f21032f);
            if (this.f21034h != null) {
                Class<?> cls2 = this.f21034h.f21016b;
                if (!cls2.equals(Long.TYPE) && !cls2.equals(Long.class) && !cls2.equals(Integer.TYPE) && !cls2.equals(Integer.class) && !cls2.equals(Short.TYPE) && !cls2.equals(Short.class) && !cls2.equals(Byte.TYPE) && !cls2.equals(Byte.class)) {
                    z = false;
                }
                this.f21035i = z;
                return;
            }
            this.f21035i = false;
        } catch (Exception e) {
            throw new DaoException("Could not init DAOConfig", e);
        }
    }

    /* renamed from: a */
    public static Property[] m203a(Class<? extends AbstractDao<?, ?>> cls) throws ClassNotFoundException, IllegalArgumentException, IllegalAccessException {
        Field[] declaredFields = Class.forName(cls.getName() + "$Properties").getDeclaredFields();
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 9) == 9) {
                Object obj = field.get(null);
                if (obj instanceof Property) {
                    arrayList.add((Property) obj);
                }
            }
        }
        Property[] fVarArr = new Property[arrayList.size()];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Property fVar = (Property) it.next();
            int i = fVar.f21015a;
            if (fVarArr[i] == null) {
                fVarArr[i] = fVar;
            } else {
                throw new DaoException("Duplicate property ordinals");
            }
        }
        return fVarArr;
    }

    public DaoConfig clone() {
        return new DaoConfig(this);
    }

    /* renamed from: a */
    public IdentityScope<?, ?> m204a() {
        return this.f21037k;
    }

    /* renamed from: a */
    public void m202a(IdentityScopeType identityScopeType) {
        if (identityScopeType == IdentityScopeType.None) {
            this.f21037k = null;
        } else if (identityScopeType != IdentityScopeType.Session) {
            throw new IllegalArgumentException("Unsupported type: " + identityScopeType);
        } else if (this.f21035i) {
            this.f21037k = new IdentityScopeLong();
        } else {
            this.f21037k = new IdentityScopeObject();
        }
    }

    public DaoConfig(DaoConfig aVar) {
        this.f21028b = aVar.f21028b;
        this.f21029c = aVar.f21029c;
        this.f21030d = aVar.f21030d;
        this.f21031e = aVar.f21031e;
        this.f21032f = aVar.f21032f;
        this.f21033g = aVar.f21033g;
        this.f21034h = aVar.f21034h;
        this.f21036j = aVar.f21036j;
        this.f21035i = aVar.f21035i;
    }
}
