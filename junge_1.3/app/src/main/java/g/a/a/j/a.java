package g.a.a.j;

import g.a.a.d;
import g.a.a.f;
import g.a.a.i.b;
import g.a.a.i.c;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class a implements Cloneable {

    /* renamed from: b  reason: collision with root package name */
    public final g.a.a.h.a f3505b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3506c;

    /* renamed from: d  reason: collision with root package name */
    public final f[] f3507d;

    /* renamed from: e  reason: collision with root package name */
    public final String[] f3508e;

    /* renamed from: f  reason: collision with root package name */
    public final String[] f3509f;

    /* renamed from: g  reason: collision with root package name */
    public final String[] f3510g;
    public final f h;
    public final boolean i;
    public final e j;
    public g.a.a.i.a<?, ?> k;

    public a(g.a.a.h.a aVar, Class<? extends g.a.a.a<?, ?>> cls) {
        this.f3505b = aVar;
        try {
            f fVar = null;
            this.f3506c = (String) cls.getField("TABLENAME").get(null);
            f[] c2 = c(cls);
            this.f3507d = c2;
            this.f3508e = new String[c2.length];
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            boolean z = false;
            f fVar2 = null;
            for (int i = 0; i < c2.length; i++) {
                f fVar3 = c2[i];
                String str = fVar3.f3488d;
                this.f3508e[i] = str;
                if (fVar3.f3487c) {
                    arrayList.add(str);
                    fVar2 = fVar3;
                } else {
                    arrayList2.add(str);
                }
            }
            this.f3510g = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            this.f3509f = strArr;
            fVar = strArr.length == 1 ? fVar2 : fVar;
            this.h = fVar;
            this.j = new e(aVar, this.f3506c, this.f3508e, strArr);
            if (fVar != null) {
                Class<?> cls2 = fVar.f3486b;
                if (cls2.equals(Long.TYPE) || cls2.equals(Long.class) || cls2.equals(Integer.TYPE) || cls2.equals(Integer.class) || cls2.equals(Short.TYPE) || cls2.equals(Short.class) || cls2.equals(Byte.TYPE) || cls2.equals(Byte.class)) {
                    z = true;
                }
            }
            this.i = z;
        } catch (Exception e2) {
            throw new d("Could not init DAOConfig", e2);
        }
    }

    public a(a aVar) {
        this.f3505b = aVar.f3505b;
        this.f3506c = aVar.f3506c;
        this.f3507d = aVar.f3507d;
        this.f3508e = aVar.f3508e;
        this.f3509f = aVar.f3509f;
        this.f3510g = aVar.f3510g;
        this.h = aVar.h;
        this.j = aVar.j;
        this.i = aVar.i;
    }

    public static f[] c(Class<? extends g.a.a.a<?, ?>> cls) {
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
            int i = fVar.f3485a;
            if (fVarArr[i] == null) {
                fVarArr[i] = fVar;
            } else {
                throw new d("Duplicate property ordinals");
            }
        }
        return fVarArr;
    }

    public void a() {
        g.a.a.i.a<?, ?> aVar = this.k;
        if (aVar != null) {
            aVar.clear();
        }
    }

    public void b(g.a.a.i.d dVar) {
        g.a.a.i.a<?, ?> bVar;
        if (dVar == g.a.a.i.d.None) {
            bVar = null;
        } else if (dVar == g.a.a.i.d.Session) {
            bVar = this.i ? new b<>() : new c<>();
        } else {
            throw new IllegalArgumentException("Unsupported type: " + dVar);
        }
        this.k = bVar;
    }

    public Object clone() {
        return new a(this);
    }
}
