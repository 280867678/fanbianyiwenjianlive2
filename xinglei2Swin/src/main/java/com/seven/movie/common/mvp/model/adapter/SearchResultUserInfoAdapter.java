package com.seven.movie.common.mvp.model.adapter;

import android.widget.ImageView;
import com.seven.movie.common.R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.user.bean.SearchResultUserInfop;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/seven/movie/common/mvp/model/adapter/SearchResultUserInfoAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/user/bean/SearchResultUserInfop;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "Common_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Deprecated(message = "已经合并 MultiSearchResultAdapter")
public final class SearchResultUserInfoAdapter extends HLWBaseAdapter<SearchResultUserInfop, HLWBaseViewHolder> {
    public SearchResultUserInfoAdapter() {
        super(R.layout.item_user_fans);
    }

    protected void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable SearchResultUserInfop searchResultUserInfop) {
        Object obj;
        int i;
        Boolean bool = null;
        HImageConfig hImageConfig = hLWBaseViewHolder != null ? hLWBaseViewHolder.getmHImageConfig() : null;
        CharSequence avatarUrl = searchResultUserInfop != null ? searchResultUserInfop.getAvatarUrl() : null;
        if (avatarUrl != null) {
            if (avatarUrl.length() != 0) {
                obj = null;
                if (obj == null) {
                    if (hLWBaseViewHolder != null) {
                        hLWBaseViewHolder.setImageResource(R.id.iv_avatar, R.mipmap.my_profile_nor);
                    }
                } else if (hImageConfig != null) {
                    ImageView imageView = hLWBaseViewHolder == null ? (ImageView) hLWBaseViewHolder.getView(R.id.iv_avatar) : null;
                    Intrinsics.checkNotNull(imageView);
                    String avatarUrl2 = searchResultUserInfop == null ? searchResultUserInfop.getAvatarUrl() : null;
                    Intrinsics.checkNotNull(avatarUrl2);
                    hImageConfig.loadImg(imageView, avatarUrl2, true);
                }
                if (hLWBaseViewHolder != null) {
                    i = R.id.iv_sign;
                    Boolean valueOf = searchResultUserInfop == null ? Boolean.valueOf(searchResultUserInfop.getCreateFlag()) : null;
                    Intrinsics.checkNotNull(valueOf);
                    hLWBaseViewHolder.setGone(i, valueOf.booleanValue());
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setText(R.id.tv_name, searchResultUserInfop == null ? searchResultUserInfop.getNickName() : null);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setText(R.id.tv_new_time, searchResultUserInfop == null ? searchResultUserInfop.getFansAndWorksInfo() : null);
                }
                if (hLWBaseViewHolder != null) {
                    i = R.id.fl_attention;
                    if (searchResultUserInfop != null) {
                        bool = Boolean.valueOf(searchResultUserInfop.isShowAttention());
                    }
                    Intrinsics.checkNotNull(bool);
                    hLWBaseViewHolder.setGone(i, bool.booleanValue());
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.fl_attention, R.id.ll_user});
                }
            }
        }
        obj = 1;
        if (obj == null) {
            if (hImageConfig != null) {
                if (hLWBaseViewHolder == null) {
                }
                Intrinsics.checkNotNull(imageView);
                if (searchResultUserInfop == null) {
                }
                Intrinsics.checkNotNull(avatarUrl2);
                hImageConfig.loadImg(imageView, avatarUrl2, true);
            }
        } else if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setImageResource(R.id.iv_avatar, R.mipmap.my_profile_nor);
        }
        if (hLWBaseViewHolder != null) {
            i = R.id.iv_sign;
            if (searchResultUserInfop == null) {
            }
            Intrinsics.checkNotNull(valueOf);
            hLWBaseViewHolder.setGone(i, valueOf.booleanValue());
        }
        if (hLWBaseViewHolder != null) {
            if (searchResultUserInfop == null) {
            }
            hLWBaseViewHolder.setText(R.id.tv_name, searchResultUserInfop == null ? searchResultUserInfop.getNickName() : null);
        }
        if (hLWBaseViewHolder != null) {
            if (searchResultUserInfop == null) {
            }
            hLWBaseViewHolder.setText(R.id.tv_new_time, searchResultUserInfop == null ? searchResultUserInfop.getFansAndWorksInfo() : null);
        }
        if (hLWBaseViewHolder != null) {
            i = R.id.fl_attention;
            if (searchResultUserInfop != null) {
                bool = Boolean.valueOf(searchResultUserInfop.isShowAttention());
            }
            Intrinsics.checkNotNull(bool);
            hLWBaseViewHolder.setGone(i, bool.booleanValue());
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.fl_attention, R.id.ll_user});
        }
    }
}
