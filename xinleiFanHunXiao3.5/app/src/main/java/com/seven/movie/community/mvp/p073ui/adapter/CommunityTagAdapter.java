package com.seven.movie.community.mvp.p073ui.adapter;

import android.widget.ImageView;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.model.entity.rep.CmtActivityArea;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/CommunityTagAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/community/mvp/model/entity/rep/CmtActivityArea;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "model", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.adapter.CommunityTagAdapter */
/* loaded from: classes11.dex */
public final class CommunityTagAdapter extends HLWBaseAdapter<CmtActivityArea, HLWBaseViewHolder> {
    public CommunityTagAdapter() {
        super(C4334R.C4341layout.item_community_tag);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @NotNull CmtActivityArea model) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(model, "model");
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C4334R.C4339id.tv_tag_name, model.getTitle());
        }
        if (!(hLWBaseViewHolder == null || (imageView = (ImageView) hLWBaseViewHolder.getView(C4334R.C4339id.iv_image_tag)) == null)) {
            new HImageConfig(imageView.getContext()).loadImg(imageView, model.getImgUrl(), C4334R.C4338drawable.bg_avtar, true);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(C4334R.C4339id.iv_image_tag);
        }
    }
}
