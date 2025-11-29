package com.wasai.apk.view.behavior;

import android.content.Context;
import android.graphics.Color;
import android.support.design.widget.CoordinatorLayout;
import android.support.p036v7.widget.Toolbar;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.imsdk.TIMImageElem;
import com.wasai.apk.R;
import com.wasai.apk.banner.MZBannerView;

/* loaded from: classes2.dex */
public class TranslucentBehavior extends CoordinatorLayout.AbstractC0176b<Toolbar> {

    /* renamed from: a */
    private int f23380a = 0;

    /* renamed from: b */
    private View f23381b;

    public TranslucentBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo3536a(CoordinatorLayout coordinatorLayout, Toolbar toolbar, View view) {
        return view instanceof MZBannerView;
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    public boolean mo3534b(CoordinatorLayout coordinatorLayout, Toolbar toolbar, View view) {
        if (this.f23380a == 0) {
            this.f23380a = toolbar.getBottom() * 3;
        }
        if (this.f23381b == null) {
            this.f23381b = toolbar.findViewById(R.id.title_nick_tv);
        }
        float y = view.getY() / this.f23380a;
        if (y >= 1.0f) {
            y = 1.0f;
        }
        float f = y * 255.0f;
        toolbar.setBackgroundColor(Color.argb((int) f, (int) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN, (int) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN, (int) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN));
        View view2 = this.f23381b;
        if (view2 == null) {
            return true;
        }
        view2.setAlpha(f);
        return true;
    }
}
