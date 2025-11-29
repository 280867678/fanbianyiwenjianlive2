package com.taobao.sophix.p375b;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import android.util.ArrayMap;
import com.taobao.sophix.p374a.C6707b;
import com.taobao.sophix.p384e.C6749e;
import com.taobao.sophix.p384e.C6753h;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* renamed from: com.taobao.sophix.b.d */
/* loaded from: classes.dex */
public class C6731d {

    /* renamed from: a */
    private Class f26436a;

    public C6731d() {
        try {
            this.f26436a = Class.forName("android.content.res.AssetManager");
        } catch (ClassNotFoundException e) {
            throw new C6707b(82, e);
        }
    }

    /* renamed from: a */
    private Method m4820a(String str, Class<?>... clsArr) {
        try {
            return C6753h.m4736a(this.f26436a, str, clsArr);
        } catch (NoSuchMethodException e) {
            throw new C6707b(84, e);
        }
    }

    /* renamed from: a */
    private void m4824a() {
        Collection<WeakReference> values;
        if (Build.VERSION.SDK_INT >= 19) {
            Class<?> cls = Class.forName("android.app.ResourcesManager");
            Object invoke = C6753h.m4736a(cls, "getInstance", new Class[0]).invoke(null, new Object[0]);
            try {
                values = ((ArrayMap) C6753h.m4737a(cls, "mActiveResources").get(invoke)).values();
            } catch (NoSuchFieldException unused) {
                values = (Collection) C6753h.m4737a(cls, "mResourceReferences").get(invoke);
            }
        } else {
            Class cls2 = C6753h.f26491b;
            Object invoke2 = C6753h.m4736a(cls2, "currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            if (invoke2 == null) {
                Object obj = C6753h.m4737a(Application.class, "mLoadedApk").get(C6729b.f26429b);
                invoke2 = C6753h.m4737a(obj.getClass(), "mActivityThread").get(obj);
            }
            values = ((HashMap) C6753h.m4737a(cls2, "mActiveResources").get(invoke2)).values();
        }
        for (WeakReference weakReference : values) {
            Resources resources = (Resources) weakReference.get();
            if (resources != null) {
                resources.updateConfiguration(resources.getConfiguration(), resources.getDisplayMetrics());
                C6749e.m4749a("ResourceManager", "update successfully", new Object[0]);
            }
        }
    }

    /* renamed from: a */
    private void m4823a(AssetManager assetManager, Method method, String str) {
        Method m4820a = m4820a("destroy", new Class[0]);
        Method m4820a2 = m4820a("getStringBlockCount", new Class[0]);
        Method m4820a3 = m4820a("getCookieName", Integer.TYPE);
        Field m4818b = m4818b("mStringBlocks");
        ArrayList<String> arrayList = new ArrayList();
        int intValue = ((Integer) m4820a2.invoke(assetManager, new Object[0])).intValue();
        int i = 0;
        while (i < intValue) {
            i++;
            String str2 = (String) m4820a3.invoke(assetManager, Integer.valueOf(i));
            if (!str2.equals(str)) {
                arrayList.add(str2);
            }
        }
        m4820a.invoke(assetManager, new Object[0]);
        m4818b.set(assetManager, null);
        try {
            m4820a("init", new Class[0]).invoke(assetManager, new Object[0]);
        } catch (Exception unused) {
            m4820a("init", Boolean.TYPE).invoke(assetManager, Boolean.FALSE);
        }
        for (String str3 : arrayList) {
            C6749e.m4749a("ResourceManager", "add asset " + str3, new Object[0]);
            method.invoke(assetManager, str3);
        }
    }

    @TargetApi(24)
    /* renamed from: a */
    private void m4821a(String str) {
        Object obj = C6753h.m4737a(C6753h.f26490a, "mPackageInfo").get(C6729b.f26429b.getBaseContext());
        Field m4737a = C6753h.m4737a(obj.getClass(), "mSplitResDirs");
        m4737a.set(obj, m4819a((String[]) m4737a.get(obj), str));
    }

    /* renamed from: a */
    private String[] m4819a(String[] strArr, String str) {
        int length = (strArr != null ? strArr.length : 0) + 1;
        String[] strArr2 = new String[length];
        if (strArr != null) {
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        }
        strArr2[length - 1] = str;
        return strArr2;
    }

    /* renamed from: b */
    private Field m4818b(String str) {
        try {
            return C6753h.m4737a(this.f26436a, str);
        } catch (Exception e) {
            throw new C6707b(85, e);
        }
    }

    /* renamed from: a */
    public boolean m4822a(File file) {
        String path = file.getPath();
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            try {
                m4821a(path);
            } catch (Exception e) {
                throw new C6707b(121, e);
            }
        }
        AssetManager assets = C6729b.f26429b.getAssets();
        synchronized (assets) {
            Method m4820a = m4820a("addAssetPath", String.class);
            try {
                if (i <= 20) {
                    m4823a(assets, m4820a, path);
                    m4820a.invoke(assets, path);
                    m4820a("ensureStringBlocks", new Class[0]).invoke(assets, new Object[0]);
                } else {
                    m4820a.invoke(assets, path);
                }
                try {
                    m4824a();
                } catch (Exception e2) {
                    throw new C6707b(122, e2);
                }
            } catch (Exception e3) {
                throw new C6707b(123, e3);
            }
        }
        return true;
    }
}
