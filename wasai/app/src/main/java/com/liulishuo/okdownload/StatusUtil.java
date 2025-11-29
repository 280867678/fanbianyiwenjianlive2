package com.liulishuo.okdownload;

import com.liulishuo.okdownload.p380a.p381a.BreakpointInfo;
import com.liulishuo.okdownload.p380a.p381a.BreakpointStore;
import java.io.File;

/* renamed from: com.liulishuo.okdownload.g */
/* loaded from: classes.dex */
public class StatusUtil {

    /* compiled from: StatusUtil.java */
    /* renamed from: com.liulishuo.okdownload.g$a */
    /* loaded from: classes.dex */
    public enum EnumC3648a {
        PENDING,
        RUNNING,
        COMPLETED,
        IDLE,
        UNKNOWN
    }

    /* renamed from: a */
    public static boolean m7013a(DownloadTask cVar) {
        return m7012b(cVar) == EnumC3648a.COMPLETED;
    }

    /* renamed from: b */
    public static EnumC3648a m7012b(DownloadTask cVar) {
        BreakpointStore c = OkDownload.m7017j().m7024c();
        BreakpointInfo a = c.mo7297a(cVar.mo7037c());
        String d = cVar.mo7036d();
        File l = cVar.mo7033l();
        File m = cVar.m7052m();
        if (a != null) {
            if (!a.m7310b() && a.m7305g() <= 0) {
                return EnumC3648a.UNKNOWN;
            }
            if (m != null && m.equals(a.m7300l()) && m.exists() && a.m7306f() == a.m7305g()) {
                return EnumC3648a.COMPLETED;
            }
            if (d == null && a.m7300l() != null && a.m7300l().exists()) {
                return EnumC3648a.IDLE;
            }
            if (m != null && m.equals(a.m7300l()) && m.exists()) {
                return EnumC3648a.IDLE;
            }
        } else if (c.mo7298a() || c.mo7289c(cVar.mo7037c())) {
            return EnumC3648a.UNKNOWN;
        } else {
            if (m != null && m.exists()) {
                return EnumC3648a.COMPLETED;
            }
            String a2 = c.mo7293a(cVar.mo7035i());
            if (a2 != null && new File(l, a2).exists()) {
                return EnumC3648a.COMPLETED;
            }
        }
        return EnumC3648a.UNKNOWN;
    }
}
