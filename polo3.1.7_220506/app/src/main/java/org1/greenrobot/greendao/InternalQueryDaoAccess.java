package org1.greenrobot.greendao;

import android.database.Cursor;
import java.util.List;

/* renamed from: h.a.b.e */
/* loaded from: classes2.dex */
public final class InternalQueryDaoAccess<T> {

    /* renamed from: a */
    public final AbstractDao<T, ?> f21014a;

    public InternalQueryDaoAccess(AbstractDao<T, ?> aVar) {
        this.f21014a = aVar;
    }

    /* renamed from: a */
    public List<T> m235a(Cursor cursor) {
        return this.f21014a.m271a(cursor);
    }
}
