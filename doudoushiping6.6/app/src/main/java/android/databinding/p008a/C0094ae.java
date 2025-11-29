package android.databinding.p008a;

import android.databinding.AbstractC0170d;
import android.support.annotation.RestrictTo;
import android.util.SparseBooleanArray;
import android.widget.TableLayout;
import java.util.regex.Pattern;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.ae */
/* loaded from: classes3.dex */
public class C0094ae {

    /* renamed from: a */
    private static Pattern f136a = Pattern.compile("\\s*,\\s*");

    /* renamed from: b */
    private static final int f137b = 20;

    @AbstractC0170d(m72314a = {"android:collapseColumns"})
    /* renamed from: a */
    public static void m72433a(TableLayout tableLayout, CharSequence charSequence) {
        SparseBooleanArray a = m72432a(charSequence);
        for (int i = 0; i < 20; i++) {
            boolean z = a.get(i, false);
            if (z != tableLayout.isColumnCollapsed(i)) {
                tableLayout.setColumnCollapsed(i, z);
            }
        }
    }

    @AbstractC0170d(m72314a = {"android:shrinkColumns"})
    /* renamed from: b */
    public static void m72431b(TableLayout tableLayout, CharSequence charSequence) {
        if (charSequence == null || charSequence.length() <= 0 || charSequence.charAt(0) != '*') {
            tableLayout.setShrinkAllColumns(false);
            SparseBooleanArray a = m72432a(charSequence);
            int size = a.size();
            for (int i = 0; i < size; i++) {
                int keyAt = a.keyAt(i);
                boolean valueAt = a.valueAt(i);
                if (valueAt) {
                    tableLayout.setColumnShrinkable(keyAt, valueAt);
                }
            }
            return;
        }
        tableLayout.setShrinkAllColumns(true);
    }

    @AbstractC0170d(m72314a = {"android:stretchColumns"})
    /* renamed from: c */
    public static void m72430c(TableLayout tableLayout, CharSequence charSequence) {
        if (charSequence == null || charSequence.length() <= 0 || charSequence.charAt(0) != '*') {
            tableLayout.setStretchAllColumns(false);
            SparseBooleanArray a = m72432a(charSequence);
            int size = a.size();
            for (int i = 0; i < size; i++) {
                int keyAt = a.keyAt(i);
                boolean valueAt = a.valueAt(i);
                if (valueAt) {
                    tableLayout.setColumnStretchable(keyAt, valueAt);
                }
            }
            return;
        }
        tableLayout.setStretchAllColumns(true);
    }

    /* renamed from: a */
    private static SparseBooleanArray m72432a(CharSequence charSequence) {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        if (charSequence == null) {
            return sparseBooleanArray;
        }
        for (String str : f136a.split(charSequence)) {
            try {
                int parseInt = Integer.parseInt(str);
                if (parseInt >= 0) {
                    sparseBooleanArray.put(parseInt, true);
                }
            } catch (NumberFormatException unused) {
            }
        }
        return sparseBooleanArray;
    }
}
