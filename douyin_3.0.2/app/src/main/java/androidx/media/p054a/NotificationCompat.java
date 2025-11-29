package androidx.media.p054a;

import android.app.Notification;
import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p002v4.media.session.MediaSessionCompat;
import android.widget.RemoteViews;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.app.BundleCompat;
import androidx.core.app.NotificationBuilderWithBuilderAccessor;
import androidx.core.app.NotificationCompat;
import androidx.media.C0760R;

/* renamed from: androidx.media.a.a */
/* loaded from: classes.dex */
public class NotificationCompat {
    private NotificationCompat() {
    }

    /* compiled from: NotificationCompat.java */
    /* renamed from: androidx.media.a.a$b */
    /* loaded from: classes.dex */
    public static class C0767b extends NotificationCompat.AbstractC0359i {

        /* renamed from: i */
        private static final int f5844i = 3;

        /* renamed from: j */
        private static final int f5845j = 5;

        /* renamed from: a */
        int[] f5846a = null;

        /* renamed from: f */
        MediaSessionCompat.Token f5847f;

        /* renamed from: g */
        boolean f5848g;

        /* renamed from: h */
        PendingIntent f5849h;

        /* renamed from: a */
        public static MediaSessionCompat.Token m33188a(Notification notification) {
            Bundle a = androidx.core.app.NotificationCompat.m36468a(notification);
            if (a == null) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 21) {
                Parcelable parcelable = a.getParcelable(androidx.core.app.NotificationCompat.f2816P);
                if (parcelable != null) {
                    return MediaSessionCompat.Token.fromToken(parcelable);
                }
                return null;
            }
            IBinder a2 = BundleCompat.m36138a(a, androidx.core.app.NotificationCompat.f2816P);
            if (a2 == null) {
                return null;
            }
            Parcel obtain = Parcel.obtain();
            obtain.writeStrongBinder(a2);
            obtain.setDataPosition(0);
            MediaSessionCompat.Token createFromParcel = MediaSessionCompat.Token.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            return createFromParcel;
        }

        public C0767b() {
        }

        public C0767b(NotificationCompat.C0350c cVar) {
            m36287a(cVar);
        }

        /* renamed from: a */
        public C0767b m33182a(int... iArr) {
            this.f5846a = iArr;
            return this;
        }

        /* renamed from: a */
        public C0767b m33186a(MediaSessionCompat.Token token) {
            this.f5847f = token;
            return this;
        }

        /* renamed from: a */
        public C0767b m33183a(boolean z) {
            if (Build.VERSION.SDK_INT < 21) {
                this.f5848g = z;
            }
            return this;
        }

        /* renamed from: a */
        public C0767b m33187a(PendingIntent pendingIntent) {
            this.f5849h = pendingIntent;
            return this;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0359i
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: a */
        public void mo33184a(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 21) {
                lVar.mo36125a().setStyle(m33189a(new Notification.MediaStyle()));
            } else if (this.f5848g) {
                lVar.mo36125a().setOngoing(true);
            }
        }

        @RequiresApi(21)
        /* renamed from: a */
        Notification.MediaStyle m33189a(Notification.MediaStyle mediaStyle) {
            int[] iArr = this.f5846a;
            if (iArr != null) {
                mediaStyle.setShowActionsInCompactView(iArr);
            }
            MediaSessionCompat.Token token = this.f5847f;
            if (token != null) {
                mediaStyle.setMediaSession((MediaSession.Token) token.getToken());
            }
            return mediaStyle;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0359i
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: b */
        public RemoteViews mo33180b(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 21) {
                return null;
            }
            return m33181b();
        }

        /* renamed from: b */
        RemoteViews m33181b() {
            RemoteViews a = m36286a(false, mo33191a(), true);
            int size = this.f3015b.f2941b.size();
            int[] iArr = this.f5846a;
            int min = iArr == null ? 0 : Math.min(iArr.length, 3);
            a.removeAllViews(C0760R.C0762id.media_actions);
            if (min > 0) {
                for (int i = 0; i < min; i++) {
                    if (i < size) {
                        a.addView(C0760R.C0762id.media_actions, m33185a(this.f3015b.f2941b.get(this.f5846a[i])));
                    } else {
                        throw new IllegalArgumentException(String.format("setShowActionsInCompactView: action %d out of bounds (max %d)", Integer.valueOf(i), Integer.valueOf(size - 1)));
                    }
                }
            }
            if (this.f5848g) {
                a.setViewVisibility(C0760R.C0762id.end_padder, 8);
                a.setViewVisibility(C0760R.C0762id.cancel_action, 0);
                a.setOnClickPendingIntent(C0760R.C0762id.cancel_action, this.f5849h);
                a.setInt(C0760R.C0762id.cancel_action, "setAlpha", this.f3015b.f2940a.getResources().getInteger(C0760R.integer.cancel_button_image_alpha));
            } else {
                a.setViewVisibility(C0760R.C0762id.end_padder, 0);
                a.setViewVisibility(C0760R.C0762id.cancel_action, 8);
            }
            return a;
        }

        /* renamed from: a */
        private RemoteViews m33185a(NotificationCompat.Action action) {
            boolean z = action.m36450c() == null;
            RemoteViews remoteViews = new RemoteViews(this.f3015b.f2940a.getPackageName(), C0760R.C0763layout.notification_media_action);
            remoteViews.setImageViewResource(C0760R.C0762id.action0, action.m36452a());
            if (!z) {
                remoteViews.setOnClickPendingIntent(C0760R.C0762id.action0, action.m36450c());
            }
            if (Build.VERSION.SDK_INT >= 15) {
                remoteViews.setContentDescription(C0760R.C0762id.action0, action.m36451b());
            }
            return remoteViews;
        }

        /* renamed from: a */
        int mo33191a() {
            return C0760R.C0763layout.notification_template_media;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0359i
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: c */
        public RemoteViews mo33178c(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 21) {
                return null;
            }
            return m33179c();
        }

        /* renamed from: c */
        RemoteViews m33179c() {
            int min = Math.min(this.f3015b.f2941b.size(), 5);
            RemoteViews a = m36286a(false, mo33190a(min), false);
            a.removeAllViews(C0760R.C0762id.media_actions);
            if (min > 0) {
                for (int i = 0; i < min; i++) {
                    a.addView(C0760R.C0762id.media_actions, m33185a(this.f3015b.f2941b.get(i)));
                }
            }
            if (this.f5848g) {
                a.setViewVisibility(C0760R.C0762id.cancel_action, 0);
                a.setInt(C0760R.C0762id.cancel_action, "setAlpha", this.f3015b.f2940a.getResources().getInteger(C0760R.integer.cancel_button_image_alpha));
                a.setOnClickPendingIntent(C0760R.C0762id.cancel_action, this.f5849h);
            } else {
                a.setViewVisibility(C0760R.C0762id.cancel_action, 8);
            }
            return a;
        }

        /* renamed from: a */
        int mo33190a(int i) {
            return i <= 3 ? C0760R.C0763layout.notification_template_big_media_narrow : C0760R.C0763layout.notification_template_big_media;
        }
    }

    /* compiled from: NotificationCompat.java */
    /* renamed from: androidx.media.a.a$a */
    /* loaded from: classes.dex */
    public static class C0766a extends C0767b {
        @Override // androidx.media.p054a.NotificationCompat.C0767b, androidx.core.app.NotificationCompat.AbstractC0359i
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: a */
        public void mo33184a(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 24) {
                lVar.mo36125a().setStyle(m33189a(new Notification.DecoratedMediaCustomViewStyle()));
            } else {
                super.mo33184a(lVar);
            }
        }

        @Override // androidx.media.p054a.NotificationCompat.C0767b, androidx.core.app.NotificationCompat.AbstractC0359i
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: b */
        public RemoteViews mo33180b(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            boolean z = true;
            boolean z2 = this.f3015b.m36370d() != null;
            if (Build.VERSION.SDK_INT >= 21) {
                if (!z2 && this.f3015b.m36364e() == null) {
                    z = false;
                }
                if (z) {
                    RemoteViews b = m33181b();
                    if (z2) {
                        m36288a(b, this.f3015b.m36370d());
                    }
                    m33193a(b);
                    return b;
                }
            } else {
                RemoteViews b2 = m33181b();
                if (z2) {
                    m36288a(b2, this.f3015b.m36370d());
                    return b2;
                }
            }
            return null;
        }

        @Override // androidx.media.p054a.NotificationCompat.C0767b
        /* renamed from: a */
        int mo33191a() {
            return this.f3015b.m36370d() != null ? C0760R.C0763layout.notification_template_media_custom : super.mo33191a();
        }

        @Override // androidx.media.p054a.NotificationCompat.C0767b, androidx.core.app.NotificationCompat.AbstractC0359i
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: c */
        public RemoteViews mo33178c(NotificationBuilderWithBuilderAccessor lVar) {
            RemoteViews remoteViews;
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            if (this.f3015b.m36364e() != null) {
                remoteViews = this.f3015b.m36364e();
            } else {
                remoteViews = this.f3015b.m36370d();
            }
            if (remoteViews == null) {
                return null;
            }
            RemoteViews c = m33179c();
            m36288a(c, remoteViews);
            if (Build.VERSION.SDK_INT >= 21) {
                m33193a(c);
            }
            return c;
        }

        @Override // androidx.media.p054a.NotificationCompat.C0767b
        /* renamed from: a */
        int mo33190a(int i) {
            return i <= 3 ? C0760R.C0763layout.notification_template_big_media_narrow_custom : C0760R.C0763layout.notification_template_big_media_custom;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0359i
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: d */
        public RemoteViews mo33192d(NotificationBuilderWithBuilderAccessor lVar) {
            RemoteViews remoteViews;
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            if (this.f3015b.m36359f() != null) {
                remoteViews = this.f3015b.m36359f();
            } else {
                remoteViews = this.f3015b.m36370d();
            }
            if (remoteViews == null) {
                return null;
            }
            RemoteViews c = m33179c();
            m36288a(c, remoteViews);
            if (Build.VERSION.SDK_INT >= 21) {
                m33193a(c);
            }
            return c;
        }

        /* renamed from: a */
        private void m33193a(RemoteViews remoteViews) {
            int i;
            if (this.f3015b.m36348i() != 0) {
                i = this.f3015b.m36348i();
            } else {
                i = this.f3015b.f2940a.getResources().getColor(C0760R.color.notification_material_background_media_default_color);
            }
            remoteViews.setInt(C0760R.C0762id.status_bar_latest_event_content, "setBackgroundColor", i);
        }
    }
}
