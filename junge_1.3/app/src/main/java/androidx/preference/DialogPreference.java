package androidx.preference;

import a.h.c.b.g;
import a.q.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public abstract class DialogPreference extends Preference {
    public CharSequence p;

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g.a(context, R.attr.dialogPreferenceStyle, 16842897), 0);
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f1241b, i, i2);
        String f2 = g.f(obtainStyledAttributes, 9, 0);
        this.p = f2;
        if (f2 == null) {
            this.p = this.f1795d;
        }
        if (obtainStyledAttributes.getString(8) == null) {
            obtainStyledAttributes.getString(1);
        }
        if (obtainStyledAttributes.getDrawable(6) == null) {
            obtainStyledAttributes.getDrawable(2);
        }
        if (obtainStyledAttributes.getString(11) == null) {
            obtainStyledAttributes.getString(3);
        }
        if (obtainStyledAttributes.getString(10) == null) {
            obtainStyledAttributes.getString(4);
        }
        obtainStyledAttributes.getResourceId(7, obtainStyledAttributes.getResourceId(5, 0));
        obtainStyledAttributes.recycle();
    }
}
