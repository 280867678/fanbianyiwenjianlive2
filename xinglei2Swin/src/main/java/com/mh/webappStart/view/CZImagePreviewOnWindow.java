package com.mh.webappStart.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.adapter.ImagePager;
import com.mh.webappStart.android_plugin_impl.beans.PreviewImageParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.PreviewImageOnWindowImpl$WindowViewController;
import com.mh.webappStart.util.MainHandler;
import com.mh.webappStart.view.MyClickListener.MyClickCallBack;
import java.util.List;

public class CZImagePreviewOnWindow extends FrameLayout implements MyClickCallBack {
    private int curPosition;
    private int imageCount;
    private ImagePager mypagerAdapter;
    private PreviewImageParamsBean previewImageParamsBean;
    private TextView tv_indicator;
    private ViewPager viewpager;
    private IWebFragmentController webViewFragment;
    private PreviewImageOnWindowImpl$WindowViewController windowViewController;

    public CZImagePreviewOnWindow(@NonNull Context context) {
        this(context, null);
    }

    public CZImagePreviewOnWindow(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public CZImagePreviewOnWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.previewImageParamsBean = null;
        this.imageCount = 0;
        this.curPosition = 0;
    }

    public void init(PreviewImageOnWindowImpl$WindowViewController previewImageOnWindowImpl$WindowViewController, IWebFragmentController iWebFragmentController, PreviewImageParamsBean previewImageParamsBean) {
        this.windowViewController = previewImageOnWindowImpl$WindowViewController;
        this.webViewFragment = iWebFragmentController;
        this.previewImageParamsBean = previewImageParamsBean;
        initView();
        initData();
    }

    private void initData() {
        this.imageCount = this.previewImageParamsBean.getUrls().size();
        MainHandler.getInstance().post(new CZImagePreviewOnWindow$1(this));
    }

    private void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.web_sdk_wx_native_preview_image, this, true);
        this.viewpager = (ViewPager) inflate.findViewById(R.id.viewpager);
        this.tv_indicator = (TextView) inflate.findViewById(R.id.tv_indicator);
        this.viewpager.setOnPageChangeListener(new OnPageChangeListener() {
            public void onPageScrollStateChanged(int i) {
            }

            public void onPageScrolled(int i, float f, int i2) {
            }

            public void onPageSelected(int i) {
                TextView access$700 = CZImagePreviewOnWindow.this.tv_indicator;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(i + 1);
                stringBuilder.append("/");
                stringBuilder.append(CZImagePreviewOnWindow.this.imageCount);
                access$700.setText(stringBuilder.toString());
                CZImagePreviewOnWindow.this.curPosition = i;
            }
        });
    }

    private int findCurIndex(List<String> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            if (str.equals(list.get(i))) {
                return i;
            }
        }
        return -1;
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            this.windowViewController.remove();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public void oneClick() {
        this.windowViewController.remove();
    }

    public void doubleClick() {
        this.mypagerAdapter.getPrimaryItem().resetDisplay();
    }
}
