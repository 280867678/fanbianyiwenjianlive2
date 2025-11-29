package com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.gen.p031mh.webapp_extensions.C1990R;
import com.gen.p031mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.p031mh.webapps.listener.IWebFragmentController;
import com.p048mh.webappStart.android_plugin_impl.beans.ToastParamsBean;
import com.p048mh.webappStart.util.CZViewUtil;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import io.reactivex.annotations.SchedulerSupport;
import java.io.File;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.view.ToastView */
/* loaded from: classes7.dex */
public class ToastView extends FrameLayout {
    private static final String TAG = "ToastView";
    private ToastParamsBean params;
    private IWebFragmentController webViewFragment;

    private void initData() {
    }

    public ToastView(@NonNull Context context) {
        this(context, null);
    }

    public ToastView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public ToastView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void init(IWebFragmentController iWebFragmentController, ToastParamsBean toastParamsBean) {
        this.webViewFragment = iWebFragmentController;
        this.params = toastParamsBean;
        initView();
        initData();
    }

    private void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C1990R.C1995layout.web_sdk_wx_toast, (ViewGroup) this, true);
        View findViewById = findViewById(C1990R.C1994id.rl_wrapper);
        ProgressBar progressBar = (ProgressBar) inflate.findViewById(C1990R.C1994id.pb_bar);
        ImageView imageView = (ImageView) inflate.findViewById(C1990R.C1994id.img_icon);
        TextView textView = (TextView) inflate.findViewById(C1990R.C1994id.tv_title);
        textView.setText(this.params.getTitle());
        inflate.findViewById(C1990R.C1994id.mask).setVisibility(this.params.isMask() ? 0 : 8);
        inflate.setClickable(this.params.isMask());
        progressBar.setVisibility(8);
        imageView.setVisibility(0);
        if (!TextUtils.isEmpty(this.params.getImage())) {
            File file = new File(this.webViewFragment.realPath(this.params.getImage()));
            Log.e(TAG, "toast img1 : " + this.webViewFragment.realPath(this.params.getImage()) + ",file exist " + file.exists());
            Log.e(TAG, "toast img2 : " + file.getAbsolutePath() + ",file exist " + file.exists());
            SelectionSpec.getInstance().imageEngine.load(getContext(), imageView, this.webViewFragment.realPath(this.params.getImage()));
            return;
        }
        String icon = this.params.getIcon();
        char c = 65535;
        int hashCode = icon.hashCode();
        if (hashCode != -1867169789) {
            if (hashCode != 3387192) {
                if (hashCode == 336650556 && icon.equals(PlayRecord.FLOW_TAG_LOADING)) {
                    c = 1;
                }
            } else if (icon.equals(SchedulerSupport.NONE)) {
                c = 2;
            }
        } else if (icon.equals("success")) {
            c = 0;
        }
        if (c == 0) {
            imageView.setImageResource(C1990R.mipmap.icon_toast_success);
        } else if (c == 1) {
            imageView.setVisibility(8);
            progressBar.setVisibility(0);
        } else if (c == 2) {
            imageView.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
            layoutParams.setMargins(10, 10, 10, 10);
            textView.setLayoutParams(layoutParams);
            CZViewUtil.measureViewWrapWrap(findViewById);
        }
    }
}
