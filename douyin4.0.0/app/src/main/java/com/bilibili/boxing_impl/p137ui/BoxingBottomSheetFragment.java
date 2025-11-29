package com.bilibili.boxing_impl.p137ui;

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
import com.bilibili.boxing_impl.C1824R;
import com.bilibili.boxing_impl.p136a.BoxingMediaAdapter;
import com.bilibili.boxing_impl.view.HackyGridLayoutManager;
import com.bilibili.boxing_impl.view.SpacesItemDecoration;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bilibili.boxing_impl.ui.b */
/* loaded from: classes.dex */
public class BoxingBottomSheetFragment extends AbsBoxingViewFragment implements View.OnClickListener {

    /* renamed from: c */
    public static final String f12159c = "com.bilibili.boxing_impl.ui.BoxingBottomSheetFragment";

    /* renamed from: d */
    private static final int f12160d = 3;

    /* renamed from: e */
    private boolean f12161e;

    /* renamed from: f */
    private BoxingMediaAdapter f12162f;

    /* renamed from: g */
    private ProgressDialog f12163g;

    /* renamed from: h */
    private RecyclerView f12164h;

    /* renamed from: i */
    private TextView f12165i;

    /* renamed from: j */
    private ProgressBar f12166j;

    /* renamed from: l */
    public static BoxingBottomSheetFragment m31646l() {
        return new BoxingBottomSheetFragment();
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f12162f = new BoxingMediaAdapter(getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C1824R.C1827layout.fragment_boxing_bottom_sheet, viewGroup, false);
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f12165i = (TextView) view.findViewById(C1824R.C1826id.empty_txt);
        this.f12164h = (RecyclerView) view.findViewById(C1824R.C1826id.media_recycleview);
        this.f12164h.setHasFixedSize(true);
        this.f12166j = (ProgressBar) view.findViewById(C1824R.C1826id.loading);
        HackyGridLayoutManager hackyGridLayoutManager = new HackyGridLayoutManager(getActivity(), 3);
        hackyGridLayoutManager.setSmoothScrollbarEnabled(true);
        this.f12164h.setLayoutManager(hackyGridLayoutManager);
        this.f12164h.addItemDecoration(new SpacesItemDecoration(getResources().getDimensionPixelOffset(C1824R.dimen.boxing_media_margin), 3));
        this.f12164h.setAdapter(this.f12162f);
        this.f12164h.addOnScrollListener(new C1846c());
        this.f12162f.m31685b(new View$OnClickListenerC1845b());
        this.f12162f.m31690a(new View$OnClickListenerC1844a());
        view.findViewById(C1824R.C1826id.finish_txt).setOnClickListener(this);
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo31629a(int i, int i2) {
        m31645m();
        super.mo31629a(i, i2);
    }

    /* renamed from: m */
    private void m31645m() {
        if (this.f12163g == null) {
            this.f12163g = new ProgressDialog(getActivity());
            this.f12163g.setIndeterminate(true);
            this.f12163g.setMessage(getString(C1824R.string.boxing_handling));
        }
        if (!this.f12163g.isShowing()) {
            this.f12163g.show();
        }
    }

    /* renamed from: n */
    private void m31644n() {
        ProgressDialog progressDialog = this.f12163g;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f12163g.hide();
            this.f12163g.dismiss();
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: a */
    public void mo6687a(List<BaseMedia> list, int i) {
        if (list == null || (m31647c(list) && m31647c(this.f12162f.m31682c()))) {
            m31643o();
            return;
        }
        m31642p();
        this.f12162f.m31683b(list);
    }

    /* renamed from: c */
    private boolean m31647c(List<BaseMedia> list) {
        return list.isEmpty() && !BoxingManager.m31870a().m31866b().m31846a();
    }

    /* renamed from: o */
    private void m31643o() {
        this.f12165i.setVisibility(0);
        this.f12164h.setVisibility(8);
        this.f12166j.setVisibility(8);
    }

    /* renamed from: p */
    private void m31642p() {
        this.f12166j.setVisibility(8);
        this.f12165i.setVisibility(8);
        this.f12164h.setVisibility(0);
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo31624a(BaseMedia baseMedia) {
        m31644n();
        this.f12161e = false;
        if (baseMedia != null) {
            List<BaseMedia> a = this.f12162f.m31691a();
            a.add(baseMedia);
            mo31899b(a);
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: d */
    public void mo31610d() {
        this.f12161e = false;
        m31644n();
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo31630a() {
        m31927f();
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo31616a(String[] strArr, Exception exc) {
        if (strArr.length > 0 && strArr[0].equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
            m31643o();
            Toast.makeText(getContext(), C1824R.string.boxing_storage_permission_deny, 0).show();
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo31628a(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (strArr[0].equals(f11928a[0])) {
            mo31630a();
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: b */
    public void mo31615b() {
        this.f12162f.m31686b();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (C1824R.C1826id.finish_txt == view.getId()) {
            mo31899b(null);
        }
    }

    /* compiled from: BoxingBottomSheetFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.b$b */
    /* loaded from: classes.dex */
    private class View$OnClickListenerC1845b implements View.OnClickListener {
        private View$OnClickListenerC1845b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((BaseMedia) view.getTag());
            BoxingBottomSheetFragment.this.mo31899b(arrayList);
        }
    }

    /* compiled from: BoxingBottomSheetFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.b$a */
    /* loaded from: classes.dex */
    private class View$OnClickListenerC1844a implements View.OnClickListener {
        private View$OnClickListenerC1844a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!BoxingBottomSheetFragment.this.f12161e) {
                BoxingBottomSheetFragment.this.f12161e = true;
                BoxingBottomSheetFragment bVar = BoxingBottomSheetFragment.this;
                bVar.m31935a(bVar.getActivity(), BoxingBottomSheetFragment.this, BoxingFileHelper.f12077a);
            }
        }
    }

    /* compiled from: BoxingBottomSheetFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.b$c */
    /* loaded from: classes.dex */
    private class C1846c extends RecyclerView.AbstractC0946j {
        private C1846c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0946j
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            int childCount = recyclerView.getChildCount();
            if (childCount > 0) {
                if (recyclerView.getChildAdapterPosition(recyclerView.getChildAt(childCount - 1)) == recyclerView.getAdapter().getItemCount() - 1 && BoxingBottomSheetFragment.this.m31925h() && BoxingBottomSheetFragment.this.m31924i()) {
                    BoxingBottomSheetFragment.this.m31923j();
                }
            }
        }
    }
}
