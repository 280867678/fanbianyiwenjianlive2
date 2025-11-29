package android.support.p025v4.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.support.p008a.R;
import android.widget.RemoteViews;
import java.util.ArrayList;

/* renamed from: android.support.v4.app.x */
/* loaded from: classes.dex */
public class NotificationCompat {

    /* compiled from: NotificationCompat.java */
    /* renamed from: android.support.v4.app.x$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0299c {
        /* renamed from: a */
        public void m24501a(Bundle bundle) {
        }

        /* renamed from: a */
        public void m24500a(NotificationBuilderWithBuilderAccessor wVar) {
        }

        /* renamed from: b */
        public RemoteViews m24499b(NotificationBuilderWithBuilderAccessor wVar) {
            return null;
        }

        /* renamed from: c */
        public RemoteViews m24498c(NotificationBuilderWithBuilderAccessor wVar) {
            return null;
        }

        /* renamed from: d */
        public RemoteViews m24497d(NotificationBuilderWithBuilderAccessor wVar) {
            return null;
        }
    }

    /* compiled from: NotificationCompat.java */
    /* renamed from: android.support.v4.app.x$b */
    /* loaded from: classes.dex */
    public static class C0298b {

        /* renamed from: A */
        String f1837A;

        /* renamed from: B */
        Bundle f1838B;

        /* renamed from: C */
        int f1839C;

        /* renamed from: D */
        int f1840D;

        /* renamed from: E */
        Notification f1841E;

        /* renamed from: F */
        RemoteViews f1842F;

        /* renamed from: G */
        RemoteViews f1843G;

        /* renamed from: H */
        RemoteViews f1844H;

        /* renamed from: I */
        String f1845I;

        /* renamed from: J */
        int f1846J;

        /* renamed from: K */
        String f1847K;

        /* renamed from: L */
        long f1848L;

        /* renamed from: M */
        int f1849M;

        /* renamed from: N */
        Notification f1850N;
        @Deprecated

        /* renamed from: O */
        public ArrayList<String> f1851O;

        /* renamed from: a */
        public Context f1852a;

        /* renamed from: b */
        public ArrayList<C0297a> f1853b;

        /* renamed from: c */
        ArrayList<C0297a> f1854c;

        /* renamed from: d */
        CharSequence f1855d;

        /* renamed from: e */
        CharSequence f1856e;

        /* renamed from: f */
        PendingIntent f1857f;

        /* renamed from: g */
        PendingIntent f1858g;

        /* renamed from: h */
        RemoteViews f1859h;

        /* renamed from: i */
        Bitmap f1860i;

        /* renamed from: j */
        CharSequence f1861j;

        /* renamed from: k */
        int f1862k;

        /* renamed from: l */
        int f1863l;

        /* renamed from: m */
        boolean f1864m;

        /* renamed from: n */
        boolean f1865n;

        /* renamed from: o */
        AbstractC0299c f1866o;

        /* renamed from: p */
        CharSequence f1867p;

        /* renamed from: q */
        CharSequence[] f1868q;

        /* renamed from: r */
        int f1869r;

        /* renamed from: s */
        int f1870s;

        /* renamed from: t */
        boolean f1871t;

        /* renamed from: u */
        String f1872u;

        /* renamed from: v */
        boolean f1873v;

        /* renamed from: w */
        String f1874w;

        /* renamed from: x */
        boolean f1875x;

        /* renamed from: y */
        boolean f1876y;

        /* renamed from: z */
        boolean f1877z;

        public C0298b(Context context, String str) {
            this.f1853b = new ArrayList<>();
            this.f1854c = new ArrayList<>();
            this.f1864m = true;
            this.f1875x = false;
            this.f1839C = 0;
            this.f1840D = 0;
            this.f1846J = 0;
            this.f1849M = 0;
            this.f1850N = new Notification();
            this.f1852a = context;
            this.f1845I = str;
            this.f1850N.when = System.currentTimeMillis();
            this.f1850N.audioStreamType = -1;
            this.f1863l = 0;
            this.f1851O = new ArrayList<>();
        }

        @Deprecated
        public C0298b(Context context) {
            this(context, null);
        }

        /* renamed from: a */
        public C0298b m24514a(int i) {
            this.f1850N.icon = i;
            return this;
        }

        /* renamed from: a */
        public C0298b m24510a(CharSequence charSequence) {
            this.f1855d = m24502d(charSequence);
            return this;
        }

        /* renamed from: b */
        public C0298b m24504b(CharSequence charSequence) {
            this.f1856e = m24502d(charSequence);
            return this;
        }

        /* renamed from: a */
        public C0298b m24512a(PendingIntent pendingIntent) {
            this.f1857f = pendingIntent;
            return this;
        }

        /* renamed from: c */
        public C0298b m24503c(CharSequence charSequence) {
            this.f1850N.tickerText = m24502d(charSequence);
            return this;
        }

        /* renamed from: a */
        public C0298b m24511a(Bitmap bitmap) {
            this.f1860i = m24505b(bitmap);
            return this;
        }

        /* renamed from: b */
        private Bitmap m24505b(Bitmap bitmap) {
            if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
                return bitmap;
            }
            Resources resources = this.f1852a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.C0021b.compat_notification_large_icon_max_width);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.C0021b.compat_notification_large_icon_max_height);
            if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
                return bitmap;
            }
            double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
            return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
        }

        /* renamed from: a */
        public C0298b m24508a(boolean z) {
            m24513a(16, z);
            return this;
        }

        /* renamed from: a */
        private void m24513a(int i, boolean z) {
            if (z) {
                Notification notification = this.f1850N;
                notification.flags = i | notification.flags;
                return;
            }
            Notification notification2 = this.f1850N;
            notification2.flags = (~i) & notification2.flags;
        }

        /* renamed from: b */
        public C0298b m24506b(int i) {
            this.f1863l = i;
            return this;
        }

        /* renamed from: a */
        public Bundle m24515a() {
            if (this.f1838B == null) {
                this.f1838B = new Bundle();
            }
            return this.f1838B;
        }

        /* renamed from: a */
        public C0298b m24509a(String str) {
            this.f1845I = str;
            return this;
        }

        /* renamed from: b */
        public Notification m24507b() {
            return new NotificationCompatBuilder(this).m24496a();
        }

        /* renamed from: d */
        protected static CharSequence m24502d(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }
    }

    /* compiled from: NotificationCompat.java */
    /* renamed from: android.support.v4.app.x$a */
    /* loaded from: classes.dex */
    public static class C0297a {

        /* renamed from: a */
        final Bundle f1828a;

        /* renamed from: b */
        boolean f1829b;

        /* renamed from: c */
        public int f1830c;

        /* renamed from: d */
        public CharSequence f1831d;

        /* renamed from: e */
        public PendingIntent f1832e;

        /* renamed from: f */
        private final RemoteInput[] f1833f;

        /* renamed from: g */
        private final RemoteInput[] f1834g;

        /* renamed from: h */
        private boolean f1835h;

        /* renamed from: i */
        private final int f1836i;

        /* renamed from: a */
        public int m24524a() {
            return this.f1830c;
        }

        /* renamed from: b */
        public CharSequence m24523b() {
            return this.f1831d;
        }

        /* renamed from: c */
        public PendingIntent m24522c() {
            return this.f1832e;
        }

        /* renamed from: d */
        public Bundle m24521d() {
            return this.f1828a;
        }

        /* renamed from: e */
        public boolean m24520e() {
            return this.f1835h;
        }

        /* renamed from: f */
        public RemoteInput[] m24519f() {
            return this.f1833f;
        }

        /* renamed from: g */
        public int m24518g() {
            return this.f1836i;
        }

        /* renamed from: h */
        public RemoteInput[] m24517h() {
            return this.f1834g;
        }

        /* renamed from: i */
        public boolean m24516i() {
            return this.f1829b;
        }
    }

    /* renamed from: a */
    public static Bundle m24525a(Notification notification) {
        if (Build.VERSION.SDK_INT >= 19) {
            return notification.extras;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return NotificationCompatJellybean.m24491a(notification);
        }
        return null;
    }
}
