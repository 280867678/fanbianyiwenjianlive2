package com.one.cucumber.widget.component;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.Nav;
import com.one.cucumber.p280d.C8930b;

/* loaded from: classes4.dex */
public class ChannelGridHeaderView extends ConstraintLayout {

    /* renamed from: j */
    private ImageView f37731j;

    /* renamed from: k */
    private TextView f37732k;

    public ChannelGridHeaderView(Context context) {
        super(context);
        m34990b();
    }

    public ChannelGridHeaderView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m34990b();
    }

    /* renamed from: b */
    private void m34990b() {
        LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.view_channel_grid_header, (ViewGroup) this, true);
        this.f37731j = (ImageView) findViewById(C8607R.C8610id.iv_photo);
        this.f37732k = (TextView) findViewById(C8607R.C8610id.tv_intro);
    }

    /* renamed from: a */
    public void m34991a(Nav nav) {
        this.f37732k.setText(nav.getIntro());
        C8930b.m41336b(this.f37731j, nav.getPhotoAddr());
    }
}
