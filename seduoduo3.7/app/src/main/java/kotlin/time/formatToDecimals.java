package kotlin.time;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.time.FormatToDecimalsKt */
/* loaded from: classes.dex */
public final class formatToDecimals {

    /* renamed from: a */
    public static final DecimalFormatSymbols f40970a;

    /* renamed from: b */
    public static final DecimalFormatSymbols f40971b;

    /* renamed from: c */
    public static final ThreadLocal<DecimalFormat>[] f40972c;

    /* renamed from: d */
    public static final ThreadLocal<DecimalFormat> f40973d;

    static {
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.ROOT);
        decimalFormatSymbols.setExponentSeparator("e");
        f40970a = decimalFormatSymbols;
        DecimalFormatSymbols decimalFormatSymbols2 = new DecimalFormatSymbols(Locale.ROOT);
        decimalFormatSymbols2.setExponentSeparator("e+");
        f40971b = decimalFormatSymbols2;
        ThreadLocal<DecimalFormat>[] threadLocalArr = new ThreadLocal[4];
        for (int i = 0; i < 4; i++) {
            threadLocalArr[i] = new ThreadLocal<>();
        }
        f40972c = threadLocalArr;
        f40973d = new ThreadLocal<>();
    }

    /* renamed from: a */
    public static final DecimalFormat m3634a(int i) {
        DecimalFormat decimalFormat = new DecimalFormat("0", f40970a);
        if (i > 0) {
            decimalFormat.setMinimumFractionDigits(i);
        }
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        return decimalFormat;
    }

    @NotNull
    /* renamed from: b */
    public static final String m3633b(double d, int i) {
        DecimalFormat a = m3634a(0);
        a.setMaximumFractionDigits(i);
        String format = a.format(d);
        Intrinsics.m3926b(format, "createFormatForDecimals(… }\n        .format(value)");
        return format;
    }

    @NotNull
    /* renamed from: a */
    public static final String m3635a(double d, int i) {
        DecimalFormat decimalFormat;
        ThreadLocal<DecimalFormat>[] threadLocalArr = f40972c;
        if (i < threadLocalArr.length) {
            ThreadLocal<DecimalFormat> threadLocal = threadLocalArr[i];
            DecimalFormat decimalFormat2 = threadLocal.get();
            if (decimalFormat2 == null) {
                decimalFormat2 = m3634a(i);
                threadLocal.set(decimalFormat2);
            }
            decimalFormat = decimalFormat2;
        } else {
            decimalFormat = m3634a(i);
        }
        String format = decimalFormat.format(d);
        Intrinsics.m3926b(format, "format.format(value)");
        return format;
    }

    @NotNull
    /* renamed from: a */
    public static final String m3636a(double d) {
        ThreadLocal<DecimalFormat> threadLocal = f40973d;
        DecimalFormat decimalFormat = threadLocal.get();
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("0E0", f40970a);
            decimalFormat.setMinimumFractionDigits(2);
            threadLocal.set(decimalFormat);
        }
        DecimalFormat decimalFormat2 = decimalFormat;
        decimalFormat2.setDecimalFormatSymbols((d >= ((double) 1) || d <= ((double) (-1))) ? f40971b : f40970a);
        String format = decimalFormat2.format(d);
        Intrinsics.m3926b(format, "scientificFormat.getOrSe… }\n        .format(value)");
        return format;
    }
}
