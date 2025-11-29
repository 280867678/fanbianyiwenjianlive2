package com.slzhibo.library.utils;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6134R;

/* loaded from: classes6.dex */
public class ViewCreator {
    public static ImageView createCloseSmallView(Context context) {
        ImageView imageView = new ImageView(context);
        imageView.setBackground(ContextCompat.getDrawable(context, C6134R.C6138drawable.fq_ml_local_camera_bg));
        imageView.setImageResource(C6134R.C6138drawable.fq_ic_ml_invisible);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        return imageView;
    }

    public static View createCloseBigView(Context context, String str) {
        View inflate = LayoutInflater.from(context).inflate(C6134R.C6141layout.fq_ml_one_to_one_close_camera_for_big, (ViewGroup) null);
        GlideUtils.loadImageBlur(context, (ImageView) inflate.findViewById(C6134R.C6139id.iv_user_avatar), str, C6134R.C6138drawable.fq_shape_default_cover_bg);
        return inflate;
    }
}
