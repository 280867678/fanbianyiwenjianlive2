package com.seven.movie.im.mvp.ui.adapter;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.flyco.roundview.RoundTextView;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.data.TextLink;
import com.seven.movie.im.R;
import com.seven.movie.im.mvp.model.entity.req.MsgInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"Lcom/seven/movie/im/mvp/ui/adapter/ChatFromTextAdapter;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "position", "", "layout", "viewType", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatFromTextAdapter extends BaseItemProvider<MsgInfo, HLWBaseViewHolder> {
    public int viewType() {
        return 10;
    }

    public int layout() {
        return R.layout.item_chat_from_text;
    }

    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable MsgInfo msgInfo, int i) {
        RoundTextView roundTextView;
        i = 0;
        Integer valueOf = msgInfo != null ? Integer.valueOf(msgInfo.getChatType()) : null;
        String str = "";
        int i2;
        String avatarUrl;
        if (valueOf != null) {
            if (valueOf.intValue() == 100) {
                if (hLWBaseViewHolder != null) {
                    i2 = R.id.civ_chat_from_avatar;
                    if (msgInfo != null) {
                        avatarUrl = msgInfo.avatarUrl();
                        if (avatarUrl != null) {
                            hLWBaseViewHolder.setImageUrl(i2, avatarUrl, R.mipmap.my_profile_nor, true);
                        }
                    }
                    avatarUrl = str;
                    hLWBaseViewHolder.setImageUrl(i2, avatarUrl, R.mipmap.my_profile_nor, true);
                }
                if (hLWBaseViewHolder != null) {
                    roundTextView = (RoundTextView) hLWBaseViewHolder.getView(R.id.rtv_chat_from_avatar_sign);
                    if (roundTextView != null) {
                        roundTextView.setVisibility(8);
                    }
                }
                hLWBaseViewHolder = hLWBaseViewHolder != null ? (RoundTextView) hLWBaseViewHolder.getView(R.id.rtv_chat_from_content) : null;
                if (hLWBaseViewHolder != null) {
                    if (msgInfo != null) {
                        i = msgInfo.getContent();
                    }
                    hLWBaseViewHolder.setText(i);
                }
                new TextLink().textClick(this.mContext, hLWBaseViewHolder);
            }
        }
        if (valueOf != null) {
            if (valueOf.intValue() == 101) {
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setImageUrl(R.id.civ_chat_from_avatar, R.mipmap.fb_chat_profile);
                }
                if (hLWBaseViewHolder != null) {
                    roundTextView = (RoundTextView) hLWBaseViewHolder.getView(R.id.rtv_chat_from_avatar_sign);
                    if (roundTextView != null) {
                        roundTextView.setVisibility(0);
                    }
                }
                if (hLWBaseViewHolder != null) {
                }
                if (hLWBaseViewHolder != null) {
                    if (msgInfo != null) {
                        i = msgInfo.getContent();
                    }
                    hLWBaseViewHolder.setText(i);
                }
                new TextLink().textClick(this.mContext, hLWBaseViewHolder);
            }
        }
        if (hLWBaseViewHolder != null) {
            i2 = R.id.civ_chat_from_avatar;
            if (msgInfo != null) {
                avatarUrl = msgInfo.avatarUrl();
                if (avatarUrl != null) {
                    hLWBaseViewHolder.setImageUrl(i2, avatarUrl, R.mipmap.my_profile_nor, true);
                }
            }
            avatarUrl = str;
            hLWBaseViewHolder.setImageUrl(i2, avatarUrl, R.mipmap.my_profile_nor, true);
        }
        if (hLWBaseViewHolder != null) {
            roundTextView = (RoundTextView) hLWBaseViewHolder.getView(R.id.rtv_chat_from_avatar_sign);
            if (roundTextView != null) {
                roundTextView.setVisibility(8);
            }
        }
        if (hLWBaseViewHolder != null) {
        }
        if (hLWBaseViewHolder != null) {
            if (msgInfo != null) {
                i = msgInfo.getContent();
            }
            hLWBaseViewHolder.setText(i);
        }
        new TextLink().textClick(this.mContext, hLWBaseViewHolder);
    }
}
