package p063c.p064a.p065a.p066a.p068b;

import android.content.Context;
import android.util.LruCache;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.facade.service.AutowiredService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import java.util.ArrayList;
import java.util.List;

@Route(path = "/arouter/service/autowired")
/* renamed from: c.a.a.a.b.a */
/* loaded from: classes.dex */
public class C1374a implements AutowiredService {

    /* renamed from: a */
    private LruCache<String, ISyringe> f6415a;

    /* renamed from: b */
    private List<String> f6416b;

    /* renamed from: a */
    private void m21911a(Object obj, Class<?> cls) {
        if (cls == null) {
            cls = obj.getClass();
        }
        ISyringe m21910b = m21910b(cls);
        if (m21910b != null) {
            m21910b.inject(obj);
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass == null || superclass.getName().startsWith("android")) {
            return;
        }
        m21911a(obj, superclass);
    }

    /* renamed from: b */
    private ISyringe m21910b(Class<?> cls) {
        String name = cls.getName();
        try {
            if (this.f6416b.contains(name)) {
                return null;
            }
            ISyringe iSyringe = this.f6415a.get(name);
            if (iSyringe == null) {
                iSyringe = (ISyringe) Class.forName(cls.getName() + "$$ARouter$$Autowired").getConstructor(new Class[0]).newInstance(new Object[0]);
            }
            this.f6415a.put(name, iSyringe);
            return iSyringe;
        } catch (Exception unused) {
            this.f6416b.add(name);
            return null;
        }
    }

    @Override // com.alibaba.android.arouter.facade.service.AutowiredService
    public void autowire(Object obj) {
        m21911a(obj, null);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        this.f6415a = new LruCache<>(50);
        this.f6416b = new ArrayList();
    }
}
