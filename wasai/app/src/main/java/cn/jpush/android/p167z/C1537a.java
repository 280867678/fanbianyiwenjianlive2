package cn.jpush.android.p167z;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.text.TextUtils;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import java.util.Map;

/* renamed from: cn.jpush.android.z.a */
/* loaded from: classes.dex */
public class C1537a {

    /* renamed from: a */
    private String f7338a;

    /* renamed from: b */
    private Resources f7339b;

    /* renamed from: c */
    private ClassLoader f7340c;

    /* renamed from: a */
    private static PackageInfo m17496a(Context context, String str) {
        return context.getPackageManager().getPackageArchiveInfo(str, 1);
    }

    /* renamed from: a */
    public static C1537a m17497a(Context context) {
        try {
            Object dyInfo = JCoreHelper.getDyInfo(context, 2);
            Logger.m18398d("LoadedResource", "load resouce:" + dyInfo);
            if (dyInfo != null && (dyInfo instanceof Map)) {
                Map map = (Map) dyInfo;
                String str = (String) map.get("p");
                Logger.m18398d("LoadedResource", "jpush dex path:" + str);
                if (!TextUtils.isEmpty(str)) {
                    return m17495a(context, str, (String) map.get("o"), (String) map.get("l"));
                }
            }
        } catch (Throwable th) {
            Logger.m18387ww("LoadedResource", "l r failed:" + th.getMessage());
        }
        Logger.m18398d("LoadedResource", "load resource failed");
        return null;
    }

    /* renamed from: a */
    private static C1537a m17495a(Context context, String str, String str2, String str3) {
        PackageInfo a = m17496a(context, str);
        if (a != null) {
            Logger.m18398d("LoadedResource", "pkg name:" + a.packageName);
            AssetManager assetManager = (AssetManager) AssetManager.class.newInstance();
            AssetManager.class.getMethod("addAssetPath", String.class).invoke(assetManager, str);
            Resources resources = new Resources(assetManager, context.getResources().getDisplayMetrics(), context.getResources().getConfiguration());
            C1537a aVar = new C1537a();
            aVar.m17494a(resources);
            aVar.m17492a(a.packageName);
            aVar.m17493a(new C1538b(str, str2, str3, context.getClassLoader()));
            Logger.m18398d("LoadedResource", "build resource:" + str);
            return aVar;
        }
        Logger.m18398d("LoadedResource", "info is null");
        return null;
    }

    /* renamed from: a */
    public int m17491a(String str, String str2) {
        String str3 = this.f7338a + ".R$" + str;
        Logger.m18398d("LoadedResource", "resource class:" + str3 + ",fieldName:" + str2);
        try {
            return ((Integer) this.f7340c.loadClass(str3).getField(str2).get(null)).intValue();
        } catch (Throwable th) {
            Logger.m18387ww("LoadedResource", "[getResourceID] failed:" + th.getMessage());
            return 0;
        }
    }

    /* renamed from: a */
    public void m17494a(Resources resources) {
        this.f7339b = resources;
    }

    /* renamed from: a */
    public void m17493a(ClassLoader classLoader) {
        this.f7340c = classLoader;
    }

    /* renamed from: a */
    public void m17492a(String str) {
        this.f7338a = str;
    }

    /* renamed from: b */
    public Class m17490b(String str) {
        try {
            return this.f7340c.loadClass(str);
        } catch (ClassNotFoundException e) {
            Logger.m18387ww("LoadedResource", "[getClass] failed:" + e.getMessage());
            return null;
        }
    }
}
