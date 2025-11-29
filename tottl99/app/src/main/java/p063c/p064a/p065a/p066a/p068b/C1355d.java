package p063c.p064a.p065a.p066a.p068b;

import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p063c.p064a.p065a.p066a.p067a.C1347a;

/* renamed from: c.a.a.a.b.d */
/* loaded from: classes.dex */
class C1355d {

    /* renamed from: a */
    static Map<String, Class<? extends IRouteGroup>> f6438a = new HashMap();

    /* renamed from: b */
    static Map<String, RouteMeta> f6439b = new HashMap();

    /* renamed from: c */
    static Map<Class, IProvider> f6440c = new HashMap();

    /* renamed from: d */
    static Map<String, RouteMeta> f6441d = new HashMap();

    /* renamed from: e */
    static Map<Integer, Class<? extends IInterceptor>> f6442e = new C1347a("More than one interceptors use same priority [%s]");

    /* renamed from: f */
    static List<IInterceptor> f6443f = new ArrayList();
}
