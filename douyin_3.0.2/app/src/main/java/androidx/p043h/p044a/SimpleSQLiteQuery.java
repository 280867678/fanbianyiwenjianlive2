package androidx.p043h.p044a;

import androidx.annotation.Nullable;

/* renamed from: androidx.h.a.b */
/* loaded from: classes.dex */
public final class SimpleSQLiteQuery implements SupportSQLiteQuery {

    /* renamed from: a */
    private final String f5438a;
    @Nullable

    /* renamed from: b */
    private final Object[] f5439b;

    public SimpleSQLiteQuery(String str, @Nullable Object[] objArr) {
        this.f5438a = str;
        this.f5439b = objArr;
    }

    public SimpleSQLiteQuery(String str) {
        this(str, null);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteQuery
    /* renamed from: b */
    public String mo31881b() {
        return this.f5438a;
    }

    @Override // androidx.p043h.p044a.SupportSQLiteQuery
    /* renamed from: a */
    public void mo31885a(SupportSQLiteProgram eVar) {
        m33611a(eVar, this.f5439b);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteQuery
    /* renamed from: c */
    public int mo31879c() {
        Object[] objArr = this.f5439b;
        if (objArr == null) {
            return 0;
        }
        return objArr.length;
    }

    /* renamed from: a */
    public static void m33611a(SupportSQLiteProgram eVar, Object[] objArr) {
        if (objArr != null) {
            int length = objArr.length;
            int i = 0;
            while (i < length) {
                Object obj = objArr[i];
                i++;
                m33612a(eVar, i, obj);
            }
        }
    }

    /* renamed from: a */
    private static void m33612a(SupportSQLiteProgram eVar, int i, Object obj) {
        if (obj == null) {
            eVar.mo31877a(i);
        } else if (obj instanceof byte[]) {
            eVar.mo31873a(i, (byte[]) obj);
        } else if (obj instanceof Float) {
            eVar.mo31876a(i, ((Float) obj).floatValue());
        } else if (obj instanceof Double) {
            eVar.mo31876a(i, ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            eVar.mo31875a(i, ((Long) obj).longValue());
        } else if (obj instanceof Integer) {
            eVar.mo31875a(i, ((Integer) obj).intValue());
        } else if (obj instanceof Short) {
            eVar.mo31875a(i, ((Short) obj).shortValue());
        } else if (obj instanceof Byte) {
            eVar.mo31875a(i, ((Byte) obj).byteValue());
        } else if (obj instanceof String) {
            eVar.mo31874a(i, (String) obj);
        } else if (obj instanceof Boolean) {
            eVar.mo31875a(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
        } else {
            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: null, byte[], float, double, long, int, short, byte, string");
        }
    }
}
