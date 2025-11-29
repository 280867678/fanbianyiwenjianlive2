package androidx.preference;

import android.content.res.TypedArray;
import android.text.TextUtils;
import androidx.preference.Preference;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class EditTextPreference extends DialogPreference {

    /* loaded from: classes.dex */
    public static final class a implements Preference.a<EditTextPreference> {

        /* renamed from: a  reason: collision with root package name */
        public static a f1791a;

        @Override // androidx.preference.Preference.a
        public CharSequence a(EditTextPreference editTextPreference) {
            EditTextPreference editTextPreference2 = editTextPreference;
            if (TextUtils.isEmpty(null)) {
                return editTextPreference2.f1793b.getString(R.string.not_set);
            }
            return null;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public EditTextPreference(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            r0 = 2130968841(0x7f040109, float:1.7546347E38)
            r1 = 16842898(0x1010092, float:2.3693967E-38)
            int r0 = a.h.c.b.g.a(r4, r0, r1)
            r1 = 0
            r3.<init>(r4, r5, r0, r1)
            int[] r2 = a.q.a.f1242c
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r2, r0, r1)
            boolean r5 = a.h.c.b.g.b(r4, r1, r1, r1)
            if (r5 == 0) goto L_0x0029
            androidx.preference.EditTextPreference$a r5 = androidx.preference.EditTextPreference.a.f1791a
            if (r5 != 0) goto L_0x0025
            androidx.preference.EditTextPreference$a r5 = new androidx.preference.EditTextPreference$a
            r5.<init>()
            androidx.preference.EditTextPreference.a.f1791a = r5
        L_0x0025:
            androidx.preference.EditTextPreference$a r5 = androidx.preference.EditTextPreference.a.f1791a
            r3.o = r5
        L_0x0029:
            r4.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.preference.EditTextPreference.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    @Override // androidx.preference.Preference
    public Object d(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }
}
