package com.efs.sdk.base.core.p299b;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p298a.C4049a;
import com.efs.sdk.base.core.p303d.C4094b;
import com.efs.sdk.base.core.p306f.C4114f;
import com.efs.sdk.base.core.util.C4118a;
import com.efs.sdk.base.core.util.C4124b;
import com.efs.sdk.base.core.util.C4133d;
import com.efs.sdk.base.core.util.Log;
import java.io.File;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.efs.sdk.base.core.b.a */
/* loaded from: classes.dex */
public final class C4056a {

    /* renamed from: a */
    public boolean f15163a;

    /* renamed from: b */
    public boolean f15164b;

    /* renamed from: c */
    public C4059b f15165c;

    /* renamed from: d */
    public C4057a f15166d;

    /* renamed from: com.efs.sdk.base.core.b.a$a */
    /* loaded from: classes.dex */
    public static class C4057a implements Comparator<File> {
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
    public static class C4058b {

        /* renamed from: a */
        private static final C4056a f15167a = new C4056a((byte) 0);

        /* renamed from: a */
        public static /* synthetic */ C4056a m12672a() {
            return f15167a;
        }
    }

    private C4056a() {
        this.f15163a = false;
        this.f15164b = true;
        this.f15165c = new C4059b();
        this.f15166d = new C4057a();
    }

    /* synthetic */ C4056a(byte b) {
        this();
    }

    /* renamed from: a */
    public static boolean m12675a(String str) {
        try {
            long parseLong = Long.parseLong(str.substring(str.lastIndexOf("_") + 1));
            C4049a.m12693a();
            return Math.abs(C4049a.m12689b() - parseLong) >= 604800000;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: b */
    public static void m12674b(File file) {
        C4114f c4114f;
        if (!file.getName().startsWith("wa_")) {
            c4114f = C4114f.C4115a.f15287a;
            c4114f.f15285c.m12590e();
        }
        C4124b.m12540b(file);
    }

    /* renamed from: c */
    public static void m12673c(File file) {
        C4114f c4114f;
        StringBuilder sb = new StringBuilder("file is expire: ");
        sb.append(file.getName());
        sb.append(", now is ");
        C4049a.m12693a();
        sb.append(C4049a.m12689b());
        Log.m12571i("efs.cache", sb.toString());
        if (!file.getName().startsWith("wa_")) {
            c4114f = C4114f.C4115a.f15287a;
            c4114f.f15285c.m12591d();
        }
        C4124b.m12540b(file);
    }

    /* renamed from: a */
    public final C4094b m12676a(File file) {
        try {
            if (!file.exists()) {
                return null;
            }
            if (m12675a(file.getName())) {
                m12673c(file);
                return null;
            }
            C4094b m12539b = C4124b.m12539b(file.getName());
            if (m12539b == null) {
                m12674b(file);
                return null;
            }
            AbstractC4063e m12671a = this.f15165c.m12671a(m12539b.f15256a.f15250b);
            if (m12671a == null) {
                m12674b(file);
                return null;
            } else if (m12671a.mo12665a(file, m12539b)) {
                return m12539b;
            } else {
                m12674b(file);
                return null;
            }
        } catch (Throwable th) {
            Log.m12561w("efs.cache", th);
            m12674b(file);
            return null;
        }
    }

    /* renamed from: a */
    public final void m12677a() {
        String[] list;
        AbstractC4063e m12671a;
        File m12555d = C4118a.m12555d(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (!m12555d.exists() || !m12555d.isDirectory() || (list = m12555d.list()) == null || list.length <= 0) {
            return;
        }
        for (String str : list) {
            ControllerCenter.getGlobalEnvStruct();
            if (!C4133d.m12512a(str)) {
                File file = new File(m12555d, str);
                List<File> m12537d = C4124b.m12537d(file);
                if (!m12537d.isEmpty()) {
                    for (File file2 : m12537d) {
                        if (m12675a(file2.getName())) {
                            m12673c(file2);
                        } else {
                            C4094b m12539b = C4124b.m12539b(file2.getName());
                            if (m12539b == null || (m12671a = this.f15165c.m12671a(m12539b.f15256a.f15250b)) == null) {
                                m12674b(file2);
                            } else {
                                m12671a.mo12666a(file2);
                            }
                        }
                    }
                }
                C4124b.m12540b(file);
            }
        }
    }
}
