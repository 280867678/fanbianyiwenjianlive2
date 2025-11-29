package com.amap.api.p215b.p216a;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.p215b.p216a.C2256ay;
import com.amap.api.p215b.p216a.C2258az;
import dalvik.system.DexFile;
import java.io.File;
import java.util.List;

/* compiled from: DexFileManager.java */
/* renamed from: com.amap.api.b.a.au */
/* loaded from: classes.dex */
public class C2249au {

    /* compiled from: DexFileManager.java */
    /* renamed from: com.amap.api.b.a.au$a */
    /* loaded from: classes.dex */
    public static class C2251a {
        /* renamed from: a */
        public static void m13555a(C2236aj ajVar, C2256ay ayVar, String str) {
            ajVar.m13617a(ayVar, str);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public static C2256ay m13554a(C2236aj ajVar, String str) {
            List b = ajVar.m13606b(C2256ay.m13528b(str), C2256ay.class);
            if (b == null || b.size() <= 0) {
                return null;
            }
            return (C2256ay) b.get(0);
        }

        /* renamed from: a */
        public static List<C2256ay> m13553a(C2236aj ajVar, String str, String str2) {
            return ajVar.m13606b(C2256ay.m13527b(str, str2), C2256ay.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m13561a(String str) {
        return str + ".o";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m13563a(Context context, String str, String str2) {
        String v = C2357m.m13165v(context);
        return C2364p.m13130b(str + str2 + v) + ".jar";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static String m13558b(Context context, String str, String str2) {
        return m13564a(context, m13563a(context, str, str2));
    }

    /* renamed from: a */
    public static String m13564a(Context context, String str) {
        return m13571a(context) + File.separator + str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m13571a(Context context) {
        return context.getFilesDir().getAbsolutePath() + File.separator + "pngex";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m13567a(Context context, C2366r rVar) {
        try {
            C2258az.C2260a a = C2258az.m13510b().m13511a(rVar);
            if (a != null && a.f11077a) {
                synchronized (a) {
                    a.wait();
                }
            }
            a.f11078b = true;
            String b = m13558b(context, rVar.m13116a(), rVar.m13112b());
            if (!TextUtils.isEmpty(b)) {
                File file = new File(b);
                File parentFile = file.getParentFile();
                if (file.exists()) {
                    String a2 = m13564a(context, m13561a(file.getName()));
                    DexFile loadDex = DexFile.loadDex(b, a2, 0);
                    if (loadDex != null) {
                        loadDex.close();
                        m13565a(context, file, a2, rVar);
                    }
                    a.f11078b = false;
                } else if (parentFile != null && parentFile.exists()) {
                    m13556c(context, rVar.m13116a(), rVar.m13112b());
                }
            }
        } catch (Throwable th) {
            C2261ba.m13494a(th, "BaseLoader", "getInstanceByThread()");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m13559b(Context context, String str) {
        C2236aj ajVar = new C2236aj(context, C2253aw.m13546c());
        List<C2256ay> a = C2251a.m13553a(ajVar, str, "copy");
        C2261ba.m13493a(a);
        if (a != null) {
            if (a.size() > 1) {
                int size = a.size();
                for (int i = 1; i < size; i++) {
                    m13557c(context, ajVar, a.get(i).m13533a());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m13568a(Context context, C2236aj ajVar, String str) {
        m13557c(context, ajVar, m13561a(str));
        m13557c(context, ajVar, str);
    }

    /* renamed from: c */
    static void m13556c(final Context context, final String str, final String str2) {
        try {
            C2258az.m13510b().m13513a().submit(new Runnable() { // from class: com.amap.api.b.a.au.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C2236aj ajVar = new C2236aj(context, C2253aw.m13546c());
                        List<C2256ay> b = ajVar.m13606b(C2256ay.m13532a(str), C2256ay.class);
                        if (b != null && b.size() > 0) {
                            for (C2256ay ayVar : b) {
                                if (!str2.equalsIgnoreCase(ayVar.m13524d())) {
                                    C2249au.m13557c(context, ajVar, ayVar.m13533a());
                                }
                            }
                        }
                    } catch (Throwable th) {
                        C2261ba.m13494a(th, "FileManager", "clearUnSuitableV");
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m13562a(C2236aj ajVar, Context context, String str) {
        List<C2256ay> a = C2251a.m13553a(ajVar, str, "used");
        if (a != null && a.size() > 0) {
            for (C2256ay ayVar : a) {
                if (ayVar != null && ayVar.m13526c().equals(str)) {
                    m13568a(context, ajVar, ayVar.m13533a());
                    List b = ajVar.m13606b(C2256ay.m13531a(str, ayVar.m13523e()), C2256ay.class);
                    if (b != null && b.size() > 0) {
                        C2256ay ayVar2 = (C2256ay) b.get(0);
                        ayVar2.m13525c("errorstatus");
                        C2251a.m13555a(ajVar, ayVar2, C2256ay.m13528b(ayVar2.m13533a()));
                        File file = new File(m13564a(context, ayVar2.m13533a()));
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
    static void m13569a(android.content.Context r16, com.amap.api.p215b.p216a.C2236aj r17, com.amap.api.p215b.p216a.C2366r r18, java.lang.String r19, java.lang.String r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p215b.p216a.C2249au.m13569a(android.content.Context, com.amap.api.b.a.aj, com.amap.api.b.a.r, java.lang.String, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m13570a(Context context, C2236aj ajVar, C2366r rVar) {
        List b = ajVar.m13606b(C2256ay.m13527b(rVar.m13116a(), "copy"), C2256ay.class);
        String str = null;
        if (b == null || b.size() == 0) {
            return null;
        }
        C2261ba.m13493a(b);
        for (int i = 0; i < b.size(); i++) {
            C2256ay ayVar = (C2256ay) b.get(i);
            if (C2261ba.m13504a(context, ajVar, ayVar.m13533a(), rVar)) {
                try {
                    m13569a(context, ajVar, rVar, m13564a(context, ayVar.m13533a()), ayVar.m13523e());
                    str = ayVar.m13523e();
                    break;
                } catch (Throwable th) {
                    C2261ba.m13494a(th, "FileManager", "loadAvailableD");
                }
            } else {
                m13557c(context, ajVar, ayVar.m13533a());
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m13566a(Context context, File file, C2366r rVar) {
        File parentFile = file.getParentFile();
        if (!file.exists() && parentFile != null && parentFile.exists()) {
            m13556c(context, rVar.m13116a(), rVar.m13112b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m13557c(Context context, C2236aj ajVar, String str) {
        File file = new File(m13564a(context, str));
        if (file.exists()) {
            file.delete();
        }
        ajVar.m13614a(C2256ay.m13528b(str), C2256ay.class);
    }

    /* renamed from: a */
    private static void m13565a(Context context, File file, String str, C2366r rVar) {
        C2236aj ajVar = new C2236aj(context, C2253aw.m13546c());
        C2256ay a = C2251a.m13554a(ajVar, file.getName());
        String e = a != null ? a.m13523e() : null;
        File file2 = new File(str);
        if (!TextUtils.isEmpty(e) && file2.exists()) {
            String a2 = C2364p.m13133a(str);
            String name = file2.getName();
            C2251a.m13555a(ajVar, new C2256ay.C2257a(name, a2, rVar.m13116a(), rVar.m13112b(), e).m13519a("useod").m13521a(), C2256ay.m13528b(name));
        }
    }
}
