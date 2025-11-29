package com.seven.movie.commonres.adapter;

import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0002J\u001c\u0010\n\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0002J\u001c\u0010\f\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0002J\u001c\u0010\r\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/commonres/adapter/PostFileItemAdapter;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Lcom/seven/movie/commonres/entity/PostFile;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "list", "", "(Ljava/util/List;)V", "bindAddView", "", "holder", "bindImgView", "data", "bindVideoView", "convert", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class PostFileItemAdapter extends BaseMultiItemQuickAdapter<PostFile, HLWBaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostFileItemAdapter(@NotNull List<PostFile> list) {
        super(list);
        Intrinsics.checkNotNullParameter(list, "list");
        addItemType(0, C4053R.C4060layout.item_post_file_add);
        addItemType(1, C4053R.C4060layout.item_post_file_img);
        addItemType(2, C4053R.C4060layout.item_post_file_video);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable PostFile postFile) {
        Integer valueOf = postFile != null ? Integer.valueOf(postFile.getViewType()) : null;
        if (valueOf != null && valueOf.intValue() == 0) {
            bindAddView(hLWBaseViewHolder);
        } else if (valueOf != null && valueOf.intValue() == 1) {
            bindImgView(hLWBaseViewHolder, postFile);
        } else if (valueOf != null && valueOf.intValue() == 2) {
            bindVideoView(hLWBaseViewHolder, postFile);
        }
    }

    private final void bindAddView(HLWBaseViewHolder hLWBaseViewHolder) {
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(C4053R.C4058id.iv_post_file_add);
        }
    }

    private final void bindImgView(HLWBaseViewHolder hLWBaseViewHolder, PostFile postFile) {
        String str;
        if (hLWBaseViewHolder != null) {
            int i = C4053R.C4058id.iv_post_file_img;
            if (postFile == null || (str = postFile.getFilePath()) == null) {
                str = "";
            }
            hLWBaseViewHolder.setImageUrl(i, str);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(C4053R.C4058id.iv_post_file_del);
        }
    }

    private final void bindVideoView(HLWBaseViewHolder hLWBaseViewHolder, PostFile postFile) {
        String coverVideoPath;
        View view;
        String str = null;
        if (getHeaderLayoutCount() != 0) {
            ViewGroup.LayoutParams layoutParams = (hLWBaseViewHolder == null || (view = hLWBaseViewHolder.itemView) == null) ? null : view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (int) DeviceUtils.dpToPixel(this.mContext, 108.0f);
            }
            if (layoutParams != null) {
                layoutParams.width = (int) DeviceUtils.dpToPixel(this.mContext, 192.0f);
            }
        }
        if (!(postFile == null || (coverVideoPath = postFile.getCoverVideoPath()) == null || hLWBaseViewHolder == null)) {
            hLWBaseViewHolder.setImageLocalPath(C4053R.C4058id.iv_post_file_video_img, coverVideoPath);
        }
        if (hLWBaseViewHolder != null) {
            int i = C4053R.C4058id.iv_post_file_video_duration;
            if (postFile != null) {
                str = postFile.getVideoDuration();
            }
            hLWBaseViewHolder.setText(i, str);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(C4053R.C4058id.iv_post_file_video_del);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(C4053R.C4058id.iv_post_file_video_img);
        }
    }
}
