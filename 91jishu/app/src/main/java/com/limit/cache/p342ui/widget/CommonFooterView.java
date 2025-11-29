package com.limit.cache.p342ui.widget;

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
import com.limit.cache.ApplicationC5344b;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import p063c.p089d.p090a.p093l.C1454b0;

/* renamed from: com.limit.cache.ui.widget.CommonFooterView */
/* loaded from: classes.dex */
public class CommonFooterView extends RelativeLayout {

    /* renamed from: a */
    private RecyclerView f24478a;

    /* renamed from: b */
    private SmartRefreshLayout f24479b;

    /* renamed from: c */
    private NestedScrollView f24480c;

    public CommonFooterView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CommonFooterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public CommonFooterView(Context context, RecyclerView recyclerView, SmartRefreshLayout smartRefreshLayout, NestedScrollView nestedScrollView) {
        this(context, null);
        this.f24478a = recyclerView;
        this.f24479b = smartRefreshLayout;
        this.f24480c = nestedScrollView;
        m5322a(context);
    }

    /* renamed from: a */
    private void m5322a(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.layout_footer, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.click_up);
        BaseQuickAdapter baseQuickAdapter = (BaseQuickAdapter) this.f24478a.getAdapter();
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
                CommonFooterView.this.m5320c(view);
            }
        });
        View findViewById = inflate.findViewById(R.id.fl_footer);
        if (this.f24478a.getChildAt(0) != null) {
            View findViewById2 = this.f24478a.getChildAt(0).findViewById(R.id.cstl);
            if (findViewById2 != null) {
                findViewById.setPadding(0, (this.f24479b.getHeight() - findViewById2.getHeight()) - C1454b0.m20689a(context, 60), 0, 0);
            }
        } else {
            findViewById.setPadding(0, this.f24479b.getHeight() - 600, 0, 40);
        }
        ImageView imageView = new ImageView(context);
        ArrayList arrayList = new ArrayList();
        if (ApplicationC5344b.f22811h.m14602g() != null && ApplicationC5344b.f22811h.m14602g().m20692a() != null) {
            arrayList.addAll(ApplicationC5344b.f22811h.m14602g().m20692a());
        }
        addView(imageView);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.addRule(14);
        layoutParams.width = C1454b0.m20689a(context, 400);
        layoutParams.height = C1454b0.m20689a(context, 200);
        layoutParams.topMargin = C1454b0.m20689a(context, this.f24480c == null ? 50 : 80);
        imageView.setLayoutParams(layoutParams);
        addView(inflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m5320c(View view) {
        NestedScrollView nestedScrollView = this.f24480c;
        if (nestedScrollView != null) {
            nestedScrollView.m24497t(33);
        } else {
            this.f24478a.m23695t1(0);
        }
    }
}
