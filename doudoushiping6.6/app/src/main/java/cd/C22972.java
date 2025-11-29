package cd;

import android.content.Context;
import android.widget.ArrayAdapter;

/* renamed from: cd.̗̙̗̙̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22972 extends ArrayAdapter<CharSequence> {
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    public C22972(Context context, int i, int i2, CharSequence[] charSequenceArr) {
        super(context, i, i2, charSequenceArr);
    }
}
