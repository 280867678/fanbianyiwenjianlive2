package com.one.tomato.mvp.ui.up.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.PrivilegeBean;

/* compiled from: PrivilegeOriginAdapter.kt */
/* loaded from: classes3.dex */
public final class PrivilegeOriginAdapter extends BaseQuickAdapter<PrivilegeBean, BaseViewHolder> {
    public PrivilegeOriginAdapter() {
        super((int) R.layout.item_original_privilege);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, PrivilegeBean privilegeBean) {
        TextView textView;
        TextView textView2;
        String str;
        String str2 = null;
        ImageView imageView = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.image) : null;
        if (baseViewHolder != null) {
            textView = (TextView) baseViewHolder.getView(R.id.text_name);
        } else {
            textView = null;
        }
        if (baseViewHolder != null) {
            textView2 = (TextView) baseViewHolder.getView(R.id.text_desc);
        } else {
            textView2 = null;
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
            } else {
                str = null;
            }
            textView.setText(str);
        }
        if (textView2 != null) {
            if (privilegeBean != null) {
                str2 = privilegeBean.getDesc();
            }
            textView2.setText(str2);
        }
    }
}
