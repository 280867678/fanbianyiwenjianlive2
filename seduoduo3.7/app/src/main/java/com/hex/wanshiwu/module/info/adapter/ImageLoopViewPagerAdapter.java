package com.hex.wanshiwu.module.info.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.aiyouni.sdd67.R;
import com.hex.entity.Banner;
import com.hex.wanshiwu.base.BaseViewPagerAdapter;
import com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class ImageLoopViewPagerAdapter extends BaseViewPagerAdapter<Banner> {
    public ImageLoopViewPagerAdapter(Context context, List<Banner> list, BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> onAutoViewPagerItemClickListener) {
        super(context, list, onAutoViewPagerItemClickListener);
    }

    @Override // com.hex.wanshiwu.base.BaseViewPagerAdapter
    /* renamed from: a */
    public View mo14806a(ViewGroup viewGroup, final int i, final List<Banner> list) {
        ImageView imageView = (ImageView) LayoutInflater.from(m14967c()).inflate(R.layout.imageview, viewGroup, false);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.c.a.a.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageLoopViewPagerAdapter.this.m14807a(i, list, view);
            }
        });
        mo9085a(imageView, i, list.get(i % m14966d()));
        return imageView;
    }

    /* renamed from: a */
    public abstract void mo9085a(ImageView imageView, int i, Banner banner);

    /* renamed from: a */
    public /* synthetic */ void m14807a(int i, List list, View view) {
        BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<T> onAutoViewPagerItemClickListener = this.f28549f;
        if (onAutoViewPagerItemClickListener != 0) {
            onAutoViewPagerItemClickListener.mo9086a(i % m14966d(), list.get(i % m14966d()));
        }
    }
}
