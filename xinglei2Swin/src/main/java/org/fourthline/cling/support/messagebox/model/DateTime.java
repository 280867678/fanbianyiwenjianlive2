package org.fourthline.cling.support.messagebox.model;

import com.slzhibo.library.utils.DateUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.fourthline.cling.support.messagebox.parser.MessageElement;

public class DateTime implements ElementAppender {
    private final String date;
    private final String time;

    public DateTime() {
        this(getCurrentDate(), getCurrentTime());
    }

    public DateTime(String str, String str2) {
        this.date = str;
        this.time = str2;
    }

    public String getDate() {
        return this.date;
    }

    public String getTime() {
        return this.time;
    }

    public void appendMessageElements(MessageElement messageElement) {
        ((MessageElement) messageElement.createChild("Date")).setContent(getDate());
        ((MessageElement) messageElement.createChild("Time")).setContent(getTime());
    }

    public static String getCurrentDate() {
        return new SimpleDateFormat("yyyy-MM-dd").format(new Date());
    }

    public static String getCurrentTime() {
        return new SimpleDateFormat(DateUtils.C_DATE_PATTON_DATE_CHINA_12).format(new Date());
    }
}
