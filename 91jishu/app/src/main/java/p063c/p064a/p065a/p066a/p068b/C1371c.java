package p063c.p064a.p065a.p066a.p068b;

import android.content.Context;
import android.net.Uri;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.enums.TypeKind;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IInterceptorGroup;
import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;
import p063c.p064a.p065a.p066a.p069c.C1374a;
import p063c.p064a.p065a.p066a.p069c.C1376c;
import p063c.p064a.p065a.p066a.p070d.C1377a;
import p063c.p064a.p065a.p066a.p072f.C1388a;
import p063c.p064a.p065a.p066a.p072f.C1391c;
import p063c.p064a.p065a.p066a.p072f.C1392d;
import p063c.p064a.p065a.p066a.p072f.C1393e;

/* renamed from: c.a.a.a.b.c */
/* loaded from: classes.dex */
public class C1371c {

    /* renamed from: a */
    private static Context f6440a;

    /* renamed from: b */
    static ThreadPoolExecutor f6441b;

    /* renamed from: c */
    private static boolean f6442c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.a.a.b.c$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1372a {

        /* renamed from: a */
        static final /* synthetic */ int[] f6443a;

        static {
            int[] iArr = new int[RouteType.values().length];
            f6443a = iArr;
            try {
                iArr[RouteType.PROVIDER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6443a[RouteType.FRAGMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public static Postcard m20859a(String str) {
        RouteMeta routeMeta = C1373d.f6447d.get(str);
        if (routeMeta == null) {
            return null;
        }
        return new Postcard(routeMeta.getPath(), routeMeta.getGroup());
    }

    /* renamed from: b */
    public static synchronized void m20858b(Postcard postcard) {
        synchronized (C1371c.class) {
            if (postcard == null) {
                throw new C1376c("ARouter::No postcard!");
            }
            RouteMeta routeMeta = C1373d.f6445b.get(postcard.getPath());
            if (routeMeta == null) {
                Class<? extends IRouteGroup> cls = C1373d.f6444a.get(postcard.getGroup());
                if (cls == null) {
                    throw new C1376c("ARouter::There is no route match the path [" + postcard.getPath() + "], in group [" + postcard.getGroup() + "]");
                }
                try {
                    if (C1377a.m20853b()) {
                        C1377a.f6452c.debug(ILogger.defaultTag, String.format(Locale.getDefault(), "The group [%s] starts loading, trigger by [%s]", postcard.getGroup(), postcard.getPath()));
                    }
                    cls.getConstructor(new Class[0]).newInstance(new Object[0]).loadInto(C1373d.f6445b);
                    C1373d.f6444a.remove(postcard.getGroup());
                    if (C1377a.m20853b()) {
                        C1377a.f6452c.debug(ILogger.defaultTag, String.format(Locale.getDefault(), "The group [%s] has already been loaded, trigger by [%s]", postcard.getGroup(), postcard.getPath()));
                    }
                    m20858b(postcard);
                } catch (Exception e) {
                    throw new C1374a("ARouter::Fatal exception when loading group meta. [" + e.getMessage() + "]");
                }
            } else {
                postcard.setDestination(routeMeta.getDestination());
                postcard.setType(routeMeta.getType());
                postcard.setPriority(routeMeta.getPriority());
                postcard.setExtra(routeMeta.getExtra());
                Uri uri = postcard.getUri();
                if (uri != null) {
                    Map<String, String> m20817c = C1393e.m20817c(uri);
                    Map<String, Integer> paramsType = routeMeta.getParamsType();
                    if (C1391c.m20823b(paramsType)) {
                        for (Map.Entry<String, Integer> entry : paramsType.entrySet()) {
                            m20855e(postcard, entry.getValue(), entry.getKey(), m20817c.get(entry.getKey()));
                        }
                        postcard.getExtras().putStringArray("wmHzgD4lOj5o4241", (String[]) paramsType.keySet().toArray(new String[0]));
                    }
                    postcard.withString("NTeRQWvye18AkPd6G", uri.toString());
                }
                int i = C1372a.f6443a[routeMeta.getType().ordinal()];
                if (i == 1) {
                    Class<?> destination = routeMeta.getDestination();
                    IProvider iProvider = C1373d.f6446c.get(destination);
                    if (iProvider == null) {
                        try {
                            iProvider = (IProvider) destination.getConstructor(new Class[0]).newInstance(new Object[0]);
                            iProvider.init(f6440a);
                            C1373d.f6446c.put(destination, iProvider);
                        } catch (Exception e2) {
                            throw new C1374a("Init provider failed! " + e2.getMessage());
                        }
                    }
                    postcard.setProvider(iProvider);
                } else if (i != 2) {
                }
                postcard.greenChannel();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b4 A[Catch: Exception -> 0x018f, all -> 0x01b0, TryCatch #1 {Exception -> 0x018f, blocks: (B:6:0x0007, B:8:0x0013, B:9:0x011a, B:11:0x0144, B:12:0x014d, B:14:0x0153, B:19:0x001e, B:21:0x0024, B:24:0x002b, B:25:0x0078, B:26:0x00ae, B:28:0x00b4, B:45:0x00c2, B:31:0x00da, B:42:0x00e2, B:34:0x00fa, B:37:0x0102, B:48:0x004b, B:50:0x0062, B:51:0x0075), top: B:5:0x0007, outer: #0 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void m20857c(Context context, ThreadPoolExecutor threadPoolExecutor) {
        Set<String> m20831a;
        synchronized (C1371c.class) {
            f6440a = context;
            f6441b = threadPoolExecutor;
            try {
                long currentTimeMillis = System.currentTimeMillis();
                m20856d();
                if (f6442c) {
                    C1377a.f6452c.info(ILogger.defaultTag, "Load router map by arouter-auto-register plugin.");
                } else {
                    if (!C1377a.m20853b() && !C1392d.m20821b(context)) {
                        C1377a.f6452c.info(ILogger.defaultTag, "Load router map from cache.");
                        m20831a = new HashSet<>(context.getSharedPreferences("SP_AROUTER_CACHE", 0).getStringSet("ROUTER_MAP", new HashSet()));
                        ILogger iLogger = C1377a.f6452c;
                        iLogger.info(ILogger.defaultTag, "Find router map finished, map size = " + m20831a.size() + ", cost " + (System.currentTimeMillis() - currentTimeMillis) + " ms.");
                        currentTimeMillis = System.currentTimeMillis();
                        for (String str : m20831a) {
                            if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Root")) {
                                ((IRouteRoot) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(C1373d.f6444a);
                            } else if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Interceptors")) {
                                ((IInterceptorGroup) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(C1373d.f6448e);
                            } else if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Providers")) {
                                ((IProviderGroup) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(C1373d.f6447d);
                            }
                        }
                    }
                    C1377a.f6452c.info(ILogger.defaultTag, "Run with debug mode or new install, rebuild router map.");
                    m20831a = C1388a.m20831a(f6440a, "com.alibaba.android.arouter.routes");
                    if (!m20831a.isEmpty()) {
                        context.getSharedPreferences("SP_AROUTER_CACHE", 0).edit().putStringSet("ROUTER_MAP", m20831a).apply();
                    }
                    C1392d.m20820c(context);
                    ILogger iLogger2 = C1377a.f6452c;
                    iLogger2.info(ILogger.defaultTag, "Find router map finished, map size = " + m20831a.size() + ", cost " + (System.currentTimeMillis() - currentTimeMillis) + " ms.");
                    currentTimeMillis = System.currentTimeMillis();
                    while (r8.hasNext()) {
                    }
                }
                ILogger iLogger3 = C1377a.f6452c;
                iLogger3.info(ILogger.defaultTag, "Load root element finished, cost " + (System.currentTimeMillis() - currentTimeMillis) + " ms.");
                if (C1373d.f6444a.size() == 0) {
                    C1377a.f6452c.error(ILogger.defaultTag, "No mapping files were found, check your configuration please!");
                }
                if (C1377a.m20853b()) {
                    C1377a.f6452c.debug(ILogger.defaultTag, String.format(Locale.getDefault(), "LogisticsCenter has already been loaded, GroupIndex[%d], InterceptorIndex[%d], ProviderIndex[%d]", Integer.valueOf(C1373d.f6444a.size()), Integer.valueOf(C1373d.f6448e.size()), Integer.valueOf(C1373d.f6447d.size())));
                }
            } catch (Exception e) {
                throw new C1374a("ARouter::ARouter init logistics center exception! [" + e.getMessage() + "]");
            }
        }
    }

    /* renamed from: d */
    private static void m20856d() {
        f6442c = false;
    }

    /* renamed from: e */
    private static void m20855e(Postcard postcard, Integer num, String str, String str2) {
        if (C1393e.m20818b(str) || C1393e.m20818b(str2)) {
            return;
        }
        if (num != null) {
            try {
                if (num.intValue() == TypeKind.BOOLEAN.ordinal()) {
                    postcard.withBoolean(str, Boolean.parseBoolean(str2));
                    return;
                } else if (num.intValue() == TypeKind.BYTE.ordinal()) {
                    postcard.withByte(str, Byte.parseByte(str2));
                    return;
                } else if (num.intValue() == TypeKind.SHORT.ordinal()) {
                    postcard.withShort(str, Short.parseShort(str2));
                    return;
                } else if (num.intValue() == TypeKind.INT.ordinal()) {
                    postcard.withInt(str, Integer.parseInt(str2));
                    return;
                } else if (num.intValue() == TypeKind.LONG.ordinal()) {
                    postcard.withLong(str, Long.parseLong(str2));
                    return;
                } else if (num.intValue() == TypeKind.FLOAT.ordinal()) {
                    postcard.withFloat(str, Float.parseFloat(str2));
                    return;
                } else if (num.intValue() == TypeKind.DOUBLE.ordinal()) {
                    postcard.withDouble(str, Double.parseDouble(str2));
                    return;
                } else if (num.intValue() != TypeKind.STRING.ordinal()) {
                    if (num.intValue() == TypeKind.PARCELABLE.ordinal()) {
                        return;
                    }
                    num.intValue();
                    TypeKind.OBJECT.ordinal();
                }
            } catch (Throwable th) {
                ILogger iLogger = C1377a.f6452c;
                iLogger.warning(ILogger.defaultTag, "LogisticsCenter setValue failed! " + th.getMessage());
                return;
            }
        }
        postcard.withString(str, str2);
    }
}
