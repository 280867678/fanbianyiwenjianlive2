package org1.greenrobot.greendao;

import java.util.HashMap;
import java.util.Map;
import org1.greenrobot.greendao.p530h.Database;

/* renamed from: h.a.b.c */
/* loaded from: classes.dex */
public class AbstractDaoSession {

    /* renamed from: a */
    public final Map<Class<?>, AbstractDao<?, ?>> f21013a = new HashMap();

    public AbstractDaoSession(Database aVar) {
    }

    /* renamed from: a */
    public <T> void m239a(Class<T> cls, AbstractDao<T, ?> aVar) {
        this.f21013a.put(cls, aVar);
    }
}
