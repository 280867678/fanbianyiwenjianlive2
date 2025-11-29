package com.blankj.utilcode.util;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.RequiresPermission;
import androidx.core.app.NotificationCompat;
import androidx.core.app.p;
import com.blankj.utilcode.util.g1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class NotificationUtils {

    /* renamed from: a  reason: collision with root package name */
    public static final int f3499a = -1000;

    /* renamed from: b  reason: collision with root package name */
    public static final int f3500b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f3501c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f3502d = 2;
    public static final int e = 3;
    public static final int f = 4;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Importance {
    }

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: b  reason: collision with root package name */
        public static final a f3503b = new a(g1.a().getPackageName(), g1.a().getPackageName(), 3);

        /* renamed from: a  reason: collision with root package name */
        private NotificationChannel f3504a;

        public a(String str, CharSequence charSequence, int i) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f3504a = new NotificationChannel(str, charSequence, i);
            }
        }

        public a b(String str) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f3504a.setGroup(str);
            }
            return this;
        }

        public a c(int i) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f3504a.setLockscreenVisibility(i);
            }
            return this;
        }

        public NotificationChannel a() {
            return this.f3504a;
        }

        public a a(boolean z) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f3504a.setBypassDnd(z);
            }
            return this;
        }

        public a b(int i) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f3504a.setLightColor(i);
            }
            return this;
        }

        public a a(String str) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f3504a.setDescription(str);
            }
            return this;
        }

        public a b(boolean z) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f3504a.setShowBadge(z);
            }
            return this;
        }

        public a a(int i) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f3504a.setImportance(i);
            }
            return this;
        }

        public a a(CharSequence charSequence) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f3504a.setName(charSequence);
            }
            return this;
        }

        public a a(Uri uri, AudioAttributes audioAttributes) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f3504a.setSound(uri, audioAttributes);
            }
            return this;
        }

        public a a(long[] jArr) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f3504a.setVibrationPattern(jArr);
            }
            return this;
        }
    }

    public static boolean a() {
        return p.a(g1.a()).a();
    }

    public static void b() {
        p.a(g1.a()).b();
    }

    public static void a(int i, g1.b<NotificationCompat.e> bVar) {
        a(null, i, a.f3503b, bVar);
    }

    public static void a(String str, int i, g1.b<NotificationCompat.e> bVar) {
        a(str, i, a.f3503b, bVar);
    }

    public static void a(int i, a aVar, g1.b<NotificationCompat.e> bVar) {
        a(null, i, aVar, bVar);
    }

    public static void a(String str, int i, a aVar, g1.b<NotificationCompat.e> bVar) {
        p.a(g1.a()).a(str, i, a(aVar, bVar));
    }

    public static Notification a(a aVar, g1.b<NotificationCompat.e> bVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            ((NotificationManager) g1.a().getSystemService("notification")).createNotificationChannel(aVar.a());
        }
        NotificationCompat.e eVar = new NotificationCompat.e(g1.a());
        if (Build.VERSION.SDK_INT >= 26) {
            eVar.c(aVar.f3504a.getId());
        }
        if (bVar != null) {
            bVar.a(eVar);
        }
        return eVar.a();
    }

    public static void a(String str, int i) {
        p.a(g1.a()).a(str, i);
    }

    public static void a(int i) {
        p.a(g1.a()).a(i);
    }

    @RequiresPermission("android.permission.EXPAND_STATUS_BAR")
    public static void a(boolean z) {
        a(z ? Build.VERSION.SDK_INT <= 16 ? "expand" : "expandNotificationsPanel" : Build.VERSION.SDK_INT <= 16 ? "collapse" : "collapsePanels");
    }

    private static void a(String str) {
        try {
            Class.forName("android.app.StatusBarManager").getMethod(str, new Class[0]).invoke(g1.a().getSystemService("statusbar"), new Object[0]);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
