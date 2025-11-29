package com.duoduo.ui.video;

import a.b.a.g0;
import a.b.a.h0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class StickyFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    int f4158a;

    /* renamed from: b  reason: collision with root package name */
    int f4159b;

    /* renamed from: c  reason: collision with root package name */
    boolean f4160c;

    /* renamed from: d  reason: collision with root package name */
    a f4161d;

    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ٌٍٍٍََََُُُِّْْْٜٜٕٜٟٖٕٖٖٖٕٜٟٞٗ٘٘ٔٓٗٞٙٝٚ  reason: not valid java name and contains not printable characters */
        private static int m3145(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2130911374;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌَََُُِِّّٟٜٕٟٟٕٟٟٗ٘ٛٓٓٙ٘ٛٗٞٔٙ٘ٛ٘ٔٝٔٞ  reason: not valid java name and contains not printable characters */
        private static String m3146(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 41105));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 53955));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55674));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a();
    }

    public StickyFrameLayout(@g0 Context context) {
        super(context);
    }

    /* renamed from: ًٌٌٌٍٍَََُُُُِّّّْْْٟٖٕٜٗٗٗٙٞٛٞٛٞٛ٘ٛٛٓٝٗ  reason: not valid java name and contains not printable characters */
    private static String m3143(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 61668));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 25628));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 8512));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍَََُِِِّّْْٟٜٕٕٟٕٟٜٜٞٔٔٗٙٝٛٛٗٚٙٞٛٚٔٙٙ  reason: not valid java name and contains not printable characters */
    private static int m3144(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1461520130);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f4159b = y;
            this.f4158a = y;
        } else if (action != 1 && action == 2) {
            z = y - this.f4159b > 0;
            this.f4159b = y;
            return !z && this.f4160c;
        }
        z = false;
        if (!z) {
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                if (getScrollY() < -100) {
                    a aVar = this.f4161d;
                    if (aVar != null) {
                        aVar.a();
                    }
                } else {
                    scrollTo(0, 0);
                }
                this.f4158a = 0;
            } else if (action == 2) {
                if (y > 0) {
                    int i2 = this.f4158a - y;
                    if (getScrollY() + i2 <= 0) {
                        scrollBy(0, i2);
                    }
                }
                this.f4158a = y;
            }
        }
        return true;
    }

    public void setIntercepted(boolean z) {
        this.f4160c = z;
    }

    public void setTouchUpListener(a aVar) {
        this.f4161d = aVar;
    }

    public StickyFrameLayout(@g0 Context context, @h0 AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public StickyFrameLayout(@g0 Context context, @h0 AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
