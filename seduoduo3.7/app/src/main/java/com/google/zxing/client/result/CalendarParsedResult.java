package com.google.zxing.client.result;

import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class CalendarParsedResult extends ParsedResult {

    /* renamed from: a */
    public static final Pattern f28078a = Pattern.compile("P(?:(\\d+)W)?(?:(\\d+)D)?(?:T(?:(\\d+)H)?(?:(\\d+)M)?(?:(\\d+)S)?)?");

    /* renamed from: b */
    public static final long[] f28079b = {604800000, 86400000, 3600000, 60000, 1000};

    /* renamed from: c */
    public static final Pattern f28080c = Pattern.compile("[0-9]{8}(T[0-9]{6}Z?)?");

    /* renamed from: d */
    public final String f28081d;

    /* renamed from: e */
    public final Date f28082e;

    /* renamed from: f */
    public final boolean f28083f;

    /* renamed from: g */
    public final Date f28084g;

    /* renamed from: h */
    public final boolean f28085h;

    /* renamed from: i */
    public final String f28086i;

    /* renamed from: j */
    public final String f28087j;

    /* renamed from: k */
    public final String[] f28088k;

    /* renamed from: l */
    public final String f28089l;

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: a */
    public String mo15138a() {
        StringBuilder sb = new StringBuilder(100);
        ParsedResult.m15140a(this.f28081d, sb);
        ParsedResult.m15140a(m15143a(this.f28083f, this.f28082e), sb);
        ParsedResult.m15140a(m15143a(this.f28085h, this.f28084g), sb);
        ParsedResult.m15140a(this.f28086i, sb);
        ParsedResult.m15140a(this.f28087j, sb);
        ParsedResult.m15139a(this.f28088k, sb);
        ParsedResult.m15140a(this.f28089l, sb);
        return sb.toString();
    }

    /* renamed from: a */
    public static String m15143a(boolean z, Date date) {
        DateFormat dateFormat;
        if (date == null) {
            return null;
        }
        if (z) {
            dateFormat = DateFormat.getDateInstance(2);
        } else {
            dateFormat = DateFormat.getDateTimeInstance(2, 2);
        }
        return dateFormat.format(date);
    }
}
