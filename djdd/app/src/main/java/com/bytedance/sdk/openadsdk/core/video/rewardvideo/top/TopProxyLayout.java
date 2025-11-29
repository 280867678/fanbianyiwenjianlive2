package com.bytedance.sdk.openadsdk.core.video.rewardvideo.top;

import a.b.a.g0;
import a.b.a.h0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class TopProxyLayout extends View implements a<TopProxyLayout> {

    /* renamed from: a  reason: collision with root package name */
    private a f2679a;

    public TopProxyLayout(Context context) {
        this(context, null);
    }

    /* renamed from: ًٌٌٍٍَََُُّّّّّْْْٖٟٟٟٖٟٖٟٝٚ٘ٚٙٔٗٝٔ٘ٗٝٝٞ  reason: not valid java name and contains not printable characters */
    private static int m1783(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1181259908;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٍٍٍََََُُُِِّّْْْْْٖٖٕٜٜٓٚٞٗ٘ٚٛٛٚٔٗٝٗ٘  reason: not valid java name and contains not printable characters */
    private static String m1784(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 59488));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 29722));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 54255));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public TopProxyLayout a(boolean z, @g0 k kVar) {
        TopLayoutDislike2 topLayoutDislike2;
        boolean z2 = true;
        if (!kVar.l() || kVar.c() != 1) {
            z2 = false;
        }
        if (!kVar.V() || z2) {
            topLayoutDislike2 = new TopLayout1(getContext()).a(z, kVar);
        } else {
            topLayoutDislike2 = new TopLayoutDislike2(getContext()).a(z, kVar);
        }
        if (topLayoutDislike2 instanceof a) {
            this.f2679a = topLayoutDislike2;
            ViewParent parent = getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                a(topLayoutDislike2, (ViewGroup) parent);
            }
            return this;
        }
        s.e(m1784("\ue834瑵펟ﾯ\ue812瑵펗ﾆ\ue82c瑻펖ﾐ\ue815瑮").intern(), m1784("\ue816瑳펊ﾈ\ue840瑴펀ﾋ\ue840瑳펂ﾏ\ue80c瑿펂ﾚ\ue80e瑮펜\uffdf\ue829瑎펀ﾏ\ue82c瑻펖ﾐ\ue815瑮폏ﾖ\ue80e瑮펊ﾍ\ue806瑻펌ﾚ").intern());
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void b() {
        a aVar = this.f2679a;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setListener(b bVar) {
        a aVar = this.f2679a;
        if (aVar != null) {
            aVar.setListener(bVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setShowCountDown(boolean z) {
        a aVar = this.f2679a;
        if (aVar != null) {
            aVar.setShowCountDown(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setShowDislike(boolean z) {
        a aVar = this.f2679a;
        if (aVar != null) {
            aVar.setShowDislike(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setShowSkip(boolean z) {
        a aVar = this.f2679a;
        if (aVar != null) {
            aVar.setShowSkip(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setShowSound(boolean z) {
        a aVar = this.f2679a;
        if (aVar != null) {
            aVar.setShowSound(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setSkipEnable(boolean z) {
        a aVar = this.f2679a;
        if (aVar != null) {
            aVar.setSkipEnable(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void setSoundMute(boolean z) {
        a aVar = this.f2679a;
        if (aVar != null) {
            aVar.setSoundMute(z);
        }
    }

    public TopProxyLayout(Context context, @h0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TopProxyLayout(Context context, @h0 AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        setVisibility(8);
        setWillNotDraw(true);
    }

    private void a(View view, ViewGroup viewGroup) {
        int indexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, indexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, indexOfChild);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void a(CharSequence charSequence, CharSequence charSequence2) {
        a aVar = this.f2679a;
        if (aVar != null) {
            aVar.a(charSequence, charSequence2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.a
    public void a() {
        a aVar = this.f2679a;
        if (aVar != null) {
            aVar.a();
        }
    }
}
