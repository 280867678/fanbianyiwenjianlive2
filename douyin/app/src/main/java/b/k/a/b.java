package b.k.a;

import androidx.annotation.Nullable;

/* compiled from: SimpleSQLiteQuery.java */
/* loaded from: classes.dex */
public final class b implements f {
    private final String o0;
    @Nullable
    private final Object[] p0;

    public b(String str, @Nullable Object[] objArr) {
        this.o0 = str;
        this.p0 = objArr;
    }

    @Override // b.k.a.f
    public void a(e eVar) {
        a(eVar, this.p0);
    }

    @Override // b.k.a.f
    public String c() {
        return this.o0;
    }

    @Override // b.k.a.f
    public int a() {
        Object[] objArr = this.p0;
        if (objArr == null) {
            return 0;
        }
        return objArr.length;
    }

    public static void a(e eVar, Object[] objArr) {
        if (objArr != null) {
            int length = objArr.length;
            int i = 0;
            while (i < length) {
                Object obj = objArr[i];
                i++;
                a(eVar, i, obj);
            }
        }
    }

    public b(String str) {
        this(str, null);
    }

    private static void a(e eVar, int i, Object obj) {
        if (obj == null) {
            eVar.d(i);
        } else if (obj instanceof byte[]) {
            eVar.a(i, (byte[]) obj);
        } else if (obj instanceof Float) {
            eVar.a(i, ((Float) obj).floatValue());
        } else if (obj instanceof Double) {
            eVar.a(i, ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            eVar.a(i, ((Long) obj).longValue());
        } else if (obj instanceof Integer) {
            eVar.a(i, ((Integer) obj).intValue());
        } else if (obj instanceof Short) {
            eVar.a(i, ((Short) obj).shortValue());
        } else if (obj instanceof Byte) {
            eVar.a(i, ((Byte) obj).byteValue());
        } else if (obj instanceof String) {
            eVar.a(i, (String) obj);
        } else if (obj instanceof Boolean) {
            eVar.a(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
        } else {
            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: null, byte[], float, double, long, int, short, byte, string");
        }
    }
}
