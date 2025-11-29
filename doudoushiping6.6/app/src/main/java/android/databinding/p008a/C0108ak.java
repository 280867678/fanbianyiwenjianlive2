package android.databinding.p008a;

import android.animation.LayoutTransition;
import android.annotation.TargetApi;
import android.databinding.AbstractC0170d;
import android.databinding.AbstractC0173g;
import android.databinding.AbstractC0174h;
import android.support.annotation.RestrictTo;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

@AbstractC0174h(m72308a = {@AbstractC0173g(m72311a = ViewGroup.class, m72310b = "android:alwaysDrawnWithCache", m72309c = "setAlwaysDrawnWithCacheEnabled"), @AbstractC0173g(m72311a = ViewGroup.class, m72310b = "android:animationCache", m72309c = "setAnimationCacheEnabled"), @AbstractC0173g(m72311a = ViewGroup.class, m72310b = "android:splitMotionEvents", m72309c = "setMotionEventSplittingEnabled")})
@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.ak */
/* loaded from: classes3.dex */
public class C0108ak {

    /* renamed from: android.databinding.a.ak$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0111a {
        /* renamed from: a */
        void m72371a(Animation animation);
    }

    /* renamed from: android.databinding.a.ak$b */
    /* loaded from: classes3.dex */
    public interface AbstractC0112b {
        /* renamed from: a */
        void m72370a(Animation animation);
    }

    /* renamed from: android.databinding.a.ak$c */
    /* loaded from: classes3.dex */
    public interface AbstractC0113c {
        /* renamed from: a */
        void m72369a(Animation animation);
    }

    /* renamed from: android.databinding.a.ak$d */
    /* loaded from: classes3.dex */
    public interface AbstractC0114d {
        /* renamed from: a */
        void m72368a(View view, View view2);
    }

    /* renamed from: android.databinding.a.ak$e */
    /* loaded from: classes3.dex */
    public interface AbstractC0115e {
        /* renamed from: a */
        void m72367a(View view, View view2);
    }

    @AbstractC0170d(m72314a = {"android:animateLayoutChanges"})
    @TargetApi(11)
    /* renamed from: a */
    public static void m72372a(ViewGroup viewGroup, boolean z) {
        if (z) {
            viewGroup.setLayoutTransition(new LayoutTransition());
        } else {
            viewGroup.setLayoutTransition(null);
        }
    }

    @AbstractC0170d(m72314a = {"android:onChildViewAdded", "android:onChildViewRemoved"}, m72313b = false)
    /* renamed from: a */
    public static void m72373a(ViewGroup viewGroup, final AbstractC0114d dVar, final AbstractC0115e eVar) {
        if (dVar == null && eVar == null) {
            viewGroup.setOnHierarchyChangeListener(null);
        } else {
            viewGroup.setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: android.databinding.a.ak.1
                @Override // android.view.ViewGroup.OnHierarchyChangeListener
                public void onChildViewAdded(View view, View view2) {
                    AbstractC0114d dVar2 = AbstractC0114d.this;
                    if (dVar2 != null) {
                        dVar2.m72368a(view, view2);
                    }
                }

                @Override // android.view.ViewGroup.OnHierarchyChangeListener
                public void onChildViewRemoved(View view, View view2) {
                    AbstractC0115e eVar2 = eVar;
                    if (eVar2 != null) {
                        eVar2.m72367a(view, view2);
                    }
                }
            });
        }
    }

    @AbstractC0170d(m72314a = {"android:onAnimationStart", "android:onAnimationEnd", "android:onAnimationRepeat"}, m72313b = false)
    /* renamed from: a */
    public static void m72374a(ViewGroup viewGroup, final AbstractC0113c cVar, final AbstractC0111a aVar, final AbstractC0112b bVar) {
        if (cVar == null && aVar == null && bVar == null) {
            viewGroup.setLayoutAnimationListener(null);
        } else {
            viewGroup.setLayoutAnimationListener(new Animation.AnimationListener() { // from class: android.databinding.a.ak.2
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    AbstractC0113c cVar2 = AbstractC0113c.this;
                    if (cVar2 != null) {
                        cVar2.m72369a(animation);
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    AbstractC0111a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.m72371a(animation);
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                    AbstractC0112b bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.m72370a(animation);
                    }
                }
            });
        }
    }
}
