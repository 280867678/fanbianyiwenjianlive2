package com.niming.weipa.share.widget;

import android.content.Context;
import com.wechat.gogogo_0423.R;

/* loaded from: classes2.dex */
public class ShareLinkViewItem extends BaseShareViewItem {
    @Override // com.niming.weipa.share.widget.BaseShareViewItem
    int addInflaterView() {
        return R.layout.item_view_share_link;
    }

    public ShareLinkViewItem(Context context) {
        super(context);
    }
}
