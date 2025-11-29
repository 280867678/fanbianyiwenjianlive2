package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;

public class RVDividerGiftAdapter extends Y_DividerItemDecoration {
    private int colorRes;
    private Context context;
    private boolean isAllLine;
    private float widthDp;

    public RVDividerGiftAdapter(Context context, @ColorRes int i) {
        this(context, i, false);
    }

    public RVDividerGiftAdapter(Context context, @ColorRes int i, boolean z) {
        super(context);
        this.widthDp = 0.8f;
        this.isAllLine = false;
        this.context = context;
        this.colorRes = i;
        this.isAllLine = z;
    }

    public Y_Divider getDivider(int i) {
        Y_Divider y_Divider = null;
        int i2;
        Y_Divider create;
        if (this.isAllLine) {
            if (!(i == 0 || i == 1 || i == 2)) {
                if (i != 3) {
                    i2 = i % 4;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 == 2) {
                                y_Divider = new Y_DividerBuilder().setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 0.0f, 0.0f, 0.0f).setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 0.0f, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
                            } else if (i2 != 3) {
                            }
                        }
                        y_Divider = new Y_DividerBuilder().setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
                    } else {
                        y_Divider = new Y_DividerBuilder().setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
                    }
                    return y_Divider;
                }
            }
            if (i == 0) {
                create = new Y_DividerBuilder().setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
            } else if (i == 3) {
                create = new Y_DividerBuilder().setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
            } else {
                create = new Y_DividerBuilder().setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
            }
            return create;
        }
        if (!(i == 0 || i == 1 || i == 2)) {
            if (i != 3) {
                i2 = i % 4;
                if (i2 == 0) {
                    y_Divider = new Y_DividerBuilder().setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
                } else if (i2 == 1 || i2 == 2 || i2 == 3) {
                    y_Divider = new Y_DividerBuilder().setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
                }
                return y_Divider;
            }
        }
        if (i == 0) {
            create = new Y_DividerBuilder().setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
        } else {
            create = new Y_DividerBuilder().setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f).create();
        }
        return create;
    }
}
