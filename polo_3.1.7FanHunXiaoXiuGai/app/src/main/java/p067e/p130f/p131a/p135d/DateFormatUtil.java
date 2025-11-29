package p067e.p130f.p131a.p135d;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: e.f.a.d.i */
/* loaded from: classes.dex */
public class DateFormatUtil {
    /* renamed from: a */
    public static String m9131a(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        try {
            return simpleDateFormat.format(simpleDateFormat.parse(str));
        } catch (ParseException e) {
            e.printStackTrace();
            return "";
        }
    }
}
