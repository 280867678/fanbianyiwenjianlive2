package com.limit.cache.p342ui.fragment.collect;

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
import com.limit.cache.p342ui.page.mine.MySheetDetailActivity;
import com.limit.cache.p342ui.widget.DragBtnView;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6203g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.p425s.C7178t;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.collect.CollectLongVideoFragment */
/* loaded from: classes.dex */
public final class CollectLongVideoFragment extends LazyFragment {

    /* renamed from: f */
    public static final C5619a f23459f = new C5619a(null);

    /* renamed from: g */
    private LoadService<?> f23460g;

    /* renamed from: h */
    private DragBtnView f23461h;

    /* renamed from: i */
    private SheetFolderAdapter f23462i;

    /* renamed from: j */
    private DialogC3342g f23463j;

    /* renamed from: k */
    private CreateSheetDialog f23464k;

    /* renamed from: l */
    private ArrayList<String> f23465l = new ArrayList<>();

    /* renamed from: com.limit.cache.ui.fragment.collect.CollectLongVideoFragment$a */
    /* loaded from: classes.dex */
    public static final class C5619a {
        private C5619a() {
        }

        public /* synthetic */ C5619a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final CollectLongVideoFragment m6565a(int i, String str) {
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
    public static final class C5620b extends AbstractC5471c<Object> {

        /* renamed from: e */
        final /* synthetic */ List<SheetFolder> f23467e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5620b(List<SheetFolder> list, Context context) {
            super((Activity) context, false);
            CollectLongVideoFragment.this = r1;
            this.f23467e = list;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            C7261l.m1863e(th, "e");
            super.mo216a(th);
            DialogC3342g dialogC3342g = CollectLongVideoFragment.this.f23463j;
            if (dialogC3342g == null) {
                return;
            }
            dialogC3342g.dismiss();
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            List<SheetFolder> data;
            List<SheetFolder> data2;
            C7261l.m1863e(obj, "data");
            C1483z.m20581e(CollectLongVideoFragment.this.getContext(), CollectLongVideoFragment.this.getString(R.string.delete_success));
            SheetFolderAdapter sheetFolderAdapter = CollectLongVideoFragment.this.f23462i;
            if (sheetFolderAdapter != null && (data2 = sheetFolderAdapter.getData()) != null) {
                data2.removeAll(this.f23467e);
            }
            SheetFolderAdapter sheetFolderAdapter2 = CollectLongVideoFragment.this.f23462i;
            if (sheetFolderAdapter2 != null) {
                sheetFolderAdapter2.notifyDataSetChanged();
            }
            CollectLongVideoFragment.this.m6583X();
            DialogC3342g dialogC3342g = CollectLongVideoFragment.this.f23463j;
            if (dialogC3342g != null) {
                dialogC3342g.dismiss();
            }
            SheetFolderAdapter sheetFolderAdapter3 = CollectLongVideoFragment.this.f23462i;
            boolean z = true;
            if (sheetFolderAdapter3 == null || (data = sheetFolderAdapter3.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (z) {
                CollectLongVideoFragment.this.m6584W();
                DragBtnView dragBtnView = CollectLongVideoFragment.this.f23461h;
                if (dragBtnView != null) {
                    dragBtnView.setVisibility(4);
                }
                View view = CollectLongVideoFragment.this.getView();
                ((CheckBox) (view == null ? null : view.findViewById(R$id.rbAll))).setChecked(false);
                LoadService loadService = CollectLongVideoFragment.this.f23460g;
                if (loadService == null) {
                    return;
                }
                loadService.showCallback(C5353a.class);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.collect.CollectLongVideoFragment$c */
    /* loaded from: classes.dex */
    public static final class C5621c extends AbstractC7263m implements AbstractC7236l<SheetFolder, CharSequence> {

        /* renamed from: b */
        public static final C5621c f23468b = new C5621c();

        C5621c() {
            super(1);
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: d */
        public final CharSequence mo336a(SheetFolder sheetFolder) {
            C7261l.m1863e(sheetFolder, "it");
            return sheetFolder.getId();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.collect.CollectLongVideoFragment$d */
    /* loaded from: classes.dex */
    public static final class C5622d extends AbstractC5471c<SheetFolderList> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5622d(Context context) {
            super((Activity) context, false);
            CollectLongVideoFragment.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            C7261l.m1863e(th, "e");
            View view = CollectLongVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5115w();
            }
            LoadService loadService = CollectLongVideoFragment.this.f23460g;
            if (loadService == null) {
                return;
            }
            loadService.showCallback(C5354b.class);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(SheetFolderList sheetFolderList) {
            List<SheetFolder> data;
            C7261l.m1863e(sheetFolderList, "data");
            View view = CollectLongVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5115w();
            }
            LoadService loadService = CollectLongVideoFragment.this.f23460g;
            if (loadService != null) {
                loadService.showSuccess();
            }
            if (sheetFolderList.getList().isEmpty()) {
                DragBtnView dragBtnView = CollectLongVideoFragment.this.f23461h;
                if (dragBtnView != null) {
                    dragBtnView.setVisibility(4);
                }
                SheetFolderAdapter sheetFolderAdapter = CollectLongVideoFragment.this.f23462i;
                if (sheetFolderAdapter != null && (data = sheetFolderAdapter.getData()) != null) {
                    data.clear();
                }
                SheetFolderAdapter sheetFolderAdapter2 = CollectLongVideoFragment.this.f23462i;
                if (sheetFolderAdapter2 != null) {
                    sheetFolderAdapter2.notifyDataSetChanged();
                }
                LoadService loadService2 = CollectLongVideoFragment.this.f23460g;
                if (loadService2 != null) {
                    loadService2.showCallback(C5353a.class);
                }
            } else {
                DragBtnView dragBtnView2 = CollectLongVideoFragment.this.f23461h;
                if (dragBtnView2 != null) {
                    dragBtnView2.setVisibility(0);
                }
                SheetFolderAdapter sheetFolderAdapter3 = CollectLongVideoFragment.this.f23462i;
                if (sheetFolderAdapter3 != null) {
                    sheetFolderAdapter3.setNewData(sheetFolderList.getList());
                }
                SheetFolderAdapter sheetFolderAdapter4 = CollectLongVideoFragment.this.f23462i;
                if (sheetFolderAdapter4 != null) {
                    sheetFolderAdapter4.notifyDataSetChanged();
                }
            }
            CollectLongVideoFragment.this.f23465l.clear();
            List<SheetFolder> list = sheetFolderList.getList();
            CollectLongVideoFragment collectLongVideoFragment = CollectLongVideoFragment.this;
            for (SheetFolder sheetFolder : list) {
                collectLongVideoFragment.f23465l.add(sheetFolder.getVideo_id());
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.collect.CollectLongVideoFragment$e */
    /* loaded from: classes.dex */
    static final class C5623e implements Callback.OnReloadListener {
        C5623e() {
            CollectLongVideoFragment.this = r1;
        }

        @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
        public final void onReload(View view) {
            CollectLongVideoFragment.this.m6583X();
        }
    }

    /* renamed from: T */
    private final void m6587T() {
        CreateSheetDialog createSheetDialog = this.f23464k;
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
    private final void m6586U() {
        List<SheetFolder> data;
        boolean z;
        SheetFolderAdapter sheetFolderAdapter = this.f23462i;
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
            C1483z.m20581e(getContext(), getResources().getString(R.string.please_choose_mv));
            return;
        }
        DialogC3342g dialogC3342g = this.f23463j;
        if (dialogC3342g == null) {
            return;
        }
        dialogC3342g.show();
    }

    /* renamed from: V */
    private final void m6585V(List<SheetFolder> list) {
        String m1967A;
        m1967A = C7178t.m1967A(list, null, null, null, 0, null, C5621c.f23468b, 31, null);
        C5482i.m7101b().m7127u(m1967A).m2454k(C1477v.m20620g(this)).mo2376d(new C5620b(list, getContext()));
    }

    /* renamed from: W */
    public final void m6584W() {
        DragBtnView dragBtnView = this.f23461h;
        View view = null;
        if (C7261l.m1867a(String.valueOf(dragBtnView == null ? null : dragBtnView.getText()), getString(R.string.edit))) {
            View view2 = getView();
            ((RelativeLayout) (view2 == null ? null : view2.findViewById(R$id.rlBottom))).setVisibility(0);
            View view3 = getView();
            if (view3 != null) {
                view = view3.findViewById(R$id.tvBottom);
            }
            ((TextView) view).setVisibility(8);
            DragBtnView dragBtnView2 = this.f23461h;
            if (dragBtnView2 != null) {
                dragBtnView2.setText(R.string.complete);
            }
            SheetFolderAdapter sheetFolderAdapter = this.f23462i;
            if (sheetFolderAdapter == null) {
                return;
            }
            sheetFolderAdapter.m7742b(true);
            return;
        }
        View view4 = getView();
        ((RelativeLayout) (view4 == null ? null : view4.findViewById(R$id.rlBottom))).setVisibility(8);
        View view5 = getView();
        if (view5 != null) {
            view = view5.findViewById(R$id.tvBottom);
        }
        ((TextView) view).setVisibility(0);
        DragBtnView dragBtnView3 = this.f23461h;
        if (dragBtnView3 != null) {
            dragBtnView3.setText(R.string.edit);
        }
        SheetFolderAdapter sheetFolderAdapter2 = this.f23462i;
        if (sheetFolderAdapter2 == null) {
            return;
        }
        sheetFolderAdapter2.m7742b(false);
    }

    /* renamed from: X */
    public final void m6583X() {
        C5482i.m7101b().m7117z().m2454k(C1477v.m20620g(this)).mo2376d(new C5622d(getContext()));
    }

    /* renamed from: Y */
    public static final void m6582Y(CollectLongVideoFragment collectLongVideoFragment, AbstractC6190f abstractC6190f) {
        C7261l.m1863e(collectLongVideoFragment, "this$0");
        C7261l.m1863e(abstractC6190f, "it");
        collectLongVideoFragment.m6583X();
    }

    /* renamed from: Z */
    public static final void m6581Z(CollectLongVideoFragment collectLongVideoFragment, SheetFolder sheetFolder) {
        C7261l.m1863e(collectLongVideoFragment, "this$0");
        LoadService<?> loadService = collectLongVideoFragment.f23460g;
        if (loadService != null) {
            loadService.showSuccess();
        }
        SheetFolderAdapter sheetFolderAdapter = collectLongVideoFragment.f23462i;
        if (sheetFolderAdapter == null) {
            return;
        }
        sheetFolderAdapter.addData((SheetFolderAdapter) sheetFolder);
    }

    /* renamed from: a0 */
    public static final void m6580a0(CollectLongVideoFragment collectLongVideoFragment, View view) {
        C7261l.m1863e(collectLongVideoFragment, "this$0");
        collectLongVideoFragment.m6584W();
    }

    /* renamed from: b0 */
    public static final void m6579b0(CollectLongVideoFragment collectLongVideoFragment, View view) {
        C7261l.m1863e(collectLongVideoFragment, "this$0");
        collectLongVideoFragment.m6586U();
    }

    /* renamed from: c0 */
    public static final void m6578c0(CollectLongVideoFragment collectLongVideoFragment, View view) {
        C7261l.m1863e(collectLongVideoFragment, "this$0");
        collectLongVideoFragment.m6587T();
    }

    /* renamed from: d0 */
    public static final void m6577d0(CollectLongVideoFragment collectLongVideoFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<SheetFolder> data;
        C7261l.m1863e(collectLongVideoFragment, "this$0");
        if (!C3341f.m14558a()) {
            return;
        }
        SheetFolderAdapter sheetFolderAdapter = collectLongVideoFragment.f23462i;
        View view2 = null;
        String str = null;
        SheetFolder item = sheetFolderAdapter == null ? null : sheetFolderAdapter.getItem(i);
        SheetFolderAdapter sheetFolderAdapter2 = collectLongVideoFragment.f23462i;
        boolean z = true;
        boolean z2 = false;
        if (sheetFolderAdapter2 != null && !sheetFolderAdapter2.f22725a) {
            Bundle bundle = new Bundle();
            bundle.putString("id", item == null ? null : item.getId());
            if (item != null) {
                str = item.getTitle();
            }
            bundle.putString("title", str);
            C5377i.m7523O(collectLongVideoFragment.getContext(), MySheetDetailActivity.class, bundle);
            return;
        }
        if (item != null) {
            item.setCheck(!item.isCheck());
        }
        SheetFolderAdapter sheetFolderAdapter3 = collectLongVideoFragment.f23462i;
        if (sheetFolderAdapter3 != null) {
            sheetFolderAdapter3.notifyDataSetChanged();
        }
        View view3 = collectLongVideoFragment.getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.rbAll);
        }
        CheckBox checkBox = (CheckBox) view2;
        SheetFolderAdapter sheetFolderAdapter4 = collectLongVideoFragment.f23462i;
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
    public static final void m6576e0(CollectLongVideoFragment collectLongVideoFragment, View view) {
        C7261l.m1863e(collectLongVideoFragment, "this$0");
        collectLongVideoFragment.m6566o0();
    }

    /* renamed from: f0 */
    public static final void m6575f0(CollectLongVideoFragment collectLongVideoFragment) {
        List<SheetFolder> data;
        C7261l.m1863e(collectLongVideoFragment, "this$0");
        SheetFolderAdapter sheetFolderAdapter = collectLongVideoFragment.f23462i;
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
            collectLongVideoFragment.m6585V(list);
        }
    }

    /* renamed from: o0 */
    private final void m6566o0() {
        List<SheetFolder> data;
        SheetFolderAdapter sheetFolderAdapter = this.f23462i;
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
        SheetFolderAdapter sheetFolderAdapter2 = this.f23462i;
        if (sheetFolderAdapter2 == null) {
            return;
        }
        sheetFolderAdapter2.notifyDataSetChanged();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo5551K() {
        View view = getView();
        View view2 = null;
        this.f23461h = (DragBtnView) (view == null ? null : view.findViewById(R$id.btnEdit));
        Context context = getContext();
        Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        this.f23464k = new CreateSheetDialog((Activity) context);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        View view3 = getView();
        ((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView))).setLayoutManager(linearLayoutManager);
        this.f23462i = new SheetFolderAdapter(R.layout.item_folder);
        View view4 = getView();
        ((RecyclerView) (view4 == null ? null : view4.findViewById(R$id.recyclerView))).setAdapter(this.f23462i);
        DragBtnView dragBtnView = this.f23461h;
        if (dragBtnView != null) {
            dragBtnView.setText(R.string.edit);
        }
        View view5 = getView();
        ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.mRefresh))).m5142I(false);
        Context context2 = getContext();
        this.f23463j = context2 == null ? null : new DialogC3342g(context2, getString(R.string.sure_delete_video));
        View view6 = getView();
        ((SmartRefreshLayout) (view6 == null ? null : view6.findViewById(R$id.mRefresh))).m5137N(new AbstractC6203g() { // from class: com.limit.cache.ui.fragment.collect.b
            {
                CollectLongVideoFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
            /* renamed from: g */
            public final void mo5089g(AbstractC6190f abstractC6190f) {
                CollectLongVideoFragment.m6582Y(CollectLongVideoFragment.this, abstractC6190f);
            }
        });
        DragBtnView dragBtnView2 = this.f23461h;
        if (dragBtnView2 != null) {
            dragBtnView2.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.collect.g
                {
                    CollectLongVideoFragment.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view7) {
                    CollectLongVideoFragment.m6580a0(CollectLongVideoFragment.this, view7);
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
                CollectLongVideoFragment.m6579b0(CollectLongVideoFragment.this, view8);
            }
        });
        View view8 = getView();
        ((TextView) (view8 == null ? null : view8.findViewById(R$id.tvBottom))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.collect.d
            {
                CollectLongVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view9) {
                CollectLongVideoFragment.m6578c0(CollectLongVideoFragment.this, view9);
            }
        });
        SheetFolderAdapter sheetFolderAdapter = this.f23462i;
        if (sheetFolderAdapter != null) {
            sheetFolderAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.collect.a
                {
                    CollectLongVideoFragment.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view9, int i) {
                    CollectLongVideoFragment.m6577d0(CollectLongVideoFragment.this, baseQuickAdapter, view9, i);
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
                CollectLongVideoFragment.m6576e0(CollectLongVideoFragment.this, view10);
            }
        });
        DialogC3342g dialogC3342g = this.f23463j;
        if (dialogC3342g != null) {
            dialogC3342g.m14551g(new DialogC3342g.AbstractC3343a() { // from class: com.limit.cache.ui.fragment.collect.e
                {
                    CollectLongVideoFragment.this = this;
                }

                @Override // com.basics.frame.widget.DialogC3342g.AbstractC3343a
                /* renamed from: a */
                public final void mo5347a() {
                    CollectLongVideoFragment.m6575f0(CollectLongVideoFragment.this);
                }
            });
        }
        CreateSheetDialog createSheetDialog = this.f23464k;
        if (createSheetDialog == null) {
            return;
        }
        createSheetDialog.m7333e0(new CreateSheetDialog.AbstractC5412d() { // from class: com.limit.cache.ui.fragment.collect.c
            {
                CollectLongVideoFragment.this = this;
            }

            @Override // com.limit.cache.dialog.CreateSheetDialog.AbstractC5412d
            /* renamed from: a */
            public final void mo5709a(SheetFolder sheetFolder) {
                CollectLongVideoFragment.m6581Z(CollectLongVideoFragment.this, sheetFolder);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m6583X();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_collect_long, viewGroup, false), new C5623e());
        this.f23460g = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }
}
