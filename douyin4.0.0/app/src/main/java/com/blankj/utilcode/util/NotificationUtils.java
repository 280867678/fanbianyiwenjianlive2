package com.blankj.utilcode.util;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.RequiresPermission;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.blankj.utilcode.util.C1973bg;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class NotificationUtils {

    /* renamed from: a */
    public static final int f12402a = -1000;

    /* renamed from: b */
    public static final int f12403b = 0;

    /* renamed from: c */
    public static final int f12404c = 1;

    /* renamed from: d */
    public static final int f12405d = 2;

    /* renamed from: e */
    public static final int f12406e = 3;

    /* renamed from: f */
    public static final int f12407f = 4;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Importance {
    }

    /* renamed from: a */
    public static boolean m31260a() {
        return NotificationManagerCompat.m39900a(C1973bg.m29992a()).m39894b();
    }

    /* renamed from: a */
    public static void m31257a(int i, C1973bg.AbstractC1975b<NotificationCompat.C0466d> bVar) {
        m31254a(null, i, C1891a.f12408a, bVar);
    }

    /* renamed from: a */
    public static void m31253a(String str, int i, C1973bg.AbstractC1975b<NotificationCompat.C0466d> bVar) {
        m31254a(str, i, C1891a.f12408a, bVar);
    }

    /* renamed from: a */
    public static void m31258a(int i, C1891a aVar, C1973bg.AbstractC1975b<NotificationCompat.C0466d> bVar) {
        m31254a(null, i, aVar, bVar);
    }

    /* renamed from: a */
    public static void m31254a(String str, int i, C1891a aVar, C1973bg.AbstractC1975b<NotificationCompat.C0466d> bVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            ((NotificationManager) C1973bg.m29992a().getSystemService("notification")).createNotificationChannel(aVar.m31250a());
        }
        NotificationManagerCompat a = NotificationManagerCompat.m39900a(C1973bg.m29992a());
        NotificationCompat.C0466d dVar = new NotificationCompat.C0466d(C1973bg.m29992a());
        if (Build.VERSION.SDK_INT >= 26) {
            dVar.m40171e(aVar.f12409b.getId());
        }
        bVar.mo29983a(dVar);
        a.m39896a(str, i, dVar.m40180d());
    }

    /* renamed from: a */
    public static void m31255a(String str, int i) {
        NotificationManagerCompat.m39900a(C1973bg.m29992a()).m39897a(str, i);
    }

    /* renamed from: a */
    public static void m31259a(int i) {
        NotificationManagerCompat.m39900a(C1973bg.m29992a()).m39905a(i);
    }

    /* renamed from: b */
    public static void m31251b() {
        NotificationManagerCompat.m39900a(C1973bg.m29992a()).m39906a();
    }

    @RequiresPermission("android.permission.EXPAND_STATUS_BAR")
    /* renamed from: a */
    public static void m31252a(boolean z) {
        m31256a(z ? Build.VERSION.SDK_INT <= 16 ? "expand" : "expandNotificationsPanel" : Build.VERSION.SDK_INT <= 16 ? "collapse" : "collapsePanels");
    }

    /* renamed from: a */
    private static void m31256a(String str) {
        try {
            Class.forName("android.app.StatusBarManager").getMethod(str, new Class[0]).invoke(C1973bg.m29992a().getSystemService("statusbar"), new Object[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: com.blankj.utilcode.util.NotificationUtils$a */
    /* loaded from: classes.dex */
    public static class C1891a {

        /* renamed from: a */
        public static final C1891a f12408a = new C1891a(C1973bg.m29992a().getPackageName(), C1973bg.m29992a().getPackageName(), 3);

        /* renamed from: b */
        private NotificationChannel f12409b;

        public C1891a(String str, CharSequence charSequence, int i) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f12409b = new NotificationChannel(str, charSequence, i);
            }
        }

        /* renamed from: a */
        public NotificationChannel m31250a() {
            return this.f12409b;
        }

        /* renamed from: a */
        public C1891a m31244a(boolean z) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f12409b.setBypassDnd(z);
            }
            return this;
        }

        /* renamed from: a */
        public C1891a m31245a(String str) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f12409b.setDescription(str);
            }
            return this;
        }

        /* renamed from: b */
        public C1891a m31241b(String str) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f12409b.setGroup(str);
            }
            return this;
        }

        /* renamed from: a */
        public C1891a m31249a(int i) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f12409b.setImportance(i);
            }
            return this;
        }

        /* renamed from: b */
        public C1891a m31242b(int i) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f12409b.setLightColor(i);
            }
            return this;
        }

        /* renamed from: c */
        public C1891a m31239c(int i) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f12409b.setLockscreenVisibility(i);
            }
            return this;
        }

        /* renamed from: a */
        public C1891a m31246a(CharSequence charSequence) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f12409b.setName(charSequence);
            }
            return this;
        }

        /* renamed from: b */
        public C1891a m31240b(boolean z) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f12409b.setShowBadge(z);
            }
            return this;
        }

        /* renamed from: a */
        public C1891a m31248a(Uri uri, AudioAttributes audioAttributes) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f12409b.setSound(uri, audioAttributes);
            }
            return this;
        }

        /* renamed from: a */
        public C1891a m31243a(long[] jArr) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f12409b.setVibrationPattern(jArr);
            }
            return this;
        }
    }
}
