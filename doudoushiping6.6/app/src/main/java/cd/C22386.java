package cd;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.support.p019v4.content.res.TypedArrayUtils;
import android.support.p019v4.graphics.PathParser;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22386 extends C22378 {

    /* renamed from: ̙̖̗̙̙̙  reason: not valid java name and contains not printable characters */
    private static final int f67985 = 0;
    float mStrokeWidth;

    /* renamed from: ̖̖̗̖̗̙  reason: not valid java name and contains not printable characters */
    private int[] f67986;

    /* renamed from: ̖̖̗̖̙̖  reason: not valid java name and contains not printable characters */
    int f67987;

    /* renamed from: ̖̖̗̙̗̙  reason: not valid java name and contains not printable characters */
    int f67988;

    /* renamed from: ̖̙̖̗̖̗  reason: not valid java name and contains not printable characters */
    Paint.Cap f67989;

    /* renamed from: ̖̙̖̗̖̙  reason: not valid java name and contains not printable characters */
    float f67990;

    /* renamed from: ̖̙̙̗̖̗  reason: not valid java name and contains not printable characters */
    float f67991;

    /* renamed from: ̙̙̗̙̖̗  reason: not valid java name and contains not printable characters */
    float f67992;

    /* renamed from: ̙̙̗̙̖̙  reason: not valid java name and contains not printable characters */
    float f67993;

    /* renamed from: ̙̙̗̙̙̗  reason: not valid java name and contains not printable characters */
    float f67994;

    /* renamed from: ̙̙̙̗̗̖  reason: not valid java name and contains not printable characters */
    Paint.Join f67995;

    /* renamed from: ̙̙̙̗̗̗  reason: not valid java name and contains not printable characters */
    float f67996;

    /* renamed from: ̙̙̙̗̗̙  reason: not valid java name and contains not printable characters */
    int f67997;

    public C22386() {
        this.f67997 = 0;
        this.mStrokeWidth = 0.0f;
        this.f67987 = 0;
        this.f67993 = 1.0f;
        this.f67988 = 0;
        this.f67991 = 1.0f;
        this.f67996 = 0.0f;
        this.f67990 = 1.0f;
        this.f67992 = 0.0f;
        this.f67989 = Paint.Cap.BUTT;
        this.f67995 = Paint.Join.MITER;
        this.f67994 = 4.0f;
    }

    public C22386(C22386 r4) {
        super(r4);
        this.f67997 = 0;
        this.mStrokeWidth = 0.0f;
        this.f67987 = 0;
        this.f67993 = 1.0f;
        this.f67988 = 0;
        this.f67991 = 1.0f;
        this.f67996 = 0.0f;
        this.f67990 = 1.0f;
        this.f67992 = 0.0f;
        this.f67989 = Paint.Cap.BUTT;
        this.f67995 = Paint.Join.MITER;
        this.f67994 = 4.0f;
        this.f67986 = r4.f67986;
        this.f67997 = r4.f67997;
        this.mStrokeWidth = r4.mStrokeWidth;
        this.f67993 = r4.f67993;
        this.f67987 = r4.f67987;
        this.f67988 = r4.f67988;
        this.f67991 = r4.f67991;
        this.f67996 = r4.f67996;
        this.f67990 = r4.f67990;
        this.f67992 = r4.f67992;
        this.f67989 = r4.f67989;
        this.f67995 = r4.f67995;
        this.f67994 = r4.f67994;
    }

    /* renamed from: ̗ */
    private Paint.Cap m69579(int i, Paint.Cap cap) {
        switch (i) {
            case 0:
                return Paint.Cap.BUTT;
            case 1:
                return Paint.Cap.ROUND;
            case 2:
                return Paint.Cap.SQUARE;
            default:
                return cap;
        }
    }

    /* renamed from: ̗ */
    private Paint.Join m69578(int i, Paint.Join join) {
        switch (i) {
            case 0:
                return Paint.Join.MITER;
            case 1:
                return Paint.Join.ROUND;
            case 2:
                return Paint.Join.BEVEL;
            default:
                return join;
        }
    }

    @Override // cd.C22378
    public boolean canApplyTheme() {
        return this.f67986 != null;
    }

    /* renamed from: ̗ */
    public void m69577(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
        TypedArray obtainAttributes = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, C22490.f68282);
        m69580(obtainAttributes, xmlPullParser);
        obtainAttributes.recycle();
    }

    /* renamed from: ̖ */
    private void m69580(TypedArray typedArray, XmlPullParser xmlPullParser) {
        this.f67986 = null;
        if (TypedArrayUtils.hasAttribute(xmlPullParser, CryptoBox.decrypt("DAEE2216A6FC5DC5AF968D4EB623CD1B"))) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f67950 = string;
            }
            String string2 = typedArray.getString(2);
            if (string2 != null) {
                this.f67951 = PathParser.createNodesFromPathData(string2);
            }
            this.f67987 = TypedArrayUtils.getNamedColor(typedArray, xmlPullParser, CryptoBox.decrypt("C688427F6FFADFCAE1C5DAD69CE03173"), 1, this.f67987);
            this.f67991 = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("BFF79B9C093FB3595CB7709FD551F539"), 12, this.f67991);
            this.f67989 = m69579(TypedArrayUtils.getNamedInt(typedArray, xmlPullParser, CryptoBox.decrypt("03BD1D7478BF9759DF281126A5BB1FB1"), 8, -1), this.f67989);
            this.f67995 = m69578(TypedArrayUtils.getNamedInt(typedArray, xmlPullParser, CryptoBox.decrypt("03BD1D7478BF97599371E2EE6266319D"), 9, -1), this.f67995);
            this.f67994 = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("6080185993C134C2DD6662984B37180FD0D05C8550DC1BF9"), 10, this.f67994);
            this.f67997 = TypedArrayUtils.getNamedColor(typedArray, xmlPullParser, CryptoBox.decrypt("13C5EEEC2A2593437DAD03E11B8387C9"), 3, this.f67997);
            this.f67993 = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("AB0A4E4AA74C4711A2303CD08104A6FD"), 11, this.f67993);
            this.mStrokeWidth = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("63A21AE21ED2B23D44EBC13C4A713793"), 4, this.mStrokeWidth);
            this.f67990 = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("91A5C1ECE29E046974668841A2523DF0"), 6, this.f67990);
            this.f67992 = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("91A5C1ECE29E0469FDDEAD1C41266649"), 7, this.f67992);
            this.f67996 = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("91A5C1ECE29E0469F10BF5B339015D6E"), 5, this.f67996);
            this.f67988 = TypedArrayUtils.getNamedInt(typedArray, xmlPullParser, CryptoBox.decrypt("65853CA3B6E99953F930D6C38DEFC76D"), 13, this.f67988);
        }
    }

    @Override // cd.C22378
    public void applyTheme(Resources.Theme theme) {
        if (this.f67986 != null) {
        }
    }

    int getStrokeColor() {
        return this.f67997;
    }

    void setStrokeColor(int i) {
        this.f67997 = i;
    }

    float getStrokeWidth() {
        return this.mStrokeWidth;
    }

    void setStrokeWidth(float f) {
        this.mStrokeWidth = f;
    }

    float getStrokeAlpha() {
        return this.f67993;
    }

    void setStrokeAlpha(float f) {
        this.f67993 = f;
    }

    int getFillColor() {
        return this.f67987;
    }

    void setFillColor(int i) {
        this.f67987 = i;
    }

    float getFillAlpha() {
        return this.f67991;
    }

    void setFillAlpha(float f) {
        this.f67991 = f;
    }

    float getTrimPathStart() {
        return this.f67996;
    }

    void setTrimPathStart(float f) {
        this.f67996 = f;
    }

    float getTrimPathEnd() {
        return this.f67990;
    }

    void setTrimPathEnd(float f) {
        this.f67990 = f;
    }

    float getTrimPathOffset() {
        return this.f67992;
    }

    void setTrimPathOffset(float f) {
        this.f67992 = f;
    }
}
