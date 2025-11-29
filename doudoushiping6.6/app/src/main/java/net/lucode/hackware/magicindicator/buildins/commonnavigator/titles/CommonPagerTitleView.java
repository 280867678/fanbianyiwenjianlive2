package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19955b;

/* loaded from: classes.dex */
public class CommonPagerTitleView extends FrameLayout implements AbstractC19955b {

    /* renamed from: a */
    private AbstractC19960b f61293a;

    /* renamed from: b */
    private AbstractC19959a f61294b;

    /* renamed from: net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView$a */
    /* loaded from: classes.dex */
    public interface AbstractC19959a {
        /* renamed from: a */
        int m8623a();

        /* renamed from: b */
        int m8622b();

        /* renamed from: c */
        int m8621c();

        /* renamed from: d */
        int m8620d();
    }

    /* renamed from: net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView$b */
    /* loaded from: classes.dex */
    public interface AbstractC19960b {
        void onDeselected(int i, int i2);

        void onEnter(int i, int i2, float f, boolean z);

        void onLeave(int i, int i2, float f, boolean z);

        void onSelected(int i, int i2);
    }

    public CommonPagerTitleView(Context context) {
        super(context);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19957d
    public void onSelected(int i, int i2) {
        AbstractC19960b bVar = this.f61293a;
        if (bVar != null) {
            bVar.onSelected(i, i2);
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19957d
    public void onDeselected(int i, int i2) {
        AbstractC19960b bVar = this.f61293a;
        if (bVar != null) {
            bVar.onDeselected(i, i2);
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19957d
    public void onLeave(int i, int i2, float f, boolean z) {
        AbstractC19960b bVar = this.f61293a;
        if (bVar != null) {
            bVar.onLeave(i, i2, f, z);
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19957d
    public void onEnter(int i, int i2, float f, boolean z) {
        AbstractC19960b bVar = this.f61293a;
        if (bVar != null) {
            bVar.onEnter(i, i2, f, z);
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19955b
    public int getContentLeft() {
        AbstractC19959a aVar = this.f61294b;
        if (aVar != null) {
            return aVar.m8623a();
        }
        return getLeft();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19955b
    public int getContentTop() {
        AbstractC19959a aVar = this.f61294b;
        if (aVar != null) {
            return aVar.m8622b();
        }
        return getTop();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19955b
    public int getContentRight() {
        AbstractC19959a aVar = this.f61294b;
        if (aVar != null) {
            return aVar.m8621c();
        }
        return getRight();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19955b
    public int getContentBottom() {
        AbstractC19959a aVar = this.f61294b;
        if (aVar != null) {
            return aVar.m8620d();
        }
        return getBottom();
    }

    public void setContentView(View view) {
        setContentView(view, null);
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

    public void setContentView(int i) {
        setContentView(LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null), null);
    }

    public AbstractC19960b getOnPagerTitleChangeListener() {
        return this.f61293a;
    }

    public void setOnPagerTitleChangeListener(AbstractC19960b bVar) {
        this.f61293a = bVar;
    }

    public AbstractC19959a getContentPositionDataProvider() {
        return this.f61294b;
    }

    public void setContentPositionDataProvider(AbstractC19959a aVar) {
        this.f61294b = aVar;
    }
}
