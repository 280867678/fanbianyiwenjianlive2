package org.apache.http.impl.cookie;

import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.http.cookie.CommonCookieAttributeHandler;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;
import org.apache.http.message.ParserCursor;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class LaxExpiresHandler extends AbstractCookieAttributeHandler implements CommonCookieAttributeHandler {

    /* renamed from: a */
    public static final TimeZone f43853a = TimeZone.getTimeZone("UTC");

    /* renamed from: b */
    public static final BitSet f43854b;

    /* renamed from: c */
    public static final Map<String, Integer> f43855c;

    /* renamed from: d */
    public static final Pattern f43856d;

    /* renamed from: e */
    public static final Pattern f43857e;

    /* renamed from: f */
    public static final Pattern f43858f;

    /* renamed from: g */
    public static final Pattern f43859g;

    static {
        BitSet bitSet = new BitSet();
        bitSet.set(9);
        for (int i = 32; i <= 47; i++) {
            bitSet.set(i);
        }
        for (int i2 = 59; i2 <= 64; i2++) {
            bitSet.set(i2);
        }
        for (int i3 = 91; i3 <= 96; i3++) {
            bitSet.set(i3);
        }
        for (int i4 = 123; i4 <= 126; i4++) {
            bitSet.set(i4);
        }
        f43854b = bitSet;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(12);
        concurrentHashMap.put("jan", 0);
        concurrentHashMap.put("feb", 1);
        concurrentHashMap.put("mar", 2);
        concurrentHashMap.put("apr", 3);
        concurrentHashMap.put("may", 4);
        concurrentHashMap.put("jun", 5);
        concurrentHashMap.put("jul", 6);
        concurrentHashMap.put("aug", 7);
        concurrentHashMap.put("sep", 8);
        concurrentHashMap.put("oct", 9);
        concurrentHashMap.put("nov", 10);
        concurrentHashMap.put("dec", 11);
        f43855c = concurrentHashMap;
        f43856d = Pattern.compile("^([0-9]{1,2}):([0-9]{1,2}):([0-9]{1,2})([^0-9].*)?$");
        f43857e = Pattern.compile("^([0-9]{1,2})([^0-9].*)?$");
        f43858f = Pattern.compile("^(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec)(.*)?$", 2);
        f43859g = Pattern.compile("^([0-9]{2,4})([^0-9].*)?$");
    }

    @Override // org.apache.http.cookie.CommonCookieAttributeHandler
    /* renamed from: a */
    public String mo853a() {
        return "expires";
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    /* renamed from: a */
    public void mo852a(SetCookie setCookie, String str) throws MalformedCookieException {
        int i;
        Args.m475a(setCookie, "Cookie");
        int i2 = 0;
        ParserCursor parserCursor = new ParserCursor(0, str.length());
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        int i3 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (!parserCursor.m645a()) {
            try {
                m872a(str, parserCursor);
                sb.setLength(i2);
                m871a(str, parserCursor, sb);
                if (sb.length() == 0) {
                    break;
                }
                if (!z) {
                    Matcher matcher = f43856d.matcher(sb);
                    if (matcher.matches()) {
                        i5 = Integer.parseInt(matcher.group(1));
                        i6 = Integer.parseInt(matcher.group(2));
                        i7 = Integer.parseInt(matcher.group(3));
                        i2 = 0;
                        z = true;
                    }
                }
                if (!z2) {
                    Matcher matcher2 = f43857e.matcher(sb);
                    if (matcher2.matches()) {
                        i4 = Integer.parseInt(matcher2.group(1));
                        i2 = 0;
                        z2 = true;
                    }
                }
                if (!z3) {
                    Matcher matcher3 = f43858f.matcher(sb);
                    if (matcher3.matches()) {
                        i8 = f43855c.get(matcher3.group(1).toLowerCase(Locale.ROOT)).intValue();
                        i2 = 0;
                        z3 = true;
                    }
                }
                if (!z4) {
                    Matcher matcher4 = f43859g.matcher(sb);
                    if (matcher4.matches()) {
                        i3 = Integer.parseInt(matcher4.group(1));
                        i2 = 0;
                        z4 = true;
                    }
                }
                i2 = 0;
            } catch (NumberFormatException unused) {
                throw new MalformedCookieException("Invalid 'expires' attribute: " + str);
            }
        }
        if (!z || !z2 || !z3 || !z4) {
            throw new MalformedCookieException("Invalid 'expires' attribute: " + str);
        }
        if (i3 >= 70 && i3 <= 99) {
            i3 += 1900;
        }
        if (i3 >= 0 && i3 <= 69) {
            i3 += GSYVideoView.CHANGE_DELAY_TIME;
        }
        if (i4 < 1 || i4 > 31 || i3 < 1601 || i5 > 23 || i6 > 59 || (i = i7) > 59) {
            throw new MalformedCookieException("Invalid 'expires' attribute: " + str);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(f43853a);
        calendar.setTimeInMillis(0L);
        calendar.set(13, i);
        calendar.set(12, i6);
        calendar.set(11, i5);
        calendar.set(5, i4);
        calendar.set(2, i8);
        calendar.set(1, i3);
        setCookie.mo891b(calendar.getTime());
    }

    /* renamed from: a */
    public final void m872a(CharSequence charSequence, ParserCursor parserCursor) {
        int b = parserCursor.m643b();
        int c = parserCursor.m642c();
        for (int b2 = parserCursor.m643b(); b2 < c; b2++) {
            if (!f43854b.get(charSequence.charAt(b2))) {
                break;
            }
            b++;
        }
        parserCursor.m644a(b);
    }

    /* renamed from: a */
    public final void m871a(CharSequence charSequence, ParserCursor parserCursor, StringBuilder sb) {
        int b = parserCursor.m643b();
        int c = parserCursor.m642c();
        for (int b2 = parserCursor.m643b(); b2 < c; b2++) {
            char charAt = charSequence.charAt(b2);
            if (f43854b.get(charAt)) {
                break;
            }
            b++;
            sb.append(charAt);
        }
        parserCursor.m644a(b);
    }
}
