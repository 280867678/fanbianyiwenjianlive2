package com.slzhibo.library.p018ui.view.task;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.TaskBoxEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.List;
import p067e.p304t.p305a.p432i.C5991i;

/* renamed from: com.slzhibo.library.ui.view.task.TaskBoxAdapter */
/* loaded from: classes2.dex */
public class TaskBoxAdapter extends BaseQuickAdapter<TaskBoxEntity, BaseViewHolder> {

    /* renamed from: a */
    public List<TaskBoxEntity> f8083a;

    /* renamed from: b */
    public int f8084b = -1;

    public TaskBoxAdapter(@Nullable List<TaskBoxEntity> list) {
        super(R$layout.fq_item_grid_task, list);
        this.f8083a = list;
    }

    /* renamed from: a */
    public final float m14388a(int i) {
        return i == 3 ? 0.5f : 1.0f;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, TaskBoxEntity taskBoxEntity) {
        boolean z = true;
        boolean z2 = this.f8084b == baseViewHolder.getAdapterPosition();
        BaseViewHolder gone = baseViewHolder.setGone(R$id.tv_item_num, taskBoxEntity.getStatus() == 2);
        int i = R$id.tv_item_name;
        if (taskBoxEntity.getStatus() == 2) {
            z = false;
        }
        gone.setGone(i, z).setText(R$id.tv_item_name, m14387a(taskBoxEntity)).setBackgroundRes(R$id.tv_item_name, m14385b(taskBoxEntity)).setText(R$id.tv_item_num, m14387a(taskBoxEntity)).setAlpha(R$id.iv_item_icon, m14388a(taskBoxEntity.getStatus())).getView(R$id.ll_item_layout).setSelected(z2);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_item_icon);
        String propImg = taskBoxEntity.getPropImg();
        if (TextUtils.isEmpty(propImg) || taskBoxEntity.getStatus() != 2) {
            GlideUtils.loadImage(this.mContext, imageView, R$drawable.fq_task);
        } else {
            GlideUtils.loadImage(this.mContext, imageView, propImg, R$drawable.fq_ic_gift_default);
        }
    }

    /* renamed from: b */
    public final int m14385b(TaskBoxEntity taskBoxEntity) {
        int i = R$drawable.fq_btn_round_blue_selector;
        int status = taskBoxEntity.getStatus();
        if (status == 0) {
            return R$drawable.fq_btn_round_blue_selector;
        }
        if (status != 1) {
            return (status == 2 || status != 3) ? i : R$drawable.fq_btn_round_blue_selector;
        }
        return R$drawable.fq_btn_round_red_selector;
    }

    /* renamed from: c */
    public void m14384c(TaskBoxEntity taskBoxEntity) {
        int indexOf = this.f8083a.indexOf(taskBoxEntity);
        if (indexOf >= 0) {
            this.f8083a.set(indexOf, taskBoxEntity);
            notifyItemChanged(indexOf);
        }
    }

    /* renamed from: a */
    public final String m14387a(TaskBoxEntity taskBoxEntity) {
        int status = taskBoxEntity.getStatus();
        if (status == 0) {
            return C5991i.m1473f(NumberUtils.string2long(taskBoxEntity.getOpenTime(), 1L) * 1000);
        }
        if (status == 1) {
            return this.mContext.getString(AppUtils.isConsumptionPermissionUser() ? R$string.fq_receive_task : R$string.fq_receive_task_box);
        } else if (status != 2) {
            return status != 3 ? "" : this.mContext.getString(R$string.fq_please_wait);
        } else {
            return "x" + taskBoxEntity.getPropNumber();
        }
    }
}
