package com.seven.movie.player.mvp.p099ui.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import com.seven.movie.commonres.image.HImageConfig;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.seven.movie.player.mvp.ui.adapter.PreviewHotspotAdapter */
/* loaded from: classes2.dex */
public class PreviewHotspotAdapter extends PagerAdapter {
    HImageConfig hImageConfig;
    private List<String> mData;

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NonNull Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        return view == obj;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.mData.size();
    }

    public PreviewHotspotAdapter(Context context, List<String> list) {
        this.mData = new ArrayList();
        this.mData = list;
        this.hImageConfig = new HImageConfig(context);
        this.hImageConfig.providerPlaceholderPosterVertical();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
        ImageView imageView = new ImageView(viewGroup.getContext());
        this.hImageConfig.loadImg(imageView, this.mData.get(i));
        viewGroup.addView(imageView);
        return imageView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        viewGroup.removeView((View) obj);
    }

    public void refreshData(List<String> list) {
        if (list != null) {
            this.mData.clear();
            this.mData.addAll(list);
            notifyDataSetChanged();
        }
    }
}
