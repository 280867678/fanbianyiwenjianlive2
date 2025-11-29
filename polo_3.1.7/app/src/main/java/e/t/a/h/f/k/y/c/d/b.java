package e.t.a.h.f.k.y.c.d;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;

/* compiled from: AnimationHelper.java */
/* loaded from: classes2.dex */
public class b {

    /* compiled from: AnimationHelper.java */
    /* loaded from: classes2.dex */
    public static class a extends e.t.a.h.f.k.y.c.d.a<a> {
        public Animation a() {
            return a((AbstractC0161b) null);
        }

        public Animation b() {
            return b(null);
        }

        public Animation a(@Nullable AbstractC0161b bVar) {
            AnimationSet animationSet = new AnimationSet(false);
            if (this.f13809a != null) {
                for (int i2 = 0; i2 < this.f13809a.size(); i2++) {
                    Animation a2 = this.f13809a.valueAt(i2).a(true);
                    if (a2.isFillEnabled()) {
                        animationSet.setFillEnabled(true);
                    }
                    if (a2.getFillBefore()) {
                        animationSet.setFillBefore(true);
                    }
                    if (a2.getFillAfter()) {
                        animationSet.setFillAfter(true);
                    }
                    if (bVar != null) {
                        bVar.a(a2);
                    }
                    animationSet.addAnimation(a2);
                }
                if (bVar != null) {
                    bVar.a(animationSet);
                }
            }
            return animationSet;
        }

        public Animation b(@Nullable AbstractC0161b bVar) {
            AnimationSet animationSet = new AnimationSet(false);
            if (this.f13809a != null) {
                for (int i2 = 0; i2 < this.f13809a.size(); i2++) {
                    Animation a2 = this.f13809a.valueAt(i2).a(false);
                    if (a2.isFillEnabled()) {
                        animationSet.setFillEnabled(true);
                    }
                    if (a2.getFillBefore()) {
                        animationSet.setFillBefore(true);
                    }
                    if (a2.getFillAfter()) {
                        animationSet.setFillAfter(true);
                    }
                    if (bVar != null) {
                        bVar.a(a2);
                    }
                    animationSet.addAnimation(a2);
                }
                if (bVar != null) {
                    bVar.a(animationSet);
                }
            }
            return animationSet;
        }
    }

    /* compiled from: AnimationHelper.java */
    /* renamed from: e.t.a.h.f.k.y.c.d.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC0161b {
        public abstract void a(@NonNull Animation animation);

        public abstract void a(@NonNull AnimationSet animationSet);
    }

    public static a a() {
        return new a();
    }
}
