package com.efs.sdk.base.core.p300b;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p299a.C4028a;
import com.efs.sdk.base.core.p304d.C4073b;
import com.efs.sdk.base.core.p307f.C4093f;
import com.efs.sdk.base.core.util.C4097a;
import com.efs.sdk.base.core.util.C4103b;
import com.efs.sdk.base.core.util.C4112d;
import com.efs.sdk.base.core.util.Log;
import java.io.File;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.efs.sdk.base.core.b.a */
/* loaded from: classes.dex */
public final class C4035a {

    /* renamed from: a */
    public boolean f15152a;

    /* renamed from: b */
    public boolean f15153b;

    /* renamed from: c */
    public C4038b f15154c;

    /* renamed from: d */
    public C4036a f15155d;

    /* renamed from: com.efs.sdk.base.core.b.a$a */
    /* loaded from: classes.dex */
    public static class C4036a implements Comparator<File> {
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(File file, File file2) {
            int i = ((file.lastModified() - file2.lastModified()) > 0L ? 1 : ((file.lastModified() - file2.lastModified()) == 0L ? 0 : -1));
            if (i > 0) {
                return 1;
            }
            return i == 0 ? 0 : -1;
        }
    }

    /* renamed from: com.efs.sdk.base.core.b.a$b */
    /* loaded from: classes.dex */
    public static class C4037b {

        /* renamed from: a */
        private static final C4035a f15156a = new C4035a((byte) 0);

        /* renamed from: a */
        public static /* synthetic */ C4035a m17744a() {
            return f15156a;
        }
    }

    private C4035a() {
        this.f15152a = false;
        this.f15153b = true;
        this.f15154c = new C4038b();
        this.f15155d = new C4036a();
    }

    /* synthetic */ C4035a(byte b) {
        this();
    }

    /* renamed from: a */
    public static boolean m17739a(String str) {
        try {
            long parseLong = Long.parseLong(str.substring(str.lastIndexOf("_") + 1));
            C4028a.m17721a();
            return Math.abs(C4028a.m17724b() - parseLong) >= 604800000;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: b */
    public static void m17740b(File file) {
        C4093f c4093f;
        if (!file.getName().startsWith("wa_")) {
            c4093f = C4093f.C4094a.f15276a;
            c4093f.f15274c.mo14508e();
        }
        C4103b.m17897b(file);
    }

    /* renamed from: c */
    public static void m17741c(File file) {
        C4093f c4093f;
        StringBuilder sb = new StringBuilder("file is expire: ");
        sb.append(file.getName());
        sb.append(", now is ");
        C4028a.m17721a();
        sb.append(C4028a.m17724b());
        Log.m17864i("efs.cache", sb.toString());
        if (!file.getName().startsWith("wa_")) {
            c4093f = C4093f.C4094a.f15276a;
            c4093f.f15274c.mo14507d();
        }
        C4103b.m17897b(file);
    }

    /* renamed from: a */
    public final C4073b mo14414a(File file) {
        try {
            if (!file.exists()) {
                return null;
            }
            if (m17739a(file.getName())) {
                m17741c(file);
                return null;
            }
            C4073b m17896b = C4103b.m17896b(file.getName());
            if (m17896b == null) {
                m17740b(file);
                return null;
            }
            AbstractC4042e mo14417a = this.f15154c.mo14417a(m17896b.f15245a.f15239b);
            if (mo14417a == null) {
                m17740b(file);
                return null;
            } else if (mo14417a.mo14423a(file, m17896b)) {
                return m17896b;
            } else {
                m17740b(file);
                return null;
            }
        } catch (Throwable th) {
            Log.m17874w("efs.cache", th);
            m17740b(file);
            return null;
        }
    }

    /* renamed from: a */
    public final void mo14415a() {
        String[] list;
        AbstractC4042e mo14417a;
        File m17880d = C4097a.m17880d(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (!m17880d.exists() || !m17880d.isDirectory() || (list = m17880d.list()) == null || list.length <= 0) {
            return;
        }
        for (String str : list) {
            ControllerCenter.getGlobalEnvStruct();
            if (!C4112d.m17924a(str)) {
                File file = new File(m17880d, str);
                List<File> m17899d = C4103b.m17899d(file);
                if (!m17899d.isEmpty()) {
                    for (File file2 : m17899d) {
                        if (m17739a(file2.getName())) {
                            m17741c(file2);
                        } else {
                            C4073b m17896b = C4103b.m17896b(file2.getName());
                            if (m17896b == null || (mo14417a = this.f15154c.mo14417a(m17896b.f15245a.f15239b)) == null) {
                                m17740b(file2);
                            } else {
                                mo14417a.mo14421a(file2);
                            }
                        }
                    }
                }
                C4103b.m17897b(file);
            }
        }
    }
}
