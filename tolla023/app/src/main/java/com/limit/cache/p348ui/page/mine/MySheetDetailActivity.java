package com.limit.cache.p348ui.page.mine;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.widget.C3412i;
import com.basics.frame.widget.DialogC3413j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MySheetDetailAdapter;
import com.limit.cache.bean.SheetDetail;
import com.limit.cache.p340c.C5446a;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.main.MoviesDetailActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p430s.C7520t;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.mine.MySheetDetailActivity */
/* loaded from: classes.dex */
public final class MySheetDetailActivity extends BaseActivity implements Callback.OnReloadListener {

    /* renamed from: u */
    private LoadService<Object> f24748u;

    /* renamed from: v */
    private DialogC3413j f24749v;

    /* renamed from: w */
    private MySheetDetailAdapter f24750w;

    /* renamed from: x */
    private String f24751x;

    /* renamed from: com.limit.cache.ui.page.mine.MySheetDetailActivity$a */
    /* loaded from: classes.dex */
    public static final class C6223a extends AbstractC5583c<Object> {

        /* renamed from: e */
        final /* synthetic */ List<SheetDetail.VideoSheet> f24753e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C6223a(List<? extends SheetDetail.VideoSheet> list) {
            super(MySheetDetailActivity.this, false);
            this.f24753e = list;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            super.mo5536f(str);
            MySheetDetailActivity mySheetDetailActivity = MySheetDetailActivity.this;
            C1467b0.m21713e(mySheetDetailActivity, mySheetDetailActivity.getString(R.string.delete_fail));
            DialogC3413j dialogC3413j = MySheetDetailActivity.this.f24749v;
            C7603l.m1982c(dialogC3413j);
            dialogC3413j.dismiss();
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            List<SheetDetail.VideoSheet> data;
            C7603l.m1980e(obj, "data");
            MySheetDetailActivity mySheetDetailActivity = MySheetDetailActivity.this;
            C1467b0.m21713e(mySheetDetailActivity, mySheetDetailActivity.getString(R.string.delete_success));
            MySheetDetailAdapter mySheetDetailAdapter = MySheetDetailActivity.this.f24750w;
            if (mySheetDetailAdapter != null && (data = mySheetDetailAdapter.getData()) != null) {
                data.removeAll(this.f24753e);
            }
            MySheetDetailAdapter mySheetDetailAdapter2 = MySheetDetailActivity.this.f24750w;
            if (mySheetDetailAdapter2 != null) {
                mySheetDetailAdapter2.notifyDataSetChanged();
            }
            MySheetDetailActivity.this.m6062Y0();
            DialogC3413j dialogC3413j = MySheetDetailActivity.this.f24749v;
            if (dialogC3413j != null) {
                dialogC3413j.dismiss();
            }
            MySheetDetailAdapter mySheetDetailAdapter3 = MySheetDetailActivity.this.f24750w;
            C7603l.m1982c(mySheetDetailAdapter3);
            if (mySheetDetailAdapter3.getData().isEmpty()) {
                MySheetDetailActivity.this.m6063X0();
                TextView m15554J0 = MySheetDetailActivity.this.m15554J0();
                if (m15554J0 != null) {
                    m15554J0.setVisibility(4);
                }
                ((CheckBox) MySheetDetailActivity.this.findViewById(R$id.rbAll)).setChecked(false);
                LoadService loadService = MySheetDetailActivity.this.f24748u;
                if (loadService == null) {
                    return;
                }
                loadService.showCallback(C5446a.class);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.MySheetDetailActivity$b */
    /* loaded from: classes.dex */
    public static final class C6224b extends AbstractC7605m implements AbstractC7578l<SheetDetail.VideoSheet, CharSequence> {

        /* renamed from: b */
        public static final C6224b f24754b = new C6224b();

        C6224b() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: d */
        public final CharSequence mo368a(SheetDetail.VideoSheet videoSheet) {
            C7603l.m1980e(videoSheet, "it");
            String id = videoSheet.getId();
            C7603l.m1982c(id);
            return id;
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.MySheetDetailActivity$c */
    /* loaded from: classes.dex */
    public static final class C6225c extends AbstractC5583c<SheetDetail> {
        C6225c() {
            super(MySheetDetailActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(SheetDetail sheetDetail) {
            LoadService loadService;
            C7603l.m1980e(sheetDetail, "detail");
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) MySheetDetailActivity.this.findViewById(R$id.mRefresh);
            C7603l.m1982c(smartRefreshLayout);
            smartRefreshLayout.m5242w();
            LoadService loadService2 = MySheetDetailActivity.this.f24748u;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            if (sheetDetail.getVideos() != null) {
                List<SheetDetail.VideoSheet> videos = sheetDetail.getVideos();
                C7603l.m1982c(videos);
                if (!videos.isEmpty()) {
                    TextView m15554J0 = MySheetDetailActivity.this.m15554J0();
                    if (m15554J0 != null) {
                        m15554J0.setVisibility(0);
                    }
                    MySheetDetailAdapter mySheetDetailAdapter = MySheetDetailActivity.this.f24750w;
                    C7603l.m1982c(mySheetDetailAdapter);
                    mySheetDetailAdapter.setNewData(sheetDetail.getVideos());
                    return;
                }
                TextView m15554J02 = MySheetDetailActivity.this.m15554J0();
                if (m15554J02 != null) {
                    m15554J02.setVisibility(4);
                }
                loadService = MySheetDetailActivity.this.f24748u;
                if (loadService == null) {
                    return;
                }
            } else {
                loadService = MySheetDetailActivity.this.f24748u;
                if (loadService == null) {
                    return;
                }
            }
            loadService.showCallback(C5446a.class);
        }
    }

    /* renamed from: V0 */
    private final void m6065V0() {
        MySheetDetailAdapter mySheetDetailAdapter = this.f24750w;
        C7603l.m1982c(mySheetDetailAdapter);
        List<SheetDetail.VideoSheet> data = mySheetDetailAdapter.getData();
        C7603l.m1981d(data, "adapter!!.data");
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
            C1467b0.m21713e(this, getResources().getString(R.string.please_choose_mv));
            return;
        }
        DialogC3413j dialogC3413j = this.f24749v;
        if (dialogC3413j == null) {
            return;
        }
        dialogC3413j.show();
    }

    /* renamed from: W0 */
    private final void m6064W0(List<? extends SheetDetail.VideoSheet> list) {
        String m2083C;
        m2083C = C7520t.m2083C(list, null, null, null, 0, null, C6224b.f24754b, 31, null);
        C5594i.m7839b().m7911d1(m2083C, this.f24751x).m2583k(C1493w.m21634f(this)).mo2505d(new C6223a(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public final void m6063X0() {
        TextView m15554J0 = m15554J0();
        C7603l.m1982c(m15554J0);
        if (C7603l.m1984a(m15554J0.getText().toString(), getString(R.string.edit))) {
            ((RelativeLayout) findViewById(R$id.rlBottom)).setVisibility(0);
            TextView m15554J02 = m15554J0();
            if (m15554J02 != null) {
                m15554J02.setText(R.string.complete);
            }
            MySheetDetailAdapter mySheetDetailAdapter = this.f24750w;
            if (mySheetDetailAdapter == null) {
                return;
            }
            mySheetDetailAdapter.m8645c(true);
            return;
        }
        ((RelativeLayout) findViewById(R$id.rlBottom)).setVisibility(8);
        TextView m15554J03 = m15554J0();
        if (m15554J03 != null) {
            m15554J03.setText(R.string.edit);
        }
        MySheetDetailAdapter mySheetDetailAdapter2 = this.f24750w;
        if (mySheetDetailAdapter2 == null) {
            return;
        }
        mySheetDetailAdapter2.m8645c(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public final void m6062Y0() {
        C5594i.m7839b().m7956J(this.f24751x).m2583k(C1493w.m21634f(this)).mo2505d(new C6225c());
    }

    /* renamed from: Z0 */
    private final void m6061Z0() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        int i = R$id.recyclerView;
        ((RecyclerView) findViewById(i)).setLayoutManager(linearLayoutManager);
        this.f24750w = new MySheetDetailAdapter(R.layout.item_folder_movie);
        ((RecyclerView) findViewById(i)).setAdapter(this.f24750w);
        ((TextView) findViewById(R$id.tvBottom)).setVisibility(8);
        m15554J0().setVisibility(0);
        m15554J0().setText(R.string.edit);
        int i2 = R$id.mRefresh;
        ((SmartRefreshLayout) findViewById(i2)).m5269I(false);
        this.f24749v = new DialogC3413j(this, getString(R.string.sure_delete_video));
        ((SmartRefreshLayout) findViewById(i2)).m5264N(new AbstractC6545g() { // from class: com.limit.cache.ui.page.mine.r
            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
            /* renamed from: p */
            public final void mo5216p(AbstractC6532f abstractC6532f) {
                MySheetDetailActivity.m6060a1(MySheetDetailActivity.this, abstractC6532f);
            }
        });
        m15554J0().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetDetailActivity.m6059b1(MySheetDetailActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tvDelete)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetDetailActivity.m6058c1(MySheetDetailActivity.this, view);
            }
        });
        MySheetDetailAdapter mySheetDetailAdapter = this.f24750w;
        if (mySheetDetailAdapter != null) {
            mySheetDetailAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.mine.q
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                    MySheetDetailActivity.m6057d1(MySheetDetailActivity.this, baseQuickAdapter, view, i3);
                }
            });
        }
        DialogC3413j dialogC3413j = this.f24749v;
        if (dialogC3413j != null) {
            dialogC3413j.m15475g(new DialogC3413j.AbstractC3414a() { // from class: com.limit.cache.ui.page.mine.s
                @Override // com.basics.frame.widget.DialogC3413j.AbstractC3414a
                /* renamed from: a */
                public final void mo5478a() {
                    MySheetDetailActivity.m6056e1(MySheetDetailActivity.this);
                }
            });
        }
        ((CheckBox) findViewById(R$id.rbAll)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetDetailActivity.m6055f1(MySheetDetailActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a1 */
    public static final void m6060a1(MySheetDetailActivity mySheetDetailActivity, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(mySheetDetailActivity, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        mySheetDetailActivity.m6062Y0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public static final void m6059b1(MySheetDetailActivity mySheetDetailActivity, View view) {
        C7603l.m1980e(mySheetDetailActivity, "this$0");
        mySheetDetailActivity.m6063X0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c1 */
    public static final void m6058c1(MySheetDetailActivity mySheetDetailActivity, View view) {
        C7603l.m1980e(mySheetDetailActivity, "this$0");
        mySheetDetailActivity.m6065V0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d1 */
    public static final void m6057d1(MySheetDetailActivity mySheetDetailActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(mySheetDetailActivity, "this$0");
        if (!C3412i.m15482a()) {
            return;
        }
        MySheetDetailAdapter mySheetDetailAdapter = mySheetDetailActivity.f24750w;
        String str = null;
        SheetDetail.VideoSheet item = mySheetDetailAdapter == null ? null : mySheetDetailAdapter.getItem(i);
        MySheetDetailAdapter mySheetDetailAdapter2 = mySheetDetailActivity.f24750w;
        C7603l.m1982c(mySheetDetailAdapter2);
        if (!mySheetDetailAdapter2.m8646b()) {
            MoviesDetailActivity.C6067a c6067a = MoviesDetailActivity.f24428A;
            if (item != null) {
                str = item.getId();
            }
            c6067a.m6491a(mySheetDetailActivity, str);
            return;
        }
        boolean z = true;
        if (item != null) {
            C7603l.m1982c(item);
            item.setCheck(!item.isCheck());
        }
        MySheetDetailAdapter mySheetDetailAdapter3 = mySheetDetailActivity.f24750w;
        if (mySheetDetailAdapter3 != null) {
            mySheetDetailAdapter3.notifyDataSetChanged();
        }
        CheckBox checkBox = (CheckBox) mySheetDetailActivity.findViewById(R$id.rbAll);
        MySheetDetailAdapter mySheetDetailAdapter4 = mySheetDetailActivity.f24750w;
        C7603l.m1982c(mySheetDetailAdapter4);
        List<SheetDetail.VideoSheet> data = mySheetDetailAdapter4.getData();
        C7603l.m1981d(data, "adapter!!.data");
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
    /* renamed from: e1 */
    public static final void m6056e1(MySheetDetailActivity mySheetDetailActivity) {
        C7603l.m1980e(mySheetDetailActivity, "this$0");
        MySheetDetailAdapter mySheetDetailAdapter = mySheetDetailActivity.f24750w;
        C7603l.m1982c(mySheetDetailAdapter);
        List<SheetDetail.VideoSheet> data = mySheetDetailAdapter.getData();
        C7603l.m1981d(data, "adapter!!.data");
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            if (((SheetDetail.VideoSheet) obj).isCheck()) {
                arrayList.add(obj);
            }
        }
        mySheetDetailActivity.m6064W0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f1 */
    public static final void m6055f1(MySheetDetailActivity mySheetDetailActivity, View view) {
        C7603l.m1980e(mySheetDetailActivity, "this$0");
        mySheetDetailActivity.m6048m1();
    }

    /* renamed from: m1 */
    private final void m6048m1() {
        MySheetDetailAdapter mySheetDetailAdapter = this.f24750w;
        C7603l.m1982c(mySheetDetailAdapter);
        List<SheetDetail.VideoSheet> data = mySheetDetailAdapter.getData();
        C7603l.m1981d(data, "adapter!!.data");
        for (SheetDetail.VideoSheet videoSheet : data) {
            CheckBox checkBox = (CheckBox) findViewById(R$id.rbAll);
            C7603l.m1982c(checkBox);
            videoSheet.setCheck(checkBox.isChecked());
        }
        MySheetDetailAdapter mySheetDetailAdapter2 = this.f24750w;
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
        this.f24748u = LoadSir.getDefault().register((SmartRefreshLayout) findViewById(R$id.mRefresh), this);
        m15551M0();
        Bundle extras = getIntent().getExtras();
        C7603l.m1982c(extras);
        this.f24751x = extras.getString("id");
        m15548P0(extras.getString("title"));
        m6061Z0();
        m6062Y0();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        m6062Y0();
    }
}
