package com.seven.movie.im.mvp.ui.adapter;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class ChatUserAdapter$convert$2 implements OnClickListener {
    final /* synthetic */ HEditBean $editBean;
    final /* synthetic */ ObjectRef $selectView;
    final /* synthetic */ ChatUserAdapter this$0;

    ChatUserAdapter$convert$2(ChatUserAdapter chatUserAdapter, ObjectRef objectRef, HEditBean hEditBean) {
        this.this$0 = chatUserAdapter;
        this.$selectView = objectRef;
        this.$editBean = hEditBean;
    }

    public final void onClick(View view) {
        view = ChatUserAdapter.access$getMHEditHelper$p(this.this$0);
        if (view != null && view.isEdit() == 1) {
            view = ChatUserAdapter.access$getMHEditHelper$p(this.this$0);
            if (view != null) {
                view.onEditOnClick((ImageView) this.$selectView.element, this.$editBean);
            }
        }
    }
}
