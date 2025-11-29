package androidx.preference;

import a.h.c.b.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import androidx.preference.Preference;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class ListPreference extends DialogPreference {
    public CharSequence[] q;
    public CharSequence[] r;
    public String s;
    public String t;

    /* loaded from: classes.dex */
    public static final class a implements Preference.a<ListPreference> {

        /* renamed from: a  reason: collision with root package name */
        public static a f1792a;

        @Override // androidx.preference.Preference.a
        public CharSequence a(ListPreference listPreference) {
            ListPreference listPreference2 = listPreference;
            return TextUtils.isEmpty(listPreference2.f()) ? listPreference2.f1793b.getString(R.string.not_set) : listPreference2.f();
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g.a(context, R.attr.dialogPreferenceStyle, 16842897), 0);
    }

    @Override // androidx.preference.Preference
    public CharSequence a() {
        Preference.a aVar = this.o;
        if (aVar != null) {
            return aVar.a(this);
        }
        CharSequence f2 = f();
        CharSequence a2 = super.a();
        String str = this.t;
        if (str == null) {
            return a2;
        }
        Object[] objArr = new Object[1];
        if (f2 == null) {
            f2 = "";
        }
        objArr[0] = f2;
        String format = String.format(str, objArr);
        if (TextUtils.equals(format, a2)) {
            return a2;
        }
        Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
        return format;
    }

    @Override // androidx.preference.Preference
    public Object d(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    public CharSequence f() {
        CharSequence[] charSequenceArr;
        CharSequence[] charSequenceArr2;
        String str = this.s;
        int i = -1;
        if (str != null && (charSequenceArr2 = this.r) != null) {
            int length = charSequenceArr2.length - 1;
            while (true) {
                if (length < 0) {
                    break;
                } else if (this.r[length].equals(str)) {
                    i = length;
                    break;
                } else {
                    length--;
                }
            }
        }
        if (i < 0 || (charSequenceArr = this.q) == null) {
            return null;
        }
        return charSequenceArr[i];
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.q.a.f1243d, i, i2);
        this.q = g.g(obtainStyledAttributes, 2, 0);
        CharSequence[] textArray = obtainStyledAttributes.getTextArray(3);
        this.r = textArray == null ? obtainStyledAttributes.getTextArray(1) : textArray;
        if (obtainStyledAttributes.getBoolean(4, obtainStyledAttributes.getBoolean(4, false))) {
            if (a.f1792a == null) {
                a.f1792a = new a();
            }
            this.o = a.f1792a;
            c();
        }
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, a.q.a.f1245f, i, i2);
        this.t = g.f(obtainStyledAttributes2, 33, 7);
        obtainStyledAttributes2.recycle();
    }
}
