package com.slzhibo.library.p095ui.view.dialog;

import android.os.Bundle;
import android.support.annotation.LayoutRes;
import android.support.p005v7.widget.GridLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.support.p005v7.widget.SimpleItemAnimator;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.TaskBoxEntity;
import com.slzhibo.library.p095ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p095ui.view.task.TaskBoxAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.dialog.TaskBottomDialog */
public class TaskBottomDialog extends BaseBottomDialogFragment {
    private List<TaskBoxEntity> mData;
    @LayoutRes
    private int mLayoutRes;
    private TaskBoxAdapter mTaskBoxAdapter;
    private TaskClickListener taskSendClickListener;

    /* renamed from: com.slzhibo.library.ui.view.dialog.TaskBottomDialog$TaskClickListener */
    public interface TaskClickListener {
        void onTaskCallback(TaskBoxEntity taskBoxEntity);
    }

    public static TaskBottomDialog create(TaskClickListener taskClickListener) {
        TaskBottomDialog taskBottomDialog = new TaskBottomDialog();
        taskBottomDialog.setOnSendClickListener(taskClickListener);
        return taskBottomDialog;
    }

    @Override // android.support.p002v4.app.Fragment, android.support.p002v4.app.DialogFragment, com.slzhibo.library.p095ui.view.dialog.base.BaseRxDialogFragment, com.slzhibo.library.p095ui.view.dialog.base.BaseBottomDialogFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.mLayoutRes = bundle.getInt("bottom_layout_res");
        }
    }

    @Override // android.support.p002v4.app.Fragment, android.support.p002v4.app.DialogFragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("bottom_layout_res", this.mLayoutRes);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        this.mLayoutRes = R$layout.fq_layout_task_view;
        return this.mLayoutRes;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.rl_content);
        ((SimpleItemAnimator) recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.mTaskBoxAdapter = new TaskBoxAdapter(getData());
        recyclerView.setAdapter(this.mTaskBoxAdapter);
        this.mTaskBoxAdapter.bindToRecyclerView(recyclerView);
        this.mTaskBoxAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.p095ui.view.dialog.$$Lambda$TaskBottomDialog$jgQuIuTNIFQibd0Msr1xPA8Ik_4 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                TaskBottomDialog.this.lambda$initView$0$TaskBottomDialog(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$TaskBottomDialog(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        TaskClickListener taskClickListener;
        TaskBoxEntity taskBoxEntity = (TaskBoxEntity) baseQuickAdapter.getItem(i);
        if (taskBoxEntity != null && (taskClickListener = this.taskSendClickListener) != null) {
            taskClickListener.onTaskCallback(taskBoxEntity);
        }
    }

    public List<TaskBoxEntity> getData() {
        return this.mData;
    }

    public void setmData(List<TaskBoxEntity> list) {
        this.mData = list;
    }

    private void setOnSendClickListener(TaskClickListener taskClickListener) {
        this.taskSendClickListener = taskClickListener;
    }

    public void updateSingleData(TaskBoxEntity taskBoxEntity) {
        TaskBoxAdapter taskBoxAdapter = this.mTaskBoxAdapter;
        if (taskBoxAdapter != null) {
            taskBoxAdapter.updateItemBy(taskBoxEntity);
        }
    }
}
