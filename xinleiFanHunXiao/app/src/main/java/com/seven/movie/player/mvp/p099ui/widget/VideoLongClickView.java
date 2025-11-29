package com.seven.movie.player.mvp.p099ui.widget;

import android.content.Context;
import android.view.View;
import com.seven.movie.player.C5252R;

/* renamed from: com.seven.movie.player.mvp.ui.widget.VideoLongClickView */
/* loaded from: classes2.dex */
public class VideoLongClickView extends BasePlayerDialogView {
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public VideoLongClickView(Context context) {
        super(context);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.BasePlayerDialogView
    protected int getViewForRes() {
        return C5252R.C5259layout.view_long_click;
    }
}
