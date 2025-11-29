package com.limit.cache.adapter;

import android.annotation.SuppressLint;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MySignInItemEntity;
import com.p490wr.p491xf0493707.R;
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
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_signin_day);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_signin_addTime);
        textView2.setBackgroundResource(mySignInItemEntity.isSigned() ? R.drawable.sign_liang : R.drawable.sign_hui);
        textView2.setTextColor(this.mContext.getResources().getColor(mySignInItemEntity.isSigned() ? R.color.white : R.color.color_F5F5F5));
        textView.setTextColor(this.mContext.getResources().getColor(mySignInItemEntity.isSigned() ? R.color.color_ffa500 : R.color.color_666666));
        if (mySignInItemEntity.getTimes() == null) {
            mySignInItemEntity.setTimes("5");
        }
        textView2.setText("+" + mySignInItemEntity.getTimes());
        textView.setText("第" + layoutPosition + "天");
    }
}
