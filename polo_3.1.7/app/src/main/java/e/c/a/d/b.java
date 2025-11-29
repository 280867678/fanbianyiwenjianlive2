package e.c.a.d;

import com.blmvl.blvl.bean.UploadVideoTaskBean;
import com.blmvl.blvl.db.UploadVideoTaskBeanDao;
import h.a.b.c;
import h.a.b.j.a;
import java.util.Map;
import org.greenrobot.greendao.identityscope.IdentityScopeType;

/* compiled from: DaoSession.java */
/* loaded from: classes.dex */
public class b extends c {

    /* renamed from: b  reason: collision with root package name */
    public final a f8052b;

    /* renamed from: c  reason: collision with root package name */
    public final UploadVideoTaskBeanDao f8053c;

    public b(h.a.b.h.a aVar, IdentityScopeType identityScopeType, Map<Class<? extends h.a.b.a<?, ?>>, a> map) {
        super(aVar);
        this.f8052b = map.get(UploadVideoTaskBeanDao.class).clone();
        this.f8052b.a(identityScopeType);
        this.f8053c = new UploadVideoTaskBeanDao(this.f8052b, this);
        a(UploadVideoTaskBean.class, this.f8053c);
    }

    public UploadVideoTaskBeanDao a() {
        return this.f8053c;
    }
}
