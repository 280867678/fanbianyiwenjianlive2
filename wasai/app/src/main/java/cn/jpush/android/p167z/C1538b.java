package cn.jpush.android.p167z;

import android.util.Log;
import dalvik.system.DexClassLoader;

/* renamed from: cn.jpush.android.z.b */
/* loaded from: classes.dex */
public class C1538b extends DexClassLoader {

    /* renamed from: a */
    private ClassLoader f7341a;

    public C1538b(String str, String str2, String str3, ClassLoader classLoader) {
        super(str, str2, str3, DexClassLoader.class.getClassLoader());
        this.f7341a = classLoader;
        Log.d("PushDexClassLoader", "init jpush cl...");
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str) {
        try {
            return super.loadClass(str);
        } catch (ClassNotFoundException unused) {
            return this.f7341a.loadClass(str);
        }
    }
}
