package com.niming.weipa.p298ui.profile.widget;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.profile.widget.InviteLinkDialogItem */
/* loaded from: classes2.dex */
public class InviteLinkDialogItem extends BaseAdapterView<UserInfo2.ServiceLinkBean> {

    /* renamed from: a */
    private ImageView f31556a;

    /* renamed from: b */
    private TextView f31557b;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_invite_link_item;
    }

    public InviteLinkDialogItem(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f31556a = (ImageView) findViewById(R.id.ivIcon);
        this.f31557b = (TextView) findViewById(R.id.tvContent);
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        ImageLoaderUtils.m11512a(this.context, ((UserInfo2.ServiceLinkBean) this.data).getIcon(), this.f31556a, String.valueOf(((UserInfo2.ServiceLinkBean) this.data).getId()));
        this.f31557b.setText(((UserInfo2.ServiceLinkBean) this.data).getTitle());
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
            ToastUtils.m30055a("打开链接失败");
        }
    }
}
