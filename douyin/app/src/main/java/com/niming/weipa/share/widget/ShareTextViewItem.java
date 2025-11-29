package com.niming.weipa.share.widget;

import android.content.Context;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.blankj.utilcode.util.ToastUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.base.BaseView;
import com.niming.framework.basedb.h;
import com.niming.framework.net.Result;
import com.niming.weipa.e.a;
import com.niming.weipa.e.c;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.share.ShareViewModel;
import com.niming.weipa.utils.v;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class ShareTextViewItem extends BaseShareViewItem {
    private TextView tvTextShare;

    public ShareTextViewItem(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportAction(String str, String str2) {
        c.b().g(str, str2, new a() { // from class: com.niming.weipa.share.widget.ShareTextViewItem.2
            @Override // com.niming.weipa.e.a
            protected void onSuccess(Result result) {
            }
        });
    }

    @Override // com.niming.weipa.share.widget.BaseShareViewItem
    int addInflaterView() {
        return R.layout.item_view_share_text;
    }

    public String getShareUrl() {
        return ((AuthLoginDeviceModel) h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class)).getConfig().getSys().getShare_url();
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
                v.f9338a.a(((BaseView) ShareTextViewItem.this).context, ShareTextViewItem.this.getShareUrl());
                ToastUtils.d("已复制到剪切板");
                ShareTextViewItem.this.reportAction(FirebaseAnalytics.a.s, "");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.share.widget.BaseShareViewItem, com.niming.framework.base.BaseView
    public void update() {
        super.update();
        this.tvTextShare.setText(((ShareViewModel) this.data).getTextShare().getText());
    }
}
