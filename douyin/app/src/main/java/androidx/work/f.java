package androidx.work;

import android.app.Notification;
import androidx.annotation.NonNull;

/* compiled from: ForegroundInfo.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final int f2190a;

    /* renamed from: b  reason: collision with root package name */
    private final int f2191b;

    /* renamed from: c  reason: collision with root package name */
    private final Notification f2192c;

    public f(int i, @NonNull Notification notification) {
        this(i, notification, 0);
    }

    public int a() {
        return this.f2191b;
    }

    @NonNull
    public Notification b() {
        return this.f2192c;
    }

    public int c() {
        return this.f2190a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f2190a == fVar.f2190a && this.f2191b == fVar.f2191b) {
            return this.f2192c.equals(fVar.f2192c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f2190a * 31) + this.f2191b) * 31) + this.f2192c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f2190a + ", mForegroundServiceType=" + this.f2191b + ", mNotification=" + this.f2192c + '}';
    }

    public f(int i, @NonNull Notification notification, int i2) {
        this.f2190a = i;
        this.f2192c = notification;
        this.f2191b = i2;
    }
}
