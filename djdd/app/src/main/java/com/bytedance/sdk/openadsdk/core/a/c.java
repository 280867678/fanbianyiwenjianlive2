package com.bytedance.sdk.openadsdk.core.a;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.i.j;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: InteractionListener.java */
/* loaded from: classes.dex */
public abstract class c implements View.OnClickListener, View.OnTouchListener {
    protected int p;
    protected int q;
    protected int r;
    protected int s;
    protected long t;
    protected long u;
    protected int v;
    protected int w;
    protected int x;

    /* renamed from: ًًًٌٍَََُُْْْْٖٕٖٜٜٟٜٜٜٚٔٞٚ٘ٙٝٛٓٞٔٗٚٝٙٗٔ  reason: not valid java name and contains not printable characters */
    private static String m1245(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 18925));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 29800));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 25442));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍٍَُُُّْْٟٟٜٖٟٕٜٟٕٕٜٚٛٞٚٔٔٚٙٛ٘ٔ٘ٚٔٗٙ  reason: not valid java name and contains not printable characters */
    private static int m1246(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1337796401;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    protected abstract void a(View view, int i2, int i3, int i4, int i5);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (j.a()) {
            a(view, this.p, this.q, this.r, this.s);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.p = (int) motionEvent.getRawX();
            this.q = (int) motionEvent.getRawY();
            this.t = System.currentTimeMillis();
            this.v = motionEvent.getToolType(0);
            this.w = motionEvent.getDeviceId();
            this.x = motionEvent.getSource();
        } else if (actionMasked == 1) {
            this.r = (int) motionEvent.getRawX();
            this.s = (int) motionEvent.getRawY();
            this.u = System.currentTimeMillis();
        }
        return false;
    }
}
