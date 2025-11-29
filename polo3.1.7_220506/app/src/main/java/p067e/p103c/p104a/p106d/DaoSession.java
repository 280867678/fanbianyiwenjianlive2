package p067e.p103c.p104a.p106d;

import com.blmvl.blvl.bean.UploadVideoTaskBean;
import com.blmvl.blvl.p011db.UploadVideoTaskBeanDao;
import java.util.Map;
import org.greenrobot.greendao.identityscope.IdentityScopeType;
import org1.greenrobot.greendao.AbstractDao;
import org1.greenrobot.greendao.AbstractDaoSession;
import org1.greenrobot.greendao.p530h.Database;
import org1.greenrobot.greendao.p532j.DaoConfig;

/* renamed from: e.c.a.d.b */
/* loaded from: classes.dex */
public class DaoSession extends AbstractDaoSession {

    /* renamed from: b */
    public final DaoConfig f12305b;

    /* renamed from: c */
    public final UploadVideoTaskBeanDao f12306c;

    public DaoSession(Database aVar, IdentityScopeType identityScopeType, Map<Class<? extends AbstractDao<?, ?>>, DaoConfig> map) {
        super(aVar);
        this.f12305b = map.get(UploadVideoTaskBeanDao.class).clone();
        this.f12305b.m202a(identityScopeType);
        this.f12306c = new UploadVideoTaskBeanDao(this.f12305b, this);
        m239a(UploadVideoTaskBean.class, this.f12306c);
    }

    /* renamed from: a */
    public UploadVideoTaskBeanDao m10181a() {
        return this.f12306c;
    }
}
