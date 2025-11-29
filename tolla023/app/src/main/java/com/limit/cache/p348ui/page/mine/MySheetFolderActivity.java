package com.limit.cache.p348ui.page.mine;

import android.content.Intent;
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
import com.limit.cache.adapter.SheetFolderAdapter;
import com.limit.cache.bean.SheetFolder;
import com.limit.cache.bean.SheetFolderList;
import com.limit.cache.dialog.CreateSheetDialog;
import com.limit.cache.p340c.C5446a;
import com.limit.cache.p340c.C5447b;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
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

/* renamed from: com.limit.cache.ui.page.mine.MySheetFolderActivity */
/* loaded from: classes.dex */
public final class MySheetFolderActivity extends BaseActivity implements Callback.OnReloadListener {

    /* renamed from: u */
    private LoadService<Object> f24756u;

    /* renamed from: v */
    private TextView f24757v;

    /* renamed from: w */
    private SheetFolderAdapter f24758w;

    /* renamed from: x */
    private DialogC3413j f24759x;

    /* renamed from: y */
    private CreateSheetDialog f24760y;

    /* renamed from: z */
    private ArrayList<String> f24761z = new ArrayList<>();

    /* renamed from: com.limit.cache.ui.page.mine.MySheetFolderActivity$a */
    /* loaded from: classes.dex */
    public static final class C6226a extends AbstractC5583c<Object> {

        /* renamed from: e */
        final /* synthetic */ List<SheetFolder> f24763e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6226a(List<SheetFolder> list) {
            super(r1, false);
            MySheetFolderActivity.this = r1;
            this.f24763e = list;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            C7603l.m1980e(th, "e");
            super.mo248a(th);
            DialogC3413j dialogC3413j = MySheetFolderActivity.this.f24759x;
            C7603l.m1982c(dialogC3413j);
            dialogC3413j.dismiss();
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            List<SheetFolder> data;
            C7603l.m1980e(obj, "data");
            MySheetFolderActivity mySheetFolderActivity = MySheetFolderActivity.this;
            C1467b0.m21713e(mySheetFolderActivity, mySheetFolderActivity.getString(R.string.delete_success));
            SheetFolderAdapter sheetFolderAdapter = MySheetFolderActivity.this.f24758w;
            if (sheetFolderAdapter != null && (data = sheetFolderAdapter.getData()) != null) {
                data.removeAll(this.f24763e);
            }
            SheetFolderAdapter sheetFolderAdapter2 = MySheetFolderActivity.this.f24758w;
            if (sheetFolderAdapter2 != null) {
                sheetFolderAdapter2.notifyDataSetChanged();
            }
            MySheetFolderActivity.this.m6034b1();
            DialogC3413j dialogC3413j = MySheetFolderActivity.this.f24759x;
            if (dialogC3413j != null) {
                dialogC3413j.dismiss();
            }
            SheetFolderAdapter sheetFolderAdapter3 = MySheetFolderActivity.this.f24758w;
            C7603l.m1982c(sheetFolderAdapter3);
            if (sheetFolderAdapter3.getData().isEmpty()) {
                MySheetFolderActivity.this.m6035a1();
                TextView textView = MySheetFolderActivity.this.f24757v;
                if (textView != null) {
                    textView.setVisibility(4);
                }
                ((CheckBox) MySheetFolderActivity.this.findViewById(R$id.rbAll)).setChecked(false);
                LoadService loadService = MySheetFolderActivity.this.f24756u;
                if (loadService == null) {
                    return;
                }
                loadService.showCallback(C5446a.class);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.MySheetFolderActivity$b */
    /* loaded from: classes.dex */
    public static final class C6227b extends AbstractC7605m implements AbstractC7578l<SheetFolder, CharSequence> {

        /* renamed from: b */
        public static final C6227b f24764b = new C6227b();

        C6227b() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: d */
        public final CharSequence mo368a(SheetFolder sheetFolder) {
            C7603l.m1980e(sheetFolder, "it");
            return sheetFolder.getId();
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.MySheetFolderActivity$c */
    /* loaded from: classes.dex */
    public static final class C6228c extends AbstractC5583c<SheetFolderList> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6228c() {
            super(r2, false);
            MySheetFolderActivity.this = r2;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            C7603l.m1980e(th, "e");
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) MySheetFolderActivity.this.findViewById(R$id.mRefresh);
            C7603l.m1982c(smartRefreshLayout);
            smartRefreshLayout.m5242w();
            LoadService loadService = MySheetFolderActivity.this.f24756u;
            if (loadService == null) {
                return;
            }
            loadService.showCallback(C5447b.class);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(SheetFolderList sheetFolderList) {
            List<SheetFolder> data;
            C7603l.m1980e(sheetFolderList, "data");
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) MySheetFolderActivity.this.findViewById(R$id.mRefresh);
            C7603l.m1982c(smartRefreshLayout);
            smartRefreshLayout.m5242w();
            LoadService loadService = MySheetFolderActivity.this.f24756u;
            if (loadService != null) {
                loadService.showSuccess();
            }
            if (sheetFolderList.getList().isEmpty()) {
                TextView textView = MySheetFolderActivity.this.f24757v;
                if (textView != null) {
                    textView.setVisibility(4);
                }
                SheetFolderAdapter sheetFolderAdapter = MySheetFolderActivity.this.f24758w;
                if (sheetFolderAdapter != null && (data = sheetFolderAdapter.getData()) != null) {
                    data.clear();
                }
                SheetFolderAdapter sheetFolderAdapter2 = MySheetFolderActivity.this.f24758w;
                if (sheetFolderAdapter2 != null) {
                    sheetFolderAdapter2.notifyDataSetChanged();
                }
                LoadService loadService2 = MySheetFolderActivity.this.f24756u;
                if (loadService2 != null) {
                    loadService2.showCallback(C5446a.class);
                }
            } else {
                TextView textView2 = MySheetFolderActivity.this.f24757v;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                SheetFolderAdapter sheetFolderAdapter3 = MySheetFolderActivity.this.f24758w;
                if (sheetFolderAdapter3 != null) {
                    sheetFolderAdapter3.setNewData(sheetFolderList.getList());
                }
                SheetFolderAdapter sheetFolderAdapter4 = MySheetFolderActivity.this.f24758w;
                if (sheetFolderAdapter4 != null) {
                    sheetFolderAdapter4.notifyDataSetChanged();
                }
            }
            MySheetFolderActivity.this.f24761z.clear();
            List<SheetFolder> list = sheetFolderList.getList();
            MySheetFolderActivity mySheetFolderActivity = MySheetFolderActivity.this;
            for (SheetFolder sheetFolder : list) {
                mySheetFolderActivity.f24761z.add(sheetFolder.getVideo_id());
            }
        }
    }

    /* renamed from: X0 */
    private final void m6038X0() {
        CreateSheetDialog createSheetDialog = this.f24760y;
        if (createSheetDialog == null) {
            return;
        }
        createSheetDialog.show(m25370m0(), "sheetDialog");
    }

    /* renamed from: Y0 */
    private final void m6037Y0() {
        SheetFolderAdapter sheetFolderAdapter = this.f24758w;
        C7603l.m1982c(sheetFolderAdapter);
        List<SheetFolder> data = sheetFolderAdapter.getData();
        C7603l.m1981d(data, "adapter!!.data");
        boolean z = false;
        if (!(data instanceof Collection) || !data.isEmpty()) {
            Iterator<T> it = data.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((SheetFolder) it.next()).isCheck()) {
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
        DialogC3413j dialogC3413j = this.f24759x;
        if (dialogC3413j == null) {
            return;
        }
        dialogC3413j.show();
    }

    /* renamed from: Z0 */
    private final void m6036Z0(List<SheetFolder> list) {
        String m2083C;
        m2083C = C7520t.m2083C(list, null, null, null, 0, null, C6227b.f24764b, 31, null);
        C5594i.m7839b().m7859x(m2083C).m2583k(C1493w.m21634f(this)).mo2505d(new C6226a(list));
    }

    /* renamed from: a1 */
    public final void m6035a1() {
        TextView textView = this.f24757v;
        C7603l.m1982c(textView);
        if (C7603l.m1984a(textView.getText().toString(), getString(R.string.edit))) {
            ((RelativeLayout) findViewById(R$id.rlBottom)).setVisibility(0);
            ((TextView) findViewById(R$id.tvBottom)).setVisibility(8);
            TextView textView2 = this.f24757v;
            if (textView2 != null) {
                textView2.setText(R.string.complete);
            }
            SheetFolderAdapter sheetFolderAdapter = this.f24758w;
            if (sheetFolderAdapter == null) {
                return;
            }
            sheetFolderAdapter.m8611b(true);
            return;
        }
        ((RelativeLayout) findViewById(R$id.rlBottom)).setVisibility(8);
        ((TextView) findViewById(R$id.tvBottom)).setVisibility(0);
        TextView textView3 = this.f24757v;
        if (textView3 != null) {
            textView3.setText(R.string.edit);
        }
        SheetFolderAdapter sheetFolderAdapter2 = this.f24758w;
        if (sheetFolderAdapter2 == null) {
            return;
        }
        sheetFolderAdapter2.m8611b(false);
    }

    /* renamed from: b1 */
    public final void m6034b1() {
        C5594i.m7839b().m7966E().m2583k(C1493w.m21634f(this)).mo2505d(new C6228c());
    }

    /* renamed from: c1 */
    private final void m6033c1() {
        this.f24757v = m15554J0();
        this.f24760y = new CreateSheetDialog(this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        int i = R$id.recyclerView;
        ((RecyclerView) findViewById(i)).setLayoutManager(linearLayoutManager);
        this.f24758w = new SheetFolderAdapter(R.layout.item_folder);
        ((RecyclerView) findViewById(i)).setAdapter(this.f24758w);
        m15554J0().setText(R.string.edit);
        int i2 = R$id.mRefresh;
        ((SmartRefreshLayout) findViewById(i2)).m5269I(false);
        this.f24759x = new DialogC3413j(this, getString(R.string.sure_delete_video));
        ((SmartRefreshLayout) findViewById(i2)).m5264N(new AbstractC6545g() { // from class: com.limit.cache.ui.page.mine.y
            {
                MySheetFolderActivity.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
            /* renamed from: p */
            public final void mo5216p(AbstractC6532f abstractC6532f) {
                MySheetFolderActivity.m6032d1(MySheetFolderActivity.this, abstractC6532f);
            }
        });
        TextView textView = this.f24757v;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.v
                {
                    MySheetFolderActivity.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MySheetFolderActivity.m6031e1(MySheetFolderActivity.this, view);
                }
            });
        }
        ((TextView) findViewById(R$id.tvDelete)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.c0
            {
                MySheetFolderActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetFolderActivity.m6030f1(MySheetFolderActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tvBottom)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.a0
            {
                MySheetFolderActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetFolderActivity.m6029g1(MySheetFolderActivity.this, view);
            }
        });
        SheetFolderAdapter sheetFolderAdapter = this.f24758w;
        if (sheetFolderAdapter != null) {
            sheetFolderAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.mine.x
                {
                    MySheetFolderActivity.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                    MySheetFolderActivity.m6028h1(MySheetFolderActivity.this, baseQuickAdapter, view, i3);
                }
            });
        }
        ((CheckBox) findViewById(R$id.rbAll)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.w
            {
                MySheetFolderActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetFolderActivity.m6027i1(MySheetFolderActivity.this, view);
            }
        });
        DialogC3413j dialogC3413j = this.f24759x;
        if (dialogC3413j != null) {
            dialogC3413j.m15475g(new DialogC3413j.AbstractC3414a() { // from class: com.limit.cache.ui.page.mine.z
                {
                    MySheetFolderActivity.this = this;
                }

                @Override // com.basics.frame.widget.DialogC3413j.AbstractC3414a
                /* renamed from: a */
                public final void mo5478a() {
                    MySheetFolderActivity.m6026j1(MySheetFolderActivity.this);
                }
            });
        }
        CreateSheetDialog createSheetDialog = this.f24760y;
        if (createSheetDialog == null) {
            return;
        }
        createSheetDialog.m8124j0(new CreateSheetDialog.AbstractC5512d() { // from class: com.limit.cache.ui.page.mine.b0
            {
                MySheetFolderActivity.this = this;
            }

            @Override // com.limit.cache.dialog.CreateSheetDialog.AbstractC5512d
            /* renamed from: a */
            public final void mo5975a(SheetFolder sheetFolder) {
                MySheetFolderActivity.m6025k1(MySheetFolderActivity.this, sheetFolder);
            }
        });
    }

    /* renamed from: d1 */
    public static final void m6032d1(MySheetFolderActivity mySheetFolderActivity, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(mySheetFolderActivity, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        mySheetFolderActivity.m6034b1();
    }

    /* renamed from: e1 */
    public static final void m6031e1(MySheetFolderActivity mySheetFolderActivity, View view) {
        C7603l.m1980e(mySheetFolderActivity, "this$0");
        mySheetFolderActivity.m6035a1();
    }

    /* renamed from: f1 */
    public static final void m6030f1(MySheetFolderActivity mySheetFolderActivity, View view) {
        C7603l.m1980e(mySheetFolderActivity, "this$0");
        mySheetFolderActivity.m6037Y0();
    }

    /* renamed from: g1 */
    public static final void m6029g1(MySheetFolderActivity mySheetFolderActivity, View view) {
        C7603l.m1980e(mySheetFolderActivity, "this$0");
        mySheetFolderActivity.m6038X0();
    }

    /* renamed from: h1 */
    public static final void m6028h1(MySheetFolderActivity mySheetFolderActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(mySheetFolderActivity, "this$0");
        if (!C3412i.m15482a()) {
            return;
        }
        SheetFolderAdapter sheetFolderAdapter = mySheetFolderActivity.f24758w;
        String str = null;
        SheetFolder item = sheetFolderAdapter == null ? null : sheetFolderAdapter.getItem(i);
        SheetFolderAdapter sheetFolderAdapter2 = mySheetFolderActivity.f24758w;
        C7603l.m1982c(sheetFolderAdapter2);
        if (!sheetFolderAdapter2.f22932a) {
            Bundle bundle = new Bundle();
            bundle.putString("id", item == null ? null : item.getId());
            if (item != null) {
                str = item.getTitle();
            }
            bundle.putString("title", str);
            C5477j.m8321V(mySheetFolderActivity, MySheetDetailActivity.class, bundle);
            return;
        }
        boolean z = true;
        if (item != null) {
            C7603l.m1982c(item);
            item.setCheck(!item.isCheck());
        }
        SheetFolderAdapter sheetFolderAdapter3 = mySheetFolderActivity.f24758w;
        if (sheetFolderAdapter3 != null) {
            sheetFolderAdapter3.notifyDataSetChanged();
        }
        CheckBox checkBox = (CheckBox) mySheetFolderActivity.findViewById(R$id.rbAll);
        SheetFolderAdapter sheetFolderAdapter4 = mySheetFolderActivity.f24758w;
        C7603l.m1982c(sheetFolderAdapter4);
        List<SheetFolder> data = sheetFolderAdapter4.getData();
        C7603l.m1981d(data, "adapter!!.data");
        if (!(data instanceof Collection) || !data.isEmpty()) {
            Iterator<T> it = data.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!((SheetFolder) it.next()).isCheck()) {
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

    /* renamed from: i1 */
    public static final void m6027i1(MySheetFolderActivity mySheetFolderActivity, View view) {
        C7603l.m1980e(mySheetFolderActivity, "this$0");
        mySheetFolderActivity.m6016t1();
    }

    /* renamed from: j1 */
    public static final void m6026j1(MySheetFolderActivity mySheetFolderActivity) {
        C7603l.m1980e(mySheetFolderActivity, "this$0");
        SheetFolderAdapter sheetFolderAdapter = mySheetFolderActivity.f24758w;
        C7603l.m1982c(sheetFolderAdapter);
        List<SheetFolder> data = sheetFolderAdapter.getData();
        C7603l.m1981d(data, "adapter!!.data");
        List<SheetFolder> arrayList = new ArrayList<>();
        for (Object obj : data) {
            if (((SheetFolder) obj).isCheck()) {
                arrayList.add(obj);
            }
        }
        mySheetFolderActivity.m6036Z0(arrayList);
    }

    /* renamed from: k1 */
    public static final void m6025k1(MySheetFolderActivity mySheetFolderActivity, SheetFolder sheetFolder) {
        C7603l.m1980e(mySheetFolderActivity, "this$0");
        LoadService<Object> loadService = mySheetFolderActivity.f24756u;
        if (loadService != null) {
            loadService.showSuccess();
        }
        SheetFolderAdapter sheetFolderAdapter = mySheetFolderActivity.f24758w;
        if (sheetFolderAdapter == null) {
            return;
        }
        sheetFolderAdapter.addData((SheetFolderAdapter) sheetFolder);
    }

    /* renamed from: t1 */
    private final void m6016t1() {
        SheetFolderAdapter sheetFolderAdapter = this.f24758w;
        C7603l.m1982c(sheetFolderAdapter);
        List<SheetFolder> data = sheetFolderAdapter.getData();
        C7603l.m1981d(data, "adapter!!.data");
        for (SheetFolder sheetFolder : data) {
            CheckBox checkBox = (CheckBox) findViewById(R$id.rbAll);
            C7603l.m1982c(checkBox);
            sheetFolder.setCheck(checkBox.isChecked());
        }
        SheetFolderAdapter sheetFolderAdapter2 = this.f24758w;
        if (sheetFolderAdapter2 == null) {
            return;
        }
        sheetFolderAdapter2.notifyDataSetChanged();
    }

    @Override // android.app.Activity
    public void finish() {
        Intent intent = new Intent();
        intent.putStringArrayListExtra("listSheetFolder", this.f24761z);
        setResult(-1, intent);
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_sheet);
        this.f24756u = LoadSir.getDefault().register((SmartRefreshLayout) findViewById(R$id.mRefresh), this);
        m15551M0();
        m15548P0(getString(R.string.my_collect));
        m6033c1();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        m6034b1();
    }

    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m6034b1();
    }
}
