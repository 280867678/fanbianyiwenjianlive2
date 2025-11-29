package com.seven.movie.community.mvp.ui.adapter;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.community.mvp.model.entity.rep.PageEditRep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class CommunityEditAdapter$convert$1 implements OnClickListener {
    final /* synthetic */ HEditBean $model;
    final /* synthetic */ CommunityEditAdapter this$0;

    CommunityEditAdapter$convert$1(CommunityEditAdapter communityEditAdapter, HEditBean hEditBean) {
        this.this$0 = communityEditAdapter;
        this.$model = hEditBean;
    }

    public final void onClick(View view) {
        view = CommunityEditAdapter.access$getHEditHelper$p(this.this$0);
        Intrinsics.checkNotNull(view);
        if (view.isEdit() == null) {
            view = this.this$0;
            String auditRefushMsg = ((PageEditRep) this.$model.getData()).getAuditRefushMsg();
            if (auditRefushMsg == null) {
                auditRefushMsg = "";
            }
            CommunityEditAdapter.access$showConfuseReason(view, auditRefushMsg);
        }
    }
}
