package com.limit.cache.p341h;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import com.blankj.utilcode.util.C3347a0;
import com.snail.antifake.jni.EmulatorDetectUtil;
import com.umeng.analytics.pro.C6520d;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1441g;
import p423f.p426c0.C7096q;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.h.y */
/* loaded from: classes.dex */
public final class C5526y {

    /* renamed from: a */
    public static final C5527a f21069a = new C5527a(null);

    /* renamed from: com.limit.cache.h.y$a */
    /* loaded from: classes.dex */
    public static final class C5527a {
        private C5527a() {
        }

        public /* synthetic */ C5527a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final boolean mo21176a(Context context) {
            try {
                if (!C7234l.m30613a("_91tantan", "mmDev") && !C7234l.m30613a("_91tantan", "mmTest")) {
                    return EmulatorDetectUtil.m27162a(context);
                }
                return false;
            } catch (Exception e) {
                C1441g.f6854a.mo6765a(e.toString());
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
        public final String mo21177b() {
            ClipData.Item itemAt;
            CharSequence text;
            boolean m30368n0;
            try {
                Object systemService = C3347a0.m15347a().getSystemService("clipboard");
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
                            m30368n0 = C7096q.m30368n0(text, "MM_", false, 2, null);
                            if (m30368n0) {
                                String obj = text.subSequence(3, text.length()).toString();
                                C1441g.f6854a.mo6767c("系统剪贴板", obj);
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
                C1441g.f6854a.mo6767c("系统剪贴板", e.toString());
                return "";
            }
        }

        /* renamed from: c */
        public final boolean mo21178c(Context context, Class<?> cls) {
            C7234l.m30617e(context, C6520d.f24300R);
            C7234l.m30617e(cls, "activity");
            ComponentName resolveActivity = new Intent(context, cls).resolveActivity(context.getPackageManager());
            if (resolveActivity != null) {
                Object systemService = context.getSystemService("activity");
                Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                for (ActivityManager.RunningTaskInfo runningTaskInfo : ((ActivityManager) systemService).getRunningTasks(10)) {
                    if (C7234l.m30613a(runningTaskInfo.baseActivity, resolveActivity)) {
                        return true;
                    }
                }
            }
            return false;
        }

        @SuppressLint({"QueryPermissionsNeeded"})
        /* renamed from: d */
        public final boolean mo21179d(Context context) {
            C7234l.m30617e(context, C6520d.f24300R);
            List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
            C7234l.m30616d(installedPackages, "packageManager.getInstalledPackages(0)");
            int size = installedPackages.size() - 1;
            if (size >= 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    if (C7234l.m30613a(installedPackages.get(i).packageName, "com.tencent.mobileqq")) {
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
