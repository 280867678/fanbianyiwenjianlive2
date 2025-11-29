package androidx.media.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Build;
import android.support.p004v4.media.session.MediaSessionCompat;
import android.widget.RemoteViews;
import androidx.core.app.NotificationBuilderWithBuilderAccessor;
import androidx.core.app.NotificationCompat;
import androidx.media.C0506R;

/* loaded from: classes.dex */
public class NotificationCompat {

    /* loaded from: classes.dex */
    public static class MediaStyle extends NotificationCompat.Style {

        /* renamed from: e */
        public int[] f4875e = null;

        /* renamed from: f */
        public MediaSessionCompat.Token f4876f;

        /* renamed from: g */
        public boolean f4877g;

        /* renamed from: h */
        public PendingIntent f4878h;

        @Override // androidx.core.app.NotificationCompat.Style
        /* renamed from: a */
        public void mo38011a(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 21) {
                notificationBuilderWithBuilderAccessor.mo40218a().setStyle(m38012a(new Notification.MediaStyle()));
            } else if (this.f4877g) {
                notificationBuilderWithBuilderAccessor.mo40218a().setOngoing(true);
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* renamed from: b */
        public RemoteViews mo38009b(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 21) {
                return null;
            }
            return m38008c();
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* renamed from: c */
        public RemoteViews mo38007c(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 21) {
                return null;
            }
            return m38006d();
        }

        /* renamed from: d */
        public RemoteViews m38006d() {
            RemoteViews a = m40220a(false, mo38005e(), true);
            int size = this.f3114a.f3076b.size();
            int[] iArr = this.f4875e;
            int min = iArr == null ? 0 : Math.min(iArr.length, 3);
            a.removeAllViews(C0506R.C0509id.media_actions);
            if (min > 0) {
                for (int i = 0; i < min; i++) {
                    if (i < size) {
                        a.addView(C0506R.C0509id.media_actions, m38010a(this.f3114a.f3076b.get(this.f4875e[i])));
                    } else {
                        throw new IllegalArgumentException(String.format("setShowActionsInCompactView: action %d out of bounds (max %d)", Integer.valueOf(i), Integer.valueOf(size - 1)));
                    }
                }
            }
            if (this.f4877g) {
                a.setViewVisibility(C0506R.C0509id.end_padder, 8);
                a.setViewVisibility(C0506R.C0509id.cancel_action, 0);
                a.setOnClickPendingIntent(C0506R.C0509id.cancel_action, this.f4878h);
                a.setInt(C0506R.C0509id.cancel_action, "setAlpha", this.f3114a.f3075a.getResources().getInteger(C0506R.integer.cancel_button_image_alpha));
            } else {
                a.setViewVisibility(C0506R.C0509id.end_padder, 0);
                a.setViewVisibility(C0506R.C0509id.cancel_action, 8);
            }
            return a;
        }

        /* renamed from: e */
        public int mo38005e() {
            return C0506R.C0510layout.notification_template_media;
        }

        /* renamed from: c */
        public RemoteViews m38008c() {
            int min = Math.min(this.f3114a.f3076b.size(), 5);
            RemoteViews a = m40220a(false, mo38013a(min), false);
            a.removeAllViews(C0506R.C0509id.media_actions);
            if (min > 0) {
                for (int i = 0; i < min; i++) {
                    a.addView(C0506R.C0509id.media_actions, m38010a(this.f3114a.f3076b.get(i)));
                }
            }
            if (this.f4877g) {
                a.setViewVisibility(C0506R.C0509id.cancel_action, 0);
                a.setInt(C0506R.C0509id.cancel_action, "setAlpha", this.f3114a.f3075a.getResources().getInteger(C0506R.integer.cancel_button_image_alpha));
                a.setOnClickPendingIntent(C0506R.C0509id.cancel_action, this.f4878h);
            } else {
                a.setViewVisibility(C0506R.C0509id.cancel_action, 8);
            }
            return a;
        }

        /* renamed from: a */
        public Notification.MediaStyle m38012a(Notification.MediaStyle mediaStyle) {
            int[] iArr = this.f4875e;
            if (iArr != null) {
                mediaStyle.setShowActionsInCompactView(iArr);
            }
            MediaSessionCompat.Token token = this.f4876f;
            if (token != null) {
                mediaStyle.setMediaSession((MediaSession.Token) token.getToken());
            }
            return mediaStyle;
        }

        /* renamed from: a */
        public final RemoteViews m38010a(NotificationCompat.Action action) {
            boolean z = action.m40292a() == null;
            RemoteViews remoteViews = new RemoteViews(this.f3114a.f3075a.getPackageName(), C0506R.C0510layout.notification_media_action);
            remoteViews.setImageViewResource(C0506R.C0509id.action0, action.m40288e());
            if (!z) {
                remoteViews.setOnClickPendingIntent(C0506R.C0509id.action0, action.m40292a());
            }
            if (Build.VERSION.SDK_INT >= 15) {
                remoteViews.setContentDescription(C0506R.C0509id.action0, action.m40283j());
            }
            return remoteViews;
        }

        /* renamed from: a */
        public int mo38013a(int i) {
            if (i <= 3) {
                return C0506R.C0510layout.notification_template_big_media_narrow;
            }
            return C0506R.C0510layout.notification_template_big_media;
        }
    }

    /* loaded from: classes.dex */
    public static class DecoratedMediaCustomViewStyle extends MediaStyle {
        @Override // androidx.media.app.NotificationCompat.MediaStyle, androidx.core.app.NotificationCompat.Style
        /* renamed from: a */
        public void mo38011a(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                notificationBuilderWithBuilderAccessor.mo40218a().setStyle(m38012a(new Notification.DecoratedMediaCustomViewStyle()));
            } else {
                super.mo38011a(notificationBuilderWithBuilderAccessor);
            }
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle, androidx.core.app.NotificationCompat.Style
        /* renamed from: b */
        public RemoteViews mo38009b(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            RemoteViews remoteViews;
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            if (this.f3114a.m40259b() != null) {
                remoteViews = this.f3114a.m40259b();
            } else {
                remoteViews = this.f3114a.m40253d();
            }
            if (remoteViews == null) {
                return null;
            }
            RemoteViews c = m38008c();
            m40223a(c, remoteViews);
            if (Build.VERSION.SDK_INT >= 21) {
                m38015b(c);
            }
            return c;
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle, androidx.core.app.NotificationCompat.Style
        /* renamed from: c */
        public RemoteViews mo38007c(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            boolean z = true;
            boolean z2 = this.f3114a.m40253d() != null;
            if (Build.VERSION.SDK_INT >= 21) {
                if (!z2 && this.f3114a.m40259b() == null) {
                    z = false;
                }
                if (z) {
                    RemoteViews d = m38006d();
                    if (z2) {
                        m40223a(d, this.f3114a.m40253d());
                    }
                    m38015b(d);
                    return d;
                }
            } else {
                RemoteViews d2 = m38006d();
                if (z2) {
                    m40223a(d2, this.f3114a.m40253d());
                    return d2;
                }
            }
            return null;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* renamed from: d */
        public RemoteViews mo38014d(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            RemoteViews remoteViews;
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            if (this.f3114a.m40250f() != null) {
                remoteViews = this.f3114a.m40250f();
            } else {
                remoteViews = this.f3114a.m40253d();
            }
            if (remoteViews == null) {
                return null;
            }
            RemoteViews c = m38008c();
            m40223a(c, remoteViews);
            if (Build.VERSION.SDK_INT >= 21) {
                m38015b(c);
            }
            return c;
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle
        /* renamed from: e */
        public int mo38005e() {
            if (this.f3114a.m40253d() != null) {
                return C0506R.C0510layout.notification_template_media_custom;
            }
            return super.mo38005e();
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle
        /* renamed from: a */
        public int mo38013a(int i) {
            if (i <= 3) {
                return C0506R.C0510layout.notification_template_big_media_narrow_custom;
            }
            return C0506R.C0510layout.notification_template_big_media_custom;
        }

        /* renamed from: b */
        public final void m38015b(RemoteViews remoteViews) {
            int i;
            if (this.f3114a.m40255c() != 0) {
                i = this.f3114a.m40255c();
            } else {
                i = this.f3114a.f3075a.getResources().getColor(C0506R.C0507color.notification_material_background_media_default_color);
            }
            remoteViews.setInt(C0506R.C0509id.status_bar_latest_event_content, "setBackgroundColor", i);
        }
    }
}
