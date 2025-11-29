package com.gen.mh.webapp_extensions.unity;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import com.gen.mh.webapps.utils.Utils;
import com.mh.webappStart.android_plugin_impl.callback.CommonCallBack;

class StyleManager$8$1$1 implements CommonCallBack<Drawable> {
    final /* synthetic */ StyleManager$8$1 this$2;
    final /* synthetic */ int val$finalI;
    final /* synthetic */ ImageView val$imageView;
    final /* synthetic */ TextView val$textView;

    StyleManager$8$1$1(StyleManager$8$1 styleManager$8$1, int i, ImageView imageView, TextView textView) {
        this.this$2 = styleManager$8$1;
        this.val$finalI = i;
        this.val$imageView = imageView;
        this.val$textView = textView;
    }

    public void onResult(Drawable drawable) {
        if (this.val$finalI == 0) {
            this.val$imageView.setImageDrawable(Utils.tintDrawable(drawable, ColorStateList.valueOf(this.this$2.this$1.this$0.selectedColor)));
            this.val$textView.setTextColor(this.this$2.this$1.this$0.selectedColor);
            return;
        }
        this.val$imageView.setImageDrawable(Utils.tintDrawable(drawable, ColorStateList.valueOf(this.this$2.this$1.this$0.color)));
        this.val$textView.setTextColor(this.this$2.this$1.this$0.color);
    }

    public void onFailure(Exception exception) {
        exception.printStackTrace();
    }
}
