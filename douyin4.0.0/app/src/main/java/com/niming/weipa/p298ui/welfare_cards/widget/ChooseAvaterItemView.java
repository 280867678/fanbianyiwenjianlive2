package com.niming.weipa.p298ui.welfare_cards.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.AvatarModel;
import com.niming.weipa.widget.CircleImageView;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.welfare_cards.widget.ChooseAvaterItemView */
/* loaded from: classes2.dex */
public class ChooseAvaterItemView extends BaseAdapterView<AvatarModel> {

    /* renamed from: a */
    private CircleImageView f32460a;

    /* renamed from: b */
    private View f32461b;

    /* renamed from: c */
    private ImageView f32462c;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_choose_avater;
    }

    public ChooseAvaterItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f32460a = (CircleImageView) findViewById(R.id.ivAvatar);
        this.f32461b = findViewById(R.id.ivAvatarBg);
        this.f32462c = (ImageView) findViewById(R.id.ivRight);
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f32460a.setImageResource(((AvatarModel) this.data).getAvatarUrl());
        int i = 0;
        this.f32461b.setVisibility(((AvatarModel) this.data).isSelected() ? 0 : 4);
        ImageView imageView = this.f32462c;
        if (!((AvatarModel) this.data).isSelected()) {
            i = 4;
        }
        imageView.setVisibility(i);
    }
}
