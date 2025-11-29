package com.seven.movie.user.mvp.adapter;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonres.widget.avatar.AvatarView;
import com.seven.movie.commonservice.user.bean.MessageNewp;
import com.seven.movie.user.C5753R;
import com.slzhibo.library.utils.ConstantUtils;

/* loaded from: classes6.dex */
public class FansAdapter extends HLWBaseAdapter<MessageNewp.InteractiveMessagesBean, HLWBaseViewHolder> {
    int type;

    public FansAdapter(int i) {
        super(C5753R.C5760layout.item_fans);
        this.type = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MessageNewp.InteractiveMessagesBean interactiveMessagesBean) {
        HImageConfig hImageConfig = new HImageConfig(this.mContext);
        AvatarView avatarView = (AvatarView) hLWBaseViewHolder.getView(C5753R.C5758id.cv_avatar);
        if (interactiveMessagesBean.getSendUserId() == 0) {
            avatarView.setOfficialAvatarUrl(C5753R.mipmap.my_meg_req_official);
        } else {
            avatarView.setAvatarUrl(StringUtils.emptyString(interactiveMessagesBean.getSendAvatarUrl()));
        }
        avatarView.setUserType(interactiveMessagesBean.getUserType());
        hLWBaseViewHolder.setText(C5753R.C5758id.tv_name, StringUtils.emptyString(interactiveMessagesBean.getSendUserName()));
        hLWBaseViewHolder.setText(C5753R.C5758id.tv_sub_title, StringUtils.emptyString(interactiveMessagesBean.getTitle()));
        setStatus(hLWBaseViewHolder, interactiveMessagesBean, hImageConfig);
    }

    public void setStatus(HLWBaseViewHolder hLWBaseViewHolder, MessageNewp.InteractiveMessagesBean interactiveMessagesBean, HImageConfig hImageConfig) {
        switch (this.type) {
            case 4:
                setLike(hLWBaseViewHolder, interactiveMessagesBean, hImageConfig);
                return;
            case 5:
                setComment(hLWBaseViewHolder, interactiveMessagesBean, hImageConfig);
                return;
            case 6:
                setFans(hLWBaseViewHolder, interactiveMessagesBean);
                return;
            case 7:
                setReward(hLWBaseViewHolder, interactiveMessagesBean, hImageConfig);
                return;
            case 8:
                setAmovie(hLWBaseViewHolder, interactiveMessagesBean, hImageConfig);
                return;
            default:
                return;
        }
    }

    public void setFans(HLWBaseViewHolder hLWBaseViewHolder, MessageNewp.InteractiveMessagesBean interactiveMessagesBean) {
        hLWBaseViewHolder.setGone(C5753R.C5758id.iv_pic, false);
        hLWBaseViewHolder.setGone(C5753R.C5758id.rl_attention, interactiveMessagesBean.isShowFans());
        hLWBaseViewHolder.setText(C5753R.C5758id.tv_new_time, getTime(interactiveMessagesBean.getSendTime()));
        if (interactiveMessagesBean.isShowFans()) {
            hLWBaseViewHolder.addOnClickListener(C5753R.C5758id.rl_attention);
        }
    }

    public void setComment(HLWBaseViewHolder hLWBaseViewHolder, MessageNewp.InteractiveMessagesBean interactiveMessagesBean, HImageConfig hImageConfig) {
        hLWBaseViewHolder.setGone(C5753R.C5758id.iv_pic, true);
        hLWBaseViewHolder.setGone(C5753R.C5758id.rl_attention, false);
        hImageConfig.loadImg((ImageView) hLWBaseViewHolder.getView(C5753R.C5758id.iv_pic), interactiveMessagesBean.getVideoPhotoPath());
        hLWBaseViewHolder.setText(C5753R.C5758id.tv_sub_title, StringUtils.emptyString(interactiveMessagesBean.getContent()));
        hLWBaseViewHolder.setText(C5753R.C5758id.tv_new_time, StringUtils.emptyString(interactiveMessagesBean.getTitle()) + ConstantUtils.PLACEHOLDER_STR_ONE + getTime(interactiveMessagesBean.getSendTime()));
    }

    public void setLike(HLWBaseViewHolder hLWBaseViewHolder, MessageNewp.InteractiveMessagesBean interactiveMessagesBean, HImageConfig hImageConfig) {
        hLWBaseViewHolder.setGone(C5753R.C5758id.iv_pic, true);
        hLWBaseViewHolder.setGone(C5753R.C5758id.rl_attention, false);
        hImageConfig.loadImg((ImageView) hLWBaseViewHolder.getView(C5753R.C5758id.iv_pic), interactiveMessagesBean.getVideoPhotoPath());
        hLWBaseViewHolder.setText(C5753R.C5758id.tv_new_time, getTime(interactiveMessagesBean.getSendTime()));
    }

    public void setReward(HLWBaseViewHolder hLWBaseViewHolder, MessageNewp.InteractiveMessagesBean interactiveMessagesBean, HImageConfig hImageConfig) {
        hLWBaseViewHolder.setGone(C5753R.C5758id.iv_pic, false);
        hLWBaseViewHolder.setGone(C5753R.C5758id.rl_attention, true);
        hLWBaseViewHolder.setText(C5753R.C5758id.tv_new_time, getTime(interactiveMessagesBean.getSendTime()));
        hLWBaseViewHolder.addOnClickListener(C5753R.C5758id.rl_attention);
        TextView textView = (TextView) hLWBaseViewHolder.getView(C5753R.C5758id.tv_btn_attention);
        textView.setText("私信");
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public void setAmovie(HLWBaseViewHolder hLWBaseViewHolder, MessageNewp.InteractiveMessagesBean interactiveMessagesBean, HImageConfig hImageConfig) {
        hLWBaseViewHolder.setGone(C5753R.C5758id.iv_pic, true);
        hLWBaseViewHolder.setGone(C5753R.C5758id.rl_attention, false);
        hImageConfig.loadImg((ImageView) hLWBaseViewHolder.getView(C5753R.C5758id.iv_pic), StringUtils.emptyString(interactiveMessagesBean.getVideoPhotoPath()));
        hLWBaseViewHolder.setText(C5753R.C5758id.tv_new_time, getTime(interactiveMessagesBean.getSendTime()));
    }

    public String getTime(long j) {
        return TimesUtils.commentTime(j * 1000);
    }
}
