package com.niming.weipa.p274ui.hot_video.dialog_fragment;

import android.content.Context;
import com.lili.dwalulu.R;
import com.niming.weipa.p274ui.discovered.widget.CommonVideoEmptyItemView;

/* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.CommentEmptyItemView */
/* loaded from: classes2.dex */
public class CommentEmptyItemView extends CommonVideoEmptyItemView {
    @Override // com.niming.weipa.p274ui.discovered.widget.CommonVideoEmptyItemView, com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_empty_comment;
    }

    public CommentEmptyItemView(Context context) {
        super(context);
    }
}
