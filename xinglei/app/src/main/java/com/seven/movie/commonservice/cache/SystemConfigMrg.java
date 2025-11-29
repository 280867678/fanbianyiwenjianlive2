package com.seven.movie.commonservice.cache;

import com.seven.movie.commonservice.systemsetting.bean.ApkUpgrade;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/seven/movie/commonservice/cache/SystemConfigMrg;", "", "()V", "apkUpgrade", "Lcom/seven/movie/commonservice/systemsetting/bean/ApkUpgrade;", "getApkUpgrade", "()Lcom/seven/movie/commonservice/systemsetting/bean/ApkUpgrade;", "setApkUpgrade", "(Lcom/seven/movie/commonservice/systemsetting/bean/ApkUpgrade;)V", "<set-?>", "", "isSystemStartup", "()Z", "isUserDataInit", "systemStartupFinish", "", "userDataInitFinish", "CommonService_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class SystemConfigMrg {
    public static final SystemConfigMrg INSTANCE = new SystemConfigMrg();
    @Nullable
    private static ApkUpgrade apkUpgrade;
    private static boolean isSystemStartup;
    private static boolean isUserDataInit;

    private SystemConfigMrg() {
    }

    public final boolean isSystemStartup() {
        return isSystemStartup;
    }

    public final boolean isUserDataInit() {
        return isUserDataInit;
    }

    public final void systemStartupFinish() {
        isSystemStartup = true;
    }

    public final void userDataInitFinish() {
        isUserDataInit = true;
    }

    @Nullable
    public final ApkUpgrade getApkUpgrade() {
        return apkUpgrade;
    }

    public final void setApkUpgrade(@Nullable ApkUpgrade apkUpgrade2) {
        apkUpgrade = apkUpgrade2;
    }
}
