package com.seven.movie.lvideo.mvp.p093ui.adapter;

import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.model.entity.UploadVideoInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/ui/adapter/SelectPicAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/lvideo/mvp/model/entity/UploadVideoInfo;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "uploadVideoInfo", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.SelectPicAdapter */
/* loaded from: classes14.dex */
public final class SelectPicAdapter extends HLWBaseAdapter<UploadVideoInfo, HLWBaseViewHolder> {
    public SelectPicAdapter() {
        super(C4717R.C4724layout.item_select_pic);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@NotNull HLWBaseViewHolder holder, @NotNull UploadVideoInfo uploadVideoInfo) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(uploadVideoInfo, "uploadVideoInfo");
        holder.setImageBitmap(C4717R.C4722id.iv_img, uploadVideoInfo.getBitmap());
        if (uploadVideoInfo.isSelect()) {
            holder.setBackgroundRes(C4717R.C4722id.tv_bg, C4717R.C4721drawable.tv_upload_select_bg);
        } else {
            holder.setBackgroundColor(C4717R.C4722id.tv_bg, ContextCompat.getColor(this.mContext, C4717R.C4720color.black_transparent_50));
        }
    }
}
