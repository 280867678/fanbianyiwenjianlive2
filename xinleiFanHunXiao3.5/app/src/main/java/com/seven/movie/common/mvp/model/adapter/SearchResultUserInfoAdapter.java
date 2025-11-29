package com.seven.movie.common.mvp.model.adapter;

import android.widget.ImageView;
import com.seven.movie.common.C3954R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.user.bean.SearchResultUserInfop;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Deprecated(message = "已经合并 MultiSearchResultAdapter")
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/common/mvp/model/adapter/SearchResultUserInfoAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/user/bean/SearchResultUserInfop;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "Common_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes.dex */
public final class SearchResultUserInfoAdapter extends HLWBaseAdapter<SearchResultUserInfop, HLWBaseViewHolder> {
    public SearchResultUserInfoAdapter() {
        super(C3954R.C3961layout.item_user_fans);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable SearchResultUserInfop searchResultUserInfop) {
        String str;
        ImageView imageView;
        Boolean bool = null;
        HImageConfig hImageConfig = hLWBaseViewHolder != null ? hLWBaseViewHolder.getmHImageConfig() : null;
        if (searchResultUserInfop != null) {
            str = searchResultUserInfop.getAvatarUrl();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setImageResource(C3954R.C3959id.iv_avatar, C3954R.mipmap.my_profile_nor);
            }
        } else if (hImageConfig != null) {
            if (hLWBaseViewHolder != null) {
                imageView = (ImageView) hLWBaseViewHolder.getView(C3954R.C3959id.iv_avatar);
            } else {
                imageView = null;
            }
            Intrinsics.checkNotNull(imageView);
            String avatarUrl = searchResultUserInfop != null ? searchResultUserInfop.getAvatarUrl() : null;
            Intrinsics.checkNotNull(avatarUrl);
            hImageConfig.loadImg(imageView, avatarUrl, true);
        }
        if (hLWBaseViewHolder != null) {
            int i = C3954R.C3959id.iv_sign;
            Boolean valueOf = searchResultUserInfop != null ? Boolean.valueOf(searchResultUserInfop.getCreateFlag()) : null;
            Intrinsics.checkNotNull(valueOf);
            hLWBaseViewHolder.setGone(i, valueOf.booleanValue());
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C3954R.C3959id.tv_name, searchResultUserInfop != null ? searchResultUserInfop.getNickName() : null);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C3954R.C3959id.tv_new_time, searchResultUserInfop != null ? searchResultUserInfop.getFansAndWorksInfo() : null);
        }
        if (hLWBaseViewHolder != null) {
            int i2 = C3954R.C3959id.fl_attention;
            if (searchResultUserInfop != null) {
                bool = Boolean.valueOf(searchResultUserInfop.isShowAttention());
            }
            Intrinsics.checkNotNull(bool);
            hLWBaseViewHolder.setGone(i2, bool.booleanValue());
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(C3954R.C3959id.fl_attention, C3954R.C3959id.ll_user);
        }
    }
}
