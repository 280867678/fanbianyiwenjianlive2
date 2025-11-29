package com.one.cucumber.adapter;

import android.widget.ImageView;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.p280d.C8930b;
import java.util.List;

/* loaded from: classes4.dex */
public class FeedBackImgAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    public FeedBackImgAdapter(int i, List list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        if (str.equals("add")) {
            baseViewHolder.setImageResource(C8607R.C8610id.iv_img, C8607R.C8609drawable.publish_add_img);
        } else {
            C8930b.m41332c((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), str, (RequestOptions) null);
        }
    }
}
