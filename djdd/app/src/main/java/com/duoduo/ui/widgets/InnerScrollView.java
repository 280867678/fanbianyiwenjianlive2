package com.duoduo.ui.widgets;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ScrollView;
import com.duoduo.util.v0.a;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes.dex */
public class InnerScrollView extends ScrollView {

    /* renamed from: g  reason: collision with root package name */
    private static final String f4526g = "KwScrollView";

    /* renamed from: a  reason: collision with root package name */
    private k f4527a;

    /* renamed from: b  reason: collision with root package name */
    private float f4528b;

    /* renamed from: c  reason: collision with root package name */
    private float f4529c;

    /* renamed from: e  reason: collision with root package name */
    private boolean f4531e;

    /* renamed from: d  reason: collision with root package name */
    private int f4530d = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f4532f = 5;

    public InnerScrollView(Context context) {
        super(context);
    }

    private void a(MotionEvent motionEvent, int i2) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), i2, motionEvent.getX(), motionEvent.getY(), 0);
        try {
            this.f4527a.a(obtain);
            obtain.recycle();
        } catch (Exception e2) {
            a.a(m3616("砳䜪Ỉﾜ砊䜲ỷﾓ砮䜴Ỿﾈ").intern(), e2);
        }
    }

    private void b(MotionEvent motionEvent) {
        if (this.f4531e) {
            this.f4531e = false;
            a(motionEvent, 3);
            a.a(m3616("砳䜼").intern(), m3616("㛜㦄齱ꈎᚢᗵ").intern());
        }
    }

    /* renamed from: ًًٌٌَََُُِِِِِِّّّْْٜٕٖٙٚٚٞٛٝٞٝٛٞٙٞٙٓٓٙٓ  reason: not valid java name and contains not printable characters */
    private static int m3615(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 9011826;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٍٍَُُُُّْْْْْْٖٖٕٗٙٛٝ٘ٓٗٛٚ٘ٞٗٗٙٝٙٚ  reason: not valid java name and contains not printable characters */
    private static String m3616(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 30840));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18269));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 7835));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.widget.ScrollView
    protected int computeScrollDeltaToGetChildRectOnScreen(Rect rect) {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f4527a == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getRawY() - this.f4529c > CropImageView.DEFAULT_ASPECT_RATIO && motionEvent.getAction() == 2 && !this.f4527a.a()) {
            b(motionEvent);
        } else if (motionEvent.getAction() == 0) {
            this.f4531e = false;
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        this.f4528b = motionEvent.getRawX();
        this.f4529c = motionEvent.getRawY();
        return dispatchTouchEvent;
    }

    public int getScrHeaderHeight() {
        return this.f4530d;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 2) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        if (Math.abs(rawX - this.f4528b) > Math.abs(rawY - this.f4529c) || Math.abs(rawY - this.f4529c) < this.f4532f) {
            return false;
        }
        super.onInterceptTouchEvent(motionEvent);
        return true;
    }

    @Override // android.widget.ScrollView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f4527a == null) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 2) {
            float rawY = (int) motionEvent.getRawY();
            if ((rawY <= this.f4529c || !this.f4527a.a()) && (rawY >= this.f4529c || getScrollY() < this.f4530d)) {
                b(motionEvent);
                scrollTo(getScrollX(), ((int) (this.f4529c - rawY)) + getScrollY());
                return true;
            }
            a(motionEvent);
            try {
                return this.f4527a.a(motionEvent);
            } catch (Exception unused) {
                return false;
            }
        } else if (motionEvent.getAction() != 1 || !this.f4531e) {
            try {
                return super.onTouchEvent(motionEvent);
            } catch (Exception e2) {
                a.a(m3616("砳䜪Ỉﾜ砊䜲ỷﾓ砮䜴Ỿﾈ").intern(), e2);
                return false;
            }
        } else {
            if (this.f4527a.b()) {
                a(motionEvent, 1);
            } else {
                a(motionEvent, 3);
            }
            return true;
        }
    }

    public void setInnerScroll(k kVar) {
        this.f4527a = kVar;
    }

    public void setScrHeaderHegiht(int i2) {
        this.f4530d = i2;
    }

    public InnerScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void b(MotionEvent motionEvent, int i2) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), i2, motionEvent.getX(), motionEvent.getY(), 0);
        try {
            super.dispatchTouchEvent(obtain);
            obtain.recycle();
        } catch (Exception e2) {
            a.a(m3616("砳䜪Ỉﾜ砊䜲ỷﾓ砮䜴Ỿﾈ").intern(), e2);
        }
    }

    private void a(MotionEvent motionEvent) {
        if (!this.f4531e) {
            this.f4531e = true;
            b(motionEvent, 3);
            a(motionEvent, 0);
            a.a(m3616("砳䜼").intern(), m3616("㛜㦄伞漗ᚢᗵ").intern());
        }
    }
}
