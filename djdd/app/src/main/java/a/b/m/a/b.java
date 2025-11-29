package a.b.m.a;

import a.b.a.g0;
import a.b.a.l0;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* compiled from: Animatable2Compat.java */
/* loaded from: classes.dex */
public interface b extends Animatable {

    /* compiled from: Animatable2Compat.java */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        Animatable2.AnimationCallback f216a;

        /* compiled from: Animatable2Compat.java */
        /* renamed from: a.b.m.a.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0011a extends Animatable2.AnimationCallback {
            C0011a() {
            }

            @Override // android.graphics.drawable.Animatable2.AnimationCallback
            public void onAnimationEnd(Drawable drawable) {
                a.this.a(drawable);
            }

            @Override // android.graphics.drawable.Animatable2.AnimationCallback
            public void onAnimationStart(Drawable drawable) {
                a.this.b(drawable);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @l0(23)
        public Animatable2.AnimationCallback a() {
            if (this.f216a == null) {
                this.f216a = new C0011a();
            }
            return this.f216a;
        }

        public void a(Drawable drawable) {
        }

        public void b(Drawable drawable) {
        }
    }

    void a();

    void a(@g0 a aVar);

    boolean b(@g0 a aVar);
}
