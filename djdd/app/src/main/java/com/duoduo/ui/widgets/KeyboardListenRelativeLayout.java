package com.duoduo.ui.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class KeyboardListenRelativeLayout extends RelativeLayout {
    public static final byte KEYBOARD_STATE_HIDE = -2;
    public static final byte KEYBOARD_STATE_INIT = -1;
    public static final byte KEYBOARD_STATE_SHOW = -3;

    /* renamed from: a  reason: collision with root package name */
    private boolean f4533a = false;

    /* renamed from: b  reason: collision with root package name */
    private boolean f4534b = false;

    /* renamed from: c  reason: collision with root package name */
    private int f4535c;

    /* renamed from: d  reason: collision with root package name */
    private a f4536d;

    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًٌٍٍَِِِِّْْٟٟٜٕٖٖٝٞٝٞٝٗٝٓٙ٘ٗٛٙٓٝٞٛٗٝٔ  reason: not valid java name and contains not printable characters */
        private static String m3619(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 26898));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 57896));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 41159));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍَُُُِِّْْٟٕٖٟٟٕٕٜٜٞٛٛٝٚٚ٘ٙٔٙٓٚ٘٘ٚٓٞٚٚ  reason: not valid java name and contains not printable characters */
        private static int m3620(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 530202458;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(int i2);
    }

    public KeyboardListenRelativeLayout(Context context) {
        super(context);
    }

    /* renamed from: ًًًًٌٌٍََََُُُُُِِّّّٜٖٕٞ٘ٙٔٝٓ٘ٔٞٚٝٙٝٗ٘ٞ  reason: not valid java name and contains not printable characters */
    private static String m3617(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12564));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 24369));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4803));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍَُِِّّّّْْٟٕٖٔٝ٘ٚٞ٘ٞٙٙٗٔٞٞٚٛٗٙ٘ٔٔٗٙ  reason: not valid java name and contains not printable characters */
    private static int m3618(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1135339439;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (!this.f4533a) {
            this.f4533a = true;
            this.f4535c = i5;
            a aVar = this.f4536d;
            if (aVar != null) {
                aVar.a(-1);
            }
        } else {
            int i6 = this.f4535c;
            if (i6 < i5) {
                i6 = i5;
            }
            this.f4535c = i6;
        }
        if (this.f4533a && this.f4535c > i5) {
            this.f4534b = true;
            a aVar2 = this.f4536d;
            if (aVar2 != null) {
                aVar2.a(-3);
            }
        }
        if (this.f4533a && this.f4534b && this.f4535c == i5) {
            this.f4534b = false;
            a aVar3 = this.f4536d;
            if (aVar3 != null) {
                aVar3.a(-2);
            }
        }
    }

    public void setOnKeyboardStateChangedListener(a aVar) {
        this.f4536d = aVar;
    }

    public KeyboardListenRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KeyboardListenRelativeLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
