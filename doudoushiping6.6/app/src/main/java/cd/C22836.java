package cd;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.support.p019v4.graphics.ColorUtils;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import rxc.internal.operators.CryptoBox;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̗̗̗̖̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C22836 {

    /* renamed from: ̗̖̙̖̙̙̙  reason: not valid java name and contains not printable characters */
    private static final int f69287 = -65536;

    private C22836() {
    }

    @AbstractC22905
    public static ColorStateList createFromXml(@AbstractC22905 Resources resources, @AbstractC22905 XmlPullParser xmlPullParser, @AbstractC22926 Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m68968(resources, xmlPullParser, asAttributeSet, theme);
        }
        throw new XmlPullParserException(CryptoBox.decrypt("A3A47BA375F60D4B271B98BD4812F1686BB4F48219A19A86"));
    }

    @AbstractC22905
    /* renamed from: ̗̙ */
    private static ColorStateList m68968(@AbstractC22905 Resources resources, @AbstractC22905 XmlPullParser xmlPullParser, @AbstractC22905 AttributeSet attributeSet, @AbstractC22926 Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name.equals(CryptoBox.decrypt("B3567B81C6957E045624BE4B93D20AFF"))) {
            return m68969(resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + CryptoBox.decrypt("6B5922D5AB4B2FDEE80B85632E74E0A6602D59E2A1750A3207D470C715357BEE") + name);
    }

    /* renamed from: ̗̗ */
    private static ColorStateList m68969(@AbstractC22905 Resources resources, @AbstractC22905 XmlPullParser xmlPullParser, @AbstractC22905 AttributeSet attributeSet, @AbstractC22926 Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int i = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20];
        int[] iArr2 = new int[iArr.length];
        int i2 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            } else if (next != 2 || depth > depth2 || !xmlPullParser.getName().equals(CryptoBox.decrypt("108D827BDD94FA76"))) {
                i = 1;
            } else {
                TypedArray obtainAttributes = obtainAttributes(resources, theme, attributeSet, C22830.ColorStateListItem);
                int color = obtainAttributes.getColor(C22830.ColorStateListItem_android_color, -65281);
                float f = 1.0f;
                if (obtainAttributes.hasValue(C22830.ColorStateListItem_android_alpha)) {
                    f = obtainAttributes.getFloat(C22830.ColorStateListItem_android_alpha, 1.0f);
                } else if (obtainAttributes.hasValue(C22830.ColorStateListItem_alpha)) {
                    f = obtainAttributes.getFloat(C22830.ColorStateListItem_alpha, 1.0f);
                }
                obtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr3 = new int[attributeCount];
                int i3 = 0;
                for (int i4 = 0; i4 < attributeCount; i4++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i4);
                    if (!(attributeNameResource == 16843173 || attributeNameResource == 16843551 || attributeNameResource == C22897.alpha)) {
                        i3++;
                        if (!attributeSet.getAttributeBooleanValue(i4, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr3[i3] = attributeNameResource;
                    }
                }
                int[] trimStateSet = StateSet.trimStateSet(iArr3, i3);
                int i5 = m73271(color, f);
                if (i2 != 0) {
                    int length = trimStateSet.length;
                }
                iArr2 = C22841.m68948(iArr2, i2, i5);
                iArr = (int[][]) C22841.m68943(iArr, i2, trimStateSet);
                i2++;
                i = 1;
            }
        }
        int[] iArr4 = new int[i2];
        int[][] iArr5 = new int[i2];
        System.arraycopy(iArr2, 0, iArr4, 0, i2);
        System.arraycopy(iArr, 0, iArr5, 0, i2);
        return new ColorStateList(iArr5, iArr4);
    }

    private static TypedArray obtainAttributes(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        if (theme == null) {
            return resources.obtainAttributes(attributeSet, iArr);
        }
        return theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    /* renamed from: ̖̖̙  reason: not valid java name and contains not printable characters */
    private static int m73271(int i, float f) {
        return ColorUtils.setAlphaComponent(i, Math.round(Color.alpha(i) * f));
    }
}
