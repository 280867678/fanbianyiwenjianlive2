package com.limit.cache.p342ui.widget;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.C3422u;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.adapter.QualityAdapter;
import com.limit.cache.bean.Quality;
import com.limit.cache.p336d.C5383m;
import com.p481cw.p482x173d658.R;
import java.util.List;

/* renamed from: com.limit.cache.ui.widget.h */
/* loaded from: classes.dex */
public class C6144h extends PopupWindow {

    /* renamed from: a */
    private int f24619a;

    /* renamed from: b */
    private View f24620b;

    /* renamed from: c */
    private AbstractC6145a f24621c;

    /* renamed from: com.limit.cache.ui.widget.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC6145a {
        /* renamed from: a */
        void mo5177a(int i);
    }

    public C6144h(final Activity activity, List<Quality> list, String str, final AbstractC6145a abstractC6145a) {
        View inflate = ((LayoutInflater) activity.getSystemService("layout_inflater")).inflate(R.layout.add_popup_dialog, (ViewGroup) null);
        this.f24620b = inflate;
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.qList);
        int m14219b = C3422u.m14219b();
        setContentView(this.f24620b);
        setWidth(m14219b / 4);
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
                C6144h.this.m5179b(activity, abstractC6145a, baseQuickAdapter, view, i);
            }
        });
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getName().equals(str)) {
                this.f24619a = i;
                qualityAdapter.m7753b(i);
                return;
            }
        }
        this.f24621c = abstractC6145a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m5179b(Activity activity, AbstractC6145a abstractC6145a, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (i <= 0 || ApplicationC5344b.f22811h.m14600i()) {
            abstractC6145a.mo5177a(i);
        } else {
            if (activity.getResources().getConfiguration().orientation != 1) {
                activity.setRequestedOrientation(1);
            }
            C5383m.m7426q(activity);
        }
        dismiss();
    }

    /* renamed from: c */
    public void m5178c(View view) {
        if (!isShowing()) {
            showAtLocation(view, 48, C3422u.m14219b(), 0);
        } else {
            dismiss();
        }
    }
}
