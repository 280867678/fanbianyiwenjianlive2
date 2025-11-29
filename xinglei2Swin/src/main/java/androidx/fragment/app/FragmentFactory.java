package androidx.fragment.app;

import androidx.annotation.NonNull;
import androidx.collection.SimpleArrayMap;
import androidx.fragment.app.Fragment.InstantiationException;

public class FragmentFactory {
    private static final SimpleArrayMap<String, Class<?>> sClassMap = new SimpleArrayMap();

    @NonNull
    private static Class<?> loadClass(@NonNull ClassLoader classLoader, @NonNull String str) throws ClassNotFoundException {
        Class<?> cls = (Class) sClassMap.get(str);
        if (cls != null) {
            return cls;
        }
        cls = Class.forName(str, false, classLoader);
        sClassMap.put(str, cls);
        return cls;
    }

    static boolean isFragmentClass(@androidx.annotation.NonNull java.lang.ClassLoader r0, @androidx.annotation.NonNull java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = loadClass(r0, r1);	 Catch:{ ClassNotFoundException -> 0x000b }
        r1 = androidx.fragment.app.Fragment.class;	 Catch:{ ClassNotFoundException -> 0x000b }
        r0 = r1.isAssignableFrom(r0);	 Catch:{ ClassNotFoundException -> 0x000b }
        return r0;
    L_0x000b:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentFactory.isFragmentClass(java.lang.ClassLoader, java.lang.String):boolean");
    }

    @NonNull
    public static Class<? extends Fragment> loadFragmentClass(@NonNull ClassLoader classLoader, @NonNull String str) {
        StringBuilder stringBuilder;
        String str2 = "Unable to instantiate fragment ";
        try {
            return loadClass(classLoader, str);
        } catch (ClassLoader classLoader2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(str);
            stringBuilder.append(": make sure class name exists");
            throw new InstantiationException(stringBuilder.toString(), classLoader2);
        } catch (ClassLoader classLoader22) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(str);
            stringBuilder.append(": make sure class is a valid subclass of Fragment");
            throw new InstantiationException(stringBuilder.toString(), classLoader22);
        }
    }

    @NonNull
    public Fragment instantiate(@NonNull ClassLoader classLoader, @NonNull String str) {
        StringBuilder stringBuilder;
        StringBuilder stringBuilder2;
        String str2 = ": make sure class name exists, is public, and has an empty constructor that is public";
        String str3 = "Unable to instantiate fragment ";
        try {
            return (Fragment) loadFragmentClass(classLoader, str).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (ClassLoader classLoader2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str3);
            stringBuilder.append(str);
            stringBuilder.append(str2);
            throw new InstantiationException(stringBuilder.toString(), classLoader2);
        } catch (ClassLoader classLoader22) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str3);
            stringBuilder.append(str);
            stringBuilder.append(str2);
            throw new InstantiationException(stringBuilder.toString(), classLoader22);
        } catch (ClassLoader classLoader222) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str3);
            stringBuilder2.append(str);
            stringBuilder2.append(": could not find Fragment constructor");
            throw new InstantiationException(stringBuilder2.toString(), classLoader222);
        } catch (ClassLoader classLoader2222) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str3);
            stringBuilder2.append(str);
            stringBuilder2.append(": calling Fragment constructor caused an exception");
            throw new InstantiationException(stringBuilder2.toString(), classLoader2222);
        }
    }
}
