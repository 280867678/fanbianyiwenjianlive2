package pub.devrel.easypermissions;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Size;
import android.support.p001v4.app.ActivityCompat;
import android.support.p001v4.content.ContextCompat;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import p535i.p536a.p537a.AfterPermissionGranted;
import p535i.p536a.p537a.PermissionRequest;

/* loaded from: classes2.dex */
public class EasyPermissions {

    /* loaded from: classes2.dex */
    public interface PermissionCallbacks extends ActivityCompat.OnRequestPermissionsResultCallback {
        /* renamed from: a */
        void mo23a(int i, @NonNull List<String> list);

        /* renamed from: b */
        void mo22b(int i, @NonNull List<String> list);
    }

    /* renamed from: pub.devrel.easypermissions.EasyPermissions$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6418a {
        /* renamed from: a */
        void m21a(int i);

        /* renamed from: b */
        void m20b(int i);
    }

    /* renamed from: a */
    public static boolean m28a(@NonNull Context context, @Size(min = 1) @NonNull String... strArr) {
        if (Build.VERSION.SDK_INT < 23) {
            Log.w("EasyPermissions", "hasPermissions: API version < M, returning true by default");
            return true;
        } else if (context != null) {
            for (String str : strArr) {
                if (ContextCompat.checkSelfPermission(context, str) != 0) {
                    return false;
                }
            }
            return true;
        } else {
            throw new IllegalArgumentException("Can't check permissions for null context");
        }
    }

    /* renamed from: a */
    public static void m29a(@NonNull Activity activity, @NonNull String str, int i, @Size(min = 1) @NonNull String... strArr) {
        PermissionRequest.C6275b bVar = new PermissionRequest.C6275b(activity, i, strArr);
        bVar.m149a(str);
        m27a(bVar.m150a());
    }

    /* renamed from: a */
    public static void m27a(PermissionRequest bVar) {
        if (m28a(bVar.m157a().mo138a(), bVar.m155c())) {
            m24a(bVar.m157a().m140b(), bVar.m152f(), bVar.m155c());
        } else {
            bVar.m157a().m142a(bVar.m153e(), bVar.m154d(), bVar.m156b(), bVar.m151g(), bVar.m152f(), bVar.m155c());
        }
    }

    /* renamed from: a */
    public static void m30a(int i, @NonNull String[] strArr, @NonNull int[] iArr, @NonNull Object... objArr) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            String str = strArr[i2];
            if (iArr[i2] == 0) {
                arrayList.add(str);
            } else {
                arrayList2.add(str);
            }
        }
        for (Object obj : objArr) {
            if (!arrayList.isEmpty() && (obj instanceof PermissionCallbacks)) {
                ((PermissionCallbacks) obj).mo22b(i, arrayList);
            }
            if (!arrayList2.isEmpty() && (obj instanceof PermissionCallbacks)) {
                ((PermissionCallbacks) obj).mo23a(i, arrayList2);
            }
            if (!arrayList.isEmpty() && arrayList2.isEmpty()) {
                m25a(obj, i);
            }
        }
    }

    /* renamed from: a */
    public static void m24a(@NonNull Object obj, int i, @NonNull String[] strArr) {
        int[] iArr = new int[strArr.length];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            iArr[i2] = 0;
        }
        m30a(i, strArr, iArr, obj);
    }

    /* renamed from: a */
    public static void m25a(@NonNull Object obj, int i) {
        Method[] declaredMethods;
        Class<?> cls = obj.getClass();
        if (m26a(obj)) {
            cls = cls.getSuperclass();
        }
        while (cls != null) {
            for (Method method : cls.getDeclaredMethods()) {
                AfterPermissionGranted aVar = (AfterPermissionGranted) method.getAnnotation(AfterPermissionGranted.class);
                if (aVar != null && aVar.value() == i) {
                    if (method.getParameterTypes().length <= 0) {
                        try {
                            if (!method.isAccessible()) {
                                method.setAccessible(true);
                            }
                            method.invoke(obj, new Object[0]);
                        } catch (IllegalAccessException e) {
                            Log.e("EasyPermissions", "runDefaultMethod:IllegalAccessException", e);
                        } catch (InvocationTargetException e2) {
                            Log.e("EasyPermissions", "runDefaultMethod:InvocationTargetException", e2);
                        }
                    } else {
                        throw new RuntimeException("Cannot execute method " + method.getName() + " because it is non-void method and/or has input parameters.");
                    }
                }
            }
            cls = cls.getSuperclass();
        }
    }

    /* renamed from: a */
    public static boolean m26a(@NonNull Object obj) {
        if (!obj.getClass().getSimpleName().endsWith("_")) {
            return false;
        }
        try {
            return Class.forName("org.androidannotations.api.view.HasViews").isInstance(obj);
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
