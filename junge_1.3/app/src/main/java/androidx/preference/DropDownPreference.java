package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ArrayAdapter;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class DropDownPreference extends ListPreference {
    public final Context u;
    public final ArrayAdapter v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DropDownPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.dropdownPreferenceStyle, 0);
        this.u = context;
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, 17367049);
        this.v = arrayAdapter;
        arrayAdapter.clear();
        CharSequence[] charSequenceArr = this.q;
        if (charSequenceArr != null) {
            for (CharSequence charSequence : charSequenceArr) {
                this.v.add(charSequence.toString());
            }
        }
    }

    @Override // androidx.preference.Preference
    public void c() {
        ArrayAdapter arrayAdapter = this.v;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }
}
