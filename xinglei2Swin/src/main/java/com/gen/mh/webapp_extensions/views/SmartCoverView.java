package com.gen.mh.webapp_extensions.views;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.RelativeLayout.LayoutParams;
import com.gen.mh.webapp_extensions.listener.CoverOperationListener;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.mh.webapp_extensions.views.ICover.-CC;
import com.gen.mh.webapps.listener.AppResponse.LoadingImgBean;
import com.gen.mh.webapps.utils.Utils;
import com.mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import java.io.File;
import java.util.Map;

public class SmartCoverView extends RelativeLayout implements ICover {
    ImageView closeButton;
    CoverOperationListener coverOperationListener;
    ImageLoadingView loadingView;

    public static int transXY(float f, int i) {
        return (int) (f * ((float) i));
    }

    public /* synthetic */ void loadFail(String str) {
        -CC.$default$loadFail(this, str);
    }

    public /* synthetic */ void loadProcess(SpannableString spannableString) {
        -CC.$default$loadProcess(this, spannableString);
    }

    public /* synthetic */ void onReady() {
        -CC.$default$onReady(this);
    }

    public void onRotateLandscape() {
    }

    public /* synthetic */ void onUpdate() {
        -CC.$default$onUpdate(this);
    }

    public View provideView() {
        return this;
    }

    public /* synthetic */ void setIconFile(File file) {
        -CC.$default$setIconFile(this, file);
    }

    public /* synthetic */ void setIconUrl(String str) {
        -CC.$default$setIconUrl(this, str);
    }

    public /* synthetic */ void setTitle(String str) {
        -CC.$default$setTitle(this, str);
    }

    public /* synthetic */ void setWAppIconShow(boolean z) {
        -CC.$default$setWAppIconShow(this, z);
    }

    private SmartCoverView(Context context) {
        super(context);
    }

    public void setCoverOperationListener(CoverOperationListener coverOperationListener) {
        this.coverOperationListener = coverOperationListener;
    }

    public void loadingRelease() {
        this.loadingView.onRelease();
    }

    public void loadingStop() {
        this.loadingView.onStop();
    }

    public void setCloseBtnShow(boolean z) {
        ImageView imageView = this.closeButton;
        if (imageView != null) {
            imageView.setVisibility(z ? false : true);
        }
    }

    public void startLoading() {
        View view = this.loadingView;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public static ICover create(Activity activity, Map map, CoverOperationListener coverOperationListener) {
        String str;
        Object smartCoverView = new SmartCoverView(activity);
        smartCoverView.setLayoutParams(new LayoutParams(-1, -1));
        smartCoverView.setCoverOperationListener(coverOperationListener);
        float min = ((float) Math.min(Utils.getDisplayMetrics(activity).widthPixels, Utils.getDisplayMetrics(activity).heightPixels)) / 750.0f;
        String str2 = "spinFrame";
        boolean containsKey = map.containsKey(str2);
        String str3 = Utils.DECODE_END;
        String str4 = "y";
        String str5 = "x";
        String str6 = "height";
        String str7 = "width";
        if (containsKey) {
            str = "spin";
            if (map.containsKey(str)) {
                final LoadingImgBean loadingImgBean = new LoadingImgBean();
                loadingImgBean.imgPath = (String) ((Map) map.get(str)).get("url");
                loadingImgBean.cropWidth = ((Number) ((Map) map.get(str)).get("cropWidth")).intValue();
                loadingImgBean.cropHeight = ((Number) ((Map) map.get(str)).get("cropHeight")).intValue();
                loadingImgBean.spriteCount = ((Number) ((Map) map.get(str)).get("spriteCount")).intValue();
                loadingImgBean.spriteFps = Float.valueOf(1.0f / ((Number) ((Map) map.get(str)).get("interval")).floatValue()).intValue();
                final View imageLoadingView = new ImageLoadingView(activity);
                int transXY = transXY(min, ((Number) ((Map) map.get(str2)).get(str7)).intValue());
                int transXY2 = transXY(min, ((Number) ((Map) map.get(str2)).get(str6)).intValue());
                imageLoadingView.setX((float) checkX(activity, transXY(min, ((Number) ((Map) map.get(str2)).get(str5)).intValue())));
                imageLoadingView.setY((float) checkY(activity, transXY(min, ((Number) ((Map) map.get(str2)).get(str4)).intValue())));
                smartCoverView.addView(imageLoadingView, new LayoutParams(transXY, transXY2));
                smartCoverView.setLoadingView(imageLoadingView);
                SelectionSpec.getInstance().imageEngine.download(activity, loadingImgBean.imgPath, new CommonCallBack<File>() {
                    public void onResult(File file) {
                        View view = imageLoadingView;
                        if (view != null) {
                            view.post(new -$$Lambda$SmartCoverView$1$U2KhO5rt9bGVk9l9a8D6-nOfrxg(view, file, loadingImgBean));
                        }
                    }

                    public void onFailure(Exception exception) {
                        exception.printStackTrace();
                    }
                }, loadingImgBean.imgPath.endsWith(str3));
            }
        }
        str2 = "close";
        if (map.containsKey(str2)) {
            str = "closeFrame";
            if (map.containsKey(str)) {
                View imageView = new ImageView(activity);
                int transXY3 = transXY(min, ((Number) ((Map) map.get(str)).get(str7)).intValue());
                int transXY4 = transXY(min, ((Number) ((Map) map.get(str)).get(str6)).intValue());
                imageView.setX((float) checkX(activity, transXY(min, ((Number) ((Map) map.get(str)).get(str5)).intValue())));
                imageView.setY((float) checkY(activity, transXY(min, ((Number) ((Map) map.get(str)).get(str4)).intValue())));
                String str8 = (String) map.get(str2);
                if (str8 != null) {
                    SelectionSpec.getInstance().imageEngine.load(activity, imageView, str8, str8.endsWith(str3));
                }
                activity = new LayoutParams(transXY3, transXY4);
                imageView.setOnClickListener(new SmartCoverView$2(coverOperationListener));
                smartCoverView.setCloseButton(imageView);
                smartCoverView.addView(imageView, activity);
            }
        }
        return smartCoverView;
    }

    private static int getWidth(Activity activity) {
        int i = Utils.getDisplayMetrics(activity).widthPixels;
        int i2 = Utils.getDisplayMetrics(activity).heightPixels;
        if (isLand(activity) != null) {
            return Math.max(i, i2);
        }
        return Math.min(i, i2);
    }

    private static int getHeight(Activity activity) {
        int i = Utils.getDisplayMetrics(activity).widthPixels;
        int i2 = Utils.getDisplayMetrics(activity).heightPixels;
        if (isLand(activity) != null) {
            return Math.min(i, i2);
        }
        return Math.max(i, i2);
    }

    private static boolean isLand(Activity activity) {
        return activity.getRequestedOrientation() == null ? true : null;
    }

    private static int checkX(Activity activity, int i) {
        float f = (float) i;
        if (f < Utils.d2p(activity, 40)) {
            return (int) Utils.d2p(activity, 40);
        }
        return f > ((float) getWidth(activity)) - Utils.d2p(activity, 40) ? (int) (((float) getWidth(activity)) - Utils.d2p(activity, 40)) : i;
    }

    private static int checkY(Activity activity, int i) {
        float f = (float) i;
        if (f < Utils.d2p(activity, 40)) {
            return (int) Utils.d2p(activity, 40);
        }
        return f > ((float) getHeight(activity)) - Utils.d2p(activity, 40) ? (int) (((float) Utils.getDisplayMetrics(activity).heightPixels) - Utils.d2p(activity, 40)) : i;
    }

    private void setLoadingView(ImageLoadingView imageLoadingView) {
        this.loadingView = imageLoadingView;
    }

    private void setCloseButton(ImageView imageView) {
        this.closeButton = imageView;
    }
}
