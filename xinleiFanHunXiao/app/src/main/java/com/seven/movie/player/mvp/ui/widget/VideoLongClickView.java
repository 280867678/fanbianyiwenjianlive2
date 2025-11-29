package com.seven.movie.player.mvp.ui.widget;

import android.content.Context;
import android.view.View;
import com.seven.movie.player.R;

/* loaded from: classes2.dex */
public class VideoLongClickView extends BasePlayerDialogView {
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public VideoLongClickView(Context context) {
        super(context);
    }

    @Override // com.seven.movie.player.mvp.ui.widget.BasePlayerDialogView
    protected int getViewForRes() {
        return R.layout.view_long_click;
    }
}
