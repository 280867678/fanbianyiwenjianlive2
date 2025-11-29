package com.gg.ssp.ui.view;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.gg.ssp.R;
import com.gg.ssp.a.g;
import com.gg.ssp.config.d;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.ggs.listener.SspLoadImageListener;
import com.gg.ssp.ggs.listener.SspSimpleCallback;
import com.gg.ssp.net.c;
import com.gg.ssp.ui.widget.skip.a;
import com.gg.ssp.ui.widget.skip.b;

public class SspRectVideoView extends FrameLayout implements b {
    private ImageView a;
    private TextView b;
    private TextView c;
    private SspVideoView d;
    private SspEntity.BidsBean e;
    private SspSimpleCallback f;
    private SspSimpleCallback g;

    public SspRectVideoView(@NonNull Context context) {
        this(context, null);
    }

    public SspRectVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SspRectVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = new c(this);
        c();
    }

    private void c() {
        LayoutInflater.from(getContext()).inflate(R.layout.ssp_source_rectvideo, this);
        this.a = (ImageView) findViewById(R.id.ad_rectangle_top_icon);
        this.b = (TextView) findViewById(R.id.ad_rectangle_top_title);
        this.c = (TextView) findViewById(R.id.ad_rectangle_content_tv);
        this.d = (SspVideoView) findViewById(R.id.ssp_ad_rect_videoview);
        this.d.a(false, false);
        this.d.setSspSimpleCallback(this.g);
        this.d.a();
        this.d.a(findViewById(R.id.ssp_ad_rect_video_lastlayout));
        setOnTouchListener(new a(this));
    }

    @Override // com.gg.ssp.ui.widget.skip.b
    public void click(String str, String str2, String str3, String str4, String str5, String str6) {
        if (this.e != null) {
            d.a().a(getContext(), this.e, str, str2, str3, str4, str5, str6);
        }
    }

    public void a(SspEntity.BidsBean bidsBean, SspSimpleCallback sspSimpleCallback) {
        a(bidsBean, sspSimpleCallback, false);
    }

    public void a(SspEntity.BidsBean bidsBean, SspSimpleCallback sspSimpleCallback, boolean z) {
        SspEntity.BidsBean.NativeBean nativeX;
        this.e = bidsBean;
        this.f = sspSimpleCallback;
        this.d.a(bidsBean, false, false);
        this.d.a(z, false);
        if (bidsBean != null && (nativeX = bidsBean.getNativeX()) != null) {
            this.b.setText(d.d(nativeX.getAssets()));
            String e2 = d.e(nativeX.getAssets());
            this.c.setText(e2);
            ((TextView) findViewById(R.id.ssp_ad_rect_video_desc)).setText(e2);
            String f2 = d.f(nativeX.getAssets());
            c.a(f2, this.a, g.a(30.0f), (SspLoadImageListener) null);
            c.a(f2, (ImageView) findViewById(R.id.ssp_ad_rect_video_headimg), g.a(50.0f), (SspLoadImageListener) null);
            SspEntity.BidsBean.NativeBean.AssetsBean.VideoBean a2 = d.a(nativeX.getAssets());
            if (a2 != null) {
                String url = a2.getUrl();
                long size = a2.getSize();
                if (!TextUtils.isEmpty(url)) {
                    this.d.setImageUrl(d.g(nativeX.getAssets()));
                    this.d.a(url, size);
                }
            }
        }
    }

    public void requestLayout() {
        super.requestLayout();
        a();
    }

    public void a() {
        if (getWidth() > 0 && getHeight() > 0) {
            measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            layout(getPaddingLeft() + getLeft(), getPaddingTop() + getTop(), getWidth() + getPaddingLeft() + getLeft(), getHeight() + getPaddingTop() + getTop());
        }
    }

    public void b() {
        SspVideoView sspVideoView = this.d;
        if (sspVideoView != null) {
            sspVideoView.i();
        }
    }
}
