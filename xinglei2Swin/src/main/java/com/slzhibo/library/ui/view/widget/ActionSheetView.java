package com.slzhibo.library.ui.view.widget;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.slzhibo.library.R;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.adapter.ActionSheetDialogAdapter;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import java.util.List;

public class ActionSheetView {

    public interface ActionSheetOperateListener {
        void onCancel();

        void onOperateListener(MenuEntity menuEntity, int i);
    }

    private ActionSheetView() {
    }

    public static Dialog showOperateCancelDialog(Context context, List<MenuEntity> list, ActionSheetOperateListener actionSheetOperateListener) {
        Dialog dialog = new Dialog(context, R.style.ActionSheet);
        View inflate = LayoutInflater.from(context).inflate(R.layout.fq_layout_actionsheet_cancel_view, new LinearLayout(context), false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.rv_operate);
        Adapter actionSheetDialogAdapter = new ActionSheetDialogAdapter(R.layout.fq_item_actionsheet_text, list);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.addItemDecoration(new RVDividerLinear(context, R.color.fq_view_divider_color));
        actionSheetDialogAdapter.bindToRecyclerView(recyclerView);
        recyclerView.setAdapter(actionSheetDialogAdapter);
        actionSheetDialogAdapter.setOnItemClickListener(new -$$Lambda$ActionSheetView$YxccMkZkRfpcQw7mZ70oIqzz2dc(dialog, actionSheetOperateListener));
        inflate.findViewById(R.id.tv_cancel).setOnClickListener(new -$$Lambda$ActionSheetView$JM9udNi9Ey0l2iJ-7ejBuugIX5E(dialog, actionSheetOperateListener));
        inflate.setMinimumWidth(context.getResources().getDisplayMetrics().widthPixels);
        context = dialog.getWindow().getAttributes();
        context.x = 0;
        context.gravity = 80;
        dialog.setCanceledOnTouchOutside(false);
        dialog.setContentView(inflate);
        dialog.show();
        return dialog;
    }

    static /* synthetic */ void lambda$showOperateCancelDialog$0(Dialog dialog, ActionSheetOperateListener actionSheetOperateListener, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        dialog.dismiss();
        if (actionSheetOperateListener != null) {
            actionSheetOperateListener.onOperateListener((MenuEntity) baseQuickAdapter.getItem(i), i);
        }
    }

    static /* synthetic */ void lambda$showOperateCancelDialog$1(Dialog dialog, ActionSheetOperateListener actionSheetOperateListener, View view) {
        dialog.dismiss();
        if (actionSheetOperateListener != null) {
            actionSheetOperateListener.onCancel();
        }
    }

    public static void showFixedHeightDialog(Context context, List<MenuEntity> list, final ActionSheetOperateListener actionSheetOperateListener) {
        final Dialog dialog = new Dialog(context, R.style.ActionSheet);
        View inflate = LayoutInflater.from(context).inflate(R.layout.fq_layout_actionsheet_fixed_height_view, new LinearLayout(context), false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.rv_operate);
        Adapter actionSheetDialogAdapter = new ActionSheetDialogAdapter(R.layout.fq_item_actionsheet_text, list);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.addItemDecoration(new RVDividerLinear(context, R.color.fq_view_divider_color));
        actionSheetDialogAdapter.bindToRecyclerView(recyclerView);
        recyclerView.setAdapter(actionSheetDialogAdapter);
        actionSheetDialogAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                dialog.dismiss();
                if (actionSheetOperateListener != null) {
                    actionSheetOperateListener.onOperateListener((MenuEntity) baseQuickAdapter.getItem(i), i);
                }
            }
        });
        inflate.findViewById(R.id.tv_cancel).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                dialog.dismiss();
                view = actionSheetOperateListener;
                if (view != null) {
                    view.onCancel();
                }
            }
        });
        inflate.setMinimumWidth(context.getResources().getDisplayMetrics().widthPixels);
        context = dialog.getWindow().getAttributes();
        context.x = 0;
        context.gravity = 80;
        dialog.setCanceledOnTouchOutside(true);
        dialog.setContentView(inflate);
        dialog.show();
    }
}
