package cd;

import java.text.NumberFormat;

/* renamed from: cd.̖̖̗̗̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22370 {
    /* renamed from: ̗ */
    public static String m69603(long j, long j2) {
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setMaximumFractionDigits(2);
        return numberFormat.format((((float) j) / ((float) j2)) * 100.0f);
    }

    /* renamed from: ̖ */
    public static float m69604(long j, long j2) {
        NumberFormat.getInstance().setMaximumFractionDigits(2);
        return (((float) j) / ((float) j2)) * 100.0f;
    }
}
