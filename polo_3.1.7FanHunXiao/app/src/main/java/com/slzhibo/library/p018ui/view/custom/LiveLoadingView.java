package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.p018ui.view.custom.LiveLoadingView;
import com.slzhibo.library.p018ui.view.widget.LiveLoadingAnimationView;
import p067e.p304t.p305a.p432i.RxViewUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.LiveLoadingView */
/* loaded from: classes2.dex */
public class LiveLoadingView extends RelativeLayout {

    /* renamed from: b */
    public LiveLoadingAnimationView f6174b;

    /* renamed from: c */
    public TextView f6175c;

    /* renamed from: d */
    public LinearLayout f6176d;

    /* renamed from: e */
    public LinearLayout f6177e;

    /* renamed from: f */
    public LinearLayout f6178f;

    /* renamed from: g */
    public LinearLayout f6179g;

    /* renamed from: h */
    public AbstractC2348a f6180h;

    /* renamed from: i */
    public int f6181i = 1;

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveLoadingView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2348a {
        /* renamed from: a */
        void mo16295a(int i);

        /* renamed from: b */
        void mo16294b(int i);
    }

    public LiveLoadingView(Context context) {
        super(context);
        m16302a(context);
    }

    /* renamed from: a */
    public final void m16302a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_layout_live_loading_view, this);
        this.f6174b = (LiveLoadingAnimationView) findViewById(R$id.iv_play_loading);
        this.f6175c = (TextView) findViewById(R$id.tv_fail_tips);
        this.f6178f = (LinearLayout) findViewById(R$id.ll_content_bg);
        this.f6176d = (LinearLayout) findViewById(R$id.ll_reload_part_bg);
        this.f6177e = (LinearLayout) findViewById(R$id.ll_line_reload_bg);
        this.f6179g = (LinearLayout) findViewById(R$id.ll_play_loading_bg);
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_reload_btn), 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.a0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                LiveLoadingView.this.m16301a(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_line_1), 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.c0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                LiveLoadingView.this.m16299b(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_line_2), 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.z
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                LiveLoadingView.this.m16297c(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_line_3), 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.b0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                LiveLoadingView.this.m16296d(obj);
            }
        });
    }

    /* renamed from: b */
    public /* synthetic */ void m16299b(Object obj) {
        AbstractC2348a aVar = this.f6180h;
        if (aVar != null) {
            aVar.mo16295a(1);
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m16297c(Object obj) {
        AbstractC2348a aVar = this.f6180h;
        if (aVar != null) {
            aVar.mo16295a(2);
        }
    }

    /* renamed from: d */
    public /* synthetic */ void m16296d(Object obj) {
        AbstractC2348a aVar = this.f6180h;
        if (aVar != null) {
            aVar.mo16295a(3);
        }
    }

    public void setOnLiveLoadingListener(AbstractC2348a aVar) {
        this.f6180h = aVar;
    }

    /* renamed from: b */
    public void m16300b() {
        this.f6179g.setVisibility(0);
        this.f6178f.setVisibility(4);
        this.f6174b.m14364c();
    }

    /* renamed from: c */
    public void m16298c() {
        this.f6179g.setVisibility(4);
        this.f6174b.m14363d();
    }

    public LiveLoadingView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m16302a(context);
    }

    /* renamed from: a */
    public /* synthetic */ void m16301a(Object obj) {
        AbstractC2348a aVar = this.f6180h;
        if (aVar != null) {
            aVar.mo16294b(this.f6181i);
        }
    }

    /* renamed from: a */
    public void m16303a(int i) {
        this.f6181i = i;
        m16298c();
        int i2 = 0;
        this.f6178f.setVisibility(0);
        this.f6176d.setVisibility(0);
        LinearLayout linearLayout = this.f6177e;
        if (i != 2) {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
        this.f6175c.setText(i == 1 ? R$string.fq_room_info_fail : R$string.fq_video_load_fail);
    }

    /* renamed from: a */
    public void m16304a() {
        this.f6174b.m14365b();
    }
}
