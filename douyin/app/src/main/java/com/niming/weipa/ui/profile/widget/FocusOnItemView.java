package com.niming.weipa.ui.profile.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.niming.framework.base.BaseAdapterView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.profile.activity.FocusOnActivity;
import com.niming.weipa.ui.profile.profile_home.PersonalHomePageActivity;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class FocusOnItemView extends BaseAdapterView<RelationListBean> {
    private ImageView o0;
    private TextView p0;
    private TextView q0;
    private TextView r0;
    private LinearLayout s0;
    private boolean t0;

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!FocusOnItemView.this.t0) {
                ((FocusOnActivity) ((BaseView) FocusOnItemView.this).context).b();
                VideoInfo2 videoInfo2 = new VideoInfo2();
                VideoInfo2.UserBean userBean = new VideoInfo2.UserBean();
                userBean.setNick(((RelationListBean) ((BaseView) FocusOnItemView.this).data).getNick());
                userBean.setCode(((RelationListBean) ((BaseView) FocusOnItemView.this).data).getCode());
                userBean.setAvatar(((RelationListBean) ((BaseView) FocusOnItemView.this).data).getAvatar());
                videoInfo2.setUser(userBean);
                PersonalHomePageActivity.s0.a(((BaseView) FocusOnItemView.this).context, videoInfo2);
            }
        }
    }

    public FocusOnItemView(Context context, boolean z) {
        super(context);
        this.t0 = z;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_focus_on_item_view;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.o0 = (ImageView) findViewById(R.id.ivAvatar);
        this.p0 = (TextView) findViewById(R.id.tvNickname);
        this.r0 = (TextView) findViewById(R.id.tvRelationship);
        this.s0 = (LinearLayout) findViewById(R.id.llFocusContainer);
        this.q0 = (TextView) findViewById(R.id.tvIntro);
        this.s0.setOnClickListener(new a());
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        com.niming.weipa.c.a.a(this.context, ((RelationListBean) this.data).getAvatar(), this.o0);
        this.p0.setText(TextUtils.isEmpty(((RelationListBean) this.data).getNick()) ? "老湿" : ((RelationListBean) this.data).getNick());
        if (this.t0) {
            this.q0.setVisibility(8);
        } else if (TextUtils.isEmpty(((RelationListBean) this.data).getIntro())) {
            this.q0.setText("TA还没有添加身份说明~");
        } else {
            this.q0.setText(((RelationListBean) this.data).getIntro());
        }
    }

    private void a(int i) {
        if (i == 0) {
            this.r0.setText("关注");
            this.r0.setBackground(this.context.getResources().getDrawable(R.drawable.shape_origin_blue_radiu_3));
        } else if (i == 1) {
            this.r0.setText("取消关注");
            this.r0.setBackground(this.context.getResources().getDrawable(R.drawable.shape_gray2_radiu_3));
        } else if (i == 2) {
            this.r0.setText("关注");
            this.r0.setBackground(this.context.getResources().getDrawable(R.drawable.shape_origin_blue_radiu_3));
        } else if (i == 3) {
            this.r0.setText("互相关注");
            this.r0.setBackground(this.context.getResources().getDrawable(R.drawable.shape_gray2_radiu_3));
        } else if (i == 4) {
            this.r0.setText("自己");
            this.r0.setBackground(this.context.getResources().getDrawable(R.drawable.shape_gray2_radiu_3));
        }
    }
}
