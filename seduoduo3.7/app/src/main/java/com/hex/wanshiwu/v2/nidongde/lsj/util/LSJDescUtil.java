package com.hex.wanshiwu.v2.nidongde.lsj.util;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LSJDescUtil.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.util.LSJDescUtil */
/* loaded from: classes2.dex */
public final class LSJDescUtil {
    @NotNull

    /* renamed from: a */
    public static final LSJDescUtil f30580a = new LSJDescUtil();

    @NotNull
    /* renamed from: a */
    public final String m12460a(int i) {
        if (i <= 10000) {
            return Intrinsics.m3930a(" ", (Object) Integer.valueOf(i));
        }
        return ' ' + m12461a(i / 10000.0d) + " 万";
    }

    /* renamed from: a */
    public final String m12461a(double d) {
        DecimalFormat decimalFormat = new DecimalFormat("0.##");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        String format = decimalFormat.format(d);
        Intrinsics.m3926b(format, "format.format(number)");
        return format;
    }
}
