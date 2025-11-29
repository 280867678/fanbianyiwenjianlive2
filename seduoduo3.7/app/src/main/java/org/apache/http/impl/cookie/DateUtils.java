package org.apache.http.impl.cookie;

import java.util.Date;
import java.util.TimeZone;

@Deprecated
/* loaded from: classes3.dex */
public final class DateUtils {

    /* renamed from: a */
    public static final TimeZone f43840a = TimeZone.getTimeZone("GMT");

    /* renamed from: a */
    public static Date m874a(String str) throws DateParseException {
        return m873a(str, null, null);
    }

    /* renamed from: a */
    public static Date m873a(String str, String[] strArr, Date date) throws DateParseException {
        Date a = org.apache.http.client.utils.DateUtils.m1953a(str, strArr, date);
        if (a != null) {
            return a;
        }
        throw new DateParseException("Unable to parse the date " + str);
    }
}
