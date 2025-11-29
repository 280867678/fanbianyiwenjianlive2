package androidx.dynamicanimation.animation;

import android.util.FloatProperty;

/* loaded from: classes.dex */
public abstract class FloatPropertyCompat<T> {

    /* renamed from: a */
    public final String f4010a;

    /* renamed from: androidx.dynamicanimation.animation.FloatPropertyCompat$1 */
    /* loaded from: classes.dex */
    public final class C03481 extends FloatPropertyCompat<T> {

        /* renamed from: b */
        public final /* synthetic */ FloatProperty f4011b;

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a */
        public float mo20342a(T t) {
            return ((Float) this.f4011b.get((Object) t)).floatValue();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a */
        public void mo20341a(T t, float f) {
            this.f4011b.setValue(t, f);
        }
    }

    public FloatPropertyCompat(String str) {
        this.f4010a = str;
    }

    /* renamed from: a */
    public abstract float mo20342a(T t);

    /* renamed from: a */
    public abstract void mo20341a(T t, float f);
}
