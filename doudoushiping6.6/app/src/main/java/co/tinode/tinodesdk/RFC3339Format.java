package co.tinode.tinodesdk;

import com.amazonaws.util.DateUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes3.dex */
public class RFC3339Format extends SimpleDateFormat {
    private SimpleDateFormat mShortDate = new SimpleDateFormat(DateUtils.f9163b, Locale.US);

    public RFC3339Format() {
        super(DateUtils.f9162a, Locale.US);
        setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    @Override // java.text.DateFormat
    public Date parse(String str) throws ParseException {
        try {
            return super.parse(str);
        } catch (ParseException unused) {
            return this.mShortDate.parse(str);
        }
    }
}
