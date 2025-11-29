package com.duoduo.ui.widgets;

import a.b.a.g0;
import a.b.a.h0;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.duoduo.util.j;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class LockSlideCloseLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private int f4537a;

    /* renamed from: b  reason: collision with root package name */
    private int f4538b;

    /* renamed from: c  reason: collision with root package name */
    private Handler f4539c;

    public LockSlideCloseLayout(@g0 Context context) {
        this(context, null);
    }

    /* renamed from: ًًٌٌٌَُّّّّْْٕٟٟٟٖٜٟٕٕٖ٘ٛٔٚٙٗٙٓٓ٘ٗٓٛٙٓٔٝ  reason: not valid java name and contains not printable characters */
    private static int m3621(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1647315857;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٍٍٍََُِّّْْٜٖٜٜٕٖٕٕٕٕٚٗٔٚٓٗٝٚٞٞٙٞٙٗ  reason: not valid java name and contains not printable characters */
    private static String m3622(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 61152));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 605));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 12994));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f4537a = x;
        } else if (action == 1) {
            double scrollX = getScrollX();
            double d2 = -this.f4538b;
            Double.isNaN(d2);
            if (scrollX < d2 * 0.3d) {
                Handler handler = this.f4539c;
                if (handler == null) {
                    return true;
                }
                this.f4539c.sendMessage(handler.obtainMessage(3000));
            } else {
                scrollTo(0, 0);
            }
        } else if (action == 2 && x >= 0) {
            int i2 = this.f4537a - x;
            if (getScrollX() + i2 <= 0) {
                scrollBy(i2, 0);
            }
            this.f4537a = x;
        }
        return true;
    }

    public void setMainHandler(Handler handler) {
        this.f4539c = handler;
    }

    public LockSlideCloseLayout(@g0 Context context, @h0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LockSlideCloseLayout(@g0 Context context, @h0 AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4539c = null;
        this.f4538b = j.c(context);
    }
}
