package org1.greenrobot.greendao;

import java.util.HashMap;
import java.util.Map;
import org1.greenrobot.greendao.p530h.Database;
import org1.greenrobot.greendao.p532j.DaoConfig;

/* renamed from: h.a.b.b */
/* loaded from: classes.dex */
public abstract class AbstractDaoMaster {

    /* renamed from: a */
    public final Database f21011a;

    /* renamed from: b */
    public final Map<Class<? extends AbstractDao<?, ?>>, DaoConfig> f21012b = new HashMap();

    public AbstractDaoMaster(Database aVar, int i) {
        this.f21011a = aVar;
    }

    /* renamed from: a */
    public void m240a(Class<? extends AbstractDao<?, ?>> cls) {
        this.f21012b.put(cls, new DaoConfig(this.f21011a, cls));
    }
}
