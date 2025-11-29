package cd;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.support.p019v4.content.res.TypedArrayUtils;
import android.support.p019v4.graphics.PathParser;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̗̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22365 extends C22378 {
    @Override // cd.C22378
    /* renamed from: ̖̖̖̖̗  reason: not valid java name and contains not printable characters */
    public boolean mo72654() {
        return true;
    }

    public C22365() {
    }

    public C22365(C22365 r1) {
        super(r1);
    }

    /* renamed from: ̗ */
    public void m69621(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
        if (TypedArrayUtils.hasAttribute(xmlPullParser, CryptoBox.decrypt("DAEE2216A6FC5DC5AF968D4EB623CD1B"))) {
            TypedArray obtainAttributes = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, C22490.f68244);
            m69620(obtainAttributes);
            obtainAttributes.recycle();
        }
    }

    /* renamed from: ̗ */
    private void m69620(TypedArray typedArray) {
        String string = typedArray.getString(0);
        if (string != null) {
            this.f67950 = string;
        }
        String string2 = typedArray.getString(1);
        if (string2 != null) {
            this.f67951 = PathParser.createNodesFromPathData(string2);
        }
    }
}
