package com.amap.api.p213a.p214a;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.a.a.in */
/* loaded from: classes.dex */
public final class SoManager {

    /* renamed from: a */
    public static volatile boolean f10210a = false;

    /* renamed from: b */
    public static volatile SDKInfo f10211b;

    /* renamed from: c */
    public static List<String> f10212c;

    /* renamed from: d */
    private SoManagerCore f10213d;

    /* renamed from: a */
    private SoManagerCore m14518a(Context context) {
        if (this.f10213d == null) {
            this.f10213d = new SoManagerCore(context);
        }
        return this.f10213d;
    }

    /* renamed from: a */
    public final void m14515a(SDKInfo glVar, List<String> list) {
        if (f10212c == null) {
            f10212c = new ArrayList();
        }
        f10210a = true;
        if (list != null) {
            f10212c.addAll(list);
        }
        if (glVar != null) {
            f10211b = glVar;
        }
        SoManagerCore ioVar = this.f10213d;
        if (ioVar != null) {
            ioVar.m14513a();
        }
    }

    /* renamed from: a */
    public final boolean m14517a(Context context, SoLoaderEntity hyVar, String str, boolean z) {
        return m14514b(context, hyVar, str, z);
    }

    /* renamed from: b */
    private boolean m14514b(Context context, SoLoaderEntity hyVar, String str, boolean z) {
        SoManagerCore a;
        if (hyVar != null) {
            try {
                if (hyVar.m14608a() == null || (a = m14518a(context)) == null) {
                    return false;
                }
                return a.m14511a(context, hyVar.m14608a(), str, z);
            } catch (Throwable th) {
                FileProvider.m14588d("SoManagerCore ex " + th);
                return false;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m14516a(Context context, SoLoaderEntity hyVar, boolean z, boolean z2, String str, String str2, String str3, boolean z3) {
        try {
            SoManagerCore a = m14518a(context);
            if (a != null) {
                a.m14510a(context, hyVar.m14608a(), str3, z, z2, str, str2, z3);
            }
        } catch (Throwable th) {
            FileProvider.m14588d("SoManagerCore ex " + th);
        }
    }
}
