package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;

public class RVDividerHorizontalLinear extends Y_DividerItemDecoration {
    private int colorRes;
    private Context context;
    private boolean isFirstItemLeftSideLine = true;
    private float widthDp = 0.8f;

    private float getPaddingWidthDp() {
        return 0.0f;
    }

    public RVDividerHorizontalLinear(Context context, @ColorRes int i) {
        super(context);
        this.context = context;
        this.colorRes = i;
    }

    public RVDividerHorizontalLinear(Context context, @ColorRes int i, float f) {
        super(context);
        this.context = context;
        this.colorRes = i;
        this.widthDp = f;
    }

    public RVDividerHorizontalLinear(Context context, @ColorRes int i, float f, boolean z) {
        super(context);
        this.context = context;
        this.colorRes = i;
        this.widthDp = f;
        this.isFirstItemLeftSideLine = z;
    }

    public Y_Divider getDivider(int i) {
        if (i == 0 && this.isFirstItemLeftSideLine) {
            return new Y_DividerBuilder().setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, getPaddingWidthDp(), getPaddingWidthDp()).create();
        }
        if (i == 1) {
            return new Y_DividerBuilder().setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, getPaddingWidthDp(), getPaddingWidthDp()).setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, getPaddingWidthDp(), getPaddingWidthDp()).create();
        }
        return new Y_DividerBuilder().setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, getPaddingWidthDp(), getPaddingWidthDp()).create();
    }
}
