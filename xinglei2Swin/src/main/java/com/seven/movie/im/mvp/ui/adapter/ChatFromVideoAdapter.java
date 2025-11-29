package com.seven.movie.im.mvp.ui.adapter;

import android.content.Context;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.flyco.roundview.RoundTextView;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.image.HImageInfo;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.im.R;
import com.seven.movie.im.mvp.model.entity.req.MsgInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J$\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\bH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/seven/movie/im/mvp/ui/adapter/ChatFromVideoAdapter;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "mHImageInfo", "Lcom/seven/movie/commonres/image/HImageInfo;", "convert", "", "holder", "data", "position", "", "imgConfig", "layout", "viewType", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatFromVideoAdapter extends BaseItemProvider<MsgInfo, HLWBaseViewHolder> {
    private HImageInfo mHImageInfo;

    public int viewType() {
        return 12;
    }

    public int layout() {
        return R.layout.item_chat_from_video;
    }

    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable MsgInfo msgInfo, int i) {
        RoundTextView roundTextView;
        HImageConfig hImageConfig;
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
                imgConfig();
                if (hLWBaseViewHolder != null) {
                    i = (ImageView) hLWBaseViewHolder.getView(R.id.rciv_chat_from_video);
                }
                if (i != 0) {
                    if (msgInfo == null && msgInfo.isExpiredMsg()) {
                        i.setImageResource(R.mipmap.plh_overdue_video);
                        if (hLWBaseViewHolder != null) {
                            hLWBaseViewHolder.setGone(R.id.iv_chat_from_play, false);
                        }
                        return;
                    } else if (hLWBaseViewHolder != null) {
                        hImageConfig = hLWBaseViewHolder.mHImageConfig;
                        if (hImageConfig != null) {
                            if (msgInfo != null) {
                                msgInfo = msgInfo.getImgPath();
                                if (msgInfo != null) {
                                    hImageConfig.loadFixedSize(i, msgInfo, this.mHImageInfo);
                                }
                            }
                            msgInfo = str;
                            hImageConfig.loadFixedSize(i, msgInfo, this.mHImageInfo);
                        }
                    }
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.rciv_chat_from_video});
                }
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
                imgConfig();
                if (hLWBaseViewHolder != null) {
                    i = (ImageView) hLWBaseViewHolder.getView(R.id.rciv_chat_from_video);
                }
                if (i != 0) {
                    if (msgInfo == null) {
                    }
                    if (hLWBaseViewHolder != null) {
                        hImageConfig = hLWBaseViewHolder.mHImageConfig;
                        if (hImageConfig != null) {
                            if (msgInfo != null) {
                                msgInfo = msgInfo.getImgPath();
                                if (msgInfo != null) {
                                    hImageConfig.loadFixedSize(i, msgInfo, this.mHImageInfo);
                                }
                            }
                            msgInfo = str;
                            hImageConfig.loadFixedSize(i, msgInfo, this.mHImageInfo);
                        }
                    }
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.addOnClickListener(new int[]{R.id.rciv_chat_from_video});
                }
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
        imgConfig();
        if (hLWBaseViewHolder != null) {
            i = (ImageView) hLWBaseViewHolder.getView(R.id.rciv_chat_from_video);
        }
        if (i != 0) {
            if (msgInfo == null) {
            }
            if (hLWBaseViewHolder != null) {
                hImageConfig = hLWBaseViewHolder.mHImageConfig;
                if (hImageConfig != null) {
                    if (msgInfo != null) {
                        msgInfo = msgInfo.getImgPath();
                        if (msgInfo != null) {
                            hImageConfig.loadFixedSize(i, msgInfo, this.mHImageInfo);
                        }
                    }
                    msgInfo = str;
                    hImageConfig.loadFixedSize(i, msgInfo, this.mHImageInfo);
                }
            }
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.rciv_chat_from_video});
        }
    }

    private final void imgConfig() {
        if (this.mHImageInfo == null) {
            Context context = this.mContext;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            this.mHImageInfo = new HImageInfo(context);
            HImageInfo hImageInfo = this.mHImageInfo;
            if (hImageInfo != null) {
                hImageInfo.setHorizontalHeight(82);
            }
            hImageInfo = this.mHImageInfo;
            if (hImageInfo != null) {
                hImageInfo.setHorizontalWidth(136);
            }
            hImageInfo = this.mHImageInfo;
            if (hImageInfo != null) {
                hImageInfo.setVerticalHeight(136);
            }
            hImageInfo = this.mHImageInfo;
            if (hImageInfo != null) {
                hImageInfo.setVerticalWidth(77);
            }
        }
    }
}
