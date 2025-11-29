package com.cxw.hv_mhsp.adapter;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.cxw.hv_mhsp.bean.HomeVodEntity;
import com.google.android.exoplayer2.util.C1450h1;
import com.youth.banner.adapter.BannerAdapter;
import java.util.List;

/* loaded from: classes7.dex */
public class BannerPicAdapter extends BannerAdapter<HomeVodEntity.C1016Ad, OooO00o> {

    /* loaded from: classes7.dex */
    public static class OooO00o extends RecyclerView.ViewHolder {
        public ImageView OooO00o;

        public OooO00o(@NonNull ImageView imageView) {
            super(imageView);
            this.OooO00o = imageView;
        }
    }

    public BannerPicAdapter(List<HomeVodEntity.C1016Ad> list) {
        super(list);
    }

    /* renamed from: OooO0OO */
    public void onBindView(OooO00o oooO00o, HomeVodEntity.C1016Ad ad, int i, int i2) {
        RequestManager with = Glide.with(oooO00o.itemView);
        with.load("MhSp" + C1450h1.OooO0O0.OooO0OO("MhSpImageUrl", "") + ad.getAds_pic()).apply((BaseRequestOptions<?>) RequestOptions.bitmapTransform(new RoundedCorners(30))).into(oooO00o.OooO00o);
    }

    /* renamed from: OooO0Oo */
    public OooO00o onCreateHolder(ViewGroup viewGroup, int i) {
        ImageView imageView = new ImageView(viewGroup.getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return new OooO00o(imageView);
    }
}
