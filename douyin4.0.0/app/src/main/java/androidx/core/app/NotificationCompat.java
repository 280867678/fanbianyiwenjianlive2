package androidx.core.app;

import android.annotation.SuppressLint;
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
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.C0440R;
import androidx.core.app.Person;
import androidx.core.graphics.drawable.IconCompat;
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
    public static final String f4129A = "android.infoText";

    /* renamed from: B */
    public static final String f4130B = "android.summaryText";

    /* renamed from: C */
    public static final String f4131C = "android.bigText";

    /* renamed from: D */
    public static final String f4132D = "android.icon";

    /* renamed from: E */
    public static final String f4133E = "android.largeIcon";

    /* renamed from: F */
    public static final String f4134F = "android.largeIcon.big";

    /* renamed from: G */
    public static final String f4135G = "android.progress";

    /* renamed from: H */
    public static final String f4136H = "android.progressMax";

    /* renamed from: I */
    public static final String f4137I = "android.progressIndeterminate";

    /* renamed from: J */
    public static final String f4138J = "android.showChronometer";

    /* renamed from: K */
    public static final String f4139K = "android.chronometerCountDown";

    /* renamed from: L */
    public static final String f4140L = "android.showWhen";

    /* renamed from: M */
    public static final String f4141M = "android.picture";

    /* renamed from: N */
    public static final String f4142N = "android.textLines";

    /* renamed from: O */
    public static final String f4143O = "android.template";

    /* renamed from: P */
    public static final String f4144P = "android.people";

    /* renamed from: Q */
    public static final String f4145Q = "android.backgroundImageUri";

    /* renamed from: R */
    public static final String f4146R = "android.mediaSession";

    /* renamed from: S */
    public static final String f4147S = "android.compactActions";

    /* renamed from: T */
    public static final String f4148T = "android.selfDisplayName";

    /* renamed from: U */
    public static final String f4149U = "android.messagingStyleUser";

    /* renamed from: V */
    public static final String f4150V = "android.conversationTitle";

    /* renamed from: W */
    public static final String f4151W = "android.messages";

    /* renamed from: X */
    public static final String f4152X = "android.isGroupConversation";

    /* renamed from: Y */
    public static final String f4153Y = "android.hiddenConversationTitle";

    /* renamed from: Z */
    public static final String f4154Z = "android.audioContents";

    /* renamed from: a */
    public static final int f4155a = -1;

    /* renamed from: aA */
    public static final String f4156aA = "silent";
    @ColorInt

    /* renamed from: aa */
    public static final int f4157aa = 0;

    /* renamed from: ab */
    public static final int f4158ab = 1;

    /* renamed from: ac */
    public static final int f4159ac = 0;

    /* renamed from: ad */
    public static final int f4160ad = -1;

    /* renamed from: ae */
    public static final String f4161ae = "call";

    /* renamed from: af */
    public static final String f4162af = "navigation";

    /* renamed from: ag */
    public static final String f4163ag = "msg";

    /* renamed from: ah */
    public static final String f4164ah = "email";

    /* renamed from: ai */
    public static final String f4165ai = "event";

    /* renamed from: aj */
    public static final String f4166aj = "promo";

    /* renamed from: ak */
    public static final String f4167ak = "alarm";

    /* renamed from: al */
    public static final String f4168al = "progress";

    /* renamed from: am */
    public static final String f4169am = "social";

    /* renamed from: an */
    public static final String f4170an = "err";

    /* renamed from: ao */
    public static final String f4171ao = "transport";

    /* renamed from: ap */
    public static final String f4172ap = "sys";

    /* renamed from: aq */
    public static final String f4173aq = "service";

    /* renamed from: ar */
    public static final String f4174ar = "reminder";

    /* renamed from: as */
    public static final String f4175as = "recommendation";

    /* renamed from: at */
    public static final String f4176at = "status";

    /* renamed from: au */
    public static final int f4177au = 0;

    /* renamed from: av */
    public static final int f4178av = 1;

    /* renamed from: aw */
    public static final int f4179aw = 2;

    /* renamed from: ax */
    public static final int f4180ax = 0;

    /* renamed from: ay */
    public static final int f4181ay = 1;

    /* renamed from: az */
    public static final int f4182az = 2;

    /* renamed from: b */
    public static final int f4183b = 1;

    /* renamed from: c */
    public static final int f4184c = 2;

    /* renamed from: d */
    public static final int f4185d = 4;

    /* renamed from: e */
    public static final int f4186e = -1;

    /* renamed from: f */
    public static final int f4187f = 1;

    /* renamed from: g */
    public static final int f4188g = 2;

    /* renamed from: h */
    public static final int f4189h = 4;

    /* renamed from: i */
    public static final int f4190i = 8;

    /* renamed from: j */
    public static final int f4191j = 16;

    /* renamed from: k */
    public static final int f4192k = 32;

    /* renamed from: l */
    public static final int f4193l = 64;
    @Deprecated

    /* renamed from: m */
    public static final int f4194m = 128;

    /* renamed from: n */
    public static final int f4195n = 256;

    /* renamed from: o */
    public static final int f4196o = 512;

    /* renamed from: p */
    public static final int f4197p = 4096;

    /* renamed from: q */
    public static final int f4198q = 0;

    /* renamed from: r */
    public static final int f4199r = -1;

    /* renamed from: s */
    public static final int f4200s = -2;

    /* renamed from: t */
    public static final int f4201t = 1;

    /* renamed from: u */
    public static final int f4202u = 2;

    /* renamed from: v */
    public static final String f4203v = "android.title";

    /* renamed from: w */
    public static final String f4204w = "android.title.big";

    /* renamed from: x */
    public static final String f4205x = "android.text";

    /* renamed from: y */
    public static final String f4206y = "android.subText";

    /* renamed from: z */
    public static final String f4207z = "android.remoteInputHistory";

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

    /* renamed from: androidx.core.app.NotificationCompat$g */
    /* loaded from: classes.dex */
    public interface AbstractC0471g {
        /* renamed from: a */
        C0466d mo40079a(C0466d dVar);
    }

    /* renamed from: androidx.core.app.NotificationCompat$d */
    /* loaded from: classes.dex */
    public static class C0466d {

        /* renamed from: T */
        private static final int f4272T = 5120;

        /* renamed from: A */
        boolean f4273A;

        /* renamed from: B */
        String f4274B;

        /* renamed from: C */
        Bundle f4275C;

        /* renamed from: D */
        int f4276D;

        /* renamed from: E */
        int f4277E;

        /* renamed from: F */
        Notification f4278F;

        /* renamed from: G */
        RemoteViews f4279G;

        /* renamed from: H */
        RemoteViews f4280H;

        /* renamed from: I */
        RemoteViews f4281I;

        /* renamed from: J */
        String f4282J;

        /* renamed from: K */
        int f4283K;

        /* renamed from: L */
        String f4284L;

        /* renamed from: M */
        long f4285M;

        /* renamed from: N */
        int f4286N;

        /* renamed from: O */
        boolean f4287O;

        /* renamed from: P */
        C0464c f4288P;

        /* renamed from: Q */
        Notification f4289Q;

        /* renamed from: R */
        boolean f4290R;
        @Deprecated

        /* renamed from: S */
        public ArrayList<String> f4291S;
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: a */
        public Context f4292a;
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: b */
        public ArrayList<Action> f4293b;

        /* renamed from: c */
        ArrayList<Action> f4294c;

        /* renamed from: d */
        CharSequence f4295d;

        /* renamed from: e */
        CharSequence f4296e;

        /* renamed from: f */
        PendingIntent f4297f;

        /* renamed from: g */
        PendingIntent f4298g;

        /* renamed from: h */
        RemoteViews f4299h;

        /* renamed from: i */
        Bitmap f4300i;

        /* renamed from: j */
        CharSequence f4301j;

        /* renamed from: k */
        int f4302k;

        /* renamed from: l */
        int f4303l;

        /* renamed from: m */
        boolean f4304m;

        /* renamed from: n */
        boolean f4305n;

        /* renamed from: o */
        boolean f4306o;

        /* renamed from: p */
        AbstractC0475j f4307p;

        /* renamed from: q */
        CharSequence f4308q;

        /* renamed from: r */
        CharSequence[] f4309r;

        /* renamed from: s */
        int f4310s;

        /* renamed from: t */
        int f4311t;

        /* renamed from: u */
        boolean f4312u;

        /* renamed from: v */
        String f4313v;

        /* renamed from: w */
        boolean f4314w;

        /* renamed from: x */
        String f4315x;

        /* renamed from: y */
        boolean f4316y;

        /* renamed from: z */
        boolean f4317z;

        public C0466d(@NonNull Context context, @NonNull String str) {
            this.f4293b = new ArrayList<>();
            this.f4294c = new ArrayList<>();
            this.f4304m = true;
            this.f4316y = false;
            this.f4276D = 0;
            this.f4277E = 0;
            this.f4283K = 0;
            this.f4286N = 0;
            this.f4289Q = new Notification();
            this.f4292a = context;
            this.f4282J = str;
            this.f4289Q.when = System.currentTimeMillis();
            this.f4289Q.audioStreamType = -1;
            this.f4303l = 0;
            this.f4291S = new ArrayList<>();
            this.f4287O = true;
        }

        @Deprecated
        public C0466d(Context context) {
            this(context, null);
        }

        /* renamed from: a */
        public C0466d m40217a(long j) {
            this.f4289Q.when = j;
            return this;
        }

        /* renamed from: a */
        public C0466d m40201a(boolean z) {
            this.f4304m = z;
            return this;
        }

        /* renamed from: b */
        public C0466d m40187b(boolean z) {
            this.f4305n = z;
            return this;
        }

        @NonNull
        @RequiresApi(24)
        /* renamed from: c */
        public C0466d m40181c(boolean z) {
            this.f4306o = z;
            this.f4275C.putBoolean(NotificationCompat.f4139K, z);
            return this;
        }

        /* renamed from: a */
        public C0466d m40223a(int i) {
            this.f4289Q.icon = i;
            return this;
        }

        /* renamed from: a */
        public C0466d m40222a(int i, int i2) {
            Notification notification = this.f4289Q;
            notification.icon = i;
            notification.iconLevel = i2;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0466d m40224a() {
            this.f4290R = true;
            return this;
        }

        /* renamed from: a */
        public C0466d m40204a(CharSequence charSequence) {
            this.f4295d = m40167f(charSequence);
            return this;
        }

        /* renamed from: b */
        public C0466d m40189b(CharSequence charSequence) {
            this.f4296e = m40167f(charSequence);
            return this;
        }

        /* renamed from: c */
        public C0466d m40183c(CharSequence charSequence) {
            this.f4308q = m40167f(charSequence);
            return this;
        }

        /* renamed from: a */
        public C0466d m40199a(CharSequence[] charSequenceArr) {
            this.f4309r = charSequenceArr;
            return this;
        }

        /* renamed from: b */
        public C0466d m40197b(int i) {
            this.f4302k = i;
            return this;
        }

        /* renamed from: d */
        public C0466d m40177d(CharSequence charSequence) {
            this.f4301j = m40167f(charSequence);
            return this;
        }

        /* renamed from: a */
        public C0466d m40220a(int i, int i2, boolean z) {
            this.f4310s = i;
            this.f4311t = i2;
            this.f4312u = z;
            return this;
        }

        /* renamed from: a */
        public C0466d m40209a(RemoteViews remoteViews) {
            this.f4289Q.contentView = remoteViews;
            return this;
        }

        /* renamed from: a */
        public C0466d m40215a(PendingIntent pendingIntent) {
            this.f4297f = pendingIntent;
            return this;
        }

        /* renamed from: b */
        public C0466d m40194b(PendingIntent pendingIntent) {
            this.f4289Q.deleteIntent = pendingIntent;
            return this;
        }

        /* renamed from: a */
        public C0466d m40214a(PendingIntent pendingIntent, boolean z) {
            this.f4298g = pendingIntent;
            m40218a(128, z);
            return this;
        }

        /* renamed from: e */
        public C0466d m40172e(CharSequence charSequence) {
            this.f4289Q.tickerText = m40167f(charSequence);
            return this;
        }

        /* renamed from: a */
        public C0466d m40203a(CharSequence charSequence, RemoteViews remoteViews) {
            this.f4289Q.tickerText = m40167f(charSequence);
            this.f4299h = remoteViews;
            return this;
        }

        /* renamed from: a */
        public C0466d m40213a(Bitmap bitmap) {
            this.f4300i = m40193b(bitmap);
            return this;
        }

        /* renamed from: b */
        private Bitmap m40193b(Bitmap bitmap) {
            if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
                return bitmap;
            }
            Resources resources = this.f4292a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(C0440R.dimen.compat_notification_large_icon_max_width);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(C0440R.dimen.compat_notification_large_icon_max_height);
            if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
                return bitmap;
            }
            double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
            return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
        }

        /* renamed from: a */
        public C0466d m40212a(Uri uri) {
            Notification notification = this.f4289Q;
            notification.sound = uri;
            notification.audioStreamType = -1;
            if (Build.VERSION.SDK_INT >= 21) {
                this.f4289Q.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            }
            return this;
        }

        /* renamed from: a */
        public C0466d m40211a(Uri uri, int i) {
            Notification notification = this.f4289Q;
            notification.sound = uri;
            notification.audioStreamType = i;
            if (Build.VERSION.SDK_INT >= 21) {
                this.f4289Q.audioAttributes = new AudioAttributes.Builder().setContentType(4).setLegacyStreamType(i).build();
            }
            return this;
        }

        /* renamed from: a */
        public C0466d m40200a(long[] jArr) {
            this.f4289Q.vibrate = jArr;
            return this;
        }

        /* renamed from: a */
        public C0466d m40221a(@ColorInt int i, int i2, int i3) {
            Notification notification = this.f4289Q;
            notification.ledARGB = i;
            notification.ledOnMS = i2;
            notification.ledOffMS = i3;
            int i4 = (notification.ledOnMS == 0 || this.f4289Q.ledOffMS == 0) ? 0 : 1;
            Notification notification2 = this.f4289Q;
            notification2.flags = i4 | (notification2.flags & (-2));
            return this;
        }

        /* renamed from: d */
        public C0466d m40175d(boolean z) {
            m40218a(2, z);
            return this;
        }

        /* renamed from: e */
        public C0466d m40170e(boolean z) {
            this.f4317z = z;
            this.f4273A = true;
            return this;
        }

        /* renamed from: f */
        public C0466d m40165f(boolean z) {
            m40218a(8, z);
            return this;
        }

        /* renamed from: g */
        public C0466d m40162g(boolean z) {
            m40218a(16, z);
            return this;
        }

        /* renamed from: h */
        public C0466d m40159h(boolean z) {
            this.f4316y = z;
            return this;
        }

        /* renamed from: a */
        public C0466d m40202a(String str) {
            this.f4274B = str;
            return this;
        }

        /* renamed from: c */
        public C0466d m40185c(int i) {
            Notification notification = this.f4289Q;
            notification.defaults = i;
            if ((i & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        /* renamed from: a */
        private void m40218a(int i, boolean z) {
            if (z) {
                Notification notification = this.f4289Q;
                notification.flags = i | notification.flags;
                return;
            }
            Notification notification2 = this.f4289Q;
            notification2.flags = (~i) & notification2.flags;
        }

        /* renamed from: d */
        public C0466d m40179d(int i) {
            this.f4303l = i;
            return this;
        }

        /* renamed from: b */
        public C0466d m40188b(String str) {
            this.f4291S.add(str);
            return this;
        }

        /* renamed from: c */
        public C0466d m40182c(String str) {
            this.f4313v = str;
            return this;
        }

        /* renamed from: i */
        public C0466d m40157i(boolean z) {
            this.f4314w = z;
            return this;
        }

        /* renamed from: d */
        public C0466d m40176d(String str) {
            this.f4315x = str;
            return this;
        }

        /* renamed from: a */
        public C0466d m40210a(Bundle bundle) {
            if (bundle != null) {
                Bundle bundle2 = this.f4275C;
                if (bundle2 == null) {
                    this.f4275C = new Bundle(bundle);
                } else {
                    bundle2.putAll(bundle);
                }
            }
            return this;
        }

        /* renamed from: b */
        public C0466d m40192b(Bundle bundle) {
            this.f4275C = bundle;
            return this;
        }

        /* renamed from: b */
        public Bundle m40198b() {
            if (this.f4275C == null) {
                this.f4275C = new Bundle();
            }
            return this.f4275C;
        }

        /* renamed from: a */
        public C0466d m40219a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f4293b.add(new Action(i, charSequence, pendingIntent));
            return this;
        }

        /* renamed from: a */
        public C0466d m40208a(Action action) {
            this.f4293b.add(action);
            return this;
        }

        @RequiresApi(21)
        /* renamed from: b */
        public C0466d m40196b(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            return m40190b(new Action(i, charSequence, pendingIntent));
        }

        @RequiresApi(21)
        /* renamed from: b */
        public C0466d m40190b(Action action) {
            this.f4294c.add(action);
            return this;
        }

        /* renamed from: a */
        public C0466d m40205a(AbstractC0475j jVar) {
            if (this.f4307p != jVar) {
                this.f4307p = jVar;
                AbstractC0475j jVar2 = this.f4307p;
                if (jVar2 != null) {
                    jVar2.m40092a(this);
                }
            }
            return this;
        }

        /* renamed from: e */
        public C0466d m40173e(@ColorInt int i) {
            this.f4276D = i;
            return this;
        }

        /* renamed from: f */
        public C0466d m40168f(int i) {
            this.f4277E = i;
            return this;
        }

        /* renamed from: a */
        public C0466d m40216a(Notification notification) {
            this.f4278F = notification;
            return this;
        }

        /* renamed from: b */
        public C0466d m40191b(RemoteViews remoteViews) {
            this.f4279G = remoteViews;
            return this;
        }

        /* renamed from: c */
        public C0466d m40184c(RemoteViews remoteViews) {
            this.f4280H = remoteViews;
            return this;
        }

        /* renamed from: d */
        public C0466d m40178d(RemoteViews remoteViews) {
            this.f4281I = remoteViews;
            return this;
        }

        /* renamed from: e */
        public C0466d m40171e(@NonNull String str) {
            this.f4282J = str;
            return this;
        }

        /* renamed from: b */
        public C0466d m40195b(long j) {
            this.f4285M = j;
            return this;
        }

        /* renamed from: f */
        public C0466d m40166f(String str) {
            this.f4284L = str;
            return this;
        }

        /* renamed from: g */
        public C0466d m40163g(int i) {
            this.f4283K = i;
            return this;
        }

        /* renamed from: h */
        public C0466d m40160h(int i) {
            this.f4286N = i;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C0466d m40207a(@Nullable C0464c cVar) {
            this.f4288P = cVar;
            return this;
        }

        /* renamed from: a */
        public C0466d m40206a(AbstractC0471g gVar) {
            gVar.mo40079a(this);
            return this;
        }

        @NonNull
        /* renamed from: j */
        public C0466d m40155j(boolean z) {
            this.f4287O = z;
            return this;
        }

        @Deprecated
        /* renamed from: c */
        public Notification m40186c() {
            return m40180d();
        }

        /* renamed from: d */
        public Notification m40180d() {
            return new NotificationCompatBuilder(this).m39923b();
        }

        /* renamed from: f */
        protected static CharSequence m40167f(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > f4272T) ? charSequence.subSequence(0, f4272T) : charSequence;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: e */
        public RemoteViews m40174e() {
            return this.f4279G;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: f */
        public RemoteViews m40169f() {
            return this.f4280H;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: g */
        public RemoteViews m40164g() {
            return this.f4281I;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: h */
        public long m40161h() {
            if (this.f4304m) {
                return this.f4289Q.when;
            }
            return 0L;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: i */
        public int m40158i() {
            return this.f4303l;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: j */
        public int m40156j() {
            return this.f4276D;
        }

        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: k */
        public C0464c m40154k() {
            return this.f4288P;
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$j */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0475j {
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: b */
        protected C0466d f4367b;

        /* renamed from: c */
        CharSequence f4368c;

        /* renamed from: d */
        CharSequence f4369d;

        /* renamed from: e */
        boolean f4370e = false;

        /* renamed from: a */
        private static float m40099a(float f, float f2, float f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public void mo40095a(Bundle bundle) {
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public void mo36882a(NotificationBuilderWithBuilderAccessor lVar) {
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: b */
        public RemoteViews mo36878b(NotificationBuilderWithBuilderAccessor lVar) {
            return null;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: b */
        protected void mo40088b(Bundle bundle) {
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: c */
        public RemoteViews mo36876c(NotificationBuilderWithBuilderAccessor lVar) {
            return null;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: d */
        public RemoteViews mo36890d(NotificationBuilderWithBuilderAccessor lVar) {
            return null;
        }

        /* renamed from: a */
        public void m40092a(C0466d dVar) {
            if (this.f4367b != dVar) {
                this.f4367b = dVar;
                C0466d dVar2 = this.f4367b;
                if (dVar2 != null) {
                    dVar2.m40205a(this);
                }
            }
        }

        /* renamed from: f */
        public Notification m40087f() {
            C0466d dVar = this.f4367b;
            if (dVar != null) {
                return dVar.m40180d();
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:71:0x01c3  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x01e5  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x023f  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x0241  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x024b  */
        @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public android.widget.RemoteViews m40089a(boolean r13, int r14, boolean r15) {
            /*
                Method dump skipped, instructions count: 593
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompat.AbstractC0475j.m40089a(boolean, int, boolean):android.widget.RemoteViews");
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public Bitmap m40098a(int i, int i2) {
            return m40097a(i, i2, 0);
        }

        /* renamed from: a */
        Bitmap m40091a(IconCompat iconCompat, int i) {
            return m40090a(iconCompat, i, 0);
        }

        /* renamed from: a */
        private Bitmap m40097a(int i, int i2, int i3) {
            return m40090a(IconCompat.m39524a(this.f4367b.f4292a, i), i2, i3);
        }

        /* renamed from: a */
        private Bitmap m40090a(IconCompat iconCompat, int i, int i2) {
            Drawable c = iconCompat.m39502c(this.f4367b.f4292a);
            int intrinsicWidth = i2 == 0 ? c.getIntrinsicWidth() : i2;
            if (i2 == 0) {
                i2 = c.getIntrinsicHeight();
            }
            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, i2, Bitmap.Config.ARGB_8888);
            c.setBounds(0, 0, intrinsicWidth, i2);
            if (i != 0) {
                c.mutate().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            c.draw(new Canvas(createBitmap));
            return createBitmap;
        }

        /* renamed from: a */
        private Bitmap m40096a(int i, int i2, int i3, int i4) {
            int i5 = C0440R.C0441drawable.notification_icon_background;
            if (i4 == 0) {
                i4 = 0;
            }
            Bitmap a = m40097a(i5, i4, i2);
            Canvas canvas = new Canvas(a);
            Drawable mutate = this.f4367b.f4292a.getResources().getDrawable(i).mutate();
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
        public void m40093a(RemoteViews remoteViews, RemoteViews remoteViews2) {
            m40094a(remoteViews);
            remoteViews.removeAllViews(C0440R.C0442id.notification_main_column);
            remoteViews.addView(C0440R.C0442id.notification_main_column, remoteViews2.clone());
            remoteViews.setViewVisibility(C0440R.C0442id.notification_main_column, 0);
            if (Build.VERSION.SDK_INT >= 21) {
                remoteViews.setViewPadding(C0440R.C0442id.notification_main_column_container, 0, m40100a(), 0, 0);
            }
        }

        /* renamed from: a */
        private void m40094a(RemoteViews remoteViews) {
            remoteViews.setViewVisibility(C0440R.C0442id.title, 8);
            remoteViews.setViewVisibility(C0440R.C0442id.text2, 8);
            remoteViews.setViewVisibility(C0440R.C0442id.text, 8);
        }

        /* renamed from: a */
        private int m40100a() {
            Resources resources = this.f4367b.f4292a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(C0440R.dimen.notification_top_pad);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(C0440R.dimen.notification_top_pad_large_text);
            float a = (m40099a(resources.getConfiguration().fontScale, 1.0f, 1.3f) - 1.0f) / 0.29999995f;
            return Math.round(((1.0f - a) * dimensionPixelSize) + (a * dimensionPixelSize2));
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$a */
    /* loaded from: classes.dex */
    public static class C0462a extends AbstractC0475j {

        /* renamed from: a */
        private Bitmap f4254a;

        /* renamed from: f */
        private Bitmap f4255f;

        /* renamed from: g */
        private boolean f4256g;

        public C0462a() {
        }

        public C0462a(C0466d dVar) {
            m40092a(dVar);
        }

        /* renamed from: a */
        public C0462a m40248a(CharSequence charSequence) {
            this.f4368c = C0466d.m40167f(charSequence);
            return this;
        }

        /* renamed from: b */
        public C0462a m40246b(CharSequence charSequence) {
            this.f4369d = C0466d.m40167f(charSequence);
            this.f4370e = true;
            return this;
        }

        /* renamed from: a */
        public C0462a m40249a(Bitmap bitmap) {
            this.f4254a = bitmap;
            return this;
        }

        /* renamed from: b */
        public C0462a m40247b(Bitmap bitmap) {
            this.f4255f = bitmap;
            this.f4256g = true;
            return this;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0475j
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public void mo36882a(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.BigPictureStyle bigPicture = new Notification.BigPictureStyle(lVar.mo39926a()).setBigContentTitle(this.f4368c).bigPicture(this.f4254a);
                if (this.f4256g) {
                    bigPicture.bigLargeIcon(this.f4255f);
                }
                if (this.f4370e) {
                    bigPicture.setSummaryText(this.f4369d);
                }
            }
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$b */
    /* loaded from: classes.dex */
    public static class C0463b extends AbstractC0475j {

        /* renamed from: a */
        private CharSequence f4257a;

        public C0463b() {
        }

        public C0463b(C0466d dVar) {
            m40092a(dVar);
        }

        /* renamed from: a */
        public C0463b m40245a(CharSequence charSequence) {
            this.f4368c = C0466d.m40167f(charSequence);
            return this;
        }

        /* renamed from: b */
        public C0463b m40244b(CharSequence charSequence) {
            this.f4369d = C0466d.m40167f(charSequence);
            this.f4370e = true;
            return this;
        }

        /* renamed from: c */
        public C0463b m40243c(CharSequence charSequence) {
            this.f4257a = C0466d.m40167f(charSequence);
            return this;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0475j
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public void mo36882a(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.BigTextStyle bigText = new Notification.BigTextStyle(lVar.mo39926a()).setBigContentTitle(this.f4368c).bigText(this.f4257a);
                if (this.f4370e) {
                    bigText.setSummaryText(this.f4369d);
                }
            }
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$i */
    /* loaded from: classes.dex */
    public static class C0473i extends AbstractC0475j {

        /* renamed from: a */
        public static final int f4348a = 25;

        /* renamed from: f */
        private final List<C0474a> f4349f = new ArrayList();

        /* renamed from: g */
        private Person f4350g;
        @Nullable

        /* renamed from: h */
        private CharSequence f4351h;
        @Nullable

        /* renamed from: i */
        private Boolean f4352i;

        private C0473i() {
        }

        @Deprecated
        public C0473i(@NonNull CharSequence charSequence) {
            this.f4350g = new Person.C0497a().m39859a(charSequence).m39861a();
        }

        public C0473i(@NonNull Person qVar) {
            if (!TextUtils.isEmpty(qVar.m39867e())) {
                this.f4350g = qVar;
                return;
            }
            throw new IllegalArgumentException("User's name must not be empty.");
        }

        @Deprecated
        /* renamed from: a */
        public CharSequence m40127a() {
            return this.f4350g.m39867e();
        }

        /* renamed from: b */
        public Person m40119b() {
            return this.f4350g;
        }

        /* renamed from: a */
        public C0473i m40123a(@Nullable CharSequence charSequence) {
            this.f4351h = charSequence;
            return this;
        }

        @Nullable
        /* renamed from: c */
        public CharSequence m40117c() {
            return this.f4351h;
        }

        @Deprecated
        /* renamed from: a */
        public C0473i m40121a(CharSequence charSequence, long j, CharSequence charSequence2) {
            this.f4349f.add(new C0474a(charSequence, j, new Person.C0497a().m39859a(charSequence2).m39861a()));
            if (this.f4349f.size() > 25) {
                this.f4349f.remove(0);
            }
            return this;
        }

        /* renamed from: a */
        public C0473i m40122a(CharSequence charSequence, long j, Person qVar) {
            m40124a(new C0474a(charSequence, j, qVar));
            return this;
        }

        /* renamed from: a */
        public C0473i m40124a(C0474a aVar) {
            this.f4349f.add(aVar);
            if (this.f4349f.size() > 25) {
                this.f4349f.remove(0);
            }
            return this;
        }

        /* renamed from: d */
        public List<C0474a> m40116d() {
            return this.f4349f;
        }

        /* renamed from: a */
        public C0473i m40120a(boolean z) {
            this.f4352i = Boolean.valueOf(z);
            return this;
        }

        /* renamed from: e */
        public boolean m40115e() {
            if (this.f4367b != null && this.f4367b.f4292a.getApplicationInfo().targetSdkVersion < 28 && this.f4352i == null) {
                return this.f4351h != null;
            }
            Boolean bool = this.f4352i;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        @Nullable
        /* renamed from: a */
        public static C0473i m40125a(Notification notification) {
            Bundle a = NotificationCompat.m40303a(notification);
            if (a != null && !a.containsKey(NotificationCompat.f4148T) && !a.containsKey(NotificationCompat.f4149U)) {
                return null;
            }
            try {
                C0473i iVar = new C0473i();
                iVar.mo40088b(a);
                return iVar;
            } catch (ClassCastException unused) {
                return null;
            }
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0475j
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public void mo36882a(NotificationBuilderWithBuilderAccessor lVar) {
            CharSequence charSequence;
            Notification.MessagingStyle messagingStyle;
            Notification.MessagingStyle.Message message;
            m40120a(m40115e());
            if (Build.VERSION.SDK_INT >= 24) {
                if (Build.VERSION.SDK_INT >= 28) {
                    messagingStyle = new Notification.MessagingStyle(this.f4350g.m39868d());
                } else {
                    messagingStyle = new Notification.MessagingStyle(this.f4350g.m39867e());
                }
                if (this.f4352i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                    messagingStyle.setConversationTitle(this.f4351h);
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    messagingStyle.setGroupConversation(this.f4352i.booleanValue());
                }
                for (C0474a aVar : this.f4349f) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        Person e = aVar.m40104e();
                        message = new Notification.MessagingStyle.Message(aVar.m40112a(), aVar.m40107b(), e == null ? null : e.m39868d());
                    } else {
                        message = new Notification.MessagingStyle.Message(aVar.m40112a(), aVar.m40107b(), aVar.m40104e() != null ? aVar.m40104e().m39867e() : null);
                    }
                    if (aVar.m40103f() != null) {
                        message.setData(aVar.m40103f(), aVar.m40102g());
                    }
                    messagingStyle.addMessage(message);
                }
                messagingStyle.setBuilder(lVar.mo39926a());
                return;
            }
            C0474a g = m40114g();
            if (this.f4351h != null && this.f4352i.booleanValue()) {
                lVar.mo39926a().setContentTitle(this.f4351h);
            } else if (g != null) {
                lVar.mo39926a().setContentTitle("");
                if (g.m40104e() != null) {
                    lVar.mo39926a().setContentTitle(g.m40104e().m39867e());
                }
            }
            if (g != null) {
                Notification.Builder a = lVar.mo39926a();
                if (this.f4351h != null) {
                    charSequence = m40118b(g);
                } else {
                    charSequence = g.m40112a();
                }
                a.setContentText(charSequence);
            }
            if (Build.VERSION.SDK_INT >= 16) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                boolean z = this.f4351h != null || m40113h();
                for (int size = this.f4349f.size() - 1; size >= 0; size--) {
                    C0474a aVar2 = this.f4349f.get(size);
                    CharSequence b = z ? m40118b(aVar2) : aVar2.m40112a();
                    if (size != this.f4349f.size() - 1) {
                        spannableStringBuilder.insert(0, (CharSequence) "\n");
                    }
                    spannableStringBuilder.insert(0, b);
                }
                new Notification.BigTextStyle(lVar.mo39926a()).setBigContentTitle(null).bigText(spannableStringBuilder);
            }
        }

        @Nullable
        /* renamed from: g */
        private C0474a m40114g() {
            List<C0474a> list;
            for (int size = this.f4349f.size() - 1; size >= 0; size--) {
                C0474a aVar = this.f4349f.get(size);
                if (!(aVar.m40104e() == null || TextUtils.isEmpty(aVar.m40104e().m39867e()))) {
                    return aVar;
                }
            }
            if (this.f4349f.isEmpty()) {
                return null;
            }
            return this.f4349f.get(list.size() - 1);
        }

        /* renamed from: h */
        private boolean m40113h() {
            for (int size = this.f4349f.size() - 1; size >= 0; size--) {
                C0474a aVar = this.f4349f.get(size);
                if (aVar.m40104e() != null && aVar.m40104e().m39867e() == null) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: b */
        private CharSequence m40118b(C0474a aVar) {
            BidiFormatter a = BidiFormatter.m39211a();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            boolean z = Build.VERSION.SDK_INT >= 21;
            int i = z ? ViewCompat.f5179s : -1;
            String e = aVar.m40104e() == null ? "" : aVar.m40104e().m39867e();
            if (TextUtils.isEmpty(e)) {
                e = this.f4350g.m39867e();
                if (z && this.f4367b.m40156j() != 0) {
                    i = this.f4367b.m40156j();
                }
            }
            CharSequence b = a.m39199b(e);
            spannableStringBuilder.append(b);
            spannableStringBuilder.setSpan(m40126a(i), spannableStringBuilder.length() - b.length(), spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append(a.m39199b(aVar.m40112a() == null ? "" : aVar.m40112a()));
            return spannableStringBuilder;
        }

        @NonNull
        /* renamed from: a */
        private TextAppearanceSpan m40126a(int i) {
            return new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null);
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0475j
        /* renamed from: a */
        public void mo40095a(Bundle bundle) {
            super.mo40095a(bundle);
            bundle.putCharSequence(NotificationCompat.f4148T, this.f4350g.m39867e());
            bundle.putBundle(NotificationCompat.f4149U, this.f4350g.m39874a());
            bundle.putCharSequence(NotificationCompat.f4153Y, this.f4351h);
            if (this.f4351h != null && this.f4352i.booleanValue()) {
                bundle.putCharSequence(NotificationCompat.f4150V, this.f4351h);
            }
            if (!this.f4349f.isEmpty()) {
                bundle.putParcelableArray(NotificationCompat.f4151W, C0474a.m40109a(this.f4349f));
            }
            Boolean bool = this.f4352i;
            if (bool != null) {
                bundle.putBoolean(NotificationCompat.f4152X, bool.booleanValue());
            }
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0475j
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: b */
        protected void mo40088b(Bundle bundle) {
            this.f4349f.clear();
            if (bundle.containsKey(NotificationCompat.f4149U)) {
                this.f4350g = Person.m39872a(bundle.getBundle(NotificationCompat.f4149U));
            } else {
                this.f4350g = new Person.C0497a().m39859a((CharSequence) bundle.getString(NotificationCompat.f4148T)).m39861a();
            }
            this.f4351h = bundle.getCharSequence(NotificationCompat.f4150V);
            if (this.f4351h == null) {
                this.f4351h = bundle.getCharSequence(NotificationCompat.f4153Y);
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray(NotificationCompat.f4151W);
            if (parcelableArray != null) {
                this.f4349f.addAll(C0474a.m40108a(parcelableArray));
            }
            if (bundle.containsKey(NotificationCompat.f4152X)) {
                this.f4352i = Boolean.valueOf(bundle.getBoolean(NotificationCompat.f4152X));
            }
        }

        /* renamed from: androidx.core.app.NotificationCompat$i$a */
        /* loaded from: classes.dex */
        public static final class C0474a {

            /* renamed from: a */
            static final String f4353a = "text";

            /* renamed from: b */
            static final String f4354b = "time";

            /* renamed from: c */
            static final String f4355c = "sender";

            /* renamed from: d */
            static final String f4356d = "type";

            /* renamed from: e */
            static final String f4357e = "uri";

            /* renamed from: f */
            static final String f4358f = "extras";

            /* renamed from: g */
            static final String f4359g = "person";

            /* renamed from: h */
            static final String f4360h = "sender_person";

            /* renamed from: i */
            private final CharSequence f4361i;

            /* renamed from: j */
            private final long f4362j;
            @Nullable

            /* renamed from: k */
            private final Person f4363k;

            /* renamed from: l */
            private Bundle f4364l;
            @Nullable

            /* renamed from: m */
            private String f4365m;
            @Nullable

            /* renamed from: n */
            private Uri f4366n;

            public C0474a(CharSequence charSequence, long j, @Nullable Person qVar) {
                this.f4364l = new Bundle();
                this.f4361i = charSequence;
                this.f4362j = j;
                this.f4363k = qVar;
            }

            @Deprecated
            public C0474a(CharSequence charSequence, long j, CharSequence charSequence2) {
                this(charSequence, j, new Person.C0497a().m39859a(charSequence2).m39861a());
            }

            /* renamed from: a */
            public C0474a m40110a(String str, Uri uri) {
                this.f4365m = str;
                this.f4366n = uri;
                return this;
            }

            @NonNull
            /* renamed from: a */
            public CharSequence m40112a() {
                return this.f4361i;
            }

            /* renamed from: b */
            public long m40107b() {
                return this.f4362j;
            }

            @NonNull
            /* renamed from: c */
            public Bundle m40106c() {
                return this.f4364l;
            }

            @Nullable
            @Deprecated
            /* renamed from: d */
            public CharSequence m40105d() {
                Person qVar = this.f4363k;
                if (qVar == null) {
                    return null;
                }
                return qVar.m39867e();
            }

            @Nullable
            /* renamed from: e */
            public Person m40104e() {
                return this.f4363k;
            }

            @Nullable
            /* renamed from: f */
            public String m40103f() {
                return this.f4365m;
            }

            @Nullable
            /* renamed from: g */
            public Uri m40102g() {
                return this.f4366n;
            }

            /* renamed from: h */
            private Bundle m40101h() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.f4361i;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong(f4354b, this.f4362j);
                Person qVar = this.f4363k;
                if (qVar != null) {
                    bundle.putCharSequence(f4355c, qVar.m39867e());
                    if (Build.VERSION.SDK_INT >= 28) {
                        bundle.putParcelable(f4360h, this.f4363k.m39868d());
                    } else {
                        bundle.putBundle(f4359g, this.f4363k.m39874a());
                    }
                }
                String str = this.f4365m;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.f4366n;
                if (uri != null) {
                    bundle.putParcelable(f4357e, uri);
                }
                Bundle bundle2 = this.f4364l;
                if (bundle2 != null) {
                    bundle.putBundle(f4358f, bundle2);
                }
                return bundle;
            }

            @NonNull
            /* renamed from: a */
            static Bundle[] m40109a(List<C0474a> list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    bundleArr[i] = list.get(i).m40101h();
                }
                return bundleArr;
            }

            @NonNull
            /* renamed from: a */
            static List<C0474a> m40108a(Parcelable[] parcelableArr) {
                C0474a a;
                ArrayList arrayList = new ArrayList(parcelableArr.length);
                for (int i = 0; i < parcelableArr.length; i++) {
                    if ((parcelableArr[i] instanceof Bundle) && (a = m40111a((Bundle) parcelableArr[i])) != null) {
                        arrayList.add(a);
                    }
                }
                return arrayList;
            }

            @Nullable
            /* renamed from: a */
            static C0474a m40111a(Bundle bundle) {
                Person qVar;
                try {
                    if (bundle.containsKey("text") && bundle.containsKey(f4354b)) {
                        if (bundle.containsKey(f4359g)) {
                            qVar = Person.m39872a(bundle.getBundle(f4359g));
                        } else if (bundle.containsKey(f4360h) && Build.VERSION.SDK_INT >= 28) {
                            qVar = Person.m39873a((android.app.Person) bundle.getParcelable(f4360h));
                        } else if (bundle.containsKey(f4355c)) {
                            qVar = new Person.C0497a().m39859a(bundle.getCharSequence(f4355c)).m39861a();
                        } else {
                            qVar = null;
                        }
                        C0474a aVar = new C0474a(bundle.getCharSequence("text"), bundle.getLong(f4354b), qVar);
                        if (bundle.containsKey("type") && bundle.containsKey(f4357e)) {
                            aVar.m40110a(bundle.getString("type"), (Uri) bundle.getParcelable(f4357e));
                        }
                        if (bundle.containsKey(f4358f)) {
                            aVar.m40106c().putAll(bundle.getBundle(f4358f));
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

    /* renamed from: androidx.core.app.NotificationCompat$h */
    /* loaded from: classes.dex */
    public static class C0472h extends AbstractC0475j {

        /* renamed from: a */
        private ArrayList<CharSequence> f4347a = new ArrayList<>();

        public C0472h() {
        }

        public C0472h(C0466d dVar) {
            m40092a(dVar);
        }

        /* renamed from: a */
        public C0472h m40130a(CharSequence charSequence) {
            this.f4368c = C0466d.m40167f(charSequence);
            return this;
        }

        /* renamed from: b */
        public C0472h m40129b(CharSequence charSequence) {
            this.f4369d = C0466d.m40167f(charSequence);
            this.f4370e = true;
            return this;
        }

        /* renamed from: c */
        public C0472h m40128c(CharSequence charSequence) {
            this.f4347a.add(C0466d.m40167f(charSequence));
            return this;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0475j
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public void mo36882a(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(lVar.mo39926a()).setBigContentTitle(this.f4368c);
                if (this.f4370e) {
                    bigContentTitle.setSummaryText(this.f4369d);
                }
                Iterator<CharSequence> it = this.f4347a.iterator();
                while (it.hasNext()) {
                    bigContentTitle.addLine(it.next());
                }
            }
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$f */
    /* loaded from: classes.dex */
    public static class C0470f extends AbstractC0475j {

        /* renamed from: a */
        private static final int f4346a = 3;

        @Override // androidx.core.app.NotificationCompat.AbstractC0475j
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public void mo36882a(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 24) {
                lVar.mo39926a().setStyle(new Notification.DecoratedCustomViewStyle());
            }
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0475j
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: b */
        public RemoteViews mo36878b(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT < 24 && this.f4367b.m40174e() != null) {
                return m40133a(this.f4367b.m40174e(), false);
            }
            return null;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0475j
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: c */
        public RemoteViews mo36876c(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews f = this.f4367b.m40169f();
            if (f == null) {
                f = this.f4367b.m40174e();
            }
            if (f == null) {
                return null;
            }
            return m40133a(f, true);
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0475j
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: d */
        public RemoteViews mo36890d(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews g = this.f4367b.m40164g();
            RemoteViews e = g != null ? g : this.f4367b.m40174e();
            if (g == null) {
                return null;
            }
            return m40133a(e, true);
        }

        /* renamed from: a */
        private RemoteViews m40133a(RemoteViews remoteViews, boolean z) {
            int min;
            boolean z2 = true;
            int i = 0;
            RemoteViews a = m40089a(true, C0440R.C0443layout.notification_template_custom_big, false);
            a.removeAllViews(C0440R.C0442id.actions);
            List<Action> a2 = m40131a(this.f4367b.f4293b);
            if (!z || a2 == null || (min = Math.min(a2.size(), 3)) <= 0) {
                z2 = false;
            } else {
                for (int i2 = 0; i2 < min; i2++) {
                    a.addView(C0440R.C0442id.actions, m40132a(a2.get(i2)));
                }
            }
            if (!z2) {
                i = 8;
            }
            a.setViewVisibility(C0440R.C0442id.actions, i);
            a.setViewVisibility(C0440R.C0442id.action_divider, i);
            m40093a(a, remoteViews);
            return a;
        }

        /* renamed from: a */
        private static List<Action> m40131a(List<Action> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Action action : list) {
                if (!action.m40277i()) {
                    arrayList.add(action);
                }
            }
            return arrayList;
        }

        /* renamed from: a */
        private RemoteViews m40132a(Action action) {
            int i;
            boolean z = action.f4225r == null;
            String packageName = this.f4367b.f4292a.getPackageName();
            if (z) {
                i = C0440R.C0443layout.notification_action_tombstone;
            } else {
                i = C0440R.C0443layout.notification_action;
            }
            RemoteViews remoteViews = new RemoteViews(packageName, i);
            remoteViews.setImageViewBitmap(C0440R.C0442id.action_image, m40091a(action.m40284b(), this.f4367b.f4292a.getResources().getColor(C0440R.color.notification_action_color_filter)));
            remoteViews.setTextViewText(C0440R.C0442id.action_text, action.f4224q);
            if (!z) {
                remoteViews.setOnClickPendingIntent(C0440R.C0442id.action_container, action.f4225r);
            }
            if (Build.VERSION.SDK_INT >= 15) {
                remoteViews.setContentDescription(C0440R.C0442id.action_container, action.f4224q);
            }
            return remoteViews;
        }
    }

    /* loaded from: classes.dex */
    public static class Action {

        /* renamed from: a */
        public static final int f4208a = 0;

        /* renamed from: b */
        public static final int f4209b = 1;

        /* renamed from: c */
        public static final int f4210c = 2;

        /* renamed from: d */
        public static final int f4211d = 3;

        /* renamed from: e */
        public static final int f4212e = 4;

        /* renamed from: f */
        public static final int f4213f = 5;

        /* renamed from: g */
        public static final int f4214g = 6;

        /* renamed from: h */
        public static final int f4215h = 7;

        /* renamed from: i */
        public static final int f4216i = 8;

        /* renamed from: j */
        public static final int f4217j = 9;

        /* renamed from: k */
        public static final int f4218k = 10;

        /* renamed from: l */
        static final String f4219l = "android.support.action.showsUserInterface";

        /* renamed from: m */
        static final String f4220m = "android.support.action.semanticAction";

        /* renamed from: n */
        final Bundle f4221n;

        /* renamed from: o */
        boolean f4222o;
        @Deprecated

        /* renamed from: p */
        public int f4223p;

        /* renamed from: q */
        public CharSequence f4224q;

        /* renamed from: r */
        public PendingIntent f4225r;
        @Nullable

        /* renamed from: s */
        private IconCompat f4226s;

        /* renamed from: t */
        private final RemoteInput[] f4227t;

        /* renamed from: u */
        private final RemoteInput[] f4228u;

        /* renamed from: v */
        private boolean f4229v;

        /* renamed from: w */
        private final int f4230w;

        /* renamed from: x */
        private final boolean f4231x;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface SemanticAction {
        }

        /* renamed from: androidx.core.app.NotificationCompat$Action$b */
        /* loaded from: classes.dex */
        public interface AbstractC0460b {
            /* renamed from: a */
            C0459a mo40262a(C0459a aVar);
        }

        public Action(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i != 0 ? IconCompat.m39519a((Resources) null, "", i) : null, charSequence, pendingIntent);
        }

        public Action(@Nullable IconCompat iconCompat, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), (RemoteInput[]) null, (RemoteInput[]) null, true, 0, true, false);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Action(int i, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, RemoteInput[] remoteInputArr2, boolean z, int i2, boolean z2, boolean z3) {
            this(i != 0 ? IconCompat.m39519a((Resources) null, "", i) : null, charSequence, pendingIntent, bundle, remoteInputArr, remoteInputArr2, z, i2, z2, z3);
        }

        Action(@Nullable IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, RemoteInput[] remoteInputArr2, boolean z, int i, boolean z2, boolean z3) {
            this.f4222o = true;
            this.f4226s = iconCompat;
            if (iconCompat != null && iconCompat.m39527a() == 2) {
                this.f4223p = iconCompat.m39503c();
            }
            this.f4224q = C0466d.m40167f(charSequence);
            this.f4225r = pendingIntent;
            this.f4221n = bundle == null ? new Bundle() : bundle;
            this.f4227t = remoteInputArr;
            this.f4228u = remoteInputArr2;
            this.f4229v = z;
            this.f4230w = i;
            this.f4222o = z2;
            this.f4231x = z3;
        }

        @Deprecated
        /* renamed from: a */
        public int m40285a() {
            return this.f4223p;
        }

        @Nullable
        /* renamed from: b */
        public IconCompat m40284b() {
            int i;
            if (this.f4226s == null && (i = this.f4223p) != 0) {
                this.f4226s = IconCompat.m39519a((Resources) null, "", i);
            }
            return this.f4226s;
        }

        /* renamed from: c */
        public CharSequence m40283c() {
            return this.f4224q;
        }

        /* renamed from: d */
        public PendingIntent m40282d() {
            return this.f4225r;
        }

        /* renamed from: e */
        public Bundle m40281e() {
            return this.f4221n;
        }

        /* renamed from: f */
        public boolean m40280f() {
            return this.f4229v;
        }

        /* renamed from: g */
        public RemoteInput[] m40279g() {
            return this.f4227t;
        }

        /* renamed from: h */
        public int m40278h() {
            return this.f4230w;
        }

        /* renamed from: i */
        public boolean m40277i() {
            return this.f4231x;
        }

        /* renamed from: j */
        public RemoteInput[] m40276j() {
            return this.f4228u;
        }

        /* renamed from: k */
        public boolean m40275k() {
            return this.f4222o;
        }

        /* renamed from: androidx.core.app.NotificationCompat$Action$a */
        /* loaded from: classes.dex */
        public static final class C0459a {

            /* renamed from: a */
            private final IconCompat f4232a;

            /* renamed from: b */
            private final CharSequence f4233b;

            /* renamed from: c */
            private final PendingIntent f4234c;

            /* renamed from: d */
            private boolean f4235d;

            /* renamed from: e */
            private final Bundle f4236e;

            /* renamed from: f */
            private ArrayList<RemoteInput> f4237f;

            /* renamed from: g */
            private int f4238g;

            /* renamed from: h */
            private boolean f4239h;

            /* renamed from: i */
            private boolean f4240i;

            public C0459a(@Nullable IconCompat iconCompat, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false);
            }

            public C0459a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
                this(i != 0 ? IconCompat.m39519a((Resources) null, "", i) : null, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false);
            }

            public C0459a(Action action) {
                this(action.m40284b(), action.f4224q, action.f4225r, new Bundle(action.f4221n), action.m40279g(), action.m40280f(), action.m40278h(), action.f4222o, action.m40277i());
            }

            private C0459a(@Nullable IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, boolean z, int i, boolean z2, boolean z3) {
                this.f4235d = true;
                this.f4239h = true;
                this.f4232a = iconCompat;
                this.f4233b = C0466d.m40167f(charSequence);
                this.f4234c = pendingIntent;
                this.f4236e = bundle;
                this.f4237f = remoteInputArr == null ? null : new ArrayList<>(Arrays.asList(remoteInputArr));
                this.f4235d = z;
                this.f4238g = i;
                this.f4239h = z2;
                this.f4240i = z3;
            }

            /* renamed from: a */
            public C0459a m40272a(Bundle bundle) {
                if (bundle != null) {
                    this.f4236e.putAll(bundle);
                }
                return this;
            }

            /* renamed from: a */
            public Bundle m40274a() {
                return this.f4236e;
            }

            /* renamed from: a */
            public C0459a m40270a(RemoteInput remoteInput) {
                if (this.f4237f == null) {
                    this.f4237f = new ArrayList<>();
                }
                this.f4237f.add(remoteInput);
                return this;
            }

            /* renamed from: a */
            public C0459a m40269a(boolean z) {
                this.f4235d = z;
                return this;
            }

            /* renamed from: a */
            public C0459a m40273a(int i) {
                this.f4238g = i;
                return this;
            }

            @NonNull
            /* renamed from: b */
            public C0459a m40267b(boolean z) {
                this.f4240i = z;
                return this;
            }

            /* renamed from: c */
            public C0459a m40265c(boolean z) {
                this.f4239h = z;
                return this;
            }

            /* renamed from: a */
            public C0459a m40271a(AbstractC0460b bVar) {
                bVar.mo40262a(this);
                return this;
            }

            /* renamed from: c */
            private void m40266c() {
                if (this.f4240i && this.f4234c == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            /* renamed from: b */
            public Action m40268b() {
                m40266c();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<RemoteInput> arrayList3 = this.f4237f;
                if (arrayList3 != null) {
                    Iterator<RemoteInput> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        RemoteInput next = it.next();
                        if (next.m40010e()) {
                            arrayList.add(next);
                        } else {
                            arrayList2.add(next);
                        }
                    }
                }
                RemoteInput[] remoteInputArr = null;
                RemoteInput[] remoteInputArr2 = arrayList.isEmpty() ? null : (RemoteInput[]) arrayList.toArray(new RemoteInput[arrayList.size()]);
                if (!arrayList2.isEmpty()) {
                    remoteInputArr = (RemoteInput[]) arrayList2.toArray(new RemoteInput[arrayList2.size()]);
                }
                return new Action(this.f4232a, this.f4233b, this.f4234c, this.f4236e, remoteInputArr, remoteInputArr2, this.f4235d, this.f4238g, this.f4239h, this.f4240i);
            }
        }

        /* renamed from: androidx.core.app.NotificationCompat$Action$c */
        /* loaded from: classes.dex */
        public static final class C0461c implements AbstractC0460b {

            /* renamed from: a */
            private static final String f4241a = "android.wearable.EXTENSIONS";

            /* renamed from: b */
            private static final String f4242b = "flags";

            /* renamed from: c */
            private static final String f4243c = "inProgressLabel";

            /* renamed from: d */
            private static final String f4244d = "confirmLabel";

            /* renamed from: e */
            private static final String f4245e = "cancelLabel";

            /* renamed from: f */
            private static final int f4246f = 1;

            /* renamed from: g */
            private static final int f4247g = 2;

            /* renamed from: h */
            private static final int f4248h = 4;

            /* renamed from: i */
            private static final int f4249i = 1;

            /* renamed from: j */
            private int f4250j;

            /* renamed from: k */
            private CharSequence f4251k;

            /* renamed from: l */
            private CharSequence f4252l;

            /* renamed from: m */
            private CharSequence f4253m;

            public C0461c() {
                this.f4250j = 1;
            }

            public C0461c(Action action) {
                this.f4250j = 1;
                Bundle bundle = action.m40281e().getBundle(f4241a);
                if (bundle != null) {
                    this.f4250j = bundle.getInt(f4242b, 1);
                    this.f4251k = bundle.getCharSequence(f4243c);
                    this.f4252l = bundle.getCharSequence(f4244d);
                    this.f4253m = bundle.getCharSequence(f4245e);
                }
            }

            @Override // androidx.core.app.NotificationCompat.Action.AbstractC0460b
            /* renamed from: a */
            public C0459a mo40262a(C0459a aVar) {
                Bundle bundle = new Bundle();
                int i = this.f4250j;
                if (i != 1) {
                    bundle.putInt(f4242b, i);
                }
                CharSequence charSequence = this.f4251k;
                if (charSequence != null) {
                    bundle.putCharSequence(f4243c, charSequence);
                }
                CharSequence charSequence2 = this.f4252l;
                if (charSequence2 != null) {
                    bundle.putCharSequence(f4244d, charSequence2);
                }
                CharSequence charSequence3 = this.f4253m;
                if (charSequence3 != null) {
                    bundle.putCharSequence(f4245e, charSequence3);
                }
                aVar.m40274a().putBundle(f4241a, bundle);
                return aVar;
            }

            /* renamed from: a */
            public C0461c clone() {
                C0461c cVar = new C0461c();
                cVar.f4250j = this.f4250j;
                cVar.f4251k = this.f4251k;
                cVar.f4252l = this.f4252l;
                cVar.f4253m = this.f4253m;
                return cVar;
            }

            /* renamed from: a */
            public C0461c m40260a(boolean z) {
                m40263a(1, z);
                return this;
            }

            /* renamed from: b */
            public boolean m40259b() {
                return (this.f4250j & 1) != 0;
            }

            /* renamed from: a */
            private void m40263a(int i, boolean z) {
                if (z) {
                    this.f4250j = i | this.f4250j;
                    return;
                }
                this.f4250j = (~i) & this.f4250j;
            }

            @Deprecated
            /* renamed from: a */
            public C0461c m40261a(CharSequence charSequence) {
                this.f4251k = charSequence;
                return this;
            }

            @Deprecated
            /* renamed from: c */
            public CharSequence m40256c() {
                return this.f4251k;
            }

            @Deprecated
            /* renamed from: b */
            public C0461c m40258b(CharSequence charSequence) {
                this.f4252l = charSequence;
                return this;
            }

            @Deprecated
            /* renamed from: d */
            public CharSequence m40253d() {
                return this.f4252l;
            }

            @Deprecated
            /* renamed from: c */
            public C0461c m40255c(CharSequence charSequence) {
                this.f4253m = charSequence;
                return this;
            }

            @Deprecated
            /* renamed from: e */
            public CharSequence m40252e() {
                return this.f4253m;
            }

            /* renamed from: b */
            public C0461c m40257b(boolean z) {
                m40263a(2, z);
                return this;
            }

            /* renamed from: f */
            public boolean m40251f() {
                return (this.f4250j & 2) != 0;
            }

            /* renamed from: c */
            public C0461c m40254c(boolean z) {
                m40263a(4, z);
                return this;
            }

            /* renamed from: g */
            public boolean m40250g() {
                return (this.f4250j & 4) != 0;
            }
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$k */
    /* loaded from: classes.dex */
    public static final class C0476k implements AbstractC0471g {

        /* renamed from: A */
        private static final int f4371A = 4;

        /* renamed from: B */
        private static final int f4372B = 8;

        /* renamed from: C */
        private static final int f4373C = 16;

        /* renamed from: D */
        private static final int f4374D = 32;

        /* renamed from: E */
        private static final int f4375E = 64;

        /* renamed from: F */
        private static final int f4376F = 1;

        /* renamed from: G */
        private static final int f4377G = 8388613;

        /* renamed from: H */
        private static final int f4378H = 80;

        /* renamed from: a */
        public static final int f4379a = -1;
        @Deprecated

        /* renamed from: b */
        public static final int f4380b = 0;
        @Deprecated

        /* renamed from: c */
        public static final int f4381c = 1;
        @Deprecated

        /* renamed from: d */
        public static final int f4382d = 2;
        @Deprecated

        /* renamed from: e */
        public static final int f4383e = 3;
        @Deprecated

        /* renamed from: f */
        public static final int f4384f = 4;
        @Deprecated

        /* renamed from: g */
        public static final int f4385g = 5;
        @Deprecated

        /* renamed from: h */
        public static final int f4386h = 0;
        @Deprecated

        /* renamed from: i */
        public static final int f4387i = -1;

        /* renamed from: j */
        private static final String f4388j = "android.wearable.EXTENSIONS";

        /* renamed from: k */
        private static final String f4389k = "actions";

        /* renamed from: l */
        private static final String f4390l = "flags";

        /* renamed from: m */
        private static final String f4391m = "displayIntent";

        /* renamed from: n */
        private static final String f4392n = "pages";

        /* renamed from: o */
        private static final String f4393o = "background";

        /* renamed from: p */
        private static final String f4394p = "contentIcon";

        /* renamed from: q */
        private static final String f4395q = "contentIconGravity";

        /* renamed from: r */
        private static final String f4396r = "contentActionIndex";

        /* renamed from: s */
        private static final String f4397s = "customSizePreset";

        /* renamed from: t */
        private static final String f4398t = "customContentHeight";

        /* renamed from: u */
        private static final String f4399u = "gravity";

        /* renamed from: v */
        private static final String f4400v = "hintScreenTimeout";

        /* renamed from: w */
        private static final String f4401w = "dismissalId";

        /* renamed from: x */
        private static final String f4402x = "bridgeTag";

        /* renamed from: y */
        private static final int f4403y = 1;

        /* renamed from: z */
        private static final int f4404z = 2;

        /* renamed from: I */
        private ArrayList<Action> f4405I;

        /* renamed from: J */
        private int f4406J;

        /* renamed from: K */
        private PendingIntent f4407K;

        /* renamed from: L */
        private ArrayList<Notification> f4408L;

        /* renamed from: M */
        private Bitmap f4409M;

        /* renamed from: N */
        private int f4410N;

        /* renamed from: O */
        private int f4411O;

        /* renamed from: P */
        private int f4412P;

        /* renamed from: Q */
        private int f4413Q;

        /* renamed from: R */
        private int f4414R;

        /* renamed from: S */
        private int f4415S;

        /* renamed from: T */
        private int f4416T;

        /* renamed from: U */
        private String f4417U;

        /* renamed from: V */
        private String f4418V;

        public C0476k() {
            this.f4405I = new ArrayList<>();
            this.f4406J = 1;
            this.f4408L = new ArrayList<>();
            this.f4411O = 8388613;
            this.f4412P = -1;
            this.f4413Q = 0;
            this.f4415S = 80;
        }

        public C0476k(Notification notification) {
            this.f4405I = new ArrayList<>();
            this.f4406J = 1;
            this.f4408L = new ArrayList<>();
            this.f4411O = 8388613;
            this.f4412P = -1;
            this.f4413Q = 0;
            this.f4415S = 80;
            Bundle a = NotificationCompat.m40303a(notification);
            Bundle bundle = a != null ? a.getBundle(f4388j) : null;
            if (bundle != null) {
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(f4389k);
                if (Build.VERSION.SDK_INT >= 16 && parcelableArrayList != null) {
                    Action[] actionArr = new Action[parcelableArrayList.size()];
                    for (int i = 0; i < actionArr.length; i++) {
                        if (Build.VERSION.SDK_INT >= 20) {
                            actionArr[i] = NotificationCompat.m40304a((Notification.Action) parcelableArrayList.get(i));
                        } else if (Build.VERSION.SDK_INT >= 16) {
                            actionArr[i] = NotificationCompatJellybean.m39916a((Bundle) parcelableArrayList.get(i));
                        }
                    }
                    Collections.addAll(this.f4405I, actionArr);
                }
                this.f4406J = bundle.getInt(f4390l, 1);
                this.f4407K = (PendingIntent) bundle.getParcelable(f4391m);
                Notification[] a2 = NotificationCompat.m40301a(bundle, f4392n);
                if (a2 != null) {
                    Collections.addAll(this.f4408L, a2);
                }
                this.f4409M = (Bitmap) bundle.getParcelable(f4393o);
                this.f4410N = bundle.getInt(f4394p);
                this.f4411O = bundle.getInt(f4395q, 8388613);
                this.f4412P = bundle.getInt(f4396r, -1);
                this.f4413Q = bundle.getInt(f4397s, 0);
                this.f4414R = bundle.getInt(f4398t);
                this.f4415S = bundle.getInt(f4399u, 80);
                this.f4416T = bundle.getInt(f4400v);
                this.f4417U = bundle.getString(f4401w);
                this.f4418V = bundle.getString(f4402x);
            }
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0471g
        /* renamed from: a */
        public C0466d mo40079a(C0466d dVar) {
            Bundle bundle = new Bundle();
            if (!this.f4405I.isEmpty()) {
                if (Build.VERSION.SDK_INT >= 16) {
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.f4405I.size());
                    Iterator<Action> it = this.f4405I.iterator();
                    while (it.hasNext()) {
                        Action next = it.next();
                        if (Build.VERSION.SDK_INT >= 20) {
                            arrayList.add(m40073b(next));
                        } else if (Build.VERSION.SDK_INT >= 16) {
                            arrayList.add(NotificationCompatJellybean.m39914a(next));
                        }
                    }
                    bundle.putParcelableArrayList(f4389k, arrayList);
                } else {
                    bundle.putParcelableArrayList(f4389k, null);
                }
            }
            int i = this.f4406J;
            if (i != 1) {
                bundle.putInt(f4390l, i);
            }
            PendingIntent pendingIntent = this.f4407K;
            if (pendingIntent != null) {
                bundle.putParcelable(f4391m, pendingIntent);
            }
            if (!this.f4408L.isEmpty()) {
                ArrayList<Notification> arrayList2 = this.f4408L;
                bundle.putParcelableArray(f4392n, (Parcelable[]) arrayList2.toArray(new Notification[arrayList2.size()]));
            }
            Bitmap bitmap = this.f4409M;
            if (bitmap != null) {
                bundle.putParcelable(f4393o, bitmap);
            }
            int i2 = this.f4410N;
            if (i2 != 0) {
                bundle.putInt(f4394p, i2);
            }
            int i3 = this.f4411O;
            if (i3 != 8388613) {
                bundle.putInt(f4395q, i3);
            }
            int i4 = this.f4412P;
            if (i4 != -1) {
                bundle.putInt(f4396r, i4);
            }
            int i5 = this.f4413Q;
            if (i5 != 0) {
                bundle.putInt(f4397s, i5);
            }
            int i6 = this.f4414R;
            if (i6 != 0) {
                bundle.putInt(f4398t, i6);
            }
            int i7 = this.f4415S;
            if (i7 != 80) {
                bundle.putInt(f4399u, i7);
            }
            int i8 = this.f4416T;
            if (i8 != 0) {
                bundle.putInt(f4400v, i8);
            }
            String str = this.f4417U;
            if (str != null) {
                bundle.putString(f4401w, str);
            }
            String str2 = this.f4418V;
            if (str2 != null) {
                bundle.putString(f4402x, str2);
            }
            dVar.m40198b().putBundle(f4388j, bundle);
            return dVar;
        }

        @RequiresApi(20)
        /* renamed from: b */
        private static Notification.Action m40073b(Action action) {
            Notification.Action.Builder builder;
            Bundle bundle;
            if (Build.VERSION.SDK_INT >= 23) {
                IconCompat b = action.m40284b();
                builder = new Notification.Action.Builder(b == null ? null : b.m39494f(), action.m40283c(), action.m40282d());
            } else {
                IconCompat b2 = action.m40284b();
                builder = new Notification.Action.Builder((b2 == null || b2.m39527a() != 2) ? 0 : b2.m39503c(), action.m40283c(), action.m40282d());
            }
            if (action.m40281e() != null) {
                bundle = new Bundle(action.m40281e());
            } else {
                bundle = new Bundle();
            }
            bundle.putBoolean("android.support.allowGeneratedReplies", action.m40280f());
            if (Build.VERSION.SDK_INT >= 24) {
                builder.setAllowGeneratedReplies(action.m40280f());
            }
            builder.addExtras(bundle);
            RemoteInput[] g = action.m40279g();
            if (g != null) {
                for (RemoteInput remoteInput : RemoteInput.m40017a(g)) {
                    builder.addRemoteInput(remoteInput);
                }
            }
            return builder.build();
        }

        /* renamed from: a */
        public C0476k clone() {
            C0476k kVar = new C0476k();
            kVar.f4405I = new ArrayList<>(this.f4405I);
            kVar.f4406J = this.f4406J;
            kVar.f4407K = this.f4407K;
            kVar.f4408L = new ArrayList<>(this.f4408L);
            kVar.f4409M = this.f4409M;
            kVar.f4410N = this.f4410N;
            kVar.f4411O = this.f4411O;
            kVar.f4412P = this.f4412P;
            kVar.f4413Q = this.f4413Q;
            kVar.f4414R = this.f4414R;
            kVar.f4415S = this.f4415S;
            kVar.f4416T = this.f4416T;
            kVar.f4417U = this.f4417U;
            kVar.f4418V = this.f4418V;
            return kVar;
        }

        /* renamed from: a */
        public C0476k m40080a(Action action) {
            this.f4405I.add(action);
            return this;
        }

        /* renamed from: a */
        public C0476k m40077a(List<Action> list) {
            this.f4405I.addAll(list);
            return this;
        }

        /* renamed from: b */
        public C0476k m40075b() {
            this.f4405I.clear();
            return this;
        }

        /* renamed from: c */
        public List<Action> m40069c() {
            return this.f4405I;
        }

        @Deprecated
        /* renamed from: a */
        public C0476k m40082a(PendingIntent pendingIntent) {
            this.f4407K = pendingIntent;
            return this;
        }

        @Deprecated
        /* renamed from: d */
        public PendingIntent m40066d() {
            return this.f4407K;
        }

        @Deprecated
        /* renamed from: a */
        public C0476k m40083a(Notification notification) {
            this.f4408L.add(notification);
            return this;
        }

        @Deprecated
        /* renamed from: b */
        public C0476k m40071b(List<Notification> list) {
            this.f4408L.addAll(list);
            return this;
        }

        @Deprecated
        /* renamed from: e */
        public C0476k m40063e() {
            this.f4408L.clear();
            return this;
        }

        @Deprecated
        /* renamed from: f */
        public List<Notification> m40060f() {
            return this.f4408L;
        }

        @Deprecated
        /* renamed from: a */
        public C0476k m40081a(Bitmap bitmap) {
            this.f4409M = bitmap;
            return this;
        }

        @Deprecated
        /* renamed from: g */
        public Bitmap m40057g() {
            return this.f4409M;
        }

        @Deprecated
        /* renamed from: a */
        public C0476k m40085a(int i) {
            this.f4410N = i;
            return this;
        }

        @Deprecated
        /* renamed from: h */
        public int m40054h() {
            return this.f4410N;
        }

        @Deprecated
        /* renamed from: b */
        public C0476k m40074b(int i) {
            this.f4411O = i;
            return this;
        }

        @Deprecated
        /* renamed from: i */
        public int m40053i() {
            return this.f4411O;
        }

        /* renamed from: c */
        public C0476k m40068c(int i) {
            this.f4412P = i;
            return this;
        }

        /* renamed from: j */
        public int m40052j() {
            return this.f4412P;
        }

        @Deprecated
        /* renamed from: d */
        public C0476k m40065d(int i) {
            this.f4415S = i;
            return this;
        }

        @Deprecated
        /* renamed from: k */
        public int m40051k() {
            return this.f4415S;
        }

        @Deprecated
        /* renamed from: e */
        public C0476k m40062e(int i) {
            this.f4413Q = i;
            return this;
        }

        @Deprecated
        /* renamed from: l */
        public int m40050l() {
            return this.f4413Q;
        }

        @Deprecated
        /* renamed from: f */
        public C0476k m40059f(int i) {
            this.f4414R = i;
            return this;
        }

        @Deprecated
        /* renamed from: m */
        public int m40049m() {
            return this.f4414R;
        }

        /* renamed from: a */
        public C0476k m40076a(boolean z) {
            m40084a(8, z);
            return this;
        }

        /* renamed from: n */
        public boolean m40048n() {
            return (this.f4406J & 8) != 0;
        }

        /* renamed from: b */
        public C0476k m40070b(boolean z) {
            m40084a(1, z);
            return this;
        }

        /* renamed from: o */
        public boolean m40047o() {
            return (this.f4406J & 1) != 0;
        }

        @Deprecated
        /* renamed from: c */
        public C0476k m40067c(boolean z) {
            m40084a(2, z);
            return this;
        }

        @Deprecated
        /* renamed from: p */
        public boolean m40046p() {
            return (this.f4406J & 2) != 0;
        }

        @Deprecated
        /* renamed from: d */
        public C0476k m40064d(boolean z) {
            m40084a(4, z);
            return this;
        }

        @Deprecated
        /* renamed from: q */
        public boolean m40045q() {
            return (this.f4406J & 4) != 0;
        }

        @Deprecated
        /* renamed from: e */
        public C0476k m40061e(boolean z) {
            m40084a(16, z);
            return this;
        }

        @Deprecated
        /* renamed from: r */
        public boolean m40044r() {
            return (this.f4406J & 16) != 0;
        }

        @Deprecated
        /* renamed from: g */
        public C0476k m40056g(int i) {
            this.f4416T = i;
            return this;
        }

        @Deprecated
        /* renamed from: s */
        public int m40043s() {
            return this.f4416T;
        }

        @Deprecated
        /* renamed from: f */
        public C0476k m40058f(boolean z) {
            m40084a(32, z);
            return this;
        }

        @Deprecated
        /* renamed from: t */
        public boolean m40042t() {
            return (this.f4406J & 32) != 0;
        }

        /* renamed from: g */
        public C0476k m40055g(boolean z) {
            m40084a(64, z);
            return this;
        }

        /* renamed from: u */
        public boolean m40041u() {
            return (this.f4406J & 64) != 0;
        }

        /* renamed from: a */
        public C0476k m40078a(String str) {
            this.f4417U = str;
            return this;
        }

        /* renamed from: v */
        public String m40040v() {
            return this.f4417U;
        }

        /* renamed from: b */
        public C0476k m40072b(String str) {
            this.f4418V = str;
            return this;
        }

        /* renamed from: w */
        public String m40039w() {
            return this.f4418V;
        }

        /* renamed from: a */
        private void m40084a(int i, boolean z) {
            if (z) {
                this.f4406J = i | this.f4406J;
                return;
            }
            this.f4406J = (~i) & this.f4406J;
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$e */
    /* loaded from: classes.dex */
    public static final class C0467e implements AbstractC0471g {
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: a */
        static final String f4318a = "android.car.EXTENSIONS";
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: b */
        static final String f4319b = "invisible_actions";

        /* renamed from: c */
        private static final String f4320c = "large_icon";

        /* renamed from: d */
        private static final String f4321d = "car_conversation";

        /* renamed from: e */
        private static final String f4322e = "app_color";

        /* renamed from: f */
        private static final String f4323f = "author";

        /* renamed from: g */
        private static final String f4324g = "text";

        /* renamed from: h */
        private static final String f4325h = "messages";

        /* renamed from: i */
        private static final String f4326i = "remote_input";

        /* renamed from: j */
        private static final String f4327j = "on_reply";

        /* renamed from: k */
        private static final String f4328k = "on_read";

        /* renamed from: l */
        private static final String f4329l = "participants";

        /* renamed from: m */
        private static final String f4330m = "timestamp";

        /* renamed from: n */
        private Bitmap f4331n;

        /* renamed from: o */
        private C0468a f4332o;

        /* renamed from: p */
        private int f4333p;

        public C0467e() {
            this.f4333p = 0;
        }

        public C0467e(Notification notification) {
            this.f4333p = 0;
            if (Build.VERSION.SDK_INT >= 21) {
                Bundle bundle = NotificationCompat.m40303a(notification) == null ? null : NotificationCompat.m40303a(notification).getBundle(f4318a);
                if (bundle != null) {
                    this.f4331n = (Bitmap) bundle.getParcelable(f4320c);
                    this.f4333p = bundle.getInt(f4322e, 0);
                    this.f4332o = m40150a(bundle.getBundle(f4321d));
                }
            }
        }

        @RequiresApi(21)
        /* renamed from: a */
        private static C0468a m40150a(@Nullable Bundle bundle) {
            String[] strArr;
            RemoteInput remoteInput;
            boolean z;
            if (bundle == null) {
                return null;
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray(f4325h);
            if (parcelableArray != null) {
                String[] strArr2 = new String[parcelableArray.length];
                int i = 0;
                while (true) {
                    if (i >= strArr2.length) {
                        z = true;
                        break;
                    } else if (!(parcelableArray[i] instanceof Bundle)) {
                        z = false;
                        break;
                    } else {
                        strArr2[i] = ((Bundle) parcelableArray[i]).getString("text");
                        if (strArr2[i] == null) {
                            z = false;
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
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(f4328k);
            PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable(f4327j);
            RemoteInput remoteInput2 = (RemoteInput) bundle.getParcelable(f4326i);
            String[] stringArray = bundle.getStringArray(f4329l);
            if (stringArray == null || stringArray.length != 1) {
                return null;
            }
            if (remoteInput2 != null) {
                remoteInput = new RemoteInput(remoteInput2.getResultKey(), remoteInput2.getLabel(), remoteInput2.getChoices(), remoteInput2.getAllowFreeFormInput(), Build.VERSION.SDK_INT >= 29 ? remoteInput2.getEditChoicesBeforeSending() : 0, remoteInput2.getExtras(), null);
            } else {
                remoteInput = null;
            }
            return new C0468a(strArr, remoteInput, pendingIntent2, pendingIntent, stringArray, bundle.getLong("timestamp"));
        }

        @RequiresApi(21)
        /* renamed from: b */
        private static Bundle m40147b(@NonNull C0468a aVar) {
            Bundle bundle = new Bundle();
            String str = (aVar.m40141e() == null || aVar.m40141e().length <= 1) ? null : aVar.m40141e()[0];
            Parcelable[] parcelableArr = new Parcelable[aVar.m40145a().length];
            for (int i = 0; i < parcelableArr.length; i++) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("text", aVar.m40145a()[i]);
                bundle2.putString(f4323f, str);
                parcelableArr[i] = bundle2;
            }
            bundle.putParcelableArray(f4325h, parcelableArr);
            RemoteInput b = aVar.m40144b();
            if (b != null) {
                bundle.putParcelable(f4326i, new RemoteInput.Builder(b.m40024a()).setLabel(b.m40015b()).setChoices(b.m40013c()).setAllowFreeFormInput(b.m40009f()).addExtras(b.m40007h()).build());
            }
            bundle.putParcelable(f4327j, aVar.m40143c());
            bundle.putParcelable(f4328k, aVar.m40142d());
            bundle.putStringArray(f4329l, aVar.m40141e());
            bundle.putLong("timestamp", aVar.m40139g());
            return bundle;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0471g
        /* renamed from: a */
        public C0466d mo40079a(C0466d dVar) {
            if (Build.VERSION.SDK_INT < 21) {
                return dVar;
            }
            Bundle bundle = new Bundle();
            Bitmap bitmap = this.f4331n;
            if (bitmap != null) {
                bundle.putParcelable(f4320c, bitmap);
            }
            int i = this.f4333p;
            if (i != 0) {
                bundle.putInt(f4322e, i);
            }
            C0468a aVar = this.f4332o;
            if (aVar != null) {
                bundle.putBundle(f4321d, m40147b(aVar));
            }
            dVar.m40198b().putBundle(f4318a, bundle);
            return dVar;
        }

        /* renamed from: a */
        public C0467e m40152a(@ColorInt int i) {
            this.f4333p = i;
            return this;
        }

        @ColorInt
        /* renamed from: a */
        public int m40153a() {
            return this.f4333p;
        }

        /* renamed from: a */
        public C0467e m40151a(Bitmap bitmap) {
            this.f4331n = bitmap;
            return this;
        }

        /* renamed from: b */
        public Bitmap m40148b() {
            return this.f4331n;
        }

        @Deprecated
        /* renamed from: a */
        public C0467e m40149a(C0468a aVar) {
            this.f4332o = aVar;
            return this;
        }

        @Deprecated
        /* renamed from: c */
        public C0468a m40146c() {
            return this.f4332o;
        }

        @Deprecated
        /* renamed from: androidx.core.app.NotificationCompat$e$a */
        /* loaded from: classes.dex */
        public static class C0468a {

            /* renamed from: a */
            private final String[] f4334a;

            /* renamed from: b */
            private final RemoteInput f4335b;

            /* renamed from: c */
            private final PendingIntent f4336c;

            /* renamed from: d */
            private final PendingIntent f4337d;

            /* renamed from: e */
            private final String[] f4338e;

            /* renamed from: f */
            private final long f4339f;

            C0468a(String[] strArr, RemoteInput remoteInput, PendingIntent pendingIntent, PendingIntent pendingIntent2, String[] strArr2, long j) {
                this.f4334a = strArr;
                this.f4335b = remoteInput;
                this.f4337d = pendingIntent2;
                this.f4336c = pendingIntent;
                this.f4338e = strArr2;
                this.f4339f = j;
            }

            /* renamed from: a */
            public String[] m40145a() {
                return this.f4334a;
            }

            /* renamed from: b */
            public RemoteInput m40144b() {
                return this.f4335b;
            }

            /* renamed from: c */
            public PendingIntent m40143c() {
                return this.f4336c;
            }

            /* renamed from: d */
            public PendingIntent m40142d() {
                return this.f4337d;
            }

            /* renamed from: e */
            public String[] m40141e() {
                return this.f4338e;
            }

            /* renamed from: f */
            public String m40140f() {
                String[] strArr = this.f4338e;
                if (strArr.length > 0) {
                    return strArr[0];
                }
                return null;
            }

            /* renamed from: g */
            public long m40139g() {
                return this.f4339f;
            }

            /* renamed from: androidx.core.app.NotificationCompat$e$a$a */
            /* loaded from: classes.dex */
            public static class C0469a {

                /* renamed from: a */
                private final List<String> f4340a = new ArrayList();

                /* renamed from: b */
                private final String f4341b;

                /* renamed from: c */
                private RemoteInput f4342c;

                /* renamed from: d */
                private PendingIntent f4343d;

                /* renamed from: e */
                private PendingIntent f4344e;

                /* renamed from: f */
                private long f4345f;

                public C0469a(String str) {
                    this.f4341b = str;
                }

                /* renamed from: a */
                public C0469a m40134a(String str) {
                    this.f4340a.add(str);
                    return this;
                }

                /* renamed from: a */
                public C0469a m40135a(PendingIntent pendingIntent, RemoteInput remoteInput) {
                    this.f4342c = remoteInput;
                    this.f4344e = pendingIntent;
                    return this;
                }

                /* renamed from: a */
                public C0469a m40136a(PendingIntent pendingIntent) {
                    this.f4343d = pendingIntent;
                    return this;
                }

                /* renamed from: a */
                public C0469a m40137a(long j) {
                    this.f4345f = j;
                    return this;
                }

                /* renamed from: a */
                public C0468a m40138a() {
                    List<String> list = this.f4340a;
                    return new C0468a((String[]) list.toArray(new String[list.size()]), this.f4342c, this.f4344e, this.f4343d, new String[]{this.f4341b}, this.f4345f);
                }
            }
        }
    }

    /* renamed from: androidx.core.app.NotificationCompat$c */
    /* loaded from: classes.dex */
    public static final class C0464c {

        /* renamed from: g */
        private static final int f4258g = 1;

        /* renamed from: h */
        private static final int f4259h = 2;

        /* renamed from: a */
        private PendingIntent f4260a;

        /* renamed from: b */
        private PendingIntent f4261b;

        /* renamed from: c */
        private IconCompat f4262c;

        /* renamed from: d */
        private int f4263d;
        @DimenRes

        /* renamed from: e */
        private int f4264e;

        /* renamed from: f */
        private int f4265f;

        private C0464c(PendingIntent pendingIntent, PendingIntent pendingIntent2, IconCompat iconCompat, int i, @DimenRes int i2, int i3) {
            this.f4260a = pendingIntent;
            this.f4262c = iconCompat;
            this.f4263d = i;
            this.f4264e = i2;
            this.f4261b = pendingIntent2;
            this.f4265f = i3;
        }

        @NonNull
        /* renamed from: a */
        public PendingIntent m40242a() {
            return this.f4260a;
        }

        @Nullable
        /* renamed from: b */
        public PendingIntent m40239b() {
            return this.f4261b;
        }

        @NonNull
        /* renamed from: c */
        public IconCompat m40238c() {
            return this.f4262c;
        }

        @Dimension(unit = 0)
        /* renamed from: d */
        public int m40237d() {
            return this.f4263d;
        }

        @DimenRes
        /* renamed from: e */
        public int m40236e() {
            return this.f4264e;
        }

        /* renamed from: f */
        public boolean m40235f() {
            return (this.f4265f & 1) != 0;
        }

        /* renamed from: g */
        public boolean m40234g() {
            return (this.f4265f & 2) != 0;
        }

        @Nullable
        @RequiresApi(29)
        /* renamed from: a */
        public static Notification.BubbleMetadata m40240a(@Nullable C0464c cVar) {
            if (cVar == null) {
                return null;
            }
            Notification.BubbleMetadata.Builder suppressNotification = new Notification.BubbleMetadata.Builder().setAutoExpandBubble(cVar.m40235f()).setDeleteIntent(cVar.m40239b()).setIcon(cVar.m40238c().m39494f()).setIntent(cVar.m40242a()).setSuppressNotification(cVar.m40234g());
            if (cVar.m40237d() != 0) {
                suppressNotification.setDesiredHeight(cVar.m40237d());
            }
            if (cVar.m40236e() != 0) {
                suppressNotification.setDesiredHeightResId(cVar.m40236e());
            }
            return suppressNotification.build();
        }

        @Nullable
        @RequiresApi(29)
        /* renamed from: a */
        public static C0464c m40241a(@Nullable Notification.BubbleMetadata bubbleMetadata) {
            if (bubbleMetadata == null) {
                return null;
            }
            C0465a b = new C0465a().m40228a(bubbleMetadata.getAutoExpandBubble()).m40226b(bubbleMetadata.getDeleteIntent()).m40229a(IconCompat.m39515a(bubbleMetadata.getIcon())).m40230a(bubbleMetadata.getIntent()).m40225b(bubbleMetadata.isNotificationSuppressed());
            if (bubbleMetadata.getDesiredHeight() != 0) {
                b.m40232a(bubbleMetadata.getDesiredHeight());
            }
            if (bubbleMetadata.getDesiredHeightResId() != 0) {
                b.m40227b(bubbleMetadata.getDesiredHeightResId());
            }
            return b.m40233a();
        }

        /* renamed from: androidx.core.app.NotificationCompat$c$a */
        /* loaded from: classes.dex */
        public static final class C0465a {

            /* renamed from: a */
            private PendingIntent f4266a;

            /* renamed from: b */
            private IconCompat f4267b;

            /* renamed from: c */
            private int f4268c;
            @DimenRes

            /* renamed from: d */
            private int f4269d;

            /* renamed from: e */
            private int f4270e;

            /* renamed from: f */
            private PendingIntent f4271f;

            @NonNull
            /* renamed from: a */
            public C0465a m40230a(@NonNull PendingIntent pendingIntent) {
                if (pendingIntent != null) {
                    this.f4266a = pendingIntent;
                    return this;
                }
                throw new IllegalArgumentException("Bubble requires non-null pending intent");
            }

            @NonNull
            /* renamed from: a */
            public C0465a m40229a(@NonNull IconCompat iconCompat) {
                if (iconCompat == null) {
                    throw new IllegalArgumentException("Bubbles require non-null icon");
                } else if (iconCompat.m39527a() != 1) {
                    this.f4267b = iconCompat;
                    return this;
                } else {
                    throw new IllegalArgumentException("When using bitmap based icons, Bubbles require TYPE_ADAPTIVE_BITMAP, please use IconCompat#createWithAdaptiveBitmap instead");
                }
            }

            @NonNull
            /* renamed from: a */
            public C0465a m40232a(@Dimension(unit = 0) int i) {
                this.f4268c = Math.max(i, 0);
                this.f4269d = 0;
                return this;
            }

            @NonNull
            /* renamed from: b */
            public C0465a m40227b(@DimenRes int i) {
                this.f4269d = i;
                this.f4268c = 0;
                return this;
            }

            @NonNull
            /* renamed from: a */
            public C0465a m40228a(boolean z) {
                m40231a(1, z);
                return this;
            }

            @NonNull
            /* renamed from: b */
            public C0465a m40225b(boolean z) {
                m40231a(2, z);
                return this;
            }

            @NonNull
            /* renamed from: b */
            public C0465a m40226b(@Nullable PendingIntent pendingIntent) {
                this.f4271f = pendingIntent;
                return this;
            }

            @NonNull
            @SuppressLint({"SyntheticAccessor"})
            /* renamed from: a */
            public C0464c m40233a() {
                PendingIntent pendingIntent = this.f4266a;
                if (pendingIntent != null) {
                    IconCompat iconCompat = this.f4267b;
                    if (iconCompat != null) {
                        return new C0464c(pendingIntent, this.f4271f, iconCompat, this.f4268c, this.f4269d, this.f4270e);
                    }
                    throw new IllegalStateException("Must supply an icon for the bubble");
                }
                throw new IllegalStateException("Must supply pending intent to bubble");
            }

            /* renamed from: a */
            private C0465a m40231a(int i, boolean z) {
                if (z) {
                    this.f4270e = i | this.f4270e;
                } else {
                    this.f4270e = (~i) & this.f4270e;
                }
                return this;
            }
        }
    }

    /* renamed from: a */
    static Notification[] m40301a(Bundle bundle, String str) {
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
    public static Bundle m40303a(Notification notification) {
        if (Build.VERSION.SDK_INT >= 19) {
            return notification.extras;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return NotificationCompatJellybean.m39918a(notification);
        }
        return null;
    }

    /* renamed from: b */
    public static int m40300b(Notification notification) {
        if (Build.VERSION.SDK_INT >= 19) {
            if (notification.actions != null) {
                return notification.actions.length;
            }
            return 0;
        } else if (Build.VERSION.SDK_INT >= 16) {
            return NotificationCompatJellybean.m39909b(notification);
        } else {
            return 0;
        }
    }

    /* renamed from: a */
    public static Action m40302a(Notification notification, int i) {
        if (Build.VERSION.SDK_INT >= 20) {
            return m40304a(notification.actions[i]);
        }
        Bundle bundle = null;
        if (Build.VERSION.SDK_INT >= 19) {
            Notification.Action action = notification.actions[i];
            SparseArray sparseParcelableArray = notification.extras.getSparseParcelableArray(NotificationCompatExtras.f4507e);
            if (sparseParcelableArray != null) {
                bundle = (Bundle) sparseParcelableArray.get(i);
            }
            return NotificationCompatJellybean.m39920a(action.icon, action.title, action.actionIntent, bundle);
        } else if (Build.VERSION.SDK_INT >= 16) {
            return NotificationCompatJellybean.m39917a(notification, i);
        } else {
            return null;
        }
    }

    @Nullable
    /* renamed from: c */
    public static C0464c m40299c(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 29) {
            return C0464c.m40241a(notification.getBubbleMetadata());
        }
        return null;
    }

    @RequiresApi(20)
    /* renamed from: a */
    static Action m40304a(Notification.Action action) {
        RemoteInput[] remoteInputArr;
        boolean z;
        int i;
        RemoteInput[] remoteInputs = action.getRemoteInputs();
        IconCompat iconCompat = null;
        if (remoteInputs == null) {
            remoteInputArr = null;
        } else {
            RemoteInput[] remoteInputArr2 = new RemoteInput[remoteInputs.length];
            for (int i2 = 0; i2 < remoteInputs.length; i2++) {
                RemoteInput remoteInput = remoteInputs[i2];
                remoteInputArr2[i2] = new RemoteInput(remoteInput.getResultKey(), remoteInput.getLabel(), remoteInput.getChoices(), remoteInput.getAllowFreeFormInput(), Build.VERSION.SDK_INT >= 29 ? remoteInput.getEditChoicesBeforeSending() : 0, remoteInput.getExtras(), null);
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
        boolean isContextual = Build.VERSION.SDK_INT >= 29 ? action.isContextual() : false;
        if (Build.VERSION.SDK_INT < 23) {
            return new Action(action.icon, action.title, action.actionIntent, action.getExtras(), remoteInputArr, (RemoteInput[]) null, z, i, z2, isContextual);
        }
        if (action.getIcon() == null && action.icon != 0) {
            return new Action(action.icon, action.title, action.actionIntent, action.getExtras(), remoteInputArr, (RemoteInput[]) null, z, i, z2, isContextual);
        }
        if (action.getIcon() != null) {
            iconCompat = IconCompat.m39506b(action.getIcon());
        }
        return new Action(iconCompat, action.title, action.actionIntent, action.getExtras(), remoteInputArr, (RemoteInput[]) null, z, i, z2, isContextual);
    }

    @RequiresApi(21)
    /* renamed from: d */
    public static List<Action> m40298d(Notification notification) {
        Bundle bundle;
        ArrayList arrayList = new ArrayList();
        Bundle bundle2 = notification.extras.getBundle("android.car.EXTENSIONS");
        if (!(bundle2 == null || (bundle = bundle2.getBundle("invisible_actions")) == null)) {
            for (int i = 0; i < bundle.size(); i++) {
                arrayList.add(NotificationCompatJellybean.m39916a(bundle.getBundle(Integer.toString(i))));
            }
        }
        return arrayList;
    }

    @RequiresApi(19)
    /* renamed from: e */
    public static CharSequence m40297e(Notification notification) {
        return notification.extras.getCharSequence(f4203v);
    }

    /* renamed from: f */
    public static String m40296f(Notification notification) {
        if (Build.VERSION.SDK_INT >= 21) {
            return notification.category;
        }
        return null;
    }

    /* renamed from: g */
    public static boolean m40295g(Notification notification) {
        if (Build.VERSION.SDK_INT >= 20) {
            return (notification.flags & 256) != 0;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return notification.extras.getBoolean(NotificationCompatExtras.f4503a);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return NotificationCompatJellybean.m39918a(notification).getBoolean(NotificationCompatExtras.f4503a);
        }
        return false;
    }

    /* renamed from: h */
    public static String m40294h(Notification notification) {
        if (Build.VERSION.SDK_INT >= 20) {
            return notification.getGroup();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return notification.extras.getString(NotificationCompatExtras.f4504b);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return NotificationCompatJellybean.m39918a(notification).getString(NotificationCompatExtras.f4504b);
        }
        return null;
    }

    /* renamed from: i */
    public static boolean m40293i(Notification notification) {
        if (Build.VERSION.SDK_INT >= 20) {
            return (notification.flags & 512) != 0;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return notification.extras.getBoolean(NotificationCompatExtras.f4505c);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return NotificationCompatJellybean.m39918a(notification).getBoolean(NotificationCompatExtras.f4505c);
        }
        return false;
    }

    /* renamed from: j */
    public static String m40292j(Notification notification) {
        if (Build.VERSION.SDK_INT >= 20) {
            return notification.getSortKey();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return notification.extras.getString(NotificationCompatExtras.f4506d);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return NotificationCompatJellybean.m39918a(notification).getString(NotificationCompatExtras.f4506d);
        }
        return null;
    }

    /* renamed from: k */
    public static String m40291k(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getChannelId();
        }
        return null;
    }

    /* renamed from: l */
    public static long m40290l(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getTimeoutAfter();
        }
        return 0L;
    }

    /* renamed from: m */
    public static int m40289m(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getBadgeIconType();
        }
        return 0;
    }

    /* renamed from: n */
    public static String m40288n(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getShortcutId();
        }
        return null;
    }

    /* renamed from: o */
    public static int m40287o(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getGroupAlertBehavior();
        }
        return 0;
    }

    /* renamed from: p */
    public static boolean m40286p(Notification notification) {
        if (Build.VERSION.SDK_INT >= 29) {
            return notification.getAllowSystemGeneratedContextualActions();
        }
        return false;
    }
}
