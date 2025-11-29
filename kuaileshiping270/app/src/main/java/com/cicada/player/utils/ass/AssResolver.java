package com.cicada.player.utils.ass;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.Html;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.exoplayer2.text.webvtt.CssParser;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class AssResolver {
    public static final String TEXT_PATTERN = "\\{[^\\{]+\\}";
    public static final Pattern pattern = Pattern.compile(TEXT_PATTERN);
    public AssHeader mAssHeader;
    public Map<String, Typeface> mFontTypeface = new HashMap();
    public TextViewPool mTextViewPool;

    public AssResolver(Context context) {
        this.mTextViewPool = new TextViewPool(context);
    }

    private String convertToHtmlText(String str, String str2) {
        String[] split;
        String str3;
        StringBuilder sb = new StringBuilder();
        String replaceAll = str.substring(str.indexOf(CssParser.RULE_START) + 1, str.lastIndexOf(CssParser.RULE_END)).replaceAll("\\\\", "\\$");
        if (replaceAll.contains("$")) {
            sb.append("<font");
            for (String str4 : replaceAll.split("\\$")) {
                if (str4.startsWith("fn")) {
                    String trim = str4.substring(2).trim();
                    sb.append(" face=\"");
                    sb.append(trim);
                    sb.append("\"");
                } else if (str4.startsWith("fs")) {
                    String trim2 = str4.substring(2).trim();
                    sb.append(" size=\"");
                    sb.append(trim2);
                    sb.append("\"");
                } else if (str4.startsWith("b1") || str4.startsWith("i1") || str4.startsWith("u1") || str4.startsWith("s1")) {
                    if (str4.startsWith("b1")) {
                        str2 = "<b>" + str2 + "</b>";
                    } else if (str4.startsWith("i1")) {
                        str2 = "<i>" + str2 + "</i>";
                    } else if (str4.startsWith("u1")) {
                        str2 = "<u>" + str2 + "</u>";
                    } else if (str4.startsWith("s1")) {
                        str2 = "<s>" + str2 + "</s>";
                    }
                } else if (str4.startsWith("c&H") || str4.startsWith("1c&H")) {
                    String trim3 = str4.substring(0, str4.lastIndexOf("&")).trim();
                    if (trim3.startsWith("c&H")) {
                        str3 = convertRgbColor(trim3.substring(3).trim());
                    } else {
                        str3 = convertRgbColor(trim3.substring(4).trim());
                    }
                    sb.append(" color=\"#");
                    sb.append(str3);
                    sb.append("\"");
                }
            }
            sb.append(">");
        }
        if (sb.length() > 0) {
            sb.append(str2);
            sb.append("</font>");
        } else {
            sb.append(str2);
        }
        return sb.toString();
    }

    private String parseSubtitleText(AssDialogue assDialogue) {
        String str;
        if (!pattern.matcher(assDialogue.mText).find()) {
            str = assDialogue.mText;
        } else if (assDialogue.mText.contains("{\\p0}")) {
            return "";
        } else {
            StringBuilder sb = new StringBuilder();
            String[] split = assDialogue.mText.split(TEXT_PATTERN, -1);
            Matcher matcher = pattern.matcher(assDialogue.mText);
            int i = 0;
            while (matcher.find()) {
                String group = matcher.group();
                if (i == 0 && !TextUtils.isEmpty(split[0])) {
                    sb.append(split[0]);
                }
                if (i < split.length) {
                    sb.append(convertToHtmlText(group, split[i + 1]));
                }
                i++;
            }
            if (i == 0 && split.length > 0 && !TextUtils.isEmpty(split[0])) {
                sb.append(split[0]);
            }
            while (true) {
                i++;
                if (i >= split.length) {
                    break;
                } else if (!TextUtils.isEmpty(split[i])) {
                    sb.append(split[i]);
                }
            }
            str = sb.toString();
        }
        return str.replaceAll(TEXT_PATTERN, "").replace("\\n", "<br />").replace("\\N", "<br />");
    }

    private int rgbaToArgb(int i) {
        return Color.parseColor(String.format("#%04x", Integer.valueOf((i >>> 8) | ((255 - (i & 255)) << 24))));
    }

    private void setStyle(TextView textView, AssStyle assStyle) {
        if (assStyle != null) {
            textView.setGravity(17);
            int i = 0;
            Typeface typeface = this.mFontTypeface.get(assStyle.mFontName);
            if (typeface != null) {
                textView.setTypeface(typeface);
            }
            int i2 = 2;
            textView.setTextSize(2, (float) Math.round(assStyle.mFontSize));
            int rgbaToArgb = rgbaToArgb(assStyle.mPrimaryColour);
            int i3 = assStyle.mSecondaryColour;
            textView.setTextColor(rgbaToArgb);
            int i4 = assStyle.mBold;
            if (i4 == -1) {
                i = 1;
            }
            int i5 = assStyle.mItalic;
            if (i5 != -1) {
                i2 = i;
            }
            if (i4 == -1 && i5 == -1) {
                i2 = 3;
            }
            textView.setTypeface(null, i2);
            if (assStyle.mUnderline == -1) {
                textView.setPaintFlags(textView.getPaintFlags() | 16);
            }
            if (assStyle.mStrikeOut == -1) {
                textView.setPaintFlags(textView.getPaintFlags() | 16);
            }
            int i6 = assStyle.mOutlineColour;
            double d = assStyle.mOutline;
            int i7 = assStyle.mBorderStyle;
            int i8 = assStyle.mBackColour;
            double d2 = assStyle.mShadow;
            if (i7 == 1) {
                float f = (float) d2;
                textView.setShadowLayer(0.0f, f, f, i8);
            }
            textView.setScaleX((float) assStyle.mScaleX);
            textView.setScaleY((float) assStyle.mScaleY);
            textView.setRotation((float) assStyle.mAngle);
            int i9 = assStyle.mAlignment;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            switch (i9) {
                case 1:
                    layoutParams.addRule(12);
                    layoutParams.addRule(9);
                    break;
                case 2:
                    layoutParams.addRule(12);
                    layoutParams.addRule(14);
                    break;
                case 3:
                    layoutParams.addRule(12);
                    layoutParams.addRule(11);
                    break;
                case 4:
                    layoutParams.addRule(15);
                    layoutParams.addRule(9);
                    break;
                case 5:
                    layoutParams.addRule(13);
                    break;
                case 6:
                    layoutParams.addRule(15);
                    layoutParams.addRule(11);
                    break;
                case 7:
                    layoutParams.addRule(10);
                    layoutParams.addRule(9);
                    break;
                case 8:
                    layoutParams.addRule(10);
                    layoutParams.addRule(14);
                    break;
                case 9:
                    layoutParams.addRule(10);
                    layoutParams.addRule(11);
                    break;
            }
            layoutParams.leftMargin = assStyle.mMarginL;
            layoutParams.rightMargin = assStyle.mMarginR;
            layoutParams.topMargin = assStyle.mMarginV;
            int i10 = assStyle.mEncoding;
            textView.setLayoutParams(layoutParams);
        }
    }

    public String convertRgbColor(String str) {
        if (str.length() == 8) {
            return str.substring(6, 8) + str.substring(4, 6) + str.substring(2, 4);
        }
        return str.substring(4, 6) + str.substring(2, 4) + str.substring(0, 2);
    }

    public void destroy() {
    }

    public void dismiss(TextView textView) {
        TextViewPool textViewPool = this.mTextViewPool;
        if (textViewPool != null) {
            textViewPool.recycle(textView);
        }
    }

    public void initTextViewStyle(TextView textView, AssHeader assHeader, AssDialogue assDialogue) {
        Map<String, AssStyle> map = assHeader.mStyles;
        if (map != null) {
            setStyle(textView, map.get(assDialogue.mStyle.replace("*", "")));
        }
    }

    public TextView setAssDialog(String str) {
        AssDialogue parseAssDialogue = AssUtils.parseAssDialogue(this.mAssHeader, str);
        String str2 = parseAssDialogue.mText;
        Matcher matcher = pattern.matcher(str2);
        TextView obtain = this.mTextViewPool.obtain();
        initTextViewStyle(obtain, this.mAssHeader, parseAssDialogue);
        if (matcher.find()) {
            obtain.setText(Html.fromHtml(parseSubtitleText(parseAssDialogue)));
        } else {
            obtain.setText(str2);
        }
        return obtain;
    }

    public void setAssHeaders(String str) {
        this.mAssHeader = AssUtils.parseAssHeader(str);
    }

    public void setFontTypeMap(Map<String, Typeface> map) {
        this.mFontTypeface = map;
    }
}
