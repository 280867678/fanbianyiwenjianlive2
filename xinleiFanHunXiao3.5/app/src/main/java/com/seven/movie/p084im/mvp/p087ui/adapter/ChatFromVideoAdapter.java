package com.seven.movie.p084im.mvp.p087ui.adapter;

import android.content.Context;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.flyco.roundview.RoundTextView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.image.HImageInfo;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.p084im.C4615R;
import com.seven.movie.p084im.mvp.model.entity.req.MsgInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J$\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\bH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/im/mvp/ui/adapter/ChatFromVideoAdapter;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "mHImageInfo", "Lcom/seven/movie/commonres/image/HImageInfo;", "convert", "", "holder", "data", "position", "", "imgConfig", TtmlNode.TAG_LAYOUT, "viewType", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.ui.adapter.ChatFromVideoAdapter */
/* loaded from: classes13.dex */
public final class ChatFromVideoAdapter extends BaseItemProvider<MsgInfo, HLWBaseViewHolder> {
    private HImageInfo mHImageInfo;

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 12;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4615R.C4622layout.item_chat_from_video;
    }

    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable MsgInfo msgInfo, int i) {
        HImageConfig hImageConfig;
        String str;
        RoundTextView roundTextView;
        String str2;
        RoundTextView roundTextView2;
        RoundTextView roundTextView3;
        String str3;
        ImageView imageView = null;
        Integer valueOf = msgInfo != null ? Integer.valueOf(msgInfo.getChatType()) : null;
        if (valueOf != null && valueOf.intValue() == 100) {
            if (hLWBaseViewHolder != null) {
                int i2 = C4615R.C4620id.civ_chat_from_avatar;
                if (msgInfo == null || (str3 = msgInfo.avatarUrl()) == null) {
                    str3 = "";
                }
                hLWBaseViewHolder.setImageUrl(i2, str3, C4615R.mipmap.my_profile_nor, true);
            }
            if (!(hLWBaseViewHolder == null || (roundTextView3 = (RoundTextView) hLWBaseViewHolder.getView(C4615R.C4620id.rtv_chat_from_avatar_sign)) == null)) {
                roundTextView3.setVisibility(8);
            }
        } else if (valueOf != null && valueOf.intValue() == 101) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setImageUrl(C4615R.C4620id.civ_chat_from_avatar, C4615R.mipmap.fb_chat_profile);
            }
            if (!(hLWBaseViewHolder == null || (roundTextView2 = (RoundTextView) hLWBaseViewHolder.getView(C4615R.C4620id.rtv_chat_from_avatar_sign)) == null)) {
                roundTextView2.setVisibility(0);
            }
        } else {
            if (hLWBaseViewHolder != null) {
                int i3 = C4615R.C4620id.civ_chat_from_avatar;
                if (msgInfo == null || (str2 = msgInfo.avatarUrl()) == null) {
                    str2 = "";
                }
                hLWBaseViewHolder.setImageUrl(i3, str2, C4615R.mipmap.my_profile_nor, true);
            }
            if (!(hLWBaseViewHolder == null || (roundTextView = (RoundTextView) hLWBaseViewHolder.getView(C4615R.C4620id.rtv_chat_from_avatar_sign)) == null)) {
                roundTextView.setVisibility(8);
            }
        }
        imgConfig();
        if (hLWBaseViewHolder != null) {
            imageView = (ImageView) hLWBaseViewHolder.getView(C4615R.C4620id.rciv_chat_from_video);
        }
        if (imageView != null) {
            if (msgInfo != null && msgInfo.isExpiredMsg()) {
                imageView.setImageResource(C4615R.mipmap.plh_overdue_video);
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setGone(C4615R.C4620id.iv_chat_from_play, false);
                    return;
                }
                return;
            } else if (!(hLWBaseViewHolder == null || (hImageConfig = hLWBaseViewHolder.mHImageConfig) == null)) {
                if (msgInfo == null || (str = msgInfo.getImgPath()) == null) {
                    str = "";
                }
                hImageConfig.loadFixedSize(imageView, str, this.mHImageInfo);
            }
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(C4615R.C4620id.rciv_chat_from_video);
        }
    }

    private final void imgConfig() {
        if (this.mHImageInfo == null) {
            Context mContext = this.mContext;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            this.mHImageInfo = new HImageInfo(mContext);
            HImageInfo hImageInfo = this.mHImageInfo;
            if (hImageInfo != null) {
                hImageInfo.setHorizontalHeight(82);
            }
            HImageInfo hImageInfo2 = this.mHImageInfo;
            if (hImageInfo2 != null) {
                hImageInfo2.setHorizontalWidth(136);
            }
            HImageInfo hImageInfo3 = this.mHImageInfo;
            if (hImageInfo3 != null) {
                hImageInfo3.setVerticalHeight(136);
            }
            HImageInfo hImageInfo4 = this.mHImageInfo;
            if (hImageInfo4 != null) {
                hImageInfo4.setVerticalWidth(77);
            }
        }
    }
}
