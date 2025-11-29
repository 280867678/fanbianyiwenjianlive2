package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public class CommonPagerTitleView extends FrameLayout implements lw {
    private b a;
    private a b;

    /* loaded from: classes2.dex */
    public interface a {
        int getContentBottom();

        int getContentLeft();

        int getContentRight();

        int getContentTop();
    }

    /* loaded from: classes2.dex */
    public interface b {
        void onDeselected(int i, int i2);

        void onEnter(int i, int i2, float f, boolean z);

        void onLeave(int i, int i2, float f, boolean z);

        void onSelected(int i, int i2);
    }

    public CommonPagerTitleView(Context context) {
        super(context);
    }

    @Override // defpackage.lw
    public int getContentBottom() {
        a aVar = this.b;
        if (aVar != null) {
            return aVar.getContentBottom();
        }
        return getBottom();
    }

    @Override // defpackage.lw
    public int getContentLeft() {
        a aVar = this.b;
        if (aVar != null) {
            return aVar.getContentLeft();
        }
        return getLeft();
    }

    public a getContentPositionDataProvider() {
        return this.b;
    }

    @Override // defpackage.lw
    public int getContentRight() {
        a aVar = this.b;
        if (aVar != null) {
            return aVar.getContentRight();
        }
        return getRight();
    }

    @Override // defpackage.lw
    public int getContentTop() {
        a aVar = this.b;
        if (aVar != null) {
            return aVar.getContentTop();
        }
        return getTop();
    }

    public b getOnPagerTitleChangeListener() {
        return this.a;
    }

    @Override // defpackage.nw
    public void onDeselected(int i, int i2) {
        b bVar = this.a;
        if (bVar != null) {
            bVar.onDeselected(i, i2);
        }
    }

    @Override // defpackage.nw
    public void onEnter(int i, int i2, float f, boolean z) {
        b bVar = this.a;
        if (bVar != null) {
            bVar.onEnter(i, i2, f, z);
        }
    }

    @Override // defpackage.nw
    public void onLeave(int i, int i2, float f, boolean z) {
        b bVar = this.a;
        if (bVar != null) {
            bVar.onLeave(i, i2, f, z);
        }
    }

    @Override // defpackage.nw
    public void onSelected(int i, int i2) {
        b bVar = this.a;
        if (bVar != null) {
            bVar.onSelected(i, i2);
        }
    }

    public void setContentPositionDataProvider(a aVar) {
        this.b = aVar;
    }

    public void setContentView(View view) {
        setContentView(view, null);
    }

    public void setOnPagerTitleChangeListener(b bVar) {
        this.a = bVar;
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
}
