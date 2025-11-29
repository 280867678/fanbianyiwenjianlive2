package com.p262mh.webappStart.view;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.adapter.ImagePager;
import com.p262mh.webappStart.android_plugin_impl.beans.PreviewImageParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.PreviewImageOnWebViewFragmentImpl;
import com.p262mh.webappStart.util.HandlerC8254i;
import com.p262mh.webappStart.view.View$OnTouchListenerC8273a;
import java.util.List;

/* renamed from: com.mh.webappStart.view.CZImagePreviewOnWebViewFragment */
/* loaded from: classes4.dex */
public class CZImagePreviewOnWebViewFragment extends FrameLayout implements View$OnTouchListenerC8273a.AbstractC8275a {

    /* renamed from: a */
    private PreviewImageParamsBean f26522a;

    /* renamed from: b */
    private ViewPager f26523b;

    /* renamed from: c */
    private TextView f26524c;

    /* renamed from: d */
    private int f26525d;

    /* renamed from: e */
    private int f26526e;

    /* renamed from: f */
    private ImagePager f26527f;

    /* renamed from: g */
    private IWebFragmentController f26528g;

    /* renamed from: h */
    private PreviewImageOnWebViewFragmentImpl.WebViewFragmentController f26529h;

    public CZImagePreviewOnWebViewFragment(@AbstractC0208af Context context) {
        this(context, null);
    }

    public CZImagePreviewOnWebViewFragment(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public CZImagePreviewOnWebViewFragment(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26522a = null;
        this.f26525d = 0;
        this.f26526e = 0;
    }

    /* renamed from: a */
    public void m43300a(PreviewImageOnWebViewFragmentImpl.WebViewFragmentController webViewFragmentController, IWebFragmentController iWebFragmentController, PreviewImageParamsBean previewImageParamsBean) {
        this.f26529h = webViewFragmentController;
        this.f26528g = iWebFragmentController;
        this.f26522a = previewImageParamsBean;
        m43291d();
        m43293c();
    }

    /* renamed from: c */
    private void m43293c() {
        this.f26525d = this.f26522a.getUrls().size();
        HandlerC8254i.m43332a().post(new Runnable() { // from class: com.mh.webappStart.view.CZImagePreviewOnWebViewFragment.1
            @Override // java.lang.Runnable
            public void run() {
                CZImagePreviewOnWebViewFragment cZImagePreviewOnWebViewFragment = CZImagePreviewOnWebViewFragment.this;
                cZImagePreviewOnWebViewFragment.f26527f = new ImagePager(cZImagePreviewOnWebViewFragment.getContext(), CZImagePreviewOnWebViewFragment.this.f26522a.getUrls(), CZImagePreviewOnWebViewFragment.this.f26528g);
                CZImagePreviewOnWebViewFragment.this.f26527f.m43416a(CZImagePreviewOnWebViewFragment.this);
                CZImagePreviewOnWebViewFragment.this.f26523b.setAdapter(CZImagePreviewOnWebViewFragment.this.f26527f);
                CZImagePreviewOnWebViewFragment cZImagePreviewOnWebViewFragment2 = CZImagePreviewOnWebViewFragment.this;
                cZImagePreviewOnWebViewFragment2.f26526e = cZImagePreviewOnWebViewFragment2.m43295a(cZImagePreviewOnWebViewFragment2.f26522a.getUrls(), CZImagePreviewOnWebViewFragment.this.f26522a.getCurrent());
                CZImagePreviewOnWebViewFragment.this.f26523b.setCurrentItem(CZImagePreviewOnWebViewFragment.this.f26526e);
                TextView textView = CZImagePreviewOnWebViewFragment.this.f26524c;
                textView.setText((CZImagePreviewOnWebViewFragment.this.f26526e + 1) + "/" + CZImagePreviewOnWebViewFragment.this.f26525d);
                if (CZImagePreviewOnWebViewFragment.this.f26525d <= 1) {
                    CZImagePreviewOnWebViewFragment.this.f26524c.setVisibility(8);
                } else {
                    CZImagePreviewOnWebViewFragment.this.f26524c.setVisibility(0);
                }
            }
        });
    }

    /* renamed from: d */
    private void m43291d() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5201R.C5205layout.web_sdk_wx_native_preview_image, (ViewGroup) this, true);
        this.f26523b = (ViewPager) inflate.findViewById(C5201R.C5204id.viewpager);
        this.f26524c = (TextView) inflate.findViewById(C5201R.C5204id.tv_indicator);
        this.f26523b.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.mh.webappStart.view.CZImagePreviewOnWebViewFragment.2
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                TextView textView = CZImagePreviewOnWebViewFragment.this.f26524c;
                textView.setText((i + 1) + "/" + CZImagePreviewOnWebViewFragment.this.f26525d);
                CZImagePreviewOnWebViewFragment.this.f26526e = i;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m43295a(List<String> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            if (str.equals(list.get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            this.f26529h.remove();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.p262mh.webappStart.view.View$OnTouchListenerC8273a.AbstractC8275a
    /* renamed from: a */
    public void mo43264a() {
        this.f26529h.remove();
    }

    @Override // com.p262mh.webappStart.view.View$OnTouchListenerC8273a.AbstractC8275a
    /* renamed from: b */
    public void mo43263b() {
        if (this.f26527f.m43419a().getScale() != 1.0f) {
            this.f26527f.m43419a().m15014b();
        } else {
            this.f26527f.m43419a().m15004c(2.0f, 300.0f);
        }
    }
}
