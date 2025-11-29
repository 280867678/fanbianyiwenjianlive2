package com.one.cucumber.widget.component;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.utils.C10606a;

/* loaded from: classes4.dex */
public class ADView extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    private ImageView f37723a;

    /* renamed from: b */
    private ADBean f37724b;

    /* renamed from: c */
    private AbstractC11020a f37725c;

    /* renamed from: com.one.cucumber.widget.component.ADView$a */
    /* loaded from: classes4.dex */
    public interface AbstractC11020a {
        /* renamed from: a */
        void mo34996a();
    }

    public ADView(Context context) {
        super(context);
        m34998a();
    }

    public ADView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m34998a();
    }

    public ADView(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m34998a();
    }

    /* renamed from: a */
    private void m34998a() {
        LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.component_ad_view, (ViewGroup) this, true);
        this.f37723a = (ImageView) findViewById(C8607R.C8610id.iv_ad);
        this.f37723a.setOnClickListener(this);
        findViewById(C8607R.C8610id.iv_btn_close).setOnClickListener(this);
    }

    /* renamed from: a */
    public void m34997a(ADBean aDBean) {
        if (aDBean == null || aDBean.getThumbnail() == null) {
            setVisibility(8);
            return;
        }
        this.f37724b = aDBean;
        C8930b.m41336b(this.f37723a, aDBean.getThumbnail());
        setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.iv_ad) {
            C10606a.m36735a(getContext(), this.f37724b);
        } else if (view.getId() == C8607R.C8610id.iv_btn_close) {
            setVisibility(8);
            AbstractC11020a aVar = this.f37725c;
            if (aVar != null) {
                aVar.mo34996a();
            }
        }
    }

    public void setOnADListener(AbstractC11020a aVar) {
        this.f37725c = aVar;
    }
}
