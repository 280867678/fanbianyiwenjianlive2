package com.one.cucumber.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.request.RequestOptions;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.main.MovBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.widget.component.VideoTagView;
import com.zhouwei.mzbanner.p458a.AbstractC17442b;

/* renamed from: com.one.cucumber.adapter.g */
/* loaded from: classes4.dex */
public class C8779g implements AbstractC17442b<MovBean> {

    /* renamed from: a */
    private ImageView f28557a;

    /* renamed from: b */
    private TextView f28558b;

    /* renamed from: c */
    private ImageView f28559c;

    /* renamed from: d */
    private VideoTagView f28560d;

    @Override // com.zhouwei.mzbanner.p458a.AbstractC17442b
    /* renamed from: a */
    public View mo18247a(Context context) {
        View inflate = LayoutInflater.from(context).inflate(C8607R.C8611layout.tab_banner_item, (ViewGroup) null);
        this.f28557a = (ImageView) inflate.findViewById(C8607R.C8610id.banner_image);
        this.f28558b = (TextView) inflate.findViewById(C8607R.C8610id.banner_name);
        this.f28558b.setVisibility(0);
        this.f28559c = (ImageView) inflate.findViewById(C8607R.C8610id.iv_vip);
        this.f28560d = (VideoTagView) inflate.findViewById(C8607R.C8610id.video_tag_view);
        return inflate;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo18246a(Context context, int i, MovBean movBean) {
        this.f28558b.setText(movBean.getMovName());
        this.f28559c.setVisibility(movBean.getVipFlag() == 1 ? 0 : 8);
        VideoTagView videoTagView = this.f28560d;
        if (videoTagView != null) {
            videoTagView.m34956a(movBean);
        }
        C8930b.m41335b(this.f28557a, movBean.getAllCovers().getHorizontal_large(), (RequestOptions) null);
    }
}
