package com.limit.cache.p346h;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import com.blankj.utilcode.util.C3438a0;
import com.snail.antifake.jni.EmulatorDetectUtil;
import com.umeng.analytics.pro.C6889d;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1474g;
import p426f.p429c0.C7465q;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.h.d0 */
/* loaded from: classes.dex */
public final class C5655d0 {

    /* renamed from: a */
    public static final C5656a f23505a = new C5656a(null);

    /* renamed from: com.limit.cache.h.d0$a */
    /* loaded from: classes.dex */
    public static final class C5656a {
        private C5656a() {
        }

        public /* synthetic */ C5656a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final boolean m7680a(Context context) {
            try {
                if (!C7603l.m1984a("_91luo", "mmDev") && !C7603l.m1984a("_91luo", "mmTest")) {
                    return EmulatorDetectUtil.m5008a(context);
                }
                return false;
            } catch (Exception e) {
                C1474g.f6864a.m21704a(e.toString());
                return false;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x005d A[LOOP:0: B:11:0x0028->B:17:0x005d, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x005c A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x003d A[Catch: Exception -> 0x0067, TryCatch #0 {Exception -> 0x0067, blocks: (B:3:0x0004, B:5:0x0010, B:8:0x001f, B:11:0x0028, B:22:0x003d, B:25:0x0046, B:27:0x002f, B:30:0x0036, B:32:0x001b, B:33:0x005f, B:34:0x0066), top: B:2:0x0004 }] */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String m7679b() {
            ClipData.Item itemAt;
            CharSequence text;
            boolean m2216q0;
            try {
                Object systemService = C3438a0.m15386a().getSystemService("clipboard");
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.content.ClipboardManager");
                }
                ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
                int min = Math.min(primaryClip == null ? 0 : primaryClip.getItemCount(), 10);
                if (min <= 0) {
                    return "";
                }
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    if (primaryClip != null && (itemAt = primaryClip.getItemAt(i)) != null) {
                        text = itemAt.getText();
                        if (text == null) {
                            m2216q0 = C7465q.m2216q0(text, "MM_", false, 2, null);
                            if (m2216q0) {
                                String obj = text.subSequence(3, text.length()).toString();
                                C1474g.f6864a.m21702c("系统剪贴板", obj);
                                return obj;
                            }
                        }
                        if (i2 < min) {
                            return "";
                        }
                        i = i2;
                    }
                    text = null;
                    if (text == null) {
                    }
                    if (i2 < min) {
                    }
                }
            } catch (Exception e) {
                C1474g.f6864a.m21702c("系统剪贴板", e.toString());
                return "";
            }
        }

        /* renamed from: c */
        public final boolean m7678c(Context context, Class<?> cls) {
            C7603l.m1980e(context, C6889d.f27219R);
            C7603l.m1980e(cls, "activity");
            ComponentName resolveActivity = new Intent(context, cls).resolveActivity(context.getPackageManager());
            if (resolveActivity != null) {
                Object systemService = context.getSystemService("activity");
                Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                for (ActivityManager.RunningTaskInfo runningTaskInfo : ((ActivityManager) systemService).getRunningTasks(10)) {
                    if (C7603l.m1984a(runningTaskInfo.baseActivity, resolveActivity)) {
                        return true;
                    }
                }
            }
            return false;
        }

        @SuppressLint({"QueryPermissionsNeeded"})
        /* renamed from: d */
        public final boolean m7677d(Context context) {
            C7603l.m1980e(context, C6889d.f27219R);
            List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
            C7603l.m1981d(installedPackages, "packageManager.getInstalledPackages(0)");
            int size = installedPackages.size() - 1;
            if (size >= 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    if (C7603l.m1984a(installedPackages.get(i).packageName, "com.tencent.mobileqq")) {
                        return true;
                    }
                    if (i2 > size) {
                        break;
                    }
                    i = i2;
                }
            }
            return false;
        }
    }
}
