package com.seven.movie.commonres.widget.filter;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.widget.CustomRecycleView;
import java.util.List;

public class FilterLabelAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    int groupId;
    private long lastClickTime;
    CustomRecycleView mCustomRecycleView;
    private long offset = 200;
    ClickListener onClickListener;
    int position = 0;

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

    protected void convert(BaseViewHolder baseViewHolder, String str) {
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_filter);
        baseViewHolder.setText(R$id.tv_filter, str);
        int layoutPosition = baseViewHolder.getLayoutPosition();
        if (this.position == layoutPosition) {
            textView.setSelected(true);
        } else {
            textView.setSelected(false);
        }
        baseViewHolder.itemView.setOnClickListener(new -$$Lambda$FilterLabelAdapter$FbVmk3cgkmKz5qg8AhCJWuAzwH0(this, layoutPosition, str));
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
