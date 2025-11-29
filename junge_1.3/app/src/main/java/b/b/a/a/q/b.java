package b.b.a.a.q;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import b.b.a.a.q.d;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* loaded from: classes.dex */
public class b extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2212a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f2213b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ d.f f2214c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ d f2215d;

    public b(d dVar, boolean z, d.f fVar) {
        this.f2215d = dVar;
        this.f2213b = z;
        this.f2214c = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f2212a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        d dVar = this.f2215d;
        dVar.o = 0;
        dVar.j = null;
        if (!this.f2212a) {
            FloatingActionButton floatingActionButton = dVar.s;
            boolean z = this.f2213b;
            floatingActionButton.b(z ? 8 : 4, z);
            d.f fVar = this.f2214c;
            if (fVar != null) {
                a aVar = (a) fVar;
                aVar.f2210a.a(aVar.f2211b);
            }
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f2215d.s.b(0, this.f2213b);
        d dVar = this.f2215d;
        dVar.o = 1;
        dVar.j = animator;
        this.f2212a = false;
    }
}
