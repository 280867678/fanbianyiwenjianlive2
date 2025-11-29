package com.bytedance.sdk.openadsdk.core.nativeexpress;

import a.b.a.g0;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.h;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class ExpressVideoView extends NativeVideoTsView implements View.OnClickListener {
    private boolean n;

    public ExpressVideoView(@g0 Context context, @g0 k kVar, String str) {
        super(context, kVar, false, str);
        this.n = false;
        if (m1463("쯰裷\uf7c7ﾈ쯋裤\uf7c2").intern().equals(str)) {
            this.n = true;
        }
        setOnClickListener(this);
    }

    private void i() {
        ag.a(this.f2485e, 0);
        ag.a(this.f2486f, 0);
        ag.a(this.f2488h, 8);
    }

    private void j() {
        f();
        RelativeLayout relativeLayout = this.f2485e;
        if (relativeLayout != null) {
            if (relativeLayout.getVisibility() != 0) {
                e.a(getContext()).a(this.f2481a.t().f(), this.f2486f);
            } else {
                return;
            }
        }
        i();
    }

    /* renamed from: ًًًًٌٌٌَََُُُّّْٜٟٖٜٟٟٟٗٗ٘ٔٝ٘ٛٚٔ٘ٛٝٛ٘ٚٓٛ  reason: not valid java name and contains not printable characters */
    private static String m1463(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52116));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34949));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63398));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌَُُِِّّّٜٟٟٟٕٜٟٕٗٚٞٓٚٙ٘ٓٝٔٞٚ٘ٗٔٚٞٞٚ٘  reason: not valid java name and contains not printable characters */
    private static int m1464(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1779068963);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    protected void a(boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    public void b() {
        this.f2484d = false;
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

    public void d() {
        ImageView imageView = this.f2488h;
        if (imageView != null) {
            ag.a(imageView, 8);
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
            j();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView, android.view.View
    public void onWindowVisibilityChanged(int i2) {
        ImageView imageView = this.f2487g;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowVisibilityChanged(i2);
        } else {
            j();
        }
    }

    public void setCanInterruptVideoPlay(boolean z) {
        this.n = z;
    }

    public void setShouldCheckNetChange(boolean z) {
        c cVar = this.f2482b;
        if (cVar != null) {
            cVar.f(z);
        }
    }

    public void setShowAdInteractionView(boolean z) {
        h u;
        c cVar = this.f2482b;
        if (cVar != null && (u = cVar.u()) != null) {
            u.d(z);
        }
    }
}
