package com.bytedance.sdk.openadsdk.component.banner;

import a.b.a.g0;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: BannerCellView.java */
/* loaded from: classes.dex */
class c extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private ImageView f1772a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f1773b;

    /* renamed from: c  reason: collision with root package name */
    private k f1774c;

    public c(@g0 Context context) {
        super(context);
        this.f1773b = context;
        c();
    }

    private void c() {
        this.f1772a = new ImageView(this.f1773b);
        this.f1772a.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f1772a.setScaleType(ImageView.ScaleType.FIT_XY);
        addView(this.f1772a);
    }

    /* renamed from: ًٌٌٍٍٍٍُُُِِّّّْٖٜٕٕٕٖٖٚٓٛٗٝٝٔ٘ٔٙٙٙٗٞٙٗ٘  reason: not valid java name and contains not printable characters */
    private static int m1151(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1953721679;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌََُِِّّّْْٜٕٜٟٕٜٜٕ٘ٛٔ٘ٚٞٛ٘ٛٗٚٚٚٔٞٚٚ  reason: not valid java name and contains not printable characters */
    private static String m1152(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20522));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 65354));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61625));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k a() {
        return this.f1774c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        this.f1772a.setImageBitmap(null);
        setOnClickListener(null);
        this.f1774c = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(k kVar) {
        this.f1774c = kVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Bitmap bitmap) {
        this.f1772a.setImageBitmap(bitmap);
    }
}
