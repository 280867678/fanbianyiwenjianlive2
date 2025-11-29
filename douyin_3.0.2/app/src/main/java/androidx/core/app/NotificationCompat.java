package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.C0327R;
import androidx.core.app.Person;
import androidx.core.text.BidiFormatter;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class NotificationCompat {

    /* renamed from: A */
    public static final String f2801A = "android.summaryText";

    /* renamed from: B */
    public static final String f2802B = "android.bigText";

    /* renamed from: C */
    public static final String f2803C = "android.icon";

    /* renamed from: D */
    public static final String f2804D = "android.largeIcon";

    /* renamed from: E */
    public static final String f2805E = "android.largeIcon.big";

    /* renamed from: F */
    public static final String f2806F = "android.progress";

    /* renamed from: G */
    public static final String f2807G = "android.progressMax";

    /* renamed from: H */
    public static final String f2808H = "android.progressIndeterminate";

    /* renamed from: I */
    public static final String f2809I = "android.showChronometer";

    /* renamed from: J */
    public static final String f2810J = "android.showWhen";

    /* renamed from: K */
    public static final String f2811K = "android.picture";

    /* renamed from: L */
    public static final String f2812L = "android.textLines";

    /* renamed from: M */
    public static final String f2813M = "android.template";

    /* renamed from: N */
    public static final String f2814N = "android.people";

    /* renamed from: O */
    public static final String f2815O = "android.backgroundImageUri";

    /* renamed from: P */
    public static final String f2816P = "android.mediaSession";

    /* renamed from: Q */
    public static final String f2817Q = "android.compactActions";

    /* renamed from: R */
    public static final String f2818R = "android.selfDisplayName";

    /* renamed from: S */
    public static final String f2819S = "android.messagingStyleUser";

    /* renamed from: T */
    public static final String f2820T = "android.conversationTitle";

    /* renamed from: U */
    public static final String f2821U = "android.messages";

    /* renamed from: V */
    public static final String f2822V = "android.isGroupConversation";

    /* renamed from: W */
    public static final String f2823W = "android.hiddenConversationTitle";

    /* renamed from: X */
    public static final String f2824X = "android.audioContents";
    @ColorInt

    /* renamed from: Y */
    public static final int f2825Y = 0;

    /* renamed from: Z */
    public static final int f2826Z = 1;

    /* renamed from: a */
    public static final int f2827a = -1;

    /* renamed from: aa */
    public static final int f2828aa = 0;

    /* renamed from: ab */
    public static final int f2829ab = -1;

    /* renamed from: ac */
    public static final String f2830ac = "call";

    /* renamed from: ad */
    public static final String f2831ad = "navigation";

    /* renamed from: ae */
    public static final String f2832ae = "msg";

    /* renamed from: af */
    public static final String f2833af = "email";

    /* renamed from: ag */
    public static final String f2834ag = "event";

    /* renamed from: ah */
    public static final String f2835ah = "promo";

    /* renamed from: ai */
    public static final String f2836ai = "alarm";

    /* renamed from: aj */
    public static final String f2837aj = "progress";

    /* renamed from: ak */
    public static final String f2838ak = "social";

    /* renamed from: al */
    public static final String f2839al = "err";

    /* renamed from: am */
    public static final String f2840am = "transport";

    /* renamed from: an */
    public static final String f2841an = "sys";

    /* renamed from: ao */
    public static final String f2842ao = "service";

    /* renamed from: ap */
    public static final String f2843ap = "reminder";

    /* renamed from: aq */
    public static final String f2844aq = "recommendation";

    /* renamed from: ar */
    public static final String f2845ar = "status";

    /* renamed from: as */
    public static final int f2846as = 0;

    /* renamed from: at */
    public static final int f2847at = 1;

    /* renamed from: au */
    public static final int f2848au = 2;

    /* renamed from: av */
    public static final int f2849av = 0;

    /* renamed from: aw */
    public static final int f2850aw = 1;

    /* renamed from: ax */
    public static final int f2851ax = 2;

    /* renamed from: b */
    public static final int f2852b = 1;

    /* renamed from: c */
    public static final int f2853c = 2;

    /* renamed from: d */
    public static final int f2854d = 4;

    /* renamed from: e */
    public static final int f2855e = -1;

    /* renamed from: f */
    public static final int f2856f = 1;

    /* renamed from: g */
    public static final int f2857g = 2;

    /* renamed from: h */
    public static final int f2858h = 4;

    /* renamed from: i */
    public static final int f2859i = 8;

    /* renamed from: j */
    public static final int f2860j = 16;

    /* renamed from: k */
    public static final int f2861k = 32;

    /* renamed from: l */
    public static final int f2862l = 64;
    @Deprecated

    /* renamed from: m */
    public static final int f2863m = 128;

    /* renamed from: n */
    public static final int f2864n = 256;

    /* renamed from: o */
    public static final int f2865o = 512;

    /* renamed from: p */
    public static final int f2866p = 0;

    /* renamed from: q */
    public static final int f2867q = -1;

    /* renamed from: r */
    public static final int f2868r = -2;

    /* renamed from: s */
    public static final int f2869s = 1;

    /* renamed from: t */
    public static final int f2870t = 2;

    /* renamed from: u */
    public static final String f2871u = "android.title";

    /* renamed from: v */
    public static final String f2872v = "android.title.big";

    /* renamed from: w */
    public static final String f2873w = "android.text";

    /* renamed from: x */
    public static final String f2874x = "android.subText";

    /* renamed from: y */
    public static final String f2875y = "android.remoteInputHistory";

    /* renamed from: z */
    public static final String f2876z = "android.infoText";

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface BadgeIconType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface GroupAlertBehavior {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface NotificationVisibility {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface StreamType {
    }

    /* renamed from: androidx.core.app.NotificationCompat$f */
    /* loaded from: classes.dex */
    public interface AbstractC0355f {
        /* renamed from: a */
        C0350c mo36276a(C0350c cVar);
    }

    /* renamed from: androidx.core.app.NotificationCompat$c */
    /* loaded from: classes.dex */
    public static class C0350c {

        /* renamed from: P */
        private static final int f2924P = 5120;

        /* renamed from: A */
        String f2925A;

        /* renamed from: B */
        Bundle f2926B;

        /* renamed from: C */
        int f2927C;

        /* renamed from: D */
        int f2928D;

        /* renamed from: E */
        Notification f2929E;

        /* renamed from: F */
        RemoteViews f2930F;

        /* renamed from: G */
        RemoteViews f2931G;

        /* renamed from: H */
        RemoteViews f2932H;

        /* renamed from: I */
        String f2933I;

        /* renamed from: J */
        int f2934J;

        /* renamed from: K */
        String f2935K;

        /* renamed from: L */
        long f2936L;

        /* renamed from: M */
        int f2937M;

        /* renamed from: N */
        Notification f2938N;
        @Deprecated

        /* renamed from: O */
        public ArrayList<String> f2939O;
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: a */
        public Context f2940a;
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: b */
        public ArrayList<Action> f2941b;

        /* renamed from: c */
        ArrayList<Action> f2942c;

        /* renamed from: d */
        CharSequence f2943d;

        /* renamed from: e */
        CharSequence f2944e;

        /* renamed from: f */
        PendingIntent f2945f;

        /* renamed from: g */
        PendingIntent f2946g;

        /* renamed from: h */
        RemoteViews f2947h;

        /* renamed from: i */
        Bitmap f2948i;

        /* renamed from: j */
        CharSequence f2949j;

        /* renamed from: k */
        int f2950k;

        /* renamed from: l */
        int f2951l;

        /* renamed from: m */
        boolean f2952m;

        /* renamed from: n */
        boolean f2953n;

        /* renamed from: o */
        AbstractC0359i f2954o;

        /* renamed from: p */
        CharSequence f2955p;

        /* renamed from: q */
        CharSequence[] f2956q;

        /* renamed from: r */
        int f2957r;

        /* renamed from: s */
        int f2958s;

        /* renamed from: t */
        boolean f2959t;

        /* renamed from: u */
        String f2960u;

        /* renamed from: v */
        boolean f2961v;

        /* renamed from: w */
        String f2962w;

        /* renamed from: x */
        boolean f2963x;

        /* renamed from: y */
        boolean f2964y;

        /* renamed from: z */
        boolean f2965z;

        public C0350c(@NonNull Context context, @NonNull String str) {
            this.f2941b = new ArrayList<>();
            this.f2942c = new ArrayList<>();
            this.f2952m = true;
            this.f2963x = false;
            this.f2927C = 0;
            this.f2928D = 0;
            this.f2934J = 0;
            this.f2937M = 0;
            this.f2938N = new Notification();
            this.f2940a = context;
            this.f2933I = str;
            this.f2938N.when = System.currentTimeMillis();
            this.f2938N.audioStreamType = -1;
            this.f2951l = 0;
            this.f2939O = new ArrayList<>();
        }

        @Deprecated
        public C0350c(Context context) {
            this(context, null);
        }

        /* renamed from: a */
        public C0350c m36406a(long j) {
            this.f2938N.when = j;
            return this;
        }

        /* renamed from: a */
        public C0350c m36391a(boolean z) {
            this.f2952m = z;
            return this;
        }

        /* renamed from: b */
        public C0350c m36377b(boolean z) {
            this.f2953n = z;
            return this;
        }

        /* renamed from: a */
        public C0350c m36412a(int i) {
            this.f2938N.icon = i;
            return this;
        }

        /* renamed from: a */
        public C0350c m36411a(int i, int i2) {
            Notification notification = this.f2938N;
            notification.icon = i;
            notification.iconLevel = i2;
            return this;
        }

        /* renamed from: a */
        public C0350c m36394a(CharSequence charSequence) {
            this.f2943d = m36357f(charSequence);
            return this;
        }

        /* renamed from: b */
        public C0350c m36379b(CharSequence charSequence) {
            this.f2944e = m36357f(charSequence);
            return this;
        }

        /* renamed from: c */
        public C0350c m36373c(CharSequence charSequence) {
            this.f2955p = m36357f(charSequence);
            return this;
        }

        /* renamed from: a */
        public C0350c m36389a(CharSequence[] charSequenceArr) {
            this.f2956q = charSequenceArr;
            return this;
        }

        /* renamed from: b */
        public C0350c m36387b(int i) {
            this.f2950k = i;
            return this;
        }

        /* renamed from: d */
        public C0350c m36367d(CharSequence charSequence) {
            this.f2949j = m36357f(charSequence);
            return this;
        }

        /* renamed from: a */
        public C0350c m36409a(int i, int i2, boolean z) {
            this.f2957r = i;
            this.f2958s = i2;
            this.f2959t = z;
            return this;
        }

        /* renamed from: a */
        public C0350c m36398a(RemoteViews remoteViews) {
            this.f2938N.contentView = remoteViews;
            return this;
        }

        /* renamed from: a */
        public C0350c m36404a(PendingIntent pendingIntent) {
            this.f2945f = pendingIntent;
            return this;
        }

        /* renamed from: b */
        public C0350c m36384b(PendingIntent pendingIntent) {
            this.f2938N.deleteIntent = pendingIntent;
            return this;
        }

        /* renamed from: a */
        public C0350c m36403a(PendingIntent pendingIntent, boolean z) {
            this.f2946g = pendingIntent;
            m36407a(128, z);
            return this;
        }

        /* renamed from: e */
        public C0350c m36362e(CharSequence charSequence) {
            this.f2938N.tickerText = m36357f(charSequence);
            return this;
        }

        /* renamed from: a */
        public C0350c m36393a(CharSequence charSequence, RemoteViews remoteViews) {
            this.f2938N.tickerText = m36357f(charSequence);
            this.f2947h = remoteViews;
            return this;
        }

        /* renamed from: a */
        public C0350c m36402a(Bitmap bitmap) {
            this.f2948i = m36383b(bitmap);
            return this;
        }

        /* renamed from: b */
        private Bitmap m36383b(Bitmap bitmap) {
            if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
                return bitmap;
            }
            Resources resources = this.f2940a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(C0327R.dimen.compat_notification_large_icon_max_width);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(C0327R.dimen.compat_notification_large_icon_max_height);
            if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
                return bitmap;
            }
            double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
            return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
        }

        /* renamed from: a */
        public C0350c m36401a(Uri uri) {
            Notification notification = this.f2938N;
            notification.sound = uri;
            notification.audioStreamType = -1;
            if (Build.VERSION.SDK_INT >= 21) {
                this.f2938N.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            }
            return this;
        }

        /* renamed from: a */
        public C0350c m36400a(Uri uri, int i) {
            Notification notification = this.f2938N;
            notification.sound = uri;
            notification.audioStreamType = i;
            if (Build.VERSION.SDK_INT >= 21) {
                this.f2938N.audioAttributes = new AudioAttributes.Builder().setContentType(4).setLegacyStreamType(i).build();
            }
            return this;
        }

        /* renamed from: a */
        public C0350c m36390a(long[] jArr) {
            this.f2938N.vibrate = jArr;
            return this;
        }

        /* renamed from: a */
        public C0350c m36410a(@ColorInt int i, int i2, int i3) {
            Notification notification = this.f2938N;
            notification.ledARGB = i;
            notification.ledOnMS = i2;
            notification.ledOffMS = i3;
            int i4 = (notification.ledOnMS == 0 || this.f2938N.ledOffMS == 0) ? 0 : 1;
            Notification notification2 = this.f2938N;
            notification2.flags = i4 | (notification2.flags & (-2));
            return this;
        }

        /* renamed from: c */
        public C0350c m36371c(boolean z) {
            m36407a(2, z);
            return this;
        }

        /* renamed from: d */
        public C0350c m36365d(boolean z) {
            this.f2964y = z;
            this.f2965z = true;
            return this;
        }

        /* renamed from: e */
        public C0350c m36360e(boolean z) {
            m36407a(8, z);
            return this;
        }

        /* renamed from: f */
        public C0350c m36355f(boolean z) {
            m36407a(16, z);
            return this;
        }

        /* renamed from: g */
        public C0350c m36352g(boolean z) {
            this.f2963x = z;
            return this;
        }

        /* renamed from: a */
        public C0350c m36392a(String str) {
            this.f2925A = str;
            return this;
        }

        /* renamed from: c */
        public C0350c m36375c(int i) {
            Notification notification = this.f2938N;
            notification.defaults = i;
            if ((i & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        /* renamed from: a */
        private void m36407a(int i, boolean z) {
            if (z) {
                Notification notification = this.f2938N;
                notification.flags = i | notification.flags;
                return;
            }
            Notification notification2 = this.f2938N;
            notification2.flags = (~i) & notification2.flags;
        }

        /* renamed from: d */
        public C0350c m36369d(int i) {
            this.f2951l = i;
            return this;
        }

        /* renamed from: b */
        public C0350c m36378b(String str) {
            this.f2939O.add(str);
            return this;
        }

        /* renamed from: c */
        public C0350c m36372c(String str) {
            this.f2960u = str;
            return this;
        }

        /* renamed from: h */
        public C0350c m36349h(boolean z) {
            this.f2961v = z;
            return this;
        }

        /* renamed from: d */
        public C0350c m36366d(String str) {
            this.f2962w = str;
            return this;
        }

        /* renamed from: a */
        public C0350c m36399a(Bundle bundle) {
            if (bundle != null) {
                Bundle bundle2 = this.f2926B;
                if (bundle2 == null) {
                    this.f2926B = new Bundle(bundle);
                } else {
                    bundle2.putAll(bundle);
                }
            }
            return this;
        }

        /* renamed from: b */
        public C0350c m36382b(Bundle bundle) {
            this.f2926B = bundle;
            return this;
        }

        /* renamed from: a */
        public Bundle m36413a() {
            if (this.f2926B == null) {
                this.f2926B = new Bundle();
            }
            return this.f2926B;
        }

        /* renamed from: a */
        public C0350c m36408a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f2941b.add(new Action(i, charSequence, pendingIntent));
            return this;
        }

        /* renamed from: a */
        public C0350c m36397a(Action action) {
            this.f2941b.add(action);
            return this;
        }

        @RequiresApi(21)
        /* renamed from: b */
        public C0350c m36386b(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            return m36380b(new Action(i, charSequence, pendingIntent));
        }

        @RequiresApi(21)
        /* renamed from: b */
        public C0350c m36380b(Action action) {
            this.f2942c.add(action);
            return this;
        }

        /* renamed from: a */
        public C0350c m36395a(AbstractC0359i iVar) {
            if (this.f2954o != iVar) {
                this.f2954o = iVar;
                AbstractC0359i iVar2 = this.f2954o;
                if (iVar2 != null) {
                    iVar2.m36287a(this);
                }
            }
            return this;
        }

        /* renamed from: e */
        public C0350c m36363e(@ColorInt int i) {
            this.f2927C = i;
            return this;
        }

        /* renamed from: f */
        public C0350c m36358f(int i) {
            this.f2928D = i;
            return this;
        }

        /* renamed from: a */
        public C0350c m36405a(Notification notification) {
            this.f2929E = notification;
            return this;
        }

        /* renamed from: b */
        public C0350c m36381b(RemoteViews remoteViews) {
            this.f2930F = remoteViews;
            return this;
        }

        /* renamed from: c */
        public C0350c m36374c(RemoteViews remoteViews) {
            this.f2931G = remoteViews;
            return this;
        }

        /* renamed from: d */
        public C0350c m36368d(RemoteViews remoteViews) {
            this.f2932H = remoteViews;
            return this;
        }

        /* renamed from: e */
        public C0350c m36361e(@NonNull String str) {
            this.f2933I = str;
            return this;
        }

        /* renamed from: b */
        public C0350c m36385b(long j) {
            this.f2936L = j;
            return this;
        }

        /* renamed from: f */
        public C0350c m36356f(String str) {
            this.f2935K = str;
            return this;
        }

        /* renamed from: g */
        public C0350c m36353g(int i) {
            this.f2934J = i;
            return this;
        }

        /* renamed from: h */
        public C0350c m36350h(int i) {
            this.f2937M = i;
            return this;
        }

        /* renamed from: a */
        public C0350c m36396a(AbstractC0355f fVar) {
            fVar.mo36276a(this);
            return this;
        }

        @Deprecated
        /* renamed from: b */
        public Notification m36388b() {
            return m36376c();
        }

        /* renamed from: c */
        public Notification m36376c() {
            return new NotificationCompatBuilder(this).m36122b();
        }

        /* renamed from: f */
        protected static CharSequence m36357f(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > f2924P) ? charSequence.subSequence(0, f2924P) : charSequence;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: d */
        public RemoteViews m36370d() {
            return this.f2930F;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: e */
        public RemoteViews m36364e() {
            return this.f2931G;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: f */
        public RemoteViews m36359f() {
            return this.f2932H;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: g */
        public long m36354g() {
            if (this.f2952m) {
                return this.f2938N.when;
            }
            return 0L;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: h */
        public int m36351h() {
            return this.f2951l;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: i */
        public int m36348i() {
            return this.f2927C;
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$i */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0359i {
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: b */
        protected C0350c f3015b;

        /* renamed from: c */
        CharSequence f3016c;

        /* renamed from: d */
        CharSequence f3017d;

        /* renamed from: e */
        boolean f3018e = false;

        /* renamed from: a */
        private static float m36294a(float f, float f2, float f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public void mo36290a(Bundle bundle) {
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public void mo33184a(NotificationBuilderWithBuilderAccessor lVar) {
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: b */
        public RemoteViews mo33180b(NotificationBuilderWithBuilderAccessor lVar) {
            return null;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: b */
        protected void mo36285b(Bundle bundle) {
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: c */
        public RemoteViews mo33178c(NotificationBuilderWithBuilderAccessor lVar) {
            return null;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: d */
        public RemoteViews mo33192d(NotificationBuilderWithBuilderAccessor lVar) {
            return null;
        }

        /* renamed from: a */
        public void m36287a(C0350c cVar) {
            if (this.f3015b != cVar) {
                this.f3015b = cVar;
                C0350c cVar2 = this.f3015b;
                if (cVar2 != null) {
                    cVar2.m36395a(this);
                }
            }
        }

        /* renamed from: f */
        public Notification m36284f() {
            C0350c cVar = this.f3015b;
            if (cVar != null) {
                return cVar.m36376c();
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:71:0x01c3  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x01e5  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x022a  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x022c  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0236  */
        @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public android.widget.RemoteViews m36286a(boolean r13, int r14, boolean r15) {
            /*
                Method dump skipped, instructions count: 572
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompat.AbstractC0359i.m36286a(boolean, int, boolean):android.widget.RemoteViews");
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public Bitmap m36293a(int i, int i2) {
            return m36292a(i, i2, 0);
        }

        /* renamed from: a */
        private Bitmap m36292a(int i, int i2, int i3) {
            Drawable drawable = this.f3015b.f2940a.getResources().getDrawable(i);
            int intrinsicWidth = i3 == 0 ? drawable.getIntrinsicWidth() : i3;
            if (i3 == 0) {
                i3 = drawable.getIntrinsicHeight();
            }
            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, i3, Bitmap.Config.ARGB_8888);
            drawable.setBounds(0, 0, intrinsicWidth, i3);
            if (i2 != 0) {
                drawable.mutate().setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            }
            drawable.draw(new Canvas(createBitmap));
            return createBitmap;
        }

        /* renamed from: a */
        private Bitmap m36291a(int i, int i2, int i3, int i4) {
            int i5 = C0327R.C0328drawable.notification_icon_background;
            if (i4 == 0) {
                i4 = 0;
            }
            Bitmap a = m36292a(i5, i4, i2);
            Canvas canvas = new Canvas(a);
            Drawable mutate = this.f3015b.f2940a.getResources().getDrawable(i).mutate();
            mutate.setFilterBitmap(true);
            int i6 = (i2 - i3) / 2;
            int i7 = i3 + i6;
            mutate.setBounds(i6, i6, i7, i7);
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
            mutate.draw(canvas);
            return a;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public void m36288a(RemoteViews remoteViews, RemoteViews remoteViews2) {
            m36289a(remoteViews);
            remoteViews.removeAllViews(C0327R.C0329id.notification_main_column);
            remoteViews.addView(C0327R.C0329id.notification_main_column, remoteViews2.clone());
            remoteViews.setViewVisibility(C0327R.C0329id.notification_main_column, 0);
            if (Build.VERSION.SDK_INT >= 21) {
                remoteViews.setViewPadding(C0327R.C0329id.notification_main_column_container, 0, m36295a(), 0, 0);
            }
        }

        /* renamed from: a */
        private void m36289a(RemoteViews remoteViews) {
            remoteViews.setViewVisibility(C0327R.C0329id.title, 8);
            remoteViews.setViewVisibility(C0327R.C0329id.text2, 8);
            remoteViews.setViewVisibility(C0327R.C0329id.text, 8);
        }

        /* renamed from: a */
        private int m36295a() {
            Resources resources = this.f3015b.f2940a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(C0327R.dimen.notification_top_pad);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(C0327R.dimen.notification_top_pad_large_text);
            float a = (m36294a(resources.getConfiguration().fontScale, 1.0f, 1.3f) - 1.0f) / 0.29999995f;
            return Math.round(((1.0f - a) * dimensionPixelSize) + (a * dimensionPixelSize2));
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$a */
    /* loaded from: classes.dex */
    public static class C0348a extends AbstractC0359i {

        /* renamed from: a */
        private Bitmap f2920a;

        /* renamed from: f */
        private Bitmap f2921f;

        /* renamed from: g */
        private boolean f2922g;

        public C0348a() {
        }

        public C0348a(C0350c cVar) {
            m36287a(cVar);
        }

        /* renamed from: a */
        public C0348a m36419a(CharSequence charSequence) {
            this.f3016c = C0350c.m36357f(charSequence);
            return this;
        }

        /* renamed from: b */
        public C0348a m36417b(CharSequence charSequence) {
            this.f3017d = C0350c.m36357f(charSequence);
            this.f3018e = true;
            return this;
        }

        /* renamed from: a */
        public C0348a m36420a(Bitmap bitmap) {
            this.f2920a = bitmap;
            return this;
        }

        /* renamed from: b */
        public C0348a m36418b(Bitmap bitmap) {
            this.f2921f = bitmap;
            this.f2922g = true;
            return this;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0359i
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public void mo33184a(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.BigPictureStyle bigPicture = new Notification.BigPictureStyle(lVar.mo36125a()).setBigContentTitle(this.f3016c).bigPicture(this.f2920a);
                if (this.f2922g) {
                    bigPicture.bigLargeIcon(this.f2921f);
                }
                if (this.f3018e) {
                    bigPicture.setSummaryText(this.f3017d);
                }
            }
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$b */
    /* loaded from: classes.dex */
    public static class C0349b extends AbstractC0359i {

        /* renamed from: a */
        private CharSequence f2923a;

        public C0349b() {
        }

        public C0349b(C0350c cVar) {
            m36287a(cVar);
        }

        /* renamed from: a */
        public C0349b m36416a(CharSequence charSequence) {
            this.f3016c = C0350c.m36357f(charSequence);
            return this;
        }

        /* renamed from: b */
        public C0349b m36415b(CharSequence charSequence) {
            this.f3017d = C0350c.m36357f(charSequence);
            this.f3018e = true;
            return this;
        }

        /* renamed from: c */
        public C0349b m36414c(CharSequence charSequence) {
            this.f2923a = C0350c.m36357f(charSequence);
            return this;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0359i
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public void mo33184a(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.BigTextStyle bigText = new Notification.BigTextStyle(lVar.mo36125a()).setBigContentTitle(this.f3016c).bigText(this.f2923a);
                if (this.f3018e) {
                    bigText.setSummaryText(this.f3017d);
                }
            }
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$h */
    /* loaded from: classes.dex */
    public static class C0357h extends AbstractC0359i {

        /* renamed from: a */
        public static final int f2996a = 25;

        /* renamed from: f */
        private final List<C0358a> f2997f = new ArrayList();

        /* renamed from: g */
        private Person f2998g;
        @Nullable

        /* renamed from: h */
        private CharSequence f2999h;
        @Nullable

        /* renamed from: i */
        private Boolean f3000i;

        private C0357h() {
        }

        @Deprecated
        public C0357h(@NonNull CharSequence charSequence) {
            this.f2998g = new Person.C0381a().m36058a(charSequence).m36060a();
        }

        public C0357h(@NonNull Person qVar) {
            if (!TextUtils.isEmpty(qVar.m36066e())) {
                this.f2998g = qVar;
                return;
            }
            throw new IllegalArgumentException("User's name must not be empty.");
        }

        @Deprecated
        /* renamed from: a */
        public CharSequence m36322a() {
            return this.f2998g.m36066e();
        }

        /* renamed from: b */
        public Person m36314b() {
            return this.f2998g;
        }

        /* renamed from: a */
        public C0357h m36318a(@Nullable CharSequence charSequence) {
            this.f2999h = charSequence;
            return this;
        }

        @Nullable
        /* renamed from: c */
        public CharSequence m36312c() {
            return this.f2999h;
        }

        @Deprecated
        /* renamed from: a */
        public C0357h m36316a(CharSequence charSequence, long j, CharSequence charSequence2) {
            this.f2997f.add(new C0358a(charSequence, j, new Person.C0381a().m36058a(charSequence2).m36060a()));
            if (this.f2997f.size() > 25) {
                this.f2997f.remove(0);
            }
            return this;
        }

        /* renamed from: a */
        public C0357h m36317a(CharSequence charSequence, long j, Person qVar) {
            m36319a(new C0358a(charSequence, j, qVar));
            return this;
        }

        /* renamed from: a */
        public C0357h m36319a(C0358a aVar) {
            this.f2997f.add(aVar);
            if (this.f2997f.size() > 25) {
                this.f2997f.remove(0);
            }
            return this;
        }

        /* renamed from: d */
        public List<C0358a> m36311d() {
            return this.f2997f;
        }

        /* renamed from: a */
        public C0357h m36315a(boolean z) {
            this.f3000i = Boolean.valueOf(z);
            return this;
        }

        /* renamed from: e */
        public boolean m36310e() {
            if (this.f3015b != null && this.f3015b.f2940a.getApplicationInfo().targetSdkVersion < 28 && this.f3000i == null) {
                return this.f2999h != null;
            }
            Boolean bool = this.f3000i;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        @Nullable
        /* renamed from: a */
        public static C0357h m36320a(Notification notification) {
            Bundle a = NotificationCompat.m36468a(notification);
            if (a != null && !a.containsKey(NotificationCompat.f2818R) && !a.containsKey(NotificationCompat.f2819S)) {
                return null;
            }
            try {
                C0357h hVar = new C0357h();
                hVar.mo36285b(a);
                return hVar;
            } catch (ClassCastException unused) {
                return null;
            }
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0359i
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public void mo33184a(NotificationBuilderWithBuilderAccessor lVar) {
            CharSequence charSequence;
            Notification.MessagingStyle messagingStyle;
            Notification.MessagingStyle.Message message;
            m36315a(m36310e());
            if (Build.VERSION.SDK_INT >= 24) {
                if (Build.VERSION.SDK_INT >= 28) {
                    messagingStyle = new Notification.MessagingStyle(this.f2998g.m36067d());
                } else {
                    messagingStyle = new Notification.MessagingStyle(this.f2998g.m36066e());
                }
                if (this.f3000i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                    messagingStyle.setConversationTitle(this.f2999h);
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    messagingStyle.setGroupConversation(this.f3000i.booleanValue());
                }
                for (C0358a aVar : this.f2997f) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        Person e = aVar.m36299e();
                        message = new Notification.MessagingStyle.Message(aVar.m36307a(), aVar.m36302b(), e == null ? null : e.m36067d());
                    } else {
                        message = new Notification.MessagingStyle.Message(aVar.m36307a(), aVar.m36302b(), aVar.m36299e() != null ? aVar.m36299e().m36066e() : null);
                    }
                    if (aVar.m36298f() != null) {
                        message.setData(aVar.m36298f(), aVar.m36297g());
                    }
                    messagingStyle.addMessage(message);
                }
                messagingStyle.setBuilder(lVar.mo36125a());
                return;
            }
            C0358a g = m36309g();
            if (this.f2999h != null && this.f3000i.booleanValue()) {
                lVar.mo36125a().setContentTitle(this.f2999h);
            } else if (g != null) {
                lVar.mo36125a().setContentTitle("");
                if (g.m36299e() != null) {
                    lVar.mo36125a().setContentTitle(g.m36299e().m36066e());
                }
            }
            if (g != null) {
                Notification.Builder a = lVar.mo36125a();
                if (this.f2999h != null) {
                    charSequence = m36313b(g);
                } else {
                    charSequence = g.m36307a();
                }
                a.setContentText(charSequence);
            }
            if (Build.VERSION.SDK_INT >= 16) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                boolean z = this.f2999h != null || m36308h();
                for (int size = this.f2997f.size() - 1; size >= 0; size--) {
                    C0358a aVar2 = this.f2997f.get(size);
                    CharSequence b = z ? m36313b(aVar2) : aVar2.m36307a();
                    if (size != this.f2997f.size() - 1) {
                        spannableStringBuilder.insert(0, (CharSequence) "\n");
                    }
                    spannableStringBuilder.insert(0, b);
                }
                new Notification.BigTextStyle(lVar.mo36125a()).setBigContentTitle(null).bigText(spannableStringBuilder);
            }
        }

        @Nullable
        /* renamed from: g */
        private C0358a m36309g() {
            List<C0358a> list;
            for (int size = this.f2997f.size() - 1; size >= 0; size--) {
                C0358a aVar = this.f2997f.get(size);
                if (!(aVar.m36299e() == null || TextUtils.isEmpty(aVar.m36299e().m36066e()))) {
                    return aVar;
                }
            }
            if (this.f2997f.isEmpty()) {
                return null;
            }
            return this.f2997f.get(list.size() - 1);
        }

        /* renamed from: h */
        private boolean m36308h() {
            for (int size = this.f2997f.size() - 1; size >= 0; size--) {
                C0358a aVar = this.f2997f.get(size);
                if (aVar.m36299e() != null && aVar.m36299e().m36066e() == null) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: b */
        private CharSequence m36313b(C0358a aVar) {
            BidiFormatter a = BidiFormatter.m35443a();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            boolean z = Build.VERSION.SDK_INT >= 21;
            int i = z ? ViewCompat.f3799s : -1;
            String e = aVar.m36299e() == null ? "" : aVar.m36299e().m36066e();
            if (TextUtils.isEmpty(e)) {
                e = this.f2998g.m36066e();
                if (z && this.f3015b.m36348i() != 0) {
                    i = this.f3015b.m36348i();
                }
            }
            CharSequence b = a.m35431b(e);
            spannableStringBuilder.append(b);
            spannableStringBuilder.setSpan(m36321a(i), spannableStringBuilder.length() - b.length(), spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append(a.m35431b(aVar.m36307a() == null ? "" : aVar.m36307a()));
            return spannableStringBuilder;
        }

        @NonNull
        /* renamed from: a */
        private TextAppearanceSpan m36321a(int i) {
            return new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null);
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0359i
        /* renamed from: a */
        public void mo36290a(Bundle bundle) {
            super.mo36290a(bundle);
            bundle.putCharSequence(NotificationCompat.f2818R, this.f2998g.m36066e());
            bundle.putBundle(NotificationCompat.f2819S, this.f2998g.m36073a());
            bundle.putCharSequence(NotificationCompat.f2823W, this.f2999h);
            if (this.f2999h != null && this.f3000i.booleanValue()) {
                bundle.putCharSequence(NotificationCompat.f2820T, this.f2999h);
            }
            if (!this.f2997f.isEmpty()) {
                bundle.putParcelableArray(NotificationCompat.f2821U, C0358a.m36304a(this.f2997f));
            }
            Boolean bool = this.f3000i;
            if (bool != null) {
                bundle.putBoolean(NotificationCompat.f2822V, bool.booleanValue());
            }
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0359i
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: b */
        protected void mo36285b(Bundle bundle) {
            this.f2997f.clear();
            if (bundle.containsKey(NotificationCompat.f2819S)) {
                this.f2998g = Person.m36071a(bundle.getBundle(NotificationCompat.f2819S));
            } else {
                this.f2998g = new Person.C0381a().m36058a((CharSequence) bundle.getString(NotificationCompat.f2818R)).m36060a();
            }
            this.f2999h = bundle.getCharSequence(NotificationCompat.f2820T);
            if (this.f2999h == null) {
                this.f2999h = bundle.getCharSequence(NotificationCompat.f2823W);
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray(NotificationCompat.f2821U);
            if (parcelableArray != null) {
                this.f2997f.addAll(C0358a.m36303a(parcelableArray));
            }
            if (bundle.containsKey(NotificationCompat.f2822V)) {
                this.f3000i = Boolean.valueOf(bundle.getBoolean(NotificationCompat.f2822V));
            }
        }

        /* renamed from: androidx.core.app.NotificationCompat$h$a */
        /* loaded from: classes.dex */
        public static final class C0358a {

            /* renamed from: a */
            static final String f3001a = "text";

            /* renamed from: b */
            static final String f3002b = "time";

            /* renamed from: c */
            static final String f3003c = "sender";

            /* renamed from: d */
            static final String f3004d = "type";

            /* renamed from: e */
            static final String f3005e = "uri";

            /* renamed from: f */
            static final String f3006f = "extras";

            /* renamed from: g */
            static final String f3007g = "person";

            /* renamed from: h */
            static final String f3008h = "sender_person";

            /* renamed from: i */
            private final CharSequence f3009i;

            /* renamed from: j */
            private final long f3010j;
            @Nullable

            /* renamed from: k */
            private final Person f3011k;

            /* renamed from: l */
            private Bundle f3012l;
            @Nullable

            /* renamed from: m */
            private String f3013m;
            @Nullable

            /* renamed from: n */
            private Uri f3014n;

            public C0358a(CharSequence charSequence, long j, @Nullable Person qVar) {
                this.f3012l = new Bundle();
                this.f3009i = charSequence;
                this.f3010j = j;
                this.f3011k = qVar;
            }

            @Deprecated
            public C0358a(CharSequence charSequence, long j, CharSequence charSequence2) {
                this(charSequence, j, new Person.C0381a().m36058a(charSequence2).m36060a());
            }

            /* renamed from: a */
            public C0358a m36305a(String str, Uri uri) {
                this.f3013m = str;
                this.f3014n = uri;
                return this;
            }

            @NonNull
            /* renamed from: a */
            public CharSequence m36307a() {
                return this.f3009i;
            }

            /* renamed from: b */
            public long m36302b() {
                return this.f3010j;
            }

            @NonNull
            /* renamed from: c */
            public Bundle m36301c() {
                return this.f3012l;
            }

            @Nullable
            @Deprecated
            /* renamed from: d */
            public CharSequence m36300d() {
                Person qVar = this.f3011k;
                if (qVar == null) {
                    return null;
                }
                return qVar.m36066e();
            }

            @Nullable
            /* renamed from: e */
            public Person m36299e() {
                return this.f3011k;
            }

            @Nullable
            /* renamed from: f */
            public String m36298f() {
                return this.f3013m;
            }

            @Nullable
            /* renamed from: g */
            public Uri m36297g() {
                return this.f3014n;
            }

            /* renamed from: h */
            private Bundle m36296h() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.f3009i;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong(f3002b, this.f3010j);
                Person qVar = this.f3011k;
                if (qVar != null) {
                    bundle.putCharSequence(f3003c, qVar.m36066e());
                    if (Build.VERSION.SDK_INT >= 28) {
                        bundle.putParcelable(f3008h, this.f3011k.m36067d());
                    } else {
                        bundle.putBundle(f3007g, this.f3011k.m36073a());
                    }
                }
                String str = this.f3013m;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.f3014n;
                if (uri != null) {
                    bundle.putParcelable(f3005e, uri);
                }
                Bundle bundle2 = this.f3012l;
                if (bundle2 != null) {
                    bundle.putBundle(f3006f, bundle2);
                }
                return bundle;
            }

            @NonNull
            /* renamed from: a */
            static Bundle[] m36304a(List<C0358a> list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    bundleArr[i] = list.get(i).m36296h();
                }
                return bundleArr;
            }

            @NonNull
            /* renamed from: a */
            static List<C0358a> m36303a(Parcelable[] parcelableArr) {
                C0358a a;
                ArrayList arrayList = new ArrayList(parcelableArr.length);
                for (int i = 0; i < parcelableArr.length; i++) {
                    if ((parcelableArr[i] instanceof Bundle) && (a = m36306a((Bundle) parcelableArr[i])) != null) {
                        arrayList.add(a);
                    }
                }
                return arrayList;
            }

            @Nullable
            /* renamed from: a */
            static C0358a m36306a(Bundle bundle) {
                Person qVar;
                try {
                    if (bundle.containsKey("text") && bundle.containsKey(f3002b)) {
                        if (bundle.containsKey(f3007g)) {
                            qVar = Person.m36071a(bundle.getBundle(f3007g));
                        } else if (bundle.containsKey(f3008h) && Build.VERSION.SDK_INT >= 28) {
                            qVar = Person.m36072a((android.app.Person) bundle.getParcelable(f3008h));
                        } else if (bundle.containsKey(f3003c)) {
                            qVar = new Person.C0381a().m36058a(bundle.getCharSequence(f3003c)).m36060a();
                        } else {
                            qVar = null;
                        }
                        C0358a aVar = new C0358a(bundle.getCharSequence("text"), bundle.getLong(f3002b), qVar);
                        if (bundle.containsKey("type") && bundle.containsKey(f3005e)) {
                            aVar.m36305a(bundle.getString("type"), (Uri) bundle.getParcelable(f3005e));
                        }
                        if (bundle.containsKey(f3006f)) {
                            aVar.m36301c().putAll(bundle.getBundle(f3006f));
                        }
                        return aVar;
                    }
                    return null;
                } catch (ClassCastException unused) {
                    return null;
                }
            }
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$g */
    /* loaded from: classes.dex */
    public static class C0356g extends AbstractC0359i {

        /* renamed from: a */
        private ArrayList<CharSequence> f2995a = new ArrayList<>();

        public C0356g() {
        }

        public C0356g(C0350c cVar) {
            m36287a(cVar);
        }

        /* renamed from: a */
        public C0356g m36325a(CharSequence charSequence) {
            this.f3016c = C0350c.m36357f(charSequence);
            return this;
        }

        /* renamed from: b */
        public C0356g m36324b(CharSequence charSequence) {
            this.f3017d = C0350c.m36357f(charSequence);
            this.f3018e = true;
            return this;
        }

        /* renamed from: c */
        public C0356g m36323c(CharSequence charSequence) {
            this.f2995a.add(C0350c.m36357f(charSequence));
            return this;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0359i
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public void mo33184a(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(lVar.mo36125a()).setBigContentTitle(this.f3016c);
                if (this.f3018e) {
                    bigContentTitle.setSummaryText(this.f3017d);
                }
                Iterator<CharSequence> it = this.f2995a.iterator();
                while (it.hasNext()) {
                    bigContentTitle.addLine(it.next());
                }
            }
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$e */
    /* loaded from: classes.dex */
    public static class C0354e extends AbstractC0359i {

        /* renamed from: a */
        private static final int f2994a = 3;

        @Override // androidx.core.app.NotificationCompat.AbstractC0359i
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public void mo33184a(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 24) {
                lVar.mo36125a().setStyle(new Notification.DecoratedCustomViewStyle());
            }
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0359i
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: b */
        public RemoteViews mo33180b(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT < 24 && this.f3015b.m36370d() != null) {
                return m36327a(this.f3015b.m36370d(), false);
            }
            return null;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0359i
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: c */
        public RemoteViews mo33178c(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews e = this.f3015b.m36364e();
            if (e == null) {
                e = this.f3015b.m36370d();
            }
            if (e == null) {
                return null;
            }
            return m36327a(e, true);
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0359i
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: d */
        public RemoteViews mo33192d(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews f = this.f3015b.m36359f();
            RemoteViews d = f != null ? f : this.f3015b.m36370d();
            if (f == null) {
                return null;
            }
            return m36327a(d, true);
        }

        /* renamed from: a */
        private RemoteViews m36327a(RemoteViews remoteViews, boolean z) {
            int min;
            boolean z2 = true;
            int i = 0;
            RemoteViews a = m36286a(true, C0327R.C0330layout.notification_template_custom_big, false);
            a.removeAllViews(C0327R.C0329id.actions);
            if (!z || this.f3015b.f2941b == null || (min = Math.min(this.f3015b.f2941b.size(), 3)) <= 0) {
                z2 = false;
            } else {
                for (int i2 = 0; i2 < min; i2++) {
                    a.addView(C0327R.C0329id.actions, m36326a(this.f3015b.f2941b.get(i2)));
                }
            }
            if (!z2) {
                i = 8;
            }
            a.setViewVisibility(C0327R.C0329id.actions, i);
            a.setViewVisibility(C0327R.C0329id.action_divider, i);
            m36288a(a, remoteViews);
            return a;
        }

        /* renamed from: a */
        private RemoteViews m36326a(Action action) {
            boolean z = action.f2894r == null;
            RemoteViews remoteViews = new RemoteViews(this.f3015b.f2940a.getPackageName(), z ? C0327R.C0330layout.notification_action_tombstone : C0327R.C0330layout.notification_action);
            remoteViews.setImageViewBitmap(C0327R.C0329id.action_image, m36293a(action.m36452a(), this.f3015b.f2940a.getResources().getColor(C0327R.color.notification_action_color_filter)));
            remoteViews.setTextViewText(C0327R.C0329id.action_text, action.f2893q);
            if (!z) {
                remoteViews.setOnClickPendingIntent(C0327R.C0329id.action_container, action.f2894r);
            }
            if (Build.VERSION.SDK_INT >= 15) {
                remoteViews.setContentDescription(C0327R.C0329id.action_container, action.f2893q);
            }
            return remoteViews;
        }
    }

    /* loaded from: classes.dex */
    public static class Action {

        /* renamed from: a */
        public static final int f2877a = 0;

        /* renamed from: b */
        public static final int f2878b = 1;

        /* renamed from: c */
        public static final int f2879c = 2;

        /* renamed from: d */
        public static final int f2880d = 3;

        /* renamed from: e */
        public static final int f2881e = 4;

        /* renamed from: f */
        public static final int f2882f = 5;

        /* renamed from: g */
        public static final int f2883g = 6;

        /* renamed from: h */
        public static final int f2884h = 7;

        /* renamed from: i */
        public static final int f2885i = 8;

        /* renamed from: j */
        public static final int f2886j = 9;

        /* renamed from: k */
        public static final int f2887k = 10;

        /* renamed from: l */
        static final String f2888l = "android.support.action.showsUserInterface";

        /* renamed from: m */
        static final String f2889m = "android.support.action.semanticAction";

        /* renamed from: n */
        final Bundle f2890n;

        /* renamed from: o */
        boolean f2891o;

        /* renamed from: p */
        public int f2892p;

        /* renamed from: q */
        public CharSequence f2893q;

        /* renamed from: r */
        public PendingIntent f2894r;

        /* renamed from: s */
        private final RemoteInput[] f2895s;

        /* renamed from: t */
        private final RemoteInput[] f2896t;

        /* renamed from: u */
        private boolean f2897u;

        /* renamed from: v */
        private final int f2898v;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface SemanticAction {
        }

        /* renamed from: androidx.core.app.NotificationCompat$Action$b */
        /* loaded from: classes.dex */
        public interface AbstractC0346b {
            /* renamed from: a */
            C0345a mo36433a(C0345a aVar);
        }

        public Action(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Action(int i, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, RemoteInput[] remoteInputArr2, boolean z, int i2, boolean z2) {
            this.f2891o = true;
            this.f2892p = i;
            this.f2893q = C0350c.m36357f(charSequence);
            this.f2894r = pendingIntent;
            this.f2890n = bundle == null ? new Bundle() : bundle;
            this.f2895s = remoteInputArr;
            this.f2896t = remoteInputArr2;
            this.f2897u = z;
            this.f2898v = i2;
            this.f2891o = z2;
        }

        /* renamed from: a */
        public int m36452a() {
            return this.f2892p;
        }

        /* renamed from: b */
        public CharSequence m36451b() {
            return this.f2893q;
        }

        /* renamed from: c */
        public PendingIntent m36450c() {
            return this.f2894r;
        }

        /* renamed from: d */
        public Bundle m36449d() {
            return this.f2890n;
        }

        /* renamed from: e */
        public boolean m36448e() {
            return this.f2897u;
        }

        /* renamed from: f */
        public RemoteInput[] m36447f() {
            return this.f2895s;
        }

        /* renamed from: g */
        public int m36446g() {
            return this.f2898v;
        }

        /* renamed from: h */
        public RemoteInput[] m36445h() {
            return this.f2896t;
        }

        /* renamed from: i */
        public boolean m36444i() {
            return this.f2891o;
        }

        /* renamed from: androidx.core.app.NotificationCompat$Action$a */
        /* loaded from: classes.dex */
        public static final class C0345a {

            /* renamed from: a */
            private final int f2899a;

            /* renamed from: b */
            private final CharSequence f2900b;

            /* renamed from: c */
            private final PendingIntent f2901c;

            /* renamed from: d */
            private boolean f2902d;

            /* renamed from: e */
            private final Bundle f2903e;

            /* renamed from: f */
            private ArrayList<RemoteInput> f2904f;

            /* renamed from: g */
            private int f2905g;

            /* renamed from: h */
            private boolean f2906h;

            public C0345a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
                this(i, charSequence, pendingIntent, new Bundle(), null, true, 0, true);
            }

            public C0345a(Action action) {
                this(action.f2892p, action.f2893q, action.f2894r, new Bundle(action.f2890n), action.m36447f(), action.m36448e(), action.m36446g(), action.f2891o);
            }

            private C0345a(int i, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, boolean z, int i2, boolean z2) {
                this.f2902d = true;
                this.f2906h = true;
                this.f2899a = i;
                this.f2900b = C0350c.m36357f(charSequence);
                this.f2901c = pendingIntent;
                this.f2903e = bundle;
                this.f2904f = remoteInputArr == null ? null : new ArrayList<>(Arrays.asList(remoteInputArr));
                this.f2902d = z;
                this.f2905g = i2;
                this.f2906h = z2;
            }

            /* renamed from: a */
            public C0345a m36441a(Bundle bundle) {
                if (bundle != null) {
                    this.f2903e.putAll(bundle);
                }
                return this;
            }

            /* renamed from: a */
            public Bundle m36443a() {
                return this.f2903e;
            }

            /* renamed from: a */
            public C0345a m36439a(RemoteInput remoteInput) {
                if (this.f2904f == null) {
                    this.f2904f = new ArrayList<>();
                }
                this.f2904f.add(remoteInput);
                return this;
            }

            /* renamed from: a */
            public C0345a m36438a(boolean z) {
                this.f2902d = z;
                return this;
            }

            /* renamed from: a */
            public C0345a m36442a(int i) {
                this.f2905g = i;
                return this;
            }

            /* renamed from: b */
            public C0345a m36436b(boolean z) {
                this.f2906h = z;
                return this;
            }

            /* renamed from: a */
            public C0345a m36440a(AbstractC0346b bVar) {
                bVar.mo36433a(this);
                return this;
            }

            /* renamed from: b */
            public Action m36437b() {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<RemoteInput> arrayList3 = this.f2904f;
                if (arrayList3 != null) {
                    Iterator<RemoteInput> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        RemoteInput next = it.next();
                        if (next.m36207e()) {
                            arrayList.add(next);
                        } else {
                            arrayList2.add(next);
                        }
                    }
                }
                return new Action(this.f2899a, this.f2900b, this.f2901c, this.f2903e, arrayList2.isEmpty() ? null : (RemoteInput[]) arrayList2.toArray(new RemoteInput[arrayList2.size()]), arrayList.isEmpty() ? null : (RemoteInput[]) arrayList.toArray(new RemoteInput[arrayList.size()]), this.f2902d, this.f2905g, this.f2906h);
            }
        }

        /* renamed from: androidx.core.app.NotificationCompat$Action$c */
        /* loaded from: classes.dex */
        public static final class C0347c implements AbstractC0346b {

            /* renamed from: a */
            private static final String f2907a = "android.wearable.EXTENSIONS";

            /* renamed from: b */
            private static final String f2908b = "flags";

            /* renamed from: c */
            private static final String f2909c = "inProgressLabel";

            /* renamed from: d */
            private static final String f2910d = "confirmLabel";

            /* renamed from: e */
            private static final String f2911e = "cancelLabel";

            /* renamed from: f */
            private static final int f2912f = 1;

            /* renamed from: g */
            private static final int f2913g = 2;

            /* renamed from: h */
            private static final int f2914h = 4;

            /* renamed from: i */
            private static final int f2915i = 1;

            /* renamed from: j */
            private int f2916j;

            /* renamed from: k */
            private CharSequence f2917k;

            /* renamed from: l */
            private CharSequence f2918l;

            /* renamed from: m */
            private CharSequence f2919m;

            public C0347c() {
                this.f2916j = 1;
            }

            public C0347c(Action action) {
                this.f2916j = 1;
                Bundle bundle = action.m36449d().getBundle(f2907a);
                if (bundle != null) {
                    this.f2916j = bundle.getInt(f2908b, 1);
                    this.f2917k = bundle.getCharSequence(f2909c);
                    this.f2918l = bundle.getCharSequence(f2910d);
                    this.f2919m = bundle.getCharSequence(f2911e);
                }
            }

            @Override // androidx.core.app.NotificationCompat.Action.AbstractC0346b
            /* renamed from: a */
            public C0345a mo36433a(C0345a aVar) {
                Bundle bundle = new Bundle();
                int i = this.f2916j;
                if (i != 1) {
                    bundle.putInt(f2908b, i);
                }
                CharSequence charSequence = this.f2917k;
                if (charSequence != null) {
                    bundle.putCharSequence(f2909c, charSequence);
                }
                CharSequence charSequence2 = this.f2918l;
                if (charSequence2 != null) {
                    bundle.putCharSequence(f2910d, charSequence2);
                }
                CharSequence charSequence3 = this.f2919m;
                if (charSequence3 != null) {
                    bundle.putCharSequence(f2911e, charSequence3);
                }
                aVar.m36443a().putBundle(f2907a, bundle);
                return aVar;
            }

            /* renamed from: a */
            public C0347c clone() {
                C0347c cVar = new C0347c();
                cVar.f2916j = this.f2916j;
                cVar.f2917k = this.f2917k;
                cVar.f2918l = this.f2918l;
                cVar.f2919m = this.f2919m;
                return cVar;
            }

            /* renamed from: a */
            public C0347c m36431a(boolean z) {
                m36434a(1, z);
                return this;
            }

            /* renamed from: b */
            public boolean m36430b() {
                return (this.f2916j & 1) != 0;
            }

            /* renamed from: a */
            private void m36434a(int i, boolean z) {
                if (z) {
                    this.f2916j = i | this.f2916j;
                    return;
                }
                this.f2916j = (~i) & this.f2916j;
            }

            @Deprecated
            /* renamed from: a */
            public C0347c m36432a(CharSequence charSequence) {
                this.f2917k = charSequence;
                return this;
            }

            @Deprecated
            /* renamed from: c */
            public CharSequence m36427c() {
                return this.f2917k;
            }

            @Deprecated
            /* renamed from: b */
            public C0347c m36429b(CharSequence charSequence) {
                this.f2918l = charSequence;
                return this;
            }

            @Deprecated
            /* renamed from: d */
            public CharSequence m36424d() {
                return this.f2918l;
            }

            @Deprecated
            /* renamed from: c */
            public C0347c m36426c(CharSequence charSequence) {
                this.f2919m = charSequence;
                return this;
            }

            @Deprecated
            /* renamed from: e */
            public CharSequence m36423e() {
                return this.f2919m;
            }

            /* renamed from: b */
            public C0347c m36428b(boolean z) {
                m36434a(2, z);
                return this;
            }

            /* renamed from: f */
            public boolean m36422f() {
                return (this.f2916j & 2) != 0;
            }

            /* renamed from: c */
            public C0347c m36425c(boolean z) {
                m36434a(4, z);
                return this;
            }

            /* renamed from: g */
            public boolean m36421g() {
                return (this.f2916j & 4) != 0;
            }
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$j */
    /* loaded from: classes.dex */
    public static final class C0360j implements AbstractC0355f {

        /* renamed from: A */
        private static final int f3019A = 4;

        /* renamed from: B */
        private static final int f3020B = 8;

        /* renamed from: C */
        private static final int f3021C = 16;

        /* renamed from: D */
        private static final int f3022D = 32;

        /* renamed from: E */
        private static final int f3023E = 64;

        /* renamed from: F */
        private static final int f3024F = 1;

        /* renamed from: G */
        private static final int f3025G = 8388613;

        /* renamed from: H */
        private static final int f3026H = 80;

        /* renamed from: a */
        public static final int f3027a = -1;
        @Deprecated

        /* renamed from: b */
        public static final int f3028b = 0;
        @Deprecated

        /* renamed from: c */
        public static final int f3029c = 1;
        @Deprecated

        /* renamed from: d */
        public static final int f3030d = 2;
        @Deprecated

        /* renamed from: e */
        public static final int f3031e = 3;
        @Deprecated

        /* renamed from: f */
        public static final int f3032f = 4;
        @Deprecated

        /* renamed from: g */
        public static final int f3033g = 5;
        @Deprecated

        /* renamed from: h */
        public static final int f3034h = 0;
        @Deprecated

        /* renamed from: i */
        public static final int f3035i = -1;

        /* renamed from: j */
        private static final String f3036j = "android.wearable.EXTENSIONS";

        /* renamed from: k */
        private static final String f3037k = "actions";

        /* renamed from: l */
        private static final String f3038l = "flags";

        /* renamed from: m */
        private static final String f3039m = "displayIntent";

        /* renamed from: n */
        private static final String f3040n = "pages";

        /* renamed from: o */
        private static final String f3041o = "background";

        /* renamed from: p */
        private static final String f3042p = "contentIcon";

        /* renamed from: q */
        private static final String f3043q = "contentIconGravity";

        /* renamed from: r */
        private static final String f3044r = "contentActionIndex";

        /* renamed from: s */
        private static final String f3045s = "customSizePreset";

        /* renamed from: t */
        private static final String f3046t = "customContentHeight";

        /* renamed from: u */
        private static final String f3047u = "gravity";

        /* renamed from: v */
        private static final String f3048v = "hintScreenTimeout";

        /* renamed from: w */
        private static final String f3049w = "dismissalId";

        /* renamed from: x */
        private static final String f3050x = "bridgeTag";

        /* renamed from: y */
        private static final int f3051y = 1;

        /* renamed from: z */
        private static final int f3052z = 2;

        /* renamed from: I */
        private ArrayList<Action> f3053I;

        /* renamed from: J */
        private int f3054J;

        /* renamed from: K */
        private PendingIntent f3055K;

        /* renamed from: L */
        private ArrayList<Notification> f3056L;

        /* renamed from: M */
        private Bitmap f3057M;

        /* renamed from: N */
        private int f3058N;

        /* renamed from: O */
        private int f3059O;

        /* renamed from: P */
        private int f3060P;

        /* renamed from: Q */
        private int f3061Q;

        /* renamed from: R */
        private int f3062R;

        /* renamed from: S */
        private int f3063S;

        /* renamed from: T */
        private int f3064T;

        /* renamed from: U */
        private String f3065U;

        /* renamed from: V */
        private String f3066V;

        public C0360j() {
            this.f3053I = new ArrayList<>();
            this.f3054J = 1;
            this.f3056L = new ArrayList<>();
            this.f3059O = 8388613;
            this.f3060P = -1;
            this.f3061Q = 0;
            this.f3063S = 80;
        }

        public C0360j(Notification notification) {
            this.f3053I = new ArrayList<>();
            this.f3054J = 1;
            this.f3056L = new ArrayList<>();
            this.f3059O = 8388613;
            this.f3060P = -1;
            this.f3061Q = 0;
            this.f3063S = 80;
            Bundle a = NotificationCompat.m36468a(notification);
            Bundle bundle = a != null ? a.getBundle(f3036j) : null;
            if (bundle != null) {
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(f3037k);
                if (Build.VERSION.SDK_INT >= 16 && parcelableArrayList != null) {
                    Action[] actionArr = new Action[parcelableArrayList.size()];
                    for (int i = 0; i < actionArr.length; i++) {
                        if (Build.VERSION.SDK_INT >= 20) {
                            actionArr[i] = NotificationCompat.m36469a((Notification.Action) parcelableArrayList.get(i));
                        } else if (Build.VERSION.SDK_INT >= 16) {
                            actionArr[i] = NotificationCompatJellybean.m36115a((Bundle) parcelableArrayList.get(i));
                        }
                    }
                    Collections.addAll(this.f3053I, actionArr);
                }
                this.f3054J = bundle.getInt(f3038l, 1);
                this.f3055K = (PendingIntent) bundle.getParcelable(f3039m);
                Notification[] a2 = NotificationCompat.m36466a(bundle, f3040n);
                if (a2 != null) {
                    Collections.addAll(this.f3056L, a2);
                }
                this.f3057M = (Bitmap) bundle.getParcelable(f3041o);
                this.f3058N = bundle.getInt(f3042p);
                this.f3059O = bundle.getInt(f3043q, 8388613);
                this.f3060P = bundle.getInt(f3044r, -1);
                this.f3061Q = bundle.getInt(f3045s, 0);
                this.f3062R = bundle.getInt(f3046t);
                this.f3063S = bundle.getInt(f3047u, 80);
                this.f3064T = bundle.getInt(f3048v);
                this.f3065U = bundle.getString(f3049w);
                this.f3066V = bundle.getString(f3050x);
            }
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0355f
        /* renamed from: a */
        public C0350c mo36276a(C0350c cVar) {
            Bundle bundle = new Bundle();
            if (!this.f3053I.isEmpty()) {
                if (Build.VERSION.SDK_INT >= 16) {
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.f3053I.size());
                    Iterator<Action> it = this.f3053I.iterator();
                    while (it.hasNext()) {
                        Action next = it.next();
                        if (Build.VERSION.SDK_INT >= 20) {
                            arrayList.add(m36270b(next));
                        } else if (Build.VERSION.SDK_INT >= 16) {
                            arrayList.add(NotificationCompatJellybean.m36113a(next));
                        }
                    }
                    bundle.putParcelableArrayList(f3037k, arrayList);
                } else {
                    bundle.putParcelableArrayList(f3037k, null);
                }
            }
            int i = this.f3054J;
            if (i != 1) {
                bundle.putInt(f3038l, i);
            }
            PendingIntent pendingIntent = this.f3055K;
            if (pendingIntent != null) {
                bundle.putParcelable(f3039m, pendingIntent);
            }
            if (!this.f3056L.isEmpty()) {
                ArrayList<Notification> arrayList2 = this.f3056L;
                bundle.putParcelableArray(f3040n, (Parcelable[]) arrayList2.toArray(new Notification[arrayList2.size()]));
            }
            Bitmap bitmap = this.f3057M;
            if (bitmap != null) {
                bundle.putParcelable(f3041o, bitmap);
            }
            int i2 = this.f3058N;
            if (i2 != 0) {
                bundle.putInt(f3042p, i2);
            }
            int i3 = this.f3059O;
            if (i3 != 8388613) {
                bundle.putInt(f3043q, i3);
            }
            int i4 = this.f3060P;
            if (i4 != -1) {
                bundle.putInt(f3044r, i4);
            }
            int i5 = this.f3061Q;
            if (i5 != 0) {
                bundle.putInt(f3045s, i5);
            }
            int i6 = this.f3062R;
            if (i6 != 0) {
                bundle.putInt(f3046t, i6);
            }
            int i7 = this.f3063S;
            if (i7 != 80) {
                bundle.putInt(f3047u, i7);
            }
            int i8 = this.f3064T;
            if (i8 != 0) {
                bundle.putInt(f3048v, i8);
            }
            String str = this.f3065U;
            if (str != null) {
                bundle.putString(f3049w, str);
            }
            String str2 = this.f3066V;
            if (str2 != null) {
                bundle.putString(f3050x, str2);
            }
            cVar.m36413a().putBundle(f3036j, bundle);
            return cVar;
        }

        @RequiresApi(20)
        /* renamed from: b */
        private static Notification.Action m36270b(Action action) {
            Bundle bundle;
            Notification.Action.Builder builder = new Notification.Action.Builder(action.m36452a(), action.m36451b(), action.m36450c());
            if (action.m36449d() != null) {
                bundle = new Bundle(action.m36449d());
            } else {
                bundle = new Bundle();
            }
            bundle.putBoolean("android.support.allowGeneratedReplies", action.m36448e());
            if (Build.VERSION.SDK_INT >= 24) {
                builder.setAllowGeneratedReplies(action.m36448e());
            }
            builder.addExtras(bundle);
            RemoteInput[] f = action.m36447f();
            if (f != null) {
                for (RemoteInput remoteInput : RemoteInput.m36214a(f)) {
                    builder.addRemoteInput(remoteInput);
                }
            }
            return builder.build();
        }

        /* renamed from: a */
        public C0360j clone() {
            C0360j jVar = new C0360j();
            jVar.f3053I = new ArrayList<>(this.f3053I);
            jVar.f3054J = this.f3054J;
            jVar.f3055K = this.f3055K;
            jVar.f3056L = new ArrayList<>(this.f3056L);
            jVar.f3057M = this.f3057M;
            jVar.f3058N = this.f3058N;
            jVar.f3059O = this.f3059O;
            jVar.f3060P = this.f3060P;
            jVar.f3061Q = this.f3061Q;
            jVar.f3062R = this.f3062R;
            jVar.f3063S = this.f3063S;
            jVar.f3064T = this.f3064T;
            jVar.f3065U = this.f3065U;
            jVar.f3066V = this.f3066V;
            return jVar;
        }

        /* renamed from: a */
        public C0360j m36277a(Action action) {
            this.f3053I.add(action);
            return this;
        }

        /* renamed from: a */
        public C0360j m36274a(List<Action> list) {
            this.f3053I.addAll(list);
            return this;
        }

        /* renamed from: b */
        public C0360j m36272b() {
            this.f3053I.clear();
            return this;
        }

        /* renamed from: c */
        public List<Action> m36266c() {
            return this.f3053I;
        }

        @Deprecated
        /* renamed from: a */
        public C0360j m36279a(PendingIntent pendingIntent) {
            this.f3055K = pendingIntent;
            return this;
        }

        @Deprecated
        /* renamed from: d */
        public PendingIntent m36263d() {
            return this.f3055K;
        }

        @Deprecated
        /* renamed from: a */
        public C0360j m36280a(Notification notification) {
            this.f3056L.add(notification);
            return this;
        }

        @Deprecated
        /* renamed from: b */
        public C0360j m36268b(List<Notification> list) {
            this.f3056L.addAll(list);
            return this;
        }

        @Deprecated
        /* renamed from: e */
        public C0360j m36260e() {
            this.f3056L.clear();
            return this;
        }

        @Deprecated
        /* renamed from: f */
        public List<Notification> m36257f() {
            return this.f3056L;
        }

        @Deprecated
        /* renamed from: a */
        public C0360j m36278a(Bitmap bitmap) {
            this.f3057M = bitmap;
            return this;
        }

        @Deprecated
        /* renamed from: g */
        public Bitmap m36254g() {
            return this.f3057M;
        }

        @Deprecated
        /* renamed from: a */
        public C0360j m36282a(int i) {
            this.f3058N = i;
            return this;
        }

        @Deprecated
        /* renamed from: h */
        public int m36251h() {
            return this.f3058N;
        }

        @Deprecated
        /* renamed from: b */
        public C0360j m36271b(int i) {
            this.f3059O = i;
            return this;
        }

        @Deprecated
        /* renamed from: i */
        public int m36250i() {
            return this.f3059O;
        }

        /* renamed from: c */
        public C0360j m36265c(int i) {
            this.f3060P = i;
            return this;
        }

        /* renamed from: j */
        public int m36249j() {
            return this.f3060P;
        }

        @Deprecated
        /* renamed from: d */
        public C0360j m36262d(int i) {
            this.f3063S = i;
            return this;
        }

        @Deprecated
        /* renamed from: k */
        public int m36248k() {
            return this.f3063S;
        }

        @Deprecated
        /* renamed from: e */
        public C0360j m36259e(int i) {
            this.f3061Q = i;
            return this;
        }

        @Deprecated
        /* renamed from: l */
        public int m36247l() {
            return this.f3061Q;
        }

        @Deprecated
        /* renamed from: f */
        public C0360j m36256f(int i) {
            this.f3062R = i;
            return this;
        }

        @Deprecated
        /* renamed from: m */
        public int m36246m() {
            return this.f3062R;
        }

        /* renamed from: a */
        public C0360j m36273a(boolean z) {
            m36281a(8, z);
            return this;
        }

        /* renamed from: n */
        public boolean m36245n() {
            return (this.f3054J & 8) != 0;
        }

        /* renamed from: b */
        public C0360j m36267b(boolean z) {
            m36281a(1, z);
            return this;
        }

        /* renamed from: o */
        public boolean m36244o() {
            return (this.f3054J & 1) != 0;
        }

        @Deprecated
        /* renamed from: c */
        public C0360j m36264c(boolean z) {
            m36281a(2, z);
            return this;
        }

        @Deprecated
        /* renamed from: p */
        public boolean m36243p() {
            return (this.f3054J & 2) != 0;
        }

        @Deprecated
        /* renamed from: d */
        public C0360j m36261d(boolean z) {
            m36281a(4, z);
            return this;
        }

        @Deprecated
        /* renamed from: q */
        public boolean m36242q() {
            return (this.f3054J & 4) != 0;
        }

        @Deprecated
        /* renamed from: e */
        public C0360j m36258e(boolean z) {
            m36281a(16, z);
            return this;
        }

        @Deprecated
        /* renamed from: r */
        public boolean m36241r() {
            return (this.f3054J & 16) != 0;
        }

        @Deprecated
        /* renamed from: g */
        public C0360j m36253g(int i) {
            this.f3064T = i;
            return this;
        }

        @Deprecated
        /* renamed from: s */
        public int m36240s() {
            return this.f3064T;
        }

        @Deprecated
        /* renamed from: f */
        public C0360j m36255f(boolean z) {
            m36281a(32, z);
            return this;
        }

        @Deprecated
        /* renamed from: t */
        public boolean m36239t() {
            return (this.f3054J & 32) != 0;
        }

        /* renamed from: g */
        public C0360j m36252g(boolean z) {
            m36281a(64, z);
            return this;
        }

        /* renamed from: u */
        public boolean m36238u() {
            return (this.f3054J & 64) != 0;
        }

        /* renamed from: a */
        public C0360j m36275a(String str) {
            this.f3065U = str;
            return this;
        }

        /* renamed from: v */
        public String m36237v() {
            return this.f3065U;
        }

        /* renamed from: b */
        public C0360j m36269b(String str) {
            this.f3066V = str;
            return this;
        }

        /* renamed from: w */
        public String m36236w() {
            return this.f3066V;
        }

        /* renamed from: a */
        private void m36281a(int i, boolean z) {
            if (z) {
                this.f3054J = i | this.f3054J;
                return;
            }
            this.f3054J = (~i) & this.f3054J;
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$d */
    /* loaded from: classes.dex */
    public static final class C0351d implements AbstractC0355f {
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: a */
        static final String f2966a = "android.car.EXTENSIONS";
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: b */
        static final String f2967b = "invisible_actions";

        /* renamed from: c */
        private static final String f2968c = "large_icon";

        /* renamed from: d */
        private static final String f2969d = "car_conversation";

        /* renamed from: e */
        private static final String f2970e = "app_color";

        /* renamed from: f */
        private static final String f2971f = "author";

        /* renamed from: g */
        private static final String f2972g = "text";

        /* renamed from: h */
        private static final String f2973h = "messages";

        /* renamed from: i */
        private static final String f2974i = "remote_input";

        /* renamed from: j */
        private static final String f2975j = "on_reply";

        /* renamed from: k */
        private static final String f2976k = "on_read";

        /* renamed from: l */
        private static final String f2977l = "participants";

        /* renamed from: m */
        private static final String f2978m = "timestamp";

        /* renamed from: n */
        private Bitmap f2979n;

        /* renamed from: o */
        private C0352a f2980o;

        /* renamed from: p */
        private int f2981p;

        public C0351d() {
            this.f2981p = 0;
        }

        public C0351d(Notification notification) {
            this.f2981p = 0;
            if (Build.VERSION.SDK_INT >= 21) {
                Bundle bundle = NotificationCompat.m36468a(notification) == null ? null : NotificationCompat.m36468a(notification).getBundle(f2966a);
                if (bundle != null) {
                    this.f2979n = (Bitmap) bundle.getParcelable(f2968c);
                    this.f2981p = bundle.getInt(f2970e, 0);
                    this.f2980o = m36344a(bundle.getBundle(f2969d));
                }
            }
        }

        @RequiresApi(21)
        /* renamed from: a */
        private static C0352a m36344a(@Nullable Bundle bundle) {
            String[] strArr;
            RemoteInput remoteInput = null;
            if (bundle == null) {
                return null;
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray(f2973h);
            if (parcelableArray != null) {
                String[] strArr2 = new String[parcelableArray.length];
                boolean z = false;
                int i = 0;
                while (true) {
                    if (i >= strArr2.length) {
                        z = true;
                        break;
                    } else if (!(parcelableArray[i] instanceof Bundle)) {
                        break;
                    } else {
                        strArr2[i] = ((Bundle) parcelableArray[i]).getString("text");
                        if (strArr2[i] == null) {
                            break;
                        }
                        i++;
                    }
                }
                if (!z) {
                    return null;
                }
                strArr = strArr2;
            } else {
                strArr = null;
            }
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(f2976k);
            PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable(f2975j);
            RemoteInput remoteInput2 = (RemoteInput) bundle.getParcelable(f2974i);
            String[] stringArray = bundle.getStringArray(f2977l);
            if (stringArray == null || stringArray.length != 1) {
                return null;
            }
            if (remoteInput2 != null) {
                remoteInput = new RemoteInput(remoteInput2.getResultKey(), remoteInput2.getLabel(), remoteInput2.getChoices(), remoteInput2.getAllowFreeFormInput(), remoteInput2.getExtras(), null);
            }
            return new C0352a(strArr, remoteInput, pendingIntent2, pendingIntent, stringArray, bundle.getLong("timestamp"));
        }

        @RequiresApi(21)
        /* renamed from: b */
        private static Bundle m36341b(@NonNull C0352a aVar) {
            Bundle bundle = new Bundle();
            String str = (aVar.m36335e() == null || aVar.m36335e().length <= 1) ? null : aVar.m36335e()[0];
            Parcelable[] parcelableArr = new Parcelable[aVar.m36339a().length];
            for (int i = 0; i < parcelableArr.length; i++) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("text", aVar.m36339a()[i]);
                bundle2.putString(f2971f, str);
                parcelableArr[i] = bundle2;
            }
            bundle.putParcelableArray(f2973h, parcelableArr);
            RemoteInput b = aVar.m36338b();
            if (b != null) {
                bundle.putParcelable(f2974i, new RemoteInput.Builder(b.m36221a()).setLabel(b.m36212b()).setChoices(b.m36210c()).setAllowFreeFormInput(b.m36206f()).addExtras(b.m36205g()).build());
            }
            bundle.putParcelable(f2975j, aVar.m36337c());
            bundle.putParcelable(f2976k, aVar.m36336d());
            bundle.putStringArray(f2977l, aVar.m36335e());
            bundle.putLong("timestamp", aVar.m36333g());
            return bundle;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0355f
        /* renamed from: a */
        public C0350c mo36276a(C0350c cVar) {
            if (Build.VERSION.SDK_INT < 21) {
                return cVar;
            }
            Bundle bundle = new Bundle();
            Bitmap bitmap = this.f2979n;
            if (bitmap != null) {
                bundle.putParcelable(f2968c, bitmap);
            }
            int i = this.f2981p;
            if (i != 0) {
                bundle.putInt(f2970e, i);
            }
            C0352a aVar = this.f2980o;
            if (aVar != null) {
                bundle.putBundle(f2969d, m36341b(aVar));
            }
            cVar.m36413a().putBundle(f2966a, bundle);
            return cVar;
        }

        /* renamed from: a */
        public C0351d m36346a(@ColorInt int i) {
            this.f2981p = i;
            return this;
        }

        @ColorInt
        /* renamed from: a */
        public int m36347a() {
            return this.f2981p;
        }

        /* renamed from: a */
        public C0351d m36345a(Bitmap bitmap) {
            this.f2979n = bitmap;
            return this;
        }

        /* renamed from: b */
        public Bitmap m36342b() {
            return this.f2979n;
        }

        /* renamed from: a */
        public C0351d m36343a(C0352a aVar) {
            this.f2980o = aVar;
            return this;
        }

        /* renamed from: c */
        public C0352a m36340c() {
            return this.f2980o;
        }

        /* renamed from: androidx.core.app.NotificationCompat$d$a */
        /* loaded from: classes.dex */
        public static class C0352a {

            /* renamed from: a */
            private final String[] f2982a;

            /* renamed from: b */
            private final RemoteInput f2983b;

            /* renamed from: c */
            private final PendingIntent f2984c;

            /* renamed from: d */
            private final PendingIntent f2985d;

            /* renamed from: e */
            private final String[] f2986e;

            /* renamed from: f */
            private final long f2987f;

            C0352a(String[] strArr, RemoteInput remoteInput, PendingIntent pendingIntent, PendingIntent pendingIntent2, String[] strArr2, long j) {
                this.f2982a = strArr;
                this.f2983b = remoteInput;
                this.f2985d = pendingIntent2;
                this.f2984c = pendingIntent;
                this.f2986e = strArr2;
                this.f2987f = j;
            }

            /* renamed from: a */
            public String[] m36339a() {
                return this.f2982a;
            }

            /* renamed from: b */
            public RemoteInput m36338b() {
                return this.f2983b;
            }

            /* renamed from: c */
            public PendingIntent m36337c() {
                return this.f2984c;
            }

            /* renamed from: d */
            public PendingIntent m36336d() {
                return this.f2985d;
            }

            /* renamed from: e */
            public String[] m36335e() {
                return this.f2986e;
            }

            /* renamed from: f */
            public String m36334f() {
                String[] strArr = this.f2986e;
                if (strArr.length > 0) {
                    return strArr[0];
                }
                return null;
            }

            /* renamed from: g */
            public long m36333g() {
                return this.f2987f;
            }

            /* renamed from: androidx.core.app.NotificationCompat$d$a$a */
            /* loaded from: classes.dex */
            public static class C0353a {

                /* renamed from: a */
                private final List<String> f2988a = new ArrayList();

                /* renamed from: b */
                private final String f2989b;

                /* renamed from: c */
                private RemoteInput f2990c;

                /* renamed from: d */
                private PendingIntent f2991d;

                /* renamed from: e */
                private PendingIntent f2992e;

                /* renamed from: f */
                private long f2993f;

                public C0353a(String str) {
                    this.f2989b = str;
                }

                /* renamed from: a */
                public C0353a m36328a(String str) {
                    this.f2988a.add(str);
                    return this;
                }

                /* renamed from: a */
                public C0353a m36329a(PendingIntent pendingIntent, RemoteInput remoteInput) {
                    this.f2990c = remoteInput;
                    this.f2992e = pendingIntent;
                    return this;
                }

                /* renamed from: a */
                public C0353a m36330a(PendingIntent pendingIntent) {
                    this.f2991d = pendingIntent;
                    return this;
                }

                /* renamed from: a */
                public C0353a m36331a(long j) {
                    this.f2993f = j;
                    return this;
                }

                /* renamed from: a */
                public C0352a m36332a() {
                    List<String> list = this.f2988a;
                    return new C0352a((String[]) list.toArray(new String[list.size()]), this.f2990c, this.f2992e, this.f2991d, new String[]{this.f2989b}, this.f2993f);
                }
            }
        }
    }

    /* renamed from: a */
    static Notification[] m36466a(Bundle bundle, String str) {
        Parcelable[] parcelableArray = bundle.getParcelableArray(str);
        if ((parcelableArray instanceof Notification[]) || parcelableArray == null) {
            return (Notification[]) parcelableArray;
        }
        Notification[] notificationArr = new Notification[parcelableArray.length];
        for (int i = 0; i < parcelableArray.length; i++) {
            notificationArr[i] = (Notification) parcelableArray[i];
        }
        bundle.putParcelableArray(str, notificationArr);
        return notificationArr;
    }

    @Nullable
    /* renamed from: a */
    public static Bundle m36468a(Notification notification) {
        if (Build.VERSION.SDK_INT >= 19) {
            return notification.extras;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return NotificationCompatJellybean.m36117a(notification);
        }
        return null;
    }

    /* renamed from: b */
    public static int m36465b(Notification notification) {
        if (Build.VERSION.SDK_INT >= 19) {
            if (notification.actions != null) {
                return notification.actions.length;
            }
            return 0;
        } else if (Build.VERSION.SDK_INT >= 16) {
            return NotificationCompatJellybean.m36108b(notification);
        } else {
            return 0;
        }
    }

    /* renamed from: a */
    public static Action m36467a(Notification notification, int i) {
        if (Build.VERSION.SDK_INT >= 20) {
            return m36469a(notification.actions[i]);
        }
        Bundle bundle = null;
        if (Build.VERSION.SDK_INT >= 19) {
            Notification.Action action = notification.actions[i];
            SparseArray sparseParcelableArray = notification.extras.getSparseParcelableArray(NotificationCompatExtras.f3150e);
            if (sparseParcelableArray != null) {
                bundle = (Bundle) sparseParcelableArray.get(i);
            }
            return NotificationCompatJellybean.m36119a(action.icon, action.title, action.actionIntent, bundle);
        } else if (Build.VERSION.SDK_INT >= 16) {
            return NotificationCompatJellybean.m36116a(notification, i);
        } else {
            return null;
        }
    }

    @RequiresApi(20)
    /* renamed from: a */
    static Action m36469a(Notification.Action action) {
        RemoteInput[] remoteInputArr;
        boolean z;
        int i;
        RemoteInput[] remoteInputs = action.getRemoteInputs();
        if (remoteInputs == null) {
            remoteInputArr = null;
        } else {
            RemoteInput[] remoteInputArr2 = new RemoteInput[remoteInputs.length];
            for (int i2 = 0; i2 < remoteInputs.length; i2++) {
                RemoteInput remoteInput = remoteInputs[i2];
                remoteInputArr2[i2] = new RemoteInput(remoteInput.getResultKey(), remoteInput.getLabel(), remoteInput.getChoices(), remoteInput.getAllowFreeFormInput(), remoteInput.getExtras(), null);
            }
            remoteInputArr = remoteInputArr2;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            z = action.getExtras().getBoolean("android.support.allowGeneratedReplies") || action.getAllowGeneratedReplies();
        } else {
            z = action.getExtras().getBoolean("android.support.allowGeneratedReplies");
        }
        boolean z2 = action.getExtras().getBoolean("android.support.action.showsUserInterface", true);
        if (Build.VERSION.SDK_INT >= 28) {
            i = action.getSemanticAction();
        } else {
            i = action.getExtras().getInt("android.support.action.semanticAction", 0);
        }
        return new Action(action.icon, action.title, action.actionIntent, action.getExtras(), remoteInputArr, null, z, i, z2);
    }

    @RequiresApi(21)
    /* renamed from: c */
    public static List<Action> m36464c(Notification notification) {
        Bundle bundle;
        ArrayList arrayList = new ArrayList();
        Bundle bundle2 = notification.extras.getBundle("android.car.EXTENSIONS");
        if (!(bundle2 == null || (bundle = bundle2.getBundle("invisible_actions")) == null)) {
            for (int i = 0; i < bundle.size(); i++) {
                arrayList.add(NotificationCompatJellybean.m36115a(bundle.getBundle(Integer.toString(i))));
            }
        }
        return arrayList;
    }

    @RequiresApi(19)
    /* renamed from: d */
    public static CharSequence m36463d(Notification notification) {
        return notification.extras.getCharSequence(f2871u);
    }

    /* renamed from: e */
    public static String m36462e(Notification notification) {
        if (Build.VERSION.SDK_INT >= 21) {
            return notification.category;
        }
        return null;
    }

    /* renamed from: f */
    public static boolean m36461f(Notification notification) {
        if (Build.VERSION.SDK_INT >= 20) {
            return (notification.flags & 256) != 0;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return notification.extras.getBoolean(NotificationCompatExtras.f3146a);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return NotificationCompatJellybean.m36117a(notification).getBoolean(NotificationCompatExtras.f3146a);
        }
        return false;
    }

    /* renamed from: g */
    public static String m36460g(Notification notification) {
        if (Build.VERSION.SDK_INT >= 20) {
            return notification.getGroup();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return notification.extras.getString(NotificationCompatExtras.f3147b);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return NotificationCompatJellybean.m36117a(notification).getString(NotificationCompatExtras.f3147b);
        }
        return null;
    }

    /* renamed from: h */
    public static boolean m36459h(Notification notification) {
        if (Build.VERSION.SDK_INT >= 20) {
            return (notification.flags & 512) != 0;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return notification.extras.getBoolean(NotificationCompatExtras.f3148c);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return NotificationCompatJellybean.m36117a(notification).getBoolean(NotificationCompatExtras.f3148c);
        }
        return false;
    }

    /* renamed from: i */
    public static String m36458i(Notification notification) {
        if (Build.VERSION.SDK_INT >= 20) {
            return notification.getSortKey();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return notification.extras.getString(NotificationCompatExtras.f3149d);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return NotificationCompatJellybean.m36117a(notification).getString(NotificationCompatExtras.f3149d);
        }
        return null;
    }

    /* renamed from: j */
    public static String m36457j(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getChannelId();
        }
        return null;
    }

    /* renamed from: k */
    public static long m36456k(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getTimeoutAfter();
        }
        return 0L;
    }

    /* renamed from: l */
    public static int m36455l(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getBadgeIconType();
        }
        return 0;
    }

    /* renamed from: m */
    public static String m36454m(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getShortcutId();
        }
        return null;
    }

    /* renamed from: n */
    public static int m36453n(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getGroupAlertBehavior();
        }
        return 0;
    }
}
