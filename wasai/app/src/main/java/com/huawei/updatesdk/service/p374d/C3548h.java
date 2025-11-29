package com.huawei.updatesdk.service.p374d;

import android.content.Context;
import android.os.storage.StorageVolume;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.p353a.p363b.p364a.C3504a;
import java.io.File;
import java.lang.reflect.Method;

/* renamed from: com.huawei.updatesdk.service.d.h */
/* loaded from: classes.dex */
public class C3548h {

    /* renamed from: a */
    private static String[] f16592a;

    /* renamed from: a */
    public static String[] m7487a() {
        if (f16592a == null) {
            f16592a = m7486a(C3504a.m7692a().m7690b());
        }
        return (String[]) f16592a.clone();
    }

    /* renamed from: a */
    private static String[] m7486a(Context context) {
        String b = m7484b(context);
        return new String[]{b + File.separator + "Android" + File.separator + "data" + File.separator + context.getPackageName() + File.separator + "files"};
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:11|(6:27|13|17|31|18|(1:25)(2:34|24))|16|17|31|18|(2:22|36)(1:35)|25) */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
        com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7780a("StorageManage", "can not invoke method:getPath", r5);
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String m7484b(android.content.Context r10) {
        /*
            java.lang.String r0 = "storage"
            java.lang.Object r10 = r10.getSystemService(r0)
            android.os.storage.StorageManager r10 = (android.os.storage.StorageManager) r10
            r0 = 0
            android.os.storage.StorageVolume[] r1 = new android.os.storage.StorageVolume[r0]
            java.lang.Class[] r2 = new java.lang.Class[r0]     // Catch: InvocationTargetException -> 0x0024, IllegalAccessException -> 0x0026, NoSuchMethodException -> 0x0028
            java.lang.Class<android.os.storage.StorageManager> r3 = android.os.storage.StorageManager.class
            java.lang.String r4 = "getVolumeList"
            java.lang.reflect.Method r2 = r3.getMethod(r4, r2)     // Catch: InvocationTargetException -> 0x0024, IllegalAccessException -> 0x0026, NoSuchMethodException -> 0x0028
            r3 = 1
            r2.setAccessible(r3)     // Catch: InvocationTargetException -> 0x0024, IllegalAccessException -> 0x0026, NoSuchMethodException -> 0x0028
            java.lang.Object[] r3 = new java.lang.Object[r0]     // Catch: InvocationTargetException -> 0x0024, IllegalAccessException -> 0x0026, NoSuchMethodException -> 0x0028
            java.lang.Object r10 = r2.invoke(r10, r3)     // Catch: InvocationTargetException -> 0x0024, IllegalAccessException -> 0x0026, NoSuchMethodException -> 0x0028
            android.os.storage.StorageVolume[] r10 = (android.os.storage.StorageVolume[]) r10     // Catch: InvocationTargetException -> 0x0024, IllegalAccessException -> 0x0026, NoSuchMethodException -> 0x0028
            android.os.storage.StorageVolume[] r10 = (android.os.storage.StorageVolume[]) r10     // Catch: InvocationTargetException -> 0x0024, IllegalAccessException -> 0x0026, NoSuchMethodException -> 0x0028
            goto L_0x0031
        L_0x0024:
            r10 = move-exception
            goto L_0x0029
        L_0x0026:
            r10 = move-exception
            goto L_0x0029
        L_0x0028:
            r10 = move-exception
        L_0x0029:
            java.lang.String r2 = "StorageManage"
            java.lang.String r3 = "can not find method:getVolumeList"
            com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7780a(r2, r3, r10)
            r10 = r1
        L_0x0031:
            if (r10 == 0) goto L_0x0082
            int r1 = r10.length
            if (r1 <= 0) goto L_0x0082
            java.lang.reflect.Method r1 = m7485b()
            java.lang.reflect.Method r2 = m7483c()
            int r3 = r10.length
            r4 = 0
        L_0x0040:
            if (r4 >= r3) goto L_0x0082
            r5 = r10[r4]
            if (r1 == 0) goto L_0x005d
            java.lang.Object[] r6 = new java.lang.Object[r0]     // Catch: InvocationTargetException -> 0x0053, IllegalAccessException -> 0x0055
            java.lang.Object r6 = r1.invoke(r5, r6)     // Catch: InvocationTargetException -> 0x0053, IllegalAccessException -> 0x0055
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: InvocationTargetException -> 0x0053, IllegalAccessException -> 0x0055
            boolean r6 = r6.booleanValue()     // Catch: InvocationTargetException -> 0x0053, IllegalAccessException -> 0x0055
            goto L_0x005e
        L_0x0053:
            r6 = move-exception
            goto L_0x0056
        L_0x0055:
            r6 = move-exception
        L_0x0056:
            java.lang.String r7 = "StorageManage"
            java.lang.String r8 = "can not invoke method:getVolumeList"
            com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7780a(r7, r8, r6)
        L_0x005d:
            r6 = 0
        L_0x005e:
            java.lang.String r7 = ""
            java.lang.Object[] r8 = new java.lang.Object[r0]     // Catch: InvocationTargetException -> 0x0069, IllegalAccessException -> 0x006b
            java.lang.Object r5 = r2.invoke(r5, r8)     // Catch: InvocationTargetException -> 0x0069, IllegalAccessException -> 0x006b
            java.lang.String r5 = (java.lang.String) r5     // Catch: InvocationTargetException -> 0x0069, IllegalAccessException -> 0x006b
            goto L_0x0074
        L_0x0069:
            r5 = move-exception
            goto L_0x006c
        L_0x006b:
            r5 = move-exception
        L_0x006c:
            java.lang.String r8 = "StorageManage"
            java.lang.String r9 = "can not invoke method:getPath"
            com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7780a(r8, r9, r5)
            r5 = r7
        L_0x0074:
            if (r6 != 0) goto L_0x007f
            java.lang.String r6 = "usb"
            boolean r6 = r5.contains(r6)
            if (r6 != 0) goto L_0x007f
            return r5
        L_0x007f:
            int r4 = r4 + 1
            goto L_0x0040
        L_0x0082:
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.updatesdk.service.p374d.C3548h.m7484b(android.content.Context):java.lang.String");
    }

    /* renamed from: b */
    private static Method m7485b() {
        Method method = null;
        try {
            method = StorageVolume.class.getMethod("isRemovable", new Class[0]);
            method.setAccessible(true);
            return method;
        } catch (Exception e) {
            C3484a.m7780a("StorageManage", "can not find method:isRemovable", e);
            return method;
        }
    }

    /* renamed from: c */
    private static Method m7483c() {
        Method method = null;
        try {
            method = StorageVolume.class.getMethod("getPath", new Class[0]);
            method.setAccessible(true);
            return method;
        } catch (Exception e) {
            C3484a.m7780a("StorageManage", "can not find method:getPath", e);
            return method;
        }
    }
}
