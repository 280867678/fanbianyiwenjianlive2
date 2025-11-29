package com.taobao.sophix.p371b;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import android.util.ArrayMap;
import com.taobao.sophix.p370a.C6338b;
import com.taobao.sophix.p380e.C6380e;
import com.taobao.sophix.p380e.C6384h;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* renamed from: com.taobao.sophix.b.d */
/* loaded from: classes.dex */
public class C6362d {

    /* renamed from: a */
    private Class f23521a;

    public C6362d() {
        try {
            this.f23521a = Class.forName("android.content.res.AssetManager");
        } catch (ClassNotFoundException e) {
            throw new C6338b(82, e);
        }
    }

    /* renamed from: a */
    private Method m27401a(String str, Class<?>... clsArr) {
        try {
            return C6384h.m27499a(this.f23521a, str, clsArr);
        } catch (NoSuchMethodException e) {
            throw new C6338b(84, e);
        }
    }

    /* renamed from: a */
    private void m27402a() {
        Collection<WeakReference> values;
        if (Build.VERSION.SDK_INT >= 19) {
            Class<?> cls = Class.forName("android.app.ResourcesManager");
            Object invoke = C6384h.m27499a(cls, "getInstance", new Class[0]).invoke(null, new Object[0]);
            try {
                values = ((ArrayMap) C6384h.m27498a(cls, "mActiveResources").get(invoke)).values();
            } catch (NoSuchFieldException unused) {
                values = (Collection) C6384h.m27498a(cls, "mResourceReferences").get(invoke);
            }
        } else {
            Class cls2 = C6384h.f23576b;
            Object invoke2 = C6384h.m27499a(cls2, "currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            if (invoke2 == null) {
                Object obj = C6384h.m27498a(Application.class, "mLoadedApk").get(C6360b.f23514b);
                invoke2 = C6384h.m27498a(obj.getClass(), "mActivityThread").get(obj);
            }
            values = ((HashMap) C6384h.m27498a(cls2, "mActiveResources").get(invoke2)).values();
        }
        for (WeakReference weakReference : values) {
            Resources resources = (Resources) weakReference.get();
            if (resources != null) {
                resources.updateConfiguration(resources.getConfiguration(), resources.getDisplayMetrics());
                C6380e.m27481a("ResourceManager", "update successfully", new Object[0]);
            }
        }
    }

    /* renamed from: a */
    private void m27403a(AssetManager assetManager, Method method, String str) {
        Method m27401a = m27401a("destroy", new Class[0]);
        Method m27401a2 = m27401a("getStringBlockCount", new Class[0]);
        Method m27401a3 = m27401a("getCookieName", Integer.TYPE);
        Field m27406b = m27406b("mStringBlocks");
        ArrayList<String> arrayList = new ArrayList();
        int intValue = ((Integer) m27401a2.invoke(assetManager, new Object[0])).intValue();
        int i = 0;
        while (i < intValue) {
            i++;
            String str2 = (String) m27401a3.invoke(assetManager, Integer.valueOf(i));
            if (!str2.equals(str)) {
                arrayList.add(str2);
            }
        }
        m27401a.invoke(assetManager, new Object[0]);
        m27406b.set(assetManager, null);
        try {
            m27401a("init", new Class[0]).invoke(assetManager, new Object[0]);
        } catch (Exception unused) {
            m27401a("init", Boolean.TYPE).invoke(assetManager, Boolean.FALSE);
        }
        for (String str3 : arrayList) {
            C6380e.m27481a("ResourceManager", "add asset " + str3, new Object[0]);
            method.invoke(assetManager, str3);
        }
    }

    @TargetApi(24)
    /* renamed from: a */
    private void m27404a(String str) {
        Object obj = C6384h.m27498a(C6384h.f23575a, "mPackageInfo").get(C6360b.f23514b.getBaseContext());
        Field m27498a = C6384h.m27498a(obj.getClass(), "mSplitResDirs");
        m27498a.set(obj, m27405a((String[]) m27498a.get(obj), str));
    }

    /* renamed from: a */
    private String[] m27405a(String[] strArr, String str) {
        int length = (strArr != null ? strArr.length : 0) + 1;
        String[] strArr2 = new String[length];
        if (strArr != null) {
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        }
        strArr2[length - 1] = str;
        return strArr2;
    }

    /* renamed from: b */
    private Field m27406b(String str) {
        try {
            return C6384h.m27498a(this.f23521a, str);
        } catch (Exception e) {
            throw new C6338b(85, e);
        }
    }

    /* renamed from: a */
    public boolean mo23329a(File file) {
        String path = file.getPath();
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            try {
                m27404a(path);
            } catch (Exception e) {
                throw new C6338b(121, e);
            }
        }
        AssetManager assets = C6360b.f23514b.getAssets();
        synchronized (assets) {
            Method m27401a = m27401a("addAssetPath", String.class);
            try {
                if (i <= 20) {
                    m27403a(assets, m27401a, path);
                    m27401a.invoke(assets, path);
                    m27401a("ensureStringBlocks", new Class[0]).invoke(assets, new Object[0]);
                } else {
                    m27401a.invoke(assets, path);
                }
                try {
                    m27402a();
                } catch (Exception e2) {
                    throw new C6338b(122, e2);
                }
            } catch (Exception e3) {
                throw new C6338b(123, e3);
            }
        }
        return true;
    }
}
