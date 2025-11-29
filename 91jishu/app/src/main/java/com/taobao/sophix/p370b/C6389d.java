package com.taobao.sophix.p370b;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import android.util.ArrayMap;
import com.taobao.sophix.p369a.C6365b;
import com.taobao.sophix.p379e.C6407e;
import com.taobao.sophix.p379e.C6411h;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* renamed from: com.taobao.sophix.b.d */
/* loaded from: classes.dex */
public class C6389d {

    /* renamed from: a */
    private Class f25678a;

    public C6389d() {
        try {
            this.f25678a = Class.forName("android.content.res.AssetManager");
        } catch (ClassNotFoundException e) {
            throw new C6365b(82, e);
        }
    }

    /* renamed from: a */
    private Method m4691a(String str, Class<?>... clsArr) {
        try {
            return C6411h.m4607a(this.f25678a, str, clsArr);
        } catch (NoSuchMethodException e) {
            throw new C6365b(84, e);
        }
    }

    /* renamed from: a */
    private void m4695a() {
        Collection<WeakReference> values;
        if (Build.VERSION.SDK_INT >= 19) {
            Class<?> cls = Class.forName("android.app.ResourcesManager");
            Object invoke = C6411h.m4607a(cls, "getInstance", new Class[0]).invoke(null, new Object[0]);
            try {
                values = ((ArrayMap) C6411h.m4608a(cls, "mActiveResources").get(invoke)).values();
            } catch (NoSuchFieldException unused) {
                values = (Collection) C6411h.m4608a(cls, "mResourceReferences").get(invoke);
            }
        } else {
            Class cls2 = C6411h.f25733b;
            Object invoke2 = C6411h.m4607a(cls2, "currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            if (invoke2 == null) {
                Object obj = C6411h.m4608a(Application.class, "mLoadedApk").get(C6387b.f25671b);
                invoke2 = C6411h.m4608a(obj.getClass(), "mActivityThread").get(obj);
            }
            values = ((HashMap) C6411h.m4608a(cls2, "mActiveResources").get(invoke2)).values();
        }
        for (WeakReference weakReference : values) {
            Resources resources = (Resources) weakReference.get();
            if (resources != null) {
                resources.updateConfiguration(resources.getConfiguration(), resources.getDisplayMetrics());
                C6407e.m4620a("ResourceManager", "update successfully", new Object[0]);
            }
        }
    }

    /* renamed from: a */
    private void m4694a(AssetManager assetManager, Method method, String str) {
        Method m4691a = m4691a("destroy", new Class[0]);
        Method m4691a2 = m4691a("getStringBlockCount", new Class[0]);
        Method m4691a3 = m4691a("getCookieName", Integer.TYPE);
        Field m4689b = m4689b("mStringBlocks");
        ArrayList<String> arrayList = new ArrayList();
        int intValue = ((Integer) m4691a2.invoke(assetManager, new Object[0])).intValue();
        int i = 0;
        while (i < intValue) {
            i++;
            String str2 = (String) m4691a3.invoke(assetManager, Integer.valueOf(i));
            if (!str2.equals(str)) {
                arrayList.add(str2);
            }
        }
        m4691a.invoke(assetManager, new Object[0]);
        m4689b.set(assetManager, null);
        try {
            m4691a("init", new Class[0]).invoke(assetManager, new Object[0]);
        } catch (Exception unused) {
            m4691a("init", Boolean.TYPE).invoke(assetManager, Boolean.FALSE);
        }
        for (String str3 : arrayList) {
            C6407e.m4620a("ResourceManager", "add asset " + str3, new Object[0]);
            method.invoke(assetManager, str3);
        }
    }

    @TargetApi(24)
    /* renamed from: a */
    private void m4692a(String str) {
        Object obj = C6411h.m4608a(C6411h.f25732a, "mPackageInfo").get(C6387b.f25671b.getBaseContext());
        Field m4608a = C6411h.m4608a(obj.getClass(), "mSplitResDirs");
        m4608a.set(obj, m4690a((String[]) m4608a.get(obj), str));
    }

    /* renamed from: a */
    private String[] m4690a(String[] strArr, String str) {
        int length = (strArr != null ? strArr.length : 0) + 1;
        String[] strArr2 = new String[length];
        if (strArr != null) {
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        }
        strArr2[length - 1] = str;
        return strArr2;
    }

    /* renamed from: b */
    private Field m4689b(String str) {
        try {
            return C6411h.m4608a(this.f25678a, str);
        } catch (Exception e) {
            throw new C6365b(85, e);
        }
    }

    /* renamed from: a */
    public boolean m4693a(File file) {
        String path = file.getPath();
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            try {
                m4692a(path);
            } catch (Exception e) {
                throw new C6365b(121, e);
            }
        }
        AssetManager assets = C6387b.f25671b.getAssets();
        synchronized (assets) {
            Method m4691a = m4691a("addAssetPath", String.class);
            try {
                if (i <= 20) {
                    m4694a(assets, m4691a, path);
                    m4691a.invoke(assets, path);
                    m4691a("ensureStringBlocks", new Class[0]).invoke(assets, new Object[0]);
                } else {
                    m4691a.invoke(assets, path);
                }
                try {
                    m4695a();
                } catch (Exception e2) {
                    throw new C6365b(122, e2);
                }
            } catch (Exception e3) {
                throw new C6365b(123, e3);
            }
        }
        return true;
    }
}
