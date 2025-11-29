package com.toad.jcchat;

import co.tinode.tinodesdk.JCCoreInterface;
import java.util.Calendar;
import java.util.Date;

/* renamed from: com.toad.jcchat.c */
/* loaded from: classes5.dex */
public class C13603c {
    /* renamed from: a */
    public static String m25918a(Date date) {
        return date != null ? JCCoreInterface.getSimpleDateFormatHHmm().format(Long.valueOf(date.getTime())) : "null date";
    }

    /* renamed from: b */
    public static String m25917b(Date date) {
        if (date == null) {
            return "null date";
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date);
        if (calendar2.get(1) == calendar.get(1) && calendar2.get(6) == calendar.get(6)) {
            return JCCoreInterface.getSimpleDateFormatHHmm().format(calendar2.getTime());
        }
        calendar.add(5, -1);
        if (calendar2.get(1) != calendar.get(1) || calendar2.get(6) != calendar.get(6)) {
            return JCCoreInterface.getSimpleDateFormatyyyyMMddHHmm().format(date);
        }
        return "昨天" + JCCoreInterface.getSimpleDateFormatHHmm().format(calendar2.getTime());
    }
}
