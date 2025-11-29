package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;

public class RVDividerGridItem4 extends Y_DividerItemDecoration {
    private int colorRes;
    private Context context;
    private final float widthDp = 8.0f;

    private float getHalfWidthDp() {
        return 4.0f;
    }

    private float getTopWidthDp() {
        return 8.0f;
    }

    public RVDividerGridItem4(Context context, @ColorRes int i) {
        super(context);
        this.context = context;
        this.colorRes = i;
    }

    public Y_Divider getDivider(int i) {
        i %= 4;
        if (i == 0) {
            return new Y_DividerBuilder().setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getHalfWidthDp(), 0.0f, 0.0f).setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 0.0f, 0.0f, 0.0f).setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getTopWidthDp(), 0.0f, 0.0f).create();
        }
        if (i == 1) {
            return new Y_DividerBuilder().setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getHalfWidthDp(), 0.0f, 0.0f).setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getHalfWidthDp(), 0.0f, 0.0f).setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getTopWidthDp(), 0.0f, 0.0f).create();
        }
        if (i == 2) {
            return new Y_DividerBuilder().setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getHalfWidthDp(), 0.0f, 0.0f).setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 8.0f, 0.0f, 0.0f).setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getTopWidthDp(), 0.0f, 0.0f).create();
        }
        if (i != 3) {
            return 0;
        }
        return new Y_DividerBuilder().setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 0.0f, 0.0f, 0.0f).setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 0.0f, 0.0f, 0.0f).setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getTopWidthDp(), 0.0f, 0.0f).create();
    }
}
