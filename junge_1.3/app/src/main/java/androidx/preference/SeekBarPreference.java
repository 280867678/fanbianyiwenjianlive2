package androidx.preference;

import a.q.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class SeekBarPreference extends Preference {
    public int p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarPreferenceStyle, 0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.i, R.attr.seekBarPreferenceStyle, 0);
        this.p = obtainStyledAttributes.getInt(3, 0);
        int i = obtainStyledAttributes.getInt(1, 100);
        int i2 = this.p;
        i = i < i2 ? i2 : i;
        if (i != this.q) {
            this.q = i;
        }
        int i3 = obtainStyledAttributes.getInt(4, 0);
        if (i3 != this.r) {
            this.r = Math.min(this.q - this.p, Math.abs(i3));
        }
        this.s = obtainStyledAttributes.getBoolean(2, true);
        obtainStyledAttributes.getBoolean(5, false);
        this.t = obtainStyledAttributes.getBoolean(6, false);
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public Object d(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInt(i, 0));
    }
}
