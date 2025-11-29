package androidx.preference;

import a.h.c.b.g;
import android.content.Context;
import android.util.AttributeSet;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, g.a(context, R.attr.preferenceCategoryStyle, 16842892), 0);
    }

    @Override // androidx.preference.Preference
    public boolean b() {
        return false;
    }
}
