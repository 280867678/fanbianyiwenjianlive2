package com.niming.weipa.share.widget;

import android.content.Context;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.share.ShareViewModel;
import com.niming.weipa.utils.MyAppUtil;
import com.wechat.gogogo_0423.R;

/* loaded from: classes2.dex */
public class ShareTextViewItem extends BaseShareViewItem {
    private TextView tvTextShare;

    @Override // com.niming.weipa.share.widget.BaseShareViewItem
    int addInflaterView() {
        return R.layout.item_view_share_text;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.share.widget.BaseShareViewItem, com.niming.framework.base.BaseView
    public void initView() {
        super.initView();
        this.tvTextShare = (TextView) findViewById(R.id.tvTextShare);
        this.tvTextShare.setMovementMethod(ScrollingMovementMethod.getInstance());
        findViewById(R.id.llShareTextContainer).setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.share.widget.ShareTextViewItem.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MyAppUtil.f32702a.m6432b(ShareTextViewItem.this.context, ShareTextViewItem.this.getShareUrl());
                ToastUtils.m30055a("已复制到剪切板");
            }
        });
    }

    public String getShareUrl() {
        return ((AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class)).getConfig().getSys().getShare_url();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.share.widget.BaseShareViewItem, com.niming.framework.base.BaseView
    public void update() {
        super.update();
        this.tvTextShare.setText(((ShareViewModel) this.data).getTextShare().getText());
    }

    public ShareTextViewItem(Context context) {
        super(context);
    }
}
