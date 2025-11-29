package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.AbstractC5909b;

/* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView */
/* loaded from: classes2.dex */
public class CommonPagerTitleView extends FrameLayout implements AbstractC5909b {

    /* renamed from: b */
    public AbstractC2912b f8837b;

    /* renamed from: c */
    public AbstractC2911a f8838c;

    /* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2911a {
        int getContentBottom();

        int getContentLeft();

        int getContentRight();

        int getContentTop();
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2912b {
        /* renamed from: a */
        void mo13821a(int i, int i2);

        /* renamed from: a */
        void mo13820a(int i, int i2, float f, boolean z);

        /* renamed from: b */
        void mo13819b(int i, int i2);

        /* renamed from: b */
        void mo13818b(int i, int i2, float f, boolean z);
    }

    public CommonPagerTitleView(Context context) {
        super(context);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerTitleView
    /* renamed from: a */
    public void mo2066a(int i, int i2) {
        AbstractC2912b bVar = this.f8837b;
        if (bVar != null) {
            bVar.mo13821a(i, i2);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerTitleView
    /* renamed from: b */
    public void mo2064b(int i, int i2) {
        AbstractC2912b bVar = this.f8837b;
        if (bVar != null) {
            bVar.mo13819b(i, i2);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5909b
    public int getContentBottom() {
        AbstractC2911a aVar = this.f8838c;
        if (aVar != null) {
            return aVar.getContentBottom();
        }
        return getBottom();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5909b
    public int getContentLeft() {
        AbstractC2911a aVar = this.f8838c;
        if (aVar != null) {
            return aVar.getContentLeft();
        }
        return getLeft();
    }

    public AbstractC2911a getContentPositionDataProvider() {
        return this.f8838c;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5909b
    public int getContentRight() {
        AbstractC2911a aVar = this.f8838c;
        if (aVar != null) {
            return aVar.getContentRight();
        }
        return getRight();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5909b
    public int getContentTop() {
        AbstractC2911a aVar = this.f8838c;
        if (aVar != null) {
            return aVar.getContentTop();
        }
        return getTop();
    }

    public AbstractC2912b getOnPagerTitleChangeListener() {
        return this.f8837b;
    }

    public void setContentPositionDataProvider(AbstractC2911a aVar) {
        this.f8838c = aVar;
    }

    public void setContentView(View view) {
        setContentView(view, null);
    }

    public void setOnPagerTitleChangeListener(AbstractC2912b bVar) {
        this.f8837b = bVar;
    }

    public void setContentView(View view, FrameLayout.LayoutParams layoutParams) {
        removeAllViews();
        if (view != null) {
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            addView(view, layoutParams);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerTitleView
    /* renamed from: a */
    public void mo2065a(int i, int i2, float f, boolean z) {
        AbstractC2912b bVar = this.f8837b;
        if (bVar != null) {
            bVar.mo13820a(i, i2, f, z);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerTitleView
    /* renamed from: b */
    public void mo2063b(int i, int i2, float f, boolean z) {
        AbstractC2912b bVar = this.f8837b;
        if (bVar != null) {
            bVar.mo13818b(i, i2, f, z);
        }
    }

    public void setContentView(int i) {
        setContentView(LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null), null);
    }
}
