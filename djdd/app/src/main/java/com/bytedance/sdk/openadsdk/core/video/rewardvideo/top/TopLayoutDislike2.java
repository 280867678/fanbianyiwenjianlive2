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
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class TopLayoutDislike2 extends FrameLayout implements a<TopLayoutDislike2> {

    /* renamed from: a  reason: collision with root package name */
    private View f2667a;

    /* renamed from: b  reason: collision with root package name */
    private ImageView f2668b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f2669c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f2670d;

    /* renamed from: e  reason: collision with root package name */
    private k f2671e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f2672f;

    /* renamed from: g  reason: collision with root package name */
    private b f2673g;

    /* renamed from: h  reason: collision with root package name */
    private CharSequence f2674h;

    /* renamed from: i  reason: collision with root package name */
    private CharSequence f2675i;

    public TopLayoutDislike2(@g0 Context context) {
        this(context, null);
    }

    /* renamed from: ًٌٌٌٍََََُِِّْْٟٕٟٖٖٕٟٟٕٕٟٙ٘ٚٞٓ٘ٔٓ٘ٗٙٞٞٙ  reason: not valid java name and contains not printable characters */
    private static int m1775(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1133206629);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٌٍٍَُُِِِٜٟٜٟٓٝٚٞٝٓٓٚٙٙ٘ٞٝٔٓ٘ٔ٘ٓٚٛ  reason: not valid java name and contains not printable characters */
    private static String m1776(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64562));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18749));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63185));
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
        this.f2673g = bVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setShowCountDown(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setShowDislike(boolean z) {
        View view = this.f2667a;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setShowSkip(boolean z) {
        TextView textView = this.f2669c;
        if (textView != null) {
            textView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setShowSound(boolean z) {
        ImageView imageView = this.f2668b;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setSkipEnable(boolean z) {
        TextView textView = this.f2669c;
        if (textView != null) {
            textView.setEnabled(z);
            this.f2669c.setClickable(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setSoundMute(boolean z) {
        this.f2672f = z;
        this.f2668b.setImageResource(this.f2672f ? z.d(getContext(), m1776("ﱆ䥉\uf68eﾒﱇ䥉\uf6b4").intern()) : z.d(getContext(), m1776("ﱆ䥉\uf68eﾊﱜ䥐\uf6a4ﾋﱗ").intern()));
    }

    public TopLayoutDislike2(@g0 Context context, @h0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void c() {
        View view = this.f2667a;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.TopLayoutDislike2.1
                /* renamed from: ًًٌٍٍََُّّّّّْٟٖٕٕٕٟٟٖٕٜ٘ٗٚٝٚ٘ٔٔٗٚٓٛٗٝ٘٘  reason: not valid java name and contains not printable characters */
                private static String m1777(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 30060));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 17346));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 34645));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًًٌٌٍََُُُِْْْْٖٟٜٟٜٜٟٞٛٗٝ٘٘ٙٙٓٙٛٗٚٗٓٙ  reason: not valid java name and contains not printable characters */
                private static int m1778(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-874489911);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.f2673g != null) {
                        TopLayoutDislike2.this.f2673g.c(view2);
                    }
                }
            });
        }
        ImageView imageView = this.f2668b;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.TopLayoutDislike2.2
                /* renamed from: ًًٌٍٍٍََِِّّْٖٕٟٕٟٟٜٖٖٔٚٝ٘ٝٝٞ٘ٔٛٛٚٓٔٗ٘ٙٔ  reason: not valid java name and contains not printable characters */
                private static String m1779(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 41292));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 55843));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 28524));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًٍٍٍٍََُُُِّّّْْْٜٜٟٜٕٖٖٖٟٔٔ٘ٛٞٞٛٓٝٔٞٚٞ  reason: not valid java name and contains not printable characters */
                private static int m1780(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 883067509;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    TopLayoutDislike2 topLayoutDislike2 = TopLayoutDislike2.this;
                    topLayoutDislike2.f2672f = !topLayoutDislike2.f2672f;
                    TopLayoutDislike2.this.f2668b.setImageResource(TopLayoutDislike2.this.f2672f ? z.d(TopLayoutDislike2.this.getContext(), m1779("ꄸ\uda57漳ﾒꄹ\uda57漉").intern()) : z.d(TopLayoutDislike2.this.getContext(), m1779("ꄸ\uda57漳ﾊꄢ\uda4e漙ﾋꄩ").intern()));
                    if (TopLayoutDislike2.this.f2673g != null) {
                        TopLayoutDislike2.this.f2673g.b(view2);
                    }
                }
            });
        }
        TextView textView = this.f2669c;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.TopLayoutDislike2.3
                /* renamed from: ًٌََُُِّّْْْْٕٖٟٕٜٜٟٟٜٖٟٜٗٔٙٔٝٝٓٚٚ٘ٔٔٗٔ٘  reason: not valid java name and contains not printable characters */
                private static String m1781(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 8793));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 2546));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 55574));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًٍٍٍَُُُُُِِِِِِّْٖٜٕٜٟٟٟٟٕٜٜٖٗٙٗٝٞٛٓٙٓٗ  reason: not valid java name and contains not printable characters */
                private static int m1782(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1115489689);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.f2673g != null) {
                        TopLayoutDislike2.this.f2673g.a(view2);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void b() {
        ImageView imageView = this.f2668b;
        if (imageView != null) {
            imageView.performClick();
        }
    }

    public TopLayoutDislike2(@g0 Context context, @h0 AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2674h = "";
        this.f2675i = "";
    }

    public TopLayoutDislike2 a(boolean z, @g0 k kVar) {
        this.f2670d = z;
        this.f2671e = kVar;
        LayoutInflater.from(getContext()).inflate(z.f(getContext(), m1776("ﱆ䥉\uf68eﾋﱝ䥍\uf68eﾍﱗ䥊\uf6b0ﾍﱖ䥢\uf6b5ﾖﱁ䥑\uf6b8ﾔﱗ䥢\uf6e3").intern()), (ViewGroup) this, true);
        this.f2667a = findViewById(z.e(getContext(), m1776("ﱆ䥉\uf68eﾋﱝ䥍\uf68eﾛﱛ䥎\uf6bdﾖﱙ䥘").intern()));
        this.f2668b = (ImageView) findViewById(z.e(getContext(), m1776("ﱆ䥉\uf68eﾋﱝ䥍\uf68eﾒﱇ䥉\uf6b4").intern()));
        this.f2669c = (TextView) findViewById(z.e(getContext(), m1776("ﱆ䥉\uf68eﾋﱝ䥍\uf68eﾌﱙ䥔\uf6a1").intern()));
        this.f2669c.setVisibility(0);
        this.f2669c.setText("");
        this.f2669c.setEnabled(false);
        this.f2669c.setClickable(false);
        c();
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void a(CharSequence charSequence, CharSequence charSequence2) {
        if (!TextUtils.isEmpty(charSequence)) {
            this.f2674h = charSequence;
        }
        if (!TextUtils.isEmpty(charSequence2)) {
            this.f2675i = charSequence2;
        }
        if (this.f2669c != null) {
            CharSequence charSequence3 = this.f2674h;
            if (!TextUtils.isEmpty(this.f2675i)) {
                charSequence3 = ((Object) charSequence3) + m1776("ﰒ䥁\uf6f1").intern() + ((Object) this.f2675i);
            }
            this.f2669c.setText(charSequence3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void a() {
        TextView textView = this.f2669c;
        if (textView != null) {
            textView.performClick();
        }
    }
}
