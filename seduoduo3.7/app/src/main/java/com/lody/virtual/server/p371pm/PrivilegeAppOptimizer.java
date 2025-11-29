package com.lody.virtual.server.p371pm;

import android.content.Intent;
import android.net.Uri;
import com.lody.virtual.client.env.Constants;
import com.lody.virtual.client.stub.VASettings;
import com.lody.virtual.p369os.VUserHandle;
import com.lody.virtual.server.p370am.VActivityManagerService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.lody.virtual.server.pm.PrivilegeAppOptimizer */
/* loaded from: classes2.dex */
public class PrivilegeAppOptimizer {
    public static final PrivilegeAppOptimizer sInstance = new PrivilegeAppOptimizer();
    public final List<String> privilegeApps = new ArrayList();

    public PrivilegeAppOptimizer() {
        Collections.addAll(this.privilegeApps, VASettings.PRIVILEGE_APPS);
    }

    public static PrivilegeAppOptimizer get() {
        return sInstance;
    }

    public static void notifyBootFinish() {
        for (String str : Constants.PRIVILEGE_APP) {
            try {
                get().performOptimize(str, 0);
            } catch (Throwable unused) {
            }
        }
    }

    private Intent specifyApp(Intent intent, String str, int i) {
        intent.putExtra("_VA_|_privilege_pkg_", str);
        intent.putExtra("_VA_|_user_id_", i);
        intent.putExtra("_VA_|_intent_", new Intent("android.intent.action.BOOT_COMPLETED"));
        return intent;
    }

    public void addPrivilegeApp(String str) {
        this.privilegeApps.add(str);
    }

    public List<String> getPrivilegeApps() {
        return Collections.unmodifiableList(this.privilegeApps);
    }

    public boolean isPrivilegeApp(String str) {
        return this.privilegeApps.contains(str);
    }

    public boolean performOptimize(String str, int i) {
        if (!isPrivilegeApp(str)) {
            return false;
        }
        VActivityManagerService vActivityManagerService = VActivityManagerService.get();
        Intent intent = new Intent("android.intent.action.BOOT_COMPLETED", (Uri) null);
        specifyApp(intent, str, i);
        vActivityManagerService.sendBroadcastAsUser(intent, new VUserHandle(i));
        return true;
    }

    public void performOptimizeAllApps() {
        for (String str : this.privilegeApps) {
            performOptimize(str, -1);
        }
    }

    public void removePrivilegeApp(String str) {
        this.privilegeApps.remove(str);
    }
}
