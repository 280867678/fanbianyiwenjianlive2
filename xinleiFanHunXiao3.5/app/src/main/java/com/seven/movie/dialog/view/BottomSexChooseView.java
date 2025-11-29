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
import com.seven.movie.dialog.C4417R;

/* loaded from: classes11.dex */
public class BottomSexChooseView extends BottomListPopupView {
    public static final int CHOOSE_TYPE_IMG_OR_VIDEO = 2;
    private int chooseType;
    private boolean showImageSelect;

    public BottomSexChooseView(@NonNull Context context) {
        super(context);
        this.chooseType = 1;
        this.showImageSelect = true;
    }

    public BottomSexChooseView(@NonNull Context context, boolean z) {
        super(context);
        this.chooseType = 1;
        this.showImageSelect = true;
        this.showImageSelect = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        bindLayout(C4417R.C4424layout.m_bottom_list);
        bindItemLayout(C4417R.C4424layout.m_bottom_item);
        super.init();
    }

    @Override // com.lxj.xpopup.impl.BottomListPopupView
    protected void bindItemView(ViewHolder viewHolder, int i) {
        TextView textView = (TextView) viewHolder.getView(C4417R.C4422id.tv_text);
        ImageView imageView = (ImageView) viewHolder.getView(C4417R.C4422id.check_view);
        int length = this.data.length - 1;
        if (length == i && this.checkedPosition == -1) {
            textView.setTextColor(ArmsUtils.getColor(getContext(), C4417R.C4420color.text_cc));
            imageView.setVisibility(4);
        } else if (length == i) {
            textView.setTextColor(ArmsUtils.getColor(getContext(), C4417R.C4420color.theme));
            imageView.setVisibility(4);
            return;
        } else if (this.checkedPosition == i) {
            textView.setTextColor(ArmsUtils.getColor(getContext(), C4417R.C4420color.theme));
            imageView.setVisibility(this.showImageSelect ? 0 : 4);
        } else {
            textView.setTextColor(ArmsUtils.getColor(getContext(), C4417R.C4420color.text_title));
            imageView.setVisibility(4);
        }
        if (this.chooseType == 2) {
            textView.setTextColor(ArmsUtils.getColor(getContext(), C4417R.C4420color.text_title));
            imageView.setVisibility(4);
        }
    }

    @Override // com.lxj.xpopup.impl.BottomListPopupView
    protected void itemClick(int i, EasyAdapter<String> easyAdapter) {
        if (this.chooseType == 2) {
            this.selectListener.onSelect(i, easyAdapter.getData().get(i));
            dismiss();
        } else if (this.data.length - 1 != i) {
            this.checkedPosition = i;
            easyAdapter.notifyDataSetChanged();
        } else if (this.checkedPosition != -1) {
            postDelayed(new Runnable() { // from class: com.seven.movie.dialog.view.BottomSexChooseView.1
                @Override // java.lang.Runnable
                public void run() {
                    if (BottomSexChooseView.this.popupInfo.autoDismiss.booleanValue()) {
                        BottomSexChooseView.this.dismiss();
                    }
                }
            }, 100L);
            OnSelectListener onSelectListener = this.selectListener;
            if (onSelectListener != null) {
                onSelectListener.onSelect(this.checkedPosition, easyAdapter.getData().get(i));
            }
        }
    }

    public void setChooseType(int i) {
        this.chooseType = i;
    }
}
