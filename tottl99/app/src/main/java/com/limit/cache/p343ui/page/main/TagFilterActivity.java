package com.limit.cache.p343ui.page.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.adapter.TagFilterMvListAdapter;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MoviesAndTag;
import com.limit.cache.p336c.C5328a;
import com.limit.cache.p336c.C5329b;
import com.limit.cache.p339f.AbstractC5444b;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6177h;
import java.util.ArrayList;
import java.util.Collection;
import p063c.p089d.p090a.p093l.C1459v;

/* renamed from: com.limit.cache.ui.page.main.TagFilterActivity */
/* loaded from: classes.dex */
public class TagFilterActivity extends PlayerBaseActivity {

    /* renamed from: A */
    private LoadService f21781A;

    /* renamed from: u */
    private RecyclerView f21782u;

    /* renamed from: v */
    private SmartRefreshLayout f21783v;

    /* renamed from: w */
    private int f21784w = 1;

    /* renamed from: x */
    private String f21785x;

    /* renamed from: y */
    private String f21786y;

    /* renamed from: z */
    private TagFilterMvListAdapter f21787z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.TagFilterActivity$a */
    /* loaded from: classes.dex */
    public class C5805a implements AbstractC6177h {
        C5805a() {
        }

        @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
        /* renamed from: g */
        public void mo20900g(AbstractC6163f abstractC6163f) {
            TagFilterActivity.this.f21784w = 1;
            TagFilterActivity.this.m25759N0();
        }

        @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
        /* renamed from: p */
        public void mo20881p(AbstractC6163f abstractC6163f) {
            TagFilterActivity.m25754I0(TagFilterActivity.this);
            TagFilterActivity.this.m25759N0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.TagFilterActivity$b */
    /* loaded from: classes.dex */
    public class C5806b extends AbstractC5445c<ListEntity<MoviesAndTag>> {
        C5806b(Activity activity, boolean z) {
            super(activity, z);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            super.mo10572a(th);
            TagFilterActivity.this.f21781A.showCallback(C5329b.class);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<MoviesAndTag> listEntity) {
            TagFilterActivity.this.f21783v.mo22393w();
            TagFilterActivity.this.f21783v.mo22382r();
            TagFilterActivity.this.f21781A.showSuccess();
            if (TagFilterActivity.this.f21784w == 1) {
                TagFilterActivity.this.f21787z.setNewData(listEntity.getList());
            } else {
                TagFilterActivity.this.f21787z.addData((Collection) listEntity.getList());
            }
            if (listEntity.getList().size() < 10) {
                TagFilterActivity.this.f21783v.mo22350I(false);
                TagFilterActivity.this.f21783v.mo22392v();
            }
            if (TagFilterActivity.this.f21787z.getData().isEmpty()) {
                TagFilterActivity.this.f21781A.showCallback(C5328a.class);
            }
        }
    }

    /* renamed from: I0 */
    static /* synthetic */ int m25754I0(TagFilterActivity tagFilterActivity) {
        int i = tagFilterActivity.f21784w;
        tagFilterActivity.f21784w = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public void m25759N0() {
        AbstractC5444b m24297b = C5456i.m24297b();
        String str = this.f21785x;
        m24297b.mo21041i0(str, this.f21784w + "").mo24599k(C1459v.m7424f(this)).mo24598d(new C5806b(this, false));
    }

    /* renamed from: O0 */
    private void m25760O0() {
        this.f21786y = getIntent().getStringExtra("tag");
        this.f21785x = getIntent().getStringExtra("tag_id");
        mo12190F0(this.f21786y);
        m25759N0();
    }

    /* renamed from: P0 */
    private void m25761P0() {
        this.f21783v = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.f21782u = (RecyclerView) findViewById(R.id.recyclerView);
        this.f21782u.setLayoutManager(new LinearLayoutManager(this));
        TagFilterMvListAdapter tagFilterMvListAdapter = new TagFilterMvListAdapter(R.layout.item_tag_movies_list, new ArrayList());
        this.f21787z = tagFilterMvListAdapter;
        this.f21782u.setAdapter(tagFilterMvListAdapter);
        this.f21787z.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.z0
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                TagFilterActivity.this.mo21514S0(baseQuickAdapter, view, i);
            }
        });
        this.f21781A = LoadSir.getDefault().register(this.f21783v, new C5893y0(this));
        this.f21783v.mo22350I(true);
        this.f21783v.mo22352K(true);
        this.f21783v.mo22349H(true);
        this.f21783v.mo22356O(new C5805a());
    }

    /* renamed from: Q0 */
    public static void m25762Q0(Activity activity, String str, String str2) {
        Intent intent = new Intent(activity, TagFilterActivity.class);
        intent.putExtra("tag", str);
        intent.putExtra("tag_id", str2);
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public /* synthetic */ void mo21514S0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MoviesDetailActivity.m25474N1(this, this.f21787z.getItem(i).getId() + "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public /* synthetic */ void mo21515U0(View view) {
        m25759N0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_tag_filter_mv);
        mo12188C0();
        m25761P0();
        m25760O0();
    }
}
