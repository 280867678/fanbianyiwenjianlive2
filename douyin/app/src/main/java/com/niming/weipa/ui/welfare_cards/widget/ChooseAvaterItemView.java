package com.niming.weipa.ui.welfare_cards.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.AvatarModel;
import com.niming.weipa.widget.CircleImageView;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class ChooseAvaterItemView extends BaseAdapterView<AvatarModel> {
    private CircleImageView o0;
    private View p0;
    private ImageView q0;

    public ChooseAvaterItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_choose_avater;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.o0 = (CircleImageView) findViewById(R.id.ivAvatar);
        this.p0 = findViewById(R.id.ivAvatarBg);
        this.q0 = (ImageView) findViewById(R.id.ivRight);
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.o0.setImageResource(((AvatarModel) this.data).getAvatarUrl());
        int i = 0;
        this.p0.setVisibility(((AvatarModel) this.data).isSelected() ? 0 : 4);
        ImageView imageView = this.q0;
        if (!((AvatarModel) this.data).isSelected()) {
            i = 4;
        }
        imageView.setVisibility(i);
    }
}
