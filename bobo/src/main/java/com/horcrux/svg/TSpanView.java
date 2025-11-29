package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewParent;
import com.facebook.common.util.UriUtil;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.views.text.ReactFontManager;
import com.gg.ssp.video.a.x;
import com.horcrux.svg.TextProperties;
import java.text.Bidi;
import java.util.ArrayList;
import javax.annotation.Nullable;

/* access modifiers changed from: package-private */
@SuppressLint({"ViewConstructor"})
public class TSpanView extends TextView {
    private static final String FONTS = "fonts/";
    private static final String OTF = ".otf";
    private static final String TTF = ".ttf";
    static final String additionalLigatures = "'hlig', 'cala', ";
    static final String defaultFeatures = "'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', ";
    static final String disableDiscretionaryLigatures = "'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, ";
    static final String fontWeightTag = "'wght' ";
    private static final double radToDeg = 57.29577951308232d;
    static final String requiredFontFeatures = "'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk',";
    private static final double tau = 6.283185307179586d;
    private final AssetManager assets = this.mContext.getResources().getAssets();
    private final ArrayList<String> emoji = new ArrayList<>();
    private final ArrayList<Matrix> emojiTransforms = new ArrayList<>();
    private Path mCachedPath;
    @Nullable
    String mContent;
    private TextPathView textPath;

    public TSpanView(ReactContext reactContext) {
        super(reactContext);
    }

    @ReactProp(name = UriUtil.LOCAL_CONTENT_SCHEME)
    public void setContent(@Nullable String str) {
        this.mContent = str;
        invalidate();
    }

    @Override // com.horcrux.svg.VirtualView, com.horcrux.svg.TextView
    public void invalidate() {
        this.mCachedPath = null;
        super.invalidate();
    }

    /* access modifiers changed from: package-private */
    @Override // com.horcrux.svg.VirtualView, com.horcrux.svg.TextView
    public void clearCache() {
        this.mCachedPath = null;
        super.clearCache();
    }

    /* access modifiers changed from: package-private */
    @Override // com.horcrux.svg.VirtualView, com.horcrux.svg.RenderableView, com.horcrux.svg.TextView, com.horcrux.svg.GroupView
    public void draw(Canvas canvas, Paint paint, float f) {
        if (this.mContent == null) {
            clip(canvas, paint);
            drawGroup(canvas, paint, f);
        } else if (this.mInlineSize == null || this.mInlineSize.value == 0.0d) {
            int size = this.emoji.size();
            if (size > 0) {
                applyTextPropertiesToPaint(paint, getTextRootGlyphContext().getFont());
                for (int i = 0; i < size; i++) {
                    canvas.save();
                    canvas.concat(this.emojiTransforms.get(i));
                    canvas.drawText(this.emoji.get(i), 0.0f, 0.0f, paint);
                    canvas.restore();
                }
            }
            drawPath(canvas, paint, f);
        } else {
            drawWrappedText(canvas, paint);
        }
    }

    private void drawWrappedText(Canvas canvas, Paint paint) {
        Layout.Alignment alignment;
        GlyphContext textRootGlyphContext = getTextRootGlyphContext();
        pushGlyphContext();
        FontData font = textRootGlyphContext.getFont();
        TextPaint textPaint = new TextPaint(paint);
        applyTextPropertiesToPaint(textPaint, font);
        applySpacingAndFeatures(textPaint, font);
        double fontSize = textRootGlyphContext.getFontSize();
        int i = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[font.textAnchor.ordinal()];
        if (i == 2) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (i != 3) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout staticLayout = getStaticLayout(textPaint, alignment, true, new SpannableString(this.mContent), (int) PropHelper.fromRelative(this.mInlineSize, (double) canvas.getWidth(), 0.0d, (double) this.mScale, fontSize));
        int lineAscent = staticLayout.getLineAscent(0);
        double nextY = textRootGlyphContext.nextY();
        double d = (double) lineAscent;
        Double.isNaN(d);
        popGlyphContext();
        canvas.save();
        canvas.translate((float) textRootGlyphContext.nextX(0.0d), (float) (nextY + d));
        staticLayout.draw(canvas);
        canvas.restore();
    }

    private StaticLayout getStaticLayout(TextPaint textPaint, Layout.Alignment alignment, boolean z, SpannableString spannableString, int i) {
        if (Build.VERSION.SDK_INT < 23) {
            return new StaticLayout(spannableString, textPaint, i, alignment, 1.0f, 0.0f, z);
        }
        return StaticLayout.Builder.obtain(spannableString, 0, spannableString.length(), textPaint, i).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(z).setBreakStrategy(1).setHyphenationFrequency(1).build();
    }

    public static String visualToLogical(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        Bidi bidi = new Bidi(str, -2);
        if (bidi.isLeftToRight()) {
            return str;
        }
        int runCount = bidi.getRunCount();
        byte[] bArr = new byte[runCount];
        Integer[] numArr = new Integer[runCount];
        for (int i = 0; i < runCount; i++) {
            bArr[i] = (byte) bidi.getRunLevel(i);
            numArr[i] = Integer.valueOf(i);
        }
        Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < runCount; i2++) {
            int intValue = numArr[i2].intValue();
            int runStart = bidi.getRunStart(intValue);
            int runLimit = bidi.getRunLimit(intValue);
            if ((bArr[intValue] & 1) != 0) {
                while (true) {
                    runLimit--;
                    if (runLimit < runStart) {
                        break;
                    }
                    sb.append(str.charAt(runLimit));
                }
            } else {
                sb.append((CharSequence) str, runStart, runLimit);
            }
        }
        return sb.toString();
    }

    /* access modifiers changed from: package-private */
    @Override // com.horcrux.svg.VirtualView, com.horcrux.svg.RenderableView, com.horcrux.svg.TextView, com.horcrux.svg.GroupView
    public Path getPath(Canvas canvas, Paint paint) {
        Path path = this.mCachedPath;
        if (path != null) {
            return path;
        }
        if (this.mContent == null) {
            this.mCachedPath = getGroupPath(canvas, paint);
            return this.mCachedPath;
        }
        setupTextPath();
        pushGlyphContext();
        this.mCachedPath = getLinePath(visualToLogical(this.mContent), paint, canvas);
        popGlyphContext();
        return this.mCachedPath;
    }

    /* access modifiers changed from: package-private */
    @Override // com.horcrux.svg.TextView
    public double getSubtreeTextChunksTotalAdvance(Paint paint) {
        if (!Double.isNaN(this.cachedAdvance)) {
            return this.cachedAdvance;
        }
        String str = this.mContent;
        double d = 0.0d;
        if (str == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt instanceof TextView) {
                    d += ((TextView) childAt).getSubtreeTextChunksTotalAdvance(paint);
                }
            }
            this.cachedAdvance = d;
            return d;
        } else if (str.length() == 0) {
            this.cachedAdvance = 0.0d;
            return 0.0d;
        } else {
            FontData font = getTextRootGlyphContext().getFont();
            applyTextPropertiesToPaint(paint, font);
            applySpacingAndFeatures(paint, font);
            this.cachedAdvance = (double) paint.measureText(str);
            return this.cachedAdvance;
        }
    }

    private void applySpacingAndFeatures(Paint paint, FontData fontData) {
        if (Build.VERSION.SDK_INT >= 21) {
            double d = fontData.letterSpacing;
            double d2 = fontData.fontSize;
            double d3 = (double) this.mScale;
            Double.isNaN(d3);
            paint.setLetterSpacing((float) (d / (d2 * d3)));
            if (d == 0.0d && fontData.fontVariantLigatures == TextProperties.FontVariantLigatures.normal) {
                paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'hlig', 'cala', " + fontData.fontFeatureSettings);
            } else {
                paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, " + fontData.fontFeatureSettings);
            }
            if (Build.VERSION.SDK_INT >= 26) {
                paint.setFontVariationSettings(fontWeightTag + fontData.absoluteFontWeight + fontData.fontVariationSettings);
            }
        }
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x0291  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x02ed A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x0342  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x025e  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x027d  */
    private Path getLinePath(String str, Paint paint, Canvas canvas) {
        double d;
        boolean z;
        PathMeasure pathMeasure;
        PathMeasure pathMeasure2;
        GlyphContext glyphContext;
        float[] fArr;
        GlyphPathBag glyphPathBag;
        boolean[] zArr;
        double d2;
        double d3;
        boolean z2;
        int i;
        double d4;
        double d5;
        int i2;
        int i3;
        boolean z3;
        String str2;
        int i4;
        char c;
        GlyphContext glyphContext2;
        double d6;
        double d7;
        int i5;
        double d8;
        GlyphContext glyphContext3;
        PathMeasure pathMeasure3;
        int i6;
        double d9;
        Matrix matrix;
        int i7;
        float[] fArr2;
        Paint paint2;
        TSpanView tSpanView;
        Path path;
        float[] fArr3;
        Matrix matrix2;
        GlyphPathBag glyphPathBag2;
        double d10;
        GlyphContext glyphContext4;
        double d11;
        String str3;
        double d12;
        PathMeasure pathMeasure4;
        Path path2;
        String str4;
        Path path3;
        boolean z4;
        double d13;
        int i8;
        double d14;
        int i9;
        int hashCode;
        char c2;
        double d15;
        TSpanView tSpanView2 = this;
        Paint paint3 = paint;
        int length = str.length();
        Path path4 = new Path();
        tSpanView2.emoji.clear();
        tSpanView2.emojiTransforms.clear();
        if (length == 0) {
            return path4;
        }
        boolean z5 = tSpanView2.textPath != null;
        if (z5) {
            PathMeasure pathMeasure5 = new PathMeasure(tSpanView2.textPath.getTextPath(canvas, paint3), false);
            double length2 = (double) pathMeasure5.getLength();
            boolean isClosed = pathMeasure5.isClosed();
            if (length2 == 0.0d) {
                return path4;
            }
            pathMeasure = pathMeasure5;
            d = length2;
            z = isClosed;
        } else {
            pathMeasure = null;
            d = 0.0d;
            z = false;
        }
        GlyphContext textRootGlyphContext = getTextRootGlyphContext();
        FontData font = textRootGlyphContext.getFont();
        tSpanView2.applyTextPropertiesToPaint(paint3, font);
        GlyphPathBag glyphPathBag3 = new GlyphPathBag(paint3);
        boolean[] zArr2 = new boolean[length];
        char[] charArray = str.toCharArray();
        Path path5 = path4;
        double d16 = font.kerning;
        double d17 = font.wordSpacing;
        double d18 = font.letterSpacing;
        boolean z6 = !font.manualKerning;
        boolean z7 = d18 == 0.0d && font.fontVariantLigatures == TextProperties.FontVariantLigatures.normal;
        if (Build.VERSION.SDK_INT >= 21) {
            if (z7) {
                paint3.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'hlig', 'cala', " + font.fontFeatureSettings);
            } else {
                paint3.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, " + font.fontFeatureSettings);
            }
            if (Build.VERSION.SDK_INT >= 26) {
                paint3.setFontVariationSettings(fontWeightTag + font.absoluteFontWeight + font.fontVariationSettings);
            }
        }
        ReadableMap readableMap = font.fontData;
        float[] fArr4 = new float[length];
        paint3.getTextWidths(str, fArr4);
        TextProperties.TextAnchor textAnchor = font.textAnchor;
        double d19 = d18;
        double subtreeTextChunksTotalAdvance = getTextAnchorRoot().getSubtreeTextChunksTotalAdvance(paint3);
        double textAnchorOffset = tSpanView2.getTextAnchorOffset(textAnchor, subtreeTextChunksTotalAdvance);
        double fontSize = textRootGlyphContext.getFontSize();
        if (z5) {
            boolean z8 = tSpanView2.textPath.getMidLine() == TextProperties.TextPathMidLine.sharp;
            int i10 = tSpanView2.textPath.getSide() == TextProperties.TextPathSide.right ? -1 : 1;
            fArr = fArr4;
            glyphPathBag = glyphPathBag3;
            zArr = zArr2;
            pathMeasure2 = pathMeasure;
            glyphContext = textRootGlyphContext;
            double absoluteStartOffset = getAbsoluteStartOffset(tSpanView2.textPath.getStartOffset(), d, fontSize);
            textAnchorOffset += absoluteStartOffset;
            if (z) {
                double d20 = absoluteStartOffset + (textAnchor == TextProperties.TextAnchor.middle ? -(d / 2.0d) : 0.0d);
                d3 = d20 + d;
                d2 = d20;
            } else {
                d3 = d;
                d2 = 0.0d;
            }
            z2 = z8;
            i = i10;
        } else {
            fArr = fArr4;
            pathMeasure2 = pathMeasure;
            glyphContext = textRootGlyphContext;
            glyphPathBag = glyphPathBag3;
            zArr = zArr2;
            d3 = d;
            d2 = 0.0d;
            i = 1;
            z2 = false;
        }
        double d21 = 1.0d;
        if (tSpanView2.mTextLength != null) {
            d5 = d;
            d4 = d2;
            double fromRelative = PropHelper.fromRelative(tSpanView2.mTextLength, (double) canvas.getWidth(), 0.0d, (double) tSpanView2.mScale, fontSize);
            if (fromRelative < 0.0d) {
                throw new IllegalArgumentException("Negative textLength value");
            } else if (AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust[tSpanView2.mLengthAdjust.ordinal()] != 2) {
                double d22 = (double) (length - 1);
                Double.isNaN(d22);
                d19 += (fromRelative - subtreeTextChunksTotalAdvance) / d22;
            } else {
                d21 = fromRelative / subtreeTextChunksTotalAdvance;
            }
        } else {
            d4 = d2;
            d5 = d;
        }
        double d23 = (double) i;
        Double.isNaN(d23);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        double d24 = (double) fontMetrics.descent;
        double d25 = d21 * d23;
        double d26 = (double) fontMetrics.leading;
        Double.isNaN(d24);
        Double.isNaN(d26);
        double d27 = d26 + d24;
        int i11 = i;
        double d28 = (double) ((-fontMetrics.ascent) + fontMetrics.leading);
        double d29 = (double) (-fontMetrics.top);
        Double.isNaN(d29);
        double d30 = d29 + d27;
        String baselineShift = getBaselineShift();
        TextProperties.AlignmentBaseline alignmentBaseline = getAlignmentBaseline();
        if (alignmentBaseline != null) {
            switch (alignmentBaseline) {
                case textBottom:
                case afterEdge:
                case textAfterEdge:
                    Double.isNaN(d24);
                    d28 = -d24;
                    break;
                case ideographic:
                    Double.isNaN(d24);
                    d28 = -d24;
                    break;
                case middle:
                    Rect rect = new Rect();
                    paint3.getTextBounds(x.a, 0, 1, rect);
                    double height = (double) rect.height();
                    Double.isNaN(height);
                    d28 = height / 2.0d;
                    break;
                case central:
                    Double.isNaN(d28);
                    Double.isNaN(d24);
                    d28 = (d28 - d24) / 2.0d;
                    break;
                case mathematical:
                    d15 = 0.5d;
                    Double.isNaN(d28);
                    d28 *= d15;
                    break;
                case hanging:
                    d15 = 0.8d;
                    Double.isNaN(d28);
                    d28 *= d15;
                    break;
                case bottom:
                    d28 = d27;
                    break;
                case center:
                    d28 = d30 / 2.0d;
                    break;
                case top:
                    d28 = d29;
                    break;
            }
            if (!(baselineShift == null || baselineShift.isEmpty() || (i9 = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[alignmentBaseline.ordinal()]) == 14 || i9 == 16)) {
                hashCode = baselineShift.hashCode();
                if (hashCode == -1720785339) {
                    if (hashCode != 114240) {
                        if (hashCode == 109801339 && baselineShift.equals("super")) {
                            c2 = 1;
                            if (c2 != 0) {
                                if (c2 != 1) {
                                    if (c2 != 2) {
                                        double d31 = (double) tSpanView2.mScale;
                                        Double.isNaN(d31);
                                        d28 -= PropHelper.fromRelative(baselineShift, d31 * fontSize, (double) tSpanView2.mScale, fontSize);
                                    }
                                } else if (readableMap != null && readableMap.hasKey("tables") && readableMap.hasKey("unitsPerEm")) {
                                    int i12 = readableMap.getInt("unitsPerEm");
                                    ReadableMap map = readableMap.getMap("tables");
                                    if (map.hasKey("os2")) {
                                        ReadableMap map2 = map.getMap("os2");
                                        if (map2.hasKey("ySuperscriptYOffset")) {
                                            double d32 = map2.getDouble("ySuperscriptYOffset");
                                            double d33 = (double) tSpanView2.mScale;
                                            Double.isNaN(d33);
                                            double d34 = d33 * fontSize * d32;
                                            double d35 = (double) i12;
                                            Double.isNaN(d35);
                                            d28 -= d34 / d35;
                                        }
                                    }
                                }
                            } else if (readableMap != null && readableMap.hasKey("tables") && readableMap.hasKey("unitsPerEm")) {
                                int i13 = readableMap.getInt("unitsPerEm");
                                ReadableMap map3 = readableMap.getMap("tables");
                                if (map3.hasKey("os2")) {
                                    ReadableMap map4 = map3.getMap("os2");
                                    if (map4.hasKey("ySubscriptYOffset")) {
                                        double d36 = map4.getDouble("ySubscriptYOffset");
                                        double d37 = (double) tSpanView2.mScale;
                                        Double.isNaN(d37);
                                        double d38 = d37 * fontSize * d36;
                                        double d39 = (double) i13;
                                        Double.isNaN(d39);
                                        d28 += d38 / d39;
                                    }
                                }
                            }
                        }
                    } else if (baselineShift.equals("sub")) {
                        c2 = 0;
                        if (c2 != 0) {
                        }
                    }
                } else if (baselineShift.equals("baseline")) {
                    c2 = 2;
                    if (c2 != 0) {
                    }
                }
                c2 = 65535;
                if (c2 != 0) {
                }
            }
            Matrix matrix3 = new Matrix();
            Matrix matrix4 = new Matrix();
            Matrix matrix5 = new Matrix();
            float[] fArr5 = new float[9];
            float[] fArr6 = new float[9];
            i2 = 0;
            while (i2 < length) {
                char c3 = charArray[i2];
                String valueOf = String.valueOf(c3);
                boolean z9 = zArr[i2];
                float f = 0.0f;
                if (z9) {
                    str2 = "";
                    i3 = length;
                    z3 = false;
                } else {
                    String str5 = valueOf;
                    int i14 = i2;
                    z3 = false;
                    while (true) {
                        i14++;
                        if (i14 >= length || fArr[i14] > f) {
                            i3 = length;
                            str2 = str5;
                        } else {
                            str5 = str5 + charArray[i14];
                            zArr[i14] = true;
                            length = length;
                            f = 0.0f;
                            z3 = true;
                        }
                    }
                    i3 = length;
                    str2 = str5;
                }
                double measureText = (double) paint3.measureText(str2);
                Double.isNaN(measureText);
                double d40 = measureText * d21;
                if (z6) {
                    i4 = i2;
                    double d41 = (double) fArr[i2];
                    Double.isNaN(d41);
                    d16 = (d41 * d21) - d40;
                } else {
                    i4 = i2;
                }
                boolean z10 = c3 == ' ';
                double d42 = d40 + (z10 ? d17 : 0.0d) + d19;
                if (z9) {
                    c = c3;
                    d6 = 0.0d;
                    glyphContext2 = glyphContext;
                } else {
                    glyphContext2 = glyphContext;
                    c = c3;
                    d6 = d16 + d42;
                }
                double nextX = glyphContext2.nextX(d6);
                double nextY = glyphContext2.nextY();
                double nextDeltaX = glyphContext2.nextDeltaX();
                double nextDeltaY = glyphContext2.nextDeltaY();
                double nextRotation = glyphContext2.nextRotation();
                if (z9 || z10) {
                    fArr2 = fArr6;
                    fArr3 = fArr5;
                    matrix2 = matrix4;
                    d9 = d17;
                    i6 = i3;
                    glyphPathBag2 = glyphPathBag;
                    pathMeasure3 = pathMeasure2;
                    i7 = i11;
                    tSpanView = this;
                    paint2 = paint;
                    d7 = d25;
                    d8 = d5;
                    i5 = i4;
                    glyphContext3 = glyphContext2;
                    path = path5;
                    matrix = matrix5;
                } else {
                    Double.isNaN(d23);
                    Double.isNaN(d23);
                    double d43 = d40 * d23;
                    Double.isNaN(d23);
                    double d44 = (textAnchorOffset + ((nextX + nextDeltaX) * d23)) - (d42 * d23);
                    if (z5) {
                        glyphContext4 = glyphContext2;
                        double d45 = d44 + d43;
                        double d46 = d43 / 2.0d;
                        d11 = nextRotation;
                        double d47 = d44 + d46;
                        if (d47 <= d3 && d47 >= d4) {
                            str3 = str2;
                            if (z2) {
                                pathMeasure2.getMatrix((float) d47, matrix4, 3);
                                pathMeasure4 = pathMeasure2;
                                matrix2 = matrix4;
                                d10 = d5;
                            } else {
                                pathMeasure4 = pathMeasure2;
                                if (d44 < 0.0d) {
                                    d13 = d46;
                                    pathMeasure4.getMatrix(0.0f, matrix3, 3);
                                    matrix3.preTranslate((float) d44, 0.0f);
                                    i8 = 1;
                                } else {
                                    d13 = d46;
                                    i8 = 1;
                                    pathMeasure4.getMatrix((float) d44, matrix3, 1);
                                }
                                pathMeasure4.getMatrix((float) d47, matrix4, i8);
                                if (d45 > d5) {
                                    d14 = d5;
                                    pathMeasure4.getMatrix((float) d14, matrix5, 3);
                                    matrix5.preTranslate((float) (d45 - d14), 0.0f);
                                } else {
                                    d14 = d5;
                                    pathMeasure4.getMatrix((float) d45, matrix5, i8);
                                }
                                matrix3.getValues(fArr5);
                                matrix5.getValues(fArr6);
                                double d48 = (double) fArr5[2];
                                double d49 = (double) fArr5[5];
                                double d50 = (double) fArr6[2];
                                d10 = d14;
                                double d51 = (double) fArr6[5];
                                Double.isNaN(d50);
                                Double.isNaN(d48);
                                Double.isNaN(d51);
                                Double.isNaN(d49);
                                double atan2 = Math.atan2(d51 - d49, d50 - d48) * radToDeg;
                                Double.isNaN(d23);
                                matrix2 = matrix4;
                                matrix2.preRotate((float) (atan2 * d23));
                                d46 = d13;
                            }
                            matrix2.preTranslate((float) (-d46), (float) (nextDeltaY + d28));
                            d12 = d25;
                            i7 = i11;
                            matrix2.preScale((float) d12, (float) i7);
                            matrix2.postTranslate(0.0f, (float) nextY);
                        } else {
                            fArr2 = fArr6;
                            fArr3 = fArr5;
                            matrix2 = matrix4;
                            path = path5;
                            d9 = d17;
                            i6 = i3;
                            glyphPathBag2 = glyphPathBag;
                            pathMeasure3 = pathMeasure2;
                            i7 = i11;
                            tSpanView = this;
                            paint2 = paint;
                            matrix = matrix5;
                            i5 = i4;
                            glyphContext3 = glyphContext4;
                            d8 = d5;
                            d7 = d25;
                        }
                    } else {
                        d11 = nextRotation;
                        str3 = str2;
                        glyphContext4 = glyphContext2;
                        matrix2 = matrix4;
                        d12 = d25;
                        pathMeasure4 = pathMeasure2;
                        d10 = d5;
                        i7 = i11;
                        matrix2.setTranslate((float) d44, (float) (nextY + nextDeltaY + d28));
                    }
                    matrix2.preRotate((float) d11);
                    if (z3) {
                        Path path6 = new Path();
                        d8 = d10;
                        i5 = i4;
                        glyphContext3 = glyphContext4;
                        d7 = d12;
                        fArr2 = fArr6;
                        fArr3 = fArr5;
                        d9 = d17;
                        path2 = path5;
                        matrix = matrix5;
                        pathMeasure3 = pathMeasure4;
                        i6 = i3;
                        z4 = true;
                        paint.getTextPath(str3, 0, str3.length(), 0.0f, 0.0f, path6);
                        path3 = path6;
                        str4 = str3;
                        glyphPathBag2 = glyphPathBag;
                    } else {
                        pathMeasure3 = pathMeasure4;
                        fArr3 = fArr5;
                        path2 = path5;
                        d9 = d17;
                        i6 = i3;
                        i5 = i4;
                        glyphPathBag2 = glyphPathBag;
                        glyphContext3 = glyphContext4;
                        d8 = d10;
                        z4 = true;
                        matrix = matrix5;
                        d7 = d12;
                        str4 = str3;
                        fArr2 = fArr6;
                        path3 = glyphPathBag2.getOrCreateAndCache(c, str4);
                    }
                    RectF rectF = new RectF();
                    path3.computeBounds(rectF, z4);
                    if (rectF.width() == 0.0f) {
                        canvas.save();
                        canvas.concat(matrix2);
                        tSpanView = this;
                        tSpanView.emoji.add(str4);
                        tSpanView.emojiTransforms.add(new Matrix(matrix2));
                        paint2 = paint;
                        canvas.drawText(str4, 0.0f, 0.0f, paint2);
                        canvas.restore();
                        path = path2;
                    } else {
                        tSpanView = this;
                        paint2 = paint;
                        path3.transform(matrix2);
                        path = path2;
                        path.addPath(path3);
                    }
                }
                glyphPathBag = glyphPathBag2;
                i11 = i7;
                matrix5 = matrix;
                d17 = d9;
                length = i6;
                d5 = d8;
                d25 = d7;
                matrix4 = matrix2;
                path5 = path;
                pathMeasure2 = pathMeasure3;
                glyphContext = glyphContext3;
                d28 = d28;
                i2 = i5 + 1;
                fArr5 = fArr3;
                tSpanView2 = tSpanView;
                fArr6 = fArr2;
                paint3 = paint2;
            }
            return path5;
        }
        d28 = 0.0d;
        hashCode = baselineShift.hashCode();
        if (hashCode == -1720785339) {
        }
        c2 = 65535;
        if (c2 != 0) {
        }
        Matrix matrix32 = new Matrix();
        Matrix matrix42 = new Matrix();
        Matrix matrix52 = new Matrix();
        float[] fArr52 = new float[9];
        float[] fArr62 = new float[9];
        i2 = 0;
        while (i2 < length) {
        }
        return path5;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.horcrux.svg.TSpanView$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor = new int[TextProperties.TextAnchor.values().length];
        static final /* synthetic */ int[] $SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust = new int[TextProperties.TextLengthAdjust.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(42:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|(2:35|36)|37|39|40|(2:41|42)|43|45|46|47|48|(3:49|50|52)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(44:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|(2:35|36)|37|39|40|(2:41|42)|43|45|46|47|48|49|50|52) */
        /* JADX WARNING: Can't wrap try/catch for region: R(45:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|39|40|(2:41|42)|43|45|46|47|48|49|50|52) */
        /* JADX WARNING: Can't wrap try/catch for region: R(47:0|(2:1|2)|3|5|6|7|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|39|40|41|42|43|45|46|47|48|49|50|52) */
        /* JADX WARNING: Can't wrap try/catch for region: R(48:0|1|2|3|5|6|7|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|39|40|41|42|43|45|46|47|48|49|50|52) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0035 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0040 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x004b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0056 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0062 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x006e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x007a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0086 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0092 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x009e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00aa */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00b6 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00d5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x00f2 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x00fc */
        static {
            $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline = new int[TextProperties.AlignmentBaseline.values().length];
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.baseline.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.textBottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.afterEdge.ordinal()] = 3;
            $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.textAfterEdge.ordinal()] = 4;
            $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.alphabetic.ordinal()] = 5;
            $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.ideographic.ordinal()] = 6;
            $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.middle.ordinal()] = 7;
            $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.central.ordinal()] = 8;
            $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.mathematical.ordinal()] = 9;
            $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.hanging.ordinal()] = 10;
            $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.textTop.ordinal()] = 11;
            $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.beforeEdge.ordinal()] = 12;
            $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.textBeforeEdge.ordinal()] = 13;
            $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.bottom.ordinal()] = 14;
            $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.center.ordinal()] = 15;
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.top.ordinal()] = 16;
            } catch (NoSuchFieldError unused3) {
            }
            $SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust[TextProperties.TextLengthAdjust.spacing.ordinal()] = 1;
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust[TextProperties.TextLengthAdjust.spacingAndGlyphs.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[TextProperties.TextAnchor.start.ordinal()] = 1;
            $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[TextProperties.TextAnchor.middle.ordinal()] = 2;
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[TextProperties.TextAnchor.end.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private double getAbsoluteStartOffset(SVGLength sVGLength, double d, double d2) {
        return PropHelper.fromRelative(sVGLength, d, 0.0d, (double) this.mScale, d2);
    }

    private double getTextAnchorOffset(TextProperties.TextAnchor textAnchor, double d) {
        int i = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[textAnchor.ordinal()];
        if (i == 2) {
            return (-d) / 2.0d;
        }
        if (i != 3) {
            return 0.0d;
        }
        return -d;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:26|27|28|29) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:28:0x00c5 */
    private void applyTextPropertiesToPaint(Paint paint, FontData fontData) {
        int i = 0;
        boolean z = fontData.fontWeight == TextProperties.FontWeight.Bold || fontData.absoluteFontWeight >= 550;
        boolean z2 = fontData.fontStyle == TextProperties.FontStyle.italic;
        if (z && z2) {
            i = 3;
        } else if (z) {
            i = 1;
        } else if (z2) {
            i = 2;
        }
        Typeface typeface = null;
        int i2 = fontData.absoluteFontWeight;
        String str = fontData.fontFamily;
        if (str != null && str.length() > 0) {
            String str2 = FONTS + str + OTF;
            String str3 = FONTS + str + TTF;
            if (Build.VERSION.SDK_INT >= 26) {
                Typeface.Builder builder = new Typeface.Builder(this.assets, str2);
                builder.setFontVariationSettings(fontWeightTag + i2 + fontData.fontVariationSettings);
                builder.setWeight(i2);
                builder.setItalic(z2);
                typeface = builder.build();
                if (typeface == null) {
                    Typeface.Builder builder2 = new Typeface.Builder(this.assets, str3);
                    builder2.setFontVariationSettings(fontWeightTag + i2 + fontData.fontVariationSettings);
                    builder2.setWeight(i2);
                    builder2.setItalic(z2);
                    typeface = builder2.build();
                }
            } else {
                typeface = Typeface.create(Typeface.createFromAsset(this.assets, str2), i);
                typeface = Typeface.create(Typeface.createFromAsset(this.assets, str3), i);
            }
        }
        if (typeface == null) {
            try {
                typeface = ReactFontManager.getInstance().getTypeface(str, i, this.assets);
            } catch (Exception unused) {
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            typeface = Typeface.create(typeface, i2, z2);
        }
        paint.setLinearText(true);
        paint.setSubpixelText(true);
        paint.setTypeface(typeface);
        double d = fontData.fontSize;
        double d2 = (double) this.mScale;
        Double.isNaN(d2);
        paint.setTextSize((float) (d * d2));
        if (Build.VERSION.SDK_INT >= 21) {
            paint.setLetterSpacing(0.0f);
        }
    }

    private void setupTextPath() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent.getClass() == TextPathView.class) {
                this.textPath = (TextPathView) parent;
                return;
            } else if (!(parent instanceof TextView)) {
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    @Override // com.horcrux.svg.VirtualView, com.horcrux.svg.RenderableView, com.horcrux.svg.GroupView
    public int hitTest(float[] fArr) {
        if (this.mContent == null) {
            return super.hitTest(fArr);
        }
        if (this.mPath != null && this.mInvertible && this.mTransformInvertible) {
            float[] fArr2 = new float[2];
            this.mInvMatrix.mapPoints(fArr2, fArr);
            this.mInvTransform.mapPoints(fArr2);
            int round = Math.round(fArr2[0]);
            int round2 = Math.round(fArr2[1]);
            initBounds();
            if ((this.mRegion != null && this.mRegion.contains(round, round2)) || (this.mStrokeRegion != null && this.mStrokeRegion.contains(round, round2))) {
                if (getClipPath() == null || this.mClipRegion.contains(round, round2)) {
                    return getId();
                }
                return -1;
            }
        }
        return -1;
    }
}
