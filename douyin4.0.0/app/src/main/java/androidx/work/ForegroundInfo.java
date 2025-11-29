package androidx.work;

import android.app.Notification;
import androidx.annotation.NonNull;

/* renamed from: androidx.work.f */
/* loaded from: classes.dex */
public final class ForegroundInfo {

    /* renamed from: a */
    private final int f9490a;

    /* renamed from: b */
    private final int f9491b;

    /* renamed from: c */
    private final Notification f9492c;

    public ForegroundInfo(int i, @NonNull Notification notification) {
        this(i, notification, 0);
    }

    public ForegroundInfo(int i, @NonNull Notification notification, int i2) {
        this.f9490a = i;
        this.f9492c = notification;
        this.f9491b = i2;
    }

    /* renamed from: a */
    public int m34865a() {
        return this.f9490a;
    }

    /* renamed from: b */
    public int m34864b() {
        return this.f9491b;
    }

    @NonNull
    /* renamed from: c */
    public Notification m34863c() {
        return this.f9492c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ForegroundInfo fVar = (ForegroundInfo) obj;
        if (this.f9490a == fVar.f9490a && this.f9491b == fVar.f9491b) {
            return this.f9492c.equals(fVar.f9492c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f9490a * 31) + this.f9491b) * 31) + this.f9492c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f9490a + ", mForegroundServiceType=" + this.f9491b + ", mNotification=" + this.f9492c + '}';
    }
}
