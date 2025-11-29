package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.user.C5749R;

/* renamed from: com.seven.movie.user.mvp.ui.activity.ModifyNickNameActivity_ViewBinding */
/* loaded from: classes6.dex */
public class ModifyNickNameActivity_ViewBinding implements Unbinder {
    private ModifyNickNameActivity target;
    private View view7f0b01ba;

    @UiThread
    public ModifyNickNameActivity_ViewBinding(ModifyNickNameActivity modifyNickNameActivity) {
        this(modifyNickNameActivity, modifyNickNameActivity.getWindow().getDecorView());
    }

    @UiThread
    public ModifyNickNameActivity_ViewBinding(final ModifyNickNameActivity modifyNickNameActivity, View view) {
        this.target = modifyNickNameActivity;
        modifyNickNameActivity.tvNickname = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_nickname, "field 'tvNickname'", TextView.class);
        modifyNickNameActivity.etNickname = (EditText) Utils.findRequiredViewAsType(view, C5749R.C5754id.et_nickname, "field 'etNickname'", EditText.class);
        View findRequiredView = Utils.findRequiredView(view, C5749R.C5754id.iv_clear_info, "field 'ivClearInfo' and method 'onClick'");
        modifyNickNameActivity.ivClearInfo = (ImageView) Utils.castView(findRequiredView, C5749R.C5754id.iv_clear_info, "field 'ivClearInfo'", ImageView.class);
        this.view7f0b01ba = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ModifyNickNameActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                modifyNickNameActivity.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ModifyNickNameActivity modifyNickNameActivity = this.target;
        if (modifyNickNameActivity != null) {
            this.target = null;
            modifyNickNameActivity.tvNickname = null;
            modifyNickNameActivity.etNickname = null;
            modifyNickNameActivity.ivClearInfo = null;
            this.view7f0b01ba.setOnClickListener(null);
            this.view7f0b01ba = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
