package com.limit.cache.p343ui.page.mine;

import android.content.Intent;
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
import com.limit.cache.adapter.SheetFolderAdapter;
import com.limit.cache.bean.SheetFolder;
import com.limit.cache.bean.SheetFolderList;
import com.limit.cache.dialog.CreateSheetDialog;
import com.limit.cache.p336c.C5328a;
import com.limit.cache.p336c.C5329b;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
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

/* renamed from: com.limit.cache.ui.page.mine.MySheetFolderActivity */
/* loaded from: classes.dex */
public final class MySheetFolderActivity extends BaseActivity implements Callback.OnReloadListener {

    /* renamed from: u */
    private LoadService<Object> f21956u;

    /* renamed from: v */
    private TextView f21957v;

    /* renamed from: w */
    private SheetFolderAdapter f21958w;

    /* renamed from: x */
    private DialogC3324g f21959x;

    /* renamed from: y */
    private CreateSheetDialog f21960y;

    /* renamed from: z */
    private ArrayList<String> f21961z = new ArrayList<>();

    /* renamed from: com.limit.cache.ui.page.mine.MySheetFolderActivity$a */
    /* loaded from: classes.dex */
    public static final class C5906a extends AbstractC5445c<Object> {

        /* renamed from: e */
        final /* synthetic */ List<SheetFolder> f21963e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5906a(List<SheetFolder> list) {
            super(r1, false);
            MySheetFolderActivity.this = r1;
            this.f21963e = list;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            C7234l.m30617e(th, "e");
            super.mo10572a(th);
            DialogC3324g dialogC3324g = MySheetFolderActivity.this.f21959x;
            C7234l.m30615c(dialogC3324g);
            dialogC3324g.dismiss();
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            List<SheetFolder> data;
            C7234l.m30617e(obj, "data");
            MySheetFolderActivity mySheetFolderActivity = MySheetFolderActivity.this;
            C1465z.m7463e(mySheetFolderActivity, mySheetFolderActivity.getString(R.string.delete_success));
            SheetFolderAdapter sheetFolderAdapter = MySheetFolderActivity.this.f21958w;
            if (sheetFolderAdapter != null && (data = sheetFolderAdapter.getData()) != null) {
                data.removeAll(this.f21963e);
            }
            SheetFolderAdapter sheetFolderAdapter2 = MySheetFolderActivity.this.f21958w;
            if (sheetFolderAdapter2 != null) {
                sheetFolderAdapter2.notifyDataSetChanged();
            }
            MySheetFolderActivity.this.m26026R0();
            DialogC3324g dialogC3324g = MySheetFolderActivity.this.f21959x;
            if (dialogC3324g != null) {
                dialogC3324g.dismiss();
            }
            SheetFolderAdapter sheetFolderAdapter3 = MySheetFolderActivity.this.f21958w;
            C7234l.m30615c(sheetFolderAdapter3);
            if (sheetFolderAdapter3.getData().isEmpty()) {
                MySheetFolderActivity.this.m26025Q0();
                TextView textView = MySheetFolderActivity.this.f21957v;
                if (textView != null) {
                    textView.setVisibility(4);
                }
                ((CheckBox) MySheetFolderActivity.this.findViewById(R$id.rbAll)).setChecked(false);
                LoadService loadService = MySheetFolderActivity.this.f21956u;
                if (loadService == null) {
                    return;
                }
                loadService.showCallback(C5328a.class);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.MySheetFolderActivity$b */
    /* loaded from: classes.dex */
    public static final class C5907b extends AbstractC7236m implements AbstractC7209l<SheetFolder, CharSequence> {

        /* renamed from: b */
        public static final C5907b f21964b = new C5907b();

        C5907b() {
            super(1);
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: d */
        public final CharSequence mo21298a(SheetFolder sheetFolder) {
            C7234l.m30617e(sheetFolder, "it");
            return sheetFolder.getId();
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.MySheetFolderActivity$c */
    /* loaded from: classes.dex */
    public static final class C5908c extends AbstractC5445c<SheetFolderList> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5908c() {
            super(r2, false);
            MySheetFolderActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            C7234l.m30617e(th, "e");
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) MySheetFolderActivity.this.findViewById(R$id.mRefresh);
            C7234l.m30615c(smartRefreshLayout);
            smartRefreshLayout.mo22393w();
            LoadService loadService = MySheetFolderActivity.this.f21956u;
            if (loadService == null) {
                return;
            }
            loadService.showCallback(C5329b.class);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(SheetFolderList sheetFolderList) {
            List<SheetFolder> data;
            C7234l.m30617e(sheetFolderList, "data");
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) MySheetFolderActivity.this.findViewById(R$id.mRefresh);
            C7234l.m30615c(smartRefreshLayout);
            smartRefreshLayout.mo22393w();
            LoadService loadService = MySheetFolderActivity.this.f21956u;
            if (loadService != null) {
                loadService.showSuccess();
            }
            if (sheetFolderList.getList().isEmpty()) {
                TextView textView = MySheetFolderActivity.this.f21957v;
                if (textView != null) {
                    textView.setVisibility(4);
                }
                SheetFolderAdapter sheetFolderAdapter = MySheetFolderActivity.this.f21958w;
                if (sheetFolderAdapter != null && (data = sheetFolderAdapter.getData()) != null) {
                    data.clear();
                }
                SheetFolderAdapter sheetFolderAdapter2 = MySheetFolderActivity.this.f21958w;
                if (sheetFolderAdapter2 != null) {
                    sheetFolderAdapter2.notifyDataSetChanged();
                }
                LoadService loadService2 = MySheetFolderActivity.this.f21956u;
                if (loadService2 != null) {
                    loadService2.showCallback(C5328a.class);
                }
            } else {
                TextView textView2 = MySheetFolderActivity.this.f21957v;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                SheetFolderAdapter sheetFolderAdapter3 = MySheetFolderActivity.this.f21958w;
                if (sheetFolderAdapter3 != null) {
                    sheetFolderAdapter3.setNewData(sheetFolderList.getList());
                }
                SheetFolderAdapter sheetFolderAdapter4 = MySheetFolderActivity.this.f21958w;
                if (sheetFolderAdapter4 != null) {
                    sheetFolderAdapter4.notifyDataSetChanged();
                }
            }
            MySheetFolderActivity.this.f21961z.clear();
            List<SheetFolder> list = sheetFolderList.getList();
            MySheetFolderActivity mySheetFolderActivity = MySheetFolderActivity.this;
            for (SheetFolder sheetFolder : list) {
                mySheetFolderActivity.f21961z.add(sheetFolder.getVideo_id());
            }
        }
    }

    /* renamed from: N0 */
    private final void m26022N0() {
        CreateSheetDialog createSheetDialog = this.f21960y;
        if (createSheetDialog == null) {
            return;
        }
        createSheetDialog.show(mo3155c0(), "sheetDialog");
    }

    /* renamed from: O0 */
    private final void m26023O0() {
        SheetFolderAdapter sheetFolderAdapter = this.f21958w;
        C7234l.m30615c(sheetFolderAdapter);
        List<SheetFolder> data = sheetFolderAdapter.getData();
        C7234l.m30616d(data, "adapter!!.data");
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
            C1465z.m7463e(this, getResources().getString(R.string.please_choose_mv));
            return;
        }
        DialogC3324g dialogC3324g = this.f21959x;
        if (dialogC3324g == null) {
            return;
        }
        dialogC3324g.show();
    }

    /* renamed from: P0 */
    private final void m26024P0(List<SheetFolder> list) {
        String m30499A;
        m30499A = C7151t.m30499A(list, null, null, null, 0, null, C5907b.f21964b, 31, null);
        C5456i.m24297b().mo21064u(m30499A).mo24599k(C1459v.m7424f(this)).mo24598d(new C5906a(list));
    }

    /* renamed from: Q0 */
    public final void m26025Q0() {
        TextView textView = this.f21957v;
        C7234l.m30615c(textView);
        if (C7234l.m30613a(textView.getText().toString(), getString(R.string.edit))) {
            ((RelativeLayout) findViewById(R$id.rlBottom)).setVisibility(0);
            ((TextView) findViewById(R$id.tvBottom)).setVisibility(8);
            TextView textView2 = this.f21957v;
            if (textView2 != null) {
                textView2.setText(R.string.complete);
            }
            SheetFolderAdapter sheetFolderAdapter = this.f21958w;
            if (sheetFolderAdapter == null) {
                return;
            }
            sheetFolderAdapter.mo19301b(true);
            return;
        }
        ((RelativeLayout) findViewById(R$id.rlBottom)).setVisibility(8);
        ((TextView) findViewById(R$id.tvBottom)).setVisibility(0);
        TextView textView3 = this.f21957v;
        if (textView3 != null) {
            textView3.setText(R.string.edit);
        }
        SheetFolderAdapter sheetFolderAdapter2 = this.f21958w;
        if (sheetFolderAdapter2 == null) {
            return;
        }
        sheetFolderAdapter2.mo19301b(false);
    }

    /* renamed from: R0 */
    public final void m26026R0() {
        C5456i.m24297b().mo21074z().mo24599k(C1459v.m7424f(this)).mo24598d(new C5908c());
    }

    /* renamed from: S0 */
    private final void m26027S0() {
        this.f21957v = mo12191z0();
        this.f21960y = new CreateSheetDialog(this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        int i = R$id.recyclerView;
        ((RecyclerView) findViewById(i)).setLayoutManager(linearLayoutManager);
        this.f21958w = new SheetFolderAdapter(R.layout.item_folder);
        ((RecyclerView) findViewById(i)).setAdapter(this.f21958w);
        mo12191z0().setText(R.string.edit);
        int i2 = R$id.mRefresh;
        ((SmartRefreshLayout) findViewById(i2)).mo22350I(false);
        this.f21959x = new DialogC3324g(this, getString(R.string.sure_delete_video));
        ((SmartRefreshLayout) findViewById(i2)).mo22355N(new AbstractC6176g() { // from class: com.limit.cache.ui.page.mine.y
            {
                MySheetFolderActivity.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
            /* renamed from: g */
            public final void mo20900g(AbstractC6163f abstractC6163f) {
                MySheetFolderActivity.m26028T0(MySheetFolderActivity.this, abstractC6163f);
            }
        });
        TextView textView = this.f21957v;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.v
                {
                    MySheetFolderActivity.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MySheetFolderActivity.m26029U0(MySheetFolderActivity.this, view);
                }
            });
        }
        ((TextView) findViewById(R$id.tvDelete)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.c0
            {
                MySheetFolderActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetFolderActivity.m26030V0(MySheetFolderActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tvBottom)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.a0
            {
                MySheetFolderActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetFolderActivity.m26031W0(MySheetFolderActivity.this, view);
            }
        });
        SheetFolderAdapter sheetFolderAdapter = this.f21958w;
        if (sheetFolderAdapter != null) {
            sheetFolderAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.mine.x
                {
                    MySheetFolderActivity.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                    MySheetFolderActivity.m26032X0(MySheetFolderActivity.this, baseQuickAdapter, view, i3);
                }
            });
        }
        ((CheckBox) findViewById(R$id.rbAll)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.w
            {
                MySheetFolderActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetFolderActivity.m26033Y0(MySheetFolderActivity.this, view);
            }
        });
        DialogC3324g dialogC3324g = this.f21959x;
        if (dialogC3324g != null) {
            dialogC3324g.mo12559g(new DialogC3324g.AbstractC3325a() { // from class: com.limit.cache.ui.page.mine.z
                {
                    MySheetFolderActivity.this = this;
                }

                @Override // com.basics.frame.widget.DialogC3324g.AbstractC3325a
                /* renamed from: a */
                public final void mo12564a() {
                    MySheetFolderActivity.m26034Z0(MySheetFolderActivity.this);
                }
            });
        }
        CreateSheetDialog createSheetDialog = this.f21960y;
        if (createSheetDialog == null) {
            return;
        }
        createSheetDialog.mo20887e0(new CreateSheetDialog.AbstractC5387d() { // from class: com.limit.cache.ui.page.mine.b0
            {
                MySheetFolderActivity.this = this;
            }

            @Override // com.limit.cache.dialog.CreateSheetDialog.AbstractC5387d
            /* renamed from: a */
            public final void mo20890a(SheetFolder sheetFolder) {
                MySheetFolderActivity.m26035a1(MySheetFolderActivity.this, sheetFolder);
            }
        });
    }

    /* renamed from: T0 */
    public static final void m26028T0(MySheetFolderActivity mySheetFolderActivity, AbstractC6163f abstractC6163f) {
        C7234l.m30617e(mySheetFolderActivity, "this$0");
        C7234l.m30617e(abstractC6163f, "it");
        mySheetFolderActivity.m26026R0();
    }

    /* renamed from: U0 */
    public static final void m26029U0(MySheetFolderActivity mySheetFolderActivity, View view) {
        C7234l.m30617e(mySheetFolderActivity, "this$0");
        mySheetFolderActivity.m26025Q0();
    }

    /* renamed from: V0 */
    public static final void m26030V0(MySheetFolderActivity mySheetFolderActivity, View view) {
        C7234l.m30617e(mySheetFolderActivity, "this$0");
        mySheetFolderActivity.m26023O0();
    }

    /* renamed from: W0 */
    public static final void m26031W0(MySheetFolderActivity mySheetFolderActivity, View view) {
        C7234l.m30617e(mySheetFolderActivity, "this$0");
        mySheetFolderActivity.m26022N0();
    }

    /* renamed from: X0 */
    public static final void m26032X0(MySheetFolderActivity mySheetFolderActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(mySheetFolderActivity, "this$0");
        if (!C3323f.m15249a()) {
            return;
        }
        SheetFolderAdapter sheetFolderAdapter = mySheetFolderActivity.f21958w;
        String str = null;
        SheetFolder item = sheetFolderAdapter == null ? null : sheetFolderAdapter.getItem(i);
        SheetFolderAdapter sheetFolderAdapter2 = mySheetFolderActivity.f21958w;
        C7234l.m30615c(sheetFolderAdapter2);
        if (!sheetFolderAdapter2.f20572a) {
            Bundle bundle = new Bundle();
            bundle.putString("id", item == null ? null : item.getId());
            if (item != null) {
                str = item.getTitle();
            }
            bundle.putString("title", str);
            C5352i.m23813O(mySheetFolderActivity, MySheetDetailActivity.class, bundle);
            return;
        }
        boolean z = true;
        if (item != null) {
            C7234l.m30615c(item);
            item.setCheck(!item.isCheck());
        }
        SheetFolderAdapter sheetFolderAdapter3 = mySheetFolderActivity.f21958w;
        if (sheetFolderAdapter3 != null) {
            sheetFolderAdapter3.notifyDataSetChanged();
        }
        CheckBox checkBox = (CheckBox) mySheetFolderActivity.findViewById(R$id.rbAll);
        SheetFolderAdapter sheetFolderAdapter4 = mySheetFolderActivity.f21958w;
        C7234l.m30615c(sheetFolderAdapter4);
        List<SheetFolder> data = sheetFolderAdapter4.getData();
        C7234l.m30616d(data, "adapter!!.data");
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

    /* renamed from: Y0 */
    public static final void m26033Y0(MySheetFolderActivity mySheetFolderActivity, View view) {
        C7234l.m30617e(mySheetFolderActivity, "this$0");
        mySheetFolderActivity.m26044j1();
    }

    /* renamed from: Z0 */
    public static final void m26034Z0(MySheetFolderActivity mySheetFolderActivity) {
        C7234l.m30617e(mySheetFolderActivity, "this$0");
        SheetFolderAdapter sheetFolderAdapter = mySheetFolderActivity.f21958w;
        C7234l.m30615c(sheetFolderAdapter);
        List<SheetFolder> data = sheetFolderAdapter.getData();
        C7234l.m30616d(data, "adapter!!.data");
        List<SheetFolder> arrayList = new ArrayList<>();
        for (Object obj : data) {
            if (((SheetFolder) obj).isCheck()) {
                arrayList.add(obj);
            }
        }
        mySheetFolderActivity.m26024P0(arrayList);
    }

    /* renamed from: a1 */
    public static final void m26035a1(MySheetFolderActivity mySheetFolderActivity, SheetFolder sheetFolder) {
        C7234l.m30617e(mySheetFolderActivity, "this$0");
        LoadService<Object> loadService = mySheetFolderActivity.f21956u;
        if (loadService != null) {
            loadService.showSuccess();
        }
        SheetFolderAdapter sheetFolderAdapter = mySheetFolderActivity.f21958w;
        if (sheetFolderAdapter == null) {
            return;
        }
        sheetFolderAdapter.addData((SheetFolderAdapter) sheetFolder);
    }

    /* renamed from: j1 */
    private final void m26044j1() {
        SheetFolderAdapter sheetFolderAdapter = this.f21958w;
        C7234l.m30615c(sheetFolderAdapter);
        List<SheetFolder> data = sheetFolderAdapter.getData();
        C7234l.m30616d(data, "adapter!!.data");
        for (SheetFolder sheetFolder : data) {
            CheckBox checkBox = (CheckBox) findViewById(R$id.rbAll);
            C7234l.m30615c(checkBox);
            sheetFolder.setCheck(checkBox.isChecked());
        }
        SheetFolderAdapter sheetFolderAdapter2 = this.f21958w;
        if (sheetFolderAdapter2 == null) {
            return;
        }
        sheetFolderAdapter2.notifyDataSetChanged();
    }

    @Override // android.app.Activity
    public void finish() {
        Intent intent = new Intent();
        intent.putStringArrayListExtra("listSheetFolder", this.f21961z);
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
        this.f21956u = LoadSir.getDefault().register((SmartRefreshLayout) findViewById(R$id.mRefresh), this);
        mo12188C0();
        mo12190F0(getString(R.string.my_collect));
        m26027S0();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        m26026R0();
    }

    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m26026R0();
    }
}
