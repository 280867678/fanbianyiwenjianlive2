package com.slzhibo.library.utils.litepal.crud;

import com.slzhibo.library.utils.litepal.exceptions.LitePalSupportException;
import java.lang.reflect.InvocationTargetException;

class DynamicExecutor {
    private DynamicExecutor() {
    }

    static Object send(Object obj, String str, Object[] objArr, Class<?> cls, Class<?>[] clsArr) throws SecurityException, IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        if (objArr == null) {
            try {
                objArr = new Object[0];
            } catch (Object obj2) {
                throw new LitePalSupportException(LitePalSupportException.noSuchMethodException(cls.getSimpleName(), str), obj2);
            }
        }
        if (clsArr == null) {
            clsArr = new Class[0];
        }
        clsArr = cls.getDeclaredMethod(str, clsArr);
        clsArr.setAccessible(true);
        return clsArr.invoke(obj2, objArr);
    }

    static void set(Object obj, String str, Object obj2, Class<?> cls) throws SecurityException, IllegalArgumentException, IllegalAccessException, NoSuchFieldException {
        str = cls.getDeclaredField(str);
        str.setAccessible(true);
        str.set(obj, obj2);
    }

    static void setField(java.lang.Object r1, java.lang.String r2, java.lang.Object r3, java.lang.Class<?> r4) throws java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.IllegalAccessException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = com.slzhibo.library.utils.litepal.crud.LitePalSupport.class;
        if (r4 == r0) goto L_0x0014;
    L_0x0004:
        r0 = java.lang.Object.class;
        if (r4 == r0) goto L_0x0014;
    L_0x0008:
        set(r1, r2, r3, r4);	 Catch:{ NoSuchFieldException -> 0x000c }
        goto L_0x0013;
    L_0x000c:
        r4 = r4.getSuperclass();
        setField(r1, r2, r3, r4);
    L_0x0013:
        return;
    L_0x0014:
        r1 = new com.slzhibo.library.utils.litepal.exceptions.LitePalSupportException;
        r3 = r4.getSimpleName();
        r2 = com.slzhibo.library.utils.litepal.exceptions.LitePalSupportException.noSuchFieldExceptioin(r3, r2);
        r1.<init>(r2);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.litepal.crud.DynamicExecutor.setField(java.lang.Object, java.lang.String, java.lang.Object, java.lang.Class):void");
    }

    static java.lang.Object getField(java.lang.Object r2, java.lang.String r3, java.lang.Class<?> r4) throws java.lang.IllegalArgumentException, java.lang.IllegalAccessException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = com.slzhibo.library.utils.litepal.crud.LitePalSupport.class;
        if (r4 == r0) goto L_0x001e;
    L_0x0004:
        r0 = java.lang.Object.class;
        if (r4 == r0) goto L_0x001e;
    L_0x0008:
        r0 = r4.getDeclaredField(r3);	 Catch:{ NoSuchFieldException -> 0x0015 }
        r1 = 1;	 Catch:{ NoSuchFieldException -> 0x0015 }
        r0.setAccessible(r1);	 Catch:{ NoSuchFieldException -> 0x0015 }
        r2 = r0.get(r2);	 Catch:{ NoSuchFieldException -> 0x0015 }
        return r2;
    L_0x0015:
        r4 = r4.getSuperclass();
        r2 = getField(r2, r3, r4);
        return r2;
    L_0x001e:
        r2 = new com.slzhibo.library.utils.litepal.exceptions.LitePalSupportException;
        r4 = r4.getSimpleName();
        r3 = com.slzhibo.library.utils.litepal.exceptions.LitePalSupportException.noSuchFieldExceptioin(r4, r3);
        r2.<init>(r3);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.litepal.crud.DynamicExecutor.getField(java.lang.Object, java.lang.String, java.lang.Class):java.lang.Object");
    }
}
