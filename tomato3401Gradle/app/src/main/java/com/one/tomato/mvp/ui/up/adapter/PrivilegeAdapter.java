package com.one.tomato.mvp.ui.up.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.PrivilegeBean;

/* compiled from: PrivilegeAdapter.kt */
/* loaded from: classes3.dex */
public final class PrivilegeAdapter extends BaseQuickAdapter<PrivilegeBean, BaseViewHolder> {
    public PrivilegeAdapter() {
        super((int) R.layout.item_up_privilege);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, PrivilegeBean privilegeBean) {
        TextView textView;
        String str = null;
        ImageView imageView = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.image) : null;
        if (baseViewHolder != null) {
            textView = (TextView) baseViewHolder.getView(R.id.name);
        } else {
            textView = null;
        }
        if (privilegeBean != null) {
            int resId = privilegeBean.getResId();
            if (imageView != null) {
                imageView.setImageResource(resId);
            }
        }
        if (textView != null) {
            if (privilegeBean != null) {
                str = privilegeBean.getName();
            }
            textView.setText(str);
        }
    }
}
