package com.one.tomato.mvp.ui.post.view;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.widget.NestedScrollView;
import android.util.AttributeSet;
import android.view.View;
import com.one.tomato.utils.p;

/* loaded from: classes.dex */
public class MyNestScrollView extends NestedScrollView {
    int a;
    int b;

    public MyNestScrollView(@NonNull Context context) {
        super(context);
    }

    @Override // android.support.v4.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        super.onNestedPreScroll(view, i, i2, iArr);
        if (this.b < this.a) {
            iArr[0] = i;
            iArr[1] = i2;
            scrollBy(0, i2);
        }
        p.a("yan5", (Object) ("dx " + i + " dy " + i2 + " " + iArr[0] + " " + iArr[1] + " scrollY " + this.b));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.widget.NestedScrollView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        this.b = i2;
    }

    public void setMyScrollHeight(int i) {
        this.a = i;
    }

    public MyNestScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MyNestScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
