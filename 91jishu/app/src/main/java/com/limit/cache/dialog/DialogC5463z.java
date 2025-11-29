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
import com.limit.cache.p336d.C5382l;
import com.p481cw.p482x173d658.R;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C7786c;

/* renamed from: com.limit.cache.dialog.z */
/* loaded from: classes.dex */
public class DialogC5463z extends Dialog {

    /* renamed from: a */
    private Context f23069a;

    /* renamed from: b */
    private AreaSelectAdapter f23070b;

    /* renamed from: c */
    private List<Nation> f23071c = new ArrayList();

    public DialogC5463z(Context context) {
        super(context, R.style.friend_dialog);
        this.f23069a = context;
    }

    /* renamed from: a */
    private void m7233a() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f23069a, 1, false));
        AreaSelectAdapter areaSelectAdapter = new AreaSelectAdapter(R.layout.item_area_select, this.f23071c);
        this.f23070b = areaSelectAdapter;
        recyclerView.setAdapter(areaSelectAdapter);
        this.f23070b.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.dialog.a
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                DialogC5463z.this.m7231c(baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m7231c(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Nation nation = (Nation) baseQuickAdapter.getItem(i);
        for (Nation nation2 : baseQuickAdapter.getData()) {
            nation2.setCheck(false);
        }
        nation.setCheck(true);
        baseQuickAdapter.notifyDataSetChanged();
        C7786c.m177c().m168l(new C5382l(nation.getId()));
        dismiss();
    }

    /* renamed from: e */
    private void m7229e() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = displayMetrics.widthPixels;
        attributes.gravity |= 80;
        attributes.verticalMargin = 0.0f;
    }

    /* renamed from: d */
    public void m7230d(List<Nation> list) {
        this.f23071c = list;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_list);
        m7229e();
        m7233a();
    }
}
