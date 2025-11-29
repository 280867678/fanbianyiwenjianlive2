package com.seven.movie.im.mvp.ui.adapter;

import android.widget.ImageView;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import com.seven.movie.im.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u0005¢\u0006\u0002\u0010\bJ\"\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0014J\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006J\u0014\u0010\u0010\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/seven/movie/im/mvp/ui/adapter/ChatUserAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/common/mvp/model/entity/HEditBean;", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "isLf", "", "(Z)V", "()V", "mHEditHelper", "Lcom/seven/movie/common/helper/HEditHelper;", "convert", "", "holder", "editBean", "setLf", "sethEditHelper", "hEditHelper", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatUserAdapter extends HLWBaseAdapter<HEditBean<ChatInfo>, HLWBaseViewHolder> {
    private boolean isLf;
    private HEditHelper<ChatInfo> mHEditHelper;

    public ChatUserAdapter() {
        super(R.layout.item_chat_user);
    }

    public ChatUserAdapter(boolean z) {
        this();
        this.isLf = z;
    }

    protected void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable HEditBean<ChatInfo> hEditBean) {
        int i;
        ChatInfo chatInfo;
        ObjectRef objectRef = new ObjectRef();
        Object obj = null;
        objectRef.element = hEditBean != null ? (ChatInfo) hEditBean.getData() : null;
        boolean z = true;
        if (hLWBaseViewHolder != null) {
            String avatarUrl;
            i = R.id.civ_chat_user_avatar;
            chatInfo = (ChatInfo) objectRef.element;
            if (chatInfo != null) {
                avatarUrl = chatInfo.getAvatarUrl();
                if (avatarUrl != null) {
                    hLWBaseViewHolder.setImageUrl(i, avatarUrl, R.mipmap.my_profile_nor, true);
                }
            }
            avatarUrl = "";
            hLWBaseViewHolder.setImageUrl(i, avatarUrl, R.mipmap.my_profile_nor, true);
        }
        if (hLWBaseViewHolder != null) {
            chatInfo = (ChatInfo) objectRef.element;
            hLWBaseViewHolder.setText(R.id.tv_chat_user_nickname, chatInfo != null ? chatInfo.getNickName() : null);
        }
        if (hLWBaseViewHolder != null) {
            chatInfo = (ChatInfo) objectRef.element;
            hLWBaseViewHolder.setText(R.id.tv_chat_user_content, chatInfo != null ? chatInfo.lastMsg() : null);
        }
        ChatInfo chatInfo2 = (ChatInfo) objectRef.element;
        CharSequence timeByNow = chatInfo2 != null ? chatInfo2.getTimeByNow() : null;
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(R.id.tv_chat_user_time, timeByNow);
        }
        chatInfo2 = (ChatInfo) objectRef.element;
        i = chatInfo2 != null ? chatInfo2.getNoReadCount() : 0;
        if (hLWBaseViewHolder != null) {
            int i2 = R.id.tv_chat_user_msg_count;
            if (i == 0) {
                z = false;
            }
            hLWBaseViewHolder.setVisible(i2, z);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(R.id.tv_chat_user_msg_count, String.valueOf(i));
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setOnClickListener(R.id.rl_chat_user_container, new ChatUserAdapter$convert$1(this, objectRef, 1000));
        }
        objectRef = new ObjectRef();
        if (hLWBaseViewHolder != null) {
            obj = (ImageView) hLWBaseViewHolder.getView(R.id.iv_chat_user_check);
        }
        objectRef.element = obj;
        HEditHelper hEditHelper = this.mHEditHelper;
        if (hEditHelper != null) {
            hEditHelper.bindItemView((ImageView) objectRef.element, hEditBean);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setOnClickListener(R.id.ll_chat_user_check, new ChatUserAdapter$convert$2(this, objectRef, hEditBean));
        }
    }

    public final void setLf(boolean z) {
        this.isLf = z;
    }

    public final void sethEditHelper(@NotNull HEditHelper<ChatInfo> hEditHelper) {
        Intrinsics.checkNotNullParameter(hEditHelper, "hEditHelper");
        this.mHEditHelper = hEditHelper;
    }
}
