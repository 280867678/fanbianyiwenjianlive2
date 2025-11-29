package androidx.vectordrawable.a.a;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* compiled from: Animatable2Compat.java */
/* loaded from: classes.dex */
public interface b extends Animatable {

    /* compiled from: Animatable2Compat.java */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        Animatable2.AnimationCallback f2080a;

        /* compiled from: Animatable2Compat.java */
        /* renamed from: androidx.vectordrawable.a.a.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0062a extends Animatable2.AnimationCallback {
            C0062a() {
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
        @RequiresApi(23)
        public Animatable2.AnimationCallback a() {
            if (this.f2080a == null) {
                this.f2080a = new C0062a();
            }
            return this.f2080a;
        }

        public void a(Drawable drawable) {
        }

        public void b(Drawable drawable) {
        }
    }

    void a();

    void a(@NonNull a aVar);

    boolean b(@NonNull a aVar);
}
