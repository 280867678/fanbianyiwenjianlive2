package com.niming.weipa.p274ui.welfare_cards.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.AvatarModel;
import com.niming.weipa.widget.CircleImageView;

/* renamed from: com.niming.weipa.ui.welfare_cards.widget.ChooseAvaterItemView */
/* loaded from: classes2.dex */
public class ChooseAvaterItemView extends BaseAdapterView<AvatarModel> {

    /* renamed from: a */
    private CircleImageView f28973a;

    /* renamed from: b */
    private View f28974b;

    /* renamed from: c */
    private ImageView f28975c;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_choose_avater;
    }

    public ChooseAvaterItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f28973a = (CircleImageView) findViewById(R.id.ivAvatar);
        this.f28974b = findViewById(R.id.ivAvatarBg);
        this.f28975c = (ImageView) findViewById(R.id.ivRight);
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f28973a.setImageResource(((AvatarModel) this.data).getAvatarUrl());
        int i = 0;
        this.f28974b.setVisibility(((AvatarModel) this.data).isSelected() ? 0 : 4);
        ImageView imageView = this.f28975c;
        if (!((AvatarModel) this.data).isSelected()) {
            i = 4;
        }
        imageView.setVisibility(i);
    }
}
