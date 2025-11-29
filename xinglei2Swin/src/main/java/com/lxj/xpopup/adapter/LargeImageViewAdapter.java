package com.lxj.xpopup.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import com.github.piasy.biv.indicator.progresspie.ProgressPieIndicator;
import com.github.piasy.biv.view.BigImageView;
import com.github.piasy.biv.view.GlideImageViewFactory;
import com.github.piasy.biv.view.ImageViewFactory;
import com.lxj.xpopup.interfaces.XPopupLargeImageLoader;
import java.util.List;

public class LargeImageViewAdapter extends PagerAdapter {
    private XPopupLargeImageLoader imageLoader;
    private List<Object> urls;
    private ImageViewFactory viewFactory = new GlideImageViewFactory();

    public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        return view == obj;
    }

    public LargeImageViewAdapter(List<Object> list, XPopupLargeImageLoader xPopupLargeImageLoader) {
        this.urls = list;
        this.imageLoader = xPopupLargeImageLoader;
    }

    public int getCount() {
        return this.urls.size();
    }

    @NonNull
    public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
        View bigImageView = new BigImageView(viewGroup.getContext());
        bigImageView.setInitScaleType(3);
        bigImageView.setOptimizeDisplay(true);
        bigImageView.setLayoutParams(new LayoutParams(-1, -1));
        bigImageView.setProgressIndicator(new ProgressPieIndicator());
        bigImageView.setImageViewFactory(this.viewFactory);
        viewGroup.addView(bigImageView, -1, -1);
        if (this.imageLoader != null) {
            viewGroup = i % this.urls.size();
            bigImageView.setId(viewGroup);
            this.imageLoader.loadImage(i, this.urls.get(viewGroup), bigImageView);
        }
        return bigImageView;
    }

    public void destroyItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        if (obj == null) {
            super.destroyItem(viewGroup, i, obj);
            return;
        }
        if ((obj instanceof BigImageView) != 0) {
            BigImageView bigImageView = (BigImageView) obj;
            this.imageLoader.cleanCache(bigImageView.getContext(), bigImageView);
            i = bigImageView.getSSIV();
            if (i != 0) {
                i.recycle();
            }
        }
        viewGroup.removeView((View) obj);
    }
}
