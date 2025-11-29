package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.LayoutRes;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.slzhibo.library.R;
import com.slzhibo.library.model.TaskBoxEntity;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.task.TaskBoxAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;

public class TaskBottomDialog extends BaseBottomDialogFragment {
    private static final String KEY_LAYOUT_RES = "bottom_layout_res";
    private List<TaskBoxEntity> mData;
    @LayoutRes
    private int mLayoutRes;
    private TaskBoxAdapter mTaskBoxAdapter;
    private TaskClickListener taskSendClickListener;

    public interface TaskClickListener {
        void onTaskCallback(TaskBoxEntity taskBoxEntity);
    }

    public static TaskBottomDialog create(TaskClickListener taskClickListener) {
        TaskBottomDialog taskBottomDialog = new TaskBottomDialog();
        taskBottomDialog.setOnSendClickListener(taskClickListener);
        return taskBottomDialog;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.mLayoutRes = bundle.getInt(KEY_LAYOUT_RES);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt(KEY_LAYOUT_RES, this.mLayoutRes);
        super.onSaveInstanceState(bundle);
    }

    public int getLayoutRes() {
        this.mLayoutRes = R.layout.fq_layout_task_view;
        return this.mLayoutRes;
    }

    protected void initView(View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.rl_content);
        ((SimpleItemAnimator) recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.mTaskBoxAdapter = new TaskBoxAdapter(getData());
        recyclerView.setAdapter(this.mTaskBoxAdapter);
        this.mTaskBoxAdapter.bindToRecyclerView(recyclerView);
        this.mTaskBoxAdapter.setOnItemClickListener(new -$$Lambda$TaskBottomDialog$jgQuIuTNIFQibd0Msr1xPA8Ik_4());
    }

    public /* synthetic */ void lambda$initView$0$TaskBottomDialog(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        TaskBoxEntity taskBoxEntity = (TaskBoxEntity) baseQuickAdapter.getItem(i);
        if (taskBoxEntity != null) {
            view = this.taskSendClickListener;
            if (view != null) {
                view.onTaskCallback(taskBoxEntity);
            }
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
