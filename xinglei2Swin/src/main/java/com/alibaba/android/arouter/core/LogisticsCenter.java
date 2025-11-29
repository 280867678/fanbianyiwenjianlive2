package com.alibaba.android.arouter.core;

import android.content.Context;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.enums.TypeKind;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IInterceptorGroup;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import com.alibaba.android.arouter.launcher.ARouter;
import com.alibaba.android.arouter.utils.ClassUtils;
import com.alibaba.android.arouter.utils.Consts;
import com.alibaba.android.arouter.utils.PackageUtils;
import com.alibaba.android.arouter.utils.TextUtils;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ThreadPoolExecutor;

public class LogisticsCenter {
    static ThreadPoolExecutor executor;
    private static Context mContext;
    private static boolean registerByPlugin;

    /* renamed from: com.alibaba.android.arouter.core.LogisticsCenter$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType = new int[RouteType.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = com.alibaba.android.arouter.facade.enums.RouteType.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType = r0;
            r0 = $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.alibaba.android.arouter.facade.enums.RouteType.PROVIDER;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.alibaba.android.arouter.facade.enums.RouteType.FRAGMENT;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.arouter.core.LogisticsCenter.1.<clinit>():void");
        }
    }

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

    private static void register(java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "ARouter::";
        r1 = com.alibaba.android.arouter.utils.TextUtils.isEmpty(r4);
        if (r1 != 0) goto L_0x0069;
    L_0x0008:
        r1 = java.lang.Class.forName(r4);	 Catch:{ Exception -> 0x0053 }
        r2 = 0;	 Catch:{ Exception -> 0x0053 }
        r3 = new java.lang.Class[r2];	 Catch:{ Exception -> 0x0053 }
        r1 = r1.getConstructor(r3);	 Catch:{ Exception -> 0x0053 }
        r2 = new java.lang.Object[r2];	 Catch:{ Exception -> 0x0053 }
        r1 = r1.newInstance(r2);	 Catch:{ Exception -> 0x0053 }
        r2 = r1 instanceof com.alibaba.android.arouter.facade.template.IRouteRoot;	 Catch:{ Exception -> 0x0053 }
        if (r2 == 0) goto L_0x0023;	 Catch:{ Exception -> 0x0053 }
    L_0x001d:
        r1 = (com.alibaba.android.arouter.facade.template.IRouteRoot) r1;	 Catch:{ Exception -> 0x0053 }
        registerRouteRoot(r1);	 Catch:{ Exception -> 0x0053 }
        goto L_0x0069;	 Catch:{ Exception -> 0x0053 }
    L_0x0023:
        r2 = r1 instanceof com.alibaba.android.arouter.facade.template.IProviderGroup;	 Catch:{ Exception -> 0x0053 }
        if (r2 == 0) goto L_0x002d;	 Catch:{ Exception -> 0x0053 }
    L_0x0027:
        r1 = (com.alibaba.android.arouter.facade.template.IProviderGroup) r1;	 Catch:{ Exception -> 0x0053 }
        registerProvider(r1);	 Catch:{ Exception -> 0x0053 }
        goto L_0x0069;	 Catch:{ Exception -> 0x0053 }
    L_0x002d:
        r2 = r1 instanceof com.alibaba.android.arouter.facade.template.IInterceptorGroup;	 Catch:{ Exception -> 0x0053 }
        if (r2 == 0) goto L_0x0037;	 Catch:{ Exception -> 0x0053 }
    L_0x0031:
        r1 = (com.alibaba.android.arouter.facade.template.IInterceptorGroup) r1;	 Catch:{ Exception -> 0x0053 }
        registerInterceptor(r1);	 Catch:{ Exception -> 0x0053 }
        goto L_0x0069;	 Catch:{ Exception -> 0x0053 }
    L_0x0037:
        r1 = com.alibaba.android.arouter.launcher.ARouter.logger;	 Catch:{ Exception -> 0x0053 }
        r2 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0053 }
        r2.<init>();	 Catch:{ Exception -> 0x0053 }
        r3 = "register failed, class name: ";	 Catch:{ Exception -> 0x0053 }
        r2.append(r3);	 Catch:{ Exception -> 0x0053 }
        r2.append(r4);	 Catch:{ Exception -> 0x0053 }
        r3 = " should implements one of IRouteRoot/IProviderGroup/IInterceptorGroup.";	 Catch:{ Exception -> 0x0053 }
        r2.append(r3);	 Catch:{ Exception -> 0x0053 }
        r2 = r2.toString();	 Catch:{ Exception -> 0x0053 }
        r1.info(r0, r2);	 Catch:{ Exception -> 0x0053 }
        goto L_0x0069;
    L_0x0053:
        r1 = com.alibaba.android.arouter.launcher.ARouter.logger;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "register class error:";
        r2.append(r3);
        r2.append(r4);
        r4 = r2.toString();
        r1.error(r0, r4);
    L_0x0069:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.arouter.core.LogisticsCenter.register(java.lang.String):void");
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

    public static synchronized void init(Context context, ThreadPoolExecutor threadPoolExecutor) throws HandlerException {
        synchronized (LogisticsCenter.class) {
            mContext = context;
            executor = threadPoolExecutor;
            try {
                long currentTimeMillis = System.currentTimeMillis();
                loadRouterMap();
                if (registerByPlugin != null) {
                    ARouter.logger.info("ARouter::", "Load router map by arouter-auto-register plugin.");
                } else {
                    StringBuilder stringBuilder;
                    if (ARouter.debuggable() == null) {
                        if (PackageUtils.isNewVersion(context) == null) {
                            ARouter.logger.info("ARouter::", "Load router map from cache.");
                            threadPoolExecutor = new HashSet(context.getSharedPreferences(Consts.AROUTER_SP_CACHE_KEY, 0).getStringSet(Consts.AROUTER_SP_KEY_MAP, new HashSet()));
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Find router map finished, map size = ");
                            stringBuilder.append(r9.size());
                            stringBuilder.append(", cost ");
                            stringBuilder.append(System.currentTimeMillis() - currentTimeMillis);
                            stringBuilder.append(" ms.");
                            ARouter.logger.info("ARouter::", stringBuilder.toString());
                            currentTimeMillis = System.currentTimeMillis();
                            for (String str : r9) {
                                if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Root")) {
                                    ((IRouteRoot) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(Warehouse.groupsIndex);
                                } else if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Interceptors")) {
                                    ((IInterceptorGroup) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(Warehouse.interceptorsIndex);
                                } else if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Providers")) {
                                    ((IProviderGroup) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(Warehouse.providersIndex);
                                }
                            }
                        }
                    }
                    ARouter.logger.info("ARouter::", "Run with debug mode or new install, rebuild router map.");
                    threadPoolExecutor = ClassUtils.getFileNameByPackageName(mContext, Consts.ROUTE_ROOT_PAKCAGE);
                    if (!threadPoolExecutor.isEmpty()) {
                        context.getSharedPreferences(Consts.AROUTER_SP_CACHE_KEY, 0).edit().putStringSet(Consts.AROUTER_SP_KEY_MAP, threadPoolExecutor).apply();
                    }
                    PackageUtils.updateVersion(context);
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Find router map finished, map size = ");
                    stringBuilder.append(r9.size());
                    stringBuilder.append(", cost ");
                    stringBuilder.append(System.currentTimeMillis() - currentTimeMillis);
                    stringBuilder.append(" ms.");
                    ARouter.logger.info("ARouter::", stringBuilder.toString());
                    currentTimeMillis = System.currentTimeMillis();
                    for (String str2 : r9) {
                        if (str2.startsWith("com.alibaba.android.arouter.routes.ARouter$$Root")) {
                            ((IRouteRoot) Class.forName(str2).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(Warehouse.groupsIndex);
                        } else if (str2.startsWith("com.alibaba.android.arouter.routes.ARouter$$Interceptors")) {
                            ((IInterceptorGroup) Class.forName(str2).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(Warehouse.interceptorsIndex);
                        } else if (str2.startsWith("com.alibaba.android.arouter.routes.ARouter$$Providers")) {
                            ((IProviderGroup) Class.forName(str2).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(Warehouse.providersIndex);
                        }
                    }
                }
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Load root element finished, cost ");
                stringBuilder2.append(System.currentTimeMillis() - currentTimeMillis);
                stringBuilder2.append(" ms.");
                ARouter.logger.info("ARouter::", stringBuilder2.toString());
                if (Warehouse.groupsIndex.size() == null) {
                    ARouter.logger.error("ARouter::", "No mapping files were found, check your configuration please!");
                }
                if (ARouter.debuggable() != null) {
                    ARouter.logger.debug("ARouter::", String.format(Locale.getDefault(), "LogisticsCenter has already been loaded, GroupIndex[%d], InterceptorIndex[%d], ProviderIndex[%d]", new Object[]{Integer.valueOf(Warehouse.groupsIndex.size()), Integer.valueOf(Warehouse.interceptorsIndex.size()), Integer.valueOf(Warehouse.providersIndex.size())}));
                }
            } catch (Context context2) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("ARouter::ARouter init logistics center exception! [");
                stringBuilder3.append(context2.getMessage());
                stringBuilder3.append("]");
                throw new HandlerException(stringBuilder3.toString());
            }
        }
    }

    public static Postcard buildProvider(String str) {
        RouteMeta routeMeta = (RouteMeta) Warehouse.providersIndex.get(str);
        if (routeMeta == null) {
            return null;
        }
        return new Postcard(routeMeta.getPath(), routeMeta.getGroup());
    }

    public static synchronized void completion(com.alibaba.android.arouter.facade.Postcard r12) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Exception block dominator not found, method:com.alibaba.android.arouter.core.LogisticsCenter.completion(com.alibaba.android.arouter.facade.Postcard):void. bs: [B:8:0x0024, B:39:0x017c]
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:86)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = com.alibaba.android.arouter.core.LogisticsCenter.class;
        monitor-enter(r0);
        if (r12 == 0) goto L_0x01bb;
    L_0x0005:
        r1 = com.alibaba.android.arouter.core.Warehouse.routes;	 Catch:{ all -> 0x01b9 }
        r2 = r12.getPath();	 Catch:{ all -> 0x01b9 }
        r1 = r1.get(r2);	 Catch:{ all -> 0x01b9 }
        r1 = (com.alibaba.android.arouter.facade.model.RouteMeta) r1;	 Catch:{ all -> 0x01b9 }
        r2 = 1;	 Catch:{ all -> 0x01b9 }
        r3 = 2;	 Catch:{ all -> 0x01b9 }
        r4 = 0;	 Catch:{ all -> 0x01b9 }
        if (r1 != 0) goto L_0x00dc;	 Catch:{ all -> 0x01b9 }
    L_0x0016:
        r1 = com.alibaba.android.arouter.core.Warehouse.groupsIndex;	 Catch:{ all -> 0x01b9 }
        r5 = r12.getGroup();	 Catch:{ all -> 0x01b9 }
        r1 = r1.get(r5);	 Catch:{ all -> 0x01b9 }
        r1 = (java.lang.Class) r1;	 Catch:{ all -> 0x01b9 }
        if (r1 == 0) goto L_0x00b0;
    L_0x0024:
        r5 = com.alibaba.android.arouter.launcher.ARouter.debuggable();	 Catch:{ Exception -> 0x008f }
        if (r5 == 0) goto L_0x0049;	 Catch:{ Exception -> 0x008f }
    L_0x002a:
        r5 = com.alibaba.android.arouter.launcher.ARouter.logger;	 Catch:{ Exception -> 0x008f }
        r6 = "ARouter::";	 Catch:{ Exception -> 0x008f }
        r7 = java.util.Locale.getDefault();	 Catch:{ Exception -> 0x008f }
        r8 = "The group [%s] starts loading, trigger by [%s]";	 Catch:{ Exception -> 0x008f }
        r9 = new java.lang.Object[r3];	 Catch:{ Exception -> 0x008f }
        r10 = r12.getGroup();	 Catch:{ Exception -> 0x008f }
        r9[r4] = r10;	 Catch:{ Exception -> 0x008f }
        r10 = r12.getPath();	 Catch:{ Exception -> 0x008f }
        r9[r2] = r10;	 Catch:{ Exception -> 0x008f }
        r7 = java.lang.String.format(r7, r8, r9);	 Catch:{ Exception -> 0x008f }
        r5.debug(r6, r7);	 Catch:{ Exception -> 0x008f }
    L_0x0049:
        r5 = new java.lang.Class[r4];	 Catch:{ Exception -> 0x008f }
        r1 = r1.getConstructor(r5);	 Catch:{ Exception -> 0x008f }
        r5 = new java.lang.Object[r4];	 Catch:{ Exception -> 0x008f }
        r1 = r1.newInstance(r5);	 Catch:{ Exception -> 0x008f }
        r1 = (com.alibaba.android.arouter.facade.template.IRouteGroup) r1;	 Catch:{ Exception -> 0x008f }
        r5 = com.alibaba.android.arouter.core.Warehouse.routes;	 Catch:{ Exception -> 0x008f }
        r1.loadInto(r5);	 Catch:{ Exception -> 0x008f }
        r1 = com.alibaba.android.arouter.core.Warehouse.groupsIndex;	 Catch:{ Exception -> 0x008f }
        r5 = r12.getGroup();	 Catch:{ Exception -> 0x008f }
        r1.remove(r5);	 Catch:{ Exception -> 0x008f }
        r1 = com.alibaba.android.arouter.launcher.ARouter.debuggable();	 Catch:{ Exception -> 0x008f }
        if (r1 == 0) goto L_0x008a;	 Catch:{ Exception -> 0x008f }
    L_0x006b:
        r1 = com.alibaba.android.arouter.launcher.ARouter.logger;	 Catch:{ Exception -> 0x008f }
        r5 = "ARouter::";	 Catch:{ Exception -> 0x008f }
        r6 = java.util.Locale.getDefault();	 Catch:{ Exception -> 0x008f }
        r7 = "The group [%s] has already been loaded, trigger by [%s]";	 Catch:{ Exception -> 0x008f }
        r3 = new java.lang.Object[r3];	 Catch:{ Exception -> 0x008f }
        r8 = r12.getGroup();	 Catch:{ Exception -> 0x008f }
        r3[r4] = r8;	 Catch:{ Exception -> 0x008f }
        r4 = r12.getPath();	 Catch:{ Exception -> 0x008f }
        r3[r2] = r4;	 Catch:{ Exception -> 0x008f }
        r2 = java.lang.String.format(r6, r7, r3);	 Catch:{ Exception -> 0x008f }
        r1.debug(r5, r2);	 Catch:{ Exception -> 0x008f }
    L_0x008a:
        completion(r12);	 Catch:{ all -> 0x01b9 }
        goto L_0x01b7;	 Catch:{ all -> 0x01b9 }
    L_0x008f:
        r12 = move-exception;	 Catch:{ all -> 0x01b9 }
        r1 = new com.alibaba.android.arouter.exception.HandlerException;	 Catch:{ all -> 0x01b9 }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x01b9 }
        r2.<init>();	 Catch:{ all -> 0x01b9 }
        r3 = "ARouter::Fatal exception when loading group meta. [";	 Catch:{ all -> 0x01b9 }
        r2.append(r3);	 Catch:{ all -> 0x01b9 }
        r12 = r12.getMessage();	 Catch:{ all -> 0x01b9 }
        r2.append(r12);	 Catch:{ all -> 0x01b9 }
        r12 = "]";	 Catch:{ all -> 0x01b9 }
        r2.append(r12);	 Catch:{ all -> 0x01b9 }
        r12 = r2.toString();	 Catch:{ all -> 0x01b9 }
        r1.<init>(r12);	 Catch:{ all -> 0x01b9 }
        throw r1;	 Catch:{ all -> 0x01b9 }
    L_0x00b0:
        r1 = new com.alibaba.android.arouter.exception.NoRouteFoundException;	 Catch:{ all -> 0x01b9 }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x01b9 }
        r2.<init>();	 Catch:{ all -> 0x01b9 }
        r3 = "ARouter::There is no route match the path [";	 Catch:{ all -> 0x01b9 }
        r2.append(r3);	 Catch:{ all -> 0x01b9 }
        r3 = r12.getPath();	 Catch:{ all -> 0x01b9 }
        r2.append(r3);	 Catch:{ all -> 0x01b9 }
        r3 = "], in group [";	 Catch:{ all -> 0x01b9 }
        r2.append(r3);	 Catch:{ all -> 0x01b9 }
        r12 = r12.getGroup();	 Catch:{ all -> 0x01b9 }
        r2.append(r12);	 Catch:{ all -> 0x01b9 }
        r12 = "]";	 Catch:{ all -> 0x01b9 }
        r2.append(r12);	 Catch:{ all -> 0x01b9 }
        r12 = r2.toString();	 Catch:{ all -> 0x01b9 }
        r1.<init>(r12);	 Catch:{ all -> 0x01b9 }
        throw r1;	 Catch:{ all -> 0x01b9 }
    L_0x00dc:
        r5 = r1.getDestination();	 Catch:{ all -> 0x01b9 }
        r12.setDestination(r5);	 Catch:{ all -> 0x01b9 }
        r5 = r1.getType();	 Catch:{ all -> 0x01b9 }
        r12.setType(r5);	 Catch:{ all -> 0x01b9 }
        r5 = r1.getPriority();	 Catch:{ all -> 0x01b9 }
        r12.setPriority(r5);	 Catch:{ all -> 0x01b9 }
        r5 = r1.getExtra();	 Catch:{ all -> 0x01b9 }
        r12.setExtra(r5);	 Catch:{ all -> 0x01b9 }
        r5 = r12.getUri();	 Catch:{ all -> 0x01b9 }
        if (r5 == 0) goto L_0x0159;	 Catch:{ all -> 0x01b9 }
    L_0x00fe:
        r6 = com.alibaba.android.arouter.utils.TextUtils.splitQueryParameters(r5);	 Catch:{ all -> 0x01b9 }
        r7 = r1.getParamsType();	 Catch:{ all -> 0x01b9 }
        r8 = com.alibaba.android.arouter.utils.MapUtils.isNotEmpty(r7);	 Catch:{ all -> 0x01b9 }
        if (r8 == 0) goto L_0x0150;	 Catch:{ all -> 0x01b9 }
    L_0x010c:
        r8 = r7.entrySet();	 Catch:{ all -> 0x01b9 }
        r8 = r8.iterator();	 Catch:{ all -> 0x01b9 }
    L_0x0114:
        r9 = r8.hasNext();	 Catch:{ all -> 0x01b9 }
        if (r9 == 0) goto L_0x013a;	 Catch:{ all -> 0x01b9 }
    L_0x011a:
        r9 = r8.next();	 Catch:{ all -> 0x01b9 }
        r9 = (java.util.Map.Entry) r9;	 Catch:{ all -> 0x01b9 }
        r10 = r9.getValue();	 Catch:{ all -> 0x01b9 }
        r10 = (java.lang.Integer) r10;	 Catch:{ all -> 0x01b9 }
        r11 = r9.getKey();	 Catch:{ all -> 0x01b9 }
        r11 = (java.lang.String) r11;	 Catch:{ all -> 0x01b9 }
        r9 = r9.getKey();	 Catch:{ all -> 0x01b9 }
        r9 = r6.get(r9);	 Catch:{ all -> 0x01b9 }
        r9 = (java.lang.String) r9;	 Catch:{ all -> 0x01b9 }
        setValue(r12, r10, r11, r9);	 Catch:{ all -> 0x01b9 }
        goto L_0x0114;	 Catch:{ all -> 0x01b9 }
    L_0x013a:
        r6 = r12.getExtras();	 Catch:{ all -> 0x01b9 }
        r8 = "wmHzgD4lOj5o4241";	 Catch:{ all -> 0x01b9 }
        r7 = r7.keySet();	 Catch:{ all -> 0x01b9 }
        r9 = new java.lang.String[r4];	 Catch:{ all -> 0x01b9 }
        r7 = r7.toArray(r9);	 Catch:{ all -> 0x01b9 }
        r7 = (java.lang.String[]) r7;	 Catch:{ all -> 0x01b9 }
        r6.putStringArray(r8, r7);	 Catch:{ all -> 0x01b9 }
    L_0x0150:
        r6 = "NTeRQWvye18AkPd6G";	 Catch:{ all -> 0x01b9 }
        r5 = r5.toString();	 Catch:{ all -> 0x01b9 }
        r12.withString(r6, r5);	 Catch:{ all -> 0x01b9 }
    L_0x0159:
        r5 = com.alibaba.android.arouter.core.LogisticsCenter.AnonymousClass1.$SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType;	 Catch:{ all -> 0x01b9 }
        r6 = r1.getType();	 Catch:{ all -> 0x01b9 }
        r6 = r6.ordinal();	 Catch:{ all -> 0x01b9 }
        r5 = r5[r6];	 Catch:{ all -> 0x01b9 }
        if (r5 == r2) goto L_0x016e;	 Catch:{ all -> 0x01b9 }
    L_0x0167:
        if (r5 == r3) goto L_0x016a;	 Catch:{ all -> 0x01b9 }
    L_0x0169:
        goto L_0x01b7;	 Catch:{ all -> 0x01b9 }
    L_0x016a:
        r12.greenChannel();	 Catch:{ all -> 0x01b9 }
        goto L_0x01b7;	 Catch:{ all -> 0x01b9 }
    L_0x016e:
        r1 = r1.getDestination();	 Catch:{ all -> 0x01b9 }
        r2 = com.alibaba.android.arouter.core.Warehouse.providers;	 Catch:{ all -> 0x01b9 }
        r2 = r2.get(r1);	 Catch:{ all -> 0x01b9 }
        r2 = (com.alibaba.android.arouter.facade.template.IProvider) r2;	 Catch:{ all -> 0x01b9 }
        if (r2 != 0) goto L_0x01b1;
    L_0x017c:
        r2 = new java.lang.Class[r4];	 Catch:{ Exception -> 0x0195 }
        r2 = r1.getConstructor(r2);	 Catch:{ Exception -> 0x0195 }
        r3 = new java.lang.Object[r4];	 Catch:{ Exception -> 0x0195 }
        r2 = r2.newInstance(r3);	 Catch:{ Exception -> 0x0195 }
        r2 = (com.alibaba.android.arouter.facade.template.IProvider) r2;	 Catch:{ Exception -> 0x0195 }
        r3 = mContext;	 Catch:{ Exception -> 0x0195 }
        r2.init(r3);	 Catch:{ Exception -> 0x0195 }
        r3 = com.alibaba.android.arouter.core.Warehouse.providers;	 Catch:{ Exception -> 0x0195 }
        r3.put(r1, r2);	 Catch:{ Exception -> 0x0195 }
        goto L_0x01b1;
    L_0x0195:
        r12 = move-exception;
        r1 = new com.alibaba.android.arouter.exception.HandlerException;	 Catch:{ all -> 0x01b9 }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x01b9 }
        r2.<init>();	 Catch:{ all -> 0x01b9 }
        r3 = "Init provider failed! ";	 Catch:{ all -> 0x01b9 }
        r2.append(r3);	 Catch:{ all -> 0x01b9 }
        r12 = r12.getMessage();	 Catch:{ all -> 0x01b9 }
        r2.append(r12);	 Catch:{ all -> 0x01b9 }
        r12 = r2.toString();	 Catch:{ all -> 0x01b9 }
        r1.<init>(r12);	 Catch:{ all -> 0x01b9 }
        throw r1;	 Catch:{ all -> 0x01b9 }
    L_0x01b1:
        r12.setProvider(r2);	 Catch:{ all -> 0x01b9 }
        r12.greenChannel();	 Catch:{ all -> 0x01b9 }
    L_0x01b7:
        monitor-exit(r0);
        return;
    L_0x01b9:
        r12 = move-exception;
        goto L_0x01c3;
    L_0x01bb:
        r12 = new com.alibaba.android.arouter.exception.NoRouteFoundException;	 Catch:{ all -> 0x01b9 }
        r1 = "ARouter::No postcard!";	 Catch:{ all -> 0x01b9 }
        r12.<init>(r1);	 Catch:{ all -> 0x01b9 }
        throw r12;	 Catch:{ all -> 0x01b9 }
    L_0x01c3:
        monitor-exit(r0);
        goto L_0x01c6;
    L_0x01c5:
        throw r12;
    L_0x01c6:
        goto L_0x01c5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.arouter.core.LogisticsCenter.completion(com.alibaba.android.arouter.facade.Postcard):void");
    }

    private static void setValue(Postcard postcard, Integer num, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                if (num != null) {
                    try {
                        if (num.intValue() == TypeKind.BOOLEAN.ordinal()) {
                            postcard.withBoolean(str, Boolean.parseBoolean(str2));
                            return;
                        } else if (num.intValue() == TypeKind.BYTE.ordinal()) {
                            postcard.withByte(str, Byte.valueOf(str2).byteValue());
                            return;
                        } else if (num.intValue() == TypeKind.SHORT.ordinal()) {
                            postcard.withShort(str, Short.valueOf(str2).shortValue());
                            return;
                        } else if (num.intValue() == TypeKind.INT.ordinal()) {
                            postcard.withInt(str, Integer.valueOf(str2).intValue());
                            return;
                        } else if (num.intValue() == TypeKind.LONG.ordinal()) {
                            postcard.withLong(str, Long.valueOf(str2).longValue());
                            return;
                        } else if (num.intValue() == TypeKind.FLOAT.ordinal()) {
                            postcard.withFloat(str, Float.valueOf(str2).floatValue());
                            return;
                        } else if (num.intValue() == TypeKind.DOUBLE.ordinal()) {
                            postcard.withDouble(str, Double.valueOf(str2).doubleValue());
                            return;
                        } else if (num.intValue() == TypeKind.STRING.ordinal()) {
                            postcard.withString(str, str2);
                            return;
                        } else if (num.intValue() != TypeKind.PARCELABLE.ordinal()) {
                            if (num.intValue() == TypeKind.OBJECT.ordinal()) {
                                postcard.withString(str, str2);
                                return;
                            } else {
                                postcard.withString(str, str2);
                                return;
                            }
                        } else {
                            return;
                        }
                    } catch (Postcard postcard2) {
                        num = ARouter.logger;
                        str = new StringBuilder();
                        str.append("LogisticsCenter setValue failed! ");
                        str.append(postcard2.getMessage());
                        num.warning("ARouter::", str.toString());
                        return;
                    }
                }
                postcard2.withString(str, str2);
            }
        }
    }

    public static void suspend() {
        Warehouse.clear();
    }
}
