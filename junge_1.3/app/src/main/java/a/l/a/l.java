package a.l.a;

import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public class l implements Animation.AnimationListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1044a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Fragment f1045b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k f1046c;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (l.this.f1045b.f() != null) {
                l.this.f1045b.T(null);
                l lVar = l.this;
                k kVar = lVar.f1046c;
                Fragment fragment = lVar.f1045b;
                kVar.e0(fragment, fragment.u(), 0, 0, false);
            }
        }
    }

    public l(k kVar, ViewGroup viewGroup, Fragment fragment) {
        this.f1046c = kVar;
        this.f1044a = viewGroup;
        this.f1045b = fragment;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f1044a.post(new a());
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
