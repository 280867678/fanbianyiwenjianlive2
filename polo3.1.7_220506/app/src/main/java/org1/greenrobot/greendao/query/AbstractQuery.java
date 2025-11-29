package org1.greenrobot.greendao.query;

import org.greenrobot.greendao.DaoException;
import org1.greenrobot.greendao.AbstractDao;
import org1.greenrobot.greendao.InternalQueryDaoAccess;

/* renamed from: h.a.b.k.a */
/* loaded from: classes2.dex */
public abstract class AbstractQuery<T> {

    /* renamed from: a */
    public final AbstractDao<T, ?> f21055a;

    /* renamed from: b */
    public final InternalQueryDaoAccess<T> f21056b;

    /* renamed from: c */
    public final String f21057c;

    /* renamed from: d */
    public final String[] f21058d;

    /* renamed from: e */
    public final Thread f21059e = Thread.currentThread();

    public AbstractQuery(AbstractDao<T, ?> aVar, String str, String[] strArr) {
        this.f21055a = aVar;
        this.f21056b = new InternalQueryDaoAccess<>(aVar);
        this.f21057c = str;
        this.f21058d = strArr;
    }

    /* renamed from: a */
    public static String[] m180a(Object[] objArr) {
        int length = objArr.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            if (obj != null) {
                strArr[i] = obj.toString();
            } else {
                strArr[i] = null;
            }
        }
        return strArr;
    }

    /* renamed from: a */
    public void m181a() {
        if (Thread.currentThread() != this.f21059e) {
            throw new DaoException("Method may be called only in owner thread, use forCurrentThread to get an instance for this thread");
        }
    }
}
