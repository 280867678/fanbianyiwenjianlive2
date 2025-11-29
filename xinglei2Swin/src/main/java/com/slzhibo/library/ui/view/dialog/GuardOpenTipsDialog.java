package com.slzhibo.library.ui.view.dialog;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog.OnOpenGuardCallbackListener;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.AppUtils;

public class GuardOpenTipsDialog extends BaseDialogFragment {
    private static final String SER_ITEM = "serItem";
    private static final String TIP_KEY = "TIP_KEY";
    public static final int TYPE_CONTINUE_OPEN = 13;
    public static final int TYPE_COVER_OPEN = 15;
    public static final int TYPE_NOW_OPEN = 12;
    public static final int TYPE_NO_OPEN = 14;
    public static final int TYPE_ROOM_OPEN = 11;
    private GuardItemEntity guardItem;
    private OnClickListener openClickListener;
    private OnOpenGuardCallbackListener openGuardCallbackListener;

    public double getWidthScale() {
        return 0.7d;
    }

    private void setOpenClickListener(OnClickListener onClickListener) {
        this.openClickListener = onClickListener;
    }

    public static GuardOpenTipsDialog newInstance(int i, GuardItemEntity guardItemEntity, OnOpenGuardCallbackListener onOpenGuardCallbackListener) {
        Fragment guardOpenTipsDialog = new GuardOpenTipsDialog();
        Bundle bundle = new Bundle();
        bundle.putInt(TIP_KEY, i);
        bundle.putParcelable(SER_ITEM, guardItemEntity);
        guardOpenTipsDialog.setArguments(bundle);
        guardOpenTipsDialog.setOpenGuardCallbackListener(onOpenGuardCallbackListener);
        return guardOpenTipsDialog;
    }

    public static GuardOpenTipsDialog newInstance(int i, GuardItemEntity guardItemEntity, OnClickListener onClickListener) {
        Fragment guardOpenTipsDialog = new GuardOpenTipsDialog();
        Bundle bundle = new Bundle();
        bundle.putInt(TIP_KEY, i);
        bundle.putParcelable(SER_ITEM, guardItemEntity);
        guardOpenTipsDialog.setOpenClickListener(onClickListener);
        guardOpenTipsDialog.setArguments(bundle);
        return guardOpenTipsDialog;
    }

    public static GuardOpenTipsDialog newInstance(int i) {
        Fragment guardOpenTipsDialog = new GuardOpenTipsDialog();
        Bundle bundle = new Bundle();
        bundle.putInt(TIP_KEY, i);
        guardOpenTipsDialog.setArguments(bundle);
        return guardOpenTipsDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_open_guard_tips;
    }

    public void initView(View view) {
        View view2 = view;
        Bundle arguments = getArguments();
        String str = SER_ITEM;
        this.guardItem = (GuardItemEntity) arguments.getParcelable(str);
        TextView textView = (TextView) view2.findViewById(R.id.tv_cancel);
        TextView textView2 = (TextView) view2.findViewById(R.id.tv_sure);
        TextView textView3 = (TextView) view2.findViewById(R.id.tv_content);
        TextView textView4 = (TextView) view2.findViewById(R.id.tv_tips);
        TextView textView5 = (TextView) view2.findViewById(R.id.tv_open_room);
        LinearLayout linearLayout = (LinearLayout) view2.findViewById(R.id.ll_btn_bg);
        ImageView imageView = (ImageView) view2.findViewById(R.id.iv_bg);
        RelativeLayout relativeLayout = (RelativeLayout) view2.findViewById(R.id.rl_root);
        view2 = view2.findViewById(R.id.ib_close);
        textView3.setTextColor(Color.parseColor("#494949"));
        switch (getArgumentsInt(TIP_KEY)) {
            case 11:
                view2.setVisibility(0);
                imageView.setBackground(ContextCompat.getDrawable(r0.mContext, R.drawable.fq_ic_nobility_dialog_bg_ktsh));
                relativeLayout.setBackground(ContextCompat.getDrawable(r0.mContext, R.drawable.fq_shape_bottom_corners_white_bg_2));
                imageView.setVisibility(0);
                textView4.setVisibility(8);
                textView3.setTextColor(Color.parseColor("#559CF1"));
                textView3.setText(R.string.fq_guard_open_room_tips2);
                textView3.setVisibility(0);
                textView5.setVisibility(0);
                linearLayout.setVisibility(4);
                break;
            case 12:
                textView4.setVisibility(8);
                textView.setVisibility(0);
                textView5.setVisibility(8);
                linearLayout.setVisibility(0);
                if (((GuardItemEntity) getArguments().getParcelable(str)) != null) {
                    textView3.setText(Html.fromHtml(r0.mContext.getString(R.string.fq_guard_open_dialog_tips, new Object[]{r3.anchorName, AppUtils.formatDisplayPrice(r3.price, false), r3.name})));
                    break;
                }
                break;
            case 13:
                textView4.setVisibility(0);
                textView.setVisibility(0);
                textView5.setVisibility(4);
                linearLayout.setVisibility(0);
                textView4.setText(R.string.fq_guard_continue_open_tips);
                if (((GuardItemEntity) getArguments().getParcelable(str)) != null) {
                    textView3.setText(Html.fromHtml(r0.mContext.getString(R.string.fq_guard_open_dialog_tips, new Object[]{r3.anchorName, AppUtils.formatDisplayPrice(r3.price, false), r3.name})));
                    break;
                }
                break;
            case 14:
                textView4.setVisibility(4);
                textView.setVisibility(8);
                linearLayout.setVisibility(0);
                textView5.setVisibility(4);
                textView2.setText(R.string.fq_know);
                textView3.setText(R.string.fq_guard_no_open_tips);
                break;
            case 15:
                textView4.setVisibility(0);
                textView.setVisibility(0);
                textView5.setVisibility(4);
                linearLayout.setVisibility(0);
                textView4.setText(R.string.fq_guard_cover_open_tips);
                if (((GuardItemEntity) getArguments().getParcelable(str)) != null) {
                    textView3.setText(Html.fromHtml(r0.mContext.getString(R.string.fq_guard_open_dialog_tips, new Object[]{r3.anchorName, AppUtils.formatDisplayPrice(r3.price, false), r3.name})));
                    break;
                }
                break;
            default:
                return;
        }
        textView.setOnClickListener(new -$$Lambda$GuardOpenTipsDialog$FC4knXaPMFvROQNvW-8V8D7xPJk(r0));
        textView2.setOnClickListener(new -$$Lambda$GuardOpenTipsDialog$tIcRU4WofptxIXXm1EsU0-J-XjE(r0));
        textView5.setOnClickListener(new -$$Lambda$GuardOpenTipsDialog$OSzwY5LmB1FFXfAbPmjfmpkmBCI(r0));
        view2.setOnClickListener(new -$$Lambda$GuardOpenTipsDialog$MtTrJH97sgq78UfWB4xvsOWGLvc(r0));
    }

    public /* synthetic */ void lambda$initView$0$GuardOpenTipsDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$GuardOpenTipsDialog(View view) {
        dismiss();
        OnClickListener onClickListener = this.openClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initView$2$GuardOpenTipsDialog(View view) {
        dismiss();
        if (AppUtils.isEnableGuard() == null) {
            showToast(getString(R.string.fq_guard_model_close));
        } else {
            GuardOpenContentDialog.newInstance(this.guardItem, this.openGuardCallbackListener).show(getFragmentManager());
        }
    }

    public /* synthetic */ void lambda$initView$3$GuardOpenTipsDialog(View view) {
        dismiss();
    }

    private void setOpenGuardCallbackListener(OnOpenGuardCallbackListener onOpenGuardCallbackListener) {
        this.openGuardCallbackListener = onOpenGuardCallbackListener;
    }
}
