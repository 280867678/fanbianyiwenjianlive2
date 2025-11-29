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
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.PreviewImageOnWindowImpl;
import com.p262mh.webappStart.util.HandlerC8254i;
import com.p262mh.webappStart.view.View$OnTouchListenerC8273a;
import java.util.List;

/* renamed from: com.mh.webappStart.view.CZImagePreviewOnWindow */
/* loaded from: classes4.dex */
public class CZImagePreviewOnWindow extends FrameLayout implements View$OnTouchListenerC8273a.AbstractC8275a {

    /* renamed from: a */
    private PreviewImageParamsBean f26532a;

    /* renamed from: b */
    private ViewPager f26533b;

    /* renamed from: c */
    private TextView f26534c;

    /* renamed from: d */
    private int f26535d;

    /* renamed from: e */
    private int f26536e;

    /* renamed from: f */
    private ImagePager f26537f;

    /* renamed from: g */
    private IWebFragmentController f26538g;

    /* renamed from: h */
    private PreviewImageOnWindowImpl.WindowViewController f26539h;

    public CZImagePreviewOnWindow(@AbstractC0208af Context context) {
        this(context, null);
    }

    public CZImagePreviewOnWindow(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public CZImagePreviewOnWindow(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26532a = null;
        this.f26535d = 0;
        this.f26536e = 0;
    }

    /* renamed from: a */
    public void m43286a(PreviewImageOnWindowImpl.WindowViewController windowViewController, IWebFragmentController iWebFragmentController, PreviewImageParamsBean previewImageParamsBean) {
        this.f26539h = windowViewController;
        this.f26538g = iWebFragmentController;
        this.f26532a = previewImageParamsBean;
        m43277d();
        m43279c();
    }

    /* renamed from: c */
    private void m43279c() {
        this.f26535d = this.f26532a.getUrls().size();
        HandlerC8254i.m43332a().post(new Runnable() { // from class: com.mh.webappStart.view.CZImagePreviewOnWindow.1
            @Override // java.lang.Runnable
            public void run() {
                CZImagePreviewOnWindow cZImagePreviewOnWindow = CZImagePreviewOnWindow.this;
                cZImagePreviewOnWindow.f26537f = new ImagePager(cZImagePreviewOnWindow.getContext(), CZImagePreviewOnWindow.this.f26532a.getUrls(), CZImagePreviewOnWindow.this.f26538g);
                CZImagePreviewOnWindow.this.f26537f.m43416a(CZImagePreviewOnWindow.this);
                CZImagePreviewOnWindow.this.f26533b.setAdapter(CZImagePreviewOnWindow.this.f26537f);
                CZImagePreviewOnWindow cZImagePreviewOnWindow2 = CZImagePreviewOnWindow.this;
                cZImagePreviewOnWindow2.f26536e = cZImagePreviewOnWindow2.m43281a(cZImagePreviewOnWindow2.f26532a.getUrls(), CZImagePreviewOnWindow.this.f26532a.getCurrent());
                CZImagePreviewOnWindow.this.f26533b.setCurrentItem(CZImagePreviewOnWindow.this.f26536e);
                TextView textView = CZImagePreviewOnWindow.this.f26534c;
                textView.setText((CZImagePreviewOnWindow.this.f26536e + 1) + "/" + CZImagePreviewOnWindow.this.f26535d);
                if (CZImagePreviewOnWindow.this.f26535d <= 1) {
                    CZImagePreviewOnWindow.this.f26534c.setVisibility(8);
                } else {
                    CZImagePreviewOnWindow.this.f26534c.setVisibility(0);
                }
            }
        });
    }

    /* renamed from: d */
    private void m43277d() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5201R.C5205layout.web_sdk_wx_native_preview_image, (ViewGroup) this, true);
        this.f26533b = (ViewPager) inflate.findViewById(C5201R.C5204id.viewpager);
        this.f26534c = (TextView) inflate.findViewById(C5201R.C5204id.tv_indicator);
        this.f26533b.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.mh.webappStart.view.CZImagePreviewOnWindow.2
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                TextView textView = CZImagePreviewOnWindow.this.f26534c;
                textView.setText((i + 1) + "/" + CZImagePreviewOnWindow.this.f26535d);
                CZImagePreviewOnWindow.this.f26536e = i;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m43281a(List<String> list, String str) {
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
            this.f26539h.remove();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.p262mh.webappStart.view.View$OnTouchListenerC8273a.AbstractC8275a
    /* renamed from: a */
    public void mo43264a() {
        this.f26539h.remove();
    }

    @Override // com.p262mh.webappStart.view.View$OnTouchListenerC8273a.AbstractC8275a
    /* renamed from: b */
    public void mo43263b() {
        this.f26537f.m43419a().m15014b();
    }
}
