package com.alipay.android.phone.mrpc.core;

import android.text.format.Time;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.alipay.android.phone.mrpc.core.k */
/* loaded from: classes.dex */
public final class C2513k {

    /* renamed from: a */
    public static final Pattern f8645a = Pattern.compile("([0-9]{1,2})[- ]([A-Za-z]{3,9})[- ]([0-9]{2,4})[ ]([0-9]{1,2}:[0-9][0-9]:[0-9][0-9])");

    /* renamed from: b */
    public static final Pattern f8646b = Pattern.compile("[ ]([A-Za-z]{3,9})[ ]+([0-9]{1,2})[ ]([0-9]{1,2}:[0-9][0-9]:[0-9][0-9])[ ]([0-9]{2,4})");

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.android.phone.mrpc.core.k$a */
    /* loaded from: classes.dex */
    public static class C2514a {

        /* renamed from: a */
        public int f8647a;

        /* renamed from: b */
        public int f8648b;

        /* renamed from: c */
        public int f8649c;

        public C2514a(int i, int i2, int i3) {
            this.f8647a = i;
            this.f8648b = i2;
            this.f8649c = i3;
        }
    }

    /* renamed from: a */
    public static long m35877a(String str) {
        int i;
        int i2;
        int i3;
        C2514a aVar;
        int i4;
        int i5;
        int i6;
        Matcher matcher = f8645a.matcher(str);
        if (matcher.find()) {
            i3 = m35876b(matcher.group(1));
            i2 = m35875c(matcher.group(2));
            i = m35874d(matcher.group(3));
            aVar = m35873e(matcher.group(4));
        } else {
            Matcher matcher2 = f8646b.matcher(str);
            if (matcher2.find()) {
                i2 = m35875c(matcher2.group(1));
                i3 = m35876b(matcher2.group(2));
                aVar = m35873e(matcher2.group(3));
                i = m35874d(matcher2.group(4));
            } else {
                throw new IllegalArgumentException();
            }
        }
        if (i >= 2038) {
            i6 = 1;
            i5 = 0;
            i4 = 2038;
        } else {
            i4 = i;
            i6 = i3;
            i5 = i2;
        }
        Time time = new Time("UTC");
        time.set(aVar.f8649c, aVar.f8648b, aVar.f8647a, i6, i5, i4);
        return time.toMillis(false);
    }

    /* renamed from: b */
    public static int m35876b(String str) {
        return str.length() == 2 ? ((str.charAt(0) - '0') * 10) + (str.charAt(1) - '0') : str.charAt(0) - '0';
    }

    /* renamed from: c */
    public static int m35875c(String str) {
        int lowerCase = ((Character.toLowerCase(str.charAt(0)) + Character.toLowerCase(str.charAt(1))) + Character.toLowerCase(str.charAt(2))) - 291;
        if (lowerCase == 9) {
            return 11;
        }
        if (lowerCase == 10) {
            return 1;
        }
        if (lowerCase == 22) {
            return 0;
        }
        if (lowerCase == 26) {
            return 7;
        }
        if (lowerCase == 29) {
            return 2;
        }
        if (lowerCase == 32) {
            return 3;
        }
        if (lowerCase == 40) {
            return 6;
        }
        if (lowerCase == 42) {
            return 5;
        }
        if (lowerCase == 48) {
            return 10;
        }
        switch (lowerCase) {
            case 35:
                return 9;
            case 36:
                return 4;
            case 37:
                return 8;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* renamed from: d */
    public static int m35874d(String str) {
        if (str.length() == 2) {
            int charAt = ((str.charAt(0) - '0') * 10) + (str.charAt(1) - '0');
            return charAt >= 70 ? charAt + 1900 : charAt + GSYVideoView.CHANGE_DELAY_TIME;
        } else if (str.length() == 3) {
            return ((str.charAt(0) - '0') * 100) + ((str.charAt(1) - '0') * 10) + (str.charAt(2) - '0') + 1900;
        } else {
            if (str.length() == 4) {
                return ((str.charAt(0) - '0') * 1000) + ((str.charAt(1) - '0') * 100) + ((str.charAt(2) - '0') * 10) + (str.charAt(3) - '0');
            }
            return 1970;
        }
    }

    /* renamed from: e */
    public static C2514a m35873e(String str) {
        int i;
        int i2;
        int i3;
        int charAt = str.charAt(0) - '0';
        if (str.charAt(1) != ':') {
            i = 2;
            charAt = (charAt * 10) + (str.charAt(1) - '0');
        } else {
            i = 1;
        }
        int i4 = i + 1 + 1 + 1 + 1;
        return new C2514a(charAt, ((str.charAt(i2) - '0') * 10) + (str.charAt(i3) - '0'), ((str.charAt(i4) - '0') * 10) + (str.charAt(i4 + 1) - '0'));
    }
}
