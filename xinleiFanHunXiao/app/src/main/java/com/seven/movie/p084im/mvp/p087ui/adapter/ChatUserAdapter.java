package com.seven.movie.p084im.mvp.p087ui.adapter;

import android.view.View;
import android.widget.ImageView;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.p071im.bean.ChatInfo;
import com.seven.movie.p084im.C4617R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u0005¢\u0006\u0002\u0010\bJ\"\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0014J\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006J\u0014\u0010\u0010\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m231d2 = {"Lcom/seven/movie/im/mvp/ui/adapter/ChatUserAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/common/mvp/model/entity/HEditBean;", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "isLf", "", "(Z)V", "()V", "mHEditHelper", "Lcom/seven/movie/common/helper/HEditHelper;", "convert", "", "holder", "editBean", "setLf", "sethEditHelper", "hEditHelper", "module_im_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.ui.adapter.ChatUserAdapter */
/* loaded from: classes13.dex */
public final class ChatUserAdapter extends HLWBaseAdapter<HEditBean<ChatInfo>, HLWBaseViewHolder> {
    private boolean isLf;
    private HEditHelper<ChatInfo> mHEditHelper;

    public ChatUserAdapter() {
        super(C4617R.C4624layout.item_chat_user);
    }

    public ChatUserAdapter(boolean z) {
        this();
        this.isLf = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable final HEditBean<ChatInfo> hEditBean) {
        String str;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        T t = 0;
        objectRef.element = hEditBean != null ? hEditBean.getData() : 0;
        boolean z = true;
        if (hLWBaseViewHolder != null) {
            int i = C4617R.C4622id.civ_chat_user_avatar;
            ChatInfo chatInfo = (ChatInfo) objectRef.element;
            if (chatInfo == null || (str = chatInfo.getAvatarUrl()) == null) {
                str = "";
            }
            hLWBaseViewHolder.setImageUrl(i, str, C4617R.mipmap.my_profile_nor, true);
        }
        if (hLWBaseViewHolder != null) {
            int i2 = C4617R.C4622id.tv_chat_user_nickname;
            ChatInfo chatInfo2 = (ChatInfo) objectRef.element;
            hLWBaseViewHolder.setText(i2, chatInfo2 != null ? chatInfo2.getNickName() : null);
        }
        if (hLWBaseViewHolder != null) {
            int i3 = C4617R.C4622id.tv_chat_user_content;
            ChatInfo chatInfo3 = (ChatInfo) objectRef.element;
            hLWBaseViewHolder.setText(i3, chatInfo3 != null ? chatInfo3.lastMsg() : null);
        }
        ChatInfo chatInfo4 = (ChatInfo) objectRef.element;
        String timeByNow = chatInfo4 != null ? chatInfo4.getTimeByNow() : null;
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C4617R.C4622id.tv_chat_user_time, timeByNow);
        }
        ChatInfo chatInfo5 = (ChatInfo) objectRef.element;
        int noReadCount = chatInfo5 != null ? chatInfo5.getNoReadCount() : 0;
        if (hLWBaseViewHolder != null) {
            int i4 = C4617R.C4622id.tv_chat_user_msg_count;
            if (noReadCount == 0) {
                z = false;
            }
            hLWBaseViewHolder.setVisible(i4, z);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C4617R.C4622id.tv_chat_user_msg_count, String.valueOf(noReadCount));
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setOnClickListener(C4617R.C4622id.rl_chat_user_container, new HOnClickListener(1000) { // from class: com.seven.movie.im.mvp.ui.adapter.ChatUserAdapter$convert$1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    HEditHelper hEditHelper;
                    boolean z2;
                    hEditHelper = ChatUserAdapter.this.mHEditHelper;
                    if (hEditHelper == null || !hEditHelper.isEdit()) {
                        ChatInfo chatInfo6 = (ChatInfo) objectRef.element;
                        int otherUid = chatInfo6 != null ? chatInfo6.getOtherUid() : 0;
                        z2 = ChatUserAdapter.this.isLf;
                        StartActivityUtils.startChatSession(otherUid, Boolean.valueOf(z2));
                    }
                }
            });
        }
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (hLWBaseViewHolder != null) {
            t = (ImageView) hLWBaseViewHolder.getView(C4617R.C4622id.iv_chat_user_check);
        }
        objectRef2.element = t;
        HEditHelper<ChatInfo> hEditHelper = this.mHEditHelper;
        if (hEditHelper != null) {
            hEditHelper.bindItemView((ImageView) objectRef2.element, hEditBean);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setOnClickListener(C4617R.C4622id.ll_chat_user_check, new View.OnClickListener() { // from class: com.seven.movie.im.mvp.ui.adapter.ChatUserAdapter$convert$2
                /* JADX WARN: Code restructure failed: missing block: B:6:0x000f, code lost:
                    r3 = r2.this$0.mHEditHelper;
                 */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void onClick(android.view.View r3) {
                    /*
                        r2 = this;
                        com.seven.movie.im.mvp.ui.adapter.ChatUserAdapter r3 = com.seven.movie.p084im.mvp.p087ui.adapter.ChatUserAdapter.this
                        com.seven.movie.common.helper.HEditHelper r3 = com.seven.movie.p084im.mvp.p087ui.adapter.ChatUserAdapter.access$getMHEditHelper$p(r3)
                        if (r3 == 0) goto L22
                        boolean r3 = r3.isEdit()
                        r0 = 1
                        if (r3 != r0) goto L22
                        com.seven.movie.im.mvp.ui.adapter.ChatUserAdapter r3 = com.seven.movie.p084im.mvp.p087ui.adapter.ChatUserAdapter.this
                        com.seven.movie.common.helper.HEditHelper r3 = com.seven.movie.p084im.mvp.p087ui.adapter.ChatUserAdapter.access$getMHEditHelper$p(r3)
                        if (r3 == 0) goto L22
                        kotlin.jvm.internal.Ref$ObjectRef r0 = r2
                        T r0 = r0.element
                        android.widget.ImageView r0 = (android.widget.ImageView) r0
                        com.seven.movie.common.mvp.model.entity.HEditBean r1 = r3
                        r3.onEditOnClick(r0, r1)
                    L22:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.p084im.mvp.p087ui.adapter.ChatUserAdapter$convert$2.onClick(android.view.View):void");
                }
            });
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
