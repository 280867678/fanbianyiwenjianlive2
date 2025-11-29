package com.app.hubert.guide.p094b;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.support.p019v4.view.ViewPager;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;

/* renamed from: com.app.hubert.guide.b.c */
/* loaded from: classes2.dex */
public class C3208c {

    /* renamed from: a */
    private static final String f9598a = "NoSaveStateFrameLayout";

    /* renamed from: a */
    public static Rect m61395a(View view, View view2) {
        if (view2 == null || view == null) {
            throw new IllegalArgumentException("parent and child can not be null .");
        }
        View view3 = null;
        Context context = view2.getContext();
        if (context instanceof Activity) {
            view3 = ((Activity) context).getWindow().getDecorView();
        }
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        if (view2 == view) {
            view2.getHitRect(rect);
            return rect;
        }
        View view4 = view2;
        while (view4 != view3 && view4 != view) {
            C3206a.m61407c("tmp class:" + view4.getClass().getSimpleName());
            view4.getHitRect(rect2);
            C3206a.m61407c("tmp hit Rect:" + rect2);
            if (!view4.getClass().equals(f9598a)) {
                rect.left += rect2.left;
                rect.top += rect2.top;
            }
            view4 = (View) view4.getParent();
            if (view4 != null) {
                if (view4.getParent() instanceof ScrollView) {
                    int scrollY = ((ScrollView) view4.getParent()).getScrollY();
                    C3206a.m61407c("scrollY:" + scrollY);
                    rect.top = rect.top - scrollY;
                }
                if (view4.getParent() instanceof HorizontalScrollView) {
                    int scrollX = ((HorizontalScrollView) view4.getParent()).getScrollX();
                    C3206a.m61407c("scrollX:" + scrollX);
                    rect.left = rect.left - scrollX;
                }
                if (view4.getParent() != null && (view4.getParent() instanceof ViewPager)) {
                    view4 = (View) view4.getParent();
                }
            } else {
                throw new IllegalArgumentException("the view is not showing in the window!");
            }
        }
        rect.right = rect.left + view2.getMeasuredWidth();
        rect.bottom = rect.top + view2.getMeasuredHeight();
        return rect;
    }
}
