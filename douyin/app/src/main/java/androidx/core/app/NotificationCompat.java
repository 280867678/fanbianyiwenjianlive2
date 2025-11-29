package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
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
import androidx.core.R;
import androidx.core.app.q;
import androidx.core.graphics.drawable.IconCompat;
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
    public static final String A = "android.infoText";
    public static final String A0 = "silent";
    public static final String B = "android.summaryText";
    public static final String C = "android.bigText";
    public static final String D = "android.icon";
    public static final String E = "android.largeIcon";
    public static final String F = "android.largeIcon.big";
    public static final String G = "android.progress";
    public static final String H = "android.progressMax";
    public static final String I = "android.progressIndeterminate";
    public static final String J = "android.showChronometer";
    public static final String K = "android.chronometerCountDown";
    public static final String L = "android.showWhen";
    public static final String M = "android.picture";
    public static final String N = "android.textLines";
    public static final String O = "android.template";
    public static final String P = "android.people";
    public static final String Q = "android.backgroundImageUri";
    public static final String R = "android.mediaSession";
    public static final String S = "android.compactActions";
    public static final String T = "android.selfDisplayName";
    public static final String U = "android.messagingStyleUser";
    public static final String V = "android.conversationTitle";
    public static final String W = "android.messages";
    public static final String X = "android.isGroupConversation";
    public static final String Y = "android.hiddenConversationTitle";
    public static final String Z = "android.audioContents";

    /* renamed from: a  reason: collision with root package name */
    public static final int f670a = -1;
    @ColorInt
    public static final int a0 = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f671b = 1;
    public static final int b0 = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f672c = 2;
    public static final int c0 = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f673d = 4;
    public static final int d0 = -1;
    public static final int e = -1;
    public static final String e0 = "call";
    public static final int f = 1;
    public static final String f0 = "navigation";
    public static final int g = 2;
    public static final String g0 = "msg";
    public static final int h = 4;
    public static final String h0 = "email";
    public static final int i = 8;
    public static final String i0 = "event";
    public static final int j = 16;
    public static final String j0 = "promo";
    public static final int k = 32;
    public static final String k0 = "alarm";
    public static final int l = 64;
    public static final String l0 = "progress";
    @Deprecated
    public static final int m = 128;
    public static final String m0 = "social";
    public static final int n = 256;
    public static final String n0 = "err";
    public static final int o = 512;
    public static final String o0 = "transport";
    public static final int p = 4096;
    public static final String p0 = "sys";
    public static final int q = 0;
    public static final String q0 = "service";
    public static final int r = -1;
    public static final String r0 = "reminder";
    public static final int s = -2;
    public static final String s0 = "recommendation";
    public static final int t = 1;
    public static final String t0 = "status";
    public static final int u = 2;
    public static final int u0 = 0;
    public static final String v = "android.title";
    public static final int v0 = 1;
    public static final String w = "android.title.big";
    public static final int w0 = 2;
    public static final String x = "android.text";
    public static final int x0 = 0;
    public static final String y = "android.subText";
    public static final int y0 = 1;
    public static final String z = "android.remoteInputHistory";
    public static final int z0 = 2;

    /* loaded from: classes.dex */
    public static class Action {
        public static final int l = 0;
        public static final int m = 1;
        public static final int n = 2;
        public static final int o = 3;
        public static final int p = 4;
        public static final int q = 5;
        public static final int r = 6;
        public static final int s = 7;
        public static final int t = 8;
        public static final int u = 9;
        public static final int v = 10;
        static final String w = "android.support.action.showsUserInterface";
        static final String x = "android.support.action.semanticAction";

        /* renamed from: a  reason: collision with root package name */
        final Bundle f674a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private IconCompat f675b;

        /* renamed from: c  reason: collision with root package name */
        private final RemoteInput[] f676c;

        /* renamed from: d  reason: collision with root package name */
        private final RemoteInput[] f677d;
        private boolean e;
        boolean f;
        private final int g;
        private final boolean h;
        @Deprecated
        public int i;
        public CharSequence j;
        public PendingIntent k;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface SemanticAction {
        }

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private final IconCompat f678a;

            /* renamed from: b  reason: collision with root package name */
            private final CharSequence f679b;

            /* renamed from: c  reason: collision with root package name */
            private final PendingIntent f680c;

            /* renamed from: d  reason: collision with root package name */
            private boolean f681d;
            private final Bundle e;
            private ArrayList<RemoteInput> f;
            private int g;
            private boolean h;
            private boolean i;

            public a(@Nullable IconCompat iconCompat, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false);
            }

            public a a(Bundle bundle) {
                if (bundle != null) {
                    this.e.putAll(bundle);
                }
                return this;
            }

            public Bundle b() {
                return this.e;
            }

            public a c(boolean z) {
                this.h = z;
                return this;
            }

            public a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
                this(i != 0 ? IconCompat.a((Resources) null, "", i) : null, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false);
            }

            private void c() {
                if (this.i && this.f680c == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            public a a(RemoteInput remoteInput) {
                if (this.f == null) {
                    this.f = new ArrayList<>();
                }
                this.f.add(remoteInput);
                return this;
            }

            @NonNull
            public a b(boolean z) {
                this.i = z;
                return this;
            }

            public a(Action action) {
                this(action.f(), action.j, action.k, new Bundle(action.f674a), action.g(), action.b(), action.h(), action.f, action.k());
            }

            public a a(boolean z) {
                this.f681d = z;
                return this;
            }

            public a a(int i) {
                this.g = i;
                return this;
            }

            public a a(b bVar) {
                bVar.a(this);
                return this;
            }

            private a(@Nullable IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, boolean z, int i, boolean z2, boolean z3) {
                this.f681d = true;
                this.h = true;
                this.f678a = iconCompat;
                this.f679b = e.f(charSequence);
                this.f680c = pendingIntent;
                this.e = bundle;
                this.f = remoteInputArr == null ? null : new ArrayList<>(Arrays.asList(remoteInputArr));
                this.f681d = z;
                this.g = i;
                this.h = z2;
                this.i = z3;
            }

            public Action a() {
                c();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<RemoteInput> arrayList3 = this.f;
                if (arrayList3 != null) {
                    Iterator<RemoteInput> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        RemoteInput next = it.next();
                        if (next.h()) {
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
                return new Action(this.f678a, this.f679b, this.f680c, this.e, remoteInputArr, remoteInputArr2, this.f681d, this.g, this.h, this.i);
            }
        }

        /* loaded from: classes.dex */
        public interface b {
            a a(a aVar);
        }

        /* loaded from: classes.dex */
        public static final class c implements b {
            private static final String e = "android.wearable.EXTENSIONS";
            private static final String f = "flags";
            private static final String g = "inProgressLabel";
            private static final String h = "confirmLabel";
            private static final String i = "cancelLabel";
            private static final int j = 1;
            private static final int k = 2;
            private static final int l = 4;
            private static final int m = 1;

            /* renamed from: a  reason: collision with root package name */
            private int f682a;

            /* renamed from: b  reason: collision with root package name */
            private CharSequence f683b;

            /* renamed from: c  reason: collision with root package name */
            private CharSequence f684c;

            /* renamed from: d  reason: collision with root package name */
            private CharSequence f685d;

            public c() {
                this.f682a = 1;
            }

            @Override // androidx.core.app.NotificationCompat.Action.b
            public a a(a aVar) {
                Bundle bundle = new Bundle();
                int i2 = this.f682a;
                if (i2 != 1) {
                    bundle.putInt(f, i2);
                }
                CharSequence charSequence = this.f683b;
                if (charSequence != null) {
                    bundle.putCharSequence(g, charSequence);
                }
                CharSequence charSequence2 = this.f684c;
                if (charSequence2 != null) {
                    bundle.putCharSequence(h, charSequence2);
                }
                CharSequence charSequence3 = this.f685d;
                if (charSequence3 != null) {
                    bundle.putCharSequence(i, charSequence3);
                }
                aVar.b().putBundle(e, bundle);
                return aVar;
            }

            @Deprecated
            public c b(CharSequence charSequence) {
                this.f684c = charSequence;
                return this;
            }

            @Deprecated
            public c c(CharSequence charSequence) {
                this.f683b = charSequence;
                return this;
            }

            public boolean d() {
                return (this.f682a & 2) != 0;
            }

            @Deprecated
            public CharSequence e() {
                return this.f683b;
            }

            public boolean f() {
                return (this.f682a & 1) != 0;
            }

            @Deprecated
            public CharSequence b() {
                return this.f684c;
            }

            public c c(boolean z) {
                a(2, z);
                return this;
            }

            public c clone() {
                c cVar = new c();
                cVar.f682a = this.f682a;
                cVar.f683b = this.f683b;
                cVar.f684c = this.f684c;
                cVar.f685d = this.f685d;
                return cVar;
            }

            public c(Action action) {
                this.f682a = 1;
                Bundle bundle = action.d().getBundle(e);
                if (bundle != null) {
                    this.f682a = bundle.getInt(f, 1);
                    this.f683b = bundle.getCharSequence(g);
                    this.f684c = bundle.getCharSequence(h);
                    this.f685d = bundle.getCharSequence(i);
                }
            }

            public c b(boolean z) {
                a(4, z);
                return this;
            }

            public boolean c() {
                return (this.f682a & 4) != 0;
            }

            public c a(boolean z) {
                a(1, z);
                return this;
            }

            private void a(int i2, boolean z) {
                if (z) {
                    this.f682a = i2 | this.f682a;
                    return;
                }
                this.f682a = (~i2) & this.f682a;
            }

            @Deprecated
            public c a(CharSequence charSequence) {
                this.f685d = charSequence;
                return this;
            }

            @Deprecated
            public CharSequence a() {
                return this.f685d;
            }
        }

        public Action(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i != 0 ? IconCompat.a((Resources) null, "", i) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.k;
        }

        public boolean b() {
            return this.e;
        }

        public RemoteInput[] c() {
            return this.f677d;
        }

        public Bundle d() {
            return this.f674a;
        }

        @Deprecated
        public int e() {
            return this.i;
        }

        @Nullable
        public IconCompat f() {
            int i;
            if (this.f675b == null && (i = this.i) != 0) {
                this.f675b = IconCompat.a((Resources) null, "", i);
            }
            return this.f675b;
        }

        public RemoteInput[] g() {
            return this.f676c;
        }

        public int h() {
            return this.g;
        }

        public boolean i() {
            return this.f;
        }

        public CharSequence j() {
            return this.j;
        }

        public boolean k() {
            return this.h;
        }

        public Action(@Nullable IconCompat iconCompat, @Nullable CharSequence charSequence, @Nullable PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), (RemoteInput[]) null, (RemoteInput[]) null, true, 0, true, false);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Action(int i, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, RemoteInput[] remoteInputArr2, boolean z, int i2, boolean z2, boolean z3) {
            this(i != 0 ? IconCompat.a((Resources) null, "", i) : null, charSequence, pendingIntent, bundle, remoteInputArr, remoteInputArr2, z, i2, z2, z3);
        }

        Action(@Nullable IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, RemoteInput[] remoteInputArr2, boolean z, int i, boolean z2, boolean z3) {
            this.f = true;
            this.f675b = iconCompat;
            if (iconCompat != null && iconCompat.l() == 2) {
                this.i = iconCompat.j();
            }
            this.j = e.f(charSequence);
            this.k = pendingIntent;
            this.f674a = bundle == null ? new Bundle() : bundle;
            this.f676c = remoteInputArr;
            this.f677d = remoteInputArr2;
            this.e = z;
            this.g = i;
            this.f = z2;
            this.h = z3;
        }
    }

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

    /* loaded from: classes.dex */
    public static class b extends k {
        private Bitmap e;
        private Bitmap f;
        private boolean g;

        public b() {
        }

        public b a(CharSequence charSequence) {
            this.f715b = e.f(charSequence);
            return this;
        }

        public b b(CharSequence charSequence) {
            this.f716c = e.f(charSequence);
            this.f717d = true;
            return this;
        }

        public b(e eVar) {
            a(eVar);
        }

        public b a(Bitmap bitmap) {
            this.f = bitmap;
            this.g = true;
            return this;
        }

        public b b(Bitmap bitmap) {
            this.e = bitmap;
            return this;
        }

        @Override // androidx.core.app.NotificationCompat.k
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void a(androidx.core.app.l lVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.BigPictureStyle bigPicture = new Notification.BigPictureStyle(lVar.a()).setBigContentTitle(this.f715b).bigPicture(this.e);
                if (this.g) {
                    bigPicture.bigLargeIcon(this.f);
                }
                if (this.f717d) {
                    bigPicture.setSummaryText(this.f716c);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class c extends k {
        private CharSequence e;

        public c() {
        }

        public c a(CharSequence charSequence) {
            this.e = e.f(charSequence);
            return this;
        }

        public c b(CharSequence charSequence) {
            this.f715b = e.f(charSequence);
            return this;
        }

        public c c(CharSequence charSequence) {
            this.f716c = e.f(charSequence);
            this.f717d = true;
            return this;
        }

        public c(e eVar) {
            a(eVar);
        }

        @Override // androidx.core.app.NotificationCompat.k
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void a(androidx.core.app.l lVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.BigTextStyle bigText = new Notification.BigTextStyle(lVar.a()).setBigContentTitle(this.f715b).bigText(this.e);
                if (this.f717d) {
                    bigText.setSummaryText(this.f716c);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class d {
        private static final int g = 1;
        private static final int h = 2;

        /* renamed from: a  reason: collision with root package name */
        private PendingIntent f686a;

        /* renamed from: b  reason: collision with root package name */
        private PendingIntent f687b;

        /* renamed from: c  reason: collision with root package name */
        private IconCompat f688c;

        /* renamed from: d  reason: collision with root package name */
        private int f689d;
        @DimenRes
        private int e;
        private int f;

        public boolean a() {
            return (this.f & 1) != 0;
        }

        @Nullable
        public PendingIntent b() {
            return this.f687b;
        }

        @Dimension(unit = 0)
        public int c() {
            return this.f689d;
        }

        @DimenRes
        public int d() {
            return this.e;
        }

        @NonNull
        public IconCompat e() {
            return this.f688c;
        }

        @NonNull
        public PendingIntent f() {
            return this.f686a;
        }

        public boolean g() {
            return (this.f & 2) != 0;
        }

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private PendingIntent f690a;

            /* renamed from: b  reason: collision with root package name */
            private IconCompat f691b;

            /* renamed from: c  reason: collision with root package name */
            private int f692c;
            @DimenRes

            /* renamed from: d  reason: collision with root package name */
            private int f693d;
            private int e;
            private PendingIntent f;

            @NonNull
            public a a(@NonNull IconCompat iconCompat) {
                if (iconCompat == null) {
                    throw new IllegalArgumentException("Bubbles require non-null icon");
                } else if (iconCompat.l() != 1) {
                    this.f691b = iconCompat;
                    return this;
                } else {
                    throw new IllegalArgumentException("When using bitmap based icons, Bubbles require TYPE_ADAPTIVE_BITMAP, please use IconCompat#createWithAdaptiveBitmap instead");
                }
            }

            @NonNull
            public a b(@NonNull PendingIntent pendingIntent) {
                if (pendingIntent != null) {
                    this.f690a = pendingIntent;
                    return this;
                }
                throw new IllegalArgumentException("Bubble requires non-null pending intent");
            }

            @NonNull
            public a b(@DimenRes int i) {
                this.f693d = i;
                this.f692c = 0;
                return this;
            }

            @NonNull
            public a a(@Dimension(unit = 0) int i) {
                this.f692c = Math.max(i, 0);
                this.f693d = 0;
                return this;
            }

            @NonNull
            public a b(boolean z) {
                a(2, z);
                return this;
            }

            @NonNull
            public a a(boolean z) {
                a(1, z);
                return this;
            }

            @NonNull
            public a a(@Nullable PendingIntent pendingIntent) {
                this.f = pendingIntent;
                return this;
            }

            @NonNull
            @SuppressLint({"SyntheticAccessor"})
            public d a() {
                PendingIntent pendingIntent = this.f690a;
                if (pendingIntent != null) {
                    IconCompat iconCompat = this.f691b;
                    if (iconCompat != null) {
                        return new d(pendingIntent, this.f, iconCompat, this.f692c, this.f693d, this.e);
                    }
                    throw new IllegalStateException("Must supply an icon for the bubble");
                }
                throw new IllegalStateException("Must supply pending intent to bubble");
            }

            private a a(int i, boolean z) {
                if (z) {
                    this.e = i | this.e;
                } else {
                    this.e = (~i) & this.e;
                }
                return this;
            }
        }

        private d(PendingIntent pendingIntent, PendingIntent pendingIntent2, IconCompat iconCompat, int i, @DimenRes int i2, int i3) {
            this.f686a = pendingIntent;
            this.f688c = iconCompat;
            this.f689d = i;
            this.e = i2;
            this.f687b = pendingIntent2;
            this.f = i3;
        }

        @Nullable
        @RequiresApi(29)
        public static Notification.BubbleMetadata a(@Nullable d dVar) {
            if (dVar == null) {
                return null;
            }
            Notification.BubbleMetadata.Builder suppressNotification = new Notification.BubbleMetadata.Builder().setAutoExpandBubble(dVar.a()).setDeleteIntent(dVar.b()).setIcon(dVar.e().n()).setIntent(dVar.f()).setSuppressNotification(dVar.g());
            if (dVar.c() != 0) {
                suppressNotification.setDesiredHeight(dVar.c());
            }
            if (dVar.d() != 0) {
                suppressNotification.setDesiredHeightResId(dVar.d());
            }
            return suppressNotification.build();
        }

        @Nullable
        @RequiresApi(29)
        public static d a(@Nullable Notification.BubbleMetadata bubbleMetadata) {
            if (bubbleMetadata == null) {
                return null;
            }
            a b2 = new a().a(bubbleMetadata.getAutoExpandBubble()).a(bubbleMetadata.getDeleteIntent()).a(IconCompat.a(bubbleMetadata.getIcon())).b(bubbleMetadata.getIntent()).b(bubbleMetadata.isNotificationSuppressed());
            if (bubbleMetadata.getDesiredHeight() != 0) {
                b2.a(bubbleMetadata.getDesiredHeight());
            }
            if (bubbleMetadata.getDesiredHeightResId() != 0) {
                b2.b(bubbleMetadata.getDesiredHeightResId());
            }
            return b2.a();
        }
    }

    /* loaded from: classes.dex */
    public static class e {
        private static final int T = 5120;
        boolean A;
        String B;
        Bundle C;
        int D;
        int E;
        Notification F;
        RemoteViews G;
        RemoteViews H;
        RemoteViews I;
        String J;
        int K;
        String L;
        long M;
        int N;
        boolean O;
        d P;
        Notification Q;
        boolean R;
        @Deprecated
        public ArrayList<String> S;
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: a  reason: collision with root package name */
        public Context f694a;
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: b  reason: collision with root package name */
        public ArrayList<Action> f695b;

        /* renamed from: c  reason: collision with root package name */
        ArrayList<Action> f696c;

        /* renamed from: d  reason: collision with root package name */
        CharSequence f697d;
        CharSequence e;
        PendingIntent f;
        PendingIntent g;
        RemoteViews h;
        Bitmap i;
        CharSequence j;
        int k;
        int l;
        boolean m;
        boolean n;
        boolean o;
        k p;
        CharSequence q;
        CharSequence[] r;
        int s;
        int t;
        boolean u;
        String v;
        boolean w;
        String x;
        boolean y;
        boolean z;

        public e(@NonNull Context context, @NonNull String str) {
            this.f695b = new ArrayList<>();
            this.f696c = new ArrayList<>();
            this.m = true;
            this.y = false;
            this.D = 0;
            this.E = 0;
            this.K = 0;
            this.N = 0;
            this.Q = new Notification();
            this.f694a = context;
            this.J = str;
            this.Q.when = System.currentTimeMillis();
            this.Q.audioStreamType = -1;
            this.l = 0;
            this.S = new ArrayList<>();
            this.O = true;
        }

        public e a(int i, int i2) {
            Notification notification = this.Q;
            notification.icon = i;
            notification.iconLevel = i2;
            return this;
        }

        public e b(long j) {
            this.Q.when = j;
            return this;
        }

        @NonNull
        @RequiresApi(24)
        public e c(boolean z) {
            this.o = z;
            this.C.putBoolean(NotificationCompat.K, z);
            return this;
        }

        public e d(CharSequence charSequence) {
            this.q = f(charSequence);
            return this;
        }

        public e e(int i) {
            this.k = i;
            return this;
        }

        public e f(boolean z) {
            this.y = z;
            return this;
        }

        public e g(int i) {
            this.Q.icon = i;
            return this;
        }

        public e h(boolean z) {
            a(8, z);
            return this;
        }

        public e i(boolean z) {
            this.m = z;
            return this;
        }

        public e j(boolean z) {
            this.n = z;
            return this;
        }

        @NonNull
        public e k() {
            this.R = true;
            return this;
        }

        public e b(CharSequence charSequence) {
            this.e = f(charSequence);
            return this;
        }

        public e d(boolean z) {
            this.z = z;
            this.A = true;
            return this;
        }

        public e e(CharSequence charSequence) {
            this.Q.tickerText = f(charSequence);
            return this;
        }

        public e f(int i) {
            this.l = i;
            return this;
        }

        public e g(boolean z) {
            a(2, z);
            return this;
        }

        public e h(int i) {
            this.E = i;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public int i() {
            return this.l;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public long j() {
            if (this.m) {
                return this.Q.when;
            }
            return 0L;
        }

        public e a(CharSequence[] charSequenceArr) {
            this.r = charSequenceArr;
            return this;
        }

        public e b(PendingIntent pendingIntent) {
            this.Q.deleteIntent = pendingIntent;
            return this;
        }

        public e c(CharSequence charSequence) {
            this.f697d = f(charSequence);
            return this;
        }

        public e e(boolean z) {
            this.w = z;
            return this;
        }

        public e f(String str) {
            this.x = str;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public RemoteViews g() {
            return this.I;
        }

        @Deprecated
        public Notification h() {
            return a();
        }

        private Bitmap b(Bitmap bitmap) {
            if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
                return bitmap;
            }
            Resources resources = this.f694a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
            if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
                return bitmap;
            }
            double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
            return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
        }

        public e a(CharSequence charSequence) {
            this.j = f(charSequence);
            return this;
        }

        public e c(int i) {
            Notification notification = this.Q;
            notification.defaults = i;
            if ((i & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public e d(String str) {
            this.v = str;
            return this;
        }

        public e e(String str) {
            this.L = str;
            return this;
        }

        public Bundle f() {
            if (this.C == null) {
                this.C = new Bundle();
            }
            return this.C;
        }

        public e a(int i, int i2, boolean z) {
            this.s = i;
            this.t = i2;
            this.u = z;
            return this;
        }

        public e d(RemoteViews remoteViews) {
            this.I = remoteViews;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public RemoteViews e() {
            return this.G;
        }

        public e c(RemoteViews remoteViews) {
            this.G = remoteViews;
            return this;
        }

        public e d(int i) {
            this.N = i;
            return this;
        }

        protected static CharSequence f(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > T) ? charSequence.subSequence(0, T) : charSequence;
        }

        public e c(@NonNull String str) {
            this.J = str;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public int d() {
            return this.D;
        }

        public e a(RemoteViews remoteViews) {
            this.Q.contentView = remoteViews;
            return this;
        }

        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public d c() {
            return this.P;
        }

        public e a(PendingIntent pendingIntent) {
            this.f = pendingIntent;
            return this;
        }

        public e a(PendingIntent pendingIntent, boolean z) {
            this.g = pendingIntent;
            a(128, z);
            return this;
        }

        public e a(CharSequence charSequence, RemoteViews remoteViews) {
            this.Q.tickerText = f(charSequence);
            this.h = remoteViews;
            return this;
        }

        public e a(Bitmap bitmap) {
            this.i = b(bitmap);
            return this;
        }

        public e a(Uri uri) {
            Notification notification = this.Q;
            notification.sound = uri;
            notification.audioStreamType = -1;
            if (Build.VERSION.SDK_INT >= 21) {
                notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            }
            return this;
        }

        public e b(boolean z) {
            a(16, z);
            return this;
        }

        @Deprecated
        public e(Context context) {
            this(context, null);
        }

        public e b(String str) {
            this.B = str;
            return this;
        }

        public e b(Bundle bundle) {
            this.C = bundle;
            return this;
        }

        @RequiresApi(21)
        public e b(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            return b(new Action(i, charSequence, pendingIntent));
        }

        @RequiresApi(21)
        public e b(Action action) {
            this.f696c.add(action);
            return this;
        }

        public e a(Uri uri, int i) {
            Notification notification = this.Q;
            notification.sound = uri;
            notification.audioStreamType = i;
            if (Build.VERSION.SDK_INT >= 21) {
                notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setLegacyStreamType(i).build();
            }
            return this;
        }

        public e b(@ColorInt int i) {
            this.D = i;
            return this;
        }

        public e b(RemoteViews remoteViews) {
            this.H = remoteViews;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public RemoteViews b() {
            return this.H;
        }

        public e a(long[] jArr) {
            this.Q.vibrate = jArr;
            return this;
        }

        public e a(@ColorInt int i, int i2, int i3) {
            Notification notification = this.Q;
            notification.ledARGB = i;
            notification.ledOnMS = i2;
            notification.ledOffMS = i3;
            int i4 = (notification.ledOnMS == 0 || notification.ledOffMS == 0) ? 0 : 1;
            Notification notification2 = this.Q;
            notification2.flags = i4 | (notification2.flags & (-2));
            return this;
        }

        private void a(int i, boolean z) {
            if (z) {
                Notification notification = this.Q;
                notification.flags = i | notification.flags;
                return;
            }
            Notification notification2 = this.Q;
            notification2.flags = (~i) & notification2.flags;
        }

        public e a(String str) {
            this.S.add(str);
            return this;
        }

        public e a(Bundle bundle) {
            if (bundle != null) {
                Bundle bundle2 = this.C;
                if (bundle2 == null) {
                    this.C = new Bundle(bundle);
                } else {
                    bundle2.putAll(bundle);
                }
            }
            return this;
        }

        public e a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f695b.add(new Action(i, charSequence, pendingIntent));
            return this;
        }

        public e a(Action action) {
            this.f695b.add(action);
            return this;
        }

        public e a(k kVar) {
            if (this.p != kVar) {
                this.p = kVar;
                k kVar2 = this.p;
                if (kVar2 != null) {
                    kVar2.a(this);
                }
            }
            return this;
        }

        public e a(Notification notification) {
            this.F = notification;
            return this;
        }

        public e a(long j) {
            this.M = j;
            return this;
        }

        public e a(int i) {
            this.K = i;
            return this;
        }

        @NonNull
        public e a(@Nullable d dVar) {
            this.P = dVar;
            return this;
        }

        public e a(h hVar) {
            hVar.a(this);
            return this;
        }

        @NonNull
        public e a(boolean z) {
            this.O = z;
            return this;
        }

        public Notification a() {
            return new m(this).b();
        }
    }

    /* loaded from: classes.dex */
    public interface h {
        e a(e eVar);
    }

    /* loaded from: classes.dex */
    public static class i extends k {
        private ArrayList<CharSequence> e = new ArrayList<>();

        public i() {
        }

        public i a(CharSequence charSequence) {
            this.e.add(e.f(charSequence));
            return this;
        }

        public i b(CharSequence charSequence) {
            this.f715b = e.f(charSequence);
            return this;
        }

        public i c(CharSequence charSequence) {
            this.f716c = e.f(charSequence);
            this.f717d = true;
            return this;
        }

        @Override // androidx.core.app.NotificationCompat.k
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void a(androidx.core.app.l lVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(lVar.a()).setBigContentTitle(this.f715b);
                if (this.f717d) {
                    bigContentTitle.setSummaryText(this.f716c);
                }
                Iterator<CharSequence> it = this.e.iterator();
                while (it.hasNext()) {
                    bigContentTitle.addLine(it.next());
                }
            }
        }

        public i(e eVar) {
            a(eVar);
        }
    }

    /* loaded from: classes.dex */
    public static class j extends k {
        public static final int i = 25;
        private final List<a> e = new ArrayList();
        private q f;
        @Nullable
        private CharSequence g;
        @Nullable
        private Boolean h;

        private j() {
        }

        @Nullable
        private a g() {
            List<a> list;
            for (int size = this.e.size() - 1; size >= 0; size--) {
                a aVar = this.e.get(size);
                if (!(aVar.d() == null || TextUtils.isEmpty(aVar.d().c()))) {
                    return aVar;
                }
            }
            if (this.e.isEmpty()) {
                return null;
            }
            return this.e.get(list.size() - 1);
        }

        private boolean h() {
            for (int size = this.e.size() - 1; size >= 0; size--) {
                a aVar = this.e.get(size);
                if (aVar.d() != null && aVar.d().c() == null) {
                    return true;
                }
            }
            return false;
        }

        public j a(@Nullable CharSequence charSequence) {
            this.g = charSequence;
            return this;
        }

        @Nullable
        public CharSequence b() {
            return this.g;
        }

        public List<a> c() {
            return this.e;
        }

        public q d() {
            return this.f;
        }

        @Deprecated
        public CharSequence e() {
            return this.f.c();
        }

        public boolean f() {
            e eVar = this.f714a;
            if (eVar != null && eVar.f694a.getApplicationInfo().targetSdkVersion < 28 && this.h == null) {
                return this.g != null;
            }
            Boolean bool = this.h;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        /* loaded from: classes.dex */
        public static final class a {
            static final String g = "text";
            static final String h = "time";
            static final String i = "sender";
            static final String j = "type";
            static final String k = "uri";
            static final String l = "extras";
            static final String m = "person";
            static final String n = "sender_person";

            /* renamed from: a  reason: collision with root package name */
            private final CharSequence f710a;

            /* renamed from: b  reason: collision with root package name */
            private final long f711b;
            @Nullable

            /* renamed from: c  reason: collision with root package name */
            private final q f712c;

            /* renamed from: d  reason: collision with root package name */
            private Bundle f713d;
            @Nullable
            private String e;
            @Nullable
            private Uri f;

            public a(CharSequence charSequence, long j2, @Nullable q qVar) {
                this.f713d = new Bundle();
                this.f710a = charSequence;
                this.f711b = j2;
                this.f712c = qVar;
            }

            private Bundle h() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.f710a;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong(h, this.f711b);
                q qVar = this.f712c;
                if (qVar != null) {
                    bundle.putCharSequence(i, qVar.c());
                    if (Build.VERSION.SDK_INT >= 28) {
                        bundle.putParcelable(n, this.f712c.g());
                    } else {
                        bundle.putBundle(m, this.f712c.i());
                    }
                }
                String str = this.e;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.f;
                if (uri != null) {
                    bundle.putParcelable(k, uri);
                }
                Bundle bundle2 = this.f713d;
                if (bundle2 != null) {
                    bundle.putBundle(l, bundle2);
                }
                return bundle;
            }

            public a a(String str, Uri uri) {
                this.e = str;
                this.f = uri;
                return this;
            }

            @Nullable
            public Uri b() {
                return this.f;
            }

            @NonNull
            public Bundle c() {
                return this.f713d;
            }

            @Nullable
            public q d() {
                return this.f712c;
            }

            @Nullable
            @Deprecated
            public CharSequence e() {
                q qVar = this.f712c;
                if (qVar == null) {
                    return null;
                }
                return qVar.c();
            }

            @NonNull
            public CharSequence f() {
                return this.f710a;
            }

            public long g() {
                return this.f711b;
            }

            @Nullable
            public String a() {
                return this.e;
            }

            @NonNull
            static Bundle[] a(List<a> list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    bundleArr[i2] = list.get(i2).h();
                }
                return bundleArr;
            }

            @Deprecated
            public a(CharSequence charSequence, long j2, CharSequence charSequence2) {
                this(charSequence, j2, new q.a().a(charSequence2).a());
            }

            @NonNull
            static List<a> a(Parcelable[] parcelableArr) {
                a a2;
                ArrayList arrayList = new ArrayList(parcelableArr.length);
                for (int i2 = 0; i2 < parcelableArr.length; i2++) {
                    if ((parcelableArr[i2] instanceof Bundle) && (a2 = a((Bundle) parcelableArr[i2])) != null) {
                        arrayList.add(a2);
                    }
                }
                return arrayList;
            }

            @Nullable
            static a a(Bundle bundle) {
                q qVar;
                try {
                    if (bundle.containsKey("text") && bundle.containsKey(h)) {
                        if (bundle.containsKey(m)) {
                            qVar = q.a(bundle.getBundle(m));
                        } else if (!bundle.containsKey(n) || Build.VERSION.SDK_INT < 28) {
                            qVar = bundle.containsKey(i) ? new q.a().a(bundle.getCharSequence(i)).a() : null;
                        } else {
                            qVar = q.a((Person) bundle.getParcelable(n));
                        }
                        a aVar = new a(bundle.getCharSequence("text"), bundle.getLong(h), qVar);
                        if (bundle.containsKey("type") && bundle.containsKey(k)) {
                            aVar.a(bundle.getString("type"), (Uri) bundle.getParcelable(k));
                        }
                        if (bundle.containsKey(l)) {
                            aVar.c().putAll(bundle.getBundle(l));
                        }
                        return aVar;
                    }
                } catch (ClassCastException unused) {
                }
                return null;
            }
        }

        private CharSequence b(a aVar) {
            androidx.core.h.a c2 = androidx.core.h.a.c();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            boolean z = Build.VERSION.SDK_INT >= 21;
            int i2 = z ? ViewCompat.t : -1;
            CharSequence charSequence = "";
            CharSequence c3 = aVar.d() == null ? charSequence : aVar.d().c();
            if (TextUtils.isEmpty(c3)) {
                c3 = this.f.c();
                if (z && this.f714a.d() != 0) {
                    i2 = this.f714a.d();
                }
            }
            CharSequence b2 = c2.b(c3);
            spannableStringBuilder.append(b2);
            spannableStringBuilder.setSpan(a(i2), spannableStringBuilder.length() - b2.length(), spannableStringBuilder.length(), 33);
            if (aVar.f() != null) {
                charSequence = aVar.f();
            }
            spannableStringBuilder.append((CharSequence) "  ").append(c2.b(charSequence));
            return spannableStringBuilder;
        }

        @Deprecated
        public j a(CharSequence charSequence, long j, CharSequence charSequence2) {
            this.e.add(new a(charSequence, j, new q.a().a(charSequence2).a()));
            if (this.e.size() > 25) {
                this.e.remove(0);
            }
            return this;
        }

        @Deprecated
        public j(@NonNull CharSequence charSequence) {
            this.f = new q.a().a(charSequence).a();
        }

        public j(@NonNull q qVar) {
            if (!TextUtils.isEmpty(qVar.c())) {
                this.f = qVar;
                return;
            }
            throw new IllegalArgumentException("User's name must not be empty.");
        }

        public j a(CharSequence charSequence, long j, q qVar) {
            a(new a(charSequence, j, qVar));
            return this;
        }

        public j a(a aVar) {
            this.e.add(aVar);
            if (this.e.size() > 25) {
                this.e.remove(0);
            }
            return this;
        }

        public j a(boolean z) {
            this.h = Boolean.valueOf(z);
            return this;
        }

        @Nullable
        public static j a(Notification notification) {
            Bundle h = NotificationCompat.h(notification);
            if (h != null && !h.containsKey(NotificationCompat.T) && !h.containsKey(NotificationCompat.U)) {
                return null;
            }
            try {
                j jVar = new j();
                jVar.b(h);
                return jVar;
            } catch (ClassCastException unused) {
                return null;
            }
        }

        @Override // androidx.core.app.NotificationCompat.k
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void a(androidx.core.app.l lVar) {
            CharSequence charSequence;
            Notification.MessagingStyle messagingStyle;
            Notification.MessagingStyle.Message message;
            a(f());
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 24) {
                if (i2 >= 28) {
                    messagingStyle = new Notification.MessagingStyle(this.f.g());
                } else {
                    messagingStyle = new Notification.MessagingStyle(this.f.c());
                }
                if (this.h.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                    messagingStyle.setConversationTitle(this.g);
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    messagingStyle.setGroupConversation(this.h.booleanValue());
                }
                for (a aVar : this.e) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        q d2 = aVar.d();
                        message = new Notification.MessagingStyle.Message(aVar.f(), aVar.g(), d2 == null ? null : d2.g());
                    } else {
                        message = new Notification.MessagingStyle.Message(aVar.f(), aVar.g(), aVar.d() != null ? aVar.d().c() : null);
                    }
                    if (aVar.a() != null) {
                        message.setData(aVar.a(), aVar.b());
                    }
                    messagingStyle.addMessage(message);
                }
                messagingStyle.setBuilder(lVar.a());
                return;
            }
            a g = g();
            if (this.g != null && this.h.booleanValue()) {
                lVar.a().setContentTitle(this.g);
            } else if (g != null) {
                lVar.a().setContentTitle("");
                if (g.d() != null) {
                    lVar.a().setContentTitle(g.d().c());
                }
            }
            if (g != null) {
                Notification.Builder a2 = lVar.a();
                if (this.g != null) {
                    charSequence = b(g);
                } else {
                    charSequence = g.f();
                }
                a2.setContentText(charSequence);
            }
            if (Build.VERSION.SDK_INT >= 16) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                boolean z = this.g != null || h();
                for (int size = this.e.size() - 1; size >= 0; size--) {
                    a aVar2 = this.e.get(size);
                    CharSequence b2 = z ? b(aVar2) : aVar2.f();
                    if (size != this.e.size() - 1) {
                        spannableStringBuilder.insert(0, (CharSequence) "\n");
                    }
                    spannableStringBuilder.insert(0, b2);
                }
                new Notification.BigTextStyle(lVar.a()).setBigContentTitle(null).bigText(spannableStringBuilder);
            }
        }

        @Override // androidx.core.app.NotificationCompat.k
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        protected void b(Bundle bundle) {
            this.e.clear();
            if (bundle.containsKey(NotificationCompat.U)) {
                this.f = q.a(bundle.getBundle(NotificationCompat.U));
            } else {
                this.f = new q.a().a((CharSequence) bundle.getString(NotificationCompat.T)).a();
            }
            this.g = bundle.getCharSequence(NotificationCompat.V);
            if (this.g == null) {
                this.g = bundle.getCharSequence(NotificationCompat.Y);
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray(NotificationCompat.W);
            if (parcelableArray != null) {
                this.e.addAll(a.a(parcelableArray));
            }
            if (bundle.containsKey(NotificationCompat.X)) {
                this.h = Boolean.valueOf(bundle.getBoolean(NotificationCompat.X));
            }
        }

        @NonNull
        private TextAppearanceSpan a(int i2) {
            return new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i2), null);
        }

        @Override // androidx.core.app.NotificationCompat.k
        public void a(Bundle bundle) {
            super.a(bundle);
            bundle.putCharSequence(NotificationCompat.T, this.f.c());
            bundle.putBundle(NotificationCompat.U, this.f.i());
            bundle.putCharSequence(NotificationCompat.Y, this.g);
            if (this.g != null && this.h.booleanValue()) {
                bundle.putCharSequence(NotificationCompat.V, this.g);
            }
            if (!this.e.isEmpty()) {
                bundle.putParcelableArray(NotificationCompat.W, a.a(this.e));
            }
            Boolean bool = this.h;
            if (bool != null) {
                bundle.putBoolean(NotificationCompat.X, bool.booleanValue());
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class l implements h {
        private static final String A = "displayIntent";
        private static final String B = "pages";
        private static final String C = "background";
        private static final String D = "contentIcon";
        private static final String E = "contentIconGravity";
        private static final String F = "contentActionIndex";
        private static final String G = "customSizePreset";
        private static final String H = "customContentHeight";
        private static final String I = "gravity";
        private static final String J = "hintScreenTimeout";
        private static final String K = "dismissalId";
        private static final String L = "bridgeTag";
        private static final int M = 1;
        private static final int N = 2;
        private static final int O = 4;
        private static final int P = 8;
        private static final int Q = 16;
        private static final int R = 32;
        private static final int S = 64;
        private static final int T = 1;
        private static final int U = 8388613;
        private static final int V = 80;
        public static final int o = -1;
        @Deprecated
        public static final int p = 0;
        @Deprecated
        public static final int q = 1;
        @Deprecated
        public static final int r = 2;
        @Deprecated
        public static final int s = 3;
        @Deprecated
        public static final int t = 4;
        @Deprecated
        public static final int u = 5;
        @Deprecated
        public static final int v = 0;
        @Deprecated
        public static final int w = -1;
        private static final String x = "android.wearable.EXTENSIONS";
        private static final String y = "actions";
        private static final String z = "flags";

        /* renamed from: a  reason: collision with root package name */
        private ArrayList<Action> f718a;

        /* renamed from: b  reason: collision with root package name */
        private int f719b;

        /* renamed from: c  reason: collision with root package name */
        private PendingIntent f720c;

        /* renamed from: d  reason: collision with root package name */
        private ArrayList<Notification> f721d;
        private Bitmap e;
        private int f;
        private int g;
        private int h;
        private int i;
        private int j;
        private int k;
        private int l;
        private String m;
        private String n;

        public l() {
            this.f718a = new ArrayList<>();
            this.f719b = 1;
            this.f721d = new ArrayList<>();
            this.g = 8388613;
            this.h = -1;
            this.i = 0;
            this.k = 80;
        }

        @RequiresApi(20)
        private static Notification.Action b(Action action) {
            Notification.Action.Builder builder;
            Bundle bundle;
            if (Build.VERSION.SDK_INT >= 23) {
                IconCompat f = action.f();
                builder = new Notification.Action.Builder(f == null ? null : f.n(), action.j(), action.a());
            } else {
                IconCompat f2 = action.f();
                builder = new Notification.Action.Builder((f2 == null || f2.l() != 2) ? 0 : f2.j(), action.j(), action.a());
            }
            if (action.d() != null) {
                bundle = new Bundle(action.d());
            } else {
                bundle = new Bundle();
            }
            bundle.putBoolean("android.support.allowGeneratedReplies", action.b());
            if (Build.VERSION.SDK_INT >= 24) {
                builder.setAllowGeneratedReplies(action.b());
            }
            builder.addExtras(bundle);
            RemoteInput[] g = action.g();
            if (g != null) {
                for (RemoteInput remoteInput : RemoteInput.a(g)) {
                    builder.addRemoteInput(remoteInput);
                }
            }
            return builder.build();
        }

        @Override // androidx.core.app.NotificationCompat.h
        public e a(e eVar) {
            Bundle bundle = new Bundle();
            if (!this.f718a.isEmpty()) {
                if (Build.VERSION.SDK_INT >= 16) {
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.f718a.size());
                    Iterator<Action> it = this.f718a.iterator();
                    while (it.hasNext()) {
                        Action next = it.next();
                        int i = Build.VERSION.SDK_INT;
                        if (i >= 20) {
                            arrayList.add(b(next));
                        } else if (i >= 16) {
                            arrayList.add(o.a(next));
                        }
                    }
                    bundle.putParcelableArrayList(y, arrayList);
                } else {
                    bundle.putParcelableArrayList(y, null);
                }
            }
            int i2 = this.f719b;
            if (i2 != 1) {
                bundle.putInt(z, i2);
            }
            PendingIntent pendingIntent = this.f720c;
            if (pendingIntent != null) {
                bundle.putParcelable(A, pendingIntent);
            }
            if (!this.f721d.isEmpty()) {
                ArrayList<Notification> arrayList2 = this.f721d;
                bundle.putParcelableArray(B, (Parcelable[]) arrayList2.toArray(new Notification[arrayList2.size()]));
            }
            Bitmap bitmap = this.e;
            if (bitmap != null) {
                bundle.putParcelable(C, bitmap);
            }
            int i3 = this.f;
            if (i3 != 0) {
                bundle.putInt(D, i3);
            }
            int i4 = this.g;
            if (i4 != 8388613) {
                bundle.putInt(E, i4);
            }
            int i5 = this.h;
            if (i5 != -1) {
                bundle.putInt(F, i5);
            }
            int i6 = this.i;
            if (i6 != 0) {
                bundle.putInt(G, i6);
            }
            int i7 = this.j;
            if (i7 != 0) {
                bundle.putInt(H, i7);
            }
            int i8 = this.k;
            if (i8 != 80) {
                bundle.putInt(I, i8);
            }
            int i9 = this.l;
            if (i9 != 0) {
                bundle.putInt(J, i9);
            }
            String str = this.m;
            if (str != null) {
                bundle.putString(K, str);
            }
            String str2 = this.n;
            if (str2 != null) {
                bundle.putString(L, str2);
            }
            eVar.f().putBundle(x, bundle);
            return eVar;
        }

        public List<Action> c() {
            return this.f718a;
        }

        @Deprecated
        public Bitmap d() {
            return this.e;
        }

        @Deprecated
        public l e(int i) {
            this.i = i;
            return this;
        }

        public int f() {
            return this.h;
        }

        @Deprecated
        public int g() {
            return this.f;
        }

        @Deprecated
        public int h() {
            return this.g;
        }

        public boolean i() {
            return (this.f719b & 1) != 0;
        }

        @Deprecated
        public int j() {
            return this.j;
        }

        @Deprecated
        public int k() {
            return this.i;
        }

        public String l() {
            return this.m;
        }

        @Deprecated
        public PendingIntent m() {
            return this.f720c;
        }

        @Deprecated
        public int n() {
            return this.k;
        }

        @Deprecated
        public boolean o() {
            return (this.f719b & 32) != 0;
        }

        @Deprecated
        public boolean p() {
            return (this.f719b & 16) != 0;
        }

        public boolean q() {
            return (this.f719b & 64) != 0;
        }

        @Deprecated
        public boolean r() {
            return (this.f719b & 2) != 0;
        }

        @Deprecated
        public int s() {
            return this.l;
        }

        @Deprecated
        public boolean t() {
            return (this.f719b & 4) != 0;
        }

        @Deprecated
        public List<Notification> u() {
            return this.f721d;
        }

        public boolean v() {
            return (this.f719b & 8) != 0;
        }

        @Deprecated
        public l c(int i) {
            this.g = i;
            return this;
        }

        public l clone() {
            l lVar = new l();
            lVar.f718a = new ArrayList<>(this.f718a);
            lVar.f719b = this.f719b;
            lVar.f720c = this.f720c;
            lVar.f721d = new ArrayList<>(this.f721d);
            lVar.e = this.e;
            lVar.f = this.f;
            lVar.g = this.g;
            lVar.h = this.h;
            lVar.i = this.i;
            lVar.j = this.j;
            lVar.k = this.k;
            lVar.l = this.l;
            lVar.m = this.m;
            lVar.n = this.n;
            return lVar;
        }

        @Deprecated
        public l d(int i) {
            this.j = i;
            return this;
        }

        @Deprecated
        public l e(boolean z2) {
            a(2, z2);
            return this;
        }

        @Deprecated
        public l f(int i) {
            this.k = i;
            return this;
        }

        public l g(boolean z2) {
            a(8, z2);
            return this;
        }

        @Deprecated
        public l c(boolean z2) {
            a(16, z2);
            return this;
        }

        public l d(boolean z2) {
            a(64, z2);
            return this;
        }

        public String e() {
            return this.n;
        }

        @Deprecated
        public l f(boolean z2) {
            a(4, z2);
            return this;
        }

        @Deprecated
        public l g(int i) {
            this.l = i;
            return this;
        }

        public l(Notification notification) {
            this.f718a = new ArrayList<>();
            this.f719b = 1;
            this.f721d = new ArrayList<>();
            this.g = 8388613;
            this.h = -1;
            this.i = 0;
            this.k = 80;
            Bundle h = NotificationCompat.h(notification);
            Bundle bundle = h != null ? h.getBundle(x) : null;
            if (bundle != null) {
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(y);
                if (Build.VERSION.SDK_INT >= 16 && parcelableArrayList != null) {
                    Action[] actionArr = new Action[parcelableArrayList.size()];
                    for (int i = 0; i < actionArr.length; i++) {
                        int i2 = Build.VERSION.SDK_INT;
                        if (i2 >= 20) {
                            actionArr[i] = NotificationCompat.a((Notification.Action) parcelableArrayList.get(i));
                        } else if (i2 >= 16) {
                            actionArr[i] = o.b((Bundle) parcelableArrayList.get(i));
                        }
                    }
                    Collections.addAll(this.f718a, actionArr);
                }
                this.f719b = bundle.getInt(z, 1);
                this.f720c = (PendingIntent) bundle.getParcelable(A);
                Notification[] a2 = NotificationCompat.a(bundle, B);
                if (a2 != null) {
                    Collections.addAll(this.f721d, a2);
                }
                this.e = (Bitmap) bundle.getParcelable(C);
                this.f = bundle.getInt(D);
                this.g = bundle.getInt(E, 8388613);
                this.h = bundle.getInt(F, -1);
                this.i = bundle.getInt(G, 0);
                this.j = bundle.getInt(H);
                this.k = bundle.getInt(I, 80);
                this.l = bundle.getInt(J);
                this.m = bundle.getString(K);
                this.n = bundle.getString(L);
            }
        }

        @Deprecated
        public l b(List<Notification> list) {
            this.f721d.addAll(list);
            return this;
        }

        @Deprecated
        public l b() {
            this.f721d.clear();
            return this;
        }

        @Deprecated
        public l b(int i) {
            this.f = i;
            return this;
        }

        @Deprecated
        public l b(boolean z2) {
            a(32, z2);
            return this;
        }

        public l b(String str) {
            this.m = str;
            return this;
        }

        public l a(Action action) {
            this.f718a.add(action);
            return this;
        }

        public l a(List<Action> list) {
            this.f718a.addAll(list);
            return this;
        }

        public l a() {
            this.f718a.clear();
            return this;
        }

        @Deprecated
        public l a(PendingIntent pendingIntent) {
            this.f720c = pendingIntent;
            return this;
        }

        @Deprecated
        public l a(Notification notification) {
            this.f721d.add(notification);
            return this;
        }

        @Deprecated
        public l a(Bitmap bitmap) {
            this.e = bitmap;
            return this;
        }

        public l a(int i) {
            this.h = i;
            return this;
        }

        public l a(boolean z2) {
            a(1, z2);
            return this;
        }

        public l a(String str) {
            this.n = str;
            return this;
        }

        private void a(int i, boolean z2) {
            if (z2) {
                this.f719b = i | this.f719b;
                return;
            }
            this.f719b = (~i) & this.f719b;
        }
    }

    static Notification[] a(Bundle bundle, String str) {
        Parcelable[] parcelableArray = bundle.getParcelableArray(str);
        if ((parcelableArray instanceof Notification[]) || parcelableArray == null) {
            return (Notification[]) parcelableArray;
        }
        Notification[] notificationArr = new Notification[parcelableArray.length];
        for (int i2 = 0; i2 < parcelableArray.length; i2++) {
            notificationArr[i2] = (Notification) parcelableArray[i2];
        }
        bundle.putParcelableArray(str, notificationArr);
        return notificationArr;
    }

    public static boolean b(Notification notification) {
        if (Build.VERSION.SDK_INT >= 29) {
            return notification.getAllowSystemGeneratedContextualActions();
        }
        return false;
    }

    public static int c(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getBadgeIconType();
        }
        return 0;
    }

    @Nullable
    public static d d(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 29) {
            return d.a(notification.getBubbleMetadata());
        }
        return null;
    }

    public static String e(Notification notification) {
        if (Build.VERSION.SDK_INT >= 21) {
            return notification.category;
        }
        return null;
    }

    public static String f(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getChannelId();
        }
        return null;
    }

    @RequiresApi(19)
    public static CharSequence g(Notification notification) {
        return notification.extras.getCharSequence(v);
    }

    @Nullable
    public static Bundle h(Notification notification) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 19) {
            return notification.extras;
        }
        if (i2 >= 16) {
            return o.c(notification);
        }
        return null;
    }

    public static String i(Notification notification) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 20) {
            return notification.getGroup();
        }
        if (i2 >= 19) {
            return notification.extras.getString(n.f766b);
        }
        if (i2 >= 16) {
            return o.c(notification).getString(n.f766b);
        }
        return null;
    }

    public static int j(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getGroupAlertBehavior();
        }
        return 0;
    }

    @RequiresApi(21)
    public static List<Action> k(Notification notification) {
        Bundle bundle;
        ArrayList arrayList = new ArrayList();
        Bundle bundle2 = notification.extras.getBundle("android.car.EXTENSIONS");
        if (!(bundle2 == null || (bundle = bundle2.getBundle("invisible_actions")) == null)) {
            for (int i2 = 0; i2 < bundle.size(); i2++) {
                arrayList.add(o.b(bundle.getBundle(Integer.toString(i2))));
            }
        }
        return arrayList;
    }

    public static boolean l(Notification notification) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 20) {
            return (notification.flags & 256) != 0;
        }
        if (i2 >= 19) {
            return notification.extras.getBoolean(n.f765a);
        }
        if (i2 >= 16) {
            return o.c(notification).getBoolean(n.f765a);
        }
        return false;
    }

    public static String m(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getShortcutId();
        }
        return null;
    }

    public static String n(Notification notification) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 20) {
            return notification.getSortKey();
        }
        if (i2 >= 19) {
            return notification.extras.getString(n.f768d);
        }
        if (i2 >= 16) {
            return o.c(notification).getString(n.f768d);
        }
        return null;
    }

    public static long o(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return notification.getTimeoutAfter();
        }
        return 0L;
    }

    public static boolean p(Notification notification) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 20) {
            return (notification.flags & 512) != 0;
        }
        if (i2 >= 19) {
            return notification.extras.getBoolean(n.f767c);
        }
        if (i2 >= 16) {
            return o.c(notification).getBoolean(n.f767c);
        }
        return false;
    }

    /* loaded from: classes.dex */
    public static final class f implements h {
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: d  reason: collision with root package name */
        static final String f698d = "android.car.EXTENSIONS";
        private static final String e = "large_icon";
        private static final String f = "car_conversation";
        private static final String g = "app_color";
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        static final String h = "invisible_actions";
        private static final String i = "author";
        private static final String j = "text";
        private static final String k = "messages";
        private static final String l = "remote_input";
        private static final String m = "on_reply";
        private static final String n = "on_read";
        private static final String o = "participants";
        private static final String p = "timestamp";

        /* renamed from: a  reason: collision with root package name */
        private Bitmap f699a;

        /* renamed from: b  reason: collision with root package name */
        private a f700b;

        /* renamed from: c  reason: collision with root package name */
        private int f701c;

        @Deprecated
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private final String[] f702a;

            /* renamed from: b  reason: collision with root package name */
            private final RemoteInput f703b;

            /* renamed from: c  reason: collision with root package name */
            private final PendingIntent f704c;

            /* renamed from: d  reason: collision with root package name */
            private final PendingIntent f705d;
            private final String[] e;
            private final long f;

            /* renamed from: androidx.core.app.NotificationCompat$f$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static class C0014a {

                /* renamed from: a  reason: collision with root package name */
                private final List<String> f706a = new ArrayList();

                /* renamed from: b  reason: collision with root package name */
                private final String f707b;

                /* renamed from: c  reason: collision with root package name */
                private RemoteInput f708c;

                /* renamed from: d  reason: collision with root package name */
                private PendingIntent f709d;
                private PendingIntent e;
                private long f;

                public C0014a(String str) {
                    this.f707b = str;
                }

                public C0014a a(String str) {
                    this.f706a.add(str);
                    return this;
                }

                public C0014a a(PendingIntent pendingIntent, RemoteInput remoteInput) {
                    this.f708c = remoteInput;
                    this.e = pendingIntent;
                    return this;
                }

                public C0014a a(PendingIntent pendingIntent) {
                    this.f709d = pendingIntent;
                    return this;
                }

                public C0014a a(long j) {
                    this.f = j;
                    return this;
                }

                public a a() {
                    List<String> list = this.f706a;
                    return new a((String[]) list.toArray(new String[list.size()]), this.f708c, this.e, this.f709d, new String[]{this.f707b}, this.f);
                }
            }

            a(String[] strArr, RemoteInput remoteInput, PendingIntent pendingIntent, PendingIntent pendingIntent2, String[] strArr2, long j) {
                this.f702a = strArr;
                this.f703b = remoteInput;
                this.f705d = pendingIntent2;
                this.f704c = pendingIntent;
                this.e = strArr2;
                this.f = j;
            }

            public long a() {
                return this.f;
            }

            public String[] b() {
                return this.f702a;
            }

            public String c() {
                String[] strArr = this.e;
                if (strArr.length > 0) {
                    return strArr[0];
                }
                return null;
            }

            public String[] d() {
                return this.e;
            }

            public PendingIntent e() {
                return this.f705d;
            }

            public RemoteInput f() {
                return this.f703b;
            }

            public PendingIntent g() {
                return this.f704c;
            }
        }

        public f() {
            this.f701c = 0;
        }

        @RequiresApi(21)
        private static a a(@Nullable Bundle bundle) {
            String[] strArr;
            boolean z;
            RemoteInput remoteInput = null;
            if (bundle == null) {
                return null;
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray(k);
            if (parcelableArray != null) {
                String[] strArr2 = new String[parcelableArray.length];
                for (int i2 = 0; i2 < strArr2.length; i2++) {
                    if (parcelableArray[i2] instanceof Bundle) {
                        strArr2[i2] = ((Bundle) parcelableArray[i2]).getString("text");
                        if (strArr2[i2] != null) {
                        }
                    }
                    z = false;
                }
                z = true;
                if (!z) {
                    return null;
                }
                strArr = strArr2;
            } else {
                strArr = null;
            }
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(n);
            PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable(m);
            RemoteInput remoteInput2 = (RemoteInput) bundle.getParcelable(l);
            String[] stringArray = bundle.getStringArray(o);
            if (stringArray == null || stringArray.length != 1) {
                return null;
            }
            if (remoteInput2 != null) {
                remoteInput = new RemoteInput(remoteInput2.getResultKey(), remoteInput2.getLabel(), remoteInput2.getChoices(), remoteInput2.getAllowFreeFormInput(), Build.VERSION.SDK_INT >= 29 ? remoteInput2.getEditChoicesBeforeSending() : 0, remoteInput2.getExtras(), null);
            }
            return new a(strArr, remoteInput, pendingIntent2, pendingIntent, stringArray, bundle.getLong("timestamp"));
        }

        @RequiresApi(21)
        private static Bundle b(@NonNull a aVar) {
            Bundle bundle = new Bundle();
            String str = (aVar.d() == null || aVar.d().length <= 1) ? null : aVar.d()[0];
            Parcelable[] parcelableArr = new Parcelable[aVar.b().length];
            for (int i2 = 0; i2 < parcelableArr.length; i2++) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("text", aVar.b()[i2]);
                bundle2.putString(i, str);
                parcelableArr[i2] = bundle2;
            }
            bundle.putParcelableArray(k, parcelableArr);
            RemoteInput f2 = aVar.f();
            if (f2 != null) {
                bundle.putParcelable(l, new RemoteInput.Builder(f2.g()).setLabel(f2.f()).setChoices(f2.c()).setAllowFreeFormInput(f2.a()).addExtras(f2.e()).build());
            }
            bundle.putParcelable(m, aVar.g());
            bundle.putParcelable(n, aVar.e());
            bundle.putStringArray(o, aVar.d());
            bundle.putLong("timestamp", aVar.a());
            return bundle;
        }

        @Deprecated
        public a c() {
            return this.f700b;
        }

        public f(Notification notification) {
            this.f701c = 0;
            if (Build.VERSION.SDK_INT >= 21) {
                Bundle bundle = NotificationCompat.h(notification) == null ? null : NotificationCompat.h(notification).getBundle(f698d);
                if (bundle != null) {
                    this.f699a = (Bitmap) bundle.getParcelable(e);
                    this.f701c = bundle.getInt(g, 0);
                    this.f700b = a(bundle.getBundle(f));
                }
            }
        }

        @Override // androidx.core.app.NotificationCompat.h
        public e a(e eVar) {
            if (Build.VERSION.SDK_INT < 21) {
                return eVar;
            }
            Bundle bundle = new Bundle();
            Bitmap bitmap = this.f699a;
            if (bitmap != null) {
                bundle.putParcelable(e, bitmap);
            }
            int i2 = this.f701c;
            if (i2 != 0) {
                bundle.putInt(g, i2);
            }
            a aVar = this.f700b;
            if (aVar != null) {
                bundle.putBundle(f, b(aVar));
            }
            eVar.f().putBundle(f698d, bundle);
            return eVar;
        }

        public Bitmap b() {
            return this.f699a;
        }

        public f a(@ColorInt int i2) {
            this.f701c = i2;
            return this;
        }

        @ColorInt
        public int a() {
            return this.f701c;
        }

        public f a(Bitmap bitmap) {
            this.f699a = bitmap;
            return this;
        }

        @Deprecated
        public f a(a aVar) {
            this.f700b = aVar;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static class g extends k {
        private static final int e = 3;

        @Override // androidx.core.app.NotificationCompat.k
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void a(androidx.core.app.l lVar) {
            if (Build.VERSION.SDK_INT >= 24) {
                lVar.a().setStyle(new Notification.DecoratedCustomViewStyle());
            }
        }

        @Override // androidx.core.app.NotificationCompat.k
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public RemoteViews b(androidx.core.app.l lVar) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews b2 = this.f714a.b();
            if (b2 == null) {
                b2 = this.f714a.e();
            }
            if (b2 == null) {
                return null;
            }
            return a(b2, true);
        }

        @Override // androidx.core.app.NotificationCompat.k
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public RemoteViews c(androidx.core.app.l lVar) {
            if (Build.VERSION.SDK_INT < 24 && this.f714a.e() != null) {
                return a(this.f714a.e(), false);
            }
            return null;
        }

        @Override // androidx.core.app.NotificationCompat.k
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public RemoteViews d(androidx.core.app.l lVar) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews g = this.f714a.g();
            RemoteViews e2 = g != null ? g : this.f714a.e();
            if (g == null) {
                return null;
            }
            return a(e2, true);
        }

        private RemoteViews a(RemoteViews remoteViews, boolean z) {
            int min;
            boolean z2 = true;
            int i = 0;
            RemoteViews a2 = a(true, R.layout.notification_template_custom_big, false);
            a2.removeAllViews(R.id.actions);
            List<Action> a3 = a(this.f714a.f695b);
            if (!z || a3 == null || (min = Math.min(a3.size(), 3)) <= 0) {
                z2 = false;
            } else {
                for (int i2 = 0; i2 < min; i2++) {
                    a2.addView(R.id.actions, a(a3.get(i2)));
                }
            }
            if (!z2) {
                i = 8;
            }
            a2.setViewVisibility(R.id.actions, i);
            a2.setViewVisibility(R.id.action_divider, i);
            a(a2, remoteViews);
            return a2;
        }

        private static List<Action> a(List<Action> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Action action : list) {
                if (!action.k()) {
                    arrayList.add(action);
                }
            }
            return arrayList;
        }

        private RemoteViews a(Action action) {
            int i;
            boolean z = action.k == null;
            String packageName = this.f714a.f694a.getPackageName();
            if (z) {
                i = R.layout.notification_action_tombstone;
            } else {
                i = R.layout.notification_action;
            }
            RemoteViews remoteViews = new RemoteViews(packageName, i);
            remoteViews.setImageViewBitmap(R.id.action_image, a(action.f(), this.f714a.f694a.getResources().getColor(R.color.notification_action_color_filter)));
            remoteViews.setTextViewText(R.id.action_text, action.j);
            if (!z) {
                remoteViews.setOnClickPendingIntent(R.id.action_container, action.k);
            }
            if (Build.VERSION.SDK_INT >= 15) {
                remoteViews.setContentDescription(R.id.action_container, action.j);
            }
            return remoteViews;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class k {
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: a  reason: collision with root package name */
        protected e f714a;

        /* renamed from: b  reason: collision with root package name */
        CharSequence f715b;

        /* renamed from: c  reason: collision with root package name */
        CharSequence f716c;

        /* renamed from: d  reason: collision with root package name */
        boolean f717d = false;

        private static float a(float f, float f2, float f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }

        private int b() {
            Resources resources = this.f714a.f694a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_top_pad);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.notification_top_pad_large_text);
            float a2 = (a(resources.getConfiguration().fontScale, 1.0f, 1.3f) - 1.0f) / 0.29999995f;
            return Math.round(((1.0f - a2) * dimensionPixelSize) + (a2 * dimensionPixelSize2));
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void a(Bundle bundle) {
        }

        public void a(e eVar) {
            if (this.f714a != eVar) {
                this.f714a = eVar;
                e eVar2 = this.f714a;
                if (eVar2 != null) {
                    eVar2.a(this);
                }
            }
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void a(androidx.core.app.l lVar) {
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public RemoteViews b(androidx.core.app.l lVar) {
            return null;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        protected void b(Bundle bundle) {
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public RemoteViews c(androidx.core.app.l lVar) {
            return null;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public RemoteViews d(androidx.core.app.l lVar) {
            return null;
        }

        public Notification a() {
            e eVar = this.f714a;
            if (eVar != null) {
                return eVar.a();
            }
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
        @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public android.widget.RemoteViews a(boolean r13, int r14, boolean r15) {
            /*
                Method dump skipped, instructions count: 551
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompat.k.a(boolean, int, boolean):android.widget.RemoteViews");
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public Bitmap a(int i, int i2) {
            return a(i, i2, 0);
        }

        Bitmap a(IconCompat iconCompat, int i) {
            return a(iconCompat, i, 0);
        }

        private Bitmap a(int i, int i2, int i3) {
            return a(IconCompat.a(this.f714a.f694a, i), i2, i3);
        }

        private Bitmap a(IconCompat iconCompat, int i, int i2) {
            Drawable b2 = iconCompat.b(this.f714a.f694a);
            int intrinsicWidth = i2 == 0 ? b2.getIntrinsicWidth() : i2;
            if (i2 == 0) {
                i2 = b2.getIntrinsicHeight();
            }
            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, i2, Bitmap.Config.ARGB_8888);
            b2.setBounds(0, 0, intrinsicWidth, i2);
            if (i != 0) {
                b2.mutate().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            b2.draw(new Canvas(createBitmap));
            return createBitmap;
        }

        private Bitmap a(int i, int i2, int i3, int i4) {
            int i5 = R.drawable.notification_icon_background;
            if (i4 == 0) {
                i4 = 0;
            }
            Bitmap a2 = a(i5, i4, i2);
            Canvas canvas = new Canvas(a2);
            Drawable mutate = this.f714a.f694a.getResources().getDrawable(i).mutate();
            mutate.setFilterBitmap(true);
            int i6 = (i2 - i3) / 2;
            int i7 = i3 + i6;
            mutate.setBounds(i6, i6, i7, i7);
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
            mutate.draw(canvas);
            return a2;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void a(RemoteViews remoteViews, RemoteViews remoteViews2) {
            a(remoteViews);
            remoteViews.removeAllViews(R.id.notification_main_column);
            remoteViews.addView(R.id.notification_main_column, remoteViews2.clone());
            remoteViews.setViewVisibility(R.id.notification_main_column, 0);
            if (Build.VERSION.SDK_INT >= 21) {
                remoteViews.setViewPadding(R.id.notification_main_column_container, 0, b(), 0, 0);
            }
        }

        private void a(RemoteViews remoteViews) {
            remoteViews.setViewVisibility(R.id.title, 8);
            remoteViews.setViewVisibility(R.id.text2, 8);
            remoteViews.setViewVisibility(R.id.text, 8);
        }
    }

    public static int a(Notification notification) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 19) {
            Notification.Action[] actionArr = notification.actions;
            if (actionArr != null) {
                return actionArr.length;
            }
            return 0;
        } else if (i2 >= 16) {
            return o.a(notification);
        } else {
            return 0;
        }
    }

    public static Action a(Notification notification, int i2) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 20) {
            return a(notification.actions[i2]);
        }
        Bundle bundle = null;
        if (i3 >= 19) {
            Notification.Action action = notification.actions[i2];
            SparseArray sparseParcelableArray = notification.extras.getSparseParcelableArray(n.e);
            if (sparseParcelableArray != null) {
                bundle = (Bundle) sparseParcelableArray.get(i2);
            }
            return o.a(action.icon, action.title, action.actionIntent, bundle);
        } else if (i3 >= 16) {
            return o.a(notification, i2);
        } else {
            return null;
        }
    }

    @RequiresApi(20)
    static Action a(Notification.Action action) {
        RemoteInput[] remoteInputArr;
        boolean z2;
        int i2;
        int i3;
        RemoteInput[] remoteInputs = action.getRemoteInputs();
        IconCompat iconCompat = null;
        if (remoteInputs == null) {
            remoteInputArr = null;
        } else {
            RemoteInput[] remoteInputArr2 = new RemoteInput[remoteInputs.length];
            for (int i4 = 0; i4 < remoteInputs.length; i4++) {
                RemoteInput remoteInput = remoteInputs[i4];
                remoteInputArr2[i4] = new RemoteInput(remoteInput.getResultKey(), remoteInput.getLabel(), remoteInput.getChoices(), remoteInput.getAllowFreeFormInput(), Build.VERSION.SDK_INT >= 29 ? remoteInput.getEditChoicesBeforeSending() : 0, remoteInput.getExtras(), null);
            }
            remoteInputArr = remoteInputArr2;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            z2 = action.getExtras().getBoolean("android.support.allowGeneratedReplies") || action.getAllowGeneratedReplies();
        } else {
            z2 = action.getExtras().getBoolean("android.support.allowGeneratedReplies");
        }
        boolean z3 = action.getExtras().getBoolean("android.support.action.showsUserInterface", true);
        if (Build.VERSION.SDK_INT >= 28) {
            i2 = action.getSemanticAction();
        } else {
            i2 = action.getExtras().getInt("android.support.action.semanticAction", 0);
        }
        boolean isContextual = Build.VERSION.SDK_INT >= 29 ? action.isContextual() : false;
        if (Build.VERSION.SDK_INT < 23) {
            return new Action(action.icon, action.title, action.actionIntent, action.getExtras(), remoteInputArr, (RemoteInput[]) null, z2, i2, z3, isContextual);
        }
        if (action.getIcon() == null && (i3 = action.icon) != 0) {
            return new Action(i3, action.title, action.actionIntent, action.getExtras(), remoteInputArr, (RemoteInput[]) null, z2, i2, z3, isContextual);
        }
        if (action.getIcon() != null) {
            iconCompat = IconCompat.b(action.getIcon());
        }
        return new Action(iconCompat, action.title, action.actionIntent, action.getExtras(), remoteInputArr, (RemoteInput[]) null, z2, i2, z3, isContextual);
    }
}
