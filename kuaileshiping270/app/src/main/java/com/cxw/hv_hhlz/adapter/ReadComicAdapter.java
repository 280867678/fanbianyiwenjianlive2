package com.cxw.hv_hhlz.adapter;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_hhlz.R$id;
import com.cxw.hv_hhlz.R$layout;
import com.cxw.hv_hhlz.bean.ComicContentEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOOo0000;

/* loaded from: classes4.dex */
public final class ReadComicAdapter extends BaseQuickAdapter<ComicContentEntity.Image, BaseViewHolder> implements oOOo0000 {
    public boolean OooOoOO;

    /* loaded from: classes4.dex */
    public static final class OooO00o implements RequestListener<Drawable> {
        public final /* synthetic */ ComicContentEntity.Image OooO0Oo;

        public OooO00o(ComicContentEntity.Image image) {
            this.OooO0Oo = image;
        }

        /* renamed from: OooO00o */
        public boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
            this.OooO0Oo.setLoad(true);
            return false;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public boolean onLoadFailed(GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
            return false;
        }
    }

    public ReadComicAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ReadComicAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.hhlz_item_read_comic_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, ComicContentEntity.Image image) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(image, "item");
        if (!this.OooOoOO || image.isLoad()) {
            Glide.with(OooOOo()).resumeRequests();
        } else {
            Glide.with(OooOOo()).pauseRequests();
        }
        RequestManager with = Glide.with(OooOOo());
        with.load("HhLz" + image.getImg()).listener(new OooO00o(image)).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public final void Ooooooo(boolean z) {
        this.OooOoOO = z;
    }

    public ReadComicAdapter(int i) {
        super(i, null, 2, null);
    }
}
