package com.seven.movie.player.mvp.ui.widget;

import android.content.Context;
import android.view.View;
import com.seven.movie.player.R;

public class VideoLongClickView extends BasePlayerDialogView {
    public void onClick(View view) {
    }

    public VideoLongClickView(Context context) {
        super(context);
    }

    protected int getViewForRes() {
        return R.layout.view_long_click;
    }
}
