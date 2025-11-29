package com.fanchen.imovie.view;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;

/* loaded from: classes.dex */
public class PlayerToolbar extends Toolbar {

    /* renamed from: P */
    public boolean f12945P = true;

    public PlayerToolbar(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int height = getHeight();
        if (Build.VERSION.SDK_INT >= 19 && height > 0 && this.f12945P) {
            this.f12945P = false;
            int i3 = -1;
            int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                i3 = getResources().getDimensionPixelSize(identifier);
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.height += i3;
            setLayoutParams(layoutParams);
            setPadding(0, i3, 0, 0);
        }
    }

    public PlayerToolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PlayerToolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
