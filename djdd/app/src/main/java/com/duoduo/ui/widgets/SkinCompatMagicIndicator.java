package com.duoduo.ui.widgets;

import android.content.Context;
import android.util.AttributeSet;
import com.pgl.sys.ces.out.ISdkLite;
import net.lucode.hackware.magicindicator.MagicIndicator;
import skin.support.widget.a;
import skin.support.widget.g;

/* loaded from: classes.dex */
public class SkinCompatMagicIndicator extends MagicIndicator implements g {

    /* renamed from: b  reason: collision with root package name */
    private a f4614b;

    public SkinCompatMagicIndicator(Context context) {
        this(context, null);
    }

    /* renamed from: ًًًًٌٌٍٍََََُِِّٕٕٕٜٕٕٓٗٙٓٓٓٛٝٞٔٝٞٚٚٔ٘ٗٗ  reason: not valid java name and contains not printable characters */
    private static String m3669(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22248));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 56606));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 6399));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌٍََُُُُِِْْْٜٜٕٟٜٜٝٝٗٔٞٞٛٔ٘ٛٛٝٚٔ٘ٓ  reason: not valid java name and contains not printable characters */
    private static int m3670(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-172175050);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // skin.support.widget.g
    public void a() {
        a aVar = this.f4614b;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        a aVar = this.f4614b;
        if (aVar != null) {
            aVar.b(i2);
        }
    }

    public SkinCompatMagicIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4614b = new a(this);
        this.f4614b.a(attributeSet, 0);
    }
}
