package com.qq.ssw.v2.kefu;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.AbstractActivityC1951m;
import tencent.p191fc.BaseFragment;
import tencent.p254hd.LiuYanFragment;
import tencent.p703vs.C5964j;

/* compiled from: KeFuActivity.kt */
/* renamed from: com.qq.ssw.v2.kefu.KeFuActivity */
/* loaded from: classes.dex */
public final class KeFuActivity extends AbstractActivityC1951m<LiuYanFragment> {
    public KeFuActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1951m
    /* renamed from: C */
    public void mo8578C(FrameLayout frameLayout, ImageView imageView, TextView textView) {
        C5964j.m2153e(frameLayout, "navContainerUI");
        C5964j.m2153e(imageView, "navBackUI");
        C5964j.m2153e(textView, "navTitleUI");
        frameLayout.setBackgroundColor(getColor(R.color.self_color_000000));
        textView.setText("客服");
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        return new LiuYanFragment();
    }
}
