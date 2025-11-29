package com.seven.movie.p084im.mvp.p087ui.adapter;

import android.animation.ObjectAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.flyco.roundview.RoundTextView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.data.TextLink;
import com.seven.movie.p084im.C4615R;
import com.seven.movie.p084im.mvp.model.entity.req.MsgInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J$\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\fH\u0002J\u0012\u0010\u0013\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0010H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0017"}, m104d2 = {"Lcom/seven/movie/im/mvp/ui/adapter/ChatMeTextAdapter;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "objectAnimator", "Landroid/animation/ObjectAnimator;", "getObjectAnimator", "()Landroid/animation/ObjectAnimator;", "setObjectAnimator", "(Landroid/animation/ObjectAnimator;)V", "convert", "", "holder", "data", "position", "", TtmlNode.TAG_LAYOUT, "releaseLoading", "startLoading", "ivLoading", "Landroid/widget/ImageView;", "viewType", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.ui.adapter.ChatMeTextAdapter */
/* loaded from: classes13.dex */
public final class ChatMeTextAdapter extends BaseItemProvider<MsgInfo, HLWBaseViewHolder> {
    @Nullable
    private ObjectAnimator objectAnimator;

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 20;
    }

    @Nullable
    public final ObjectAnimator getObjectAnimator() {
        return this.objectAnimator;
    }

    public final void setObjectAnimator(@Nullable ObjectAnimator objectAnimator) {
        this.objectAnimator = objectAnimator;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4615R.C4622layout.item_chat_me_text;
    }

    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable MsgInfo msgInfo, int i) {
        ImageView imageView;
        String str;
        if (hLWBaseViewHolder != null) {
            int i2 = C4615R.C4620id.civ_chat_me_avatar;
            if (msgInfo == null || (str = msgInfo.avatarUrl()) == null) {
                str = "";
            }
            hLWBaseViewHolder.setImageUrl(i2, str, C4615R.mipmap.my_profile_nor, true);
        }
        String str2 = null;
        ImageView imageView2 = hLWBaseViewHolder != null ? (ImageView) hLWBaseViewHolder.getView(C4615R.C4620id.iv_chat_me_msg_status) : null;
        int msgSendStatus = msgInfo != null ? msgInfo.getMsgSendStatus() : 0;
        if (msgSendStatus == 0) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(C4615R.C4620id.iv_chat_me_msg_status, false);
            }
            releaseLoading();
        } else if (msgSendStatus == 1) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(C4615R.C4620id.iv_chat_me_msg_status, true);
            }
            startLoading(imageView2);
        } else if (msgSendStatus == 2) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(C4615R.C4620id.iv_chat_me_msg_status, false);
            }
            releaseLoading();
        } else if (msgSendStatus == 3) {
            releaseLoading();
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(C4615R.C4620id.iv_chat_me_msg_status, true);
            }
            if (imageView2 != null) {
                imageView2.setImageResource(C4615R.mipmap.chat_resend);
            }
        } else if (msgSendStatus == 4) {
            releaseLoading();
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(C4615R.C4620id.iv_chat_me_msg_status, true);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(C4615R.C4620id.iv_chat_me_msg_status, true);
            }
            if (!(hLWBaseViewHolder == null || (imageView = (ImageView) hLWBaseViewHolder.getView(C4615R.C4620id.iv_chat_me_msg_status)) == null)) {
                imageView.setImageResource(C4615R.mipmap.chat_failure);
            }
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(C4615R.C4620id.iv_chat_me_msg_status);
        }
        RoundTextView roundTextView = hLWBaseViewHolder != null ? (RoundTextView) hLWBaseViewHolder.getView(C4615R.C4620id.rtv_chat_me_content) : null;
        if (roundTextView != null) {
            if (msgInfo != null) {
                str2 = msgInfo.getContent();
            }
            roundTextView.setText(str2);
        }
        new TextLink().textClick(this.mContext, roundTextView);
    }

    private final void startLoading(ImageView imageView) {
        if (imageView != null) {
            imageView.setImageResource(C4615R.mipmap.common_loading_center);
        }
        this.objectAnimator = ObjectAnimator.ofFloat(imageView, "rotation", 0.0f, 360.0f).setDuration(1000L);
        ObjectAnimator objectAnimator = this.objectAnimator;
        if (objectAnimator != null) {
            objectAnimator.setInterpolator(new LinearInterpolator());
        }
        ObjectAnimator objectAnimator2 = this.objectAnimator;
        if (objectAnimator2 != null) {
            objectAnimator2.setRepeatCount(-1);
        }
        ObjectAnimator objectAnimator3 = this.objectAnimator;
        if (objectAnimator3 != null) {
            objectAnimator3.setRepeatMode(1);
        }
        ObjectAnimator objectAnimator4 = this.objectAnimator;
        if (objectAnimator4 != null) {
            objectAnimator4.start();
        }
    }

    private final void releaseLoading() {
        ObjectAnimator objectAnimator = this.objectAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }
}
