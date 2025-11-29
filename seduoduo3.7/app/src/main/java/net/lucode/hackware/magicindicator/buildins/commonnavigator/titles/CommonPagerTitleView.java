package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView;

/* loaded from: classes3.dex */
public class CommonPagerTitleView extends FrameLayout implements IMeasurablePagerTitleView {

    /* renamed from: a */
    public OnPagerTitleChangeListener f41234a;

    /* renamed from: b */
    public ContentPositionDataProvider f41235b;

    /* loaded from: classes3.dex */
    public interface ContentPositionDataProvider {
        int getContentBottom();

        int getContentLeft();

        int getContentRight();

        int getContentTop();
    }

    /* loaded from: classes3.dex */
    public interface OnPagerTitleChangeListener {
        /* renamed from: a */
        void m3448a(int i, int i2);

        /* renamed from: a */
        void m3447a(int i, int i2, float f, boolean z);

        /* renamed from: b */
        void m3446b(int i, int i2);

        /* renamed from: b */
        void m3445b(int i, int i2, float f, boolean z);
    }

    public CommonPagerTitleView(Context context) {
        super(context);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    /* renamed from: a */
    public void mo3443a(int i, int i2) {
        OnPagerTitleChangeListener onPagerTitleChangeListener = this.f41234a;
        if (onPagerTitleChangeListener != null) {
            onPagerTitleChangeListener.m3448a(i, i2);
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    /* renamed from: b */
    public void mo3441b(int i, int i2) {
        OnPagerTitleChangeListener onPagerTitleChangeListener = this.f41234a;
        if (onPagerTitleChangeListener != null) {
            onPagerTitleChangeListener.m3446b(i, i2);
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView
    public int getContentBottom() {
        ContentPositionDataProvider contentPositionDataProvider = this.f41235b;
        if (contentPositionDataProvider != null) {
            return contentPositionDataProvider.getContentBottom();
        }
        return getBottom();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView
    public int getContentLeft() {
        ContentPositionDataProvider contentPositionDataProvider = this.f41235b;
        if (contentPositionDataProvider != null) {
            return contentPositionDataProvider.getContentLeft();
        }
        return getLeft();
    }

    public ContentPositionDataProvider getContentPositionDataProvider() {
        return this.f41235b;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView
    public int getContentRight() {
        ContentPositionDataProvider contentPositionDataProvider = this.f41235b;
        if (contentPositionDataProvider != null) {
            return contentPositionDataProvider.getContentRight();
        }
        return getRight();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView
    public int getContentTop() {
        ContentPositionDataProvider contentPositionDataProvider = this.f41235b;
        if (contentPositionDataProvider != null) {
            return contentPositionDataProvider.getContentTop();
        }
        return getTop();
    }

    public OnPagerTitleChangeListener getOnPagerTitleChangeListener() {
        return this.f41234a;
    }

    public void setContentPositionDataProvider(ContentPositionDataProvider contentPositionDataProvider) {
        this.f41235b = contentPositionDataProvider;
    }

    public void setContentView(View view) {
        m3449a(view, (FrameLayout.LayoutParams) null);
    }

    public void setOnPagerTitleChangeListener(OnPagerTitleChangeListener onPagerTitleChangeListener) {
        this.f41234a = onPagerTitleChangeListener;
    }

    public void setContentView(int i) {
        m3449a(LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null), (FrameLayout.LayoutParams) null);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    /* renamed from: a */
    public void mo3442a(int i, int i2, float f, boolean z) {
        OnPagerTitleChangeListener onPagerTitleChangeListener = this.f41234a;
        if (onPagerTitleChangeListener != null) {
            onPagerTitleChangeListener.m3447a(i, i2, f, z);
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    /* renamed from: b */
    public void mo3440b(int i, int i2, float f, boolean z) {
        OnPagerTitleChangeListener onPagerTitleChangeListener = this.f41234a;
        if (onPagerTitleChangeListener != null) {
            onPagerTitleChangeListener.m3445b(i, i2, f, z);
        }
    }

    /* renamed from: a */
    public void m3449a(View view, FrameLayout.LayoutParams layoutParams) {
        removeAllViews();
        if (view != null) {
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            addView(view, layoutParams);
        }
    }
}
