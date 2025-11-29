package com.slzhibo.library.ui.view.dialog.alert;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.download.ResHotLoadManager;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.SvgaUtils;

public class ComposeSuccessDialog extends BaseDialogFragment implements OnClickListener {
    private static final String URL_KEY = "CODE_KEY";
    private ImageView ivGiftIcon;
    private SVGAImageView svLuckAnim;
    private SVGAParser svgaParser;
    private ImageView tvText;

    public double getWidthScale() {
        return 0.8d;
    }

    public static ComposeSuccessDialog newInstance(String str) {
        Bundle bundle = new Bundle();
        Fragment composeSuccessDialog = new ComposeSuccessDialog();
        bundle.putString("CODE_KEY", str);
        composeSuccessDialog.setArguments(bundle);
        return composeSuccessDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_compose_suc_tips;
    }

    public void initView(View view) {
        Object string = getArguments().getString("CODE_KEY");
        this.svLuckAnim = (SVGAImageView) view.findViewById(R.id.iv_svga);
        this.svgaParser = new SVGAParser(getContext());
        this.ivGiftIcon = (ImageView) view.findViewById(R.id.iv_gift_icon);
        this.tvText = (ImageView) view.findViewById(R.id.iv_text);
        if (!TextUtils.isEmpty(string)) {
            loadAnim();
            GlideUtils.loadImage(getContext(), this.ivGiftIcon, string);
        }
        view.findViewById(R.id.tv_start).setOnClickListener(this);
    }

    public void onClick(View view) {
        dismiss();
    }

    private void loadAnim() {
        SvgaUtils.playHotLoadRes(ResHotLoadManager.getInstance().getResHotLoadPath(ResHotLoadManager.COMPOSE_ANIM_RES), this.svLuckAnim, this.svgaParser);
    }

    public void onDetach() {
        super.onDetach();
        SVGAImageView sVGAImageView = this.svLuckAnim;
        if (sVGAImageView != null) {
            sVGAImageView.stopAnimation(true);
        }
    }
}
