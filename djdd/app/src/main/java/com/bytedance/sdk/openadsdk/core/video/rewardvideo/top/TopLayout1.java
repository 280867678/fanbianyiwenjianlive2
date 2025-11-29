package com.bytedance.sdk.openadsdk.core.video.rewardvideo.top;

import a.b.a.g0;
import a.b.a.h0;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class TopLayout1 extends FrameLayout implements a<TopLayout1> {

    /* renamed from: a  reason: collision with root package name */
    private TextView f2658a;

    /* renamed from: b  reason: collision with root package name */
    private ImageView f2659b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f2660c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f2661d;

    /* renamed from: e  reason: collision with root package name */
    private k f2662e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f2663f;

    /* renamed from: g  reason: collision with root package name */
    private b f2664g;

    public TopLayout1(@g0 Context context) {
        this(context, null);
    }

    /* renamed from: ًًٌٌٌٌٌََُُُُُِِْْٕٟٖٖٕٜٖٙٙٓٗٚٝٗ٘ٞٛٚ٘ٓٛٙ  reason: not valid java name and contains not printable characters */
    private static int m1769(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1929846549);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌَُِِّّّّْْْْٕٖٕٕٟٚٞٙٓ٘٘ٞٙٛٗٔٛٙٞ٘ٞٝٚٚ  reason: not valid java name and contains not printable characters */
    private static String m1770(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 23105));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 46657));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 5958));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setListener(b bVar) {
        this.f2664g = bVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setShowCountDown(boolean z) {
        TextView textView = this.f2658a;
        if (textView != null) {
            textView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setShowDislike(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setShowSkip(boolean z) {
        TextView textView = this.f2660c;
        if (textView != null) {
            textView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setShowSound(boolean z) {
        ImageView imageView = this.f2659b;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setSkipEnable(boolean z) {
        TextView textView = this.f2660c;
        if (textView != null) {
            textView.setEnabled(z);
            this.f2660c.setClickable(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setSoundMute(boolean z) {
        this.f2663f = z;
        this.f2659b.setImageResource(this.f2663f ? z.d(getContext(), m1770("娵똵\u1719ﾒ娴똵ᜣ").intern()) : z.d(getContext(), m1770("娵똵\u1719ﾊ娯똬ᜳﾋ娤").intern()));
    }

    public TopLayout1(@g0 Context context, @h0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void c() {
        ImageView imageView = this.f2659b;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.TopLayout1.1
                /* renamed from: ًًٌٍٍٍٍٍٍٍََُِّّْْْْٕٟٜٜٜٕٚٓ٘ٝٙٔٚٝٛٛٔٝ٘ٛ  reason: not valid java name and contains not printable characters */
                private static int m1771(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1788895661);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًٌٌٌٍٍٍٍََُُُُُِِّْْٜٖٖٟٕٖٕٖٛ٘ٓٞٛٛٞٝٓٓٝٞ  reason: not valid java name and contains not printable characters */
                private static String m1772(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 43626));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 43301));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 58708));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TopLayout1 topLayout1 = TopLayout1.this;
                    topLayout1.f2663f = !topLayout1.f2663f;
                    TopLayout1.this.f2659b.setImageResource(TopLayout1.this.f2663f ? z.d(TopLayout1.this.getContext(), m1772("ꨞꥑ\ue50bﾒꨟꥑ\ue531").intern()) : z.d(TopLayout1.this.getContext(), m1772("ꨞꥑ\ue50bﾊꨄꥈ\ue521ﾋꨏ").intern()));
                    if (TopLayout1.this.f2664g != null) {
                        TopLayout1.this.f2664g.b(view);
                    }
                }
            });
        }
        TextView textView = this.f2660c;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.TopLayout1.2
                /* renamed from: ًًَََََُُِِّْْٖٕٕٕٟٜ٘ٙ٘ٝ٘ٙٙٔٛ٘ٝٗٚ٘ٗٛٙ٘ٗٝ  reason: not valid java name and contains not printable characters */
                private static int m1773(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-260236535);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ٍٍََُُُُِِّّّّْٕٖٜٟٜٖٜٕٕٖٝٝٞٔ٘ٗٔٓٔٝٚٗٗٝٓ  reason: not valid java name and contains not printable characters */
                private static String m1774(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 41428));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 35994));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 34125));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TopLayout1.this.f2664g != null) {
                        TopLayout1.this.f2664g.a(view);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void b() {
        ImageView imageView = this.f2659b;
        if (imageView != null) {
            imageView.performClick();
        }
    }

    public TopLayout1(@g0 Context context, @h0 AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    public TopLayout1 a(boolean z, @g0 k kVar) {
        int i2;
        this.f2661d = z;
        this.f2662e = kVar;
        if (this.f2661d) {
            i2 = z.f(getContext(), m1770("娵똵\u1719ﾋ娮똱\u1719ﾍ娤똶ᜧﾍ娥똞\u1777").intern());
        } else {
            i2 = z.f(getContext(), m1770("娵똵\u1719ﾋ娮똱\u1719ﾙ娴똭ᜪﾠ婰").intern());
        }
        LayoutInflater.from(getContext()).inflate(i2, (ViewGroup) this, true);
        boolean z2 = this.f2661d;
        String intern = m1770("娵똵\u1719ﾋ娮똱\u1719ﾌ娪똨᜶").intern();
        String intern2 = m1770("娵똵\u1719ﾋ娮똱\u1719ﾒ娴똵ᜣ").intern();
        String intern3 = m1770("娵똵\u1719ﾋ娮똱\u1719ﾜ娮똴ᜨﾋ娥똮ᜱﾑ").intern();
        if (z2) {
            this.f2658a = (TextView) findViewById(z.e(getContext(), intern3));
            this.f2659b = (ImageView) findViewById(z.e(getContext(), intern2));
            this.f2660c = (TextView) findViewById(z.e(getContext(), intern));
        } else {
            this.f2658a = (TextView) findViewById(z.e(getContext(), intern3));
            this.f2659b = (ImageView) findViewById(z.e(getContext(), intern2));
            this.f2660c = (TextView) findViewById(z.e(getContext(), intern));
        }
        c();
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void a(CharSequence charSequence, CharSequence charSequence2) {
        if (this.f2658a != null && !TextUtils.isEmpty(charSequence)) {
            this.f2658a.setText(charSequence);
        }
        if (this.f2660c != null && !TextUtils.isEmpty(charSequence2)) {
            this.f2660c.setText(charSequence2);
            if (!this.f2661d) {
                ViewGroup.LayoutParams layoutParams = this.f2660c.getLayoutParams();
                layoutParams.width = (int) (charSequence2.length() <= 2 ? ag.a(getContext(), 53.0f) : ag.a(getContext(), 96.0f));
                this.f2660c.setLayoutParams(layoutParams);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void a() {
        TextView textView = this.f2660c;
        if (textView != null) {
            textView.performClick();
        }
    }
}
