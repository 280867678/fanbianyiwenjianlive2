package com.niming.weipa.share.widget;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.share.ShareViewModel;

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
        findViewById(R.id.llShareTextContainer).setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.share.widget.ShareTextViewItem.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ShareTextViewItem shareTextViewItem = ShareTextViewItem.this;
                shareTextViewItem.toCopyShareUrl(shareTextViewItem.context);
                ToastUtils.m26597a("已复制到剪切板");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toCopyShareUrl(Context context) {
        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, getShareUrl()));
    }

    public String getShareUrl() {
        return ((AuthLoginDeviceModel) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26853i, (Class<Object>) AuthLoginDeviceModel.class)).getConfig().getSys().getShare_url();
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
