package com.one.cucumber.adapter.square.child;

import android.support.annotation.AbstractC0208af;
import android.widget.ImageView;
import com.one.cucumber.C8607R;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.recycler.QuickListRecyclerAdapter;
import com.one.cucumber.recycler.RecyclerViewHolder;

/* loaded from: classes4.dex */
public class ImageChildAdapter extends QuickListRecyclerAdapter<String> {
    public ImageChildAdapter() {
        super(C8607R.C8611layout.item_square_graphic_child_image);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo38040a(@AbstractC0208af RecyclerViewHolder recyclerViewHolder, int i, String str) {
        C8930b.m41333c((ImageView) recyclerViewHolder.m40604d(C8607R.C8610id.iv_image), str);
    }
}
