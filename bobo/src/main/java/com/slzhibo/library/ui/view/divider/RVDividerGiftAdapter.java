package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;

public class RVDividerGiftAdapter extends Y_DividerItemDecoration {
    private int colorRes;
    private Context context;
    private boolean isAllLine;
    private float widthDp;

    public RVDividerGiftAdapter(Context context2, @ColorRes int i) {
        this(context2, i, false);
    }

    public RVDividerGiftAdapter(Context context2, @ColorRes int i, boolean z) {
        super(context2);
        this.widthDp = 0.8f;
        this.isAllLine = false;
        this.context = context2;
        this.colorRes = i;
        this.isAllLine = z;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        if (this.isAllLine) {
            if (i != 0 && i != 1 && i != 2 && i != 3) {
                int i2 = i % 4;
                if (i2 == 0) {
                    return new Y_DividerBuilder().setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        return new Y_DividerBuilder().setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 0.0f, 0.0f, 0.0f).setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 0.0f, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
                    }
                    if (i2 != 3) {
                        return null;
                    }
                }
                return new Y_DividerBuilder().setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
            } else if (i == 0) {
                return new Y_DividerBuilder().setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
            } else {
                if (i == 3) {
                    return new Y_DividerBuilder().setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
                }
                return new Y_DividerBuilder().setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
            }
        } else if (i != 0 && i != 1 && i != 2 && i != 3) {
            int i3 = i % 4;
            if (i3 == 0) {
                return new Y_DividerBuilder().setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
            }
            if (i3 == 1 || i3 == 2 || i3 == 3) {
                return new Y_DividerBuilder().setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
            }
            return null;
        } else if (i == 0) {
            return new Y_DividerBuilder().setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
        } else {
            return new Y_DividerBuilder().setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
        }
    }
}
