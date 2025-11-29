package com.android.p331dx;

import com.android.p331dx.dex.DexOptions;
import com.android.p331dx.dex.code.RopTranslator;
import com.android.p331dx.dex.file.ClassDefItem;
import com.android.p331dx.dex.file.DexFile;
import com.android.p331dx.dex.file.EncodedField;
import com.android.p331dx.dex.file.EncodedMethod;
import com.android.p331dx.rop.code.RopMethod;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.StdTypeList;
import com.lody.virtual.remote.VParceledListSlice;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.io.Writer;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;

/* renamed from: com.android.dx.DexMaker */
/* loaded from: classes.dex */
public final class DexMaker {

    /* renamed from: a */
    public static boolean f9208a;

    /* renamed from: b */
    public static boolean f9209b;

    /* renamed from: c */
    public final Map<TypeId<?>, TypeDeclaration> f9210c = new LinkedHashMap();

    /* renamed from: d */
    public ClassLoader f9211d;

    /* renamed from: e */
    public DexFile f9212e;

    /* renamed from: f */
    public boolean f9213f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.dx.DexMaker$FieldDeclaration */
    /* loaded from: classes.dex */
    public static class FieldDeclaration {

        /* renamed from: a */
        public final FieldId<?, ?> f9214a;

        /* renamed from: b */
        public final int f9215b;

        /* renamed from: c */
        public final Object f9216c;

        public FieldDeclaration(FieldId<?, ?> fieldId, int i, Object obj) {
            if ((i & 8) != 0 || obj == null) {
                this.f9214a = fieldId;
                this.f9215b = i;
                this.f9216c = obj;
                return;
            }
            throw new IllegalArgumentException("instance fields may not have a value");
        }

        /* renamed from: b */
        public EncodedField m35074b() {
            return new EncodedField(this.f9214a.f9233e, this.f9215b);
        }

        /* renamed from: a */
        public boolean m35076a() {
            return (this.f9215b & 8) != 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.dx.DexMaker$MethodDeclaration */
    /* loaded from: classes.dex */
    public static class MethodDeclaration {

        /* renamed from: a */
        public final MethodId<?, ?> f9217a;

        /* renamed from: b */
        public final int f9218b;

        /* renamed from: c */
        public final Code f9219c = new Code(this);

        public MethodDeclaration(MethodId<?, ?> methodId, int i) {
            this.f9217a = methodId;
            this.f9218b = i;
        }

        /* renamed from: b */
        public boolean m35070b() {
            return (this.f9218b & 8) != 0;
        }

        /* renamed from: a */
        public boolean m35073a() {
            return (this.f9218b & 65546) != 0;
        }

        /* renamed from: a */
        public EncodedMethod m35071a(DexOptions dexOptions) {
            return new EncodedMethod(this.f9217a.f9250f, this.f9218b, RopTranslator.m34397a(new RopMethod(this.f9219c.m35089e(), 0), 1, null, this.f9219c.m35095c(), dexOptions), StdTypeList.f10859c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.dx.DexMaker$TypeDeclaration */
    /* loaded from: classes.dex */
    public static class TypeDeclaration {

        /* renamed from: a */
        public final TypeId<?> f9220a;

        /* renamed from: b */
        public boolean f9221b;

        /* renamed from: c */
        public int f9222c;

        /* renamed from: d */
        public TypeId<?> f9223d;

        /* renamed from: e */
        public String f9224e;

        /* renamed from: f */
        public TypeList f9225f;

        /* renamed from: g */
        public ClassDefItem f9226g;

        /* renamed from: h */
        public final Map<FieldId, FieldDeclaration> f9227h = new LinkedHashMap();

        /* renamed from: i */
        public final Map<MethodId, MethodDeclaration> f9228i = new LinkedHashMap();

        public TypeDeclaration(TypeId<?> typeId) {
            this.f9220a = typeId;
        }

        /* renamed from: a */
        public ClassDefItem m35069a() {
            if (this.f9221b) {
                DexOptions dexOptions = new DexOptions();
                dexOptions.f9589b = 13;
                CstType cstType = this.f9220a.f9265o;
                if (this.f9226g == null) {
                    this.f9226g = new ClassDefItem(cstType, this.f9222c, this.f9223d.f9265o, this.f9225f.f9267b, new CstString(this.f9224e));
                    for (MethodDeclaration methodDeclaration : this.f9228i.values()) {
                        EncodedMethod a = methodDeclaration.m35071a(dexOptions);
                        if (methodDeclaration.m35073a()) {
                            this.f9226g.m34300a(a);
                        } else {
                            this.f9226g.m34294b(a);
                        }
                    }
                    for (FieldDeclaration fieldDeclaration : this.f9227h.values()) {
                        EncodedField b = fieldDeclaration.m35074b();
                        if (fieldDeclaration.m35076a()) {
                            this.f9226g.m34301a(b, Constants.m35087a(fieldDeclaration.f9216c));
                        } else {
                            this.f9226g.m34302a(b);
                        }
                    }
                }
                return this.f9226g;
            }
            throw new IllegalStateException("Undeclared type " + this.f9220a + " declares members: " + this.f9227h.keySet() + " " + this.f9228i.keySet());
        }
    }

    /* renamed from: a */
    public TypeDeclaration m35083a(TypeId<?> typeId) {
        TypeDeclaration typeDeclaration = this.f9210c.get(typeId);
        if (typeDeclaration != null) {
            return typeDeclaration;
        }
        TypeDeclaration typeDeclaration2 = new TypeDeclaration(typeId);
        this.f9210c.put(typeId, typeDeclaration2);
        return typeDeclaration2;
    }

    /* renamed from: b */
    public ClassLoader m35077b(ClassLoader classLoader, File file, String str) {
        File file2 = new File(file, str);
        if (file2.exists()) {
            return m35080a(file2, file, classLoader);
        }
        return null;
    }

    /* renamed from: a */
    public void m35082a(TypeId<?> typeId, String str, int i, TypeId<?> typeId2, TypeId<?>... typeIdArr) {
        TypeDeclaration a = m35083a(typeId);
        if ((i & (-5138)) != 0) {
            throw new IllegalArgumentException("Unexpected flag: " + Integer.toHexString(i));
        } else if (!a.f9221b) {
            a.f9221b = true;
            a.f9222c = i;
            a.f9223d = typeId2;
            a.f9224e = str;
            a.f9225f = new TypeList(typeIdArr);
        } else {
            throw new IllegalStateException("already declared: " + typeId);
        }
    }

    /* renamed from: a */
    public Code m35084a(MethodId<?, ?> methodId, int i) {
        TypeDeclaration a = m35083a(methodId.f9245a);
        if (a.f9228i.containsKey(methodId)) {
            throw new IllegalStateException("already declared: " + methodId);
        } else if ((i & (-4224)) == 0) {
            if ((i & 32) != 0) {
                i = (i & (-33)) | VParceledListSlice.MAX_FIRST_IPC_SIZE;
            }
            if (methodId.m35052a() || methodId.m35050b()) {
                i |= 65536;
            }
            MethodDeclaration methodDeclaration = new MethodDeclaration(methodId, i);
            a.f9228i.put(methodId, methodDeclaration);
            return methodDeclaration.f9219c;
        } else {
            throw new IllegalArgumentException("Unexpected flag: " + Integer.toHexString(i));
        }
    }

    /* renamed from: a */
    public void m35085a(FieldId<?, ?> fieldId, int i, Object obj) {
        TypeDeclaration a = m35083a(fieldId.f9229a);
        if (a.f9227h.containsKey(fieldId)) {
            throw new IllegalStateException("already declared: " + fieldId);
        } else if ((i & (-4320)) != 0) {
            throw new IllegalArgumentException("Unexpected flag: " + Integer.toHexString(i));
        } else if ((i & 8) != 0 || obj == null) {
            a.f9227h.put(fieldId, new FieldDeclaration(fieldId, i, obj));
        } else {
            throw new IllegalArgumentException("staticValue is non-null, but field is not static");
        }
    }

    /* renamed from: a */
    public byte[] m35086a() {
        if (this.f9212e == null) {
            DexOptions dexOptions = new DexOptions();
            dexOptions.f9589b = 13;
            this.f9212e = new DexFile(dexOptions);
        }
        for (TypeDeclaration typeDeclaration : this.f9210c.values()) {
            this.f9212e.m34246a(typeDeclaration.m35069a());
        }
        try {
            return this.f9212e.m34244a((Writer) null, false);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public final ClassLoader m35080a(File file, File file2, ClassLoader classLoader) {
        try {
            try {
                boolean z = this.f9211d != null;
                if (classLoader == null) {
                    classLoader = this.f9211d != null ? this.f9211d : null;
                }
                Class<?> cls = Class.forName("dalvik.system.BaseDexClassLoader");
                if (z && !cls.isAssignableFrom(classLoader.getClass())) {
                    if (!classLoader.getClass().getName().equals("java.lang.BootClassLoader") && !f9209b) {
                        PrintStream printStream = System.err;
                        printStream.println("Cannot share classloader as shared classloader '" + classLoader + "' is not a subclass of '" + cls + "'");
                        f9209b = true;
                    }
                    z = false;
                }
                if (this.f9213f) {
                    try {
                        if (!z) {
                            return (ClassLoader) cls.getConstructor(String.class, File.class, String.class, ClassLoader.class, Boolean.TYPE).newInstance(file.getPath(), file2.getAbsoluteFile(), null, classLoader, true);
                        }
                        classLoader.getClass().getMethod("addDexPath", String.class, Boolean.TYPE).invoke(classLoader, file.getPath(), true);
                        return classLoader;
                    } catch (InvocationTargetException e) {
                        if (!(e.getCause() instanceof SecurityException)) {
                            throw e;
                        } else if (!f9208a) {
                            PrintStream printStream2 = System.err;
                            printStream2.println("Cannot allow to call blacklisted super methods. This might break spying on system classes." + e.getCause());
                            f9208a = true;
                        }
                    }
                }
                if (!z) {
                    return (ClassLoader) Class.forName("dalvik.system.DexClassLoader").getConstructor(String.class, String.class, String.class, ClassLoader.class).newInstance(file.getPath(), file2.getAbsolutePath(), null, classLoader);
                }
                classLoader.getClass().getMethod("addDexPath", String.class).invoke(classLoader, file.getPath());
                return classLoader;
            } catch (InvocationTargetException e2) {
                throw new RuntimeException(e2.getCause());
            }
        } catch (ClassNotFoundException e3) {
            throw new UnsupportedOperationException("load() requires a Dalvik VM", e3);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (InstantiationException unused2) {
            throw new AssertionError();
        } catch (NoSuchMethodException unused3) {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    public ClassLoader m35078a(ClassLoader classLoader, File file, String str) throws IOException {
        if (file == null) {
            String property = System.getProperty("dexmaker.dexcache");
            if (property != null) {
                file = new File(property);
            } else {
                file = new AppDataDirGuesser().m35140b();
                if (file == null) {
                    throw new IllegalArgumentException("dexcache == null (and no default could be found; consider setting the 'dexmaker.dexcache' system property)");
                }
            }
        }
        File file2 = new File(file, str);
        if (file2.exists()) {
            try {
                m35081a(file2);
            } catch (Throwable unused) {
            }
        }
        File parentFile = file2.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        file2.createNewFile();
        JarOutputStream jarOutputStream = new JarOutputStream(new FileOutputStream(file2));
        JarEntry jarEntry = new JarEntry("classes.dex");
        byte[] a = m35086a();
        jarEntry.setSize(a.length);
        jarOutputStream.putNextEntry(jarEntry);
        jarOutputStream.write(a);
        jarOutputStream.closeEntry();
        jarOutputStream.close();
        return m35080a(file2, file, classLoader);
    }

    /* renamed from: a */
    public void m35081a(File file) {
        file.delete();
        File file2 = new File(file.getParent(), "/oat/");
        File file3 = new File(file2, "/arm/");
        File file4 = new File(file2, "/arm64/");
        if (file2.exists()) {
            String replaceAll = file.getName().replaceAll(".jar", "");
            m35079a(file2, replaceAll);
            m35079a(file3, replaceAll);
            m35079a(file4, replaceAll);
        }
    }

    /* renamed from: a */
    public final void m35079a(File file, String str) {
        File[] listFiles;
        if (file.exists() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (file2.isFile() && file2.getName().startsWith(str)) {
                    file2.delete();
                }
            }
        }
    }
}
