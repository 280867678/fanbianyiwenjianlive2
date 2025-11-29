package com.limit.cache.p343ui.page.mine;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.widget.C3323f;
import com.basics.frame.widget.DialogC3324g;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MySheetDetailAdapter;
import com.limit.cache.bean.SheetDetail;
import com.limit.cache.p336c.C5328a;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.page.main.MoviesDetailActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6176g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.p427s.C7151t;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.mine.MySheetDetailActivity */
/* loaded from: classes.dex */
public final class MySheetDetailActivity extends BaseActivity implements Callback.OnReloadListener {

    /* renamed from: u */
    private LoadService<Object> f21948u;

    /* renamed from: v */
    private DialogC3324g f21949v;

    /* renamed from: w */
    private MySheetDetailAdapter f21950w;

    /* renamed from: x */
    private String f21951x;

    /* renamed from: com.limit.cache.ui.page.mine.MySheetDetailActivity$a */
    /* loaded from: classes.dex */
    public static final class C5903a extends AbstractC5445c<Object> {

        /* renamed from: e */
        final /* synthetic */ List<SheetDetail.VideoSheet> f21953e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C5903a(List<? extends SheetDetail.VideoSheet> list) {
            super(MySheetDetailActivity.this, false);
            this.f21953e = list;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            super.mo19353f(str);
            MySheetDetailActivity mySheetDetailActivity = MySheetDetailActivity.this;
            C1465z.m7463e(mySheetDetailActivity, mySheetDetailActivity.getString(R.string.delete_fail));
            DialogC3324g dialogC3324g = MySheetDetailActivity.this.f21949v;
            C7234l.m30615c(dialogC3324g);
            dialogC3324g.dismiss();
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            List<SheetDetail.VideoSheet> data;
            C7234l.m30617e(obj, "data");
            MySheetDetailActivity mySheetDetailActivity = MySheetDetailActivity.this;
            C1465z.m7463e(mySheetDetailActivity, mySheetDetailActivity.getString(R.string.delete_success));
            MySheetDetailAdapter mySheetDetailAdapter = MySheetDetailActivity.this.f21950w;
            if (mySheetDetailAdapter != null && (data = mySheetDetailAdapter.getData()) != null) {
                data.removeAll(this.f21953e);
            }
            MySheetDetailAdapter mySheetDetailAdapter2 = MySheetDetailActivity.this.f21950w;
            if (mySheetDetailAdapter2 != null) {
                mySheetDetailAdapter2.notifyDataSetChanged();
            }
            MySheetDetailActivity.this.m25994O0();
            DialogC3324g dialogC3324g = MySheetDetailActivity.this.f21949v;
            if (dialogC3324g != null) {
                dialogC3324g.dismiss();
            }
            MySheetDetailAdapter mySheetDetailAdapter3 = MySheetDetailActivity.this.f21950w;
            C7234l.m30615c(mySheetDetailAdapter3);
            if (mySheetDetailAdapter3.getData().isEmpty()) {
                MySheetDetailActivity.this.m25993N0();
                TextView mo12191z0 = MySheetDetailActivity.this.mo12191z0();
                if (mo12191z0 != null) {
                    mo12191z0.setVisibility(4);
                }
                ((CheckBox) MySheetDetailActivity.this.findViewById(R$id.rbAll)).setChecked(false);
                LoadService loadService = MySheetDetailActivity.this.f21948u;
                if (loadService == null) {
                    return;
                }
                loadService.showCallback(C5328a.class);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.MySheetDetailActivity$b */
    /* loaded from: classes.dex */
    public static final class C5904b extends AbstractC7236m implements AbstractC7209l<SheetDetail.VideoSheet, CharSequence> {

        /* renamed from: b */
        public static final C5904b f21954b = new C5904b();

        C5904b() {
            super(1);
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: d */
        public final CharSequence mo21298a(SheetDetail.VideoSheet videoSheet) {
            C7234l.m30617e(videoSheet, "it");
            String id = videoSheet.getId();
            C7234l.m30615c(id);
            return id;
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.MySheetDetailActivity$c */
    /* loaded from: classes.dex */
    public static final class C5905c extends AbstractC5445c<SheetDetail> {
        C5905c() {
            super(MySheetDetailActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(SheetDetail sheetDetail) {
            LoadService loadService;
            C7234l.m30617e(sheetDetail, "detail");
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) MySheetDetailActivity.this.findViewById(R$id.mRefresh);
            C7234l.m30615c(smartRefreshLayout);
            smartRefreshLayout.mo22393w();
            LoadService loadService2 = MySheetDetailActivity.this.f21948u;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            if (sheetDetail.getVideos() != null) {
                List<SheetDetail.VideoSheet> videos = sheetDetail.getVideos();
                C7234l.m30615c(videos);
                if (!videos.isEmpty()) {
                    TextView mo12191z0 = MySheetDetailActivity.this.mo12191z0();
                    if (mo12191z0 != null) {
                        mo12191z0.setVisibility(0);
                    }
                    MySheetDetailAdapter mySheetDetailAdapter = MySheetDetailActivity.this.f21950w;
                    C7234l.m30615c(mySheetDetailAdapter);
                    mySheetDetailAdapter.setNewData(sheetDetail.getVideos());
                    return;
                }
                TextView mo12191z02 = MySheetDetailActivity.this.mo12191z0();
                if (mo12191z02 != null) {
                    mo12191z02.setVisibility(4);
                }
                loadService = MySheetDetailActivity.this.f21948u;
                if (loadService == null) {
                    return;
                }
            } else {
                loadService = MySheetDetailActivity.this.f21948u;
                if (loadService == null) {
                    return;
                }
            }
            loadService.showCallback(C5328a.class);
        }
    }

    /* renamed from: L0 */
    private final void m25991L0() {
        MySheetDetailAdapter mySheetDetailAdapter = this.f21950w;
        C7234l.m30615c(mySheetDetailAdapter);
        List<SheetDetail.VideoSheet> data = mySheetDetailAdapter.getData();
        C7234l.m30616d(data, "adapter!!.data");
        boolean z = false;
        if (!(data instanceof Collection) || !data.isEmpty()) {
            Iterator<T> it = data.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((SheetDetail.VideoSheet) it.next()).isCheck()) {
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (!z) {
            C1465z.m7463e(this, getResources().getString(R.string.please_choose_mv));
            return;
        }
        DialogC3324g dialogC3324g = this.f21949v;
        if (dialogC3324g == null) {
            return;
        }
        dialogC3324g.show();
    }

    /* renamed from: M0 */
    private final void m25992M0(List<? extends SheetDetail.VideoSheet> list) {
        String m30499A;
        m30499A = C7151t.m30499A(list, null, null, null, 0, null, C5904b.f21954b, 31, null);
        C5456i.m24297b().mo20993H0(m30499A, this.f21951x).mo24599k(C1459v.m7424f(this)).mo24598d(new C5903a(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public final void m25993N0() {
        TextView mo12191z0 = mo12191z0();
        C7234l.m30615c(mo12191z0);
        if (C7234l.m30613a(mo12191z0.getText().toString(), getString(R.string.edit))) {
            ((RelativeLayout) findViewById(R$id.rlBottom)).setVisibility(0);
            TextView mo12191z02 = mo12191z0();
            if (mo12191z02 != null) {
                mo12191z02.setText(R.string.complete);
            }
            MySheetDetailAdapter mySheetDetailAdapter = this.f21950w;
            if (mySheetDetailAdapter == null) {
                return;
            }
            mySheetDetailAdapter.mo19283c(true);
            return;
        }
        ((RelativeLayout) findViewById(R$id.rlBottom)).setVisibility(8);
        TextView mo12191z03 = mo12191z0();
        if (mo12191z03 != null) {
            mo12191z03.setText(R.string.edit);
        }
        MySheetDetailAdapter mySheetDetailAdapter2 = this.f21950w;
        if (mySheetDetailAdapter2 == null) {
            return;
        }
        mySheetDetailAdapter2.mo19283c(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public final void m25994O0() {
        C5456i.m24297b().mo20984D(this.f21951x).mo24599k(C1459v.m7424f(this)).mo24598d(new C5905c());
    }

    /* renamed from: P0 */
    private final void m25995P0() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        int i = R$id.recyclerView;
        ((RecyclerView) findViewById(i)).setLayoutManager(linearLayoutManager);
        this.f21950w = new MySheetDetailAdapter(R.layout.item_folder_movie);
        ((RecyclerView) findViewById(i)).setAdapter(this.f21950w);
        ((TextView) findViewById(R$id.tvBottom)).setVisibility(8);
        mo12191z0().setVisibility(0);
        mo12191z0().setText(R.string.edit);
        int i2 = R$id.mRefresh;
        ((SmartRefreshLayout) findViewById(i2)).mo22350I(false);
        this.f21949v = new DialogC3324g(this, getString(R.string.sure_delete_video));
        ((SmartRefreshLayout) findViewById(i2)).mo22355N(new AbstractC6176g() { // from class: com.limit.cache.ui.page.mine.r
            @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
            /* renamed from: g */
            public final void mo20900g(AbstractC6163f abstractC6163f) {
                MySheetDetailActivity.m25996Q0(MySheetDetailActivity.this, abstractC6163f);
            }
        });
        mo12191z0().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetDetailActivity.m25997R0(MySheetDetailActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tvDelete)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetDetailActivity.m25998S0(MySheetDetailActivity.this, view);
            }
        });
        MySheetDetailAdapter mySheetDetailAdapter = this.f21950w;
        if (mySheetDetailAdapter != null) {
            mySheetDetailAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.mine.q
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                    MySheetDetailActivity.m25999T0(MySheetDetailActivity.this, baseQuickAdapter, view, i3);
                }
            });
        }
        DialogC3324g dialogC3324g = this.f21949v;
        if (dialogC3324g != null) {
            dialogC3324g.mo12559g(new DialogC3324g.AbstractC3325a() { // from class: com.limit.cache.ui.page.mine.s
                @Override // com.basics.frame.widget.DialogC3324g.AbstractC3325a
                /* renamed from: a */
                public final void mo12564a() {
                    MySheetDetailActivity.m26000U0(MySheetDetailActivity.this);
                }
            });
        }
        ((CheckBox) findViewById(R$id.rbAll)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetDetailActivity.m26001V0(MySheetDetailActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public static final void m25996Q0(MySheetDetailActivity mySheetDetailActivity, AbstractC6163f abstractC6163f) {
        C7234l.m30617e(mySheetDetailActivity, "this$0");
        C7234l.m30617e(abstractC6163f, "it");
        mySheetDetailActivity.m25994O0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public static final void m25997R0(MySheetDetailActivity mySheetDetailActivity, View view) {
        C7234l.m30617e(mySheetDetailActivity, "this$0");
        mySheetDetailActivity.m25993N0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S0 */
    public static final void m25998S0(MySheetDetailActivity mySheetDetailActivity, View view) {
        C7234l.m30617e(mySheetDetailActivity, "this$0");
        mySheetDetailActivity.m25991L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public static final void m25999T0(MySheetDetailActivity mySheetDetailActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(mySheetDetailActivity, "this$0");
        if (!C3323f.m15249a()) {
            return;
        }
        MySheetDetailAdapter mySheetDetailAdapter = mySheetDetailActivity.f21950w;
        String str = null;
        SheetDetail.VideoSheet item = mySheetDetailAdapter == null ? null : mySheetDetailAdapter.getItem(i);
        MySheetDetailAdapter mySheetDetailAdapter2 = mySheetDetailActivity.f21950w;
        C7234l.m30615c(mySheetDetailAdapter2);
        if (!mySheetDetailAdapter2.mo19282b()) {
            MoviesDetailActivity.C5763a c5763a = MoviesDetailActivity.f21659A;
            if (item != null) {
                str = item.getId();
            }
            c5763a.mo21475a(mySheetDetailActivity, str);
            return;
        }
        boolean z = true;
        if (item != null) {
            C7234l.m30615c(item);
            item.setCheck(!item.isCheck());
        }
        MySheetDetailAdapter mySheetDetailAdapter3 = mySheetDetailActivity.f21950w;
        if (mySheetDetailAdapter3 != null) {
            mySheetDetailAdapter3.notifyDataSetChanged();
        }
        CheckBox checkBox = (CheckBox) mySheetDetailActivity.findViewById(R$id.rbAll);
        MySheetDetailAdapter mySheetDetailAdapter4 = mySheetDetailActivity.f21950w;
        C7234l.m30615c(mySheetDetailAdapter4);
        List<SheetDetail.VideoSheet> data = mySheetDetailAdapter4.getData();
        C7234l.m30616d(data, "adapter!!.data");
        if (!(data instanceof Collection) || !data.isEmpty()) {
            Iterator<T> it = data.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!((SheetDetail.VideoSheet) it.next()).isCheck()) {
                        z = false;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        checkBox.setChecked(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public static final void m26000U0(MySheetDetailActivity mySheetDetailActivity) {
        C7234l.m30617e(mySheetDetailActivity, "this$0");
        MySheetDetailAdapter mySheetDetailAdapter = mySheetDetailActivity.f21950w;
        C7234l.m30615c(mySheetDetailAdapter);
        List<SheetDetail.VideoSheet> data = mySheetDetailAdapter.getData();
        C7234l.m30616d(data, "adapter!!.data");
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            if (((SheetDetail.VideoSheet) obj).isCheck()) {
                arrayList.add(obj);
            }
        }
        mySheetDetailActivity.m25992M0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public static final void m26001V0(MySheetDetailActivity mySheetDetailActivity, View view) {
        C7234l.m30617e(mySheetDetailActivity, "this$0");
        mySheetDetailActivity.m26008c1();
    }

    /* renamed from: c1 */
    private final void m26008c1() {
        MySheetDetailAdapter mySheetDetailAdapter = this.f21950w;
        C7234l.m30615c(mySheetDetailAdapter);
        List<SheetDetail.VideoSheet> data = mySheetDetailAdapter.getData();
        C7234l.m30616d(data, "adapter!!.data");
        for (SheetDetail.VideoSheet videoSheet : data) {
            CheckBox checkBox = (CheckBox) findViewById(R$id.rbAll);
            C7234l.m30615c(checkBox);
            videoSheet.setCheck(checkBox.isChecked());
        }
        MySheetDetailAdapter mySheetDetailAdapter2 = this.f21950w;
        if (mySheetDetailAdapter2 == null) {
            return;
        }
        mySheetDetailAdapter2.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_sheet);
        this.f21948u = LoadSir.getDefault().register((SmartRefreshLayout) findViewById(R$id.mRefresh), this);
        mo12188C0();
        Bundle extras = getIntent().getExtras();
        C7234l.m30615c(extras);
        this.f21951x = extras.getString("id");
        mo12190F0(extras.getString("title"));
        m25995P0();
        m25994O0();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        m25994O0();
    }
}
