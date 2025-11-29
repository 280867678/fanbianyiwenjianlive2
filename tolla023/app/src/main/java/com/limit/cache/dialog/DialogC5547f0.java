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
import com.limit.cache.p341d.C5483m;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C8162c;

/* renamed from: com.limit.cache.dialog.f0 */
/* loaded from: classes.dex */
public class DialogC5547f0 extends Dialog {

    /* renamed from: a */
    private Context f23340a;

    /* renamed from: b */
    private AreaSelectAdapter f23341b;

    /* renamed from: c */
    private List<Nation> f23342c = new ArrayList();

    public DialogC5547f0(Context context) {
        super(context, R.style.friend_dialog);
        this.f23340a = context;
    }

    /* renamed from: a */
    private void m8018a() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f23340a, 1, false));
        AreaSelectAdapter areaSelectAdapter = new AreaSelectAdapter(R.layout.item_area_select, this.f23342c);
        this.f23341b = areaSelectAdapter;
        recyclerView.setAdapter(areaSelectAdapter);
        this.f23341b.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.dialog.a
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                DialogC5547f0.this.m8016c(baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m8016c(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Nation nation = (Nation) baseQuickAdapter.getItem(i);
        for (Nation nation2 : baseQuickAdapter.getData()) {
            nation2.setCheck(false);
        }
        nation.setCheck(true);
        baseQuickAdapter.notifyDataSetChanged();
        C8162c.m177c().m168l(new C5483m(nation.getId()));
        dismiss();
    }

    /* renamed from: e */
    private void m8014e() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = displayMetrics.widthPixels;
        attributes.gravity |= 80;
        attributes.verticalMargin = 0.0f;
    }

    /* renamed from: d */
    public void m8015d(List<Nation> list) {
        this.f23342c = list;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_list);
        m8014e();
        m8018a();
    }
}
