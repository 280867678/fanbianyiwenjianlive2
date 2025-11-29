package com.one.tomato.mvp.p080ui.start.adapater;

import android.content.Context;
import android.support.p005v7.widget.RecyclerView;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.totfq.liverr.R;
import kotlin.Unit;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.start.adapater.LauncherAdapater */
/* compiled from: LauncherAdapater.kt */
public final class LauncherAdapater extends BaseRecyclerViewAdapter<Integer> {
    private Functions<Unit> clickJoin;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LauncherAdapater(Context context, RecyclerView recyclerView) {
        super(context, R.layout.item_launcer, recyclerView);
        Intrinsics.checkParameterIsNotNull(recyclerView, "recyclerView");
    }

    public final void setClickJoinCallBack(Functions<Unit> function0) {
        this.clickJoin = function0;
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, Integer num) {
        super.convert(baseViewHolder, (Object) num);
        TextView textView = null;
        ImageView imageView = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.image) : null;
        if (baseViewHolder != null) {
            textView = (TextView) baseViewHolder.getView(R.id.text_join);
        }
        if (this.mData.indexOf(num) == this.mData.size() - 1 && textView != null) {
            textView.setVisibility(0);
        }
        if (num != null) {
            num.intValue();
            if (imageView != null) {
                Context context = this.mContext;
                Intrinsics.checkExpressionValueIsNotNull(context, "mContext");
                imageView.setImageDrawable(context.getResources().getDrawable(num.intValue()));
            }
        }
        if (textView != null) {
            textView.setOnClickListener(new LauncherAdapater$convert$2(this));
        }
    }
}
