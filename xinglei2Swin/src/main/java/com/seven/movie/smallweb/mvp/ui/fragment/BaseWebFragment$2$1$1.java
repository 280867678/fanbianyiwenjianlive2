package com.seven.movie.smallweb.mvp.ui.fragment;

import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alipay.sdk.util.l;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.seven.movie.commonres.utils.BitmapUtil;
import com.seven.movie.smallweb.mvp.ui.fragment.BaseWebFragment$2.AnonymousClass1;
import java.util.HashMap;

class BaseWebFragment$2$1$1 extends SimpleTarget<Drawable> {
    final /* synthetic */ AnonymousClass1 this$2;

    BaseWebFragment$2$1$1(AnonymousClass1 anonymousClass1) {
        this.this$2 = anonymousClass1;
    }

    public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
        drawable = BitmapUtil.getImgBase64(BitmapUtil.drawableToBitmap(drawable));
        transition = new HashMap();
        transition.put("code", Integer.valueOf(0));
        transition.put("data", drawable);
        transition.put("mime-type", "image/png");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("result:");
        stringBuilder.append(drawable);
        Log.e(l.c, stringBuilder.toString());
        this.this$2.this$1.val$pluginCallback.response(transition);
    }
}
