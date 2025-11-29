package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: HackTouchDelegate.java */
/* loaded from: classes.dex */
public class l extends TouchDelegate {

    /* renamed from: a  reason: collision with root package name */
    private View f3524a;

    /* renamed from: b  reason: collision with root package name */
    private Rect f3525b;

    /* renamed from: c  reason: collision with root package name */
    private Rect f3526c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f3527d;

    /* renamed from: e  reason: collision with root package name */
    private int f3528e;

    public l(Rect rect, View view) {
        super(rect, view);
        this.f3525b = rect;
        this.f3528e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.f3526c = new Rect(rect);
        Rect rect2 = this.f3526c;
        int i2 = this.f3528e;
        rect2.inset(-i2, -i2);
        this.f3524a = view;
    }

    /* renamed from: ًًٌٌٍَُِِِِْٟٖٕٜٕٖٜٖٕٟٕٖٕٟٗٙٝٔٙٝ٘ٝٗٓ٘ٚٛٔ  reason: not valid java name and contains not printable characters */
    private static String m2487(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 55242));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 19397));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 51478));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٍٍٍََُُُُّّْٕٕٟٕٖ٘ٝٝٓٔٛٙٛٓٗٙٛٓٙٓٙٓٗ٘ٔٞٓٔ  reason: not valid java name and contains not printable characters */
    private static int m2488(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 401058018;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.view.TouchDelegate
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z2 = true;
        if (action != 0) {
            if (action == 1 || action == 2) {
                z = this.f3527d;
                if (z) {
                    z2 = this.f3526c.contains(x, y);
                }
            } else {
                if (action == 3) {
                    boolean z3 = this.f3527d;
                    this.f3527d = false;
                    z = z3;
                }
                z = false;
            }
        } else if (this.f3525b.contains(x, y)) {
            this.f3527d = true;
            z = true;
        } else {
            this.f3527d = false;
            z = false;
        }
        if (!z) {
            return false;
        }
        View view = this.f3524a;
        if (z2) {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        } else {
            float f2 = -(this.f3528e * 2);
            motionEvent.setLocation(f2, f2);
        }
        if (view.getVisibility() == 0) {
            return view.dispatchTouchEvent(motionEvent);
        }
        return false;
    }
}
