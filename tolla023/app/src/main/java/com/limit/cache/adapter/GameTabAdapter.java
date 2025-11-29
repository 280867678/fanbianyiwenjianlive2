package com.limit.cache.adapter;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.basics.frame.bean.ImageModel;
import com.bumptech.glide.C3563k;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.ObGameData;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p063c.p082b.p083a.p084a.p086b.C1441b;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class GameTabAdapter extends BaseQuickAdapter<ObGameData, BaseViewHolder> {

    /* renamed from: a */
    private int f22896a;

    public GameTabAdapter(int i, List<ObGameData> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ObGameData obGameData) {
        C3563k<Bitmap> mo8432G0;
        int img_res;
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(obGameData, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.imageView);
        if (this.f22896a == baseViewHolder.getLayoutPosition()) {
            mo8432G0 = ComponentCallbacks2C3509c.m15083u(this.mContext).mo8364h().mo8432G0(new ImageModel(obGameData.getImg_logo_pick()));
            img_res = obGameData.getImg_res_pick();
        } else {
            mo8432G0 = ComponentCallbacks2C3509c.m15083u(this.mContext).mo8364h().mo8432G0(new ImageModel(obGameData.getImg_logo()));
            img_res = obGameData.getImg_res();
        }
        mo8432G0.mo8408c0(img_res).m14929B0(imageView);
        baseViewHolder.itemView.getLayoutParams().width = (C1441b.m21756a(this.mContext) / getItemCount()) - 5;
    }

    /* renamed from: b */
    public final void m8720b(int i) {
        this.f22896a = i;
    }
}
