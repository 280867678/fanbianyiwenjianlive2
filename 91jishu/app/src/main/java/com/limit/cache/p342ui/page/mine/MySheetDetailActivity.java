package com.limit.cache.p342ui.page.mine;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.widget.C3341f;
import com.basics.frame.widget.DialogC3342g;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MySheetDetailAdapter;
import com.limit.cache.bean.SheetDetail;
import com.limit.cache.p335c.C5353a;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.page.main.MoviesDetailActivity;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6203g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.p425s.C7178t;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.mine.MySheetDetailActivity */
/* loaded from: classes.dex */
public final class MySheetDetailActivity extends BaseActivity implements Callback.OnReloadListener {

    /* renamed from: u */
    private LoadService<Object> f24100u;

    /* renamed from: v */
    private DialogC3342g f24101v;

    /* renamed from: w */
    private MySheetDetailAdapter f24102w;

    /* renamed from: x */
    private String f24103x;

    /* renamed from: com.limit.cache.ui.page.mine.MySheetDetailActivity$a */
    /* loaded from: classes.dex */
    public static final class C5930a extends AbstractC5471c<Object> {

        /* renamed from: e */
        final /* synthetic */ List<SheetDetail.VideoSheet> f24105e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C5930a(List<? extends SheetDetail.VideoSheet> list) {
            super(MySheetDetailActivity.this, false);
            this.f24105e = list;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            super.mo5405f(str);
            MySheetDetailActivity mySheetDetailActivity = MySheetDetailActivity.this;
            C1483z.m20581e(mySheetDetailActivity, mySheetDetailActivity.getString(R.string.delete_fail));
            DialogC3342g dialogC3342g = MySheetDetailActivity.this.f24101v;
            C7261l.m1865c(dialogC3342g);
            dialogC3342g.dismiss();
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            List<SheetDetail.VideoSheet> data;
            C7261l.m1863e(obj, "data");
            MySheetDetailActivity mySheetDetailActivity = MySheetDetailActivity.this;
            C1483z.m20581e(mySheetDetailActivity, mySheetDetailActivity.getString(R.string.delete_success));
            MySheetDetailAdapter mySheetDetailAdapter = MySheetDetailActivity.this.f24102w;
            if (mySheetDetailAdapter != null && (data = mySheetDetailAdapter.getData()) != null) {
                data.removeAll(this.f24105e);
            }
            MySheetDetailAdapter mySheetDetailAdapter2 = MySheetDetailActivity.this.f24102w;
            if (mySheetDetailAdapter2 != null) {
                mySheetDetailAdapter2.notifyDataSetChanged();
            }
            MySheetDetailActivity.this.m5796O0();
            DialogC3342g dialogC3342g = MySheetDetailActivity.this.f24101v;
            if (dialogC3342g != null) {
                dialogC3342g.dismiss();
            }
            MySheetDetailAdapter mySheetDetailAdapter3 = MySheetDetailActivity.this.f24102w;
            C7261l.m1865c(mySheetDetailAdapter3);
            if (mySheetDetailAdapter3.getData().isEmpty()) {
                MySheetDetailActivity.this.m5797N0();
                TextView m14611z0 = MySheetDetailActivity.this.m14611z0();
                if (m14611z0 != null) {
                    m14611z0.setVisibility(4);
                }
                ((CheckBox) MySheetDetailActivity.this.findViewById(R$id.rbAll)).setChecked(false);
                LoadService loadService = MySheetDetailActivity.this.f24100u;
                if (loadService == null) {
                    return;
                }
                loadService.showCallback(C5353a.class);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.MySheetDetailActivity$b */
    /* loaded from: classes.dex */
    public static final class C5931b extends AbstractC7263m implements AbstractC7236l<SheetDetail.VideoSheet, CharSequence> {

        /* renamed from: b */
        public static final C5931b f24106b = new C5931b();

        C5931b() {
            super(1);
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: d */
        public final CharSequence mo336a(SheetDetail.VideoSheet videoSheet) {
            C7261l.m1863e(videoSheet, "it");
            String id = videoSheet.getId();
            C7261l.m1865c(id);
            return id;
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.MySheetDetailActivity$c */
    /* loaded from: classes.dex */
    public static final class C5932c extends AbstractC5471c<SheetDetail> {
        C5932c() {
            super(MySheetDetailActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(SheetDetail sheetDetail) {
            LoadService loadService;
            C7261l.m1863e(sheetDetail, "detail");
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) MySheetDetailActivity.this.findViewById(R$id.mRefresh);
            C7261l.m1865c(smartRefreshLayout);
            smartRefreshLayout.m5115w();
            LoadService loadService2 = MySheetDetailActivity.this.f24100u;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            if (sheetDetail.getVideos() != null) {
                List<SheetDetail.VideoSheet> videos = sheetDetail.getVideos();
                C7261l.m1865c(videos);
                if (!videos.isEmpty()) {
                    TextView m14611z0 = MySheetDetailActivity.this.m14611z0();
                    if (m14611z0 != null) {
                        m14611z0.setVisibility(0);
                    }
                    MySheetDetailAdapter mySheetDetailAdapter = MySheetDetailActivity.this.f24102w;
                    C7261l.m1865c(mySheetDetailAdapter);
                    mySheetDetailAdapter.setNewData(sheetDetail.getVideos());
                    return;
                }
                TextView m14611z02 = MySheetDetailActivity.this.m14611z0();
                if (m14611z02 != null) {
                    m14611z02.setVisibility(4);
                }
                loadService = MySheetDetailActivity.this.f24100u;
                if (loadService == null) {
                    return;
                }
            } else {
                loadService = MySheetDetailActivity.this.f24100u;
                if (loadService == null) {
                    return;
                }
            }
            loadService.showCallback(C5353a.class);
        }
    }

    /* renamed from: L0 */
    private final void m5799L0() {
        MySheetDetailAdapter mySheetDetailAdapter = this.f24102w;
        C7261l.m1865c(mySheetDetailAdapter);
        List<SheetDetail.VideoSheet> data = mySheetDetailAdapter.getData();
        C7261l.m1864d(data, "adapter!!.data");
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
            C1483z.m20581e(this, getResources().getString(R.string.please_choose_mv));
            return;
        }
        DialogC3342g dialogC3342g = this.f24101v;
        if (dialogC3342g == null) {
            return;
        }
        dialogC3342g.show();
    }

    /* renamed from: M0 */
    private final void m5798M0(List<? extends SheetDetail.VideoSheet> list) {
        String m1967A;
        m1967A = C7178t.m1967A(list, null, null, null, 0, null, C5931b.f24106b, 31, null);
        C5482i.m7101b().m7198H0(m1967A, this.f24103x).m2454k(C1477v.m20621f(this)).mo2376d(new C5930a(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public final void m5797N0() {
        TextView m14611z0 = m14611z0();
        C7261l.m1865c(m14611z0);
        if (C7261l.m1867a(m14611z0.getText().toString(), getString(R.string.edit))) {
            ((RelativeLayout) findViewById(R$id.rlBottom)).setVisibility(0);
            TextView m14611z02 = m14611z0();
            if (m14611z02 != null) {
                m14611z02.setText(R.string.complete);
            }
            MySheetDetailAdapter mySheetDetailAdapter = this.f24102w;
            if (mySheetDetailAdapter == null) {
                return;
            }
            mySheetDetailAdapter.m7762c(true);
            return;
        }
        ((RelativeLayout) findViewById(R$id.rlBottom)).setVisibility(8);
        TextView m14611z03 = m14611z0();
        if (m14611z03 != null) {
            m14611z03.setText(R.string.edit);
        }
        MySheetDetailAdapter mySheetDetailAdapter2 = this.f24102w;
        if (mySheetDetailAdapter2 == null) {
            return;
        }
        mySheetDetailAdapter2.m7762c(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public final void m5796O0() {
        C5482i.m7101b().m7207D(this.f24103x).m2454k(C1477v.m20621f(this)).mo2376d(new C5932c());
    }

    /* renamed from: P0 */
    private final void m5795P0() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        int i = R$id.recyclerView;
        ((RecyclerView) findViewById(i)).setLayoutManager(linearLayoutManager);
        this.f24102w = new MySheetDetailAdapter(R.layout.item_folder_movie);
        ((RecyclerView) findViewById(i)).setAdapter(this.f24102w);
        ((TextView) findViewById(R$id.tvBottom)).setVisibility(8);
        m14611z0().setVisibility(0);
        m14611z0().setText(R.string.edit);
        int i2 = R$id.mRefresh;
        ((SmartRefreshLayout) findViewById(i2)).m5142I(false);
        this.f24101v = new DialogC3342g(this, getString(R.string.sure_delete_video));
        ((SmartRefreshLayout) findViewById(i2)).m5137N(new AbstractC6203g() { // from class: com.limit.cache.ui.page.mine.r
            @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
            /* renamed from: g */
            public final void mo5089g(AbstractC6190f abstractC6190f) {
                MySheetDetailActivity.m5794Q0(MySheetDetailActivity.this, abstractC6190f);
            }
        });
        m14611z0().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetDetailActivity.m5793R0(MySheetDetailActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tvDelete)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetDetailActivity.m5792S0(MySheetDetailActivity.this, view);
            }
        });
        MySheetDetailAdapter mySheetDetailAdapter = this.f24102w;
        if (mySheetDetailAdapter != null) {
            mySheetDetailAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.mine.q
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                    MySheetDetailActivity.m5791T0(MySheetDetailActivity.this, baseQuickAdapter, view, i3);
                }
            });
        }
        DialogC3342g dialogC3342g = this.f24101v;
        if (dialogC3342g != null) {
            dialogC3342g.m14551g(new DialogC3342g.AbstractC3343a() { // from class: com.limit.cache.ui.page.mine.s
                @Override // com.basics.frame.widget.DialogC3342g.AbstractC3343a
                /* renamed from: a */
                public final void mo5347a() {
                    MySheetDetailActivity.m5790U0(MySheetDetailActivity.this);
                }
            });
        }
        ((CheckBox) findViewById(R$id.rbAll)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetDetailActivity.m5789V0(MySheetDetailActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public static final void m5794Q0(MySheetDetailActivity mySheetDetailActivity, AbstractC6190f abstractC6190f) {
        C7261l.m1863e(mySheetDetailActivity, "this$0");
        C7261l.m1863e(abstractC6190f, "it");
        mySheetDetailActivity.m5796O0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public static final void m5793R0(MySheetDetailActivity mySheetDetailActivity, View view) {
        C7261l.m1863e(mySheetDetailActivity, "this$0");
        mySheetDetailActivity.m5797N0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S0 */
    public static final void m5792S0(MySheetDetailActivity mySheetDetailActivity, View view) {
        C7261l.m1863e(mySheetDetailActivity, "this$0");
        mySheetDetailActivity.m5799L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public static final void m5791T0(MySheetDetailActivity mySheetDetailActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(mySheetDetailActivity, "this$0");
        if (!C3341f.m14558a()) {
            return;
        }
        MySheetDetailAdapter mySheetDetailAdapter = mySheetDetailActivity.f24102w;
        String str = null;
        SheetDetail.VideoSheet item = mySheetDetailAdapter == null ? null : mySheetDetailAdapter.getItem(i);
        MySheetDetailAdapter mySheetDetailAdapter2 = mySheetDetailActivity.f24102w;
        C7261l.m1865c(mySheetDetailAdapter2);
        if (!mySheetDetailAdapter2.m7763b()) {
            MoviesDetailActivity.C5789a c5789a = MoviesDetailActivity.f23811A;
            if (item != null) {
                str = item.getId();
            }
            c5789a.m6184a(mySheetDetailActivity, str);
            return;
        }
        boolean z = true;
        if (item != null) {
            C7261l.m1865c(item);
            item.setCheck(!item.isCheck());
        }
        MySheetDetailAdapter mySheetDetailAdapter3 = mySheetDetailActivity.f24102w;
        if (mySheetDetailAdapter3 != null) {
            mySheetDetailAdapter3.notifyDataSetChanged();
        }
        CheckBox checkBox = (CheckBox) mySheetDetailActivity.findViewById(R$id.rbAll);
        MySheetDetailAdapter mySheetDetailAdapter4 = mySheetDetailActivity.f24102w;
        C7261l.m1865c(mySheetDetailAdapter4);
        List<SheetDetail.VideoSheet> data = mySheetDetailAdapter4.getData();
        C7261l.m1864d(data, "adapter!!.data");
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
    public static final void m5790U0(MySheetDetailActivity mySheetDetailActivity) {
        C7261l.m1863e(mySheetDetailActivity, "this$0");
        MySheetDetailAdapter mySheetDetailAdapter = mySheetDetailActivity.f24102w;
        C7261l.m1865c(mySheetDetailAdapter);
        List<SheetDetail.VideoSheet> data = mySheetDetailAdapter.getData();
        C7261l.m1864d(data, "adapter!!.data");
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            if (((SheetDetail.VideoSheet) obj).isCheck()) {
                arrayList.add(obj);
            }
        }
        mySheetDetailActivity.m5798M0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public static final void m5789V0(MySheetDetailActivity mySheetDetailActivity, View view) {
        C7261l.m1863e(mySheetDetailActivity, "this$0");
        mySheetDetailActivity.m5782c1();
    }

    /* renamed from: c1 */
    private final void m5782c1() {
        MySheetDetailAdapter mySheetDetailAdapter = this.f24102w;
        C7261l.m1865c(mySheetDetailAdapter);
        List<SheetDetail.VideoSheet> data = mySheetDetailAdapter.getData();
        C7261l.m1864d(data, "adapter!!.data");
        for (SheetDetail.VideoSheet videoSheet : data) {
            CheckBox checkBox = (CheckBox) findViewById(R$id.rbAll);
            C7261l.m1865c(checkBox);
            videoSheet.setCheck(checkBox.isChecked());
        }
        MySheetDetailAdapter mySheetDetailAdapter2 = this.f24102w;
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
        this.f24100u = LoadSir.getDefault().register((SmartRefreshLayout) findViewById(R$id.mRefresh), this);
        m14615C0();
        Bundle extras = getIntent().getExtras();
        C7261l.m1865c(extras);
        this.f24103x = extras.getString("id");
        m14612F0(extras.getString("title"));
        m5795P0();
        m5796O0();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        m5796O0();
    }
}
