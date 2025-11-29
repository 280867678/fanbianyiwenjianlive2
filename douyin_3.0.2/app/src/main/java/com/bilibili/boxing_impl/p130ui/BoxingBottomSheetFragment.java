package com.bilibili.boxing_impl.p130ui;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.bilibili.boxing.AbsBoxingViewFragment;
import com.bilibili.boxing.model.BoxingManager;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.utils.BoxingFileHelper;
import com.bilibili.boxing_impl.C1612R;
import com.bilibili.boxing_impl.p129a.BoxingMediaAdapter;
import com.bilibili.boxing_impl.view.HackyGridLayoutManager;
import com.bilibili.boxing_impl.view.SpacesItemDecoration;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bilibili.boxing_impl.ui.b */
/* loaded from: classes.dex */
public class BoxingBottomSheetFragment extends AbsBoxingViewFragment implements View.OnClickListener {

    /* renamed from: c */
    public static final String f10641c = "com.bilibili.boxing_impl.ui.BoxingBottomSheetFragment";

    /* renamed from: d */
    private static final int f10642d = 3;

    /* renamed from: e */
    private boolean f10643e;

    /* renamed from: f */
    private BoxingMediaAdapter f10644f;

    /* renamed from: g */
    private ProgressDialog f10645g;

    /* renamed from: h */
    private RecyclerView f10646h;

    /* renamed from: i */
    private TextView f10647i;

    /* renamed from: j */
    private ProgressBar f10648j;

    /* renamed from: l */
    public static BoxingBottomSheetFragment m27767l() {
        return new BoxingBottomSheetFragment();
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f10644f = new BoxingMediaAdapter(getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C1612R.C1615layout.fragment_boxing_bottom_sheet, viewGroup, false);
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f10647i = (TextView) view.findViewById(C1612R.C1614id.empty_txt);
        this.f10646h = (RecyclerView) view.findViewById(C1612R.C1614id.media_recycleview);
        this.f10646h.setHasFixedSize(true);
        this.f10648j = (ProgressBar) view.findViewById(C1612R.C1614id.loading);
        HackyGridLayoutManager hackyGridLayoutManager = new HackyGridLayoutManager(getActivity(), 3);
        hackyGridLayoutManager.mo11865d(true);
        this.f10646h.setLayoutManager(hackyGridLayoutManager);
        this.f10646h.m32970a(new SpacesItemDecoration(getResources().getDimensionPixelOffset(C1612R.dimen.boxing_media_margin), 3));
        this.f10646h.setAdapter(this.f10644f);
        this.f10646h.mo9914a(new C1634c());
        this.f10644f.m27806b(new View$OnClickListenerC1633b());
        this.f10644f.m27811a(new View$OnClickListenerC1632a());
        view.findViewById(C1612R.C1614id.finish_txt).setOnClickListener(this);
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo27750a(int i, int i2) {
        m27766m();
        super.mo27750a(i, i2);
    }

    /* renamed from: m */
    private void m27766m() {
        if (this.f10645g == null) {
            this.f10645g = new ProgressDialog(getActivity());
            this.f10645g.setIndeterminate(true);
            this.f10645g.setMessage(getString(C1612R.string.boxing_handling));
        }
        if (!this.f10645g.isShowing()) {
            this.f10645g.show();
        }
    }

    /* renamed from: n */
    private void m27765n() {
        ProgressDialog progressDialog = this.f10645g;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f10645g.hide();
            this.f10645g.dismiss();
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: a */
    public void mo6512a(List<BaseMedia> list, int i) {
        if (list == null || (m27768c(list) && m27768c(this.f10644f.m27803c()))) {
            m27764o();
            return;
        }
        m27763p();
        this.f10644f.m27804b(list);
    }

    /* renamed from: c */
    private boolean m27768c(List<BaseMedia> list) {
        return list.isEmpty() && !BoxingManager.m28020a().m28016b().m27996a();
    }

    /* renamed from: o */
    private void m27764o() {
        this.f10647i.setVisibility(0);
        this.f10646h.setVisibility(8);
        this.f10648j.setVisibility(8);
    }

    /* renamed from: p */
    private void m27763p() {
        this.f10648j.setVisibility(8);
        this.f10647i.setVisibility(8);
        this.f10646h.setVisibility(0);
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo27745a(BaseMedia baseMedia) {
        m27765n();
        this.f10643e = false;
        if (baseMedia != null) {
            List<BaseMedia> a = this.f10644f.m27812a();
            a.add(baseMedia);
            mo28049b(a);
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: d */
    public void mo27731d() {
        this.f10643e = false;
        m27765n();
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo27751a() {
        m28077f();
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo27737a(String[] strArr, Exception exc) {
        if (strArr.length > 0 && strArr[0].equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
            m27764o();
            Toast.makeText(getContext(), C1612R.string.boxing_storage_permission_deny, 0).show();
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo27749a(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (strArr[0].equals(f10398a[0])) {
            mo27751a();
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: b */
    public void mo27736b() {
        this.f10644f.m27807b();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (C1612R.C1614id.finish_txt == view.getId()) {
            mo28049b(null);
        }
    }

    /* compiled from: BoxingBottomSheetFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.b$b */
    /* loaded from: classes.dex */
    private class View$OnClickListenerC1633b implements View.OnClickListener {
        private View$OnClickListenerC1633b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((BaseMedia) view.getTag());
            BoxingBottomSheetFragment.this.mo28049b(arrayList);
        }
    }

    /* compiled from: BoxingBottomSheetFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.b$a */
    /* loaded from: classes.dex */
    private class View$OnClickListenerC1632a implements View.OnClickListener {
        private View$OnClickListenerC1632a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!BoxingBottomSheetFragment.this.f10643e) {
                BoxingBottomSheetFragment.this.f10643e = true;
                BoxingBottomSheetFragment bVar = BoxingBottomSheetFragment.this;
                bVar.m28085a(bVar.getActivity(), BoxingBottomSheetFragment.this, BoxingFileHelper.f10559a);
            }
        }
    }

    /* compiled from: BoxingBottomSheetFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.b$c */
    /* loaded from: classes.dex */
    private class C1634c extends RecyclerView.AbstractC0819k {
        private C1634c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0819k
        /* renamed from: a */
        public void mo8132a(RecyclerView recyclerView, int i, int i2) {
            int childCount = recyclerView.getChildCount();
            if (childCount > 0) {
                if (recyclerView.m32915g(recyclerView.getChildAt(childCount - 1)) == recyclerView.getAdapter().getItemCount() - 1 && BoxingBottomSheetFragment.this.m28075h() && BoxingBottomSheetFragment.this.m28074i()) {
                    BoxingBottomSheetFragment.this.m28073j();
                }
            }
        }
    }
}
