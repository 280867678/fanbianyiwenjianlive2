package cd;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p019v4.content.ContextCompat;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.util.WeakHashMap;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̗̗̖̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C22835 {
    private static final String LOG_TAG = "AppCompatResources";

    /* renamed from: ̗̙̖̙̖̖̖  reason: not valid java name and contains not printable characters */
    private static final ThreadLocal<TypedValue> f69284 = new ThreadLocal<>();

    /* renamed from: ̗̙̖̙̖̗̙  reason: not valid java name and contains not printable characters */
    private static final WeakHashMap<Context, SparseArray<C22834>> f69285 = new WeakHashMap<>(0);

    /* renamed from: ̗̙̙̖̗̙̗  reason: not valid java name and contains not printable characters */
    private static final Object f69286 = new Object();

    private C22835() {
    }

    public static ColorStateList getColorStateList(@AbstractC22905 Context context, @AbstractC22442 int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i);
        }
        ColorStateList colorStateList = m68973(context, i);
        if (colorStateList != null) {
            return colorStateList;
        }
        ColorStateList colorStateList2 = m68970(context, i);
        if (colorStateList2 == null) {
            return ContextCompat.getColorStateList(context, i);
        }
        m68972(context, i, colorStateList2);
        return colorStateList2;
    }

    @AbstractC22926
    public static Drawable getDrawable(@AbstractC22905 Context context, @AbstractC22481 int i) {
        return C22666.m73003().getDrawable(context, i);
    }

    @AbstractC22926
    /* renamed from: ̙̙ */
    private static ColorStateList m68970(Context context, int i) {
        if (m68971(context, i)) {
            return null;
        }
        Resources resources = context.getResources();
        try {
            return C22836.createFromXml(resources, resources.getXml(i), context.getTheme());
        } catch (Exception e) {
            Log.e(CryptoBox.decrypt("8B3DC8AF4D499A706610BA696241B660E94819CD809578E5"), CryptoBox.decrypt("D458B7B6F779CA2FFF719996DA7B83F62D3C741BBE2BE60A0DA7B4188DAC07BA1B3C623206EA1D1D96313AF9745E2E69BA0C0139D5301F95B940215D9C7216E4"), e);
            return null;
        }
    }

    @AbstractC22926
    /* renamed from: ̖̙ */
    private static ColorStateList m68973(@AbstractC22905 Context context, @AbstractC22442 int i) {
        C22834 r2;
        synchronized (f69286) {
            SparseArray<C22834> sparseArray = f69285.get(context);
            if (!(sparseArray == null || sparseArray.size() <= 0 || (r2 = sparseArray.get(i)) == null)) {
                if (r2.f69282.equals(context.getResources().getConfiguration())) {
                    return r2.f69283;
                }
                sparseArray.remove(i);
            }
            return null;
        }
    }

    /* renamed from: ̗ */
    private static void m68972(@AbstractC22905 Context context, @AbstractC22442 int i, @AbstractC22905 ColorStateList colorStateList) {
        synchronized (f69286) {
            SparseArray<C22834> sparseArray = f69285.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                f69285.put(context, sparseArray);
            }
            sparseArray.append(i, new C22834(colorStateList, context.getResources().getConfiguration()));
        }
    }

    /* renamed from: ̙̗ */
    private static boolean m68971(@AbstractC22905 Context context, @AbstractC22442 int i) {
        Resources resources = context.getResources();
        TypedValue typedValue = m73270();
        resources.getValue(i, typedValue, true);
        return typedValue.type >= 28 && typedValue.type <= 31;
    }

    @AbstractC22905
    /* renamed from: ̖̖̗̗̖  reason: not valid java name and contains not printable characters */
    private static TypedValue m73270() {
        TypedValue typedValue = f69284.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        f69284.set(typedValue2);
        return typedValue2;
    }
}
