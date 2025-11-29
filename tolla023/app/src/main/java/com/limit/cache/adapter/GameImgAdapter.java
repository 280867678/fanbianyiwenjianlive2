package com.limit.cache.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import com.basics.frame.bean.ImageModel;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.ObSubGame;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class GameImgAdapter extends BaseQuickAdapter<ObSubGame, BaseViewHolder> {

    /* renamed from: a */
    private final int f22894a;

    /* renamed from: b */
    private final ArrayList<ObSubGame> f22895b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameImgAdapter(int i, ArrayList<ObSubGame> arrayList) {
        super(R.layout.item_game_layout, arrayList);
        C7603l.m1980e(arrayList, "list");
        this.f22894a = i;
        this.f22895b = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ObSubGame obSubGame) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(obSubGame, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.imageView);
        if (!TextUtils.isEmpty(obSubGame.getImg())) {
            ComponentCallbacks2C3509c.m15083u(imageView.getContext()).mo8358w(new ImageModel(obSubGame.getImg())).mo8408c0(R.drawable.image_placeholder).mo8411b0(Integer.MIN_VALUE, Integer.MIN_VALUE).m14929B0(imageView);
        } else {
            imageView.setImageResource(R.drawable.image_placeholder);
        }
    }
}
