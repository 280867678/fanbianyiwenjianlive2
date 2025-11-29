package p067e.slzhibo.library.ui.view.widget.pop.util.animation;

import android.support.annotation.NonNull;
import android.util.SparseArray;

/* renamed from: e.t.a.h.f.k.y.c.d.a */
/* loaded from: classes2.dex */
public abstract class AnimationApi<T> {

    /* renamed from: a */
    public SparseArray<BaseAnimationConfig> f19999a;

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public T m1669a(@NonNull ScaleConfig dVar) {
        m1670a((BaseAnimationConfig) dVar);
        return this;
    }

    /* renamed from: a */
    public void m1670a(@NonNull BaseAnimationConfig cVar) {
        if (this.f19999a == null) {
            this.f19999a = new SparseArray<>();
        }
        this.f19999a.delete(cVar.m1657b());
        this.f19999a.append(cVar.m1657b(), cVar);
    }
}
