package com.one.cucumber.widget.component;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.Marquee;
import com.one.cucumber.widget.MarqueeView;
import java.util.List;

/* loaded from: classes4.dex */
public class NoticeMarqueeBar extends RelativeLayout {

    /* renamed from: a */
    private MarqueeView f37733a;

    /* renamed from: b */
    private AbstractC11023a f37734b;

    /* renamed from: com.one.cucumber.widget.component.NoticeMarqueeBar$a */
    /* loaded from: classes4.dex */
    public interface AbstractC11023a {
        /* renamed from: a */
        void mo34985a();
    }

    public NoticeMarqueeBar(Context context) {
        super(context);
        m34986c();
    }

    public NoticeMarqueeBar(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m34986c();
    }

    /* renamed from: c */
    private void m34986c() {
        LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.component_notice_marquee_bar, (ViewGroup) this, true);
        this.f37733a = (MarqueeView) findViewById(C8607R.C8610id.marquee_view);
        findViewById(C8607R.C8610id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.component.NoticeMarqueeBar.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NoticeMarqueeBar.this.m34989a();
                if (NoticeMarqueeBar.this.f37734b != null) {
                    NoticeMarqueeBar.this.f37734b.mo34985a();
                }
            }
        });
    }

    public void setOnMarqueeBarListener(AbstractC11023a aVar) {
        this.f37734b = aVar;
    }

    /* renamed from: a */
    public void m34989a() {
        this.f37733a.m35266b();
        setVisibility(8);
    }

    /* renamed from: b */
    public void m34987b() {
        setVisibility(0);
    }

    public void setMarqueeItems(List<Marquee> list) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(0);
        this.f37733a.setLayoutManager(linearLayoutManager);
        this.f37733a.setAdapter(new MarqueeView.InnerAdapter(getContext(), list));
        this.f37733a.m35267a();
    }
}
