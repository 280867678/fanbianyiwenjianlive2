package com.one.cucumber.p292ui.mine;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.SearchLabelAdapter;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.LabelSearch;
import com.one.cucumber.entity.event.SearchEvent;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.utils.C10641at;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.widget.FixTabLayout;
import java.util.ArrayList;
import org.xutils.common.util.DensityUtil;

/* renamed from: com.one.cucumber.ui.mine.UploadLabelActivity */
/* loaded from: classes4.dex */
public class UploadLabelActivity extends BackBaseActivity {

    /* renamed from: d */
    private static final String f33291d = "KEY_SELECT_TAG";

    /* renamed from: e */
    private static final String f33292e = "KEY_MAX_LABEL_TAG";

    /* renamed from: f */
    private FixTabLayout f33293f;

    /* renamed from: g */
    private RecyclerView f33294g;

    /* renamed from: h */
    private ArrayList<LabelSearch> f33295h;

    /* renamed from: i */
    private LinearLayoutManager f33296i;

    /* renamed from: j */
    private C10641at f33297j;

    /* renamed from: k */
    private SearchLabelAdapter f33298k;

    /* renamed from: l */
    private ArrayList<LabelSearch.SubclassBean> f33299l;

    /* renamed from: m */
    private int f33300m;

    /* renamed from: a */
    public static void m38799a(Activity activity, int i, int i2, ArrayList<LabelSearch.SubclassBean> arrayList) {
        Intent intent = new Intent(activity, UploadLabelActivity.class);
        intent.putExtra(f33291d, arrayList);
        intent.putExtra(f33292e, i);
        activity.startActivityForResult(intent, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        m41543a(true);
        this.f28754c.setText(C8607R.string.txt_complete);
        m38794c();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        Intent intent = getIntent();
        this.f33299l = (ArrayList) intent.getSerializableExtra(f33291d);
        this.f33300m = intent.getIntExtra(f33292e, 4);
        this.f33297j = C10641at.m36518a(toString());
        this.f33297j.m36523a(this.f33300m);
        this.f33295h = new ArrayList<>();
        this.f33298k = new SearchLabelAdapter(this, 1003, this.f33297j);
        this.f33296i = new LinearLayoutManager(this);
        this.f33294g.setLayoutManager(this.f33296i);
        this.f33294g.setAdapter(this.f33298k);
        this.f33293f.setSelectedTabIndicatorWidth(DensityUtil.dip2px(20.0f));
        this.f33294g.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.ui.mine.UploadLabelActivity.1
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                UploadLabelActivity.this.f33293f.setScrollPosition(UploadLabelActivity.this.f33296i.findFirstVisibleItemPosition(), 0.0f, true);
            }
        });
        this.f33293f.addOnTabSelectedListener(new FixTabLayout.AbstractC10922c() { // from class: com.one.cucumber.ui.mine.UploadLabelActivity.2
            @Override // com.one.cucumber.widget.FixTabLayout.AbstractC10922c
            /* renamed from: b */
            public void mo35376b(FixTabLayout.C10924e eVar) {
            }

            @Override // com.one.cucumber.widget.FixTabLayout.AbstractC10922c
            /* renamed from: c */
            public void mo35375c(FixTabLayout.C10924e eVar) {
            }

            @Override // com.one.cucumber.widget.FixTabLayout.AbstractC10922c
            /* renamed from: a */
            public void mo35377a(FixTabLayout.C10924e eVar) {
                UploadLabelActivity.this.f33296i.scrollToPositionWithOffset(eVar.m35386d(), 0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: a */
    public void mo38571a(View view) {
        super.mo38571a(view);
        ArrayList<LabelSearch.SubclassBean> c = this.f33297j.m36511c();
        Intent intent = new Intent();
        intent.putExtra("label_result", c);
        setResult(-1, intent);
        finish();
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.select_label;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_upload_label;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33293f = (FixTabLayout) findViewById(C8607R.C8610id.tabLayout);
        this.f33294g = (RecyclerView) findViewById(C8607R.C8610id.lable_recycleView);
    }

    /* renamed from: c */
    private void m38794c() {
        C8940b.m41306a(C8915i.f29378x, LabelSearch.class).m41254a(4).m41253a(new RequestCallback<LabelSearch>() { // from class: com.one.cucumber.ui.mine.UploadLabelActivity.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<LabelSearch> baseModel2, boolean z) {
                UploadLabelActivity.this.m38797a(baseModel2.dataList);
            }
        });
    }

    /* renamed from: a */
    public void m38797a(ArrayList<LabelSearch> arrayList) {
        this.f33297j.m36517a(arrayList);
        this.f33297j.m36512b(this.f33299l);
        if (this.f33293f.getTabCount() == 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    FixTabLayout.C10924e b = this.f33293f.m35434b();
                    b.m35393a((CharSequence) arrayList.get(i).getPname());
                    this.f33293f.m35440a(b);
                }
            }
        }
        m38795b(arrayList);
    }

    /* renamed from: b */
    public void m38795b(ArrayList<LabelSearch> arrayList) {
        this.f33295h = arrayList;
        this.f33298k.m41792a(this.f33295h);
    }

    public void onEventMainThread(SearchEvent searchEvent) {
        if (searchEvent.what == 1002) {
            C10650ay.m36467a("最多选" + searchEvent.maxLabel + "个标签");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C10641at.m36498k();
    }
}
