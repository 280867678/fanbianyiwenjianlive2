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
import com.seven.movie.commonres.R$anim;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonres.R$style;

public class LoadingDialog extends Dialog {
    public static final int ICON_LOADING_CENTER = 2;
    public static final int ICON_LOADING_LARGE = 3;
    public static final int ICON_LOADING_NORMAL = 1;
    private Animation anim;
    private ImageView loading;
    private int mIconLoadingType = 1;
    private TextView mTextView;
    private String text;

    public LoadingDialog(@NonNull Context context) {
        super(context, R$style.Dialog_base);
    }

    public LoadingDialog(@NonNull Context context, int i) {
        super(context, R$style.Dialog_base_transparent);
        this.mIconLoadingType = i;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        bundle = this.mIconLoadingType;
        if (bundle == 1) {
            setContentView(R$layout.dialog_normal_loading);
        } else if (bundle == 2) {
            setContentView(R$layout.dialog_center_loading);
        } else if (bundle != 3) {
            setContentView(R$layout.dialog_loading_normal);
        } else {
            setContentView(R$layout.dialog_login_loading);
        }
        initView();
        rotateAnim();
    }

    public void initView() {
        this.loading = (ImageView) findViewById(R$id.loading);
        this.mTextView = (TextView) findViewById(R$id.tv_text);
        int i = this.mIconLoadingType;
        if (i == 1) {
            this.loading.setImageResource(R$mipmap.common_loading_center);
        } else if (i != 3) {
            this.loading.setImageResource(R$mipmap.common_loading_center);
        } else {
            this.loading.setImageResource(R$mipmap.play_jiazai);
        }
        if (TextUtils.isEmpty(this.text)) {
            this.mTextView.setVisibility(8);
            return;
        }
        this.mTextView.setVisibility(0);
        this.mTextView.setText(this.text);
    }

    public void rotateAnim() {
        this.anim = AnimationUtils.loadAnimation(getContext(), R$anim.dialog_rotate);
    }

    public void showDialog() {
        if (!isShowing()) {
            show();
            ImageView imageView = this.loading;
            if (imageView != null) {
                Animation animation = this.anim;
                if (animation != null) {
                    imageView.startAnimation(animation);
                }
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
            if (TextUtils.isEmpty(str)) {
                this.mTextView.setVisibility(8);
            } else {
                this.mTextView.setVisibility(0);
                this.mTextView.setText(str);
            }
        }
    }
}
