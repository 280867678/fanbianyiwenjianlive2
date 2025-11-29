package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import a.b.a.g0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.pgl.sys.ces.out.ISdkLite;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
public class NativeDrawVideoTsView extends NativeVideoTsView implements View.OnClickListener {
    private boolean n = false;

    public NativeDrawVideoTsView(@g0 Context context, @g0 k kVar) {
        super(context, kVar);
        setOnClickListener(this);
    }

    private void d() {
        ag.a(this.f2485e, 0);
        ag.a(this.f2486f, 0);
        ag.a(this.f2488h, 8);
    }

    private void i() {
        f();
        RelativeLayout relativeLayout = this.f2485e;
        if (relativeLayout != null) {
            if (relativeLayout.getVisibility() != 0) {
                e.a(getContext()).a(this.f2481a.t().f(), this.f2486f);
            } else {
                return;
            }
        }
        d();
    }

    /* renamed from: ًًًٌٌٍَّّّّّْْٟٖٟٖٜٜٜٓٙ٘ٝٔٗٔٚٗٔٚٔ٘ٚٙٗٔٚٙ  reason: not valid java name and contains not printable characters */
    private static String m1605(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 28746));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13798));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 19754));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٍٍَُِِِِِِِّّْٜٟٕٖٖٖٜٕٗٔٝٓٔ٘ٛٗٓٙ٘ٛٛٛٝ  reason: not valid java name and contains not printable characters */
    private static int m1606(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 513486706;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(Bitmap bitmap, int i2) {
        h.b().a(bitmap);
        this.f2490j = i2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    public void b() {
        this.f2484d = false;
        this.f2489i = m1605("瀮㖔䵋ﾈ瀕㖇䵎").intern();
        n.h().q(String.valueOf(af.d(this.f2481a.J())));
        super.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    public void c() {
        if (this.n) {
            super.c();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ImageView imageView = this.f2487g;
        if (imageView != null && imageView.getVisibility() == 0) {
            ag.e(this.f2485e);
        }
        c();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        ImageView imageView = this.f2487g;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowFocusChanged(z);
        } else {
            i();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView, android.view.View
    public void onWindowVisibilityChanged(int i2) {
        ImageView imageView = this.f2487g;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowVisibilityChanged(i2);
        } else {
            i();
        }
    }

    public void setCanInterruptVideoPlay(boolean z) {
        this.n = z;
    }
}
