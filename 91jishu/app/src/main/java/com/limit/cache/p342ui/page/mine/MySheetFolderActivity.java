package com.limit.cache.p342ui.page.mine;

import android.content.Intent;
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
import com.limit.cache.adapter.SheetFolderAdapter;
import com.limit.cache.bean.SheetFolder;
import com.limit.cache.bean.SheetFolderList;
import com.limit.cache.dialog.CreateSheetDialog;
import com.limit.cache.p335c.C5353a;
import com.limit.cache.p335c.C5354b;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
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

/* renamed from: com.limit.cache.ui.page.mine.MySheetFolderActivity */
/* loaded from: classes.dex */
public final class MySheetFolderActivity extends BaseActivity implements Callback.OnReloadListener {

    /* renamed from: u */
    private LoadService<Object> f24108u;

    /* renamed from: v */
    private TextView f24109v;

    /* renamed from: w */
    private SheetFolderAdapter f24110w;

    /* renamed from: x */
    private DialogC3342g f24111x;

    /* renamed from: y */
    private CreateSheetDialog f24112y;

    /* renamed from: z */
    private ArrayList<String> f24113z = new ArrayList<>();

    /* renamed from: com.limit.cache.ui.page.mine.MySheetFolderActivity$a */
    /* loaded from: classes.dex */
    public static final class C5933a extends AbstractC5471c<Object> {

        /* renamed from: e */
        final /* synthetic */ List<SheetFolder> f24115e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5933a(List<SheetFolder> list) {
            super(MySheetFolderActivity.this, false);
            this.f24115e = list;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            C7261l.m1863e(th, "e");
            super.mo216a(th);
            DialogC3342g dialogC3342g = MySheetFolderActivity.this.f24111x;
            C7261l.m1865c(dialogC3342g);
            dialogC3342g.dismiss();
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            List<SheetFolder> data;
            C7261l.m1863e(obj, "data");
            MySheetFolderActivity mySheetFolderActivity = MySheetFolderActivity.this;
            C1483z.m20581e(mySheetFolderActivity, mySheetFolderActivity.getString(R.string.delete_success));
            SheetFolderAdapter sheetFolderAdapter = MySheetFolderActivity.this.f24110w;
            if (sheetFolderAdapter != null && (data = sheetFolderAdapter.getData()) != null) {
                data.removeAll(this.f24115e);
            }
            SheetFolderAdapter sheetFolderAdapter2 = MySheetFolderActivity.this.f24110w;
            if (sheetFolderAdapter2 != null) {
                sheetFolderAdapter2.notifyDataSetChanged();
            }
            MySheetFolderActivity.this.m5768R0();
            DialogC3342g dialogC3342g = MySheetFolderActivity.this.f24111x;
            if (dialogC3342g != null) {
                dialogC3342g.dismiss();
            }
            SheetFolderAdapter sheetFolderAdapter3 = MySheetFolderActivity.this.f24110w;
            C7261l.m1865c(sheetFolderAdapter3);
            if (sheetFolderAdapter3.getData().isEmpty()) {
                MySheetFolderActivity.this.m5769Q0();
                TextView textView = MySheetFolderActivity.this.f24109v;
                if (textView != null) {
                    textView.setVisibility(4);
                }
                ((CheckBox) MySheetFolderActivity.this.findViewById(R$id.rbAll)).setChecked(false);
                LoadService loadService = MySheetFolderActivity.this.f24108u;
                if (loadService == null) {
                    return;
                }
                loadService.showCallback(C5353a.class);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.MySheetFolderActivity$b */
    /* loaded from: classes.dex */
    public static final class C5934b extends AbstractC7263m implements AbstractC7236l<SheetFolder, CharSequence> {

        /* renamed from: b */
        public static final C5934b f24116b = new C5934b();

        C5934b() {
            super(1);
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: d */
        public final CharSequence mo336a(SheetFolder sheetFolder) {
            C7261l.m1863e(sheetFolder, "it");
            return sheetFolder.getId();
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.MySheetFolderActivity$c */
    /* loaded from: classes.dex */
    public static final class C5935c extends AbstractC5471c<SheetFolderList> {
        C5935c() {
            super(MySheetFolderActivity.this, false);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            C7261l.m1863e(th, "e");
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) MySheetFolderActivity.this.findViewById(R$id.mRefresh);
            C7261l.m1865c(smartRefreshLayout);
            smartRefreshLayout.m5115w();
            LoadService loadService = MySheetFolderActivity.this.f24108u;
            if (loadService == null) {
                return;
            }
            loadService.showCallback(C5354b.class);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(SheetFolderList sheetFolderList) {
            List<SheetFolder> data;
            C7261l.m1863e(sheetFolderList, "data");
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) MySheetFolderActivity.this.findViewById(R$id.mRefresh);
            C7261l.m1865c(smartRefreshLayout);
            smartRefreshLayout.m5115w();
            LoadService loadService = MySheetFolderActivity.this.f24108u;
            if (loadService != null) {
                loadService.showSuccess();
            }
            if (sheetFolderList.getList().isEmpty()) {
                TextView textView = MySheetFolderActivity.this.f24109v;
                if (textView != null) {
                    textView.setVisibility(4);
                }
                SheetFolderAdapter sheetFolderAdapter = MySheetFolderActivity.this.f24110w;
                if (sheetFolderAdapter != null && (data = sheetFolderAdapter.getData()) != null) {
                    data.clear();
                }
                SheetFolderAdapter sheetFolderAdapter2 = MySheetFolderActivity.this.f24110w;
                if (sheetFolderAdapter2 != null) {
                    sheetFolderAdapter2.notifyDataSetChanged();
                }
                LoadService loadService2 = MySheetFolderActivity.this.f24108u;
                if (loadService2 != null) {
                    loadService2.showCallback(C5353a.class);
                }
            } else {
                TextView textView2 = MySheetFolderActivity.this.f24109v;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                SheetFolderAdapter sheetFolderAdapter3 = MySheetFolderActivity.this.f24110w;
                if (sheetFolderAdapter3 != null) {
                    sheetFolderAdapter3.setNewData(sheetFolderList.getList());
                }
                SheetFolderAdapter sheetFolderAdapter4 = MySheetFolderActivity.this.f24110w;
                if (sheetFolderAdapter4 != null) {
                    sheetFolderAdapter4.notifyDataSetChanged();
                }
            }
            MySheetFolderActivity.this.f24113z.clear();
            List<SheetFolder> list = sheetFolderList.getList();
            MySheetFolderActivity mySheetFolderActivity = MySheetFolderActivity.this;
            for (SheetFolder sheetFolder : list) {
                mySheetFolderActivity.f24113z.add(sheetFolder.getVideo_id());
            }
        }
    }

    /* renamed from: N0 */
    private final void m5772N0() {
        CreateSheetDialog createSheetDialog = this.f24112y;
        if (createSheetDialog == null) {
            return;
        }
        createSheetDialog.show(m24335c0(), "sheetDialog");
    }

    /* renamed from: O0 */
    private final void m5771O0() {
        SheetFolderAdapter sheetFolderAdapter = this.f24110w;
        C7261l.m1865c(sheetFolderAdapter);
        List<SheetFolder> data = sheetFolderAdapter.getData();
        C7261l.m1864d(data, "adapter!!.data");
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
            C1483z.m20581e(this, getResources().getString(R.string.please_choose_mv));
            return;
        }
        DialogC3342g dialogC3342g = this.f24111x;
        if (dialogC3342g == null) {
            return;
        }
        dialogC3342g.show();
    }

    /* renamed from: P0 */
    private final void m5770P0(List<SheetFolder> list) {
        String m1967A;
        m1967A = C7178t.m1967A(list, null, null, null, 0, null, C5934b.f24116b, 31, null);
        C5482i.m7101b().m7127u(m1967A).m2454k(C1477v.m20621f(this)).mo2376d(new C5933a(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public final void m5769Q0() {
        TextView textView = this.f24109v;
        C7261l.m1865c(textView);
        if (C7261l.m1867a(textView.getText().toString(), getString(R.string.edit))) {
            ((RelativeLayout) findViewById(R$id.rlBottom)).setVisibility(0);
            ((TextView) findViewById(R$id.tvBottom)).setVisibility(8);
            TextView textView2 = this.f24109v;
            if (textView2 != null) {
                textView2.setText(R.string.complete);
            }
            SheetFolderAdapter sheetFolderAdapter = this.f24110w;
            if (sheetFolderAdapter == null) {
                return;
            }
            sheetFolderAdapter.m7742b(true);
            return;
        }
        ((RelativeLayout) findViewById(R$id.rlBottom)).setVisibility(8);
        ((TextView) findViewById(R$id.tvBottom)).setVisibility(0);
        TextView textView3 = this.f24109v;
        if (textView3 != null) {
            textView3.setText(R.string.edit);
        }
        SheetFolderAdapter sheetFolderAdapter2 = this.f24110w;
        if (sheetFolderAdapter2 == null) {
            return;
        }
        sheetFolderAdapter2.m7742b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public final void m5768R0() {
        C5482i.m7101b().m7117z().m2454k(C1477v.m20621f(this)).mo2376d(new C5935c());
    }

    /* renamed from: S0 */
    private final void m5767S0() {
        this.f24109v = m14611z0();
        this.f24112y = new CreateSheetDialog(this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        int i = R$id.recyclerView;
        ((RecyclerView) findViewById(i)).setLayoutManager(linearLayoutManager);
        this.f24110w = new SheetFolderAdapter(R.layout.item_folder);
        ((RecyclerView) findViewById(i)).setAdapter(this.f24110w);
        m14611z0().setText(R.string.edit);
        int i2 = R$id.mRefresh;
        ((SmartRefreshLayout) findViewById(i2)).m5142I(false);
        this.f24111x = new DialogC3342g(this, getString(R.string.sure_delete_video));
        ((SmartRefreshLayout) findViewById(i2)).m5137N(new AbstractC6203g() { // from class: com.limit.cache.ui.page.mine.y
            @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
            /* renamed from: g */
            public final void mo5089g(AbstractC6190f abstractC6190f) {
                MySheetFolderActivity.m5766T0(MySheetFolderActivity.this, abstractC6190f);
            }
        });
        TextView textView = this.f24109v;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MySheetFolderActivity.m5765U0(MySheetFolderActivity.this, view);
                }
            });
        }
        ((TextView) findViewById(R$id.tvDelete)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetFolderActivity.m5764V0(MySheetFolderActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tvBottom)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetFolderActivity.m5763W0(MySheetFolderActivity.this, view);
            }
        });
        SheetFolderAdapter sheetFolderAdapter = this.f24110w;
        if (sheetFolderAdapter != null) {
            sheetFolderAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.mine.x
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                    MySheetFolderActivity.m5762X0(MySheetFolderActivity.this, baseQuickAdapter, view, i3);
                }
            });
        }
        ((CheckBox) findViewById(R$id.rbAll)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetFolderActivity.m5761Y0(MySheetFolderActivity.this, view);
            }
        });
        DialogC3342g dialogC3342g = this.f24111x;
        if (dialogC3342g != null) {
            dialogC3342g.m14551g(new DialogC3342g.AbstractC3343a() { // from class: com.limit.cache.ui.page.mine.z
                @Override // com.basics.frame.widget.DialogC3342g.AbstractC3343a
                /* renamed from: a */
                public final void mo5347a() {
                    MySheetFolderActivity.m5760Z0(MySheetFolderActivity.this);
                }
            });
        }
        CreateSheetDialog createSheetDialog = this.f24112y;
        if (createSheetDialog == null) {
            return;
        }
        createSheetDialog.m7333e0(new CreateSheetDialog.AbstractC5412d() { // from class: com.limit.cache.ui.page.mine.b0
            @Override // com.limit.cache.dialog.CreateSheetDialog.AbstractC5412d
            /* renamed from: a */
            public final void mo5709a(SheetFolder sheetFolder) {
                MySheetFolderActivity.m5759a1(MySheetFolderActivity.this, sheetFolder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public static final void m5766T0(MySheetFolderActivity mySheetFolderActivity, AbstractC6190f abstractC6190f) {
        C7261l.m1863e(mySheetFolderActivity, "this$0");
        C7261l.m1863e(abstractC6190f, "it");
        mySheetFolderActivity.m5768R0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public static final void m5765U0(MySheetFolderActivity mySheetFolderActivity, View view) {
        C7261l.m1863e(mySheetFolderActivity, "this$0");
        mySheetFolderActivity.m5769Q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public static final void m5764V0(MySheetFolderActivity mySheetFolderActivity, View view) {
        C7261l.m1863e(mySheetFolderActivity, "this$0");
        mySheetFolderActivity.m5771O0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public static final void m5763W0(MySheetFolderActivity mySheetFolderActivity, View view) {
        C7261l.m1863e(mySheetFolderActivity, "this$0");
        mySheetFolderActivity.m5772N0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public static final void m5762X0(MySheetFolderActivity mySheetFolderActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(mySheetFolderActivity, "this$0");
        if (!C3341f.m14558a()) {
            return;
        }
        SheetFolderAdapter sheetFolderAdapter = mySheetFolderActivity.f24110w;
        String str = null;
        SheetFolder item = sheetFolderAdapter == null ? null : sheetFolderAdapter.getItem(i);
        SheetFolderAdapter sheetFolderAdapter2 = mySheetFolderActivity.f24110w;
        C7261l.m1865c(sheetFolderAdapter2);
        if (!sheetFolderAdapter2.f22725a) {
            Bundle bundle = new Bundle();
            bundle.putString("id", item == null ? null : item.getId());
            if (item != null) {
                str = item.getTitle();
            }
            bundle.putString("title", str);
            C5377i.m7523O(mySheetFolderActivity, MySheetDetailActivity.class, bundle);
            return;
        }
        boolean z = true;
        if (item != null) {
            C7261l.m1865c(item);
            item.setCheck(!item.isCheck());
        }
        SheetFolderAdapter sheetFolderAdapter3 = mySheetFolderActivity.f24110w;
        if (sheetFolderAdapter3 != null) {
            sheetFolderAdapter3.notifyDataSetChanged();
        }
        CheckBox checkBox = (CheckBox) mySheetFolderActivity.findViewById(R$id.rbAll);
        SheetFolderAdapter sheetFolderAdapter4 = mySheetFolderActivity.f24110w;
        C7261l.m1865c(sheetFolderAdapter4);
        List<SheetFolder> data = sheetFolderAdapter4.getData();
        C7261l.m1864d(data, "adapter!!.data");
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public static final void m5761Y0(MySheetFolderActivity mySheetFolderActivity, View view) {
        C7261l.m1863e(mySheetFolderActivity, "this$0");
        mySheetFolderActivity.m5750j1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z0 */
    public static final void m5760Z0(MySheetFolderActivity mySheetFolderActivity) {
        C7261l.m1863e(mySheetFolderActivity, "this$0");
        SheetFolderAdapter sheetFolderAdapter = mySheetFolderActivity.f24110w;
        C7261l.m1865c(sheetFolderAdapter);
        List<SheetFolder> data = sheetFolderAdapter.getData();
        C7261l.m1864d(data, "adapter!!.data");
        List<SheetFolder> arrayList = new ArrayList<>();
        for (Object obj : data) {
            if (((SheetFolder) obj).isCheck()) {
                arrayList.add(obj);
            }
        }
        mySheetFolderActivity.m5770P0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a1 */
    public static final void m5759a1(MySheetFolderActivity mySheetFolderActivity, SheetFolder sheetFolder) {
        C7261l.m1863e(mySheetFolderActivity, "this$0");
        LoadService<Object> loadService = mySheetFolderActivity.f24108u;
        if (loadService != null) {
            loadService.showSuccess();
        }
        SheetFolderAdapter sheetFolderAdapter = mySheetFolderActivity.f24110w;
        if (sheetFolderAdapter == null) {
            return;
        }
        sheetFolderAdapter.addData((SheetFolderAdapter) sheetFolder);
    }

    /* renamed from: j1 */
    private final void m5750j1() {
        SheetFolderAdapter sheetFolderAdapter = this.f24110w;
        C7261l.m1865c(sheetFolderAdapter);
        List<SheetFolder> data = sheetFolderAdapter.getData();
        C7261l.m1864d(data, "adapter!!.data");
        for (SheetFolder sheetFolder : data) {
            CheckBox checkBox = (CheckBox) findViewById(R$id.rbAll);
            C7261l.m1865c(checkBox);
            sheetFolder.setCheck(checkBox.isChecked());
        }
        SheetFolderAdapter sheetFolderAdapter2 = this.f24110w;
        if (sheetFolderAdapter2 == null) {
            return;
        }
        sheetFolderAdapter2.notifyDataSetChanged();
    }

    @Override // android.app.Activity
    public void finish() {
        Intent intent = new Intent();
        intent.putStringArrayListExtra("listSheetFolder", this.f24113z);
        setResult(-1, intent);
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_sheet);
        this.f24108u = LoadSir.getDefault().register((SmartRefreshLayout) findViewById(R$id.mRefresh), this);
        m14615C0();
        m14612F0(getString(R.string.my_collect));
        m5767S0();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        m5768R0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m5768R0();
    }
}
