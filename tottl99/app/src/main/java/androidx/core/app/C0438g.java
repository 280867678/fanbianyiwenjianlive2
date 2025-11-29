package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* renamed from: androidx.core.app.g */
/* loaded from: classes.dex */
public class C0438g {

    /* renamed from: androidx.core.app.g$a */
    /* loaded from: classes.dex */
    public static class C0439a {

        /* renamed from: a */
        final Bundle f2710a;

        /* renamed from: b */
        private IconCompat f2711b;

        /* renamed from: c */
        private final C0446k[] f2712c;

        /* renamed from: d */
        private final C0446k[] f2713d;

        /* renamed from: e */
        private boolean f2714e;

        /* renamed from: f */
        boolean f2715f;

        /* renamed from: g */
        private final int f2716g;

        /* renamed from: h */
        private final boolean f2717h;
        @Deprecated

        /* renamed from: i */
        public int f2718i;

        /* renamed from: j */
        public CharSequence f2719j;

        /* renamed from: k */
        public PendingIntent f2720k;

        public C0439a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i != 0 ? IconCompat.m2546b(null, "", i) : null, charSequence, pendingIntent);
        }

        public C0439a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false);
        }

        C0439a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, C0446k[] c0446kArr, C0446k[] c0446kArr2, boolean z, int i, boolean z2, boolean z3) {
            this.f2715f = true;
            this.f2711b = iconCompat;
            if (iconCompat != null && iconCompat.mo2702g() == 2) {
                this.f2718i = iconCompat.mo2700c();
            }
            this.f2719j = C0441c.m2420e(charSequence);
            this.f2720k = pendingIntent;
            this.f2710a = bundle == null ? new Bundle() : bundle;
            this.f2712c = c0446kArr;
            this.f2713d = c0446kArr2;
            this.f2714e = z;
            this.f2716g = i;
            this.f2715f = z2;
            this.f2717h = z3;
        }

        /* renamed from: a */
        public PendingIntent mo2633a() {
            return this.f2720k;
        }

        /* renamed from: b */
        public boolean mo2634b() {
            return this.f2714e;
        }

        /* renamed from: c */
        public C0446k[] mo2635c() {
            return this.f2713d;
        }

        /* renamed from: d */
        public Bundle mo2636d() {
            return this.f2710a;
        }

        /* renamed from: e */
        public IconCompat mo2637e() {
            int i;
            if (this.f2711b == null && (i = this.f2718i) != 0) {
                this.f2711b = IconCompat.m2546b(null, "", i);
            }
            return this.f2711b;
        }

        /* renamed from: f */
        public C0446k[] mo2638f() {
            return this.f2712c;
        }

        /* renamed from: g */
        public int mo2639g() {
            return this.f2716g;
        }

        /* renamed from: h */
        public boolean mo2640h() {
            return this.f2715f;
        }

        /* renamed from: i */
        public CharSequence mo2641i() {
            return this.f2719j;
        }

        /* renamed from: j */
        public boolean mo2642j() {
            return this.f2717h;
        }
    }

    /* renamed from: androidx.core.app.g$b */
    /* loaded from: classes.dex */
    public static final class C0440b {
        /* renamed from: a */
        public static Notification.BubbleMetadata m2419a(C0440b c0440b) {
            if (c0440b == null) {
                return null;
            }
            new Notification.BubbleMetadata.Builder();
            throw null;
        }
    }

    /* renamed from: androidx.core.app.g$c */
    /* loaded from: classes.dex */
    public static class C0441c {

        /* renamed from: A */
        String f2721A;

        /* renamed from: B */
        Bundle f2722B;

        /* renamed from: C */
        int f2723C;

        /* renamed from: D */
        int f2724D;

        /* renamed from: E */
        Notification f2725E;

        /* renamed from: F */
        RemoteViews f2726F;

        /* renamed from: G */
        RemoteViews f2727G;

        /* renamed from: H */
        RemoteViews f2728H;

        /* renamed from: I */
        String f2729I;

        /* renamed from: J */
        int f2730J;

        /* renamed from: K */
        String f2731K;

        /* renamed from: L */
        long f2732L;

        /* renamed from: M */
        int f2733M;

        /* renamed from: N */
        boolean f2734N;

        /* renamed from: O */
        C0440b f2735O;

        /* renamed from: P */
        Notification f2736P;

        /* renamed from: Q */
        boolean f2737Q;
        @Deprecated

        /* renamed from: R */
        public ArrayList<String> f2738R;

        /* renamed from: a */
        public Context f2739a;

        /* renamed from: b */
        public ArrayList<C0439a> f2740b;

        /* renamed from: c */
        ArrayList<C0439a> f2741c;

        /* renamed from: d */
        CharSequence f2742d;

        /* renamed from: e */
        CharSequence f2743e;

        /* renamed from: f */
        PendingIntent f2744f;

        /* renamed from: g */
        PendingIntent f2745g;

        /* renamed from: h */
        RemoteViews f2746h;

        /* renamed from: i */
        Bitmap f2747i;

        /* renamed from: j */
        CharSequence f2748j;

        /* renamed from: k */
        int f2749k;

        /* renamed from: l */
        int f2750l;

        /* renamed from: m */
        boolean f2751m;

        /* renamed from: n */
        boolean f2752n;

        /* renamed from: o */
        AbstractC0442d f2753o;

        /* renamed from: p */
        CharSequence f2754p;

        /* renamed from: q */
        CharSequence[] f2755q;

        /* renamed from: r */
        int f2756r;

        /* renamed from: s */
        int f2757s;

        /* renamed from: t */
        boolean f2758t;

        /* renamed from: u */
        String f2759u;

        /* renamed from: v */
        boolean f2760v;

        /* renamed from: w */
        String f2761w;

        /* renamed from: x */
        boolean f2762x;

        /* renamed from: y */
        boolean f2763y;

        /* renamed from: z */
        boolean f2764z;

        @Deprecated
        public C0441c(Context context) {
            this(context, null);
        }

        public C0441c(Context context, String str) {
            this.f2740b = new ArrayList<>();
            this.f2741c = new ArrayList<>();
            this.f2751m = true;
            this.f2762x = false;
            this.f2723C = 0;
            this.f2724D = 0;
            this.f2730J = 0;
            this.f2733M = 0;
            Notification notification = new Notification();
            this.f2736P = notification;
            this.f2739a = context;
            this.f2729I = str;
            notification.when = System.currentTimeMillis();
            this.f2736P.audioStreamType = -1;
            this.f2750l = 0;
            this.f2738R = new ArrayList<>();
            this.f2734N = true;
        }

        /* renamed from: e */
        protected static CharSequence m2420e(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        /* renamed from: m */
        private void m2421m(int i, boolean z) {
            Notification notification;
            int i2;
            if (z) {
                notification = this.f2736P;
                i2 = i | notification.flags;
            } else {
                notification = this.f2736P;
                i2 = (~i) & notification.flags;
            }
            notification.flags = i2;
        }

        /* renamed from: a */
        public C0441c mo2643a(C0439a c0439a) {
            this.f2740b.add(c0439a);
            return this;
        }

        /* renamed from: b */
        public Notification mo2644b() {
            return new C0443h(this).mo2659b();
        }

        /* renamed from: c */
        public Bundle mo2645c() {
            if (this.f2722B == null) {
                this.f2722B = new Bundle();
            }
            return this.f2722B;
        }

        @Deprecated
        /* renamed from: d */
        public Notification mo2646d() {
            return mo2644b();
        }

        /* renamed from: f */
        public C0441c mo2647f(boolean z) {
            m2421m(16, z);
            return this;
        }

        /* renamed from: g */
        public C0441c mo2648g(String str) {
            this.f2729I = str;
            return this;
        }

        /* renamed from: h */
        public C0441c mo2649h(PendingIntent pendingIntent) {
            this.f2744f = pendingIntent;
            return this;
        }

        /* renamed from: i */
        public C0441c mo2650i(CharSequence charSequence) {
            this.f2743e = m2420e(charSequence);
            return this;
        }

        /* renamed from: j */
        public C0441c mo2651j(CharSequence charSequence) {
            this.f2742d = m2420e(charSequence);
            return this;
        }

        /* renamed from: k */
        public C0441c mo2652k(int i) {
            Notification notification = this.f2736P;
            notification.defaults = i;
            if ((i & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        /* renamed from: l */
        public C0441c mo2653l(PendingIntent pendingIntent) {
            this.f2736P.deleteIntent = pendingIntent;
            return this;
        }

        /* renamed from: n */
        public C0441c mo2654n(int i) {
            this.f2750l = i;
            return this;
        }

        /* renamed from: o */
        public C0441c mo2655o(int i, int i2, boolean z) {
            this.f2756r = i;
            this.f2757s = i2;
            this.f2758t = z;
            return this;
        }

        /* renamed from: p */
        public C0441c mo2656p(int i) {
            this.f2736P.icon = i;
            return this;
        }

        /* renamed from: q */
        public C0441c mo2657q(CharSequence charSequence) {
            this.f2736P.tickerText = m2420e(charSequence);
            return this;
        }

        /* renamed from: r */
        public C0441c mo2658r(long j) {
            this.f2736P.when = j;
            return this;
        }
    }

    /* renamed from: androidx.core.app.g$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0442d {
    }

    /* renamed from: a */
    public static Bundle m2408a(Notification notification) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            return notification.extras;
        }
        if (i < 16) {
            return null;
        }
        return C0444i.m2444c(notification);
    }
}
