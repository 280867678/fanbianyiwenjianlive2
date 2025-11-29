package com.efs.sdk.base.core.p304b;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p303a.C4122a;
import com.efs.sdk.base.core.p308d.C4167b;
import com.efs.sdk.base.core.p311f.C4187f;
import com.efs.sdk.base.core.util.C4191a;
import com.efs.sdk.base.core.util.C4197b;
import com.efs.sdk.base.core.util.C4206d;
import com.efs.sdk.base.core.util.Log;
import java.io.File;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.efs.sdk.base.core.b.a */
/* loaded from: classes.dex */
public final class C4129a {

    /* renamed from: a */
    public boolean f15336a;

    /* renamed from: b */
    public boolean f15337b;

    /* renamed from: c */
    public C4132b f15338c;

    /* renamed from: d */
    public C4130a f15339d;

    /* renamed from: com.efs.sdk.base.core.b.a$a */
    /* loaded from: classes.dex */
    public static class C4130a implements Comparator<File> {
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
    public static class C4131b {

        /* renamed from: a */
        private static final C4129a f15340a = new C4129a((byte) 0);

        /* renamed from: a */
        public static /* synthetic */ C4129a m13583a() {
            return f15340a;
        }
    }

    private C4129a() {
        this.f15336a = false;
        this.f15337b = true;
        this.f15338c = new C4132b();
        this.f15339d = new C4130a();
    }

    /* synthetic */ C4129a(byte b) {
        this();
    }

    /* renamed from: a */
    public static boolean m13586a(String str) {
        try {
            long parseLong = Long.parseLong(str.substring(str.lastIndexOf("_") + 1));
            C4122a.m13604a();
            return Math.abs(C4122a.m13600b() - parseLong) >= 604800000;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: b */
    public static void m13585b(File file) {
        C4187f c4187f;
        if (!file.getName().startsWith("wa_")) {
            c4187f = C4187f.C4188a.f15460a;
            c4187f.f15458c.m13501e();
        }
        C4197b.m13451b(file);
    }

    /* renamed from: c */
    public static void m13584c(File file) {
        C4187f c4187f;
        StringBuilder sb = new StringBuilder("file is expire: ");
        sb.append(file.getName());
        sb.append(", now is ");
        C4122a.m13604a();
        sb.append(C4122a.m13600b());
        Log.m13482i("efs.cache", sb.toString());
        if (!file.getName().startsWith("wa_")) {
            c4187f = C4187f.C4188a.f15460a;
            c4187f.f15458c.m13502d();
        }
        C4197b.m13451b(file);
    }

    /* renamed from: a */
    public final C4167b m13587a(File file) {
        try {
            if (!file.exists()) {
                return null;
            }
            if (m13586a(file.getName())) {
                m13584c(file);
                return null;
            }
            C4167b m13450b = C4197b.m13450b(file.getName());
            if (m13450b == null) {
                m13585b(file);
                return null;
            }
            AbstractC4136e m13582a = this.f15338c.m13582a(m13450b.f15429a.f15423b);
            if (m13582a == null) {
                m13585b(file);
                return null;
            } else if (m13582a.mo13576a(file, m13450b)) {
                return m13450b;
            } else {
                m13585b(file);
                return null;
            }
        } catch (Throwable th) {
            Log.m13472w("efs.cache", th);
            m13585b(file);
            return null;
        }
    }

    /* renamed from: a */
    public final void m13588a() {
        String[] list;
        AbstractC4136e m13582a;
        File m13466d = C4191a.m13466d(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (!m13466d.exists() || !m13466d.isDirectory() || (list = m13466d.list()) == null || list.length <= 0) {
            return;
        }
        for (String str : list) {
            ControllerCenter.getGlobalEnvStruct();
            if (!C4206d.m13423a(str)) {
                File file = new File(m13466d, str);
                List<File> m13448d = C4197b.m13448d(file);
                if (!m13448d.isEmpty()) {
                    for (File file2 : m13448d) {
                        if (m13586a(file2.getName())) {
                            m13584c(file2);
                        } else {
                            C4167b m13450b = C4197b.m13450b(file2.getName());
                            if (m13450b == null || (m13582a = this.f15338c.m13582a(m13450b.f15429a.f15423b)) == null) {
                                m13585b(file2);
                            } else {
                                m13582a.mo13577a(file2);
                            }
                        }
                    }
                }
                C4197b.m13451b(file);
            }
        }
    }
}
