package com.seven.movie.commonres.widget.filter;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.widget.CustomRecycleView;
import java.util.List;

/* loaded from: classes10.dex */
public class FilterLabelAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    int groupId;
    private long lastClickTime;
    CustomRecycleView mCustomRecycleView;
    ClickListener onClickListener;
    int position = 0;
    private long offset = 200;

    /* loaded from: classes10.dex */
    public interface ClickListener {
        void onItemCLickListener(int i, int i2, String str);
    }

    public void setOnClickListener(ClickListener clickListener) {
        this.onClickListener = clickListener;
    }

    public void setChoicePosition(int i) {
        this.position = i;
        notifyDataSetChanged();
    }

    public FilterLabelAdapter(int i, List<String> list, int i2, CustomRecycleView customRecycleView) {
        super(i, list);
        this.groupId = i2;
        this.mCustomRecycleView = customRecycleView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, final String str) {
        TextView textView = (TextView) baseViewHolder.getView(C4053R.C4058id.tv_filter);
        baseViewHolder.setText(C4053R.C4058id.tv_filter, str);
        final int layoutPosition = baseViewHolder.getLayoutPosition();
        if (this.position == layoutPosition) {
            textView.setSelected(true);
        } else {
            textView.setSelected(false);
        }
        baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.filter.-$$Lambda$FilterLabelAdapter$FbVmk3cgkmKz5qg8AhCJWuAzwH0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FilterLabelAdapter.this.lambda$convert$0$FilterLabelAdapter(layoutPosition, str, view);
            }
        });
    }

    public /* synthetic */ void lambda$convert$0$FilterLabelAdapter(int i, String str, View view) {
        if (System.currentTimeMillis() - this.lastClickTime >= this.offset) {
            setChoicePosition(i);
            if (this.onClickListener != null) {
                this.mCustomRecycleView.smoothToCenter(i);
                this.onClickListener.onItemCLickListener(this.groupId, i, str);
            }
        }
    }
}
