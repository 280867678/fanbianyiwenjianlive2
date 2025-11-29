package tencent.p768y0;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import tencent.p458o0.OneShotPreDrawListener;

/* compiled from: FragmentAnim.java */
/* renamed from: tencent.y0.u */
/* loaded from: classes.dex */
public class RunnableC6920u extends AnimationSet implements Runnable {

    /* renamed from: a */
    public final ViewGroup f26126a;

    /* renamed from: b */
    public final View f26127b;

    /* renamed from: c */
    public boolean f26128c;

    /* renamed from: d */
    public boolean f26129d;

    /* renamed from: e */
    public boolean f26130e = true;

    public RunnableC6920u(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f26126a = viewGroup;
        this.f26127b = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public boolean getTransformation(long j, Transformation transformation) {
        this.f26130e = true;
        if (this.f26128c) {
            return !this.f26129d;
        }
        if (!super.getTransformation(j, transformation)) {
            this.f26128c = true;
            OneShotPreDrawListener.m6540a(this.f26126a, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f26128c || !this.f26130e) {
            this.f26126a.endViewTransition(this.f26127b);
            this.f26129d = true;
            return;
        }
        this.f26130e = false;
        this.f26126a.post(this);
    }

    @Override // android.view.animation.Animation
    public boolean getTransformation(long j, Transformation transformation, float f) {
        this.f26130e = true;
        if (this.f26128c) {
            return !this.f26129d;
        }
        if (!super.getTransformation(j, transformation, f)) {
            this.f26128c = true;
            OneShotPreDrawListener.m6540a(this.f26126a, this);
        }
        return true;
    }
}
