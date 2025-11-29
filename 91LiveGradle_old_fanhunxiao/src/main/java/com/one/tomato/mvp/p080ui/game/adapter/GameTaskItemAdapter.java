package com.one.tomato.mvp.p080ui.game.adapter;

import android.content.Context;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.GameTaskItem;
import com.one.tomato.mvp.p080ui.game.view.GameTaskTabFragment;
import com.one.tomato.mvp.p080ui.main.MainTabActivity;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.utils.AppUtil;
import com.totfq.liverr.R;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.game.adapter.GameTaskItemAdapter */
/* compiled from: GameTaskItemAdapter.kt */
public final class GameTaskItemAdapter extends BaseRecyclerViewAdapter<GameTaskItem.Task> {
    private String tabType = "";

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GameTaskItemAdapter(Context context, RecyclerView recyclerView, String str) {
        super(context, R.layout.item_game_task, recyclerView);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(recyclerView, "recyclerView");
        Intrinsics.checkParameterIsNotNull(str, "tabType");
        this.tabType = str;
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, GameTaskItem.Task task) {
        String str;
        int i;
        int i2;
        super.convert(baseViewHolder, (Object) task);
        Integer num = null;
        TextView textView = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_game_name) : null;
        TextView textView2 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_game_touzhu_name) : null;
        ProgressBar progressBar = baseViewHolder != null ? (ProgressBar) baseViewHolder.getView(R.id.progress_game_touzhu) : null;
        TextView textView3 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_game_touzhu_available) : null;
        TextView textView4 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_game_touzhu_progress) : null;
        TextView textView5 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_game_reward) : null;
        TextView textView6 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_game_task_action) : null;
        if (textView != null) {
            textView.setText(task != null ? task.title : null);
        }
        String str2 = this.tabType;
        if (Intrinsics.areEqual(str2, GameTaskTabFragment.Companion.getTAB_QIPAI())) {
            str = AppUtil.getString(R.string.game_task_touzhu_qipai_title);
            Intrinsics.checkExpressionValueIsNotNull(str, "AppUtil.getString(R.stri…_task_touzhu_qipai_title)");
        } else if (Intrinsics.areEqual(str2, GameTaskTabFragment.Companion.getTAB_CAIPIAO())) {
            str = AppUtil.getString(R.string.game_task_touzhu_caipiao_title);
            Intrinsics.checkExpressionValueIsNotNull(str, "AppUtil.getString(R.stri…ask_touzhu_caipiao_title)");
        } else if (Intrinsics.areEqual(str2, GameTaskTabFragment.Companion.getTAB_DIANYOU())) {
            str = AppUtil.getString(R.string.game_task_touzhu_dianyou_title);
            Intrinsics.checkExpressionValueIsNotNull(str, "AppUtil.getString(R.stri…ask_touzhu_dianyou_title)");
        } else {
            str = "";
        }
        if (textView2 != null) {
            textView2.setText(str);
        }
        if (task == null || (i = task.schedule) == 0 || (i2 = task.target) == 0) {
            if (progressBar != null) {
                progressBar.setProgress(0);
            }
        } else if (progressBar != null) {
            progressBar.setProgress((int) (((((double) i) * 1.0d) / ((double) i2)) * ((double) 100)));
        }
        if (textView3 != null) {
            Object[] objArr = new Object[1];
            objArr[0] = String.valueOf(task != null ? Integer.valueOf(task.target) : null);
            textView3.setText(AppUtil.getString(R.string.game_task_touzhu_available, objArr));
        }
        if (textView4 != null) {
            Object[] objArr2 = new Object[2];
            objArr2[0] = String.valueOf(task != null ? Integer.valueOf(task.schedule) : null);
            if (task != null) {
                num = Integer.valueOf(task.target);
            }
            objArr2[1] = String.valueOf(num);
            textView4.setText(AppUtil.getString(R.string.game_task_touzhu_progress, objArr2));
        }
        if (task == null || Intrinsics.compare(task.rewardMoney, 0) != 1) {
            if (!(task == null || Intrinsics.compare(task.rewardVip, 0) != 1 || textView5 == null)) {
                textView5.setText(AppUtil.getString(R.string.game_task_touzhu_reward_vip, Integer.valueOf(task.rewardVip)));
            }
        } else if (textView5 != null) {
            textView5.setText(AppUtil.getString(R.string.game_task_touzhu_reward_money, Integer.valueOf(task.rewardMoney)));
        }
        if (task == null || task.status != 0) {
            if (textView6 != null) {
                textView6.setText(R.string.game_task_end);
            }
            if (textView6 != null) {
                textView6.setBackgroundResource(R.drawable.common_shape_solid_corner5_disable);
                return;
            }
            return;
        }
        if (textView6 != null) {
            textView6.setText(R.string.game_task_start);
        }
        if (textView6 != null) {
            textView6.setBackgroundResource(R.drawable.common_shape_solid_corner5_coloraccent);
        }
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        super.onRecyclerItemClick(baseQuickAdapter, view, i);
        if (this.mData.get(i).status == 0) {
            Context context = this.mContext;
            if (context != null) {
                ((MainTabActivity) context).selectTab(MainTabActivity.Companion.getTAB_ITEM_GAME());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.mvp.ui.main.MainTabActivity");
        }
    }
}
