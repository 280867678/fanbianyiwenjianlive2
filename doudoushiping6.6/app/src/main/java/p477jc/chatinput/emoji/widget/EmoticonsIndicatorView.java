package p477jc.chatinput.emoji.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import co.tinode.tinodesdk.C1908R;
import java.util.ArrayList;
import java.util.Iterator;
import p477jc.chatinput.emoji.EmoticonsKeyboardUtils;
import p477jc.chatinput.emoji.data.PageSetEntity;

/* renamed from: jc.chatinput.emoji.widget.EmoticonsIndicatorView */
/* loaded from: classes.dex */
public class EmoticonsIndicatorView extends LinearLayout {
    private static final int MARGIN_LEFT = 4;
    protected Context mContext;
    protected Drawable mDrawableNomal;
    protected Drawable mDrawableSelect;
    protected ArrayList<ImageView> mImageViews;
    protected LinearLayout.LayoutParams mLeftLayoutParams;

    /* JADX WARN: Finally extract failed */
    public EmoticonsIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        setOrientation(0);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C1908R.styleable.jccore_EmoticonsIndicatorView, 0, 0);
        try {
            this.mDrawableSelect = obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_EmoticonsIndicatorView_bmpSelect);
            this.mDrawableNomal = obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_EmoticonsIndicatorView_bmpNomal);
            obtainStyledAttributes.recycle();
            if (this.mDrawableNomal == null) {
                this.mDrawableNomal = getResources().getDrawable(C1908R.C1910drawable.jccore_indicator_point_nomal);
            }
            if (this.mDrawableSelect == null) {
                this.mDrawableSelect = getResources().getDrawable(C1908R.C1910drawable.jccore_indicator_point_select);
            }
            this.mLeftLayoutParams = new LinearLayout.LayoutParams(-2, -2);
            this.mLeftLayoutParams.leftMargin = EmoticonsKeyboardUtils.dip2px(context, 4.0f);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void playTo(int i, PageSetEntity pageSetEntity) {
        if (checkPageSetEntity(pageSetEntity)) {
            updateIndicatorCount(pageSetEntity.getPageCount());
            Iterator<ImageView> it2 = this.mImageViews.iterator();
            while (it2.hasNext()) {
                it2.next().setImageDrawable(this.mDrawableNomal);
            }
            this.mImageViews.get(i).setImageDrawable(this.mDrawableSelect);
        }
    }

    public void playBy(int i, int i2, PageSetEntity pageSetEntity) {
        if (checkPageSetEntity(pageSetEntity)) {
            updateIndicatorCount(pageSetEntity.getPageCount());
            if (i < 0 || i2 < 0 || i2 == i) {
                i = 0;
                i2 = 0;
            }
            if (i < 0) {
                i = 0;
                i2 = 0;
            }
            this.mImageViews.get(i).setImageDrawable(this.mDrawableNomal);
            this.mImageViews.get(i2).setImageDrawable(this.mDrawableSelect);
        }
    }

    protected boolean checkPageSetEntity(PageSetEntity pageSetEntity) {
        if (pageSetEntity == null || !pageSetEntity.isShowIndicator()) {
            setVisibility(8);
            return false;
        }
        setVisibility(0);
        return true;
    }

    protected void updateIndicatorCount(int i) {
        if (this.mImageViews == null) {
            this.mImageViews = new ArrayList<>();
        }
        if (i > this.mImageViews.size()) {
            int size = this.mImageViews.size();
            while (size < i) {
                ImageView imageView = new ImageView(this.mContext);
                imageView.setImageDrawable(size == 0 ? this.mDrawableSelect : this.mDrawableNomal);
                addView(imageView, this.mLeftLayoutParams);
                this.mImageViews.add(imageView);
                size++;
            }
        }
        for (int i2 = 0; i2 < this.mImageViews.size(); i2++) {
            if (i2 >= i) {
                this.mImageViews.get(i2).setVisibility(8);
            } else {
                this.mImageViews.get(i2).setVisibility(0);
            }
        }
    }
}
