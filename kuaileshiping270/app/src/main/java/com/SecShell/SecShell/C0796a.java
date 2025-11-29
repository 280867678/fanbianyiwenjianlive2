package com.SecShell.SecShell;

import android.os.Build;
import androidx.multidex.MultiDexExtractor;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.zip.ZipFile;

/* renamed from: com.SecShell.SecShell.a */
/* loaded from: classes2.dex */
public class C0796a {

    /* renamed from: a */
    private static ArrayList<DexFile> f85a = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.SecShell.SecShell.a$a */
    /* loaded from: classes2.dex */
    public static final class C0797a {
        /* renamed from: a */
        static /* synthetic */ void m1035a(ClassLoader classLoader, List list, File file) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException {
            try {
                int[] iArr = new int[0];
                m1033b(classLoader, list, file);
            } catch (Exception ex1) {
                throw ex1;
            }
        }

        /* renamed from: a */
        private static Object[] m1034a(Object obj, ArrayList<File> arrayList, File file) throws IllegalAccessException, InvocationTargetException, NoSuchMethodException {
            try {
                int[] iArr = new int[0];
                return (Object[]) C0796a.m1042a(obj, "makeDexElements", new Class[]{ArrayList.class, File.class}).invoke(obj, arrayList, file);
            } catch (Exception ex1) {
                throw ex1;
            }
        }

        /* renamed from: b */
        private static void m1033b(ClassLoader classLoader, List<File> list, File file) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException {
            try {
                int[] iArr = new int[0];
                Object obj = C0796a.m1043a((Object) classLoader, "pathList").get(classLoader);
                C0796a.m1041a(obj, "dexElements", m1034a(obj, new ArrayList(list), file));
            } catch (Exception ex1) {
                throw ex1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.SecShell.SecShell.a$b */
    /* loaded from: classes2.dex */
    public static final class C0798b {
        /* renamed from: a */
        static /* synthetic */ void m1032a(ClassLoader classLoader, List list, File file) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException {
            try {
                int[] iArr = new int[0];
                m1030b(classLoader, list, file);
            } catch (Exception ex1) {
                throw ex1;
            }
        }

        /* renamed from: a */
        static /* synthetic */ Object[] m1031a(Object obj, ArrayList arrayList, File file, ArrayList arrayList2) throws IllegalAccessException, InvocationTargetException, NoSuchMethodException {
            try {
                int[] iArr = new int[0];
                return m1029b(obj, arrayList, file, arrayList2);
            } catch (Exception ex1) {
                throw ex1;
            }
        }

        /* renamed from: b */
        private static void m1030b(ClassLoader classLoader, List<File> list, File file) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException {
            IOException[] iOExceptionArr;
            try {
                int[] iArr = new int[0];
                Object obj = C0796a.m1043a((Object) classLoader, "pathList").get(classLoader);
                ArrayList arrayList = new ArrayList();
                C0796a.m1040a(obj, "dexElements", m1029b(obj, new ArrayList(list), file, arrayList), Build.VERSION.SDK_INT < 28);
                if (arrayList.size() > 0) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        IOException iOException = (IOException) it.next();
                    }
                    Field a = C0796a.m1043a(obj, "dexElementsSuppressedExceptions");
                    IOException[] iOExceptionArr2 = (IOException[]) a.get(obj);
                    if (iOExceptionArr2 == null) {
                        iOExceptionArr = (IOException[]) arrayList.toArray(new IOException[arrayList.size()]);
                    } else {
                        IOException[] iOExceptionArr3 = new IOException[arrayList.size() + iOExceptionArr2.length];
                        arrayList.toArray(iOExceptionArr3);
                        System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, arrayList.size(), iOExceptionArr2.length);
                        iOExceptionArr = iOExceptionArr3;
                    }
                    a.set(obj, iOExceptionArr);
                }
            } catch (Exception ex1) {
                throw ex1;
            }
        }

        /* renamed from: b */
        private static Object[] m1029b(Object obj, ArrayList<File> arrayList, File file, ArrayList<IOException> arrayList2) throws IllegalAccessException, InvocationTargetException, NoSuchMethodException {
            Method method;
            try {
                int[] iArr = new int[0];
                try {
                    method = C0796a.m1042a(obj, "makeDexElements", new Class[]{ArrayList.class, File.class, ArrayList.class});
                } catch (Exception unused) {
                    method = null;
                }
                if (method == null) {
                    try {
                        method = C0796a.m1042a(obj, "makePathElements", new Class[]{List.class, File.class, List.class});
                    } catch (Exception unused2) {
                    }
                }
                return (Object[]) method.invoke(obj, arrayList, file, arrayList2);
            } catch (Exception ex1) {
                throw ex1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.SecShell.SecShell.a$c */
    /* loaded from: classes2.dex */
    public static final class C0799c {
        /* renamed from: a */
        static /* synthetic */ void m1028a(ClassLoader classLoader, List list) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, IOException {
            try {
                int[] iArr = new int[0];
                m1027b(classLoader, list);
            } catch (Exception ex1) {
                throw ex1;
            }
        }

        /* renamed from: b */
        private static void m1027b(ClassLoader classLoader, List<File> list) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, IOException {
            try {
                int[] iArr = new int[0];
                int size = list.size();
                Field a = C0796a.m1043a((Object) classLoader, "path");
                StringBuilder sb = new StringBuilder((String) a.get(classLoader));
                String[] strArr = new String[size];
                File[] fileArr = new File[size];
                ZipFile[] zipFileArr = new ZipFile[size];
                DexFile[] dexFileArr = new DexFile[size];
                ListIterator<File> listIterator = list.listIterator();
                while (listIterator.hasNext()) {
                    File next = listIterator.next();
                    String absolutePath = next.getAbsolutePath();
                    sb.append(':');
                    sb.append(absolutePath);
                    int previousIndex = listIterator.previousIndex();
                    strArr[previousIndex] = absolutePath;
                    fileArr[previousIndex] = next;
                    zipFileArr[previousIndex] = new ZipFile(next);
                    dexFileArr[previousIndex] = DexFile.loadDex(absolutePath, absolutePath.replace(".jar", MultiDexExtractor.DEX_SUFFIX), 0);
                }
                a.set(classLoader, sb.toString());
                C0796a.m1041a(classLoader, "mPaths", strArr);
                C0796a.m1041a(classLoader, "mFiles", fileArr);
                C0796a.m1041a(classLoader, "mZips", zipFileArr);
                C0796a.m1041a(classLoader, "mDexs", dexFileArr);
            } catch (Exception ex1) {
                throw ex1;
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ Field m1043a(Object obj, String str) throws NoSuchFieldException {
        try {
            int[] iArr = new int[0];
            return m1039b(obj, str);
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    /* renamed from: a */
    static /* synthetic */ Method m1042a(Object obj, String str, Class[] clsArr) throws NoSuchMethodException {
        try {
            int[] iArr = new int[0];
            return m1038b(obj, str, (Class<?>[]) clsArr);
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    /* renamed from: a */
    private static void m1048a(ClassLoader classLoader, File file, List<File> list, boolean z) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException, IOException {
        try {
            int[] iArr = new int[0];
            if (list.isEmpty()) {
                return;
            }
            if (!z || (!Build.VERSION.RELEASE.equals("P") && Build.VERSION.SDK_INT < 28)) {
                int i = Build.VERSION.SDK_INT;
                if (i >= 19) {
                    C0798b.m1032a(classLoader, list, file);
                } else if (i >= 14) {
                    C0797a.m1035a(classLoader, list, file);
                } else {
                    C0799c.m1028a(classLoader, list);
                }
            } else {
                m1047a(classLoader, list.get(0).getAbsolutePath());
            }
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    /* renamed from: a */
    private static void m1047a(ClassLoader classLoader, String str) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException {
        IOException[] iOExceptionArr;
        try {
            int[] iArr = new int[0];
            Object obj = m1039b(classLoader, "pathList").get(classLoader);
            ArrayList arrayList = new ArrayList();
            m1036b(obj, "dexElements", C0794H.m1069e(obj, arrayList, str), false);
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    IOException iOException = (IOException) it.next();
                }
                Field b = m1039b(obj, "dexElementsSuppressedExceptions");
                IOException[] iOExceptionArr2 = (IOException[]) b.get(obj);
                if (iOExceptionArr2 == null) {
                    iOExceptionArr = (IOException[]) arrayList.toArray(new IOException[arrayList.size()]);
                } else {
                    IOException[] iOExceptionArr3 = new IOException[arrayList.size() + iOExceptionArr2.length];
                    arrayList.toArray(iOExceptionArr3);
                    System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, arrayList.size(), iOExceptionArr2.length);
                    iOExceptionArr = iOExceptionArr3;
                }
                b.set(obj, iOExceptionArr);
            }
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    /* renamed from: a */
    public static void m1046a(ClassLoader classLoader, String str, String str2) {
        try {
            int[] iArr = new int[0];
            m1045a(classLoader, str, str2, true);
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    /* renamed from: a */
    public static void m1045a(ClassLoader classLoader, String str, String str2, boolean z) {
        try {
            int[] iArr = new int[0];
            try {
                m1048a(classLoader, new File(str2), Arrays.asList(new File(str)), z);
            } catch (Exception unused) {
            }
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    /* renamed from: a */
    public static void m1044a(Object obj) {
        Object[] objArr;
        try {
            int[] iArr = new int[0];
            try {
                ArrayList arrayList = new ArrayList();
                Field b = m1039b(obj, "dexElements");
                for (Object obj2 : (Object[]) b.get(obj)) {
                    DexFile dexFile = (DexFile) m1039b(obj2, "dexFile").get(obj2);
                    if (dexFile != null) {
                        arrayList.add(new File(dexFile.getName()));
                        f85a.add(dexFile);
                    }
                }
                b.set(obj, C0798b.m1031a(obj, arrayList, null, new ArrayList()));
            } catch (Exception unused) {
            }
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m1041a(Object obj, String str, Object[] objArr) throws NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
        try {
            int[] iArr = new int[0];
            m1037b(obj, str, objArr);
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m1040a(Object obj, String str, Object[] objArr, boolean z) throws NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
        try {
            int[] iArr = new int[0];
            m1036b(obj, str, objArr, z);
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:8:0x000a in {1, 5, 7, 13, 14, 15, 17} preds:[]
        	at jadx.core.dex.visitors.blocks.BlockProcessor.calcImmediateDominators(BlockProcessor.java:281)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:233)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:50)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: b */
    private static java.lang.reflect.Field m1039b(java.lang.Object r6, java.lang.String r7) throws java.lang.NoSuchFieldException {
        /*
            r0 = 0
            int[] r0 = new int[r0]     // Catch: java.lang.Throwable -> L5 java.lang.Exception -> L7
            goto L9
        L5:
            r0 = move-exception
            throw r0
        L7:
            r0 = move-exception
            throw r0
        L9:
            goto Ld
            android.os.Debug.resetThreadAllocCount()
        Ld:
            java.lang.Class r0 = r6.getClass()
        L11:
            if (r0 == 0) goto L27
            java.lang.reflect.Field r1 = r0.getDeclaredField(r7)     // Catch: java.lang.NoSuchFieldException -> L22
            boolean r2 = r1.isAccessible()     // Catch: java.lang.NoSuchFieldException -> L22
            if (r2 != 0) goto L21
            r2 = 1
            r1.setAccessible(r2)     // Catch: java.lang.NoSuchFieldException -> L22
        L21:
            return r1
        L22:
            java.lang.Class r0 = r0.getSuperclass()
            goto L11
        L27:
            java.lang.NoSuchFieldException r0 = new java.lang.NoSuchFieldException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Field "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = " not found in "
            r1.append(r7)
            java.lang.Class r6 = r6.getClass()
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            r0.<init>(r6)
            throw r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.SecShell.SecShell.C0796a.m1039b(java.lang.Object, java.lang.String):java.lang.reflect.Field");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:8:0x000a in {1, 5, 7, 13, 14, 15, 17} preds:[]
        	at jadx.core.dex.visitors.blocks.BlockProcessor.calcImmediateDominators(BlockProcessor.java:281)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:233)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:50)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: b */
    private static java.lang.reflect.Method m1038b(java.lang.Object r6, java.lang.String r7, java.lang.Class<?>... r8) throws java.lang.NoSuchMethodException {
        /*
            r0 = 0
            int[] r0 = new int[r0]     // Catch: java.lang.Throwable -> L5 java.lang.Exception -> L7
            goto L9
        L5:
            r0 = move-exception
            throw r0
        L7:
            r0 = move-exception
            throw r0
        L9:
            goto Ld
            android.os.Debug.startMethodTracing()
        Ld:
            java.lang.Class r0 = r6.getClass()
        L11:
            if (r0 == 0) goto L27
            java.lang.reflect.Method r1 = r0.getDeclaredMethod(r7, r8)     // Catch: java.lang.NoSuchMethodException -> L22
            boolean r2 = r1.isAccessible()     // Catch: java.lang.NoSuchMethodException -> L22
            if (r2 != 0) goto L21
            r2 = 1
            r1.setAccessible(r2)     // Catch: java.lang.NoSuchMethodException -> L22
        L21:
            return r1
        L22:
            java.lang.Class r0 = r0.getSuperclass()
            goto L11
        L27:
            java.lang.NoSuchMethodException r0 = new java.lang.NoSuchMethodException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Method "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = " with parameters "
            r1.append(r7)
            java.util.List r7 = java.util.Arrays.asList(r8)
            r1.append(r7)
            java.lang.String r7 = " not found in "
            r1.append(r7)
            java.lang.Class r6 = r6.getClass()
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            r0.<init>(r6)
            throw r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.SecShell.SecShell.C0796a.m1038b(java.lang.Object, java.lang.String, java.lang.Class[]):java.lang.reflect.Method");
    }

    /* renamed from: b */
    private static void m1037b(Object obj, String str, Object[] objArr) throws NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
        try {
            int[] iArr = new int[0];
            m1036b(obj, str, objArr, true);
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    /* renamed from: b */
    private static void m1036b(Object obj, String str, Object[] objArr, boolean z) throws NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
        try {
            int[] iArr = new int[0];
            Field b = m1039b(obj, str);
            Object[] objArr2 = (Object[]) b.get(obj);
            Object[] objArr3 = (Object[]) Array.newInstance(objArr2.getClass().getComponentType(), objArr2.length + objArr.length);
            if (z) {
                System.arraycopy(objArr2, 0, objArr3, objArr.length, objArr2.length);
                System.arraycopy(objArr, 0, objArr3, 0, objArr.length);
            } else {
                System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
                System.arraycopy(objArr, 0, objArr3, objArr2.length, objArr.length);
            }
            b.set(obj, objArr3);
        } catch (Exception ex1) {
            throw ex1;
        }
    }
}
