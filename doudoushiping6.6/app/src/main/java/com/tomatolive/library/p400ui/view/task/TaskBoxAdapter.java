package com.tomatolive.library.p400ui.view.task;

import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.TaskBoxEntity;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.DateUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.NumberUtils;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.view.task.TaskBoxAdapter */
/* loaded from: classes5.dex */
public class TaskBoxAdapter extends BaseQuickAdapter<TaskBoxEntity, BaseViewHolder> {
    private List<TaskBoxEntity> mData;
    private int selectedPosition = -1;

    private float setAlpha(int i) {
        return i == 3 ? 0.5f : 1.0f;
    }

    public TaskBoxAdapter(@AbstractC0209ag List<TaskBoxEntity> list) {
        super(C14375R.C14379layout.fq_item_grid_task, list);
        this.mData = list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, TaskBoxEntity taskBoxEntity) {
        boolean z = true;
        boolean z2 = this.selectedPosition == baseViewHolder.getAdapterPosition();
        BaseViewHolder gone = baseViewHolder.setGone(C14375R.C14378id.tv_item_num, taskBoxEntity.getStatus() == 2);
        int i = C14375R.C14378id.tv_item_name;
        if (taskBoxEntity.getStatus() == 2) {
            z = false;
        }
        gone.setGone(i, z).setText(C14375R.C14378id.tv_item_name, getDesc(taskBoxEntity)).setBackgroundRes(C14375R.C14378id.tv_item_name, setBackColor(taskBoxEntity)).setText(C14375R.C14378id.tv_item_num, getDesc(taskBoxEntity)).setAlpha(C14375R.C14378id.iv_item_icon, setAlpha(taskBoxEntity.getStatus())).getView(C14375R.C14378id.ll_item_layout).setSelected(z2);
        ImageView imageView = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_item_icon);
        String propImg = taskBoxEntity.getPropImg();
        if (TextUtils.isEmpty(propImg) || taskBoxEntity.getStatus() != 2) {
            GlideUtils.loadImage(this.mContext, imageView, C14375R.C14377drawable.fq_task);
        } else {
            GlideUtils.loadImage(this.mContext, imageView, propImg, C14375R.C14377drawable.fq_ic_gift_default);
        }
    }

    private int setBackColor(TaskBoxEntity taskBoxEntity) {
        int i = C14375R.C14377drawable.fq_btn_round_blue_selector;
        int status = taskBoxEntity.getStatus();
        if (status == 0) {
            return C14375R.C14377drawable.fq_btn_round_blue_selector;
        }
        if (status != 1) {
            return (status == 2 || status != 3) ? i : C14375R.C14377drawable.fq_btn_round_blue_selector;
        }
        return C14375R.C14377drawable.fq_btn_round_red_selector;
    }

    private String getDesc(TaskBoxEntity taskBoxEntity) {
        int status = taskBoxEntity.getStatus();
        if (status == 0) {
            return DateUtils.stringForTime(NumberUtils.string2long(taskBoxEntity.getOpenTime(), 1L) * 1000);
        }
        if (status == 1) {
            return this.mContext.getString(AppUtils.isConsumptionPermissionUser() ? C14375R.string.fq_receive_task : C14375R.string.fq_receive_task_box);
        } else if (status != 2) {
            return status != 3 ? "" : this.mContext.getString(C14375R.string.fq_please_wait);
        } else {
            return "x" + taskBoxEntity.getPropNumber();
        }
    }

    public void updateItemBy(TaskBoxEntity taskBoxEntity) {
        int indexOf = this.mData.indexOf(taskBoxEntity);
        if (indexOf >= 0) {
            this.mData.set(indexOf, taskBoxEntity);
            notifyItemChanged(indexOf);
        }
    }

    public void setSelectedPosition(int i) {
        this.selectedPosition = i;
        notifyDataSetChanged();
    }

    public void clearSelectedPosition() {
        View viewByPosition;
        if (isPosition(this.selectedPosition) && (viewByPosition = getViewByPosition(this.selectedPosition, C14375R.C14378id.ll_item_layout)) != null) {
            viewByPosition.setSelected(false);
        }
    }

    private boolean isPosition(int i) {
        return i >= 0 && i < getData().size();
    }
}
