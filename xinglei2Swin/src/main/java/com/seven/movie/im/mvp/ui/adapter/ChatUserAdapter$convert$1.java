package com.seven.movie.im.mvp.ui.adapter;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/im/mvp/ui/adapter/ChatUserAdapter$convert$1", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "p0", "Landroid/view/View;", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatUserAdapter$convert$1 extends HOnClickListener {
    final /* synthetic */ ObjectRef $data;
    final /* synthetic */ ChatUserAdapter this$0;

    ChatUserAdapter$convert$1(ChatUserAdapter chatUserAdapter, ObjectRef objectRef, int i) {
        this.this$0 = chatUserAdapter;
        this.$data = objectRef;
        super(i);
    }

    public void onMultiClick(@Nullable View view) {
        view = this.this$0.mHEditHelper;
        if (view == null || view.isEdit() != 1) {
            ChatInfo chatInfo = (ChatInfo) this.$data.element;
            StartActivityUtils.startChatSession(chatInfo != null ? chatInfo.getOtherUid() : null, Boolean.valueOf(this.this$0.isLf));
        }
    }
}
