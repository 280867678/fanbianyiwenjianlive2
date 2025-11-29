package com.alibaba.android.arouter.core;

import android.content.Context;
import android.net.Uri;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.exception.NoRouteFoundException;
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
import com.alibaba.android.arouter.launcher.ARouter;
import com.alibaba.android.arouter.utils.ClassUtils;
import com.alibaba.android.arouter.utils.Consts;
import com.alibaba.android.arouter.utils.MapUtils;
import com.alibaba.android.arouter.utils.PackageUtils;
import com.alibaba.android.arouter.utils.TextUtils;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes.dex */
public class LogisticsCenter {
    static ThreadPoolExecutor executor;
    private static Context mContext;
    private static boolean registerByPlugin;

    private static void loadRouterMap() {
        registerByPlugin = false;
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$hlw");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$arouterapi");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_user");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_actress");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_home");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_svideo");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_cache_movie");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_little_video");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_community");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_player");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_ad");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_pay");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_live");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_small_web");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_agent");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_app_operation");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_dialog");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_net");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_search");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_share");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_msg");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_system_setting");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_content");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_update");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_game");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_upload_film");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_permission");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_img_search");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_im");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_comment");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$module_hotfix");
        register("com.alibaba.android.arouter.routes.ARouter$$Interceptors$$hlw");
        register("com.alibaba.android.arouter.routes.ARouter$$Interceptors$$module_net");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$hlw");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$arouterapi");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_user");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_actress");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_home");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_svideo");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_cache_movie");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_little_video");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_community");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_player");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_ad");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_pay");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_live");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_small_web");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_agent");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_app_operation");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_dialog");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_net");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_search");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_share");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_msg");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_system_setting");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_content");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_update");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_game");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_upload_film");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_permission");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_img_search");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_im");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_comment");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$module_hotfix");
    }

    private static void register(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                Object newInstance = Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0]);
                if (newInstance instanceof IRouteRoot) {
                    registerRouteRoot((IRouteRoot) newInstance);
                } else if (newInstance instanceof IProviderGroup) {
                    registerProvider((IProviderGroup) newInstance);
                } else if (newInstance instanceof IInterceptorGroup) {
                    registerInterceptor((IInterceptorGroup) newInstance);
                } else {
                    ILogger iLogger = ARouter.logger;
                    iLogger.info("ARouter::", "register failed, class name: " + str + " should implements one of IRouteRoot/IProviderGroup/IInterceptorGroup.");
                }
            } catch (Exception unused) {
                ILogger iLogger2 = ARouter.logger;
                iLogger2.error("ARouter::", "register class error:" + str);
            }
        }
    }

    private static void registerRouteRoot(IRouteRoot iRouteRoot) {
        markRegisteredByPlugin();
        if (iRouteRoot != null) {
            iRouteRoot.loadInto(Warehouse.groupsIndex);
        }
    }

    private static void registerInterceptor(IInterceptorGroup iInterceptorGroup) {
        markRegisteredByPlugin();
        if (iInterceptorGroup != null) {
            iInterceptorGroup.loadInto(Warehouse.interceptorsIndex);
        }
    }

    private static void registerProvider(IProviderGroup iProviderGroup) {
        markRegisteredByPlugin();
        if (iProviderGroup != null) {
            iProviderGroup.loadInto(Warehouse.providersIndex);
        }
    }

    private static void markRegisteredByPlugin() {
        if (!registerByPlugin) {
            registerByPlugin = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b4 A[Catch: Exception -> 0x018f, all -> 0x01b0, TryCatch #1 {Exception -> 0x018f, blocks: (B:5:0x0007, B:7:0x0013, B:8:0x001e, B:10:0x0024, B:13:0x002b, B:14:0x004b, B:16:0x0062, B:17:0x0075, B:18:0x0078, B:19:0x00ae, B:21:0x00b4, B:23:0x00c2, B:24:0x00da, B:26:0x00e2, B:27:0x00fa, B:29:0x0102, B:30:0x011a, B:32:0x0144, B:33:0x014d, B:35:0x0153), top: B:44:0x0007, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void init(Context context, ThreadPoolExecutor threadPoolExecutor) throws HandlerException {
        Set<String> set;
        synchronized (LogisticsCenter.class) {
            mContext = context;
            executor = threadPoolExecutor;
            try {
                long currentTimeMillis = System.currentTimeMillis();
                loadRouterMap();
                if (registerByPlugin) {
                    ARouter.logger.info("ARouter::", "Load router map by arouter-auto-register plugin.");
                } else {
                    if (!ARouter.debuggable() && !PackageUtils.isNewVersion(context)) {
                        ARouter.logger.info("ARouter::", "Load router map from cache.");
                        set = new HashSet<>(context.getSharedPreferences(Consts.AROUTER_SP_CACHE_KEY, 0).getStringSet(Consts.AROUTER_SP_KEY_MAP, new HashSet()));
                        ILogger iLogger = ARouter.logger;
                        iLogger.info("ARouter::", "Find router map finished, map size = " + set.size() + ", cost " + (System.currentTimeMillis() - currentTimeMillis) + " ms.");
                        currentTimeMillis = System.currentTimeMillis();
                        for (String str : set) {
                            if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Root")) {
                                ((IRouteRoot) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(Warehouse.groupsIndex);
                            } else if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Interceptors")) {
                                ((IInterceptorGroup) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(Warehouse.interceptorsIndex);
                            } else if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Providers")) {
                                ((IProviderGroup) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(Warehouse.providersIndex);
                            }
                        }
                    }
                    ARouter.logger.info("ARouter::", "Run with debug mode or new install, rebuild router map.");
                    set = ClassUtils.getFileNameByPackageName(mContext, Consts.ROUTE_ROOT_PAKCAGE);
                    if (!set.isEmpty()) {
                        context.getSharedPreferences(Consts.AROUTER_SP_CACHE_KEY, 0).edit().putStringSet(Consts.AROUTER_SP_KEY_MAP, set).apply();
                    }
                    PackageUtils.updateVersion(context);
                    ILogger iLogger2 = ARouter.logger;
                    iLogger2.info("ARouter::", "Find router map finished, map size = " + set.size() + ", cost " + (System.currentTimeMillis() - currentTimeMillis) + " ms.");
                    currentTimeMillis = System.currentTimeMillis();
                    while (r8.hasNext()) {
                    }
                }
                ILogger iLogger3 = ARouter.logger;
                iLogger3.info("ARouter::", "Load root element finished, cost " + (System.currentTimeMillis() - currentTimeMillis) + " ms.");
                if (Warehouse.groupsIndex.size() == 0) {
                    ARouter.logger.error("ARouter::", "No mapping files were found, check your configuration please!");
                }
                if (ARouter.debuggable()) {
                    ARouter.logger.debug("ARouter::", String.format(Locale.getDefault(), "LogisticsCenter has already been loaded, GroupIndex[%d], InterceptorIndex[%d], ProviderIndex[%d]", Integer.valueOf(Warehouse.groupsIndex.size()), Integer.valueOf(Warehouse.interceptorsIndex.size()), Integer.valueOf(Warehouse.providersIndex.size())));
                }
            } catch (Exception e) {
                throw new HandlerException("ARouter::ARouter init logistics center exception! [" + e.getMessage() + "]");
            }
        }
    }

    public static Postcard buildProvider(String str) {
        RouteMeta routeMeta = Warehouse.providersIndex.get(str);
        if (routeMeta == null) {
            return null;
        }
        return new Postcard(routeMeta.getPath(), routeMeta.getGroup());
    }

    public static synchronized void completion(Postcard postcard) {
        synchronized (LogisticsCenter.class) {
            if (postcard != null) {
                RouteMeta routeMeta = Warehouse.routes.get(postcard.getPath());
                if (routeMeta == null) {
                    Class<? extends IRouteGroup> cls = Warehouse.groupsIndex.get(postcard.getGroup());
                    if (cls != null) {
                        try {
                            if (ARouter.debuggable()) {
                                ARouter.logger.debug("ARouter::", String.format(Locale.getDefault(), "The group [%s] starts loading, trigger by [%s]", postcard.getGroup(), postcard.getPath()));
                            }
                            ((IRouteGroup) cls.getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(Warehouse.routes);
                            Warehouse.groupsIndex.remove(postcard.getGroup());
                            if (ARouter.debuggable()) {
                                ARouter.logger.debug("ARouter::", String.format(Locale.getDefault(), "The group [%s] has already been loaded, trigger by [%s]", postcard.getGroup(), postcard.getPath()));
                            }
                            completion(postcard);
                        } catch (Exception e) {
                            throw new HandlerException("ARouter::Fatal exception when loading group meta. [" + e.getMessage() + "]");
                        }
                    } else {
                        throw new NoRouteFoundException("ARouter::There is no route match the path [" + postcard.getPath() + "], in group [" + postcard.getGroup() + "]");
                    }
                } else {
                    postcard.setDestination(routeMeta.getDestination());
                    postcard.setType(routeMeta.getType());
                    postcard.setPriority(routeMeta.getPriority());
                    postcard.setExtra(routeMeta.getExtra());
                    Uri uri = postcard.getUri();
                    if (uri != null) {
                        Map<String, String> splitQueryParameters = TextUtils.splitQueryParameters(uri);
                        Map<String, Integer> paramsType = routeMeta.getParamsType();
                        if (MapUtils.isNotEmpty(paramsType)) {
                            for (Map.Entry<String, Integer> entry : paramsType.entrySet()) {
                                setValue(postcard, entry.getValue(), entry.getKey(), splitQueryParameters.get(entry.getKey()));
                            }
                            postcard.getExtras().putStringArray(ARouter.AUTO_INJECT, (String[]) paramsType.keySet().toArray(new String[0]));
                        }
                        postcard.withString(ARouter.RAW_URI, uri.toString());
                    }
                    int i = AnonymousClass1.$SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType[routeMeta.getType().ordinal()];
                    if (i == 1) {
                        Class<?> destination = routeMeta.getDestination();
                        IProvider iProvider = Warehouse.providers.get(destination);
                        if (iProvider == null) {
                            try {
                                iProvider = (IProvider) destination.getConstructor(new Class[0]).newInstance(new Object[0]);
                                iProvider.init(mContext);
                                Warehouse.providers.put(destination, iProvider);
                            } catch (Exception e2) {
                                throw new HandlerException("Init provider failed! " + e2.getMessage());
                            }
                        }
                        postcard.setProvider(iProvider);
                        postcard.greenChannel();
                    } else if (i == 2) {
                        postcard.greenChannel();
                    }
                }
            } else {
                throw new NoRouteFoundException("ARouter::No postcard!");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alibaba.android.arouter.core.LogisticsCenter$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType = new int[RouteType.values().length];

        static {
            try {
                $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType[RouteType.PROVIDER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType[RouteType.FRAGMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static void setValue(Postcard postcard, Integer num, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                if (num == null) {
                    postcard.withString(str, str2);
                } else if (num.intValue() == TypeKind.BOOLEAN.ordinal()) {
                    postcard.withBoolean(str, Boolean.parseBoolean(str2));
                } else if (num.intValue() == TypeKind.BYTE.ordinal()) {
                    postcard.withByte(str, Byte.valueOf(str2).byteValue());
                } else if (num.intValue() == TypeKind.SHORT.ordinal()) {
                    postcard.withShort(str, Short.valueOf(str2).shortValue());
                } else if (num.intValue() == TypeKind.INT.ordinal()) {
                    postcard.withInt(str, Integer.valueOf(str2).intValue());
                } else if (num.intValue() == TypeKind.LONG.ordinal()) {
                    postcard.withLong(str, Long.valueOf(str2).longValue());
                } else if (num.intValue() == TypeKind.FLOAT.ordinal()) {
                    postcard.withFloat(str, Float.valueOf(str2).floatValue());
                } else if (num.intValue() == TypeKind.DOUBLE.ordinal()) {
                    postcard.withDouble(str, Double.valueOf(str2).doubleValue());
                } else if (num.intValue() == TypeKind.STRING.ordinal()) {
                    postcard.withString(str, str2);
                } else if (num.intValue() != TypeKind.PARCELABLE.ordinal()) {
                    if (num.intValue() == TypeKind.OBJECT.ordinal()) {
                        postcard.withString(str, str2);
                    } else {
                        postcard.withString(str, str2);
                    }
                }
            } catch (Throwable th) {
                ILogger iLogger = ARouter.logger;
                iLogger.warning("ARouter::", "LogisticsCenter setValue failed! " + th.getMessage());
            }
        }
    }

    public static void suspend() {
        Warehouse.clear();
    }
}
