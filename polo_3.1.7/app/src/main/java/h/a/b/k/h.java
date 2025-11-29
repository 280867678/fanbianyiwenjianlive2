package h.a.b.k;

import h.a.b.f;
import h.a.b.j.d;
import java.util.Date;
import java.util.List;
import org.greenrobot.greendao.DaoException;

/* compiled from: WhereCondition.java */
/* loaded from: classes2.dex */
public interface h {

    /* compiled from: WhereCondition.java */
    /* loaded from: classes2.dex */
    public static abstract class a implements h {

        /* renamed from: b  reason: collision with root package name */
        public final Object f14786b;

        /* renamed from: a  reason: collision with root package name */
        public final boolean f14785a = true;

        /* renamed from: c  reason: collision with root package name */
        public final Object[] f14787c = null;

        public a(Object obj) {
            this.f14786b = obj;
        }

        @Override // h.a.b.k.h
        public void a(List<Object> list) {
            if (this.f14785a) {
                list.add(this.f14786b);
                return;
            }
            Object[] objArr = this.f14787c;
            if (objArr != null) {
                for (Object obj : objArr) {
                    list.add(obj);
                }
            }
        }
    }

    void a(StringBuilder sb, String str);

    void a(List<Object> list);

    /* compiled from: WhereCondition.java */
    /* loaded from: classes2.dex */
    public static class b extends a {

        /* renamed from: d  reason: collision with root package name */
        public final f f14788d;

        /* renamed from: e  reason: collision with root package name */
        public final String f14789e;

        public b(f fVar, String str, Object obj) {
            super(a(fVar, obj));
            this.f14788d = fVar;
            this.f14789e = str;
        }

        public static Object a(f fVar, Object obj) {
            if (obj == null || !obj.getClass().isArray()) {
                Class<?> cls = fVar.f14720b;
                if (cls != Date.class) {
                    if (cls == Boolean.TYPE || cls == Boolean.class) {
                        if (obj instanceof Boolean) {
                            return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
                        }
                        if (obj instanceof Number) {
                            int intValue = ((Number) obj).intValue();
                            if (!(intValue == 0 || intValue == 1)) {
                                throw new DaoException("Illegal boolean value: numbers must be 0 or 1, but was " + obj);
                            }
                        } else if (obj instanceof String) {
                            String str = (String) obj;
                            if ("TRUE".equalsIgnoreCase(str)) {
                                return 1;
                            }
                            if ("FALSE".equalsIgnoreCase(str)) {
                                return 0;
                            }
                            throw new DaoException("Illegal boolean value: Strings must be \"TRUE\" or \"FALSE\" (case insensitive), but was " + obj);
                        }
                    }
                    return obj;
                } else if (obj instanceof Date) {
                    return Long.valueOf(((Date) obj).getTime());
                } else {
                    if (obj instanceof Long) {
                        return obj;
                    }
                    throw new DaoException("Illegal date value: expected java.util.Date or Long for value " + obj);
                }
            } else {
                throw new DaoException("Illegal value: found array, but simple object required");
            }
        }

        @Override // h.a.b.k.h
        public void a(StringBuilder sb, String str) {
            d.a(sb, str, this.f14788d);
            sb.append(this.f14789e);
        }
    }
}
