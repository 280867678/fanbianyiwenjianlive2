package com.bytedance.sdk.openadsdk.component.splash;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.p;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.widget.TTCountdownView;
import com.bytedance.sdk.openadsdk.core.widget.gif.GifView;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.w;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class TsView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final Context f1803a;

    /* renamed from: b  reason: collision with root package name */
    private GifView f1804b;

    /* renamed from: c  reason: collision with root package name */
    private TTCountdownView f1805c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f1806d;

    /* renamed from: e  reason: collision with root package name */
    private FrameLayout f1807e;

    /* renamed from: f  reason: collision with root package name */
    private FrameLayout f1808f;

    /* renamed from: g  reason: collision with root package name */
    private TextView f1809g;

    /* renamed from: h  reason: collision with root package name */
    private NativeExpressView f1810h;

    public TsView(@g0 Context context) {
        super(context);
        this.f1803a = context;
        a();
    }

    private void a() {
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        Context context = this.f1803a;
        View inflate = FrameLayout.inflate(context, z.f(context, m1170("͐箒㎠ﾌ͔箊㎞ﾌ͌箹㎉ﾖ́箑").intern()), this);
        this.f1804b = (GifView) inflate.findViewById(z.e(this.f1803a, m1170("͐箒㎠ﾌ͔箊㎞ﾌ͌箹㎞ﾛͻ箁㎖ﾙ").intern()));
        this.f1805c = (TTCountdownView) inflate.findViewById(z.e(this.f1803a, m1170("͐箒㎠ﾌ͔箊㎞ﾌ͌箹㎌ﾔ͍箖㎠ﾝ͐箈").intern()));
        this.f1806d = (ImageView) inflate.findViewById(z.e(this.f1803a, m1170("͐箒㎠ﾌ͔箊㎞ﾌ͌箹㎉ﾖ̀箃㎐ﾠͅ箂㎠ﾒ͑箒㎚").intern()));
        this.f1807e = (FrameLayout) inflate.findViewById(z.e(this.f1803a, m1170("͐箒㎠ﾌ͔箊㎞ﾌ͌箹㎉ﾖ̀箃㎐ﾠ͇箉㎑ﾋͅ箏㎑ﾚ͖").intern()));
        this.f1808f = (FrameLayout) inflate.findViewById(z.e(this.f1803a, m1170("͐箒㎠ﾌ͔箊㎞ﾌ͌箹㎚ﾇ͔箔㎚ﾌ͗箹㎜ﾐ͊箒㎞ﾖ͊箃㎍").intern()));
        this.f1809g = (TextView) inflate.findViewById(z.e(this.f1803a, m1170("͐箒㎠ﾞ̀箹㎓ﾐ̓箉").intern()));
    }

    /* renamed from: ًًًٌٍٍٍٍَُِّّْْٕٕٜٖٜٟٖٖٜٜٟٜٗ٘ٓٚٞٙٗٚٙٝٞٝٞ  reason: not valid java name and contains not printable characters */
    private static int m1169(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1413565354);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًٌٍٍَََُُِِِْْْٜٜٕٜٕٜٙٝٓٛٞٓٙٙٛٙٛ٘ٚٔٚ  reason: not valid java name and contains not printable characters */
    private static String m1170(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 804));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 31718));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13311));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TTCountdownView getCountDownView() {
        return this.f1805c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View getDislikeView() {
        return this.f1805c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FrameLayout getVideoContainer() {
        return this.f1807e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setAdlogoViewVisibility(int i2) {
        ag.a(this.f1809g, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCountDownTime(int i2) {
        TTCountdownView tTCountdownView = this.f1805c;
        if (tTCountdownView != null) {
            tTCountdownView.setCountDownTime(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDrawable(Drawable drawable) {
        this.f1804b.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f1804b.setImageDrawable(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setExpressView(NativeExpressView nativeExpressView) {
        if (nativeExpressView != null) {
            this.f1810h = nativeExpressView;
            this.f1808f.addView(this.f1810h);
            setExpressViewVisibility(0);
            setVideoViewVisibility(8);
            setImageViewVisibility(8);
        }
    }

    void setExpressViewVisibility(int i2) {
        ag.a(this.f1808f, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setGifView(byte[] bArr) {
        this.f1804b.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f1804b.a(bArr, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setImageViewVisibility(int i2) {
        ag.a(this.f1804b, i2);
    }

    @Override // android.view.View
    public final void setOnClickListener(@h0 View.OnClickListener onClickListener) {
        w.a(m1170("䴩⪧롇꣗ͷ箖㎓ﾞ͗箎涀\uabb5䴉ᜎ扳ﾰ͊箥㎓ﾖ͇箍㎳ﾖ͗箒㎚ﾑ́箔").intern());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void setOnClickListenerInternal(@h0 View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        w.a(m1170("䴩⪧롇꣗ͷ箖㎓ﾞ͗箎涀\uabb5䴉ᜎ扳ﾰ͊箲㎐ﾊ͇箎㎳ﾖ͗箒㎚ﾑ́箔").intern());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"ClickableViewAccessibility"})
    public final void setOnTouchListenerInternal(View.OnTouchListener onTouchListener) {
        super.setOnTouchListener(onTouchListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSkipIconVisibility(int i2) {
        ag.a(this.f1805c, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void setSkipListener(View.OnClickListener onClickListener) {
        TTCountdownView tTCountdownView = this.f1805c;
        if (tTCountdownView != null) {
            tTCountdownView.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setVideoViewVisibility(int i2) {
        ag.a(this.f1807e, i2);
        ag.a(this.f1806d, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void setVoiceViewImageResource(@p int i2) {
        ImageView imageView = this.f1806d;
        if (imageView != null) {
            imageView.setImageResource(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void setVoiceViewListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f1806d;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }
}
