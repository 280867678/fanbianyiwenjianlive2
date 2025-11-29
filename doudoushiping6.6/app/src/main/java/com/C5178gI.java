package com;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* compiled from: ۖۖۢۖۢۢۢۖۢۢۢۢۖۖۖۖۢۖۢۢۖۖۖۢۢۢۖۢۖۢ */
/* renamed from: com.gI */
/* loaded from: classes6.dex */
public class C5178gI extends ThreadLocal<DateFormat> {
    @Override // java.lang.ThreadLocal
    public DateFormat initialValue() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setLenient(false);
        simpleDateFormat.setTimeZone(C8600oh.f27723e);
        return simpleDateFormat;
    }
}
