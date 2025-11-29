package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.p213a.p214a.DynamicPlugin;
import com.amap.api.p213a.p214a.LoaderFactory;
import dalvik.system.DexFile;
import java.io.File;
import java.util.List;

/* renamed from: com.amap.api.a.a.hq */
/* loaded from: classes.dex */
public class DexFileManager {

    /* compiled from: DexFileManager.java */
    /* renamed from: com.amap.api.a.a.hq$a */
    /* loaded from: classes.dex */
    public static class C2122a {
        /* renamed from: a */
        public static void m14678a(DBOperation heVar, DynamicPlugin huVar, String str) {
            heVar.m14743a(huVar, str);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public static DynamicPlugin m14677a(DBOperation heVar, String str) {
            List b = heVar.m14731b(DynamicPlugin.m14651b(str), DynamicPlugin.class);
            if (b == null || b.size() <= 0) {
                return null;
            }
            return (DynamicPlugin) b.get(0);
        }

        /* renamed from: a */
        public static List<DynamicPlugin> m14676a(DBOperation heVar, String str, String str2) {
            return heVar.m14731b(DynamicPlugin.m14650b(str, str2), DynamicPlugin.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m14684a(String str) {
        return str + ".o";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m14686a(Context context, String str, String str2) {
        String v = DeviceInfo.m14981v(context);
        return MD5.m14931b(str + str2 + v) + ".jar";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static String m14681b(Context context, String str, String str2) {
        return m14687a(context, m14686a(context, str, str2));
    }

    /* renamed from: a */
    public static String m14687a(Context context, String str) {
        return m14694a(context) + File.separator + str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m14694a(Context context) {
        return context.getFilesDir().getAbsolutePath() + File.separator + "pngex";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m14693a(Context context, SDKInfo glVar) {
        try {
            LoaderFactory.C2126a a = LoaderFactory.m14633b().m14634a(glVar);
            if (a != null && a.f10121a) {
                synchronized (a) {
                    a.wait();
                }
            }
            a.f10122b = true;
            String b = m14681b(context, glVar.m14913a(), glVar.m14909b());
            if (!TextUtils.isEmpty(b)) {
                File file = new File(b);
                File parentFile = file.getParentFile();
                if (file.exists()) {
                    String a2 = m14687a(context, m14684a(file.getName()));
                    DexFile loadDex = DexFile.loadDex(b, a2, 0);
                    if (loadDex != null) {
                        loadDex.close();
                        m14688a(context, file, a2, glVar);
                    }
                    a.f10122b = false;
                } else if (parentFile != null && parentFile.exists()) {
                    m14679c(context, glVar.m14913a(), glVar.m14909b());
                }
            }
        } catch (Throwable th) {
            C2127hw.m14617a(th, "BaseLoader", "getInstanceByThread()");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m14682b(Context context, String str) {
        DBOperation heVar = new DBOperation(context, DynamicFileDBCreator.m14673a());
        List<DynamicPlugin> a = C2122a.m14676a(heVar, str, "copy");
        C2127hw.m14616a(a);
        if (a != null) {
            if (a.size() > 1) {
                int size = a.size();
                for (int i = 1; i < size; i++) {
                    m14680c(context, heVar, a.get(i).m14656a());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m14690a(Context context, DBOperation heVar, String str) {
        m14680c(context, heVar, m14684a(str));
        m14680c(context, heVar, str);
    }

    /* renamed from: c */
    static void m14679c(final Context context, final String str, final String str2) {
        try {
            LoaderFactory.m14633b().m14636a().submit(new Runnable() { // from class: com.amap.api.a.a.hq.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        DBOperation heVar = new DBOperation(context, DynamicFileDBCreator.m14673a());
                        List<DynamicPlugin> b = heVar.m14731b(DynamicPlugin.m14655a(str), DynamicPlugin.class);
                        if (b != null && b.size() > 0) {
                            for (DynamicPlugin huVar : b) {
                                if (!str2.equalsIgnoreCase(huVar.m14647d())) {
                                    DexFileManager.m14680c(context, heVar, huVar.m14656a());
                                }
                            }
                        }
                    } catch (Throwable th) {
                        C2127hw.m14617a(th, "FileManager", "clearUnSuitableV");
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m14685a(DBOperation heVar, Context context, String str) {
        List<DynamicPlugin> a = C2122a.m14676a(heVar, str, "used");
        if (a != null && a.size() > 0) {
            for (DynamicPlugin huVar : a) {
                if (huVar != null && huVar.m14649c().equals(str)) {
                    m14690a(context, heVar, huVar.m14656a());
                    List b = heVar.m14731b(DynamicPlugin.m14654a(str, huVar.m14646e()), DynamicPlugin.class);
                    if (b != null && b.size() > 0) {
                        DynamicPlugin huVar2 = (DynamicPlugin) b.get(0);
                        huVar2.m14648c("errorstatus");
                        C2122a.m14678a(heVar, huVar2, DynamicPlugin.m14651b(huVar2.m14656a()));
                        File file = new File(m14687a(context, huVar2.m14656a()));
                        if (file.exists()) {
                            file.delete();
                        }
                    }
                }
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:35:0x00bd
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    static void m14691a(android.content.Context r16, com.amap.api.p213a.p214a.DBOperation r17, com.amap.api.p213a.p214a.SDKInfo r18, java.lang.String r19, java.lang.String r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.DexFileManager.m14691a(android.content.Context, com.amap.api.a.a.he, com.amap.api.a.a.gl, java.lang.String, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m14692a(Context context, DBOperation heVar, SDKInfo glVar) {
        List b = heVar.m14731b(DynamicPlugin.m14650b(glVar.m14913a(), "copy"), DynamicPlugin.class);
        String str = null;
        if (b == null || b.size() == 0) {
            return null;
        }
        C2127hw.m14616a(b);
        for (int i = 0; i < b.size(); i++) {
            DynamicPlugin huVar = (DynamicPlugin) b.get(i);
            if (C2127hw.m14626a(context, heVar, huVar.m14656a(), glVar)) {
                try {
                    m14691a(context, heVar, glVar, m14687a(context, huVar.m14656a()), huVar.m14646e());
                    str = huVar.m14646e();
                    break;
                } catch (Throwable th) {
                    C2127hw.m14617a(th, "FileManager", "loadAvailableD");
                }
            } else {
                m14680c(context, heVar, huVar.m14656a());
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m14689a(Context context, File file, SDKInfo glVar) {
        File parentFile = file.getParentFile();
        if (!file.exists() && parentFile != null && parentFile.exists()) {
            m14679c(context, glVar.m14913a(), glVar.m14909b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m14680c(Context context, DBOperation heVar, String str) {
        File file = new File(m14687a(context, str));
        if (file.exists()) {
            file.delete();
        }
        heVar.m14740a(DynamicPlugin.m14651b(str), DynamicPlugin.class);
    }

    /* renamed from: a */
    private static void m14688a(Context context, File file, String str, SDKInfo glVar) {
        DBOperation heVar = new DBOperation(context, DynamicFileDBCreator.m14673a());
        DynamicPlugin a = C2122a.m14677a(heVar, file.getName());
        String e = a != null ? a.m14646e() : null;
        File file2 = new File(str);
        if (!TextUtils.isEmpty(e) && file2.exists()) {
            String a2 = MD5.m14934a(str);
            String name = file2.getName();
            C2122a.m14678a(heVar, new DynamicPlugin.C2124a(name, a2, glVar.m14913a(), glVar.m14909b(), e).m14642a("useod").m14644a(), DynamicPlugin.m14651b(name));
        }
    }
}
