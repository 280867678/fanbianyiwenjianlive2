package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.ToastParamsBean;
import com.mh.webappStart.util.CZViewUtil;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import io.reactivex.annotations.SchedulerSupport;
import java.io.File;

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
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.web_sdk_wx_toast, this, true);
        View findViewById = findViewById(R.id.rl_wrapper);
        ProgressBar progressBar = (ProgressBar) inflate.findViewById(R.id.pb_bar);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.img_icon);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_title);
        textView.setText(this.params.getTitle());
        inflate.findViewById(R.id.mask).setVisibility(this.params.isMask() ? 0 : 8);
        inflate.setClickable(this.params.isMask());
        progressBar.setVisibility(8);
        imageView.setVisibility(0);
        if (TextUtils.isEmpty(this.params.getImage())) {
            String icon = this.params.getIcon();
            int i = -1;
            int hashCode = icon.hashCode();
            if (hashCode != -1867169789) {
                if (hashCode != 3387192) {
                    if (hashCode == 336650556) {
                        if (icon.equals(PlayRecord.FLOW_TAG_LOADING)) {
                            i = 1;
                        }
                    }
                } else if (icon.equals(SchedulerSupport.NONE)) {
                    i = 2;
                }
            } else if (icon.equals("success")) {
                i = 0;
            }
            if (i == 0) {
                imageView.setImageResource(R.mipmap.icon_toast_success);
                return;
            } else if (i == 1) {
                imageView.setVisibility(8);
                progressBar.setVisibility(0);
                return;
            } else if (i == 2) {
                imageView.setVisibility(8);
                LayoutParams layoutParams = (LayoutParams) textView.getLayoutParams();
                layoutParams.setMargins(10, 10, 10, 10);
                textView.setLayoutParams(layoutParams);
                CZViewUtil.measureViewWrapWrap(findViewById);
                return;
            } else {
                return;
            }
        }
        File file = new File(this.webViewFragment.realPath(this.params.getImage()));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("toast img1 : ");
        stringBuilder.append(this.webViewFragment.realPath(this.params.getImage()));
        String str = ",file exist ";
        stringBuilder.append(str);
        stringBuilder.append(file.exists());
        String stringBuilder2 = stringBuilder.toString();
        String str2 = TAG;
        Log.e(str2, stringBuilder2);
        stringBuilder = new StringBuilder();
        stringBuilder.append("toast img2 : ");
        stringBuilder.append(file.getAbsolutePath());
        stringBuilder.append(str);
        stringBuilder.append(file.exists());
        Log.e(str2, stringBuilder.toString());
        SelectionSpec.getInstance().imageEngine.load(getContext(), imageView, this.webViewFragment.realPath(this.params.getImage()));
    }
}
