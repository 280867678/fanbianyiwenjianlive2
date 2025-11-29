package butterknife;

import android.app.Activity;
import android.app.Dialog;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import java.util.Map;

public final class ButterKnife {
    @VisibleForTesting
    static final Map<Class<?>, Constructor<? extends Unbinder>> BINDINGS = new LinkedHashMap();
    private static final String TAG = "ButterKnife";
    private static boolean debug;

    @androidx.annotation.UiThread
    @androidx.annotation.Nullable
    @androidx.annotation.CheckResult
    private static java.lang.reflect.Constructor<? extends butterknife.Unbinder> findBindingConstructorForClass(java.lang.Class<?> r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: butterknife.ButterKnife.findBindingConstructorForClass(java.lang.Class):java.lang.reflect.Constructor<? extends butterknife.Unbinder>
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = BINDINGS;
        r0 = r0.get(r6);
        r0 = (java.lang.reflect.Constructor) r0;
        r1 = "ButterKnife";
        if (r0 != 0) goto L_0x00b8;
        r2 = BINDINGS;
        r2 = r2.containsKey(r6);
        if (r2 == 0) goto L_0x0016;
        goto L_0x00b8;
        r0 = r6.getName();
        r2 = "android.";
        r2 = r0.startsWith(r2);
        if (r2 != 0) goto L_0x00ad;
        r2 = "java.";
        r2 = r0.startsWith(r2);
        if (r2 != 0) goto L_0x00ad;
        r2 = "androidx.";
        r2 = r0.startsWith(r2);
        if (r2 == 0) goto L_0x0034;
        goto L_0x00ad;
        r2 = r6.getClassLoader();
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r3.append(r0);
        r4 = "_ViewBinding";
        r3.append(r4);
        r3 = r3.toString();
        r2 = r2.loadClass(r3);
        r3 = 2;
        r3 = new java.lang.Class[r3];
        r4 = 0;
        r3[r4] = r6;
        r4 = 1;
        r5 = android.view.View.class;
        r3[r4] = r5;
        r2 = r2.getConstructor(r3);
        r3 = debug;
        if (r3 == 0) goto L_0x00a7;
        r3 = "HIT: Loaded binding class and constructor.";
        android.util.Log.d(r1, r3);
        goto L_0x00a7;
        r6 = move-exception;
        r1 = new java.lang.RuntimeException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Unable to find binding constructor for ";
        r2.append(r3);
        r2.append(r0);
        r0 = r2.toString();
        r1.<init>(r0, r6);
        throw r1;
        r0 = debug;
        if (r0 == 0) goto L_0x009f;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r2 = "Not found. Trying superclass ";
        r0.append(r2);
        r2 = r6.getSuperclass();
        r2 = r2.getName();
        r0.append(r2);
        r0 = r0.toString();
        android.util.Log.d(r1, r0);
        r0 = r6.getSuperclass();
        r2 = findBindingConstructorForClass(r0);
        r0 = BINDINGS;
        r0.put(r6, r2);
        return r2;
        r6 = debug;
        if (r6 == 0) goto L_0x00b6;
        r6 = "MISS: Reached framework class. Abandoning search.";
        android.util.Log.d(r1, r6);
        r6 = 0;
        return r6;
        r6 = debug;
        if (r6 == 0) goto L_0x00c1;
        r6 = "HIT: Cached in binding map.";
        android.util.Log.d(r1, r6);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: butterknife.ButterKnife.findBindingConstructorForClass(java.lang.Class):java.lang.reflect.Constructor<? extends butterknife.Unbinder>");
    }

    private ButterKnife() {
        throw new AssertionError("No instances.");
    }

    public static void setDebug(boolean z) {
        debug = z;
    }

    @UiThread
    @NonNull
    public static Unbinder bind(@NonNull Activity activity) {
        return bind((Object) activity, activity.getWindow().getDecorView());
    }

    @UiThread
    @NonNull
    public static Unbinder bind(@NonNull View view) {
        return bind((Object) view, view);
    }

    @UiThread
    @NonNull
    public static Unbinder bind(@NonNull Dialog dialog) {
        return bind((Object) dialog, dialog.getWindow().getDecorView());
    }

    @UiThread
    @NonNull
    public static Unbinder bind(@NonNull Object obj, @NonNull Activity activity) {
        return bind(obj, activity.getWindow().getDecorView());
    }

    @UiThread
    @NonNull
    public static Unbinder bind(@NonNull Object obj, @NonNull Dialog dialog) {
        return bind(obj, dialog.getWindow().getDecorView());
    }

    @UiThread
    @NonNull
    public static Unbinder bind(@NonNull Object obj, @NonNull View view) {
        String str = "Unable to invoke ";
        Class cls = obj.getClass();
        if (debug) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Looking up binding for ");
            stringBuilder.append(cls.getName());
            Log.d(TAG, stringBuilder.toString());
        }
        Constructor findBindingConstructorForClass = findBindingConstructorForClass(cls);
        if (findBindingConstructorForClass == null) {
            return Unbinder.EMPTY;
        }
        try {
            return (Unbinder) findBindingConstructorForClass.newInstance(new Object[]{obj, view});
        } catch (Object obj2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(findBindingConstructorForClass);
            throw new RuntimeException(stringBuilder.toString(), obj2);
        } catch (Object obj22) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(findBindingConstructorForClass);
            throw new RuntimeException(stringBuilder.toString(), obj22);
        } catch (Object obj222) {
            obj222 = obj222.getCause();
            if ((obj222 instanceof RuntimeException) != null) {
                throw ((RuntimeException) obj222);
            } else if ((obj222 instanceof Error) != null) {
                throw ((Error) obj222);
            } else {
                throw new RuntimeException("Unable to create binding instance.", obj222);
            }
        }
    }
}
