package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
public class LoadingDialog extends Dialog {
    public static final int ICON_LOADING_CENTER = 2;
    public static final int ICON_LOADING_LARGE = 3;
    public static final int ICON_LOADING_NORMAL = 1;
    private Animation anim;
    private ImageView loading;
    private int mIconLoadingType;
    private TextView mTextView;
    private String text;

    public LoadingDialog(@NonNull Context context) {
        super(context, C4053R.C4061style.Dialog_base);
        this.mIconLoadingType = 1;
    }

    public LoadingDialog(@NonNull Context context, int i) {
        super(context, C4053R.C4061style.Dialog_base_transparent);
        this.mIconLoadingType = 1;
        this.mIconLoadingType = i;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = this.mIconLoadingType;
        if (i == 1) {
            setContentView(C4053R.C4060layout.dialog_normal_loading);
        } else if (i == 2) {
            setContentView(C4053R.C4060layout.dialog_center_loading);
        } else if (i != 3) {
            setContentView(C4053R.C4060layout.dialog_loading_normal);
        } else {
            setContentView(C4053R.C4060layout.dialog_login_loading);
        }
        initView();
        rotateAnim();
    }

    public void initView() {
        this.loading = (ImageView) findViewById(C4053R.C4058id.loading);
        this.mTextView = (TextView) findViewById(C4053R.C4058id.tv_text);
        int i = this.mIconLoadingType;
        if (i == 1) {
            this.loading.setImageResource(C4053R.mipmap.common_loading_center);
        } else if (i != 3) {
            this.loading.setImageResource(C4053R.mipmap.common_loading_center);
        } else {
            this.loading.setImageResource(C4053R.mipmap.play_jiazai);
        }
        if (!TextUtils.isEmpty(this.text)) {
            this.mTextView.setVisibility(0);
            this.mTextView.setText(this.text);
            return;
        }
        this.mTextView.setVisibility(8);
    }

    public void rotateAnim() {
        this.anim = AnimationUtils.loadAnimation(getContext(), C4053R.C4054anim.dialog_rotate);
    }

    public void showDialog() {
        Animation animation;
        if (!isShowing()) {
            show();
            ImageView imageView = this.loading;
            if (imageView != null && (animation = this.anim) != null) {
                imageView.startAnimation(animation);
            }
        }
    }

    public void hiddenDialog() {
        ImageView imageView = this.loading;
        if (imageView != null) {
            imageView.clearAnimation();
        }
        if (isShowing()) {
            dismiss();
        }
    }

    public void setText(String str) {
        this.text = str;
        if (this.mTextView != null) {
            if (!TextUtils.isEmpty(str)) {
                this.mTextView.setVisibility(0);
                this.mTextView.setText(str);
                return;
            }
            this.mTextView.setVisibility(8);
        }
    }
}
