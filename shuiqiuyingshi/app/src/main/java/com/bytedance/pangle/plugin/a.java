package com.bytedance.pangle.plugin;

import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.e.a.e;
import com.bytedance.pangle.log.ZeusLogger;
import java.io.File;

/* loaded from: classes7.dex */
public final class a implements Runnable {

    /* renamed from: a */
    private final File f964a;

    /* renamed from: b */
    private final String f965b;

    public a(String str, File file) {
        this.f964a = file;
        this.f965b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a();
    }

    public final boolean a() {
        e a2 = com.bytedance.pangle.e.a.d.a(this.f964a);
        if (a2 == null) {
            String str = this.f965b;
            ZeusPluginStateListener.postStateChange(str, 7, " read local file package info failed !!! pluginPkg = " + this.f965b + " mApkFile.exists = " + this.f964a.exists());
            StringBuilder sb = new StringBuilder("PluginInstallRunnable read local file package info failed !!! pluginPkg = ");
            sb.append(this.f965b);
            ZeusLogger.w(ZeusLogger.TAG_INSTALL, sb.toString());
            return false;
        }
        Plugin plugin = PluginManager.getInstance().getPlugin(a2.f919a);
        if (plugin == null) {
            String str2 = this.f965b;
            ZeusPluginStateListener.postStateChange(str2, 7, " plugin == null !!! pluginPkg = " + this.f965b);
            ZeusLogger.w(ZeusLogger.TAG_INSTALL, "PluginInstallRunnable cannot query valid plugin !!! packageName = " + a2.f919a);
            return false;
        }
        boolean install = plugin.install(this.f964a, a2);
        if (install) {
            ZeusPluginStateListener.postStateChange(a2.f919a, 6, new Object[0]);
        } else {
            ZeusPluginStateListener.postStateChange(a2.f919a, 7, "Internal error.");
        }
        return install;
    }
}
