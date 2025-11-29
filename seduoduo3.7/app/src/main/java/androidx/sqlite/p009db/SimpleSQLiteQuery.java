package androidx.sqlite.p009db;

import androidx.annotation.Nullable;

/* renamed from: androidx.sqlite.db.SimpleSQLiteQuery */
/* loaded from: classes.dex */
public final class SimpleSQLiteQuery implements SupportSQLiteQuery {

    /* renamed from: a */
    public final String f5801a;
    @Nullable

    /* renamed from: b */
    public final Object[] f5802b;

    public SimpleSQLiteQuery(String str, @Nullable Object[] objArr) {
        this.f5801a = str;
        this.f5802b = objArr;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteQuery
    /* renamed from: a */
    public String mo36753a() {
        return this.f5801a;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteQuery
    /* renamed from: a */
    public void mo36752a(SupportSQLiteProgram supportSQLiteProgram) {
        m36765a(supportSQLiteProgram, this.f5802b);
    }

    /* renamed from: a */
    public static void m36765a(SupportSQLiteProgram supportSQLiteProgram, Object[] objArr) {
        if (objArr != null) {
            int length = objArr.length;
            int i = 0;
            while (i < length) {
                Object obj = objArr[i];
                i++;
                m36766a(supportSQLiteProgram, i, obj);
            }
        }
    }

    public SimpleSQLiteQuery(String str) {
        this(str, null);
    }

    /* renamed from: a */
    public static void m36766a(SupportSQLiteProgram supportSQLiteProgram, int i, Object obj) {
        if (obj == null) {
            supportSQLiteProgram.mo36728d(i);
        } else if (obj instanceof byte[]) {
            supportSQLiteProgram.mo36729a(i, (byte[]) obj);
        } else if (obj instanceof Float) {
            supportSQLiteProgram.mo36732a(i, ((Float) obj).floatValue());
        } else if (obj instanceof Double) {
            supportSQLiteProgram.mo36732a(i, ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            supportSQLiteProgram.mo36731a(i, ((Long) obj).longValue());
        } else if (obj instanceof Integer) {
            supportSQLiteProgram.mo36731a(i, ((Integer) obj).intValue());
        } else if (obj instanceof Short) {
            supportSQLiteProgram.mo36731a(i, ((Short) obj).shortValue());
        } else if (obj instanceof Byte) {
            supportSQLiteProgram.mo36731a(i, ((Byte) obj).byteValue());
        } else if (obj instanceof String) {
            supportSQLiteProgram.mo36730a(i, (String) obj);
        } else if (obj instanceof Boolean) {
            supportSQLiteProgram.mo36731a(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
        } else {
            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: null, byte[], float, double, long, int, short, byte, string");
        }
    }
}
