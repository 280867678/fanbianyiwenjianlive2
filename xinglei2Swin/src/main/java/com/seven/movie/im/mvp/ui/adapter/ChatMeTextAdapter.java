package com.seven.movie.im.mvp.ui.adapter;

import android.animation.ObjectAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.flyco.roundview.RoundTextView;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.data.TextLink;
import com.seven.movie.im.R;
import com.seven.movie.im.mvp.model.entity.req.MsgInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J$\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\fH\u0002J\u0012\u0010\u0013\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0010H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/seven/movie/im/mvp/ui/adapter/ChatMeTextAdapter;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "objectAnimator", "Landroid/animation/ObjectAnimator;", "getObjectAnimator", "()Landroid/animation/ObjectAnimator;", "setObjectAnimator", "(Landroid/animation/ObjectAnimator;)V", "convert", "", "holder", "data", "position", "", "layout", "releaseLoading", "startLoading", "ivLoading", "Landroid/widget/ImageView;", "viewType", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatMeTextAdapter extends BaseItemProvider<MsgInfo, HLWBaseViewHolder> {
    @Nullable
    private ObjectAnimator objectAnimator;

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

    public int layout() {
        return R.layout.item_chat_me_text;
    }

    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable MsgInfo msgInfo, int i) {
        int msgSendStatus;
        if (hLWBaseViewHolder != null) {
            String avatarUrl;
            int i2 = R.id.civ_chat_me_avatar;
            if (msgInfo != null) {
                avatarUrl = msgInfo.avatarUrl();
                if (avatarUrl != null) {
                    hLWBaseViewHolder.setImageUrl(i2, avatarUrl, R.mipmap.my_profile_nor, true);
                }
            }
            avatarUrl = "";
            hLWBaseViewHolder.setImageUrl(i2, avatarUrl, R.mipmap.my_profile_nor, true);
        }
        CharSequence charSequence = null;
        ImageView imageView = hLWBaseViewHolder != null ? (ImageView) hLWBaseViewHolder.getView(R.id.iv_chat_me_msg_status) : null;
        if (msgInfo != null) {
            msgSendStatus = msgInfo.getMsgSendStatus();
        } else {
            msgSendStatus = 0;
        }
        if (msgSendStatus == 0) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(R.id.iv_chat_me_msg_status, false);
            }
            releaseLoading();
        } else if (msgSendStatus == 1) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(R.id.iv_chat_me_msg_status, true);
            }
            startLoading(imageView);
        } else if (msgSendStatus == 2) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(R.id.iv_chat_me_msg_status, false);
            }
            releaseLoading();
        } else if (msgSendStatus == 3) {
            releaseLoading();
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(R.id.iv_chat_me_msg_status, true);
            }
            if (imageView != null) {
                imageView.setImageResource(R.mipmap.chat_resend);
            }
        } else if (msgSendStatus == 4) {
            releaseLoading();
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(R.id.iv_chat_me_msg_status, true);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(R.id.iv_chat_me_msg_status, true);
            }
            if (hLWBaseViewHolder != null) {
                imageView = (ImageView) hLWBaseViewHolder.getView(R.id.iv_chat_me_msg_status);
                if (imageView != null) {
                    imageView.setImageResource(R.mipmap.chat_failure);
                }
            }
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.iv_chat_me_msg_status});
        }
        hLWBaseViewHolder = hLWBaseViewHolder != null ? (RoundTextView) hLWBaseViewHolder.getView(R.id.rtv_chat_me_content) : null;
        if (hLWBaseViewHolder != null) {
            if (msgInfo != null) {
                charSequence = msgInfo.getContent();
            }
            hLWBaseViewHolder.setText(charSequence);
        }
        new TextLink().textClick(this.mContext, hLWBaseViewHolder);
    }

    private final void startLoading(ImageView imageView) {
        if (imageView != null) {
            imageView.setImageResource(R.mipmap.common_loading_center);
        }
        this.objectAnimator = ObjectAnimator.ofFloat(imageView, "rotation", new float[]{0.0f, 360.0f}).setDuration(1000);
        imageView = this.objectAnimator;
        if (imageView != null) {
            imageView.setInterpolator(new LinearInterpolator());
        }
        imageView = this.objectAnimator;
        if (imageView != null) {
            imageView.setRepeatCount(-1);
        }
        imageView = this.objectAnimator;
        if (imageView != null) {
            imageView.setRepeatMode(1);
        }
        imageView = this.objectAnimator;
        if (imageView != null) {
            imageView.start();
        }
    }

    private final void releaseLoading() {
        ObjectAnimator objectAnimator = this.objectAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }
}
