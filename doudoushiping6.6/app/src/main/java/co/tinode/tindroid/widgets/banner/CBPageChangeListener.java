package co.tinode.tindroid.widgets.banner;

import android.graphics.Color;
import android.support.p022v7.widget.RecyclerView;
import android.widget.ImageView;
import co.tinode.tindroid.JCUITemplateUtil;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class CBPageChangeListener implements OnPageChangeListener {
    public OnPageChangeListener onPageChangeListener;
    public int[] page_indicatorId;
    public ArrayList<ImageView> pointViews;

    public CBPageChangeListener(ArrayList<ImageView> arrayList, int[] iArr) {
        this.pointViews = arrayList;
        this.page_indicatorId = iArr;
    }

    @Override // co.tinode.tindroid.widgets.banner.OnPageChangeListener
    public void onPageSelected(int i) {
        for (int i2 = 0; i2 < this.pointViews.size(); i2++) {
            if (JCUITemplateUtil.getInstance().getTpl() == JCUITemplateUtil.TPL.DEFAULT) {
                this.pointViews.get(i).setImageResource(this.page_indicatorId[1]);
                this.pointViews.get(i).setColorFilter(JCUITemplateUtil.getInstance().getThemeColor());
                if (i != i2) {
                    this.pointViews.get(i2).setImageResource(this.page_indicatorId[0]);
                    this.pointViews.get(i2).setColorFilter(Color.parseColor("#CCCCCC"));
                }
            } else {
                this.pointViews.get(i).setImageResource(this.page_indicatorId[1]);
                if (i != i2) {
                    this.pointViews.get(i2).setImageResource(this.page_indicatorId[0]);
                }
            }
        }
        OnPageChangeListener onPageChangeListener = this.onPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i);
        }
    }

    @Override // co.tinode.tindroid.widgets.banner.OnPageChangeListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        OnPageChangeListener onPageChangeListener = this.onPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onScrollStateChanged(recyclerView, i);
        }
    }

    @Override // co.tinode.tindroid.widgets.banner.OnPageChangeListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        OnPageChangeListener onPageChangeListener = this.onPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onScrolled(recyclerView, i, i2);
        }
    }

    public void setOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        this.onPageChangeListener = onPageChangeListener;
    }
}
