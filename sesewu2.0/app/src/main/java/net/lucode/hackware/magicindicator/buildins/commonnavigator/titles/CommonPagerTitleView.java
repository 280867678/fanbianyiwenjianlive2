package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import tencent.p239gt.IMeasurablePagerTitleView;

/* loaded from: classes.dex */
public class CommonPagerTitleView extends FrameLayout implements IMeasurablePagerTitleView {

    /* renamed from: a */
    public AbstractC0805b f5095a;

    /* renamed from: b */
    public AbstractC0804a f5096b;

    /* renamed from: net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView$a */
    /* loaded from: classes.dex */
    public interface AbstractC0804a {
        int getContentBottom();

        int getContentLeft();

        int getContentRight();

        int getContentTop();
    }

    /* renamed from: net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView$b */
    /* loaded from: classes.dex */
    public interface AbstractC0805b {
        /* renamed from: a */
        void m9974a(int i, int i2);

        /* renamed from: b */
        void m9973b(int i, int i2, float f, boolean z);

        /* renamed from: c */
        void m9972c(int i, int i2);

        /* renamed from: d */
        void m9971d(int i, int i2, float f, boolean z);
    }

    public CommonPagerTitleView(Context context) {
        super(context);
    }

    @Override // tencent.p239gt.IPagerTitleView
    /* renamed from: a */
    public void mo8389a(int i, int i2) {
        AbstractC0805b bVar = this.f5095a;
        if (bVar != null) {
            bVar.m9974a(i, i2);
        }
    }

    @Override // tencent.p239gt.IPagerTitleView
    /* renamed from: b */
    public void mo8388b(int i, int i2, float f, boolean z) {
        AbstractC0805b bVar = this.f5095a;
        if (bVar != null) {
            bVar.m9973b(i, i2, f, z);
        }
    }

    @Override // tencent.p239gt.IPagerTitleView
    /* renamed from: c */
    public void mo8387c(int i, int i2) {
        AbstractC0805b bVar = this.f5095a;
        if (bVar != null) {
            bVar.m9972c(i, i2);
        }
    }

    @Override // tencent.p239gt.IPagerTitleView
    /* renamed from: d */
    public void mo8386d(int i, int i2, float f, boolean z) {
        AbstractC0805b bVar = this.f5095a;
        if (bVar != null) {
            bVar.m9971d(i, i2, f, z);
        }
    }

    @Override // tencent.p239gt.IMeasurablePagerTitleView
    public int getContentBottom() {
        AbstractC0804a aVar = this.f5096b;
        if (aVar != null) {
            return aVar.getContentBottom();
        }
        return getBottom();
    }

    @Override // tencent.p239gt.IMeasurablePagerTitleView
    public int getContentLeft() {
        AbstractC0804a aVar = this.f5096b;
        if (aVar != null) {
            return aVar.getContentLeft();
        }
        return getLeft();
    }

    public AbstractC0804a getContentPositionDataProvider() {
        return this.f5096b;
    }

    @Override // tencent.p239gt.IMeasurablePagerTitleView
    public int getContentRight() {
        AbstractC0804a aVar = this.f5096b;
        if (aVar != null) {
            return aVar.getContentRight();
        }
        return getRight();
    }

    @Override // tencent.p239gt.IMeasurablePagerTitleView
    public int getContentTop() {
        AbstractC0804a aVar = this.f5096b;
        if (aVar != null) {
            return aVar.getContentTop();
        }
        return getTop();
    }

    public AbstractC0805b getOnPagerTitleChangeListener() {
        return this.f5095a;
    }

    public void setContentPositionDataProvider(AbstractC0804a aVar) {
        this.f5096b = aVar;
    }

    public void setContentView(View view) {
        removeAllViews();
        if (view != null) {
            addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void setOnPagerTitleChangeListener(AbstractC0805b bVar) {
        this.f5095a = bVar;
    }

    public void setContentView(int i) {
        View inflate = LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null);
        removeAllViews();
        if (inflate != null) {
            addView(inflate, new FrameLayout.LayoutParams(-1, -1));
        }
    }
}
