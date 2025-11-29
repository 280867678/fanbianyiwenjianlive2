package com.one.cucumber.recyclerview;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.one.cucumber.C8607R;
import com.scwang.smartrefresh.layout.constant.C11549b;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.p316a.AbstractC11532f;
import com.scwang.smartrefresh.layout.p316a.AbstractC11535i;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;

/* loaded from: classes4.dex */
public class PullToRefreshFooter extends LinearLayout implements AbstractC11532f {

    /* renamed from: a */
    protected boolean f30821a = false;

    /* renamed from: b */
    protected C11549b f30822b = C11549b.f39518a;

    /* renamed from: c */
    private RelativeLayout f30823c;

    /* renamed from: d */
    private RelativeLayout f30824d;

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public void mo33253a(float f, int i, int i2) {
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public void mo33248a(@AbstractC0208af AbstractC11535i iVar, int i, int i2) {
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public void mo33247a(AbstractC11536j jVar, int i, int i2) {
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public void mo33250a(boolean z, float f, int i, int i2, int i3) {
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public boolean mo33254a() {
        return false;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: b */
    public void mo33241b(@AbstractC0208af AbstractC11536j jVar, int i, int i2) {
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    @AbstractC0208af
    public View getView() {
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    public void setPrimaryColors(int... iArr) {
    }

    public PullToRefreshFooter(Context context) {
        super(context);
        m40587a(context);
    }

    public PullToRefreshFooter(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m40587a(context);
    }

    public PullToRefreshFooter(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m40587a(context);
    }

    /* renamed from: a */
    private void m40587a(Context context) {
        View inflate = LayoutInflater.from(context).inflate(C8607R.C8611layout.recyclerview_pulltorefresh_footer, this);
        this.f30823c = (RelativeLayout) inflate.findViewById(C8607R.C8610id.bottom_load_more);
        this.f30824d = (RelativeLayout) inflate.findViewById(C8607R.C8610id.bottom_no_data);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11532f
    /* renamed from: a */
    public boolean mo33251a(boolean z) {
        this.f30821a = z;
        if (this.f30821a) {
            this.f30824d.setVisibility(0);
            this.f30823c.setVisibility(8);
            return true;
        }
        this.f30823c.setVisibility(0);
        this.f30824d.setVisibility(8);
        return true;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    @AbstractC0208af
    public C11549b getSpinnerStyle() {
        return this.f30822b;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public int mo33246a(@AbstractC0208af AbstractC11536j jVar, boolean z) {
        if (this.f30821a) {
            this.f30824d.setVisibility(0);
            this.f30823c.setVisibility(8);
        } else {
            this.f30823c.setVisibility(0);
            this.f30824d.setVisibility(8);
        }
        return 0;
    }

    @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11543f
    /* renamed from: a */
    public void mo33252a(AbstractC11536j jVar, RefreshState refreshState, RefreshState refreshState2) {
        if (this.f30821a) {
            this.f30824d.setVisibility(0);
            this.f30823c.setVisibility(8);
            return;
        }
        this.f30823c.setVisibility(0);
        this.f30824d.setVisibility(8);
    }
}
