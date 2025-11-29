package com.niming.weipa.ui.profile.widget;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.c.a;
import com.niming.weipa.model.UserInfo2;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class InviteLinkDialogItem extends BaseAdapterView<UserInfo2.ServiceLinkBean> {
    private ImageView o0;
    private TextView p0;

    public InviteLinkDialogItem(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_invite_link_item;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.o0 = (ImageView) findViewById(R.id.ivIcon);
        this.p0 = (TextView) findViewById(R.id.tvContent);
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        try {
            String url = ((UserInfo2.ServiceLinkBean) this.data).getUrl();
            if (!TextUtils.isEmpty(url)) {
                this.context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
            }
        } catch (Exception unused) {
            ToastUtils.d("打开链接失败");
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        a.a(this.context, ((UserInfo2.ServiceLinkBean) this.data).getIcon(), this.o0, String.valueOf(((UserInfo2.ServiceLinkBean) this.data).getId()));
        this.p0.setText(((UserInfo2.ServiceLinkBean) this.data).getTitle());
    }
}
