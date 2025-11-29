package co.tinode.tindroid.widgets.banner;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import co.tinode.tindroid.C1528R;
import co.tinode.tinodesdk.model.JCBannerData;
import p477jc.glide.Glide;
import p477jc.glide.RequestBuilder;
import p477jc.glide.RequestManager;
import p477jc.glide.load.resource.bitmap.CornerTransform;
import p477jc.glide.request.RequestOptions;

/* loaded from: classes2.dex */
public class LocalImageHolderView extends Holder<JCBannerData> {
    public Activity context;
    public ImageView imageView;
    public CornerTransform transformation;

    public LocalImageHolderView(Activity activity, View view) {
        super(view);
        this.context = activity;
    }

    @Override // co.tinode.tindroid.widgets.banner.Holder
    public void initView(View view) {
        this.imageView = (ImageView) view.findViewById(C1528R.C1531id.ivPost);
    }

    public void setCornerTransform(int i) {
        CornerTransform cornerTransform = new CornerTransform(this.context, i);
        this.transformation = cornerTransform;
        cornerTransform.setExceptCorner(false, false, false, false);
    }

    public void setCornerTransformTop(int i) {
        CornerTransform cornerTransform = new CornerTransform(this.context, i);
        this.transformation = cornerTransform;
        cornerTransform.setExceptCorner(false, false, true, true);
    }

    public void updateUI(JCBannerData jCBannerData) {
        RequestBuilder<Drawable> requestBuilder;
        RequestOptions requestOptions;
        Activity activity = this.context;
        if (activity != null && !activity.isFinishing()) {
            if (this.transformation != null) {
                RequestManager with = Glide.with(this.context);
                requestBuilder = with.load("" + jCBannerData.getLogo());
                requestOptions = new RequestOptions().transform(this.transformation);
            } else {
                RequestManager with2 = Glide.with(this.context);
                requestBuilder = with2.load("" + jCBannerData.getLogo());
                requestOptions = new RequestOptions();
            }
            requestBuilder.apply(requestOptions.placeholder(C1528R.C1530drawable.ui_order_logo_default).error(C1528R.C1530drawable.ui_order_logo_default)).into(this.imageView);
        }
    }
}
