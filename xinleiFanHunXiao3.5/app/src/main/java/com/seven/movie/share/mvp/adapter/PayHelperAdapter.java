package com.seven.movie.share.mvp.adapter;

import com.github.piasy.biv.view.BigImageView;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.share.C5497R;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/share/mvp/adapter/PayHelperAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "url", "module_share_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class PayHelperAdapter extends HLWBaseAdapter<String, HLWBaseViewHolder> {
    public PayHelperAdapter() {
        super(C5497R.C5504layout.item_pic);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable String str) {
        BigImageView bigImageView = null;
        HImageConfig hImageConfig = hLWBaseViewHolder != null ? hLWBaseViewHolder.getmHImageConfig() : null;
        if (hLWBaseViewHolder != null) {
            bigImageView = (BigImageView) hLWBaseViewHolder.getView(C5497R.C5502id.img);
        }
        if (bigImageView != null && hImageConfig != null) {
            if (str == null) {
                str = "";
            }
            hImageConfig.loadLargeImg(bigImageView, str);
        }
    }
}
