package com.taihua.hud;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.content.ContextCompat;
import android.support.v4.graphics.drawable.DrawableCompat;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.taihua.hud.KProgressHUD;

public class HUD {
    private Activity context;
    private DialogInterface.OnDismissListener dismissListener;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private KProgressHUD kProgressHUD;

    public HUD(Activity activity) {
        this.context = activity;
    }

    public void setDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.dismissListener = onDismissListener;
    }

    public void onDestroy() {
        KProgressHUD kProgressHUD2 = this.kProgressHUD;
        if (kProgressHUD2 != null) {
            kProgressHUD2.onDestroy();
            hide();
        }
    }

    public void hide() {
        if (this.kProgressHUD != null) {
            this.handler.removeCallbacksAndMessages(null);
            this.kProgressHUD.dismiss();
            this.kProgressHUD = null;
        }
    }

    public void hideDelay(int i) {
        if (this.handler.getLooper() == Looper.getMainLooper()) {
            this.handler.postDelayed(new Runnable() {
                /* class com.taihua.hud.HUD.AnonymousClass1 */

                public void run() {
                    HUD.this.hide();
                }
            }, (long) i);
        }
    }

    public void hideDelayDefault() {
        hideDelay(HUDConfig.duration);
    }

    public HUD spinner(String str) {
        if (this.kProgressHUD == null) {
            this.kProgressHUD = KProgressHUD.create(this.context).setTintColor(HUDConfig.tintColor).setGraceTime(HUDConfig.graceTime).setMinShowTime(HUDConfig.minShowTime);
            configHUD(this.kProgressHUD);
            this.kProgressHUD.show();
        }
        this.kProgressHUD.setStyle(KProgressHUD.Style.SPIN_INDETERMINATE);
        if (!TextUtils.isEmpty(str)) {
            this.kProgressHUD.setLabel(str, HUDConfig.tintColor);
        } else {
            this.kProgressHUD.setLabel(null);
        }
        return this;
    }

    public HUD text(String str) {
        if (this.kProgressHUD == null) {
            this.kProgressHUD = KProgressHUD.create(this.context);
            configHUD(this.kProgressHUD);
            this.kProgressHUD.show();
        }
        TextView textView = new TextView(this.context);
        textView.setTextColor(HUDConfig.tintColor);
        textView.setTextSize(2, 16.0f);
        textView.setText(str);
        this.kProgressHUD.setCustomView(textView);
        this.kProgressHUD.setLabel(null);
        return this;
    }

    public HUD info(String str) {
        if (this.kProgressHUD == null) {
            this.kProgressHUD = KProgressHUD.create(this.context);
            configHUD(this.kProgressHUD);
            this.kProgressHUD.show();
        }
        ImageView imageView = new ImageView(this.context);
        Drawable drawable = ContextCompat.getDrawable(this.context, R.drawable.hud_info);
        DrawableCompat.setTint(drawable, HUDConfig.tintColor);
        imageView.setBackground(drawable);
        this.kProgressHUD.setCustomView(imageView);
        this.kProgressHUD.setLabel(str, HUDConfig.tintColor);
        return this;
    }

    public HUD done(String str) {
        if (this.kProgressHUD == null) {
            this.kProgressHUD = KProgressHUD.create(this.context);
            configHUD(this.kProgressHUD);
            this.kProgressHUD.show();
        }
        ImageView imageView = new ImageView(this.context);
        Drawable drawable = ContextCompat.getDrawable(this.context, R.drawable.hud_done);
        DrawableCompat.setTint(drawable, HUDConfig.tintColor);
        imageView.setBackground(drawable);
        this.kProgressHUD.setCustomView(imageView);
        this.kProgressHUD.setLabel(str, HUDConfig.tintColor);
        return this;
    }

    public HUD error(String str) {
        if (this.kProgressHUD == null) {
            this.kProgressHUD = KProgressHUD.create(this.context);
            configHUD(this.kProgressHUD);
            this.kProgressHUD.show();
        }
        ImageView imageView = new ImageView(this.context);
        Drawable drawable = ContextCompat.getDrawable(this.context, R.drawable.hud_error);
        DrawableCompat.setTint(drawable, HUDConfig.tintColor);
        imageView.setBackground(drawable);
        this.kProgressHUD.setCustomView(imageView);
        this.kProgressHUD.setLabel(str, HUDConfig.tintColor);
        return this;
    }

    private void configHUD(KProgressHUD kProgressHUD2) {
        kProgressHUD2.setCornerRadius(HUDConfig.cornerRadius);
        kProgressHUD2.setBackgroundColor(HUDConfig.backgroundColor);
        kProgressHUD2.setOnDismissListener(new DialogInterface.OnDismissListener() {
            /* class com.taihua.hud.HUD.AnonymousClass2 */

            public void onDismiss(DialogInterface dialogInterface) {
                if (HUD.this.dismissListener != null) {
                    HUD.this.dismissListener.onDismiss(dialogInterface);
                }
                HUD.this.hide();
            }
        });
    }
}
