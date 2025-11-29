package com.niming.weipa.p274ui.profile.widget;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p270b.ImageLoaderUtils;

/* renamed from: com.niming.weipa.ui.profile.widget.InviteLinkDialogItem */
/* loaded from: classes2.dex */
public class InviteLinkDialogItem extends BaseAdapterView<UserInfo2.ServiceLinkBean> {

    /* renamed from: a */
    private ImageView f28423a;

    /* renamed from: b */
    private TextView f28424b;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_invite_link_item;
    }

    public InviteLinkDialogItem(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f28423a = (ImageView) findViewById(R.id.ivIcon);
        this.f28424b = (TextView) findViewById(R.id.tvContent);
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        ImageLoaderUtils.m9155a(this.context, ((UserInfo2.ServiceLinkBean) this.data).getIcon(), this.f28423a, String.valueOf(((UserInfo2.ServiceLinkBean) this.data).getId()));
        this.f28424b.setText(((UserInfo2.ServiceLinkBean) this.data).getTitle());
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
            ToastUtils.m26597a("打开链接失败");
        }
    }
}
