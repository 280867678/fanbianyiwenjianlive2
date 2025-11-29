package com.one.cucumber.recyclerview;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.one.cucumber.C8607R;
import com.scwang.smartrefresh.layout.constant.C11549b;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.p316a.AbstractC11533g;
import com.scwang.smartrefresh.layout.p316a.AbstractC11535i;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import java.util.Random;

/* loaded from: classes4.dex */
public class PullToRefreshHeader extends LinearLayout implements AbstractC11533g {

    /* renamed from: a */
    protected C11549b f30825a = C11549b.f39518a;

    /* renamed from: b */
    private TextView f30826b;

    /* renamed from: c */
    private LottieAnimationView f30827c;

    /* renamed from: d */
    private String[] f30828d;

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public int mo33246a(@AbstractC0208af AbstractC11536j jVar, boolean z) {
        return 0;
    }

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
    public void mo33247a(@AbstractC0208af AbstractC11536j jVar, int i, int i2) {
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

    public PullToRefreshHeader(Context context) {
        super(context);
        m40586a(context);
    }

    public PullToRefreshHeader(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m40586a(context);
    }

    public PullToRefreshHeader(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m40586a(context);
    }

    /* renamed from: a */
    private void m40586a(Context context) {
        View inflate = LayoutInflater.from(context).inflate(C8607R.C8611layout.recyclerview_pulltorefresh_header, this);
        this.f30827c = (LottieAnimationView) inflate.findViewById(C8607R.C8610id.animation_view);
        this.f30827c.setVisibility(8);
        this.f30826b = (TextView) inflate.findViewById(C8607R.C8610id.tv_tips);
        this.f30826b.setVisibility(8);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    @AbstractC0208af
    public C11549b getSpinnerStyle() {
        return this.f30825a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11543f
    /* renamed from: a */
    public void mo33252a(AbstractC11536j jVar, RefreshState refreshState, RefreshState refreshState2) {
        switch (refreshState2) {
            case PullDownToRefresh:
                if (this.f30828d == null) {
                    this.f30828d = getResources().getStringArray(C8607R.array.pull_to_refresh_header_tips);
                }
                this.f30826b.setText(this.f30828d[new Random().nextInt(this.f30828d.length)]);
                break;
            case PullDownCanceled:
            case ReleaseToRefresh:
            case ReleaseToTwoLevel:
            case RefreshReleased:
            case Refreshing:
                break;
            case None:
            case RefreshFinish:
                this.f30827c.setVisibility(8);
                this.f30826b.setVisibility(8);
                return;
            default:
                return;
        }
        this.f30827c.setVisibility(0);
        this.f30826b.setVisibility(0);
    }
}
