package com.limit.cache.adapter;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.RechargeCopyOtherItemEntity;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p093l.C1465a0;

/* loaded from: classes.dex */
public class RechargeCopyAdapter extends BaseQuickAdapter<RechargeCopyOtherItemEntity, BaseViewHolder> {
    /* renamed from: b */
    private void m8628b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C1465a0.m21729b(str, this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m8626d(RechargeCopyOtherItemEntity rechargeCopyOtherItemEntity, View view) {
        m8628b(rechargeCopyOtherItemEntity.getWeixin() + "test");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m8624f(RechargeCopyOtherItemEntity rechargeCopyOtherItemEntity, View view) {
        m8628b(rechargeCopyOtherItemEntity.getQq() + "test");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @SuppressLint({"ResourceAsColor", "SetTextI18n"})
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, final RechargeCopyOtherItemEntity rechargeCopyOtherItemEntity) {
        ((TextView) baseViewHolder.getView(R.id.tv_item_recharge_copy_other_title)).setText(rechargeCopyOtherItemEntity.getTitle() + baseViewHolder.getAdapterPosition());
        baseViewHolder.getView(R.id.lly_item_recharge_copy_other_vx).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeCopyAdapter.this.m8626d(rechargeCopyOtherItemEntity, view);
            }
        });
        baseViewHolder.getView(R.id.lly_item_recharge_copy_other_qq).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeCopyAdapter.this.m8624f(rechargeCopyOtherItemEntity, view);
            }
        });
    }
}
