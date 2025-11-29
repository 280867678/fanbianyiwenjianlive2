package com.p232b;

import android.content.Context;
import android.text.TextUtils;
import com.p232b.C2517af;
import com.p232b.C2519ag;
import dalvik.system.DexFile;
import java.io.File;
import java.util.List;

/* compiled from: DexFileManager.java */
/* renamed from: com.b.aa */
/* loaded from: classes.dex */
public final class C2510aa {

    /* compiled from: DexFileManager.java */
    /* renamed from: com.b.aa$a */
    /* loaded from: classes.dex */
    public static class C2512a {
        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public static C2517af m12578a(C2674p pVar, String str) {
            List b = pVar.m11624b(C2517af.m12560b(str), C2517af.class);
            if (b == null || b.size() <= 0) {
                return null;
            }
            return (C2517af) b.get(0);
        }

        /* renamed from: a */
        public static List<C2517af> m12577a(C2674p pVar, String str, String str2) {
            return pVar.m11624b(C2517af.m12559b(str, str2), C2517af.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m12593a(Context context) {
        return context.getFilesDir().getAbsolutePath() + File.separator + "pngex";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m12591a(Context context, C2674p pVar, C2651dn dnVar) {
        List b = pVar.m11624b(C2517af.m12559b(dnVar.m11754a(), "copy"), C2517af.class);
        String str = null;
        if (b != null && b.size() != 0) {
            C2522ah.m12530a(b);
            for (int i = 0; i < b.size(); i++) {
                C2517af afVar = (C2517af) b.get(i);
                String a = afVar.m12565a();
                if (C2522ah.m12534a(pVar, a, m12587a(context, a), dnVar)) {
                    try {
                        m12590a(context, pVar, dnVar, m12587a(context, afVar.m12565a()), afVar.m12555e());
                        str = afVar.m12555e();
                        break;
                    } catch (Throwable th) {
                        C2660h.m11693a(th, "FileManager", "loadAvailableD");
                    }
                } else {
                    m12580c(context, pVar, afVar.m12565a());
                }
            }
        }
        return str;
    }

    /* renamed from: a */
    public static String m12587a(Context context, String str) {
        return m12593a(context) + File.separator + str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m12586a(Context context, String str, String str2) {
        String v = C2641dh.m11799v(context);
        return C2647dk.m11768b(str + str2 + v) + ".jar";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m12584a(String str) {
        return str + ".o";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m12592a(Context context, C2651dn dnVar) {
        try {
            C2519ag.C2521a a = C2519ag.m12542b().m12543a(dnVar);
            if (a != null && a.f12430a) {
                synchronized (a) {
                    a.wait();
                }
            }
            a.f12431b = true;
            String b = m12581b(context, dnVar.m11754a(), dnVar.m11750b());
            if (!TextUtils.isEmpty(b)) {
                File file = new File(b);
                File parentFile = file.getParentFile();
                if (file.exists()) {
                    String a2 = m12587a(context, m12584a(file.getName()));
                    DexFile loadDex = DexFile.loadDex(b, a2, 0);
                    if (loadDex != null) {
                        loadDex.close();
                        String str = null;
                        C2674p pVar = new C2674p(context, C2514ad.m12570b());
                        C2517af a3 = C2512a.m12578a(pVar, file.getName());
                        if (a3 != null) {
                            str = a3.m12555e();
                        }
                        File file2 = new File(a2);
                        if (!TextUtils.isEmpty(str) && file2.exists()) {
                            String a4 = C2647dk.m11771a(a2);
                            String name = file2.getName();
                            pVar.m11631a(new C2517af.C2518a(name, a4, dnVar.m11754a(), dnVar.m11750b(), str).m12551a("useod").m12553a(), C2517af.m12560b(name));
                        }
                    }
                    a.f12431b = false;
                } else if (parentFile != null && parentFile.exists()) {
                    m12579c(context, dnVar.m11754a(), dnVar.m11750b());
                }
            }
        } catch (Throwable th) {
            C2660h.m11693a(th, "BaseLoader", "getInstanceByThread()");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:34:0x00be
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    static void m12590a(android.content.Context r16, com.p232b.C2674p r17, com.p232b.C2651dn r18, java.lang.String r19, java.lang.String r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2510aa.m12590a(android.content.Context, com.b.p, com.b.dn, java.lang.String, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m12589a(Context context, C2674p pVar, String str) {
        m12580c(context, pVar, m12584a(str));
        m12580c(context, pVar, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m12588a(Context context, File file, C2651dn dnVar) {
        File parentFile = file.getParentFile();
        if (!file.exists() && parentFile != null && parentFile.exists()) {
            m12579c(context, dnVar.m11754a(), dnVar.m11750b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m12585a(C2674p pVar, Context context, String str) {
        List<C2517af> a = C2512a.m12577a(pVar, str, "used");
        if (a != null && a.size() > 0) {
            for (C2517af afVar : a) {
                if (afVar != null && afVar.m12558c().equals(str)) {
                    m12589a(context, pVar, afVar.m12565a());
                    List b = pVar.m11624b(C2517af.m12563a(str, afVar.m12555e()), C2517af.class);
                    if (b != null && b.size() > 0) {
                        C2517af afVar2 = (C2517af) b.get(0);
                        afVar2.m12557c("errorstatus");
                        pVar.m11631a(afVar2, C2517af.m12560b(afVar2.m12565a()));
                        File file = new File(m12587a(context, afVar2.m12565a()));
                        if (file.exists()) {
                            file.delete();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static String m12581b(Context context, String str, String str2) {
        return m12587a(context, m12586a(context, str, str2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m12582b(Context context, String str) {
        C2674p pVar = new C2674p(context, C2514ad.m12570b());
        List<C2517af> a = C2512a.m12577a(pVar, str, "copy");
        C2522ah.m12530a(a);
        if (a != null) {
            if (a.size() > 1) {
                int size = a.size();
                for (int i = 1; i < size; i++) {
                    m12580c(context, pVar, a.get(i).m12565a());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m12580c(Context context, C2674p pVar, String str) {
        File file = new File(m12587a(context, str));
        if (file.exists()) {
            file.delete();
        }
        pVar.m11630a(C2517af.m12560b(str), C2517af.class);
    }

    /* renamed from: c */
    private static void m12579c(final Context context, final String str, final String str2) {
        try {
            C2519ag.m12542b().m12545a().submit(new Runnable() { // from class: com.b.aa.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C2674p pVar = new C2674p(context, C2514ad.m12570b());
                        List<C2517af> b = pVar.m11624b(C2517af.m12564a(str), C2517af.class);
                        if (b != null && b.size() > 0) {
                            for (C2517af afVar : b) {
                                if (!str2.equalsIgnoreCase(afVar.m12556d())) {
                                    C2510aa.m12580c(context, pVar, afVar.m12565a());
                                }
                            }
                        }
                    } catch (Throwable th) {
                        C2660h.m11693a(th, "FileManager", "clearUnSuitableV");
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }
}
