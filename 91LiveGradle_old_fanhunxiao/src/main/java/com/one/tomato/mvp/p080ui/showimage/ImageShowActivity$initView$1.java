package com.one.tomato.mvp.p080ui.showimage;

import android.support.p002v4.view.ViewPager;
import android.widget.TextView;
import com.one.tomato.R$id;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.showimage.ImageShowActivity$initView$1 */
/* compiled from: ImageShowActivity.kt */
public final class ImageShowActivity$initView$1 implements ViewPager.OnPageChangeListener {
    final /* synthetic */ ImageShowActivity this$0;

    @Override // android.support.p002v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // android.support.p002v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    ImageShowActivity$initView$1(ImageShowActivity imageShowActivity) {
        this.this$0 = imageShowActivity;
    }

    @Override // android.support.p002v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R$id.tv_no);
        Intrinsics.checkExpressionValueIsNotNull(textView, "tv_no");
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(i + 1));
        sb.append("/");
        ArrayList arrayList = this.this$0.imageBeans;
        sb.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
        textView.setText(sb.toString());
    }
}
