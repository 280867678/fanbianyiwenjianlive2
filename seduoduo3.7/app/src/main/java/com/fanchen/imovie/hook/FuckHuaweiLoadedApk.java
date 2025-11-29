package com.fanchen.imovie.hook;

import android.content.Context;
import android.os.Build;
import com.fanchen.imovie.util.LogUtil;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class FuckHuaweiLoadedApk {

    /* renamed from: a */
    public static final HuaWeiVerifier f12835a;

    /* loaded from: classes.dex */
    private interface HuaWeiVerifier {
        /* renamed from: a */
        void mo31550a(Context context) throws Throwable;
    }

    /* loaded from: classes.dex */
    private static class V24VerifierImpl extends BaseVerifierImpl {
        public V24VerifierImpl() {
            super();
        }

        @Override // com.fanchen.imovie.hook.FuckHuaweiLoadedApk.BaseVerifierImpl, com.fanchen.imovie.hook.FuckHuaweiLoadedApk.HuaWeiVerifier
        /* renamed from: a */
        public void mo31550a(Context context) throws Throwable {
            Object a = m31556a(context, "mWhiteList");
            if (a instanceof List) {
                ((List) a).add(context.getPackageName());
            }
        }
    }

    /* loaded from: classes.dex */
    private static class V26VerifierImpl extends BaseVerifierImpl {
        public V26VerifierImpl() {
            super();
        }

        @Override // com.fanchen.imovie.hook.FuckHuaweiLoadedApk.BaseVerifierImpl, com.fanchen.imovie.hook.FuckHuaweiLoadedApk.HuaWeiVerifier
        /* renamed from: a */
        public void mo31550a(Context context) throws Throwable {
            Object a = m31556a(context, "mWhiteListMap");
            if (a instanceof Map) {
                Map map = (Map) a;
                List list = (List) map.get(0);
                if (list == null) {
                    list = new ArrayList();
                    map.put(0, list);
                }
                list.add(context.getPackageName());
            }
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            f12835a = new V26VerifierImpl();
        } else if (i >= 24) {
            f12835a = new V24VerifierImpl();
        } else {
            f12835a = new BaseVerifierImpl();
        }
    }

    /* renamed from: a */
    public static void m31557a(Context context) {
        if (context != null) {
            try {
                if ("ContextImpl".equals(context.getClass().getSimpleName())) {
                    f12835a.mo31550a(context);
                }
            } catch (Throwable th) {
                LogUtil.m31515a(FuckHuaweiLoadedApk.class, "baseContext is " + th.toString());
                return;
            }
        }
        LogUtil.m31515a(FuckHuaweiLoadedApk.class, "baseContext is't instance of ContextImpl");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class FieldUtils {
        /* renamed from: a */
        public static Field m31553a(String str, String str2, boolean z) {
            try {
                Field declaredField = Class.forName(str).getDeclaredField(str2);
                declaredField.setAccessible(z);
                return declaredField;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        /* renamed from: a */
        public static Object m31552a(Field field, Object obj) {
            return m31551a(field, obj, true);
        }

        /* renamed from: a */
        public static Object m31551a(Field field, Object obj, boolean z) {
            try {
                field.setAccessible(z);
                return field.get(obj);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        /* renamed from: a */
        public static Object m31555a(Object obj, String str) {
            try {
                Field declaredField = obj.getClass().getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField.get(obj);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        /* renamed from: a */
        public static void m31554a(Object obj, String str, String[] strArr) {
            obj.getClass();
        }
    }

    /* loaded from: classes.dex */
    private static class BaseVerifierImpl implements HuaWeiVerifier {
        public BaseVerifierImpl() {
        }

        @Override // com.fanchen.imovie.hook.FuckHuaweiLoadedApk.HuaWeiVerifier
        /* renamed from: a */
        public void mo31550a(Context context) throws Throwable {
            Object a = m31556a(context, "mWhiteList");
            if (a instanceof String[]) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(context.getPackageName());
                Collections.addAll(arrayList, (String[]) a);
                FieldUtils.m31554a(a, "mWhiteList", (String[]) arrayList.toArray(new String[arrayList.size()]));
            }
        }

        /* renamed from: a */
        public Object m31556a(Context context, String str) throws Throwable {
            Field a;
            Object a2;
            Object a3;
            Field a4 = FieldUtils.m31553a("android.app.LoadedApk", "mReceiverResource", true);
            if (a4 == null || (a = FieldUtils.m31553a("android.app.ContextImpl", "mPackageInfo", true)) == null || (a2 = FieldUtils.m31552a(a, context)) == null || (a3 = FieldUtils.m31551a(a4, a2, true)) == null) {
                return null;
            }
            return FieldUtils.m31555a(a3, str);
        }
    }
}
