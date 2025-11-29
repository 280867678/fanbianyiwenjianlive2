package p067e.slzhibo.library.ui.view.widget.pop.util.animation;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;

/* renamed from: e.t.a.h.f.k.y.c.d.b */
/* loaded from: classes2.dex */
public class AnimationHelper {

    /* compiled from: AnimationHelper.java */
    /* renamed from: e.t.a.h.f.k.y.c.d.b$a */
    /* loaded from: classes2.dex */
    public static class C5955a extends AnimationApi<C5955a> {
        /* renamed from: a */
        public Animation m1667a() {
            return m1666a((AbstractC5956b) null);
        }

        /* renamed from: b */
        public Animation m1665b() {
            return m1664b(null);
        }

        /* renamed from: a */
        public Animation m1666a(@Nullable AbstractC5956b bVar) {
            AnimationSet animationSet = new AnimationSet(false);
            if (this.f19999a != null) {
                for (int i = 0; i < this.f19999a.size(); i++) {
                    Animation a = this.f19999a.valueAt(i).m1658a(true);
                    if (a.isFillEnabled()) {
                        animationSet.setFillEnabled(true);
                    }
                    if (a.getFillBefore()) {
                        animationSet.setFillBefore(true);
                    }
                    if (a.getFillAfter()) {
                        animationSet.setFillAfter(true);
                    }
                    if (bVar != null) {
                        bVar.m1663a(a);
                    }
                    animationSet.addAnimation(a);
                }
                if (bVar != null) {
                    bVar.m1662a(animationSet);
                }
            }
            return animationSet;
        }

        /* renamed from: b */
        public Animation m1664b(@Nullable AbstractC5956b bVar) {
            AnimationSet animationSet = new AnimationSet(false);
            if (this.f19999a != null) {
                for (int i = 0; i < this.f19999a.size(); i++) {
                    Animation a = this.f19999a.valueAt(i).m1658a(false);
                    if (a.isFillEnabled()) {
                        animationSet.setFillEnabled(true);
                    }
                    if (a.getFillBefore()) {
                        animationSet.setFillBefore(true);
                    }
                    if (a.getFillAfter()) {
                        animationSet.setFillAfter(true);
                    }
                    if (bVar != null) {
                        bVar.m1663a(a);
                    }
                    animationSet.addAnimation(a);
                }
                if (bVar != null) {
                    bVar.m1662a(animationSet);
                }
            }
            return animationSet;
        }
    }

    /* compiled from: AnimationHelper.java */
    /* renamed from: e.t.a.h.f.k.y.c.d.b$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC5956b {
        /* renamed from: a */
        public abstract void m1663a(@NonNull Animation animation);

        /* renamed from: a */
        public abstract void m1662a(@NonNull AnimationSet animationSet);
    }

    /* renamed from: a */
    public static C5955a m1668a() {
        return new C5955a();
    }
}
