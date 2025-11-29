package com.seven.movie.commonres.utils;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.alipay.sdk.util.C1047i;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonservice.p069ad.bean.VideoType;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class CommonUtils {
    public static final String COMMA_STR = ",";

    public static String getClarityNum(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : VideoType.TYPE_V1080P_RESOLUTIO : VideoType.TYPE_V720P_RESOLUTIO : VideoType.TYPE_V480P_RESOLUTIO : VideoType.TYPE_V360P_RESOLUTION;
    }

    public static String getClarityText(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : VideoType.TAG_V1080P : VideoType.TAG_V720P : VideoType.TAG_V480P : VideoType.TAG_V360P;
    }

    public static String getVideoType(int i) {
        if (i == 1) {
            return "AV";
        }
        if (i == 2) {
            return "短片";
        }
        if (i == 3) {
            return "三级";
        }
        if (i == 4) {
            return "动漫";
        }
        if (i == 6) {
            return "短视频";
        }
        switch (i) {
            case 21:
                return "电影";
            case 22:
                return "电视剧";
            case 23:
                return "动漫";
            case 24:
                return "综艺";
            case 25:
                return "小视频";
            default:
                return "其他";
        }
    }

    public static boolean isEpisode(int i) {
        return i == 22 || i == 23 || i == 24;
    }

    public static String phoneNumber(String str) {
        if (str == null) {
            return "";
        }
        int length = str.length();
        if (length >= 9) {
            return str.replaceAll("^(\\d{3})\\d{4}(\\d+)", "$1****$2");
        }
        if (length >= 6) {
            return str.replaceAll("^(\\d{2})\\d{3}(\\d+)", "$1****$2");
        }
        return str.replaceAll("^(.)\\d{2}(\\d+)", "$1****$2");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String getClarityText(String str) {
        char c;
        switch (str.hashCode()) {
            case 1572803:
                if (str.equals(VideoType.TYPE_V360P_RESOLUTION)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1604516:
                if (str.equals(VideoType.TYPE_V480P_RESOLUTIO)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1688123:
                if (str.equals(VideoType.TYPE_V720P_RESOLUTIO)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 46737881:
                if (str.equals(VideoType.TYPE_V1080P_RESOLUTIO)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        return c != 0 ? c != 1 ? c != 2 ? c != 3 ? VideoType.TAG_V480P : VideoType.TAG_V1080P : VideoType.TAG_V720P : VideoType.TAG_V480P : VideoType.TAG_V360P;
    }

    public static boolean checkStr(String str, boolean z) {
        if (str.equals("") || str.replaceAll(ConstantUtils.PLACEHOLDER_STR_ONE, "").equals("")) {
            return false;
        }
        return str.matches(z ? "[a-zA-Z0-9一-龥]+$" : "[一-龥 -~。|？|！|，|、|；|：|“|”|‘|’|（|）|《|》|〈|〉|【|】|『|』|「|」|﹃|﹄|〔|〕|…|—|～|﹏|￥]+$");
    }

    public static String checkSendStr(String str) {
        String replaceInvalidStr = replaceInvalidStr(str);
        Pattern compile = Pattern.compile("[0-9]*");
        if (strLength(replaceInvalidStr) <= 6) {
            ToastUtils.showShort("多发点吧");
            return null;
        } else if (compile.matcher(replaceInvalidStr).matches()) {
            ToastUtils.showShort("怎么老是跟数字过不去呢,发点别的吧");
            return null;
        } else if (!equalStr(replaceInvalidStr)) {
            return replaceInvalidStr;
        } else {
            ToastUtils.showShort("太调皮了，发点有用的内容哟");
            return null;
        }
    }

    public static String replaceInvalidStr(String str) {
        return Pattern.compile("[^一-龥 -~。|？|！|，|、|；|：|“|”|‘|’|（|）|《|》|〈|〉|【|】|『|』|「|」|﹃|﹄|〔|〕|…|—|～|﹏|￥]").matcher(str).replaceAll("").trim();
    }

    public static int strLength(String str) {
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int i3 = i + 1;
            i2 = str.substring(i, i3).matches("[Α-￥]") ? i2 + 2 : i2 + 1;
            i = i3;
        }
        return i2;
    }

    public static boolean equalStr(String str) {
        String substring = str.substring(0, 1);
        int i = 1;
        while (i < str.length()) {
            int i2 = i + 1;
            if (!substring.equals(str.substring(i, i2))) {
                return false;
            }
            i = i2;
        }
        return true;
    }

    public static PopupWindow createLoadingDialog(Context context) {
        View inflate = LayoutInflater.from(context).inflate(C4053R.C4060layout.ad_dialog, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(C4053R.C4058id.loading_dialog);
        ((ImageView) inflate.findViewById(C4053R.C4058id.img_loading)).startAnimation(AnimationUtils.loadAnimation(context, C4053R.C4054anim.loading));
        PopupWindow popupWindow = new PopupWindow(context);
        popupWindow.setContentView(inflate);
        popupWindow.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#00000000")));
        new DisplayMetrics();
        popupWindow.setWidth(-1);
        popupWindow.setHeight(-1);
        return popupWindow;
    }

    public static void setImaGray(ImageView imageView) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        imageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public static String getEpisodeTitle(int i, int i2, int i3, String str) {
        String str2;
        StringBuilder sb;
        String str3;
        StringBuilder sb2;
        if (i2 == 1) {
            sb = new StringBuilder();
            sb.append(i3);
            str2 = "集全";
        } else {
            sb = new StringBuilder();
            sb.append("更新至");
            sb.append(i3);
            str2 = "集";
        }
        sb.append(str2);
        String sb3 = sb.toString();
        if (i != 24) {
            return sb3;
        }
        if (!StringUtils.isNotEmpty(str)) {
            return "";
        }
        if (i2 == 1) {
            sb2 = new StringBuilder();
            sb2.append(i3);
            str3 = "期全";
        } else {
            sb2 = new StringBuilder();
            sb2.append(NumberUtils.getLastFourText(str));
            str3 = "期";
        }
        sb2.append(str3);
        return sb2.toString();
    }

    public static String getRightEpisodeTitle(int i, int i2, int i3, String str) {
        String str2;
        StringBuilder sb;
        String str3;
        StringBuilder sb2;
        if (i2 == 1) {
            sb = new StringBuilder();
            sb.append(i3);
            str2 = "集全";
        } else {
            sb = new StringBuilder();
            sb.append("更新至");
            sb.append(i3);
            str2 = "集";
        }
        sb.append(str2);
        String sb3 = sb.toString();
        if (i != 24) {
            return sb3;
        }
        if (!StringUtils.isNotEmpty(str)) {
            return "";
        }
        if (i2 == 1) {
            sb2 = new StringBuilder();
            sb2.append(i3);
            str3 = "期全";
        } else {
            sb2 = new StringBuilder();
            sb2.append("更新至");
            sb2.append(NumberUtils.getDate(str));
            str3 = "期";
        }
        sb2.append(str3);
        return sb2.toString();
    }

    public static void drawTextRightImg(Context context, TextView textView, int i) {
        Drawable drawable = ContextCompat.getDrawable(context, i);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        textView.setCompoundDrawables(null, null, drawable, null);
    }

    public static String splitHighlight(Context context, String str) {
        Matcher matcher = Pattern.compile("\\{(.*?)\\}").matcher(str);
        HashMap hashMap = null;
        while (matcher.find()) {
            if (hashMap == null) {
                hashMap = new HashMap();
            }
            hashMap.put(matcher.group(), true);
        }
        if (hashMap == null) {
            return str;
        }
        String[] split = str.split("\\{|\\}");
        String str2 = "";
        for (int i = 0; i < split.length; i++) {
            if (!split[i].equals("")) {
                StringBuilder sb = new StringBuilder();
                sb.append(str2);
                Object[] objArr = new Object[2];
                objArr[0] = hashMap.get("{" + split[i] + C1047i.f651d) != null ? "#" + Integer.toHexString(context.getResources().getColor(C4053R.C4056color.theme)).substring(2) : "#" + Integer.toHexString(context.getResources().getColor(C4053R.C4056color.text_33)).substring(2);
                objArr[1] = split[i];
                sb.append(String.format("<font color=%s>%s</font>", objArr));
                str2 = sb.toString();
            }
        }
        return str2;
    }

    public static List<String> getListByCommaSplit(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        if (str.contains(COMMA_STR)) {
            for (String str2 : TextUtils.split(str, COMMA_STR)) {
                arrayList.add(str2);
            }
        } else {
            arrayList.add(str);
        }
        return arrayList;
    }
}
