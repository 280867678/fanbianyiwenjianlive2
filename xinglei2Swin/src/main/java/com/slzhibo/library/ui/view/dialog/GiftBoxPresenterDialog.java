package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.GlideUtils;

public class GiftBoxPresenterDialog extends BaseDialogFragment {
    private static final String AVATAR = "avatar";
    private static final String NAME = "name";

    public static GiftBoxPresenterDialog newInstance(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(AVATAR, str);
        bundle.putString("name", str2);
        str = new GiftBoxPresenterDialog();
        str.setArguments(bundle);
        return str;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_giftbox_avatar;
    }

    public void initView(View view) {
        ImageView imageView = (ImageView) view.findViewById(R.id.iv_avatar);
        ((TextView) view.findViewById(R.id.tv_name)).setText(getArgumentsString("name"));
        view.findViewById(R.id.iv_finish).setOnClickListener(new -$$Lambda$GiftBoxPresenterDialog$i-kAH6cX9IfdtxomaAEIubxGUNA());
        GlideUtils.loadAvatar(this.mContext, imageView, getArgumentsString(AVATAR), 6, ContextCompat.getColor(this.mContext, R.color.fq_colorWhite));
    }

    public /* synthetic */ void lambda$initView$0$GiftBoxPresenterDialog(View view) {
        dismiss();
    }
}
