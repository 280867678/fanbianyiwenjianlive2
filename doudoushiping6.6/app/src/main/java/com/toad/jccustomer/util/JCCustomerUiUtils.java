package com.toad.jccustomer.util;

import co.tinode.tinodesdk.JCCoreInterface;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* loaded from: classes5.dex */
public class JCCustomerUiUtils {

    /* loaded from: classes5.dex */
    public static class ScreenProperty {
        public float density;
        public int densityDpi;
        public int screenHeight;
        public int screenWidth;
    }

    /* renamed from: a */
    public static String m25340a(String str) {
        Date a = m25339a(str, "yyyy-MM-dd HH:mm:ss");
        if (a == null) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        a.setTime((a.getTime() + TimeZone.getDefault().getRawOffset()) - 28800000);
        return simpleDateFormat.format(a);
    }

    /* renamed from: a */
    public static String m25338a(Date date) {
        return date != null ? JCCoreInterface.getSimpleDateFormatHHmm().format(Long.valueOf(date.getTime())) : "null date";
    }

    /* renamed from: a */
    public static Date m25339a(String str, String str2) {
        try {
            return new SimpleDateFormat(str2).parse(str);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }
}
