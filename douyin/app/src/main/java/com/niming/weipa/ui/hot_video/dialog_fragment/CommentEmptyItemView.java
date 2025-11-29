package com.niming.weipa.ui.hot_video.dialog_fragment;

import android.content.Context;
import com.niming.weipa.ui.discovered.widget.CommonVideoEmptyItemView;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class CommentEmptyItemView extends CommonVideoEmptyItemView {
    public CommentEmptyItemView(Context context) {
        super(context);
    }

    @Override // com.niming.weipa.ui.discovered.widget.CommonVideoEmptyItemView, com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_empty_comment;
    }
}
