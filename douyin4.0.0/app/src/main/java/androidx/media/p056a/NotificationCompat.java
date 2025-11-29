package androidx.media.p056a;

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
import androidx.media.C0886R;

/* renamed from: androidx.media.a.a */
/* loaded from: classes.dex */
public class NotificationCompat {
    private NotificationCompat() {
    }

    /* compiled from: NotificationCompat.java */
    /* renamed from: androidx.media.a.a$b */
    /* loaded from: classes.dex */
    public static class C0893b extends NotificationCompat.AbstractC0475j {

        /* renamed from: i */
        private static final int f7287i = 3;

        /* renamed from: j */
        private static final int f7288j = 5;

        /* renamed from: a */
        int[] f7289a = null;

        /* renamed from: f */
        MediaSessionCompat.Token f7290f;

        /* renamed from: g */
        boolean f7291g;

        /* renamed from: h */
        PendingIntent f7292h;

        /* renamed from: a */
        public static MediaSessionCompat.Token m36886a(Notification notification) {
            Bundle a = androidx.core.app.NotificationCompat.m40303a(notification);
            if (a == null) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 21) {
                Parcelable parcelable = a.getParcelable(androidx.core.app.NotificationCompat.f4146R);
                if (parcelable != null) {
                    return MediaSessionCompat.Token.fromToken(parcelable);
                }
                return null;
            }
            IBinder a2 = BundleCompat.m39939a(a, androidx.core.app.NotificationCompat.f4146R);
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

        public C0893b() {
        }

        public C0893b(NotificationCompat.C0466d dVar) {
            m40092a(dVar);
        }

        /* renamed from: a */
        public C0893b m36880a(int... iArr) {
            this.f7289a = iArr;
            return this;
        }

        /* renamed from: a */
        public C0893b m36884a(MediaSessionCompat.Token token) {
            this.f7290f = token;
            return this;
        }

        /* renamed from: a */
        public C0893b m36881a(boolean z) {
            if (Build.VERSION.SDK_INT < 21) {
                this.f7291g = z;
            }
            return this;
        }

        /* renamed from: a */
        public C0893b m36885a(PendingIntent pendingIntent) {
            this.f7292h = pendingIntent;
            return this;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0475j
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: a */
        public void mo36882a(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 21) {
                lVar.mo39926a().setStyle(m36887a(new Notification.MediaStyle()));
            } else if (this.f7291g) {
                lVar.mo39926a().setOngoing(true);
            }
        }

        @RequiresApi(21)
        /* renamed from: a */
        Notification.MediaStyle m36887a(Notification.MediaStyle mediaStyle) {
            int[] iArr = this.f7289a;
            if (iArr != null) {
                mediaStyle.setShowActionsInCompactView(iArr);
            }
            MediaSessionCompat.Token token = this.f7290f;
            if (token != null) {
                mediaStyle.setMediaSession((MediaSession.Token) token.getToken());
            }
            return mediaStyle;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0475j
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: b */
        public RemoteViews mo36878b(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 21) {
                return null;
            }
            return m36879b();
        }

        /* renamed from: b */
        RemoteViews m36879b() {
            RemoteViews a = m40089a(false, mo36889a(), true);
            int size = this.f4367b.f4293b.size();
            int[] iArr = this.f7289a;
            int min = iArr == null ? 0 : Math.min(iArr.length, 3);
            a.removeAllViews(C0886R.C0888id.media_actions);
            if (min > 0) {
                for (int i = 0; i < min; i++) {
                    if (i < size) {
                        a.addView(C0886R.C0888id.media_actions, m36883a(this.f4367b.f4293b.get(this.f7289a[i])));
                    } else {
                        throw new IllegalArgumentException(String.format("setShowActionsInCompactView: action %d out of bounds (max %d)", Integer.valueOf(i), Integer.valueOf(size - 1)));
                    }
                }
            }
            if (this.f7291g) {
                a.setViewVisibility(C0886R.C0888id.end_padder, 8);
                a.setViewVisibility(C0886R.C0888id.cancel_action, 0);
                a.setOnClickPendingIntent(C0886R.C0888id.cancel_action, this.f7292h);
                a.setInt(C0886R.C0888id.cancel_action, "setAlpha", this.f4367b.f4292a.getResources().getInteger(C0886R.integer.cancel_button_image_alpha));
            } else {
                a.setViewVisibility(C0886R.C0888id.end_padder, 0);
                a.setViewVisibility(C0886R.C0888id.cancel_action, 8);
            }
            return a;
        }

        /* renamed from: a */
        private RemoteViews m36883a(NotificationCompat.Action action) {
            boolean z = action.m40282d() == null;
            RemoteViews remoteViews = new RemoteViews(this.f4367b.f4292a.getPackageName(), C0886R.C0889layout.notification_media_action);
            remoteViews.setImageViewResource(C0886R.C0888id.action0, action.m40285a());
            if (!z) {
                remoteViews.setOnClickPendingIntent(C0886R.C0888id.action0, action.m40282d());
            }
            if (Build.VERSION.SDK_INT >= 15) {
                remoteViews.setContentDescription(C0886R.C0888id.action0, action.m40283c());
            }
            return remoteViews;
        }

        /* renamed from: a */
        int mo36889a() {
            return C0886R.C0889layout.notification_template_media;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0475j
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: c */
        public RemoteViews mo36876c(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 21) {
                return null;
            }
            return m36877c();
        }

        /* renamed from: c */
        RemoteViews m36877c() {
            int min = Math.min(this.f4367b.f4293b.size(), 5);
            RemoteViews a = m40089a(false, mo36888a(min), false);
            a.removeAllViews(C0886R.C0888id.media_actions);
            if (min > 0) {
                for (int i = 0; i < min; i++) {
                    a.addView(C0886R.C0888id.media_actions, m36883a(this.f4367b.f4293b.get(i)));
                }
            }
            if (this.f7291g) {
                a.setViewVisibility(C0886R.C0888id.cancel_action, 0);
                a.setInt(C0886R.C0888id.cancel_action, "setAlpha", this.f4367b.f4292a.getResources().getInteger(C0886R.integer.cancel_button_image_alpha));
                a.setOnClickPendingIntent(C0886R.C0888id.cancel_action, this.f7292h);
            } else {
                a.setViewVisibility(C0886R.C0888id.cancel_action, 8);
            }
            return a;
        }

        /* renamed from: a */
        int mo36888a(int i) {
            return i <= 3 ? C0886R.C0889layout.notification_template_big_media_narrow : C0886R.C0889layout.notification_template_big_media;
        }
    }

    /* compiled from: NotificationCompat.java */
    /* renamed from: androidx.media.a.a$a */
    /* loaded from: classes.dex */
    public static class C0892a extends C0893b {
        @Override // androidx.media.p056a.NotificationCompat.C0893b, androidx.core.app.NotificationCompat.AbstractC0475j
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: a */
        public void mo36882a(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 24) {
                lVar.mo39926a().setStyle(m36887a(new Notification.DecoratedMediaCustomViewStyle()));
            } else {
                super.mo36882a(lVar);
            }
        }

        @Override // androidx.media.p056a.NotificationCompat.C0893b, androidx.core.app.NotificationCompat.AbstractC0475j
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: b */
        public RemoteViews mo36878b(NotificationBuilderWithBuilderAccessor lVar) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            boolean z = true;
            boolean z2 = this.f4367b.m40174e() != null;
            if (Build.VERSION.SDK_INT >= 21) {
                if (!z2 && this.f4367b.m40169f() == null) {
                    z = false;
                }
                if (z) {
                    RemoteViews b = m36879b();
                    if (z2) {
                        m40093a(b, this.f4367b.m40174e());
                    }
                    m36891a(b);
                    return b;
                }
            } else {
                RemoteViews b2 = m36879b();
                if (z2) {
                    m40093a(b2, this.f4367b.m40174e());
                    return b2;
                }
            }
            return null;
        }

        @Override // androidx.media.p056a.NotificationCompat.C0893b
        /* renamed from: a */
        int mo36889a() {
            return this.f4367b.m40174e() != null ? C0886R.C0889layout.notification_template_media_custom : super.mo36889a();
        }

        @Override // androidx.media.p056a.NotificationCompat.C0893b, androidx.core.app.NotificationCompat.AbstractC0475j
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: c */
        public RemoteViews mo36876c(NotificationBuilderWithBuilderAccessor lVar) {
            RemoteViews remoteViews;
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            if (this.f4367b.m40169f() != null) {
                remoteViews = this.f4367b.m40169f();
            } else {
                remoteViews = this.f4367b.m40174e();
            }
            if (remoteViews == null) {
                return null;
            }
            RemoteViews c = m36877c();
            m40093a(c, remoteViews);
            if (Build.VERSION.SDK_INT >= 21) {
                m36891a(c);
            }
            return c;
        }

        @Override // androidx.media.p056a.NotificationCompat.C0893b
        /* renamed from: a */
        int mo36888a(int i) {
            return i <= 3 ? C0886R.C0889layout.notification_template_big_media_narrow_custom : C0886R.C0889layout.notification_template_big_media_custom;
        }

        @Override // androidx.core.app.NotificationCompat.AbstractC0475j
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: d */
        public RemoteViews mo36890d(NotificationBuilderWithBuilderAccessor lVar) {
            RemoteViews remoteViews;
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            if (this.f4367b.m40164g() != null) {
                remoteViews = this.f4367b.m40164g();
            } else {
                remoteViews = this.f4367b.m40174e();
            }
            if (remoteViews == null) {
                return null;
            }
            RemoteViews c = m36877c();
            m40093a(c, remoteViews);
            if (Build.VERSION.SDK_INT >= 21) {
                m36891a(c);
            }
            return c;
        }

        /* renamed from: a */
        private void m36891a(RemoteViews remoteViews) {
            int i;
            if (this.f4367b.m40156j() != 0) {
                i = this.f4367b.m40156j();
            } else {
                i = this.f4367b.f4292a.getResources().getColor(C0886R.color.notification_material_background_media_default_color);
            }
            remoteViews.setInt(C0886R.C0888id.status_bar_latest_event_content, "setBackgroundColor", i);
        }
    }
}
