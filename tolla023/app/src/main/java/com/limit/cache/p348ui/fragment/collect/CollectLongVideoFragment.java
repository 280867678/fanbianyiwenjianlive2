package com.limit.cache.p348ui.fragment.collect;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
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
import com.limit.cache.p348ui.page.mine.MySheetDetailActivity;
import com.limit.cache.p348ui.widget.DragBtnView;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p430s.C7520t;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.collect.CollectLongVideoFragment */
/* loaded from: classes.dex */
public final class CollectLongVideoFragment extends LazyFragment {

    /* renamed from: f */
    public static final C5802a f23904f = new C5802a(null);

    /* renamed from: g */
    private LoadService<?> f23905g;

    /* renamed from: h */
    private DragBtnView f23906h;

    /* renamed from: i */
    private SheetFolderAdapter f23907i;

    /* renamed from: j */
    private DialogC3413j f23908j;

    /* renamed from: k */
    private CreateSheetDialog f23909k;

    /* renamed from: l */
    private ArrayList<String> f23910l = new ArrayList<>();

    /* renamed from: com.limit.cache.ui.fragment.collect.CollectLongVideoFragment$a */
    /* loaded from: classes.dex */
    public static final class C5802a {
        private C5802a() {
        }

        public /* synthetic */ C5802a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final CollectLongVideoFragment m7084a(int i, String str) {
            CollectLongVideoFragment collectLongVideoFragment = new CollectLongVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            bundle.putString("id", str);
            collectLongVideoFragment.setArguments(bundle);
            return collectLongVideoFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.collect.CollectLongVideoFragment$b */
    /* loaded from: classes.dex */
    public static final class C5803b extends AbstractC5583c<Object> {

        /* renamed from: e */
        final /* synthetic */ List<SheetFolder> f23912e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5803b(List<SheetFolder> list, Context context) {
            super((Activity) context, false);
            CollectLongVideoFragment.this = r1;
            this.f23912e = list;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            C7603l.m1980e(th, "e");
            super.mo248a(th);
            DialogC3413j dialogC3413j = CollectLongVideoFragment.this.f23908j;
            if (dialogC3413j == null) {
                return;
            }
            dialogC3413j.dismiss();
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            List<SheetFolder> data;
            List<SheetFolder> data2;
            C7603l.m1980e(obj, "data");
            C1467b0.m21713e(CollectLongVideoFragment.this.getContext(), CollectLongVideoFragment.this.getString(R.string.delete_success));
            SheetFolderAdapter sheetFolderAdapter = CollectLongVideoFragment.this.f23907i;
            if (sheetFolderAdapter != null && (data2 = sheetFolderAdapter.getData()) != null) {
                data2.removeAll(this.f23912e);
            }
            SheetFolderAdapter sheetFolderAdapter2 = CollectLongVideoFragment.this.f23907i;
            if (sheetFolderAdapter2 != null) {
                sheetFolderAdapter2.notifyDataSetChanged();
            }
            CollectLongVideoFragment.this.m7102c0();
            DialogC3413j dialogC3413j = CollectLongVideoFragment.this.f23908j;
            if (dialogC3413j != null) {
                dialogC3413j.dismiss();
            }
            SheetFolderAdapter sheetFolderAdapter3 = CollectLongVideoFragment.this.f23907i;
            boolean z = true;
            if (sheetFolderAdapter3 == null || (data = sheetFolderAdapter3.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (z) {
                CollectLongVideoFragment.this.m7103b0();
                DragBtnView dragBtnView = CollectLongVideoFragment.this.f23906h;
                if (dragBtnView != null) {
                    dragBtnView.setVisibility(4);
                }
                View view = CollectLongVideoFragment.this.getView();
                ((CheckBox) (view == null ? null : view.findViewById(R$id.rbAll))).setChecked(false);
                LoadService loadService = CollectLongVideoFragment.this.f23905g;
                if (loadService == null) {
                    return;
                }
                loadService.showCallback(C5446a.class);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.collect.CollectLongVideoFragment$c */
    /* loaded from: classes.dex */
    public static final class C5804c extends AbstractC7605m implements AbstractC7578l<SheetFolder, CharSequence> {

        /* renamed from: b */
        public static final C5804c f23913b = new C5804c();

        C5804c() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: d */
        public final CharSequence mo368a(SheetFolder sheetFolder) {
            C7603l.m1980e(sheetFolder, "it");
            return sheetFolder.getId();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.collect.CollectLongVideoFragment$d */
    /* loaded from: classes.dex */
    public static final class C5805d extends AbstractC5583c<SheetFolderList> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5805d(Context context) {
            super((Activity) context, false);
            CollectLongVideoFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            C7603l.m1980e(th, "e");
            View view = CollectLongVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5242w();
            }
            LoadService loadService = CollectLongVideoFragment.this.f23905g;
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
            View view = CollectLongVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5242w();
            }
            LoadService loadService = CollectLongVideoFragment.this.f23905g;
            if (loadService != null) {
                loadService.showSuccess();
            }
            if (sheetFolderList.getList().isEmpty()) {
                DragBtnView dragBtnView = CollectLongVideoFragment.this.f23906h;
                if (dragBtnView != null) {
                    dragBtnView.setVisibility(4);
                }
                SheetFolderAdapter sheetFolderAdapter = CollectLongVideoFragment.this.f23907i;
                if (sheetFolderAdapter != null && (data = sheetFolderAdapter.getData()) != null) {
                    data.clear();
                }
                SheetFolderAdapter sheetFolderAdapter2 = CollectLongVideoFragment.this.f23907i;
                if (sheetFolderAdapter2 != null) {
                    sheetFolderAdapter2.notifyDataSetChanged();
                }
                LoadService loadService2 = CollectLongVideoFragment.this.f23905g;
                if (loadService2 != null) {
                    loadService2.showCallback(C5446a.class);
                }
            } else {
                DragBtnView dragBtnView2 = CollectLongVideoFragment.this.f23906h;
                if (dragBtnView2 != null) {
                    dragBtnView2.setVisibility(0);
                }
                SheetFolderAdapter sheetFolderAdapter3 = CollectLongVideoFragment.this.f23907i;
                if (sheetFolderAdapter3 != null) {
                    sheetFolderAdapter3.setNewData(sheetFolderList.getList());
                }
                SheetFolderAdapter sheetFolderAdapter4 = CollectLongVideoFragment.this.f23907i;
                if (sheetFolderAdapter4 != null) {
                    sheetFolderAdapter4.notifyDataSetChanged();
                }
            }
            CollectLongVideoFragment.this.f23910l.clear();
            List<SheetFolder> list = sheetFolderList.getList();
            CollectLongVideoFragment collectLongVideoFragment = CollectLongVideoFragment.this;
            for (SheetFolder sheetFolder : list) {
                collectLongVideoFragment.f23910l.add(sheetFolder.getVideo_id());
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.collect.CollectLongVideoFragment$e */
    /* loaded from: classes.dex */
    static final class C5806e implements Callback.OnReloadListener {
        C5806e() {
            CollectLongVideoFragment.this = r1;
        }

        @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
        public final void onReload(View view) {
            CollectLongVideoFragment.this.m7102c0();
        }
    }

    /* renamed from: Y */
    private final void m7106Y() {
        CreateSheetDialog createSheetDialog = this.f23909k;
        if (createSheetDialog == null) {
            return;
        }
        createSheetDialog.show(requireFragmentManager(), "sheetDialog");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
        if (r0 == true) goto L4;
     */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m7105Z() {
        List<SheetFolder> data;
        boolean z;
        SheetFolderAdapter sheetFolderAdapter = this.f23907i;
        boolean z2 = true;
        if (sheetFolderAdapter != null && (data = sheetFolderAdapter.getData()) != null) {
            if (!data.isEmpty()) {
                for (SheetFolder sheetFolder : data) {
                    if (sheetFolder.isCheck()) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
        }
        z2 = false;
        if (!z2) {
            C1467b0.m21713e(getContext(), getResources().getString(R.string.please_choose_mv));
            return;
        }
        DialogC3413j dialogC3413j = this.f23908j;
        if (dialogC3413j == null) {
            return;
        }
        dialogC3413j.show();
    }

    /* renamed from: a0 */
    private final void m7104a0(List<SheetFolder> list) {
        String m2083C;
        m2083C = C7520t.m2083C(list, null, null, null, 0, null, C5804c.f23913b, 31, null);
        C5594i.m7839b().m7859x(m2083C).m2583k(C1493w.m21633g(this)).mo2505d(new C5803b(list, getContext()));
    }

    /* renamed from: b0 */
    public final void m7103b0() {
        DragBtnView dragBtnView = this.f23906h;
        View view = null;
        if (C7603l.m1984a(String.valueOf(dragBtnView == null ? null : dragBtnView.getText()), getString(R.string.edit))) {
            View view2 = getView();
            ((RelativeLayout) (view2 == null ? null : view2.findViewById(R$id.rlBottom))).setVisibility(0);
            View view3 = getView();
            if (view3 != null) {
                view = view3.findViewById(R$id.tvBottom);
            }
            ((TextView) view).setVisibility(8);
            DragBtnView dragBtnView2 = this.f23906h;
            if (dragBtnView2 != null) {
                dragBtnView2.setText(R.string.complete);
            }
            SheetFolderAdapter sheetFolderAdapter = this.f23907i;
            if (sheetFolderAdapter == null) {
                return;
            }
            sheetFolderAdapter.m8611b(true);
            return;
        }
        View view4 = getView();
        ((RelativeLayout) (view4 == null ? null : view4.findViewById(R$id.rlBottom))).setVisibility(8);
        View view5 = getView();
        if (view5 != null) {
            view = view5.findViewById(R$id.tvBottom);
        }
        ((TextView) view).setVisibility(0);
        DragBtnView dragBtnView3 = this.f23906h;
        if (dragBtnView3 != null) {
            dragBtnView3.setText(R.string.edit);
        }
        SheetFolderAdapter sheetFolderAdapter2 = this.f23907i;
        if (sheetFolderAdapter2 == null) {
            return;
        }
        sheetFolderAdapter2.m8611b(false);
    }

    /* renamed from: c0 */
    public final void m7102c0() {
        C5594i.m7839b().m7966E().m2583k(C1493w.m21633g(this)).mo2505d(new C5805d(getContext()));
    }

    /* renamed from: d0 */
    public static final void m7101d0(CollectLongVideoFragment collectLongVideoFragment, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(collectLongVideoFragment, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        collectLongVideoFragment.m7102c0();
    }

    /* renamed from: e0 */
    public static final void m7100e0(CollectLongVideoFragment collectLongVideoFragment, SheetFolder sheetFolder) {
        C7603l.m1980e(collectLongVideoFragment, "this$0");
        LoadService<?> loadService = collectLongVideoFragment.f23905g;
        if (loadService != null) {
            loadService.showSuccess();
        }
        SheetFolderAdapter sheetFolderAdapter = collectLongVideoFragment.f23907i;
        if (sheetFolderAdapter == null) {
            return;
        }
        sheetFolderAdapter.addData((SheetFolderAdapter) sheetFolder);
    }

    /* renamed from: f0 */
    public static final void m7099f0(CollectLongVideoFragment collectLongVideoFragment, View view) {
        C7603l.m1980e(collectLongVideoFragment, "this$0");
        collectLongVideoFragment.m7103b0();
    }

    /* renamed from: g0 */
    public static final void m7098g0(CollectLongVideoFragment collectLongVideoFragment, View view) {
        C7603l.m1980e(collectLongVideoFragment, "this$0");
        collectLongVideoFragment.m7105Z();
    }

    /* renamed from: h0 */
    public static final void m7097h0(CollectLongVideoFragment collectLongVideoFragment, View view) {
        C7603l.m1980e(collectLongVideoFragment, "this$0");
        collectLongVideoFragment.m7106Y();
    }

    /* renamed from: i0 */
    public static final void m7096i0(CollectLongVideoFragment collectLongVideoFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<SheetFolder> data;
        C7603l.m1980e(collectLongVideoFragment, "this$0");
        if (!C3412i.m15482a()) {
            return;
        }
        SheetFolderAdapter sheetFolderAdapter = collectLongVideoFragment.f23907i;
        View view2 = null;
        String str = null;
        SheetFolder item = sheetFolderAdapter == null ? null : sheetFolderAdapter.getItem(i);
        SheetFolderAdapter sheetFolderAdapter2 = collectLongVideoFragment.f23907i;
        boolean z = true;
        boolean z2 = false;
        if (sheetFolderAdapter2 != null && !sheetFolderAdapter2.f22932a) {
            Bundle bundle = new Bundle();
            bundle.putString("id", item == null ? null : item.getId());
            if (item != null) {
                str = item.getTitle();
            }
            bundle.putString("title", str);
            C5477j.m8321V(collectLongVideoFragment.getContext(), MySheetDetailActivity.class, bundle);
            return;
        }
        if (item != null) {
            item.setCheck(!item.isCheck());
        }
        SheetFolderAdapter sheetFolderAdapter3 = collectLongVideoFragment.f23907i;
        if (sheetFolderAdapter3 != null) {
            sheetFolderAdapter3.notifyDataSetChanged();
        }
        View view3 = collectLongVideoFragment.getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.rbAll);
        }
        CheckBox checkBox = (CheckBox) view2;
        SheetFolderAdapter sheetFolderAdapter4 = collectLongVideoFragment.f23907i;
        if (sheetFolderAdapter4 != null && (data = sheetFolderAdapter4.getData()) != null) {
            if (!data.isEmpty()) {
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
            z2 = z;
        }
        checkBox.setChecked(z2);
    }

    /* renamed from: j0 */
    public static final void m7095j0(CollectLongVideoFragment collectLongVideoFragment, View view) {
        C7603l.m1980e(collectLongVideoFragment, "this$0");
        collectLongVideoFragment.m7085t0();
    }

    /* renamed from: k0 */
    public static final void m7094k0(CollectLongVideoFragment collectLongVideoFragment) {
        List<SheetFolder> data;
        C7603l.m1980e(collectLongVideoFragment, "this$0");
        SheetFolderAdapter sheetFolderAdapter = collectLongVideoFragment.f23907i;
        List<SheetFolder> list = null;
        if (sheetFolderAdapter != null && (data = sheetFolderAdapter.getData()) != null) {
            list = new ArrayList<>();
            for (Object obj : data) {
                if (((SheetFolder) obj).isCheck()) {
                    list.add(obj);
                }
            }
        }
        if (list != null) {
            collectLongVideoFragment.m7104a0(list);
        }
    }

    /* renamed from: t0 */
    private final void m7085t0() {
        List<SheetFolder> data;
        SheetFolderAdapter sheetFolderAdapter = this.f23907i;
        if (sheetFolderAdapter != null && (data = sheetFolderAdapter.getData()) != null) {
            for (SheetFolder sheetFolder : data) {
                View view = getView();
                CheckBox checkBox = (CheckBox) (view == null ? null : view.findViewById(R$id.rbAll));
                boolean z = false;
                if (checkBox != null && checkBox.isChecked()) {
                    z = true;
                }
                sheetFolder.setCheck(z);
            }
        }
        SheetFolderAdapter sheetFolderAdapter2 = this.f23907i;
        if (sheetFolderAdapter2 == null) {
            return;
        }
        sheetFolderAdapter2.notifyDataSetChanged();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        View view = getView();
        View view2 = null;
        this.f23906h = (DragBtnView) (view == null ? null : view.findViewById(R$id.btnEdit));
        Context context = getContext();
        Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        this.f23909k = new CreateSheetDialog((Activity) context);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        View view3 = getView();
        ((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView))).setLayoutManager(linearLayoutManager);
        this.f23907i = new SheetFolderAdapter(R.layout.item_folder);
        View view4 = getView();
        ((RecyclerView) (view4 == null ? null : view4.findViewById(R$id.recyclerView))).setAdapter(this.f23907i);
        DragBtnView dragBtnView = this.f23906h;
        if (dragBtnView != null) {
            dragBtnView.setText(R.string.edit);
        }
        View view5 = getView();
        ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.mRefresh))).m5269I(false);
        Context context2 = getContext();
        this.f23908j = context2 == null ? null : new DialogC3413j(context2, getString(R.string.sure_delete_video));
        View view6 = getView();
        ((SmartRefreshLayout) (view6 == null ? null : view6.findViewById(R$id.mRefresh))).m5264N(new AbstractC6545g() { // from class: com.limit.cache.ui.fragment.collect.b
            {
                CollectLongVideoFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
            /* renamed from: p */
            public final void mo5216p(AbstractC6532f abstractC6532f) {
                CollectLongVideoFragment.m7101d0(CollectLongVideoFragment.this, abstractC6532f);
            }
        });
        DragBtnView dragBtnView2 = this.f23906h;
        if (dragBtnView2 != null) {
            dragBtnView2.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.collect.g
                {
                    CollectLongVideoFragment.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view7) {
                    CollectLongVideoFragment.m7099f0(CollectLongVideoFragment.this, view7);
                }
            });
        }
        View view7 = getView();
        ((TextView) (view7 == null ? null : view7.findViewById(R$id.tvDelete))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.collect.h
            {
                CollectLongVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view8) {
                CollectLongVideoFragment.m7098g0(CollectLongVideoFragment.this, view8);
            }
        });
        View view8 = getView();
        ((TextView) (view8 == null ? null : view8.findViewById(R$id.tvBottom))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.collect.d
            {
                CollectLongVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view9) {
                CollectLongVideoFragment.m7097h0(CollectLongVideoFragment.this, view9);
            }
        });
        SheetFolderAdapter sheetFolderAdapter = this.f23907i;
        if (sheetFolderAdapter != null) {
            sheetFolderAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.collect.a
                {
                    CollectLongVideoFragment.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view9, int i) {
                    CollectLongVideoFragment.m7096i0(CollectLongVideoFragment.this, baseQuickAdapter, view9, i);
                }
            });
        }
        View view9 = getView();
        if (view9 != null) {
            view2 = view9.findViewById(R$id.rbAll);
        }
        ((CheckBox) view2).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.collect.f
            {
                CollectLongVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view10) {
                CollectLongVideoFragment.m7095j0(CollectLongVideoFragment.this, view10);
            }
        });
        DialogC3413j dialogC3413j = this.f23908j;
        if (dialogC3413j != null) {
            dialogC3413j.m15475g(new DialogC3413j.AbstractC3414a() { // from class: com.limit.cache.ui.fragment.collect.e
                {
                    CollectLongVideoFragment.this = this;
                }

                @Override // com.basics.frame.widget.DialogC3413j.AbstractC3414a
                /* renamed from: a */
                public final void mo5478a() {
                    CollectLongVideoFragment.m7094k0(CollectLongVideoFragment.this);
                }
            });
        }
        CreateSheetDialog createSheetDialog = this.f23909k;
        if (createSheetDialog == null) {
            return;
        }
        createSheetDialog.m8124j0(new CreateSheetDialog.AbstractC5512d() { // from class: com.limit.cache.ui.fragment.collect.c
            {
                CollectLongVideoFragment.this = this;
            }

            @Override // com.limit.cache.dialog.CreateSheetDialog.AbstractC5512d
            /* renamed from: a */
            public final void mo5975a(SheetFolder sheetFolder) {
                CollectLongVideoFragment.m7100e0(CollectLongVideoFragment.this, sheetFolder);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m7102c0();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_collect_long, viewGroup, false), new C5806e());
        this.f23905g = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }
}
