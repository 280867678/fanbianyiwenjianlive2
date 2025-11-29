package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public abstract class TwoStatePreference extends Preference {
    public boolean p;
    public CharSequence q;
    public CharSequence r;
    public boolean s;
    public boolean t;

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // androidx.preference.Preference
    public Object d(TypedArray typedArray, int i) {
        return Boolean.valueOf(typedArray.getBoolean(i, false));
    }

    @Override // androidx.preference.Preference
    public boolean e() {
        return (this.t ? this.p : !this.p) || super.e();
    }

    public void f(boolean z) {
        boolean z2 = this.p != z;
        if (z2 || !this.s) {
            this.p = z;
            this.s = true;
            if (z2) {
                e();
            }
        }
    }
}
