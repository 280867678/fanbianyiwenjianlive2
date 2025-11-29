package cd;

import android.support.p022v7.widget.SwitchCompat;
import android.util.Property;

/* renamed from: cd.̖̙̗̙̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C22621 extends Property<SwitchCompat, Float> {
    public C22621(Class cls, String str) {
        super(cls, str);
    }

    /* renamed from: ̖ */
    public Float get(SwitchCompat switchCompat) {
        return Float.valueOf(SwitchCompat.̗(switchCompat));
    }

    /* renamed from: ̗ */
    public void set(SwitchCompat switchCompat, Float f) {
        switchCompat.setThumbPosition(f.floatValue());
    }
}
