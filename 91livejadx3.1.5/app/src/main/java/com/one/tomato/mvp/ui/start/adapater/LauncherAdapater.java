package com.one.tomato.mvp.ui.start.adapater;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.totfq.liverr.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LauncherAdapater.kt */
/* loaded from: classes3.dex */
public final class LauncherAdapater extends BaseRecyclerViewAdapter<Integer> {
    private Function0<Unit> clickJoin;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LauncherAdapater(Context context, RecyclerView recyclerView) {
        super(context, R.layout.item_launcer, recyclerView);
        Intrinsics.checkParameterIsNotNull(recyclerView, "recyclerView");
    }

    public final void setClickJoinCallBack(Function0<Unit> function0) {
        this.clickJoin = function0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, Integer num) {
        super.convert(baseViewHolder, (BaseViewHolder) num);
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
                Context mContext = this.mContext;
                Intrinsics.checkExpressionValueIsNotNull(mContext, "mContext");
                imageView.setImageDrawable(mContext.getResources().getDrawable(num.intValue()));
            }
        }
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.start.adapater.LauncherAdapater$convert$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function0 function0;
                    function0 = LauncherAdapater.this.clickJoin;
                    if (function0 != null) {
                        Unit unit = (Unit) function0.invoke();
                    }
                }
            });
        }
    }
}
