package com.slzhibo.library.p018ui.view.dialog;

import android.os.Bundle;
import android.support.annotation.LayoutRes;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.support.p004v7.widget.SimpleItemAnimator;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.TaskBoxEntity;
import com.slzhibo.library.p018ui.view.dialog.TaskBottomDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p018ui.view.task.TaskBoxAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.dialog.TaskBottomDialog */
/* loaded from: classes2.dex */
public class TaskBottomDialog extends BaseBottomDialogFragment {
    @LayoutRes

    /* renamed from: f */
    public int f7404f;

    /* renamed from: g */
    public List<TaskBoxEntity> f7405g;

    /* renamed from: h */
    public AbstractC2721a f7406h;

    /* renamed from: i */
    public TaskBoxAdapter f7407i;

    /* renamed from: com.slzhibo.library.ui.view.dialog.TaskBottomDialog$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2721a {
        /* renamed from: a */
        void mo4313a(TaskBoxEntity taskBoxEntity);
    }

    /* renamed from: b */
    public static TaskBottomDialog m14972b(AbstractC2721a aVar) {
        TaskBottomDialog taskBottomDialog = new TaskBottomDialog();
        taskBottomDialog.m14974a(aVar);
        return taskBottomDialog;
    }

    /* renamed from: a */
    public /* synthetic */ void m14973a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AbstractC2721a aVar;
        TaskBoxEntity taskBoxEntity = (TaskBoxEntity) baseQuickAdapter.getItem(i);
        if (taskBoxEntity != null && (aVar = this.f7406h) != null) {
            aVar.mo4313a(taskBoxEntity);
        }
    }

    /* renamed from: d */
    public void m14970d(TaskBoxEntity taskBoxEntity) {
        TaskBoxAdapter taskBoxAdapter = this.f7407i;
        if (taskBoxAdapter != null) {
            taskBoxAdapter.m14384c(taskBoxEntity);
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        this.f7404f = R$layout.fq_layout_task_view;
        return this.f7404f;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.rl_content);
        ((SimpleItemAnimator) recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.f7407i = new TaskBoxAdapter(m14969r());
        recyclerView.setAdapter(this.f7407i);
        this.f7407i.bindToRecyclerView(recyclerView);
        this.f7407i.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.b.x2
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                TaskBottomDialog.this.m14973a(baseQuickAdapter, view2, i);
            }
        });
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment, com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f7404f = bundle.getInt("bottom_layout_res");
        }
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("bottom_layout_res", this.f7404f);
        super.onSaveInstanceState(bundle);
    }

    /* renamed from: r */
    public List<TaskBoxEntity> m14969r() {
        return this.f7405g;
    }

    /* renamed from: b */
    public void m14971b(List<TaskBoxEntity> list) {
        this.f7405g = list;
    }

    /* renamed from: a */
    public final void m14974a(AbstractC2721a aVar) {
        this.f7406h = aVar;
    }
}
