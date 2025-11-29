package com.limit.cache.p343ui.widget;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.C3404u;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.adapter.QualityAdapter;
import com.limit.cache.bean.Quality;
import com.limit.cache.p337d.C5358m;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;

/* renamed from: com.limit.cache.ui.widget.h */
/* loaded from: classes.dex */
public class C6117h extends PopupWindow {

    /* renamed from: a */
    private int f22467a;

    /* renamed from: b */
    private View f22468b;

    /* renamed from: c */
    private AbstractC6118a f22469c;

    /* renamed from: com.limit.cache.ui.widget.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC6118a {
        /* renamed from: a */
        void mo21961a(int i);
    }

    public C6117h(final Activity activity, List<Quality> list, String str, final AbstractC6118a abstractC6118a) {
        View inflate = ((LayoutInflater) activity.getSystemService("layout_inflater")).inflate(R.layout.add_popup_dialog, (ViewGroup) null);
        this.f22468b = inflate;
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.qList);
        int m15607b = C3404u.m15607b();
        setContentView(this.f22468b);
        setWidth(m15607b / 4);
        setHeight(-2);
        setFocusable(false);
        setOutsideTouchable(true);
        setTouchable(true);
        update();
        setBackgroundDrawable(new ColorDrawable(0));
        setAnimationStyle(16973826);
        recyclerView.setLayoutManager(new LinearLayoutManager(activity));
        QualityAdapter qualityAdapter = new QualityAdapter(R.layout.item_simple_text, list);
        recyclerView.setAdapter(qualityAdapter);
        qualityAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.widget.c
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                C6117h.this.mo21963b(activity, abstractC6118a, baseQuickAdapter, view, i);
            }
        });
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getName().equals(str)) {
                this.f22467a = i;
                qualityAdapter.mo19291b(i);
                return;
            }
        }
        this.f22469c = abstractC6118a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void mo21963b(Activity activity, AbstractC6118a abstractC6118a, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (i <= 0 || ApplicationC5319b.f20658h.mo12206i()) {
            abstractC6118a.mo21961a(i);
        } else {
            if (activity.getResources().getConfiguration().orientation != 1) {
                activity.setRequestedOrientation(1);
            }
            C5358m.m23908q(activity);
        }
        dismiss();
    }

    /* renamed from: c */
    public void mo21964c(View view) {
        if (!isShowing()) {
            showAtLocation(view, 48, C3404u.m15607b(), 0);
        } else {
            dismiss();
        }
    }
}
