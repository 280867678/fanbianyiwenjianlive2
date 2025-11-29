package tencent.p335k1;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;

/* renamed from: tencent.k1.b */
/* loaded from: classes.dex */
public interface SupportSQLiteDatabase extends Closeable {
    /* renamed from: C */
    Cursor mo7278C(SupportSQLiteQuery eVar, CancellationSignal cancellationSignal);

    /* renamed from: D */
    boolean mo7277D();

    /* renamed from: M */
    boolean mo7276M();

    /* renamed from: R */
    void mo7275R();

    /* renamed from: V */
    void mo7274V();

    /* renamed from: e */
    void mo7272e();

    /* renamed from: e0 */
    Cursor mo7271e0(String str);

    /* renamed from: g */
    void mo7270g();

    /* renamed from: n */
    void mo7269n(String str);

    /* renamed from: r */
    Cursor mo7267r(SupportSQLiteQuery eVar);
}
