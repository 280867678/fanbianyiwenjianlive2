package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.text.CaptionStyleCompat;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.ui.SpannedToHtmlConverter;
import com.google.android.exoplayer2.ui.SubtitleView;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Charsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.eclipse.jetty.http.MimeTypes;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes7.dex */
public final class WebViewSubtitleOutput extends FrameLayout implements SubtitleView.Output {
    private static final float CSS_LINE_HEIGHT = 1.2f;
    private static final String DEFAULT_BACKGROUND_CSS_CLASS = "default_bg";
    private float bottomPaddingFraction;
    private final CanvasSubtitleOutput canvasSubtitleOutput;
    private float defaultTextSize;
    private int defaultTextSizeType;
    private CaptionStyleCompat style;
    private List<Cue> textCues;
    private final WebView webView;

    private static int anchorTypeToTranslatePercent(int i) {
        if (i != 1) {
            return i != 2 ? 0 : -100;
        }
        return -50;
    }

    private static String convertVerticalTypeToCss(int i) {
        return i != 1 ? i != 2 ? "horizontal-tb" : "vertical-lr" : "vertical-rl";
    }

    public WebViewSubtitleOutput(Context context) {
        this(context, null);
    }

    public WebViewSubtitleOutput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.textCues = Collections.emptyList();
        this.style = CaptionStyleCompat.DEFAULT;
        this.defaultTextSize = 0.0533f;
        this.defaultTextSizeType = 0;
        this.bottomPaddingFraction = 0.08f;
        CanvasSubtitleOutput canvasSubtitleOutput = new CanvasSubtitleOutput(context, attributeSet);
        this.canvasSubtitleOutput = canvasSubtitleOutput;
        WebView webView = new WebView(this, context, attributeSet) { // from class: com.google.android.exoplayer2.ui.WebViewSubtitleOutput.1
            @Override // android.webkit.WebView, android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent) {
                super.onTouchEvent(motionEvent);
                return false;
            }

            @Override // android.view.View
            public boolean performClick() {
                super.performClick();
                return false;
            }
        };
        this.webView = webView;
        webView.setBackgroundColor(0);
        addView(canvasSubtitleOutput);
        addView(webView);
    }

    @Override // com.google.android.exoplayer2.ui.SubtitleView.Output
    public void update(List<Cue> list, CaptionStyleCompat captionStyleCompat, float f, int i, float f2) {
        this.style = captionStyleCompat;
        this.defaultTextSize = f;
        this.defaultTextSizeType = i;
        this.bottomPaddingFraction = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            Cue cue = list.get(i2);
            if (cue.bitmap != null) {
                arrayList.add(cue);
            } else {
                arrayList2.add(cue);
            }
        }
        if (!this.textCues.isEmpty() || !arrayList2.isEmpty()) {
            this.textCues = arrayList2;
            updateWebView();
        }
        this.canvasSubtitleOutput.update(arrayList, captionStyleCompat, f, i, f2);
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || this.textCues.isEmpty()) {
            return;
        }
        updateWebView();
    }

    public void destroy() {
        this.webView.destroy();
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0152, code lost:
        if (r13 != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0157, code lost:
        r19 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0159, code lost:
        r20 = r21;
        r21 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0155, code lost:
        if (r13 != false) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updateWebView() {
        String formatInvariant;
        int i;
        boolean z;
        String str;
        int i2;
        String str2;
        int i3;
        Iterator it;
        WebViewSubtitleOutput webViewSubtitleOutput = this;
        StringBuilder sb = new StringBuilder();
        char c = 0;
        String convertTextSizeToCss = webViewSubtitleOutput.convertTextSizeToCss(webViewSubtitleOutput.defaultTextSizeType, webViewSubtitleOutput.defaultTextSize);
        int i4 = 1;
        float f = CSS_LINE_HEIGHT;
        sb.append(Util.formatInvariant("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2fem;text-shadow:%s;'>", HtmlUtils.toCssRgba(webViewSubtitleOutput.style.foregroundColor), convertTextSizeToCss, Float.valueOf((float) CSS_LINE_HEIGHT), convertCaptionStyleToCssTextShadow(webViewSubtitleOutput.style)));
        HashMap hashMap = new HashMap();
        hashMap.put(HtmlUtils.cssAllClassDescendantsSelector(DEFAULT_BACKGROUND_CSS_CLASS), Util.formatInvariant("background-color:%s;", HtmlUtils.toCssRgba(webViewSubtitleOutput.style.backgroundColor)));
        int i5 = 0;
        while (i5 < webViewSubtitleOutput.textCues.size()) {
            Cue cue = webViewSubtitleOutput.textCues.get(i5);
            float f2 = cue.position != -3.4028235E38f ? cue.position * 100.0f : 50.0f;
            int anchorTypeToTranslatePercent = anchorTypeToTranslatePercent(cue.positionAnchor);
            if (cue.line != -3.4028235E38f) {
                if (cue.lineType == i4) {
                    if (cue.line >= 0.0f) {
                        Object[] objArr = new Object[i4];
                        objArr[c] = Float.valueOf(cue.line * f);
                        formatInvariant = Util.formatInvariant("%.2fem", objArr);
                        i = 0;
                    } else {
                        Object[] objArr2 = new Object[i4];
                        objArr2[c] = Float.valueOf(((-cue.line) - 1.0f) * f);
                        formatInvariant = Util.formatInvariant("%.2fem", objArr2);
                        i = 0;
                        z = true;
                        if (cue.size == -3.4028235E38f) {
                            Object[] objArr3 = new Object[i4];
                            objArr3[c] = Float.valueOf(cue.size * 100.0f);
                            str = Util.formatInvariant("%.2f%%", objArr3);
                        } else {
                            str = "fit-content";
                        }
                        String convertAlignmentToCss = convertAlignmentToCss(cue.textAlignment);
                        String convertVerticalTypeToCss = convertVerticalTypeToCss(cue.verticalType);
                        String convertTextSizeToCss2 = webViewSubtitleOutput.convertTextSizeToCss(cue.textSizeType, cue.textSize);
                        String cssRgba = HtmlUtils.toCssRgba(!cue.windowColorSet ? cue.windowColor : webViewSubtitleOutput.style.windowColor);
                        int i6 = i;
                        i2 = cue.verticalType;
                        String str3 = TtmlNode.RIGHT;
                        String str4 = TtmlNode.LEFT;
                        String str5 = "top";
                        if (i2 == 1) {
                            if (i2 != 2) {
                                if (z) {
                                    str5 = "bottom";
                                }
                            }
                        }
                        if (cue.verticalType != 2 || cue.verticalType == 1) {
                            str2 = "height";
                            i3 = i6;
                            i6 = anchorTypeToTranslatePercent;
                        } else {
                            str2 = "width";
                            i3 = anchorTypeToTranslatePercent;
                        }
                        SpannedToHtmlConverter.HtmlAndCss convert = SpannedToHtmlConverter.convert(cue.text, getContext().getResources().getDisplayMetrics().density);
                        it = hashMap.keySet().iterator();
                        while (it.hasNext()) {
                            Iterator it2 = it;
                            String str6 = (String) it.next();
                            String str7 = (String) hashMap.put(str6, (String) hashMap.get(str6));
                            Assertions.checkState(str7 == null || str7.equals(hashMap.get(str6)));
                            it = it2;
                        }
                        sb.append(Util.formatInvariant("<div style='position:absolute;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%);'>", str4, Float.valueOf(f2), str5, formatInvariant, str2, str, convertAlignmentToCss, convertVerticalTypeToCss, convertTextSizeToCss2, cssRgba, Integer.valueOf(i3), Integer.valueOf(i6)));
                        sb.append(Util.formatInvariant("<span class='%s'>", DEFAULT_BACKGROUND_CSS_CLASS));
                        sb.append(convert.html);
                        sb.append("</span>");
                        sb.append("</div>");
                        i5++;
                        f = CSS_LINE_HEIGHT;
                        c = 0;
                        webViewSubtitleOutput = this;
                        i4 = 1;
                    }
                } else {
                    Object[] objArr4 = new Object[i4];
                    objArr4[c] = Float.valueOf(cue.line * 100.0f);
                    formatInvariant = Util.formatInvariant("%.2f%%", objArr4);
                    if (cue.verticalType == i4) {
                        i = -anchorTypeToTranslatePercent(cue.lineAnchor);
                    } else {
                        i = anchorTypeToTranslatePercent(cue.lineAnchor);
                    }
                }
            } else {
                Object[] objArr5 = new Object[i4];
                objArr5[c] = Float.valueOf((1.0f - webViewSubtitleOutput.bottomPaddingFraction) * 100.0f);
                formatInvariant = Util.formatInvariant("%.2f%%", objArr5);
                i = -100;
            }
            z = false;
            if (cue.size == -3.4028235E38f) {
            }
            String convertAlignmentToCss2 = convertAlignmentToCss(cue.textAlignment);
            String convertVerticalTypeToCss2 = convertVerticalTypeToCss(cue.verticalType);
            String convertTextSizeToCss22 = webViewSubtitleOutput.convertTextSizeToCss(cue.textSizeType, cue.textSize);
            String cssRgba2 = HtmlUtils.toCssRgba(!cue.windowColorSet ? cue.windowColor : webViewSubtitleOutput.style.windowColor);
            int i62 = i;
            i2 = cue.verticalType;
            String str32 = TtmlNode.RIGHT;
            String str42 = TtmlNode.LEFT;
            String str52 = "top";
            if (i2 == 1) {
            }
            if (cue.verticalType != 2) {
            }
            str2 = "height";
            i3 = i62;
            i62 = anchorTypeToTranslatePercent;
            SpannedToHtmlConverter.HtmlAndCss convert2 = SpannedToHtmlConverter.convert(cue.text, getContext().getResources().getDisplayMetrics().density);
            it = hashMap.keySet().iterator();
            while (it.hasNext()) {
            }
            sb.append(Util.formatInvariant("<div style='position:absolute;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%);'>", str42, Float.valueOf(f2), str52, formatInvariant, str2, str, convertAlignmentToCss2, convertVerticalTypeToCss2, convertTextSizeToCss22, cssRgba2, Integer.valueOf(i3), Integer.valueOf(i62)));
            sb.append(Util.formatInvariant("<span class='%s'>", DEFAULT_BACKGROUND_CSS_CLASS));
            sb.append(convert2.html);
            sb.append("</span>");
            sb.append("</div>");
            i5++;
            f = CSS_LINE_HEIGHT;
            c = 0;
            webViewSubtitleOutput = this;
            i4 = 1;
        }
        sb.append("</div></body></html>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<html><head><style>");
        for (String str8 : hashMap.keySet()) {
            sb2.append(str8);
            sb2.append("{");
            sb2.append((String) hashMap.get(str8));
            sb2.append("}");
        }
        sb2.append("</style></head>");
        sb.insert(0, sb2.toString());
        this.webView.loadData(Base64.encodeToString(sb.toString().getBytes(Charsets.UTF_8), 1), MimeTypes.TEXT_HTML, "base64");
    }

    private String convertTextSizeToCss(int i, float f) {
        float resolveTextSize = SubtitleViewUtils.resolveTextSize(i, f, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return resolveTextSize == -3.4028235E38f ? "unset" : Util.formatInvariant("%.2fpx", Float.valueOf(resolveTextSize / getContext().getResources().getDisplayMetrics().density));
    }

    private static String convertCaptionStyleToCssTextShadow(CaptionStyleCompat captionStyleCompat) {
        int i = captionStyleCompat.edgeType;
        if (i != 1) {
            if (i == 2) {
                return Util.formatInvariant("0.1em 0.12em 0.15em %s", HtmlUtils.toCssRgba(captionStyleCompat.edgeColor));
            }
            if (i == 3) {
                return Util.formatInvariant("0.06em 0.08em 0.15em %s", HtmlUtils.toCssRgba(captionStyleCompat.edgeColor));
            }
            return i != 4 ? "unset" : Util.formatInvariant("-0.05em -0.05em 0.15em %s", HtmlUtils.toCssRgba(captionStyleCompat.edgeColor));
        }
        return Util.formatInvariant("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", HtmlUtils.toCssRgba(captionStyleCompat.edgeColor));
    }

    /* renamed from: com.google.android.exoplayer2.ui.WebViewSubtitleOutput$2 */
    /* loaded from: classes7.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$android$text$Layout$Alignment;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            $SwitchMap$android$text$Layout$Alignment = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$text$Layout$Alignment[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$text$Layout$Alignment[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static String convertAlignmentToCss(Layout.Alignment alignment) {
        if (alignment == null) {
            return TtmlNode.CENTER;
        }
        int i = AnonymousClass2.$SwitchMap$android$text$Layout$Alignment[alignment.ordinal()];
        return i != 1 ? i != 2 ? TtmlNode.CENTER : TtmlNode.END : TtmlNode.START;
    }
}
