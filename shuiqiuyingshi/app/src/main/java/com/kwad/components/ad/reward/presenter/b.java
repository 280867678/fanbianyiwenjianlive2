package com.kwad.components.ad.reward.presenter;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.ImageLoaderProxy;
import com.kwad.sdk.core.imageloader.core.DisplayImageOptionsCompat;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener;
import com.kwad.sdk.core.imageloader.utils.BlurUtils;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ae;
import java.io.InputStream;

/* loaded from: classes6.dex */
public class b extends a {

    /* renamed from: b  reason: collision with root package name */
    private ImageView f2120b;
    private AdInfo c;

    public b(AdInfo adInfo) {
        this.c = adInfo;
    }

    public static void a(ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ImageLoaderProxy.INSTANCE.load(KsAdSDKImpl.get().getContext(), str, imageView, new DisplayImageOptionsCompat.Builder().setBlurRadius(50).build(), new SimpleImageLoadingListener() { // from class: com.kwad.components.ad.reward.presenter.b.1
            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final boolean onDecode(String str2, InputStream inputStream, DecodedResult decodedResult) {
                decodedResult.mBitmap = BlurUtils.stackBlur(BitmapFactory.decodeStream(inputStream), 50, false);
                return true;
            }

            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final void onLoadingComplete(String str2, View view, DecodedResult decodedResult) {
            }
        });
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        AdTemplate adTemplate = this.f2092a.g;
        if (adTemplate.adInfoList.size() > 0) {
            String k = com.kwad.sdk.core.response.a.a.k(adTemplate.adInfoList.get(0));
            this.f2120b.setVisibility(e());
            a(this.f2120b, k);
        }
    }

    protected int d() {
        return R.id.ksad_blur_video_cover;
    }

    protected int e() {
        Context u = u();
        if (!com.kwad.components.ad.reward.l.b(this.f2092a.g) || ae.e(u)) {
            if (com.kwad.components.ad.reward.l.a(this.f2092a.g) && !ae.e(u)) {
                return 0;
            }
            if (com.kwad.sdk.core.response.a.d.w(this.f2092a.g) && !ae.e(u)) {
                return 0;
            }
            return (com.kwad.sdk.core.response.a.a.ar(this.c) || com.kwad.components.ad.reward.kwai.b.d(this.c) || !com.kwad.sdk.core.response.a.b.n(this.c)) ? 8 : 0;
        }
        return 0;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f2120b = (ImageView) b(d());
    }
}
