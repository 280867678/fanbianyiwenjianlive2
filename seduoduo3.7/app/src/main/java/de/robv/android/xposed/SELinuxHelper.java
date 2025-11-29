package de.robv.android.xposed;

import de.robv.android.xposed.services.BaseService;
import de.robv.android.xposed.services.DirectAccessService;

/* loaded from: classes2.dex */
public final class SELinuxHelper {

    /* renamed from: a */
    public static BaseService f35123a = new DirectAccessService();

    /* renamed from: a */
    public static BaseService m6121a() {
        BaseService baseService = f35123a;
        return baseService != null ? baseService : new DirectAccessService();
    }
}
