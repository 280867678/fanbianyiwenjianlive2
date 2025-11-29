package com.limit.cache.p348ui.widget;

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
import com.limit.cache.ApplicationC5437b;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import p063c.p089d.p090a.p093l.C1471d0;

/* renamed from: com.limit.cache.ui.widget.CommonFooterView */
/* loaded from: classes.dex */
public class CommonFooterView extends RelativeLayout {

    /* renamed from: a */
    private RecyclerView f25224a;

    /* renamed from: b */
    private SmartRefreshLayout f25225b;

    /* renamed from: c */
    private NestedScrollView f25226c;

    public CommonFooterView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CommonFooterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public CommonFooterView(Context context, RecyclerView recyclerView, SmartRefreshLayout smartRefreshLayout, NestedScrollView nestedScrollView) {
        this(context, null);
        this.f25224a = recyclerView;
        this.f25225b = smartRefreshLayout;
        this.f25226c = nestedScrollView;
        m5453a(context);
    }

    /* renamed from: a */
    private void m5453a(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.layout_footer, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.click_up);
        BaseQuickAdapter baseQuickAdapter = (BaseQuickAdapter) this.f25224a.getAdapter();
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
                CommonFooterView.this.m5451c(view);
            }
        });
        View findViewById = inflate.findViewById(R.id.fl_footer);
        if (this.f25224a.getChildAt(0) != null) {
            View findViewById2 = this.f25224a.getChildAt(0).findViewById(R.id.cstl);
            if (findViewById2 != null) {
                findViewById.setPadding(0, (this.f25225b.getHeight() - findViewById2.getHeight()) - C1471d0.m21710a(context, 60), 0, 0);
            }
        } else {
            findViewById.setPadding(0, this.f25225b.getHeight() - 600, 0, 40);
        }
        ImageView imageView = new ImageView(context);
        ArrayList arrayList = new ArrayList();
        if (ApplicationC5437b.f23061h.m15539g() != null && ApplicationC5437b.f23061h.m15539g().m21732a() != null) {
            arrayList.addAll(ApplicationC5437b.f23061h.m15539g().m21732a());
        }
        addView(imageView);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.addRule(14);
        layoutParams.width = C1471d0.m21710a(context, 400);
        layoutParams.height = C1471d0.m21710a(context, 200);
        layoutParams.topMargin = C1471d0.m21710a(context, this.f25226c == null ? 50 : 80);
        imageView.setLayoutParams(layoutParams);
        addView(inflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m5451c(View view) {
        NestedScrollView nestedScrollView = this.f25226c;
        if (nestedScrollView != null) {
            nestedScrollView.m25532t(33);
        } else {
            this.f25224a.m24726u1(0);
        }
    }
}
