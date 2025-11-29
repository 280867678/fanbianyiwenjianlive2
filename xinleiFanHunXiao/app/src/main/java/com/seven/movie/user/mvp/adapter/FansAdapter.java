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
import com.seven.movie.user.R;
import com.slzhibo.library.utils.ConstantUtils;

/* loaded from: classes6.dex */
public class FansAdapter extends HLWBaseAdapter<MessageNewp.InteractiveMessagesBean, HLWBaseViewHolder> {
    int type;

    public FansAdapter(int i) {
        super(R.layout.item_fans);
        this.type = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MessageNewp.InteractiveMessagesBean interactiveMessagesBean) {
        HImageConfig hImageConfig = new HImageConfig(this.mContext);
        AvatarView avatarView = (AvatarView) hLWBaseViewHolder.getView(R.id.cv_avatar);
        if (interactiveMessagesBean.getSendUserId() == 0) {
            avatarView.setOfficialAvatarUrl(R.mipmap.my_meg_req_official);
        } else {
            avatarView.setAvatarUrl(StringUtils.emptyString(interactiveMessagesBean.getSendAvatarUrl()));
        }
        avatarView.setUserType(interactiveMessagesBean.getUserType());
        hLWBaseViewHolder.setText(R.id.tv_name, StringUtils.emptyString(interactiveMessagesBean.getSendUserName()));
        hLWBaseViewHolder.setText(R.id.tv_sub_title, StringUtils.emptyString(interactiveMessagesBean.getTitle()));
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
        hLWBaseViewHolder.setGone(R.id.iv_pic, false);
        hLWBaseViewHolder.setGone(R.id.rl_attention, interactiveMessagesBean.isShowFans());
        hLWBaseViewHolder.setText(R.id.tv_new_time, getTime(interactiveMessagesBean.getSendTime()));
        if (interactiveMessagesBean.isShowFans()) {
            hLWBaseViewHolder.addOnClickListener(R.id.rl_attention);
        }
    }

    public void setComment(HLWBaseViewHolder hLWBaseViewHolder, MessageNewp.InteractiveMessagesBean interactiveMessagesBean, HImageConfig hImageConfig) {
        hLWBaseViewHolder.setGone(R.id.iv_pic, true);
        hLWBaseViewHolder.setGone(R.id.rl_attention, false);
        hImageConfig.loadImg((ImageView) hLWBaseViewHolder.getView(R.id.iv_pic), interactiveMessagesBean.getVideoPhotoPath());
        hLWBaseViewHolder.setText(R.id.tv_sub_title, StringUtils.emptyString(interactiveMessagesBean.getContent()));
        hLWBaseViewHolder.setText(R.id.tv_new_time, StringUtils.emptyString(interactiveMessagesBean.getTitle()) + ConstantUtils.PLACEHOLDER_STR_ONE + getTime(interactiveMessagesBean.getSendTime()));
    }

    public void setLike(HLWBaseViewHolder hLWBaseViewHolder, MessageNewp.InteractiveMessagesBean interactiveMessagesBean, HImageConfig hImageConfig) {
        hLWBaseViewHolder.setGone(R.id.iv_pic, true);
        hLWBaseViewHolder.setGone(R.id.rl_attention, false);
        hImageConfig.loadImg((ImageView) hLWBaseViewHolder.getView(R.id.iv_pic), interactiveMessagesBean.getVideoPhotoPath());
        hLWBaseViewHolder.setText(R.id.tv_new_time, getTime(interactiveMessagesBean.getSendTime()));
    }

    public void setReward(HLWBaseViewHolder hLWBaseViewHolder, MessageNewp.InteractiveMessagesBean interactiveMessagesBean, HImageConfig hImageConfig) {
        hLWBaseViewHolder.setGone(R.id.iv_pic, false);
        hLWBaseViewHolder.setGone(R.id.rl_attention, true);
        hLWBaseViewHolder.setText(R.id.tv_new_time, getTime(interactiveMessagesBean.getSendTime()));
        hLWBaseViewHolder.addOnClickListener(R.id.rl_attention);
        TextView textView = (TextView) hLWBaseViewHolder.getView(R.id.tv_btn_attention);
        textView.setText("私信");
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public void setAmovie(HLWBaseViewHolder hLWBaseViewHolder, MessageNewp.InteractiveMessagesBean interactiveMessagesBean, HImageConfig hImageConfig) {
        hLWBaseViewHolder.setGone(R.id.iv_pic, true);
        hLWBaseViewHolder.setGone(R.id.rl_attention, false);
        hImageConfig.loadImg((ImageView) hLWBaseViewHolder.getView(R.id.iv_pic), StringUtils.emptyString(interactiveMessagesBean.getVideoPhotoPath()));
        hLWBaseViewHolder.setText(R.id.tv_new_time, getTime(interactiveMessagesBean.getSendTime()));
    }

    public String getTime(long j) {
        return TimesUtils.commentTime(j * 1000);
    }
}
