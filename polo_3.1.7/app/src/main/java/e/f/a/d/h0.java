package e.f.a.d;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.regex.Pattern;

/* compiled from: StringUtil.java */
/* loaded from: classes.dex */
public class h0 {

    /* renamed from: a  reason: collision with root package name */
    public static DecimalFormat f8725a = new DecimalFormat("#.#");

    /* renamed from: b  reason: collision with root package name */
    public static DecimalFormat f8726b = new DecimalFormat("#.##");

    static {
        f8725a.setRoundingMode(RoundingMode.HALF_UP);
        f8726b.setRoundingMode(RoundingMode.DOWN);
        Pattern.compile("^[-\\+]?[\\d]*$");
    }

    public static boolean a(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }
}
