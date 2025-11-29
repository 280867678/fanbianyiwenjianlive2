package com.bytedance.sdk.openadsdk.core.video.view;

import a.b.a.h0;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class RewardDislikeToast extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private Handler f2694a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f2695b;

    public RewardDislikeToast(Context context) {
        this(context, null);
    }

    /* renamed from: ًًًًٌٌٌٍٍٍَُُِِّّّْٜٜٜٜٟٝٚٝٚٞٙٛٝٞٙٙٙ٘ٚٙٔ  reason: not valid java name and contains not printable characters */
    private static String m1801(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56069));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 20430));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4232));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٍٍَََِِّّّْْٟٟٖٖٕٕٟٟٖٜٕٖٛٛٝٔ٘ٛ٘ٝٝٞٔٚٚٔٚ  reason: not valid java name and contains not printable characters */
    private static int m1802(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1378850473);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void b() {
        setVisibility(8);
        this.f2694a.removeCallbacksAndMessages(null);
    }

    public RewardDislikeToast(Context context, @h0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(Context context) {
        this.f2695b = new TextView(context);
        this.f2695b.setClickable(false);
        this.f2695b.setFocusable(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        int a2 = (int) ag.a(n.a(), 20.0f);
        int a3 = (int) ag.a(n.a(), 12.0f);
        this.f2695b.setPadding(a2, a3, a2, a3);
        this.f2695b.setLayoutParams(layoutParams);
        this.f2695b.setTextColor(-1);
        this.f2695b.setTextSize(16.0f);
        this.f2695b.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor(m1801("\udb26侍\u10cbￏ\udb35俾Ⴘￏ\udb35").intern()));
        gradientDrawable.setCornerRadius(ag.a(n.a(), 6.0f));
        this.f2695b.setBackgroundDrawable(gradientDrawable);
        addView(this.f2695b);
    }

    public RewardDislikeToast(Context context, @h0 AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2694a = new Handler(Looper.getMainLooper());
        setVisibility(8);
        setClickable(false);
        setFocusable(false);
        a(context);
    }

    public void a(final String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f2694a.removeCallbacksAndMessages(null);
            this.f2694a.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.view.RewardDislikeToast.1
                /* renamed from: ًٌٍٍٍَََُُّْْٜٖٖٖٖٖٖٖٟٜٖٛٙٗٙٛٚٓٓٝٗ٘ٔٗٞٗٗ  reason: not valid java name and contains not printable characters */
                private static int m1803(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 562980105;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًًًًًٌٍٍٍََُِِِِِّّْٖٟٕٟٕٜ٘ٔٙ٘ٗٙٓٝٙ٘ٗٓٝ  reason: not valid java name and contains not printable characters */
                private static String m1804(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 64241));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 36712));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 22348));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (RewardDislikeToast.this.f2695b != null) {
                        RewardDislikeToast.this.f2695b.setText(String.valueOf(str));
                    }
                    RewardDislikeToast.this.setVisibility(0);
                }
            });
            this.f2694a.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.view.RewardDislikeToast.2
                /* renamed from: ًًًًٌٍٍََُِِِّّّْْٜٖٖٕٖٖٛٛٓٝٝٚ٘ٝٓٔٙٓٔ٘ٝٞ  reason: not valid java name and contains not printable characters */
                private static int m1805(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 568701094;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًٌٌٌٌٍَُِِّّّٖٟٜٖٖٟٜٖٕٖٜٕٛٚ٘ٚٝٗٝٙٔٓٗٞٓ٘ٚ  reason: not valid java name and contains not printable characters */
                private static String m1806(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 46086));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 16931));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 189));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // java.lang.Runnable
                public void run() {
                    RewardDislikeToast.this.setVisibility(8);
                }
            }, 2000L);
        }
    }

    public void a() {
        setVisibility(8);
        this.f2694a.removeCallbacksAndMessages(null);
    }
}
