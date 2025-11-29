package com.seven.movie.dialog.view;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.jess.arms.utils.ArmsUtils;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.impl.BottomListPopupView;
import com.lxj.xpopup.interfaces.OnSelectListener;
import com.seven.movie.dialog.R;

public class BottomSexChooseView extends BottomListPopupView {
    public static final int CHOOSE_TYPE_IMG_OR_VIDEO = 2;
    private int chooseType = 1;
    private boolean showImageSelect = true;

    public BottomSexChooseView(@NonNull Context context) {
        super(context);
    }

    public BottomSexChooseView(@NonNull Context context, boolean z) {
        super(context);
        this.showImageSelect = z;
    }

    protected void init() {
        bindLayout(R.layout.m_bottom_list);
        bindItemLayout(R.layout.m_bottom_item);
        super.init();
    }

    protected void bindItemView(ViewHolder viewHolder, int i) {
        TextView textView = (TextView) viewHolder.getView(R.id.tv_text);
        ImageView imageView = (ImageView) viewHolder.getView(R.id.check_view);
        int length = this.data.length - 1;
        if (length == i && this.checkedPosition == -1) {
            textView.setTextColor(ArmsUtils.getColor(getContext(), R.color.text_cc));
            imageView.setVisibility(4);
        } else if (length == i) {
            textView.setTextColor(ArmsUtils.getColor(getContext(), R.color.theme));
            imageView.setVisibility(4);
            return;
        } else if (this.checkedPosition == i) {
            textView.setTextColor(ArmsUtils.getColor(getContext(), R.color.theme));
            imageView.setVisibility(this.showImageSelect != 0 ? 0 : 4);
        } else {
            textView.setTextColor(ArmsUtils.getColor(getContext(), R.color.text_title));
            imageView.setVisibility(4);
        }
        if (this.chooseType == 2) {
            textView.setTextColor(ArmsUtils.getColor(getContext(), R.color.text_title));
            imageView.setVisibility(4);
        }
    }

    protected void itemClick(int i, EasyAdapter<String> easyAdapter) {
        if (this.chooseType == 2) {
            this.selectListener.onSelect(i, (String) easyAdapter.getData().get(i));
            dismiss();
            return;
        }
        if (this.data.length - 1 != i) {
            this.checkedPosition = i;
            easyAdapter.notifyDataSetChanged();
        } else if (this.checkedPosition != -1) {
            postDelayed(new BottomSexChooseView$1(this), 100);
            OnSelectListener onSelectListener = this.selectListener;
            if (onSelectListener != null) {
                onSelectListener.onSelect(this.checkedPosition, (String) easyAdapter.getData().get(i));
            }
        }
    }

    public void setChooseType(int i) {
        this.chooseType = i;
    }
}
