package com.limit.cache.p343ui.fragment.collect;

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
import com.limit.cache.p343ui.page.mine.MySheetDetailActivity;
import com.limit.cache.p343ui.widget.DragBtnView;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6176g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.p427s.C7151t;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.collect.CollectLongVideoFragment */
/* loaded from: classes.dex */
public final class CollectLongVideoFragment extends LazyFragment {

    /* renamed from: f */
    public static final C5593a f21307f = new C5593a(null);

    /* renamed from: g */
    private LoadService<?> f21308g;

    /* renamed from: h */
    private DragBtnView f21309h;

    /* renamed from: i */
    private SheetFolderAdapter f21310i;

    /* renamed from: j */
    private DialogC3324g f21311j;

    /* renamed from: k */
    private CreateSheetDialog f21312k;

    /* renamed from: l */
    private ArrayList<String> f21313l = new ArrayList<>();

    /* renamed from: com.limit.cache.ui.fragment.collect.CollectLongVideoFragment$a */
    /* loaded from: classes.dex */
    public static final class C5593a {
        private C5593a() {
        }

        public /* synthetic */ C5593a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final CollectLongVideoFragment mo21297a(int i, String str) {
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
    public static final class C5594b extends AbstractC5445c<Object> {

        /* renamed from: e */
        final /* synthetic */ List<SheetFolder> f21315e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5594b(List<SheetFolder> list, Context context) {
            super((Activity) context, false);
            CollectLongVideoFragment.this = r1;
            this.f21315e = list;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            C7234l.m30617e(th, "e");
            super.mo10572a(th);
            DialogC3324g dialogC3324g = CollectLongVideoFragment.this.f21311j;
            if (dialogC3324g == null) {
                return;
            }
            dialogC3324g.dismiss();
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            List<SheetFolder> data;
            List<SheetFolder> data2;
            C7234l.m30617e(obj, "data");
            C1465z.m7463e(CollectLongVideoFragment.this.getContext(), CollectLongVideoFragment.this.getString(R.string.delete_success));
            SheetFolderAdapter sheetFolderAdapter = CollectLongVideoFragment.this.f21310i;
            if (sheetFolderAdapter != null && (data2 = sheetFolderAdapter.getData()) != null) {
                data2.removeAll(this.f21315e);
            }
            SheetFolderAdapter sheetFolderAdapter2 = CollectLongVideoFragment.this.f21310i;
            if (sheetFolderAdapter2 != null) {
                sheetFolderAdapter2.notifyDataSetChanged();
            }
            CollectLongVideoFragment.this.m24995X();
            DialogC3324g dialogC3324g = CollectLongVideoFragment.this.f21311j;
            if (dialogC3324g != null) {
                dialogC3324g.dismiss();
            }
            SheetFolderAdapter sheetFolderAdapter3 = CollectLongVideoFragment.this.f21310i;
            boolean z = true;
            if (sheetFolderAdapter3 == null || (data = sheetFolderAdapter3.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (z) {
                CollectLongVideoFragment.this.m24994W();
                DragBtnView dragBtnView = CollectLongVideoFragment.this.f21309h;
                if (dragBtnView != null) {
                    dragBtnView.setVisibility(4);
                }
                View view = CollectLongVideoFragment.this.getView();
                ((CheckBox) (view == null ? null : view.findViewById(R$id.rbAll))).setChecked(false);
                LoadService loadService = CollectLongVideoFragment.this.f21308g;
                if (loadService == null) {
                    return;
                }
                loadService.showCallback(C5328a.class);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.collect.CollectLongVideoFragment$c */
    /* loaded from: classes.dex */
    public static final class C5595c extends AbstractC7236m implements AbstractC7209l<SheetFolder, CharSequence> {

        /* renamed from: b */
        public static final C5595c f21316b = new C5595c();

        C5595c() {
            super(1);
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: d */
        public final CharSequence mo21298a(SheetFolder sheetFolder) {
            C7234l.m30617e(sheetFolder, "it");
            return sheetFolder.getId();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.collect.CollectLongVideoFragment$d */
    /* loaded from: classes.dex */
    public static final class C5596d extends AbstractC5445c<SheetFolderList> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5596d(Context context) {
            super((Activity) context, false);
            CollectLongVideoFragment.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            C7234l.m30617e(th, "e");
            View view = CollectLongVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.mo22393w();
            }
            LoadService loadService = CollectLongVideoFragment.this.f21308g;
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
            View view = CollectLongVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.mo22393w();
            }
            LoadService loadService = CollectLongVideoFragment.this.f21308g;
            if (loadService != null) {
                loadService.showSuccess();
            }
            if (sheetFolderList.getList().isEmpty()) {
                DragBtnView dragBtnView = CollectLongVideoFragment.this.f21309h;
                if (dragBtnView != null) {
                    dragBtnView.setVisibility(4);
                }
                SheetFolderAdapter sheetFolderAdapter = CollectLongVideoFragment.this.f21310i;
                if (sheetFolderAdapter != null && (data = sheetFolderAdapter.getData()) != null) {
                    data.clear();
                }
                SheetFolderAdapter sheetFolderAdapter2 = CollectLongVideoFragment.this.f21310i;
                if (sheetFolderAdapter2 != null) {
                    sheetFolderAdapter2.notifyDataSetChanged();
                }
                LoadService loadService2 = CollectLongVideoFragment.this.f21308g;
                if (loadService2 != null) {
                    loadService2.showCallback(C5328a.class);
                }
            } else {
                DragBtnView dragBtnView2 = CollectLongVideoFragment.this.f21309h;
                if (dragBtnView2 != null) {
                    dragBtnView2.setVisibility(0);
                }
                SheetFolderAdapter sheetFolderAdapter3 = CollectLongVideoFragment.this.f21310i;
                if (sheetFolderAdapter3 != null) {
                    sheetFolderAdapter3.setNewData(sheetFolderList.getList());
                }
                SheetFolderAdapter sheetFolderAdapter4 = CollectLongVideoFragment.this.f21310i;
                if (sheetFolderAdapter4 != null) {
                    sheetFolderAdapter4.notifyDataSetChanged();
                }
            }
            CollectLongVideoFragment.this.f21313l.clear();
            List<SheetFolder> list = sheetFolderList.getList();
            CollectLongVideoFragment collectLongVideoFragment = CollectLongVideoFragment.this;
            for (SheetFolder sheetFolder : list) {
                collectLongVideoFragment.f21313l.add(sheetFolder.getVideo_id());
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.collect.CollectLongVideoFragment$e */
    /* loaded from: classes.dex */
    static final class C5597e implements Callback.OnReloadListener {
        C5597e() {
            CollectLongVideoFragment.this = r1;
        }

        @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
        public final void onReload(View view) {
            CollectLongVideoFragment.this.m24995X();
        }
    }

    /* renamed from: T */
    private final void m24991T() {
        CreateSheetDialog createSheetDialog = this.f21312k;
        if (createSheetDialog == null) {
            return;
        }
        createSheetDialog.show(requireFragmentManager(), "sheetDialog");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
        if (r0 == true) goto L4;
     */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m24992U() {
        List<SheetFolder> data;
        boolean z;
        SheetFolderAdapter sheetFolderAdapter = this.f21310i;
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
            C1465z.m7463e(getContext(), getResources().getString(R.string.please_choose_mv));
            return;
        }
        DialogC3324g dialogC3324g = this.f21311j;
        if (dialogC3324g == null) {
            return;
        }
        dialogC3324g.show();
    }

    /* renamed from: V */
    private final void m24993V(List<SheetFolder> list) {
        String m30499A;
        m30499A = C7151t.m30499A(list, null, null, null, 0, null, C5595c.f21316b, 31, null);
        C5456i.m24297b().mo21064u(m30499A).mo24599k(C1459v.m7425g(this)).mo24598d(new C5594b(list, getContext()));
    }

    /* renamed from: W */
    public final void m24994W() {
        DragBtnView dragBtnView = this.f21309h;
        View view = null;
        if (C7234l.m30613a(String.valueOf(dragBtnView == null ? null : dragBtnView.getText()), getString(R.string.edit))) {
            View view2 = getView();
            ((RelativeLayout) (view2 == null ? null : view2.findViewById(R$id.rlBottom))).setVisibility(0);
            View view3 = getView();
            if (view3 != null) {
                view = view3.findViewById(R$id.tvBottom);
            }
            ((TextView) view).setVisibility(8);
            DragBtnView dragBtnView2 = this.f21309h;
            if (dragBtnView2 != null) {
                dragBtnView2.setText(R.string.complete);
            }
            SheetFolderAdapter sheetFolderAdapter = this.f21310i;
            if (sheetFolderAdapter == null) {
                return;
            }
            sheetFolderAdapter.mo19301b(true);
            return;
        }
        View view4 = getView();
        ((RelativeLayout) (view4 == null ? null : view4.findViewById(R$id.rlBottom))).setVisibility(8);
        View view5 = getView();
        if (view5 != null) {
            view = view5.findViewById(R$id.tvBottom);
        }
        ((TextView) view).setVisibility(0);
        DragBtnView dragBtnView3 = this.f21309h;
        if (dragBtnView3 != null) {
            dragBtnView3.setText(R.string.edit);
        }
        SheetFolderAdapter sheetFolderAdapter2 = this.f21310i;
        if (sheetFolderAdapter2 == null) {
            return;
        }
        sheetFolderAdapter2.mo19301b(false);
    }

    /* renamed from: X */
    public final void m24995X() {
        C5456i.m24297b().mo21074z().mo24599k(C1459v.m7425g(this)).mo24598d(new C5596d(getContext()));
    }

    /* renamed from: Y */
    public static final void m24996Y(CollectLongVideoFragment collectLongVideoFragment, AbstractC6163f abstractC6163f) {
        C7234l.m30617e(collectLongVideoFragment, "this$0");
        C7234l.m30617e(abstractC6163f, "it");
        collectLongVideoFragment.m24995X();
    }

    /* renamed from: Z */
    public static final void m24997Z(CollectLongVideoFragment collectLongVideoFragment, SheetFolder sheetFolder) {
        C7234l.m30617e(collectLongVideoFragment, "this$0");
        LoadService<?> loadService = collectLongVideoFragment.f21308g;
        if (loadService != null) {
            loadService.showSuccess();
        }
        SheetFolderAdapter sheetFolderAdapter = collectLongVideoFragment.f21310i;
        if (sheetFolderAdapter == null) {
            return;
        }
        sheetFolderAdapter.addData((SheetFolderAdapter) sheetFolder);
    }

    /* renamed from: a0 */
    public static final void m24998a0(CollectLongVideoFragment collectLongVideoFragment, View view) {
        C7234l.m30617e(collectLongVideoFragment, "this$0");
        collectLongVideoFragment.m24994W();
    }

    /* renamed from: b0 */
    public static final void m24999b0(CollectLongVideoFragment collectLongVideoFragment, View view) {
        C7234l.m30617e(collectLongVideoFragment, "this$0");
        collectLongVideoFragment.m24992U();
    }

    /* renamed from: c0 */
    public static final void m25000c0(CollectLongVideoFragment collectLongVideoFragment, View view) {
        C7234l.m30617e(collectLongVideoFragment, "this$0");
        collectLongVideoFragment.m24991T();
    }

    /* renamed from: d0 */
    public static final void m25001d0(CollectLongVideoFragment collectLongVideoFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<SheetFolder> data;
        C7234l.m30617e(collectLongVideoFragment, "this$0");
        if (!C3323f.m15249a()) {
            return;
        }
        SheetFolderAdapter sheetFolderAdapter = collectLongVideoFragment.f21310i;
        View view2 = null;
        String str = null;
        SheetFolder item = sheetFolderAdapter == null ? null : sheetFolderAdapter.getItem(i);
        SheetFolderAdapter sheetFolderAdapter2 = collectLongVideoFragment.f21310i;
        boolean z = true;
        boolean z2 = false;
        if (sheetFolderAdapter2 != null && !sheetFolderAdapter2.f20572a) {
            Bundle bundle = new Bundle();
            bundle.putString("id", item == null ? null : item.getId());
            if (item != null) {
                str = item.getTitle();
            }
            bundle.putString("title", str);
            C5352i.m23813O(collectLongVideoFragment.getContext(), MySheetDetailActivity.class, bundle);
            return;
        }
        if (item != null) {
            item.setCheck(!item.isCheck());
        }
        SheetFolderAdapter sheetFolderAdapter3 = collectLongVideoFragment.f21310i;
        if (sheetFolderAdapter3 != null) {
            sheetFolderAdapter3.notifyDataSetChanged();
        }
        View view3 = collectLongVideoFragment.getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.rbAll);
        }
        CheckBox checkBox = (CheckBox) view2;
        SheetFolderAdapter sheetFolderAdapter4 = collectLongVideoFragment.f21310i;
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

    /* renamed from: e0 */
    public static final void m25002e0(CollectLongVideoFragment collectLongVideoFragment, View view) {
        C7234l.m30617e(collectLongVideoFragment, "this$0");
        collectLongVideoFragment.m25012o0();
    }

    /* renamed from: f0 */
    public static final void m25003f0(CollectLongVideoFragment collectLongVideoFragment) {
        List<SheetFolder> data;
        C7234l.m30617e(collectLongVideoFragment, "this$0");
        SheetFolderAdapter sheetFolderAdapter = collectLongVideoFragment.f21310i;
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
            collectLongVideoFragment.m24993V(list);
        }
    }

    /* renamed from: o0 */
    private final void m25012o0() {
        List<SheetFolder> data;
        SheetFolderAdapter sheetFolderAdapter = this.f21310i;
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
        SheetFolderAdapter sheetFolderAdapter2 = this.f21310i;
        if (sheetFolderAdapter2 == null) {
            return;
        }
        sheetFolderAdapter2.notifyDataSetChanged();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo12193K() {
        View view = getView();
        View view2 = null;
        this.f21309h = (DragBtnView) (view == null ? null : view.findViewById(R$id.btnEdit));
        Context context = getContext();
        Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        this.f21312k = new CreateSheetDialog((Activity) context);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        View view3 = getView();
        ((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView))).setLayoutManager(linearLayoutManager);
        this.f21310i = new SheetFolderAdapter(R.layout.item_folder);
        View view4 = getView();
        ((RecyclerView) (view4 == null ? null : view4.findViewById(R$id.recyclerView))).setAdapter(this.f21310i);
        DragBtnView dragBtnView = this.f21309h;
        if (dragBtnView != null) {
            dragBtnView.setText(R.string.edit);
        }
        View view5 = getView();
        ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.mRefresh))).mo22350I(false);
        Context context2 = getContext();
        this.f21311j = context2 == null ? null : new DialogC3324g(context2, getString(R.string.sure_delete_video));
        View view6 = getView();
        ((SmartRefreshLayout) (view6 == null ? null : view6.findViewById(R$id.mRefresh))).mo22355N(new AbstractC6176g() { // from class: com.limit.cache.ui.fragment.collect.b
            {
                CollectLongVideoFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
            /* renamed from: g */
            public final void mo20900g(AbstractC6163f abstractC6163f) {
                CollectLongVideoFragment.m24996Y(CollectLongVideoFragment.this, abstractC6163f);
            }
        });
        DragBtnView dragBtnView2 = this.f21309h;
        if (dragBtnView2 != null) {
            dragBtnView2.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.collect.g
                {
                    CollectLongVideoFragment.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view7) {
                    CollectLongVideoFragment.m24998a0(CollectLongVideoFragment.this, view7);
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
                CollectLongVideoFragment.m24999b0(CollectLongVideoFragment.this, view8);
            }
        });
        View view8 = getView();
        ((TextView) (view8 == null ? null : view8.findViewById(R$id.tvBottom))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.collect.d
            {
                CollectLongVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view9) {
                CollectLongVideoFragment.m25000c0(CollectLongVideoFragment.this, view9);
            }
        });
        SheetFolderAdapter sheetFolderAdapter = this.f21310i;
        if (sheetFolderAdapter != null) {
            sheetFolderAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.collect.a
                {
                    CollectLongVideoFragment.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view9, int i) {
                    CollectLongVideoFragment.m25001d0(CollectLongVideoFragment.this, baseQuickAdapter, view9, i);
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
                CollectLongVideoFragment.m25002e0(CollectLongVideoFragment.this, view10);
            }
        });
        DialogC3324g dialogC3324g = this.f21311j;
        if (dialogC3324g != null) {
            dialogC3324g.mo12559g(new DialogC3324g.AbstractC3325a() { // from class: com.limit.cache.ui.fragment.collect.e
                {
                    CollectLongVideoFragment.this = this;
                }

                @Override // com.basics.frame.widget.DialogC3324g.AbstractC3325a
                /* renamed from: a */
                public final void mo12564a() {
                    CollectLongVideoFragment.m25003f0(CollectLongVideoFragment.this);
                }
            });
        }
        CreateSheetDialog createSheetDialog = this.f21312k;
        if (createSheetDialog == null) {
            return;
        }
        createSheetDialog.mo20887e0(new CreateSheetDialog.AbstractC5387d() { // from class: com.limit.cache.ui.fragment.collect.c
            {
                CollectLongVideoFragment.this = this;
            }

            @Override // com.limit.cache.dialog.CreateSheetDialog.AbstractC5387d
            /* renamed from: a */
            public final void mo20890a(SheetFolder sheetFolder) {
                CollectLongVideoFragment.m24997Z(CollectLongVideoFragment.this, sheetFolder);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m24995X();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_collect_long, viewGroup, false), new C5597e());
        this.f21308g = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }
}
