package androidx.p046h.p047a;

import androidx.annotation.Nullable;

/* renamed from: androidx.h.a.b */
/* loaded from: classes.dex */
public final class SimpleSQLiteQuery implements SupportSQLiteQuery {

    /* renamed from: a */
    private final String f6891a;
    @Nullable

    /* renamed from: b */
    private final Object[] f6892b;

    public SimpleSQLiteQuery(String str, @Nullable Object[] objArr) {
        this.f6891a = str;
        this.f6892b = objArr;
    }

    public SimpleSQLiteQuery(String str) {
        this(str, null);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteQuery
    /* renamed from: b */
    public String mo35878b() {
        return this.f6891a;
    }

    @Override // androidx.p046h.p047a.SupportSQLiteQuery
    /* renamed from: a */
    public void mo35882a(SupportSQLiteProgram eVar) {
        m37287a(eVar, this.f6892b);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteQuery
    /* renamed from: c */
    public int mo35876c() {
        Object[] objArr = this.f6892b;
        if (objArr == null) {
            return 0;
        }
        return objArr.length;
    }

    /* renamed from: a */
    public static void m37287a(SupportSQLiteProgram eVar, Object[] objArr) {
        if (objArr != null) {
            int length = objArr.length;
            int i = 0;
            while (i < length) {
                Object obj = objArr[i];
                i++;
                m37288a(eVar, i, obj);
            }
        }
    }

    /* renamed from: a */
    private static void m37288a(SupportSQLiteProgram eVar, int i, Object obj) {
        if (obj == null) {
            eVar.mo35874a(i);
        } else if (obj instanceof byte[]) {
            eVar.mo35870a(i, (byte[]) obj);
        } else if (obj instanceof Float) {
            eVar.mo35873a(i, ((Float) obj).floatValue());
        } else if (obj instanceof Double) {
            eVar.mo35873a(i, ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            eVar.mo35872a(i, ((Long) obj).longValue());
        } else if (obj instanceof Integer) {
            eVar.mo35872a(i, ((Integer) obj).intValue());
        } else if (obj instanceof Short) {
            eVar.mo35872a(i, ((Short) obj).shortValue());
        } else if (obj instanceof Byte) {
            eVar.mo35872a(i, ((Byte) obj).byteValue());
        } else if (obj instanceof String) {
            eVar.mo35871a(i, (String) obj);
        } else if (obj instanceof Boolean) {
            eVar.mo35872a(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
        } else {
            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: null, byte[], float, double, long, int, short, byte, string");
        }
    }
}
