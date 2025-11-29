package pl.droidsonroids.gif;

import a.b.a.g0;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: MultiCallback.java */
/* loaded from: classes.dex */
public class o implements Drawable.Callback {

    /* renamed from: a  reason: collision with root package name */
    private final CopyOnWriteArrayList<a> f13220a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f13221b;

    /* compiled from: MultiCallback.java */
    /* loaded from: classes.dex */
    static final class a extends WeakReference<Drawable.Callback> {
        a(Drawable.Callback callback) {
            super(callback);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && a.class == obj.getClass() && get() == ((a) obj).get();
        }

        public int hashCode() {
            Drawable.Callback callback = get();
            if (callback != null) {
                return callback.hashCode();
            }
            return 0;
        }
    }

    public o() {
        this(false);
    }

    public void a(Drawable.Callback callback) {
        for (int i2 = 0; i2 < this.f13220a.size(); i2++) {
            a aVar = this.f13220a.get(i2);
            if (aVar.get() == null) {
                this.f13220a.remove(aVar);
            }
        }
        this.f13220a.addIfAbsent(new a(callback));
    }

    public void b(Drawable.Callback callback) {
        for (int i2 = 0; i2 < this.f13220a.size(); i2++) {
            a aVar = this.f13220a.get(i2);
            Drawable.Callback callback2 = aVar.get();
            if (callback2 == null || callback2 == callback) {
                this.f13220a.remove(aVar);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@g0 Drawable drawable) {
        for (int i2 = 0; i2 < this.f13220a.size(); i2++) {
            a aVar = this.f13220a.get(i2);
            Drawable.Callback callback = aVar.get();
            if (callback == null) {
                this.f13220a.remove(aVar);
            } else if (!this.f13221b || !(callback instanceof View)) {
                callback.invalidateDrawable(drawable);
            } else {
                ((View) callback).invalidate();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@g0 Drawable drawable, @g0 Runnable runnable, long j2) {
        for (int i2 = 0; i2 < this.f13220a.size(); i2++) {
            a aVar = this.f13220a.get(i2);
            Drawable.Callback callback = aVar.get();
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j2);
            } else {
                this.f13220a.remove(aVar);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@g0 Drawable drawable, @g0 Runnable runnable) {
        for (int i2 = 0; i2 < this.f13220a.size(); i2++) {
            a aVar = this.f13220a.get(i2);
            Drawable.Callback callback = aVar.get();
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            } else {
                this.f13220a.remove(aVar);
            }
        }
    }

    public o(boolean z) {
        this.f13220a = new CopyOnWriteArrayList<>();
        this.f13221b = z;
    }
}
