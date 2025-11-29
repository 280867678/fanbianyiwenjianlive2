package androidx.vectordrawable.p058a.p059a;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* renamed from: androidx.vectordrawable.a.a.b */
/* loaded from: classes.dex */
public interface Animatable2Compat extends Animatable {
    /* renamed from: a */
    void mo24594a();

    /* renamed from: a */
    void mo24592a(@NonNull AbstractC1043a aVar);

    /* renamed from: b */
    boolean mo24588b(@NonNull AbstractC1043a aVar);

    /* compiled from: Animatable2Compat.java */
    /* renamed from: androidx.vectordrawable.a.a.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1043a {

        /* renamed from: a */
        Animatable2.AnimationCallback f7593a;

        /* renamed from: a */
        public void m31387a(Drawable drawable) {
        }

        /* renamed from: b */
        public void m31386b(Drawable drawable) {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @RequiresApi(23)
        /* renamed from: a */
        public Animatable2.AnimationCallback m31388a() {
            if (this.f7593a == null) {
                this.f7593a = new Animatable2.AnimationCallback() { // from class: androidx.vectordrawable.a.a.b.a.1
                    @Override // android.graphics.drawable.Animatable2.AnimationCallback
                    public void onAnimationStart(Drawable drawable) {
                        AbstractC1043a.this.m31387a(drawable);
                    }

                    @Override // android.graphics.drawable.Animatable2.AnimationCallback
                    public void onAnimationEnd(Drawable drawable) {
                        AbstractC1043a.this.m31386b(drawable);
                    }
                };
            }
            return this.f7593a;
        }
    }
}
