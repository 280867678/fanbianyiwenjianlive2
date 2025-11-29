package com.blankj.utilcode.util;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import androidx.core.app.C0449g;
import com.blankj.utilcode.util.C3365a0;

/* renamed from: com.blankj.utilcode.util.o */
/* loaded from: classes.dex */
public class C3401o {

    /* renamed from: com.blankj.utilcode.util.o$a */
    /* loaded from: classes.dex */
    public static class C3402a {

        /* renamed from: a */
        public static final C3402a f13768a = new C3402a(C3365a0.m14476a().getPackageName(), C3365a0.m14476a().getPackageName(), 3);

        /* renamed from: b */
        private NotificationChannel f13769b;

        public C3402a(String str, CharSequence charSequence, int i) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f13769b = new NotificationChannel(str, charSequence, i);
            }
        }

        /* renamed from: b */
        public NotificationChannel m14291b() {
            return this.f13769b;
        }
    }

    /* renamed from: a */
    public static Notification m14293a(C3402a c3402a, C3365a0.AbstractC3367b<C0449g.C0452c> abstractC3367b) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            ((NotificationManager) C3365a0.m14476a().getSystemService("notification")).createNotificationChannel(c3402a.m14291b());
        }
        C0449g.C0452c c0452c = new C0449g.C0452c(C3365a0.m14476a());
        if (i >= 26) {
            c0452c.m24685g(c3402a.f13769b.getId());
        }
        if (abstractC3367b != null) {
            abstractC3367b.mo14249a(c0452c);
        }
        return c0452c.m24690b();
    }
}
