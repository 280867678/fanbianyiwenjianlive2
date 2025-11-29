package com.one.cucumber.loading;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class LoadingStatusView extends LinearLayout implements View.OnClickListener {
    private final Runnable mRetryTask;
    private final ImageView mImageView = (ImageView) findViewById(C8607R.C8610id.iv_image);
    private final TextView mTvMessage = (TextView) findViewById(C8607R.C8610id.tv_message);
    private final TextView mTvRetry = (TextView) findViewById(C8607R.C8610id.tv_retry);
    private final LottieAnimationView mAnimationView = (LottieAnimationView) findViewById(C8607R.C8610id.animation_view);

    /* loaded from: classes4.dex */
    public enum StyleMode {
        WHITE,
        BLACK
    }

    public LoadingStatusView(Context context, Runnable runnable, StyleMode styleMode) {
        super(context);
        setOrientation(1);
        setGravity(17);
        LayoutInflater.from(context).inflate(C8607R.C8611layout.view_loading_status, (ViewGroup) this, true);
        this.mRetryTask = runnable;
        if (StyleMode.BLACK == styleMode) {
            setBackgroundColor(getResources().getColor(C8607R.color.dd_short_video_bg));
        } else {
            setBackgroundColor(getResources().getColor(C8607R.color.dd_page_bg));
        }
        requestFocus();
    }

    public void setStatus(int i, int i2, int i3, boolean z, int i4) {
        boolean z2 = true;
        int i5 = 8;
        if (i == 1) {
            this.mAnimationView.setVisibility(0);
            this.mImageView.setVisibility(8);
            this.mTvRetry.setVisibility(8);
        } else if (i == 2) {
            z2 = false;
        } else if (i == 3 || i == 4) {
            this.mAnimationView.setVisibility(8);
            this.mImageView.setVisibility(0);
            this.mTvRetry.setVisibility(z ? 0 : 8);
        }
        if (i2 != -1) {
            this.mImageView.setImageResource(i2);
        }
        if (i3 != -1) {
            this.mTvMessage.setText(i3);
        }
        this.mTvRetry.setText(i4);
        this.mTvRetry.setOnClickListener(this);
        if (z2) {
            i5 = 0;
        }
        setVisibility(i5);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Runnable runnable = this.mRetryTask;
        if (runnable != null) {
            runnable.run();
        }
    }
}
