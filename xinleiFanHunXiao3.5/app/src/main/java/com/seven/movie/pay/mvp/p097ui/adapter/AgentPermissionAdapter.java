package com.seven.movie.pay.mvp.p097ui.adapter;

import com.seven.movie.commonres.entity.MyListBean;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.pay.C5080R;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/adapter/AgentPermissionAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonres/entity/MyListBean;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "myListBean", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.adapter.AgentPermissionAdapter */
/* loaded from: classes2.dex */
public final class AgentPermissionAdapter extends HLWBaseAdapter<MyListBean, HLWBaseViewHolder> {
    public AgentPermissionAdapter() {
        super(C5080R.C5087layout.item_promotion_permission);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable MyListBean myListBean) {
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C5080R.C5085id.tv_name, myListBean != null ? myListBean.getName() : null);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setImageResource(C5080R.C5085id.iv_icon, myListBean != null ? myListBean.getResId() : C5080R.mipmap.agent_prefor_advan_1);
        }
    }
}
