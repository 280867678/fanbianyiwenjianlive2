package com.limit.cache.p343ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5319b;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import p063c.p089d.p090a.p093l.C1436b0;

/* renamed from: com.limit.cache.ui.widget.CommonFooterView */
/* loaded from: classes.dex */
public class CommonFooterView extends RelativeLayout {

    /* renamed from: a */
    private RecyclerView f22326a;

    /* renamed from: b */
    private SmartRefreshLayout f22327b;

    /* renamed from: c */
    private NestedScrollView f22328c;

    public CommonFooterView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CommonFooterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public CommonFooterView(Context context, RecyclerView recyclerView, SmartRefreshLayout smartRefreshLayout, NestedScrollView nestedScrollView) {
        this(context, null);
        this.f22326a = recyclerView;
        this.f22327b = smartRefreshLayout;
        this.f22328c = nestedScrollView;
        m26613a(context);
    }

    /* renamed from: a */
    private void m26613a(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.layout_footer, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.click_up);
        BaseQuickAdapter baseQuickAdapter = (BaseQuickAdapter) this.f22326a.getAdapter();
        if (baseQuickAdapter == null) {
            return;
        }
        if (baseQuickAdapter.getItemCount() < 2) {
            textView.setVisibility(8);
            baseQuickAdapter.addFooterView(inflate);
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.widget.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommonFooterView.this.mo21782c(view);
            }
        });
        View findViewById = inflate.findViewById(R.id.fl_footer);
        if (this.f22326a.getChildAt(0) != null) {
            View findViewById2 = this.f22326a.getChildAt(0).findViewById(R.id.cstl);
            if (findViewById2 != null) {
                findViewById.setPadding(0, (this.f22327b.getHeight() - findViewById2.getHeight()) - C1436b0.m7349a(context, 60), 0, 0);
            }
        } else {
            findViewById.setPadding(0, this.f22327b.getHeight() - 600, 0, 40);
        }
        ImageView imageView = new ImageView(context);
        ArrayList arrayList = new ArrayList();
        if (ApplicationC5319b.f20658h.mo12204g() != null && ApplicationC5319b.f20658h.mo12204g().mo6755a() != null) {
            arrayList.addAll(ApplicationC5319b.f20658h.mo12204g().mo6755a());
        }
        addView(imageView);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.addRule(14);
        layoutParams.width = C1436b0.m7349a(context, 400);
        layoutParams.height = C1436b0.m7349a(context, 200);
        layoutParams.topMargin = C1436b0.m7349a(context, this.f22328c == null ? 50 : 80);
        imageView.setLayoutParams(layoutParams);
        addView(inflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void mo21782c(View view) {
        NestedScrollView nestedScrollView = this.f22328c;
        if (nestedScrollView != null) {
            nestedScrollView.mo2820t(33);
        } else {
            this.f22326a.mo3905t1(0);
        }
    }
}
