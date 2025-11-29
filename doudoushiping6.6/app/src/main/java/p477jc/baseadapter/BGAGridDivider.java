package p477jc.baseadapter;

import android.graphics.Rect;
import android.support.annotation.AbstractC0240n;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;

/* renamed from: jc.baseadapter.BGAGridDivider */
/* loaded from: classes.dex */
public class BGAGridDivider extends RecyclerView.ItemDecoration {
    private int mSpace;

    private BGAGridDivider(int i) {
        this.mSpace = i;
    }

    public static BGAGridDivider newInstanceWithSpaceRes(@AbstractC0240n int i) {
        return new BGAGridDivider(BGABaseAdapterUtil.getDimensionPixelOffset(i));
    }

    public static BGAGridDivider newInstanceWithSpaceDp(int i) {
        return new BGAGridDivider(BGABaseAdapterUtil.dp2px(i));
    }

    public static BGAGridDivider newInstanceWithSpacePx(int i) {
        return new BGAGridDivider(i);
    }

    @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i = this.mSpace;
        rect.left = i;
        rect.right = i;
        rect.top = i;
        rect.bottom = i;
    }
}
