package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.widget.RemoteViews;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.C0236R;
import androidx.core.content.LocusIdCompat;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.text.BidiFormatter;
import com.tencent.smtt.sdk.WebView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class NotificationCompat {

    /* loaded from: classes.dex */
    public static class Action {

        /* renamed from: a */
        public final Bundle f3026a;
        @Nullable

        /* renamed from: b */
        public IconCompat f3027b;

        /* renamed from: c */
        public final RemoteInput[] f3028c;

        /* renamed from: d */
        public final RemoteInput[] f3029d;

        /* renamed from: e */
        public boolean f3030e;

        /* renamed from: f */
        public boolean f3031f;

        /* renamed from: g */
        public final int f3032g;

        /* renamed from: h */
        public final boolean f3033h;
        @Deprecated

        /* renamed from: i */
        public int f3034i;

        /* renamed from: j */
        public CharSequence f3035j;

        /* renamed from: k */
        public PendingIntent f3036k;

        /* loaded from: classes.dex */
        public static final class Builder {
        }

        /* loaded from: classes.dex */
        public interface Extender {
        }

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface SemanticAction {
        }

        /* loaded from: classes.dex */
        public static final class WearableExtender implements Extender {

            /* renamed from: a */
            public int f3037a = 1;

            /* renamed from: b */
            public CharSequence f3038b;

            /* renamed from: c */
            public CharSequence f3039c;

            /* renamed from: d */
            public CharSequence f3040d;

            @NonNull
            public WearableExtender clone() {
                WearableExtender wearableExtender = new WearableExtender();
                wearableExtender.f3037a = this.f3037a;
                wearableExtender.f3038b = this.f3038b;
                wearableExtender.f3039c = this.f3039c;
                wearableExtender.f3040d = this.f3040d;
                return wearableExtender;
            }
        }

        @Nullable
        /* renamed from: a */
        public PendingIntent m40292a() {
            return this.f3036k;
        }

        /* renamed from: b */
        public boolean m40291b() {
            return this.f3030e;
        }

        @Nullable
        /* renamed from: c */
        public RemoteInput[] m40290c() {
            return this.f3029d;
        }

        @NonNull
        /* renamed from: d */
        public Bundle m40289d() {
            return this.f3026a;
        }

        @Deprecated
        /* renamed from: e */
        public int m40288e() {
            return this.f3034i;
        }

        @Nullable
        /* renamed from: f */
        public IconCompat m40287f() {
            int i;
            if (this.f3027b == null && (i = this.f3034i) != 0) {
                this.f3027b = IconCompat.m39948a(null, "", i);
            }
            return this.f3027b;
        }

        @Nullable
        /* renamed from: g */
        public RemoteInput[] m40286g() {
            return this.f3028c;
        }

        /* renamed from: h */
        public int m40285h() {
            return this.f3032g;
        }

        /* renamed from: i */
        public boolean m40284i() {
            return this.f3031f;
        }

        @Nullable
        /* renamed from: j */
        public CharSequence m40283j() {
            return this.f3035j;
        }

        /* renamed from: k */
        public boolean m40282k() {
            return this.f3033h;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface BadgeIconType {
    }

    /* loaded from: classes.dex */
    public static class BigPictureStyle extends Style {

        /* renamed from: e */
        public Bitmap f3041e;

        /* renamed from: f */
        public IconCompat f3042f;

        /* renamed from: g */
        public boolean f3043g;

        /* loaded from: classes.dex */
        private static class Api16Impl {
            /* renamed from: a */
            public static void m40281a(Notification.BigPictureStyle bigPictureStyle, Bitmap bitmap) {
                bigPictureStyle.bigLargeIcon(bitmap);
            }

            /* renamed from: a */
            public static void m40280a(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setSummaryText(charSequence);
            }
        }

        /* loaded from: classes.dex */
        private static class Api23Impl {
            /* renamed from: a */
            public static void m40279a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* renamed from: a */
        public void mo38011a(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.BigPictureStyle bigPicture = new Notification.BigPictureStyle(notificationBuilderWithBuilderAccessor.mo40218a()).setBigContentTitle(this.f3115b).bigPicture(this.f3041e);
                if (this.f3043g) {
                    IconCompat iconCompat = this.f3042f;
                    Context context = null;
                    if (iconCompat == null) {
                        Api16Impl.m40281a(bigPicture, (Bitmap) null);
                    } else if (Build.VERSION.SDK_INT >= 23) {
                        if (notificationBuilderWithBuilderAccessor instanceof NotificationCompatBuilder) {
                            context = ((NotificationCompatBuilder) notificationBuilderWithBuilderAccessor).m40211d();
                        }
                        Api23Impl.m40279a(bigPicture, this.f3042f.m39934e(context));
                    } else if (iconCompat.m39935e() == 1) {
                        Api16Impl.m40281a(bigPicture, this.f3042f.m39944b());
                    } else {
                        Api16Impl.m40281a(bigPicture, (Bitmap) null);
                    }
                }
                if (this.f3117d) {
                    Api16Impl.m40280a(bigPicture, this.f3116c);
                }
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        @NonNull
        /* renamed from: b */
        public String mo40219b() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }
    }

    /* loaded from: classes.dex */
    public static final class BubbleMetadata {

        /* renamed from: a */
        public PendingIntent f3045a;

        /* renamed from: b */
        public PendingIntent f3046b;

        /* renamed from: c */
        public IconCompat f3047c;

        /* renamed from: d */
        public int f3048d;
        @DimenRes

        /* renamed from: e */
        public int f3049e;

        /* renamed from: f */
        public int f3050f;

        /* renamed from: g */
        public String f3051g;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public static class Api29Impl {
            @Nullable
            /* renamed from: a */
            public static Notification.BubbleMetadata m40269a(@Nullable BubbleMetadata bubbleMetadata) {
                if (bubbleMetadata == null || bubbleMetadata.m40272f() == null) {
                    return null;
                }
                Notification.BubbleMetadata.Builder suppressNotification = new Notification.BubbleMetadata.Builder().setIcon(bubbleMetadata.m40273e().m39930i()).setIntent(bubbleMetadata.m40272f()).setDeleteIntent(bubbleMetadata.m40276b()).setAutoExpandBubble(bubbleMetadata.m40278a()).setSuppressNotification(bubbleMetadata.m40270h());
                if (bubbleMetadata.m40275c() != 0) {
                    suppressNotification.setDesiredHeight(bubbleMetadata.m40275c());
                }
                if (bubbleMetadata.m40274d() != 0) {
                    suppressNotification.setDesiredHeightResId(bubbleMetadata.m40274d());
                }
                return suppressNotification.build();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public static class Api30Impl {
            @Nullable
            /* renamed from: a */
            public static Notification.BubbleMetadata m40268a(@Nullable BubbleMetadata bubbleMetadata) {
                Notification.BubbleMetadata.Builder builder;
                if (bubbleMetadata == null) {
                    return null;
                }
                if (bubbleMetadata.m40271g() != null) {
                    builder = new Notification.BubbleMetadata.Builder(bubbleMetadata.m40271g());
                } else {
                    builder = new Notification.BubbleMetadata.Builder(bubbleMetadata.m40272f(), bubbleMetadata.m40273e().m39930i());
                }
                builder.setDeleteIntent(bubbleMetadata.m40276b()).setAutoExpandBubble(bubbleMetadata.m40278a()).setSuppressNotification(bubbleMetadata.m40270h());
                if (bubbleMetadata.m40275c() != 0) {
                    builder.setDesiredHeight(bubbleMetadata.m40275c());
                }
                if (bubbleMetadata.m40274d() != 0) {
                    builder.setDesiredHeightResId(bubbleMetadata.m40274d());
                }
                return builder.build();
            }
        }

        /* loaded from: classes.dex */
        public static final class Builder {
        }

        /* renamed from: a */
        public boolean m40278a() {
            return (this.f3050f & 1) != 0;
        }

        @Nullable
        /* renamed from: b */
        public PendingIntent m40276b() {
            return this.f3046b;
        }

        /* renamed from: c */
        public int m40275c() {
            return this.f3048d;
        }

        @DimenRes
        /* renamed from: d */
        public int m40274d() {
            return this.f3049e;
        }

        @Nullable
        @SuppressLint({"InvalidNullConversion"})
        /* renamed from: e */
        public IconCompat m40273e() {
            return this.f3047c;
        }

        @Nullable
        @SuppressLint({"InvalidNullConversion"})
        /* renamed from: f */
        public PendingIntent m40272f() {
            return this.f3045a;
        }

        @Nullable
        /* renamed from: g */
        public String m40271g() {
            return this.f3051g;
        }

        /* renamed from: h */
        public boolean m40270h() {
            return (this.f3050f & 2) != 0;
        }

        @Nullable
        /* renamed from: a */
        public static Notification.BubbleMetadata m40277a(@Nullable BubbleMetadata bubbleMetadata) {
            if (bubbleMetadata == null) {
                return null;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                return Api30Impl.m40268a(bubbleMetadata);
            }
            if (i == 29) {
                return Api29Impl.m40269a(bubbleMetadata);
            }
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static class Builder {

        /* renamed from: B */
        public boolean f3053B;

        /* renamed from: C */
        public boolean f3054C;

        /* renamed from: D */
        public String f3055D;

        /* renamed from: E */
        public Bundle f3056E;

        /* renamed from: H */
        public Notification f3059H;

        /* renamed from: I */
        public RemoteViews f3060I;

        /* renamed from: J */
        public RemoteViews f3061J;

        /* renamed from: K */
        public RemoteViews f3062K;

        /* renamed from: L */
        public String f3063L;

        /* renamed from: N */
        public String f3065N;

        /* renamed from: O */
        public LocusIdCompat f3066O;

        /* renamed from: P */
        public long f3067P;

        /* renamed from: S */
        public BubbleMetadata f3070S;

        /* renamed from: U */
        public boolean f3072U;

        /* renamed from: V */
        public Icon f3073V;

        /* renamed from: a */
        public Context f3075a;

        /* renamed from: e */
        public CharSequence f3079e;

        /* renamed from: f */
        public CharSequence f3080f;

        /* renamed from: g */
        public PendingIntent f3081g;

        /* renamed from: h */
        public PendingIntent f3082h;

        /* renamed from: i */
        public RemoteViews f3083i;

        /* renamed from: j */
        public Bitmap f3084j;

        /* renamed from: k */
        public CharSequence f3085k;

        /* renamed from: l */
        public int f3086l;

        /* renamed from: o */
        public boolean f3089o;

        /* renamed from: p */
        public boolean f3090p;

        /* renamed from: q */
        public Style f3091q;

        /* renamed from: r */
        public CharSequence f3092r;

        /* renamed from: s */
        public CharSequence f3093s;

        /* renamed from: t */
        public CharSequence[] f3094t;

        /* renamed from: u */
        public int f3095u;

        /* renamed from: v */
        public int f3096v;

        /* renamed from: w */
        public boolean f3097w;

        /* renamed from: x */
        public String f3098x;

        /* renamed from: y */
        public boolean f3099y;

        /* renamed from: z */
        public String f3100z;

        /* renamed from: b */
        public ArrayList<Action> f3076b = new ArrayList<>();
        @NonNull

        /* renamed from: c */
        public ArrayList<Person> f3077c = new ArrayList<>();

        /* renamed from: d */
        public ArrayList<Action> f3078d = new ArrayList<>();

        /* renamed from: n */
        public boolean f3088n = true;

        /* renamed from: A */
        public boolean f3052A = false;

        /* renamed from: F */
        public int f3057F = 0;

        /* renamed from: G */
        public int f3058G = 0;

        /* renamed from: M */
        public int f3064M = 0;

        /* renamed from: Q */
        public int f3068Q = 0;

        /* renamed from: T */
        public Notification f3071T = new Notification();

        /* renamed from: m */
        public int f3087m = 0;
        @Deprecated

        /* renamed from: W */
        public ArrayList<String> f3074W = new ArrayList<>();

        /* renamed from: R */
        public boolean f3069R = true;

        public Builder(@NonNull Context context, @NonNull String str) {
            this.f3075a = context;
            this.f3063L = str;
            this.f3071T.when = System.currentTimeMillis();
            this.f3071T.audioStreamType = -1;
        }

        @NonNull
        /* renamed from: a */
        public Builder m40263a(long j) {
            this.f3071T.when = j;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public Builder m40258b(int i) {
            this.f3071T.icon = i;
            return this;
        }

        @NonNull
        /* renamed from: c */
        public Builder m40254c(@Nullable CharSequence charSequence) {
            this.f3079e = m40261a(charSequence);
            return this;
        }

        @NonNull
        /* renamed from: d */
        public Builder m40252d(@Nullable CharSequence charSequence) {
            this.f3071T.tickerText = m40261a(charSequence);
            return this;
        }

        @NonNull
        /* renamed from: e */
        public Bundle m40251e() {
            if (this.f3056E == null) {
                this.f3056E = new Bundle();
            }
            return this.f3056E;
        }

        /* renamed from: f */
        public RemoteViews m40250f() {
            return this.f3062K;
        }

        /* renamed from: g */
        public int m40249g() {
            return this.f3087m;
        }

        /* renamed from: h */
        public long m40248h() {
            if (this.f3088n) {
                return this.f3071T.when;
            }
            return 0L;
        }

        @NonNull
        /* renamed from: a */
        public Builder m40265a(int i, int i2, boolean z) {
            this.f3095u = i;
            this.f3096v = i2;
            this.f3097w = z;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public Builder m40257b(@Nullable CharSequence charSequence) {
            this.f3080f = m40261a(charSequence);
            return this;
        }

        @ColorInt
        /* renamed from: c */
        public int m40255c() {
            return this.f3057F;
        }

        /* renamed from: d */
        public RemoteViews m40253d() {
            return this.f3060I;
        }

        @NonNull
        /* renamed from: b */
        public Builder m40256b(boolean z) {
            m40264a(8, z);
            return this;
        }

        /* renamed from: b */
        public RemoteViews m40259b() {
            return this.f3061J;
        }

        @NonNull
        /* renamed from: a */
        public Builder m40262a(@Nullable PendingIntent pendingIntent) {
            this.f3081g = pendingIntent;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Builder m40260a(boolean z) {
            m40264a(16, z);
            return this;
        }

        /* renamed from: a */
        public final void m40264a(int i, boolean z) {
            if (z) {
                Notification notification = this.f3071T;
                notification.flags = i | notification.flags;
                return;
            }
            Notification notification2 = this.f3071T;
            notification2.flags = (~i) & notification2.flags;
        }

        @NonNull
        /* renamed from: a */
        public Builder m40266a(int i) {
            this.f3087m = i;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Notification m40267a() {
            return new NotificationCompatBuilder(this).m40213b();
        }

        @Nullable
        /* renamed from: a */
        public static CharSequence m40261a(@Nullable CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }
    }

    /* loaded from: classes.dex */
    public static final class CarExtender implements Extender {

        /* renamed from: a */
        public int f3101a = 0;

        @Deprecated
        /* loaded from: classes.dex */
        public static class UnreadConversation {

            /* loaded from: classes.dex */
            public static class Builder {
            }
        }
    }

    /* loaded from: classes.dex */
    public interface Extender {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface GroupAlertBehavior {
    }

    /* loaded from: classes.dex */
    public static class InboxStyle extends Style {

        /* renamed from: e */
        public ArrayList<CharSequence> f3102e = new ArrayList<>();

        @Override // androidx.core.app.NotificationCompat.Style
        /* renamed from: a */
        public void mo38011a(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(notificationBuilderWithBuilderAccessor.mo40218a()).setBigContentTitle(this.f3115b);
                if (this.f3117d) {
                    bigContentTitle.setSummaryText(this.f3116c);
                }
                Iterator<CharSequence> it = this.f3102e.iterator();
                while (it.hasNext()) {
                    bigContentTitle.addLine(it.next());
                }
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        @NonNull
        /* renamed from: b */
        public String mo40219b() {
            return "androidx.core.app.NotificationCompat$InboxStyle";
        }
    }

    /* loaded from: classes.dex */
    public static class MessagingStyle extends Style {

        /* renamed from: e */
        public final List<Message> f3103e = new ArrayList();

        /* renamed from: f */
        public final List<Message> f3104f = new ArrayList();

        /* renamed from: g */
        public Person f3105g;
        @Nullable

        /* renamed from: h */
        public CharSequence f3106h;
        @Nullable

        /* renamed from: i */
        public Boolean f3107i;

        /* loaded from: classes.dex */
        public static final class Message {

            /* renamed from: a */
            public final CharSequence f3108a;

            /* renamed from: b */
            public final long f3109b;
            @Nullable

            /* renamed from: c */
            public final Person f3110c;

            /* renamed from: d */
            public Bundle f3111d;
            @Nullable

            /* renamed from: e */
            public String f3112e;
            @Nullable

            /* renamed from: f */
            public Uri f3113f;

            @Nullable
            /* renamed from: a */
            public String m40238a() {
                return this.f3112e;
            }

            @Nullable
            /* renamed from: b */
            public Uri m40236b() {
                return this.f3113f;
            }

            @Nullable
            /* renamed from: c */
            public Person m40235c() {
                return this.f3110c;
            }

            @Nullable
            /* renamed from: d */
            public CharSequence m40234d() {
                return this.f3108a;
            }

            /* renamed from: e */
            public long m40233e() {
                return this.f3109b;
            }

            @NonNull
            /* renamed from: f */
            public Notification.MessagingStyle.Message m40232f() {
                Notification.MessagingStyle.Message message;
                Person c = m40235c();
                CharSequence charSequence = null;
                Person person = null;
                if (Build.VERSION.SDK_INT >= 28) {
                    CharSequence d = m40234d();
                    long e = m40233e();
                    if (c != null) {
                        person = c.m40176h();
                    }
                    message = new Notification.MessagingStyle.Message(d, e, person);
                } else {
                    CharSequence d2 = m40234d();
                    long e2 = m40233e();
                    if (c != null) {
                        charSequence = c.m40181c();
                    }
                    message = new Notification.MessagingStyle.Message(d2, e2, charSequence);
                }
                if (m40238a() != null) {
                    message.setData(m40238a(), m40236b());
                }
                return message;
            }

            @NonNull
            /* renamed from: g */
            public final Bundle m40231g() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.f3108a;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong("time", this.f3109b);
                Person person = this.f3110c;
                if (person != null) {
                    bundle.putCharSequence("sender", person.m40181c());
                    if (Build.VERSION.SDK_INT >= 28) {
                        bundle.putParcelable("sender_person", this.f3110c.m40176h());
                    } else {
                        bundle.putBundle("person", this.f3110c.m40175i());
                    }
                }
                String str = this.f3112e;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.f3113f;
                if (uri != null) {
                    bundle.putParcelable("uri", uri);
                }
                Bundle bundle2 = this.f3111d;
                if (bundle2 != null) {
                    bundle.putBundle("extras", bundle2);
                }
                return bundle;
            }

            @NonNull
            /* renamed from: a */
            public static Bundle[] m40237a(@NonNull List<Message> list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    bundleArr[i] = list.get(i).m40231g();
                }
                return bundleArr;
            }
        }

        @NonNull
        /* renamed from: a */
        public MessagingStyle m40242a(boolean z) {
            this.f3107i = Boolean.valueOf(z);
            return this;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        @NonNull
        /* renamed from: b */
        public String mo40219b() {
            return "androidx.core.app.NotificationCompat$MessagingStyle";
        }

        @Nullable
        /* renamed from: c */
        public final Message m40241c() {
            List<Message> list;
            for (int size = this.f3103e.size() - 1; size >= 0; size--) {
                Message message = this.f3103e.get(size);
                if (!(message.m40235c() == null || TextUtils.isEmpty(message.m40235c().m40181c()))) {
                    return message;
                }
            }
            if (this.f3103e.isEmpty()) {
                return null;
            }
            return this.f3103e.get(list.size() - 1);
        }

        /* renamed from: d */
        public final boolean m40240d() {
            for (int size = this.f3103e.size() - 1; size >= 0; size--) {
                Message message = this.f3103e.get(size);
                if (message.m40235c() != null && message.m40235c().m40181c() == null) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: e */
        public boolean m40239e() {
            Builder builder = this.f3114a;
            if (builder != null && builder.f3075a.getApplicationInfo().targetSdkVersion < 28 && this.f3107i == null) {
                return this.f3106h != null;
            }
            Boolean bool = this.f3107i;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* renamed from: a */
        public void mo38011a(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            CharSequence charSequence;
            Notification.MessagingStyle messagingStyle;
            m40242a(m40239e());
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                if (i >= 28) {
                    messagingStyle = new Notification.MessagingStyle(this.f3105g.m40176h());
                } else {
                    messagingStyle = new Notification.MessagingStyle(this.f3105g.m40181c());
                }
                for (Message message : this.f3103e) {
                    messagingStyle.addMessage(message.m40232f());
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    for (Message message2 : this.f3104f) {
                        messagingStyle.addHistoricMessage(message2.m40232f());
                    }
                }
                if (this.f3107i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                    messagingStyle.setConversationTitle(this.f3106h);
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    messagingStyle.setGroupConversation(this.f3107i.booleanValue());
                }
                messagingStyle.setBuilder(notificationBuilderWithBuilderAccessor.mo40218a());
                return;
            }
            Message c = m40241c();
            if (this.f3106h != null && this.f3107i.booleanValue()) {
                notificationBuilderWithBuilderAccessor.mo40218a().setContentTitle(this.f3106h);
            } else if (c != null) {
                notificationBuilderWithBuilderAccessor.mo40218a().setContentTitle("");
                if (c.m40235c() != null) {
                    notificationBuilderWithBuilderAccessor.mo40218a().setContentTitle(c.m40235c().m40181c());
                }
            }
            if (c != null) {
                Notification.Builder a = notificationBuilderWithBuilderAccessor.mo40218a();
                if (this.f3106h != null) {
                    charSequence = m40243a(c);
                } else {
                    charSequence = c.m40234d();
                }
                a.setContentText(charSequence);
            }
            if (Build.VERSION.SDK_INT >= 16) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                boolean z = this.f3106h != null || m40240d();
                for (int size = this.f3103e.size() - 1; size >= 0; size--) {
                    Message message3 = this.f3103e.get(size);
                    CharSequence a2 = z ? m40243a(message3) : message3.m40234d();
                    if (size != this.f3103e.size() - 1) {
                        spannableStringBuilder.insert(0, (CharSequence) "\n");
                    }
                    spannableStringBuilder.insert(0, a2);
                }
                new Notification.BigTextStyle(notificationBuilderWithBuilderAccessor.mo40218a()).setBigContentTitle(null).bigText(spannableStringBuilder);
            }
        }

        /* renamed from: a */
        public final CharSequence m40243a(@NonNull Message message) {
            BidiFormatter a = BidiFormatter.m39840a();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            boolean z = Build.VERSION.SDK_INT >= 21;
            int i = z ? WebView.NIGHT_MODE_COLOR : -1;
            CharSequence charSequence = "";
            CharSequence c = message.m40235c() == null ? charSequence : message.m40235c().m40181c();
            if (TextUtils.isEmpty(c)) {
                c = this.f3105g.m40181c();
                if (z && this.f3114a.m40255c() != 0) {
                    i = this.f3114a.m40255c();
                }
            }
            CharSequence c2 = a.m39830c(c);
            spannableStringBuilder.append(c2);
            spannableStringBuilder.setSpan(m40244a(i), spannableStringBuilder.length() - c2.length(), spannableStringBuilder.length(), 33);
            if (message.m40234d() != null) {
                charSequence = message.m40234d();
            }
            spannableStringBuilder.append((CharSequence) "  ").append(a.m39830c(charSequence));
            return spannableStringBuilder;
        }

        @NonNull
        /* renamed from: a */
        public final TextAppearanceSpan m40244a(int i) {
            return new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null);
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* renamed from: a */
        public void mo40225a(@NonNull Bundle bundle) {
            super.mo40225a(bundle);
            bundle.putCharSequence("android.selfDisplayName", this.f3105g.m40181c());
            bundle.putBundle("android.messagingStyleUser", this.f3105g.m40175i());
            bundle.putCharSequence("android.hiddenConversationTitle", this.f3106h);
            if (this.f3106h != null && this.f3107i.booleanValue()) {
                bundle.putCharSequence("android.conversationTitle", this.f3106h);
            }
            if (!this.f3103e.isEmpty()) {
                bundle.putParcelableArray("android.messages", Message.m40237a(this.f3103e));
            }
            if (!this.f3104f.isEmpty()) {
                bundle.putParcelableArray("android.messages.historic", Message.m40237a(this.f3104f));
            }
            Boolean bool = this.f3107i;
            if (bool != null) {
                bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface NotificationVisibility {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface StreamType {
    }

    /* loaded from: classes.dex */
    public static final class WearableExtender implements Extender {

        /* renamed from: c */
        public PendingIntent f3120c;

        /* renamed from: e */
        public Bitmap f3122e;

        /* renamed from: f */
        public int f3123f;

        /* renamed from: j */
        public int f3127j;

        /* renamed from: l */
        public int f3129l;

        /* renamed from: m */
        public String f3130m;

        /* renamed from: n */
        public String f3131n;

        /* renamed from: a */
        public ArrayList<Action> f3118a = new ArrayList<>();

        /* renamed from: b */
        public int f3119b = 1;

        /* renamed from: d */
        public ArrayList<Notification> f3121d = new ArrayList<>();

        /* renamed from: g */
        public int f3124g = 8388613;

        /* renamed from: h */
        public int f3125h = -1;

        /* renamed from: i */
        public int f3126i = 0;

        /* renamed from: k */
        public int f3128k = 80;

        @NonNull
        public WearableExtender clone() {
            WearableExtender wearableExtender = new WearableExtender();
            wearableExtender.f3118a = new ArrayList<>(this.f3118a);
            wearableExtender.f3119b = this.f3119b;
            wearableExtender.f3120c = this.f3120c;
            wearableExtender.f3121d = new ArrayList<>(this.f3121d);
            wearableExtender.f3122e = this.f3122e;
            wearableExtender.f3123f = this.f3123f;
            wearableExtender.f3124g = this.f3124g;
            wearableExtender.f3125h = this.f3125h;
            wearableExtender.f3126i = this.f3126i;
            wearableExtender.f3127j = this.f3127j;
            wearableExtender.f3128k = this.f3128k;
            wearableExtender.f3129l = this.f3129l;
            wearableExtender.f3130m = this.f3130m;
            wearableExtender.f3131n = this.f3131n;
            return wearableExtender;
        }
    }

    @Nullable
    /* renamed from: a */
    public static Bundle m40293a(@NonNull Notification notification) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            return notification.extras;
        }
        if (i >= 16) {
            return NotificationCompatJellybean.m40209a(notification);
        }
        return null;
    }

    /* loaded from: classes.dex */
    public static class DecoratedCustomViewStyle extends Style {
        @Override // androidx.core.app.NotificationCompat.Style
        /* renamed from: a */
        public void mo38011a(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                notificationBuilderWithBuilderAccessor.mo40218a().setStyle(new Notification.DecoratedCustomViewStyle());
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* renamed from: b */
        public RemoteViews mo38009b(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews b = this.f3114a.m40259b();
            if (b == null) {
                b = this.f3114a.m40253d();
            }
            if (b == null) {
                return null;
            }
            return m40247a(b, true);
        }

        @Override // androidx.core.app.NotificationCompat.Style
        @NonNull
        /* renamed from: b */
        public String mo40219b() {
            return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* renamed from: c */
        public RemoteViews mo38007c(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT < 24 && this.f3114a.m40253d() != null) {
                return m40247a(this.f3114a.m40253d(), false);
            }
            return null;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* renamed from: d */
        public RemoteViews mo38014d(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews f = this.f3114a.m40250f();
            RemoteViews d = f != null ? f : this.f3114a.m40253d();
            if (f == null) {
                return null;
            }
            return m40247a(d, true);
        }

        /* renamed from: a */
        public final RemoteViews m40247a(RemoteViews remoteViews, boolean z) {
            int min;
            boolean z2 = true;
            int i = 0;
            RemoteViews a = m40220a(true, C0236R.C0240layout.notification_template_custom_big, false);
            a.removeAllViews(C0236R.C0239id.actions);
            List<Action> a2 = m40245a(this.f3114a.f3076b);
            if (!z || a2 == null || (min = Math.min(a2.size(), 3)) <= 0) {
                z2 = false;
            } else {
                for (int i2 = 0; i2 < min; i2++) {
                    a.addView(C0236R.C0239id.actions, m40246a(a2.get(i2)));
                }
            }
            if (!z2) {
                i = 8;
            }
            a.setViewVisibility(C0236R.C0239id.actions, i);
            a.setViewVisibility(C0236R.C0239id.action_divider, i);
            m40223a(a, remoteViews);
            return a;
        }

        /* renamed from: a */
        public static List<Action> m40245a(List<Action> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Action action : list) {
                if (!action.m40282k()) {
                    arrayList.add(action);
                }
            }
            return arrayList;
        }

        /* renamed from: a */
        public final RemoteViews m40246a(Action action) {
            int i;
            boolean z = action.f3036k == null;
            String packageName = this.f3114a.f3075a.getPackageName();
            if (z) {
                i = C0236R.C0240layout.notification_action_tombstone;
            } else {
                i = C0236R.C0240layout.notification_action;
            }
            RemoteViews remoteViews = new RemoteViews(packageName, i);
            IconCompat f = action.m40287f();
            if (f != null) {
                remoteViews.setImageViewBitmap(C0236R.C0239id.action_image, m40222a(f, this.f3114a.f3075a.getResources().getColor(C0236R.C0237color.notification_action_color_filter)));
            }
            remoteViews.setTextViewText(C0236R.C0239id.action_text, action.f3035j);
            if (!z) {
                remoteViews.setOnClickPendingIntent(C0236R.C0239id.action_container, action.f3036k);
            }
            if (Build.VERSION.SDK_INT >= 15) {
                remoteViews.setContentDescription(C0236R.C0239id.action_container, action.f3035j);
            }
            return remoteViews;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Style {

        /* renamed from: a */
        public Builder f3114a;

        /* renamed from: b */
        public CharSequence f3115b;

        /* renamed from: c */
        public CharSequence f3116c;

        /* renamed from: d */
        public boolean f3117d = false;

        /* renamed from: a */
        public static float m40229a(float f, float f2, float f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }

        /* renamed from: a */
        public void mo40225a(@NonNull Bundle bundle) {
            if (this.f3117d) {
                bundle.putCharSequence(com.lody.virtual.server.notification.NotificationCompat.EXTRA_SUMMARY_TEXT, this.f3116c);
            }
            CharSequence charSequence = this.f3115b;
            if (charSequence != null) {
                bundle.putCharSequence(com.lody.virtual.server.notification.NotificationCompat.EXTRA_TITLE_BIG, charSequence);
            }
            String b = mo40219b();
            if (b != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", b);
            }
        }

        /* renamed from: a */
        public void mo38011a(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
        }

        /* renamed from: b */
        public RemoteViews mo38009b(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        @Nullable
        /* renamed from: b */
        public String mo40219b() {
            return null;
        }

        /* renamed from: c */
        public RemoteViews mo38007c(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        /* renamed from: d */
        public RemoteViews mo38014d(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:65:0x0183  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x018f  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x0197  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x019d  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x01bf  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x0215  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0217  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x0221  */
        @androidx.annotation.NonNull
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public android.widget.RemoteViews m40220a(boolean r13, int r14, boolean r15) {
            /*
                Method dump skipped, instructions count: 551
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompat.Style.m40220a(boolean, int, boolean):android.widget.RemoteViews");
        }

        /* renamed from: a */
        public Bitmap m40228a(int i, int i2) {
            return m40227a(i, i2, 0);
        }

        /* renamed from: a */
        public Bitmap m40222a(@NonNull IconCompat iconCompat, int i) {
            return m40221a(iconCompat, i, 0);
        }

        /* renamed from: a */
        public final Bitmap m40227a(int i, int i2, int i3) {
            return m40221a(IconCompat.m39950a(this.f3114a.f3075a, i), i2, i3);
        }

        /* renamed from: a */
        public final Bitmap m40221a(@NonNull IconCompat iconCompat, int i, int i2) {
            Drawable c = iconCompat.m39940c(this.f3114a.f3075a);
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
        public final Bitmap m40226a(int i, int i2, int i3, int i4) {
            int i5 = C0236R.C0238drawable.notification_icon_background;
            if (i4 == 0) {
                i4 = 0;
            }
            Bitmap a = m40227a(i5, i4, i2);
            Canvas canvas = new Canvas(a);
            Drawable mutate = this.f3114a.f3075a.getResources().getDrawable(i).mutate();
            mutate.setFilterBitmap(true);
            int i6 = (i2 - i3) / 2;
            int i7 = i3 + i6;
            mutate.setBounds(i6, i6, i7, i7);
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
            mutate.draw(canvas);
            return a;
        }

        /* renamed from: a */
        public void m40223a(RemoteViews remoteViews, RemoteViews remoteViews2) {
            m40224a(remoteViews);
            remoteViews.removeAllViews(C0236R.C0239id.notification_main_column);
            remoteViews.addView(C0236R.C0239id.notification_main_column, remoteViews2.clone());
            remoteViews.setViewVisibility(C0236R.C0239id.notification_main_column, 0);
            if (Build.VERSION.SDK_INT >= 21) {
                remoteViews.setViewPadding(C0236R.C0239id.notification_main_column_container, 0, m40230a(), 0, 0);
            }
        }

        /* renamed from: a */
        public final void m40224a(RemoteViews remoteViews) {
            remoteViews.setViewVisibility(C0236R.C0239id.title, 8);
            remoteViews.setViewVisibility(C0236R.C0239id.text2, 8);
            remoteViews.setViewVisibility(C0236R.C0239id.text, 8);
        }

        /* renamed from: a */
        public final int m40230a() {
            Resources resources = this.f3114a.f3075a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(C0236R.dimen.notification_top_pad);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(C0236R.dimen.notification_top_pad_large_text);
            float a = (m40229a(resources.getConfiguration().fontScale, 1.0f, 1.3f) - 1.0f) / 0.29999995f;
            return Math.round(((1.0f - a) * dimensionPixelSize) + (a * dimensionPixelSize2));
        }
    }

    /* loaded from: classes.dex */
    public static class BigTextStyle extends Style {

        /* renamed from: e */
        public CharSequence f3044e;

        @Override // androidx.core.app.NotificationCompat.Style
        /* renamed from: a */
        public void mo38011a(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.BigTextStyle bigText = new Notification.BigTextStyle(notificationBuilderWithBuilderAccessor.mo40218a()).setBigContentTitle(this.f3115b).bigText(this.f3044e);
                if (this.f3117d) {
                    bigText.setSummaryText(this.f3116c);
                }
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        @NonNull
        /* renamed from: b */
        public String mo40219b() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* renamed from: a */
        public void mo40225a(@NonNull Bundle bundle) {
            super.mo40225a(bundle);
            if (Build.VERSION.SDK_INT < 21) {
                bundle.putCharSequence(com.lody.virtual.server.notification.NotificationCompat.EXTRA_BIG_TEXT, this.f3044e);
            }
        }
    }
}
