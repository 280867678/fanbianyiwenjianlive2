package androidx.room;

import androidx.sqlite.p009db.SupportSQLiteProgram;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class QueryInterceptorProgram implements SupportSQLiteProgram {

    /* renamed from: a */
    public List<Object> f5623a = new ArrayList();

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: a */
    public void mo36731a(int i, long j) {
        m36886a(i, Long.valueOf(j));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: d */
    public void mo36728d(int i) {
        m36886a(i, (Object) null);
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: a */
    public void mo36732a(int i, double d) {
        m36886a(i, Double.valueOf(d));
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: a */
    public void mo36730a(int i, String str) {
        m36886a(i, (Object) str);
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteProgram
    /* renamed from: a */
    public void mo36729a(int i, byte[] bArr) {
        m36886a(i, (Object) bArr);
    }

    /* renamed from: a */
    public final void m36886a(int i, Object obj) {
        int i2 = i - 1;
        if (i2 >= this.f5623a.size()) {
            for (int size = this.f5623a.size(); size <= i2; size++) {
                this.f5623a.add(null);
            }
        }
        this.f5623a.set(i2, obj);
    }

    /* renamed from: a */
    public List<Object> m36887a() {
        return this.f5623a;
    }
}
