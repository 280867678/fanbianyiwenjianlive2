package com.niming.weipa.p298ui.profile.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.profile.activity.FocusOnActivity;
import com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageActivity;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.profile.widget.FocusOnItemView */
/* loaded from: classes2.dex */
public class FocusOnItemView extends BaseAdapterView<RelationListBean> {

    /* renamed from: a */
    private ImageView f31542a;

    /* renamed from: b */
    private TextView f31543b;

    /* renamed from: c */
    private TextView f31544c;

    /* renamed from: d */
    private TextView f31545d;

    /* renamed from: e */
    private LinearLayout f31546e;

    /* renamed from: f */
    private boolean f31547f;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_focus_on_item_view;
    }

    public FocusOnItemView(Context context, boolean z) {
        super(context);
        this.f31547f = z;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f31542a = (ImageView) findViewById(R.id.ivAvatar);
        this.f31543b = (TextView) findViewById(R.id.tvNickname);
        this.f31545d = (TextView) findViewById(R.id.tvRelationship);
        this.f31546e = (LinearLayout) findViewById(R.id.llFocusContainer);
        this.f31544c = (TextView) findViewById(R.id.tvIntro);
        this.f31546e.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.profile.widget.FocusOnItemView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!FocusOnItemView.this.f31547f) {
                    ((FocusOnActivity) FocusOnItemView.this.context).m8530a();
                    VideoInfo2 videoInfo2 = new VideoInfo2();
                    VideoInfo2.UserBean userBean = new VideoInfo2.UserBean();
                    userBean.setNick(((RelationListBean) FocusOnItemView.this.data).getNick());
                    userBean.setCode(((RelationListBean) FocusOnItemView.this.data).getCode());
                    userBean.setAvatar(((RelationListBean) FocusOnItemView.this.data).getAvatar());
                    videoInfo2.setUser(userBean);
                    PersonalHomePageActivity.f31430a.m8153a(FocusOnItemView.this.context, videoInfo2);
                }
            }
        });
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        ImageLoaderUtils.m11498f(this.context, ((RelationListBean) this.data).getAvatar(), this.f31542a);
        this.f31543b.setText(TextUtils.isEmpty(((RelationListBean) this.data).getNick()) ? "老湿" : ((RelationListBean) this.data).getNick());
        if (this.f31547f) {
            this.f31544c.setVisibility(8);
        } else if (TextUtils.isEmpty(((RelationListBean) this.data).getIntro())) {
            this.f31544c.setText("TA还没有添加身份说明~");
        } else {
            this.f31544c.setText(((RelationListBean) this.data).getIntro());
        }
    }

    /* renamed from: a */
    private void m7974a(int i) {
        switch (i) {
            case 0:
                this.f31545d.setText("关注");
                this.f31545d.setBackground(this.context.getResources().getDrawable(R.drawable.shape_origin_blue_radiu_3));
                return;
            case 1:
                this.f31545d.setText("取消关注");
                this.f31545d.setBackground(this.context.getResources().getDrawable(R.drawable.shape_gray2_radiu_3));
                return;
            case 2:
                this.f31545d.setText("关注");
                this.f31545d.setBackground(this.context.getResources().getDrawable(R.drawable.shape_origin_blue_radiu_3));
                return;
            case 3:
                this.f31545d.setText("互相关注");
                this.f31545d.setBackground(this.context.getResources().getDrawable(R.drawable.shape_gray2_radiu_3));
                return;
            case 4:
                this.f31545d.setText("自己");
                this.f31545d.setBackground(this.context.getResources().getDrawable(R.drawable.shape_gray2_radiu_3));
                return;
            default:
                return;
        }
    }
}
