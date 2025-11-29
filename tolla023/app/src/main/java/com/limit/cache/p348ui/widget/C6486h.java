package com.limit.cache.p348ui.widget;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.C3495u;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.adapter.QualityAdapter;
import com.limit.cache.bean.Quality;
import com.limit.cache.p341d.C5484n;
import com.p490wr.p491xf0493707.R;
import java.util.List;

/* renamed from: com.limit.cache.ui.widget.h */
/* loaded from: classes.dex */
public class C6486h extends PopupWindow {

    /* renamed from: a */
    private int f25373a;

    /* renamed from: b */
    private View f25374b;

    /* renamed from: c */
    private AbstractC6487a f25375c;

    /* renamed from: com.limit.cache.ui.widget.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC6487a {
        /* renamed from: a */
        void mo5305a(int i);
    }

    public C6486h(final Activity activity, List<Quality> list, String str, final AbstractC6487a abstractC6487a) {
        View inflate = ((LayoutInflater) activity.getSystemService("layout_inflater")).inflate(R.layout.add_popup_dialog, (ViewGroup) null);
        this.f25374b = inflate;
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.qList);
        int m15130b = C3495u.m15130b();
        setContentView(this.f25374b);
        setWidth(m15130b / 4);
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
                C6486h.this.m5307b(activity, abstractC6487a, baseQuickAdapter, view, i);
            }
        });
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getName().equals(str)) {
                this.f25373a = i;
                qualityAdapter.m8633b(i);
                return;
            }
        }
        this.f25375c = abstractC6487a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m5307b(Activity activity, AbstractC6487a abstractC6487a, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (i <= 0 || ApplicationC5437b.f23061h.m15537i()) {
            abstractC6487a.mo5305a(i);
        } else {
            if (activity.getResources().getConfiguration().orientation != 1) {
                activity.setRequestedOrientation(1);
            }
            C5484n.m8218q(activity);
        }
        dismiss();
    }

    /* renamed from: c */
    public void m5306c(View view) {
        if (!isShowing()) {
            showAtLocation(view, 48, C3495u.m15130b(), 0);
        } else {
            dismiss();
        }
    }
}
