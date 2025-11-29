package com.one.cucumber.net;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.utils.C10624ag;
import com.success.wtsecret.wtsecret.C12050n;
import org.xutils.C21620x;
import org.xutils.ImageManager;
import org.xutils.common.Callback;
import org.xutils.image.ImageOptions;
import org.xutils.p603ex.HttpException;

/* loaded from: classes4.dex */
public class CucumberImageCallback implements Callback.CommonCallback<Drawable> {
    private ImageOptions imageOptions;
    private ImageView imageView;
    private int server;
    private String url;

    @Override // org.xutils.common.Callback.CommonCallback
    public void onCancelled(Callback.CancelledException cancelledException) {
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onFinished() {
    }

    public void onSuccess(Drawable drawable) {
    }

    public CucumberImageCallback(ImageView imageView, int i, String str, ImageOptions imageOptions) {
        this.imageView = imageView;
        this.server = i;
        this.url = str;
        this.imageOptions = imageOptions;
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onError(Throwable th, boolean z) {
        if (th instanceof HttpException) {
            ((HttpException) th).getCode();
        }
        long currentTimeMillis = System.currentTimeMillis();
        C10624ag.m36653d("zzzzzzzzz", C8915i.m41417a(this.server) + this.url + "?time=" + currentTimeMillis);
        ImageManager image = C21620x.image();
        ImageView imageView = this.imageView;
        image.bind(imageView, C8915i.m41417a(this.server) + this.url + "?time=" + currentTimeMillis, this.imageOptions);
        C12050n.m31511d(this.server);
    }
}
