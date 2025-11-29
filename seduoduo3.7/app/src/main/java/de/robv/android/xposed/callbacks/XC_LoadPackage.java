package de.robv.android.xposed.callbacks;

import android.content.pm.ApplicationInfo;
import com.swift.sandhook.xposedcompat.XposedCompat;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XCallback;

/* loaded from: classes2.dex */
public abstract class XC_LoadPackage extends XCallback implements IXposedHookLoadPackage {

    /* loaded from: classes2.dex */
    public static final class LoadPackageParam extends XCallback.Param {

        /* renamed from: b */
        public String f35157b = XposedCompat.packageName;

        /* renamed from: c */
        public String f35158c = XposedCompat.processName;

        /* renamed from: d */
        public ClassLoader f35159d = XposedCompat.classLoader;

        /* renamed from: e */
        public ApplicationInfo f35160e = XposedCompat.context.getApplicationInfo();

        /* renamed from: f */
        public boolean f35161f = XposedCompat.isFirstApplication;

        public LoadPackageParam(XposedBridge.CopyOnWriteSortedSet<XC_LoadPackage> copyOnWriteSortedSet) {
            super(copyOnWriteSortedSet);
        }
    }

    @Override // de.robv.android.xposed.callbacks.XCallback
    public void call(XCallback.Param param) throws Throwable {
        if (param instanceof LoadPackageParam) {
            mo6123a((LoadPackageParam) param);
        }
    }
}
