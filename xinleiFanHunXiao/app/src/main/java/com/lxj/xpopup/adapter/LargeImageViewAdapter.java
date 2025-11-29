package com.lxj.xpopup.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.github.piasy.biv.indicator.progresspie.ProgressPieIndicator;
import com.github.piasy.biv.view.BigImageView;
import com.github.piasy.biv.view.GlideImageViewFactory;
import com.github.piasy.biv.view.ImageViewFactory;
import com.lxj.xpopup.interfaces.XPopupLargeImageLoader;
import java.util.List;

/* loaded from: classes.dex */
public class LargeImageViewAdapter extends PagerAdapter {
    private XPopupLargeImageLoader imageLoader;
    private List<Object> urls;
    private ImageViewFactory viewFactory = new GlideImageViewFactory();

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        return view == obj;
    }

    public LargeImageViewAdapter(List<Object> list, XPopupLargeImageLoader xPopupLargeImageLoader) {
        this.urls = list;
        this.imageLoader = xPopupLargeImageLoader;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.urls.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
        BigImageView bigImageView = new BigImageView(viewGroup.getContext());
        bigImageView.setInitScaleType(3);
        bigImageView.setOptimizeDisplay(true);
        bigImageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        bigImageView.setProgressIndicator(new ProgressPieIndicator());
        bigImageView.setImageViewFactory(this.viewFactory);
        viewGroup.addView(bigImageView, -1, -1);
        if (this.imageLoader != null) {
            int size = i % this.urls.size();
            bigImageView.setId(size);
            this.imageLoader.loadImage(i, this.urls.get(size), bigImageView);
        }
        return bigImageView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        if (obj == null) {
            super.destroyItem(viewGroup, i, obj);
            return;
        }
        if (obj instanceof BigImageView) {
            BigImageView bigImageView = (BigImageView) obj;
            this.imageLoader.cleanCache(bigImageView.getContext(), bigImageView);
            SubsamplingScaleImageView ssiv = bigImageView.getSSIV();
            if (ssiv != null) {
                ssiv.recycle();
            }
        }
        viewGroup.removeView((View) obj);
    }
}
