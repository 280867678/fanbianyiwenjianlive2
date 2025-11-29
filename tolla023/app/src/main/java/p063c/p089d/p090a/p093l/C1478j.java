package p063c.p089d.p090a.p093l;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaMetadataRetriever;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p089d.p090a.C1448f;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: c.d.a.l.j */
/* loaded from: classes.dex */
public class C1478j {
    /* renamed from: a */
    public static String m21693a(long j, String str) {
        return new SimpleDateFormat(str, Locale.getDefault()).format(new Date(j));
    }

    /* renamed from: b */
    public static String m21692b() {
        return new SimpleDateFormat("yyyyMMddHHmm", Locale.getDefault()).format(new Date());
    }

    @SuppressLint({"SimpleDateFormat"})
    /* renamed from: c */
    public static String m21691c(boolean z, long j) {
        if ((j + "").length() == 10) {
            j *= 1000;
        }
        return new SimpleDateFormat(z ? "HH:mm" : "MM/dd HH:mm").format(new Date(j));
    }

    /* renamed from: d */
    public static View m21690d(Context context, RecyclerView recyclerView) {
        return LayoutInflater.from(context).inflate(C1448f.f6640g, (ViewGroup) recyclerView, false);
    }

    /* renamed from: e */
    public static View m21689e(Context context, RecyclerView recyclerView) {
        return LayoutInflater.from(context).inflate(C1448f.f6641h, (ViewGroup) recyclerView, false);
    }

    /* renamed from: f */
    public static String m21688f(String str) {
        return "<html><head><meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, user-scalable=no\"> <style>img{max-width: 100%; width:100%; height:auto;}*{margin:1px;}body{word-break:break-all}</style></head><body>" + str + "</body></html>";
    }

    /* renamed from: g */
    public static int m21687g(String str) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            return Integer.parseInt(mediaMetadataRetriever.extractMetadata(9)) / IjkMediaCodecInfo.RANK_MAX;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: h */
    public static String m21686h(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: i */
    public static String m21685i(long j, boolean z) {
        Date date = new Date(j);
        Date date2 = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Date time = calendar.getTime();
        Date date3 = new Date(time.getTime() - 86400000);
        String m21683k = !date.before(time) ? "今天" : !date.before(date3) ? "昨天" : !date.before(new Date(date3.getTime() - 86400000)) ? "前天" : m21681m(date, date2) ? m21683k(date) : new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(date);
        String format = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(date);
        if (z) {
            return !date.before(time) ? m21684j(date) : m21683k;
        }
        return m21683k + " " + format;
    }

    /* renamed from: j */
    public static String m21684j(Date date) {
        StringBuilder sb;
        String str;
        String format;
        String str2;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("KK:mm", Locale.getDefault());
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("hh:mm", Locale.getDefault());
        int i = calendar.get(11);
        if (i >= 0 && i < 5) {
            sb = new StringBuilder();
            str2 = "凌晨 ";
        } else if (i < 5 || i >= 12) {
            if (i >= 12 && i < 18) {
                sb = new StringBuilder();
                str = "下午 ";
            } else if (i < 18 || i >= 24) {
                return "";
            } else {
                sb = new StringBuilder();
                str = "晚上 ";
            }
            sb.append(str);
            format = simpleDateFormat2.format(date);
            sb.append(format);
            return sb.toString();
        } else {
            sb = new StringBuilder();
            str2 = "上午 ";
        }
        sb.append(str2);
        format = simpleDateFormat.format(date);
        sb.append(format);
        return sb.toString();
    }

    /* renamed from: k */
    public static String m21683k(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return new String[]{"星期日", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六"}[calendar.get(7) - 1];
    }

    /* renamed from: l */
    public static boolean m21682l(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("^((13[0-9])|(14[5,7,9])|(15[^4])|(16[0-9])|(18[0-9])|(19[0-9])|(17[0,1,3,5,6,7,8]))\\d{8}$");
    }

    /* renamed from: m */
    public static boolean m21681m(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        calendar2.setTime(date2);
        int i = calendar.get(1) - calendar2.get(1);
        return i == 0 ? calendar.get(3) == calendar2.get(3) : (1 == i && 11 == calendar2.get(2)) ? calendar.get(3) == calendar2.get(3) : -1 == i && 11 == calendar.get(2) && calendar.get(3) == calendar2.get(3);
    }

    /* renamed from: n */
    public static SpannableString m21680n(int i, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        SpannableString spannableString = new SpannableString(str);
        Matcher matcher = Pattern.compile(str2).matcher(new SpannableString(str.toLowerCase()));
        while (matcher.find()) {
            spannableString.setSpan(new ForegroundColorSpan(i), matcher.start(), matcher.end(), 33);
        }
        return spannableString;
    }

    /* renamed from: o */
    public static void m21679o(String str, TextView textView) {
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        }
    }
}
