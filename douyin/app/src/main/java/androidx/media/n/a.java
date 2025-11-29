package androidx.media.n;

import android.app.Notification;
import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import android.widget.RemoteViews;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
import androidx.core.app.i;
import androidx.core.app.l;
import androidx.media.R;

/* compiled from: NotificationCompat.java */
/* loaded from: classes.dex */
public class a {
    private a() {
    }

    /* compiled from: NotificationCompat.java */
    /* renamed from: androidx.media.n.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0047a extends b {
        @Override // androidx.media.n.a.b, androidx.core.app.NotificationCompat.k
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public void a(l lVar) {
            if (Build.VERSION.SDK_INT >= 24) {
                lVar.a().setStyle(a(new Notification.DecoratedMediaCustomViewStyle()));
            } else {
                super.a(lVar);
            }
        }

        @Override // androidx.media.n.a.b, androidx.core.app.NotificationCompat.k
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public RemoteViews b(l lVar) {
            RemoteViews remoteViews;
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            if (this.f714a.b() != null) {
                remoteViews = this.f714a.b();
            } else {
                remoteViews = this.f714a.e();
            }
            if (remoteViews == null) {
                return null;
            }
            RemoteViews b2 = b();
            a(b2, remoteViews);
            if (Build.VERSION.SDK_INT >= 21) {
                a(b2);
            }
            return b2;
        }

        @Override // androidx.media.n.a.b, androidx.core.app.NotificationCompat.k
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public RemoteViews c(l lVar) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            boolean z = true;
            boolean z2 = this.f714a.e() != null;
            if (Build.VERSION.SDK_INT >= 21) {
                if (!z2 && this.f714a.b() == null) {
                    z = false;
                }
                if (z) {
                    RemoteViews c2 = c();
                    if (z2) {
                        a(c2, this.f714a.e());
                    }
                    a(c2);
                    return c2;
                }
            } else {
                RemoteViews c3 = c();
                if (z2) {
                    a(c3, this.f714a.e());
                    return c3;
                }
            }
            return null;
        }

        @Override // androidx.media.n.a.b
        int d() {
            return this.f714a.e() != null ? R.layout.notification_template_media_custom : super.d();
        }

        @Override // androidx.core.app.NotificationCompat.k
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public RemoteViews d(l lVar) {
            RemoteViews remoteViews;
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            if (this.f714a.g() != null) {
                remoteViews = this.f714a.g();
            } else {
                remoteViews = this.f714a.e();
            }
            if (remoteViews == null) {
                return null;
            }
            RemoteViews b2 = b();
            a(b2, remoteViews);
            if (Build.VERSION.SDK_INT >= 21) {
                a(b2);
            }
            return b2;
        }

        @Override // androidx.media.n.a.b
        int a(int i) {
            return i <= 3 ? R.layout.notification_template_big_media_narrow_custom : R.layout.notification_template_big_media_custom;
        }

        private void a(RemoteViews remoteViews) {
            int i;
            if (this.f714a.d() != 0) {
                i = this.f714a.d();
            } else {
                i = this.f714a.f694a.getResources().getColor(R.color.notification_material_background_media_default_color);
            }
            remoteViews.setInt(R.id.status_bar_latest_event_content, "setBackgroundColor", i);
        }
    }

    /* compiled from: NotificationCompat.java */
    /* loaded from: classes.dex */
    public static class b extends NotificationCompat.k {
        private static final int i = 3;
        private static final int j = 5;
        int[] e = null;
        MediaSessionCompat.Token f;
        boolean g;
        PendingIntent h;

        public b() {
        }

        public static MediaSessionCompat.Token a(Notification notification) {
            Bundle h = NotificationCompat.h(notification);
            if (h == null) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 21) {
                Parcelable parcelable = h.getParcelable(NotificationCompat.R);
                if (parcelable != null) {
                    return MediaSessionCompat.Token.fromToken(parcelable);
                }
                return null;
            }
            IBinder a2 = i.a(h, NotificationCompat.R);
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

        @Override // androidx.core.app.NotificationCompat.k
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public RemoteViews b(l lVar) {
            if (Build.VERSION.SDK_INT >= 21) {
                return null;
            }
            return b();
        }

        @Override // androidx.core.app.NotificationCompat.k
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public RemoteViews c(l lVar) {
            if (Build.VERSION.SDK_INT >= 21) {
                return null;
            }
            return c();
        }

        int d() {
            return R.layout.notification_template_media;
        }

        public b(NotificationCompat.e eVar) {
            a(eVar);
        }

        RemoteViews b() {
            int min = Math.min(this.f714a.f695b.size(), 5);
            RemoteViews a2 = a(false, a(min), false);
            a2.removeAllViews(R.id.media_actions);
            if (min > 0) {
                for (int i2 = 0; i2 < min; i2++) {
                    a2.addView(R.id.media_actions, a(this.f714a.f695b.get(i2)));
                }
            }
            if (this.g) {
                a2.setViewVisibility(R.id.cancel_action, 0);
                a2.setInt(R.id.cancel_action, "setAlpha", this.f714a.f694a.getResources().getInteger(R.integer.cancel_button_image_alpha));
                a2.setOnClickPendingIntent(R.id.cancel_action, this.h);
            } else {
                a2.setViewVisibility(R.id.cancel_action, 8);
            }
            return a2;
        }

        RemoteViews c() {
            RemoteViews a2 = a(false, d(), true);
            int size = this.f714a.f695b.size();
            int[] iArr = this.e;
            int min = iArr == null ? 0 : Math.min(iArr.length, 3);
            a2.removeAllViews(R.id.media_actions);
            if (min > 0) {
                for (int i2 = 0; i2 < min; i2++) {
                    if (i2 < size) {
                        a2.addView(R.id.media_actions, a(this.f714a.f695b.get(this.e[i2])));
                    } else {
                        throw new IllegalArgumentException(String.format("setShowActionsInCompactView: action %d out of bounds (max %d)", Integer.valueOf(i2), Integer.valueOf(size - 1)));
                    }
                }
            }
            if (this.g) {
                a2.setViewVisibility(R.id.end_padder, 8);
                a2.setViewVisibility(R.id.cancel_action, 0);
                a2.setOnClickPendingIntent(R.id.cancel_action, this.h);
                a2.setInt(R.id.cancel_action, "setAlpha", this.f714a.f694a.getResources().getInteger(R.integer.cancel_button_image_alpha));
            } else {
                a2.setViewVisibility(R.id.end_padder, 0);
                a2.setViewVisibility(R.id.cancel_action, 8);
            }
            return a2;
        }

        public b a(int... iArr) {
            this.e = iArr;
            return this;
        }

        public b a(MediaSessionCompat.Token token) {
            this.f = token;
            return this;
        }

        public b a(boolean z) {
            if (Build.VERSION.SDK_INT < 21) {
                this.g = z;
            }
            return this;
        }

        public b a(PendingIntent pendingIntent) {
            this.h = pendingIntent;
            return this;
        }

        @Override // androidx.core.app.NotificationCompat.k
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public void a(l lVar) {
            if (Build.VERSION.SDK_INT >= 21) {
                lVar.a().setStyle(a(new Notification.MediaStyle()));
            } else if (this.g) {
                lVar.a().setOngoing(true);
            }
        }

        @RequiresApi(21)
        Notification.MediaStyle a(Notification.MediaStyle mediaStyle) {
            int[] iArr = this.e;
            if (iArr != null) {
                mediaStyle.setShowActionsInCompactView(iArr);
            }
            MediaSessionCompat.Token token = this.f;
            if (token != null) {
                mediaStyle.setMediaSession((MediaSession.Token) token.getToken());
            }
            return mediaStyle;
        }

        private RemoteViews a(NotificationCompat.Action action) {
            boolean z = action.a() == null;
            RemoteViews remoteViews = new RemoteViews(this.f714a.f694a.getPackageName(), R.layout.notification_media_action);
            remoteViews.setImageViewResource(R.id.action0, action.e());
            if (!z) {
                remoteViews.setOnClickPendingIntent(R.id.action0, action.a());
            }
            if (Build.VERSION.SDK_INT >= 15) {
                remoteViews.setContentDescription(R.id.action0, action.j());
            }
            return remoteViews;
        }

        int a(int i2) {
            return i2 <= 3 ? R.layout.notification_template_big_media_narrow : R.layout.notification_template_big_media;
        }
    }
}
