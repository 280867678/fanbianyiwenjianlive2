package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;

public class RVDividerProductDetail extends Y_DividerItemDecoration {
    private int colorRes;
    private Context context;
    private boolean isHeadView = true;
    private final float widthDp = 10.0f;

    private float getHeadViewWidthDp() {
        return 10.0f;
    }

    public RVDividerProductDetail(Context context, @ColorRes int i) {
        super(context);
        this.context = context;
        this.colorRes = i;
    }

    public Y_Divider getDivider(int i) {
        if (i == 0) {
            return new Y_DividerBuilder().setRightSideLine(true, ContextCompat.getColor(this.context, R.color.fq_colorWhite), 0.0f, 0.0f, 0.0f).setLeftSideLine(true, ContextCompat.getColor(this.context, R.color.fq_colorWhite), 0.0f, 0.0f, 0.0f).setTopSideLine(true, ContextCompat.getColor(this.context, R.color.fq_colorWhite), 0.0f, 0.0f, 0.0f).setBottomSideLine(false, ContextCompat.getColor(this.context, R.color.fq_colorWhite), 0.0f, 0.0f, 0.0f).create();
        }
        int i2 = i % 2;
        if (i2 == 0) {
            i = new Y_DividerBuilder().setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 5.0f, 0.0f, 0.0f).setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f).setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getTopDp(i), 0.0f, 0.0f).create();
        } else if (i2 != 1) {
            i = 0;
        } else {
            i = new Y_DividerBuilder().setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 5.0f, 0.0f, 0.0f).setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f).setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getTopDp(i), 0.0f, 0.0f).create();
        }
        return i;
    }

    private float getTopDp(int i) {
        if (!this.isHeadView) {
            if (i != 0) {
                if (i == 1) {
                }
            }
            return 10.0f;
        } else if (i == 1 || i == 2) {
            return 10.0f;
        }
        return 0;
    }
}
