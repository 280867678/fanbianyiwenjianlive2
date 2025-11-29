package com.niming.weipa.p274ui.profile.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseAdapterView;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.model.UserInfo;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper;
import com.niming.weipa.p274ui.profile.FocusOnActivity;
import com.niming.weipa.p274ui.profile.profile_home.PersonalHomePageActivity;

/* renamed from: com.niming.weipa.ui.profile.view.FocusOnItemView */
/* loaded from: classes2.dex */
public class FocusOnItemView extends BaseAdapterView<RelationListBean> {

    /* renamed from: a */
    private ImageView f28373a;

    /* renamed from: b */
    private TextView f28374b;

    /* renamed from: c */
    private TextView f28375c;

    /* renamed from: d */
    private LinearLayout f28376d;

    /* renamed from: a */
    private void m7209a(boolean z) {
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_focus_on_item_view;
    }

    public FocusOnItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f28373a = (ImageView) findViewById(R.id.ivAvatar);
        this.f28374b = (TextView) findViewById(R.id.tvNickname);
        this.f28375c = (TextView) findViewById(R.id.tvRelationship);
        this.f28376d = (LinearLayout) findViewById(R.id.llFocusContainer);
        this.f28376d.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.profile.view.FocusOnItemView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((FocusOnActivity) FocusOnItemView.this.context).m7559a();
                VideoInfo2 videoInfo2 = new VideoInfo2();
                VideoInfo2.UserBean userBean = new VideoInfo2.UserBean();
                userBean.setNick(((RelationListBean) FocusOnItemView.this.data).getNick());
                userBean.setCode(((RelationListBean) FocusOnItemView.this.data).getCode());
                userBean.setAvatar(((RelationListBean) FocusOnItemView.this.data).getAvatar());
                videoInfo2.setUser(userBean);
                PersonalHomePageActivity.m7324a(FocusOnItemView.this.context, videoInfo2);
            }
        });
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        ImageLoaderUtils.m9144e(this.context, ((RelationListBean) this.data).getAvatar(), this.f28373a);
        this.f28374b.setText(TextUtils.isEmpty(((RelationListBean) this.data).getNick()) ? "老湿" : ((RelationListBean) this.data).getNick());
    }

    /* renamed from: a */
    private void m7214a(int i) {
        switch (i) {
            case 0:
                this.f28375c.setText("关注");
                this.f28375c.setBackground(this.context.getResources().getDrawable(R.drawable.shape_origin_blue_radiu_3));
                return;
            case 1:
                this.f28375c.setText("取消关注");
                this.f28375c.setBackground(this.context.getResources().getDrawable(R.drawable.shape_gray2_radiu_3));
                return;
            case 2:
                this.f28375c.setText("关注");
                this.f28375c.setBackground(this.context.getResources().getDrawable(R.drawable.shape_origin_blue_radiu_3));
                return;
            case 3:
                this.f28375c.setText("互相关注");
                this.f28375c.setBackground(this.context.getResources().getDrawable(R.drawable.shape_gray2_radiu_3));
                return;
            case 4:
                this.f28375c.setText("自己");
                this.f28375c.setBackground(this.context.getResources().getDrawable(R.drawable.shape_gray2_radiu_3));
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7211a(String str) {
        this.adapter.notifyDataSetChanged();
    }

    private String getCurrentId() {
        return ((UserInfo) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26848d, (Class<Object>) UserInfo.class)).getId();
    }

    /* renamed from: a */
    private void m7210a(String str, String str2) {
        HttpHelper.m9008a().m8952d(str, str2, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.view.FocusOnItemView.2
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    FocusOnItemView.this.m7211a(result.getResultStr("flag"));
                }
            }
        });
    }

    /* renamed from: b */
    private void m7207b(String str, String str2) {
        HttpHelper.m9008a().m8946e(str, str2, new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.view.FocusOnItemView.3
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    FocusOnItemView.this.m7211a(result.getResultStr("flag"));
                }
            }
        });
    }
}
