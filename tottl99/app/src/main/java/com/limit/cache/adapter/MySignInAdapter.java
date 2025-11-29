package com.limit.cache.adapter;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MySignInItemEntity;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;

/* loaded from: classes.dex */
public class MySignInAdapter extends BaseQuickAdapter<MySignInItemEntity, BaseViewHolder> {
    public MySignInAdapter(int i, List<MySignInItemEntity> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @SuppressLint({"ResourceAsColor", "SetTextI18n"})
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MySignInItemEntity mySignInItemEntity) {
        int layoutPosition = baseViewHolder.getLayoutPosition() + 1;
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.lly_signin_root);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_signin_day);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_signin_addTime);
        relativeLayout.setBackgroundResource(mySignInItemEntity.isSigned() ? R.drawable.my_signin_light : R.drawable.my_signin_dairk);
        Resources resources = this.mContext.getResources();
        boolean isSigned = mySignInItemEntity.isSigned();
        int i = R.color.white;
        textView.setTextColor(resources.getColor(isSigned ? R.color.white : R.color.text_646464));
        Resources resources2 = this.mContext.getResources();
        if (!mySignInItemEntity.isSigned()) {
            i = R.color.text_999999;
        }
        textView2.setTextColor(resources2.getColor(i));
        if (mySignInItemEntity.getTimes() == null) {
            mySignInItemEntity.setTimes("5");
        }
        textView2.setText("+" + mySignInItemEntity.getTimes());
        textView.setText("第" + layoutPosition + "天");
    }
}
