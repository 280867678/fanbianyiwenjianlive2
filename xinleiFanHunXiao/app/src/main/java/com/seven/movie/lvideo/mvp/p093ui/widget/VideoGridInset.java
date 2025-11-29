package com.seven.movie.lvideo.mvp.p093ui.widget;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.jess.arms.utils.DeviceUtils;

/* renamed from: com.seven.movie.lvideo.mvp.ui.widget.VideoGridInset */
/* loaded from: classes14.dex */
public class VideoGridInset extends RecyclerView.ItemDecoration {
    float height;
    private int space;
    float width;

    public VideoGridInset(int i, Context context) {
        this.space = i;
        initSize(context);
    }

    private void initSize(Context context) {
        this.width = (((int) DeviceUtils.getScreenWidth(context)) - DeviceUtils.dpToPixel(context, 4.0f)) / 3.0f;
        this.height = this.width / 0.75f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (recyclerView.getChildLayoutPosition(view) % 3 == 0) {
            rect.right = (this.space / 3) * 2;
        } else if (recyclerView.getChildLayoutPosition(view) % 3 == 1) {
            int i = this.space;
            rect.left = i / 3;
            rect.right = i / 3;
        } else if (recyclerView.getChildLayoutPosition(view) % 3 == 2) {
            rect.left = (this.space / 3) * 2;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = (int) this.height;
        view.setLayoutParams(layoutParams);
    }
}
