package com.seven.movie.commonres.adapter;

import android.view.View;
import android.view.ViewGroup.LayoutParams;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0002J\u001c\u0010\n\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0002J\u001c\u0010\f\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0002J\u001c\u0010\r\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\u000e"}, d2 = {"Lcom/seven/movie/commonres/adapter/PostFileItemAdapter;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Lcom/seven/movie/commonres/entity/PostFile;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "list", "", "(Ljava/util/List;)V", "bindAddView", "", "holder", "bindImgView", "data", "bindVideoView", "convert", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PostFileItemAdapter extends BaseMultiItemQuickAdapter<PostFile, HLWBaseViewHolder> {
    public PostFileItemAdapter(@NotNull List<PostFile> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        super(list);
        addItemType(0, R$layout.item_post_file_add);
        addItemType(1, R$layout.item_post_file_img);
        addItemType(2, R$layout.item_post_file_video);
    }

    protected void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable PostFile postFile) {
        Integer valueOf = postFile != null ? Integer.valueOf(postFile.getViewType()) : null;
        if (valueOf != null) {
            if (valueOf.intValue() == 0) {
                bindAddView(hLWBaseViewHolder);
                return;
            }
        }
        if (valueOf != null) {
            if (valueOf.intValue() == 1) {
                bindImgView(hLWBaseViewHolder, postFile);
                return;
            }
        }
        if (valueOf != null) {
            if (valueOf.intValue() == 2) {
                bindVideoView(hLWBaseViewHolder, postFile);
            }
        }
    }

    private final void bindAddView(HLWBaseViewHolder hLWBaseViewHolder) {
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(R$id.iv_post_file_add);
        }
    }

    private final void bindImgView(HLWBaseViewHolder hLWBaseViewHolder, PostFile postFile) {
        if (hLWBaseViewHolder != null) {
            String filePath;
            int i = R$id.iv_post_file_img;
            if (postFile != null) {
                filePath = postFile.getFilePath();
                if (filePath != null) {
                    hLWBaseViewHolder.setImageUrl(i, filePath);
                }
            }
            filePath = "";
            hLWBaseViewHolder.setImageUrl(i, filePath);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(new int[]{R$id.iv_post_file_del});
        }
    }

    private final void bindVideoView(HLWBaseViewHolder hLWBaseViewHolder, PostFile postFile) {
        CharSequence charSequence = null;
        if (getHeaderLayoutCount() != 0) {
            LayoutParams layoutParams;
            if (hLWBaseViewHolder != null) {
                View view = hLWBaseViewHolder.itemView;
                if (view != null) {
                    layoutParams = view.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = (int) DeviceUtils.dpToPixel(this.mContext, 108.0f);
                    }
                    if (layoutParams != null) {
                        layoutParams.width = (int) DeviceUtils.dpToPixel(this.mContext, 192.0f);
                    }
                }
            }
            layoutParams = null;
            if (layoutParams != null) {
                layoutParams.height = (int) DeviceUtils.dpToPixel(this.mContext, 108.0f);
            }
            if (layoutParams != null) {
                layoutParams.width = (int) DeviceUtils.dpToPixel(this.mContext, 192.0f);
            }
        }
        if (postFile != null) {
            String coverVideoPath = postFile.getCoverVideoPath();
            if (!(coverVideoPath == null || hLWBaseViewHolder == null)) {
                hLWBaseViewHolder.setImageLocalPath(R$id.iv_post_file_video_img, coverVideoPath);
            }
        }
        if (hLWBaseViewHolder != null) {
            int i = R$id.iv_post_file_video_duration;
            if (postFile != null) {
                charSequence = postFile.getVideoDuration();
            }
            hLWBaseViewHolder.setText(i, charSequence);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(R$id.iv_post_file_video_del);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(R$id.iv_post_file_video_img);
        }
    }
}
