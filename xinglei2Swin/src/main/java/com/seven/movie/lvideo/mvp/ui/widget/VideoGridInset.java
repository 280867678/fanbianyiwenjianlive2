package com.seven.movie.lvideo.mvp.ui.widget;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.State;
import com.jess.arms.utils.DeviceUtils;

public class VideoGridInset extends ItemDecoration {
    float height;
    private int space;
    float width;

    public VideoGridInset(int i, Context context) {
        this.space = i;
        initSize(context);
    }

    private void initSize(Context context) {
        this.width = (((float) ((int) DeviceUtils.getScreenWidth(context))) - DeviceUtils.dpToPixel(context, 4.0f)) / 3.0f;
        this.height = this.width / 0.75f;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, State state) {
        if (recyclerView.getChildLayoutPosition(view) % 3 == null) {
            rect.right = (this.space / 3) * 2;
        } else if (recyclerView.getChildLayoutPosition(view) % 3 == 1) {
            recyclerView = this.space;
            rect.left = recyclerView / 3;
            rect.right = recyclerView / 3;
        } else if (recyclerView.getChildLayoutPosition(view) % 3 == 2) {
            rect.left = (this.space / 3) * 2;
        }
        rect = view.getLayoutParams();
        rect.height = (int) this.height;
        view.setLayoutParams(rect);
    }
}
