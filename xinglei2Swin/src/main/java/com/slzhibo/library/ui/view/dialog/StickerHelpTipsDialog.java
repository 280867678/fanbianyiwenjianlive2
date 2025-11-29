package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType;

public class StickerHelpTipsDialog extends BaseDialogFragment {
    public double getHeightScale() {
        return 0.8d;
    }

    public double getWidthScale() {
        return 0.8d;
    }

    public static StickerHelpTipsDialog newInstance() {
        Bundle bundle = new Bundle();
        Fragment stickerHelpTipsDialog = new StickerHelpTipsDialog();
        stickerHelpTipsDialog.setArguments(bundle);
        return stickerHelpTipsDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_sticker_help_tips;
    }

    public void initView(View view) {
        ImageView imageView = (ImageView) view.findViewById(R.id.iv_see_img);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.iv_add_img);
        ImageView imageView3 = (ImageView) view.findViewById(R.id.iv_move_img);
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) view.findViewById(R.id.iv_save_img), R.drawable.fq_ic_sticker_help_1, 6, CornerType.ALL);
        GlideUtils.loadRoundCornersImage(this.mContext, imageView, R.drawable.fq_ic_sticker_help_2, 6, CornerType.ALL);
        GlideUtils.loadRoundCornersImage(this.mContext, imageView2, R.drawable.fq_ic_sticker_help_3, 6, CornerType.ALL);
        GlideUtils.loadRoundCornersImage(this.mContext, imageView3, R.drawable.fq_ic_sticker_help_4, 6, CornerType.ALL);
        view.setOnClickListener(new -$$Lambda$StickerHelpTipsDialog$q4mpXKzxdViojjwYNejRZnq-qYE());
    }

    public /* synthetic */ void lambda$initView$0$StickerHelpTipsDialog(View view) {
        dismiss();
    }
}
