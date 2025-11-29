package com.seven.movie.commonres.utils;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.alipay.sdk.util.i;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.R$anim;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonservice.ad.bean.VideoType;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CommonUtils {
    public static String getClarityNum(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : VideoType.TYPE_V1080P_RESOLUTIO : VideoType.TYPE_V720P_RESOLUTIO : VideoType.TYPE_V480P_RESOLUTIO : VideoType.TYPE_V360P_RESOLUTION;
    }

    public static String getClarityText(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : VideoType.TAG_V1080P : VideoType.TAG_V720P : VideoType.TAG_V480P : VideoType.TAG_V360P;
    }

    public static String getVideoType(int i) {
        String str = "动漫";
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
            return str;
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
                return str;
            case 24:
                return "综艺";
            case 25:
                return "小视频";
            default:
                return "其他";
        }
    }

    public static boolean isEpisode(int i) {
        if (!(i == 22 || i == 23)) {
            if (i != 24) {
                return false;
            }
        }
        return true;
    }

    public static String phoneNumber(String str) {
        if (str == null) {
            return "";
        }
        int length = str.length();
        String str2 = "$1****$2";
        if (length >= 9) {
            return str.replaceAll("^(\\d{3})\\d{4}(\\d+)", str2);
        }
        if (length >= 6) {
            return str.replaceAll("^(\\d{2})\\d{3}(\\d+)", str2);
        }
        return str.replaceAll("^(.)\\d{2}(\\d+)", str2);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String getClarityText(java.lang.String r4) {
        /*
        r0 = r4.hashCode();
        r1 = 3;
        r2 = 2;
        r3 = 1;
        switch(r0) {
            case 1572803: goto L_0x0029;
            case 1604516: goto L_0x001f;
            case 1688123: goto L_0x0015;
            case 46737881: goto L_0x000b;
            default: goto L_0x000a;
        };
    L_0x000a:
        goto L_0x0033;
    L_0x000b:
        r0 = "1080P";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0033;
    L_0x0013:
        r4 = 3;
        goto L_0x0034;
    L_0x0015:
        r0 = "720P";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0033;
    L_0x001d:
        r4 = 2;
        goto L_0x0034;
    L_0x001f:
        r0 = "480P";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0033;
    L_0x0027:
        r4 = 1;
        goto L_0x0034;
    L_0x0029:
        r0 = "360P";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0033;
    L_0x0031:
        r4 = 0;
        goto L_0x0034;
    L_0x0033:
        r4 = -1;
    L_0x0034:
        r0 = "高清";
        if (r4 == 0) goto L_0x0045;
    L_0x0038:
        if (r4 == r3) goto L_0x0047;
    L_0x003a:
        if (r4 == r2) goto L_0x0042;
    L_0x003c:
        if (r4 == r1) goto L_0x003f;
    L_0x003e:
        goto L_0x0047;
    L_0x003f:
        r0 = "蓝光";
        goto L_0x0047;
    L_0x0042:
        r0 = "超清";
        goto L_0x0047;
    L_0x0045:
        r0 = "标清";
    L_0x0047:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.CommonUtils.getClarityText(java.lang.String):java.lang.String");
    }

    public static boolean checkStr(String str, boolean z) {
        String str2 = "";
        if (str.equals(str2) || str.replaceAll(ConstantUtils.PLACEHOLDER_STR_ONE, str2).equals(str2)) {
            return false;
        }
        return str.matches(z ? "[a-zA-Z0-9一-龥]+$" : "[一-龥 -~。|？|！|，|、|；|：|“|”|‘|’|（|）|《|》|〈|〉|【|】|『|』|「|」|﹃|﹄|〔|〕|…|—|～|﹏|￥]+$");
    }

    public static String checkSendStr(String str) {
        str = replaceInvalidStr(str);
        Pattern compile = Pattern.compile("[0-9]*");
        if (strLength(str) <= 6) {
            ToastUtils.showShort("多发点吧");
            return null;
        } else if (compile.matcher(str).matches()) {
            ToastUtils.showShort("怎么老是跟数字过不去呢,发点别的吧");
            return null;
        } else if (!equalStr(str)) {
            return str;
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
        View inflate = LayoutInflater.from(context).inflate(R$layout.ad_dialog, null);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R$id.loading_dialog);
        ((ImageView) inflate.findViewById(R$id.img_loading)).startAnimation(AnimationUtils.loadAnimation(context, R$anim.loading));
        PopupWindow popupWindow = new PopupWindow(context);
        popupWindow.setContentView(inflate);
        popupWindow.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#00000000")));
        context = new DisplayMetrics();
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
        StringBuilder stringBuilder;
        String str2;
        if (i2 == 1) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(i3);
            str2 = "集全";
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append("更新至");
            stringBuilder.append(i3);
            str2 = "集";
        }
        stringBuilder.append(str2);
        String stringBuilder2 = stringBuilder.toString();
        if (i != 24) {
            return stringBuilder2;
        }
        if (StringUtils.isNotEmpty(str) == 0) {
            return "";
        }
        if (i2 == 1) {
            i = new StringBuilder();
            i.append(i3);
            i2 = "期全";
        } else {
            i = new StringBuilder();
            i.append(NumberUtils.getLastFourText(str));
            i2 = "期";
        }
        i.append(i2);
        return i.toString();
    }

    public static String getRightEpisodeTitle(int i, int i2, int i3, String str) {
        StringBuilder stringBuilder;
        String str2;
        String str3 = "更新至";
        if (i2 == 1) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(i3);
            str2 = "集全";
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str3);
            stringBuilder.append(i3);
            str2 = "集";
        }
        stringBuilder.append(str2);
        String stringBuilder2 = stringBuilder.toString();
        if (i != 24) {
            return stringBuilder2;
        }
        if (StringUtils.isNotEmpty(str) == 0) {
            return "";
        }
        if (i2 == 1) {
            i = new StringBuilder();
            i.append(i3);
            i2 = "期全";
        } else {
            i = new StringBuilder();
            i.append(str3);
            i.append(NumberUtils.getDate(str));
            i2 = "期";
        }
        i.append(i2);
        return i.toString();
    }

    public static void drawTextRightImg(Context context, TextView textView, int i) {
        context = ContextCompat.getDrawable(context, i);
        context.setBounds(0, 0, context.getMinimumWidth(), context.getMinimumHeight());
        textView.setCompoundDrawables(null, null, context, null);
    }

    public static String splitHighlight(Context context, String str) {
        Matcher matcher = Pattern.compile("\\{(.*?)\\}").matcher(str);
        HashMap hashMap = null;
        while (matcher.find()) {
            if (hashMap == null) {
                hashMap = new HashMap();
            }
            hashMap.put(matcher.group(), Boolean.valueOf(true));
        }
        if (hashMap == null) {
            return str;
        }
        str = str.split("\\{|\\}");
        String str2 = "";
        String str3 = str2;
        for (int i = 0; i < str.length; i++) {
            if (!str[i].equals(str2)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str3);
                Object[] objArr = new Object[2];
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("{");
                stringBuilder2.append(str[i]);
                stringBuilder2.append(i.d);
                String str4 = "#";
                if (hashMap.get(stringBuilder2.toString()) != null) {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str4);
                    stringBuilder2.append(Integer.toHexString(context.getResources().getColor(R$color.theme)).substring(2));
                    str3 = stringBuilder2.toString();
                } else {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str4);
                    stringBuilder2.append(Integer.toHexString(context.getResources().getColor(R$color.text_33)).substring(2));
                    str3 = stringBuilder2.toString();
                }
                objArr[0] = str3;
                objArr[1] = str[i];
                stringBuilder.append(String.format("<font color=%s>%s</font>", objArr));
                str3 = stringBuilder.toString();
            }
        }
        return str3;
    }
}
