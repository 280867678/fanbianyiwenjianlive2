package com.limit.cache.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.adapter.AreaSelectAdapter;
import com.limit.cache.bean.Nation;
import com.limit.cache.p337d.C5357l;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C7759c;

/* renamed from: com.limit.cache.dialog.a0 */
/* loaded from: classes.dex */
public class DialogC5405a0 extends Dialog {

    /* renamed from: a */
    private Context f20883a;

    /* renamed from: b */
    private AreaSelectAdapter f20884b;

    /* renamed from: c */
    private List<Nation> f20885c = new ArrayList();

    public DialogC5405a0(Context context) {
        super(context, R.style.friend_dialog);
        this.f20883a = context;
    }

    /* renamed from: a */
    private void m24123a() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f20883a, 1, false));
        AreaSelectAdapter areaSelectAdapter = new AreaSelectAdapter(R.layout.item_area_select, this.f20885c);
        this.f20884b = areaSelectAdapter;
        recyclerView.setAdapter(areaSelectAdapter);
        this.f20884b.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.dialog.a
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                DialogC5405a0.this.mo20929c(baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void mo20929c(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Nation nation = (Nation) baseQuickAdapter.getItem(i);
        for (Nation nation2 : baseQuickAdapter.getData()) {
            nation2.setCheck(false);
        }
        nation.setCheck(true);
        baseQuickAdapter.notifyDataSetChanged();
        C7759c.m32683c().mo26425l(new C5357l(nation.getId()));
        dismiss();
    }

    /* renamed from: e */
    private void m24125e() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = displayMetrics.widthPixels;
        attributes.gravity |= 80;
        attributes.verticalMargin = 0.0f;
    }

    /* renamed from: d */
    public void mo20930d(List<Nation> list) {
        this.f20885c = list;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_list);
        m24125e();
        m24123a();
    }
}
