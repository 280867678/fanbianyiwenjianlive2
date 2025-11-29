package androidx.vectordrawable.p060a.p061a;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* renamed from: androidx.vectordrawable.a.a.b */
/* loaded from: classes.dex */
public interface Animatable2Compat extends Animatable {
    /* renamed from: a */
    void mo27727a();

    /* renamed from: a */
    void mo27725a(@NonNull AbstractC1204a aVar);

    /* renamed from: b */
    boolean mo27721b(@NonNull AbstractC1204a aVar);

    /* compiled from: Animatable2Compat.java */
    /* renamed from: androidx.vectordrawable.a.a.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1204a {

        /* renamed from: a */
        Animatable2.AnimationCallback f8979a;

        /* renamed from: a */
        public void m35373a(Drawable drawable) {
        }

        /* renamed from: b */
        public void m35372b(Drawable drawable) {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @RequiresApi(23)
        /* renamed from: a */
        public Animatable2.AnimationCallback m35374a() {
            if (this.f8979a == null) {
                this.f8979a = new Animatable2.AnimationCallback() { // from class: androidx.vectordrawable.a.a.b.a.1
                    @Override // android.graphics.drawable.Animatable2.AnimationCallback
                    public void onAnimationStart(Drawable drawable) {
                        AbstractC1204a.this.m35373a(drawable);
                    }

                    @Override // android.graphics.drawable.Animatable2.AnimationCallback
                    public void onAnimationEnd(Drawable drawable) {
                        AbstractC1204a.this.m35372b(drawable);
                    }
                };
            }
            return this.f8979a;
        }
    }
}
