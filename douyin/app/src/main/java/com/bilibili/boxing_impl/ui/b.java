package com.bilibili.boxing_impl.ui;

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
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing_impl.R;
import com.bilibili.boxing_impl.view.HackyGridLayoutManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BoxingBottomSheetFragment.java */
/* loaded from: classes.dex */
public class b extends com.bilibili.boxing.a implements View.OnClickListener {
    public static final String A0 = "com.bilibili.boxing_impl.ui.BoxingBottomSheetFragment";
    private static final int B0 = 3;
    private boolean u0;
    private com.bilibili.boxing_impl.d.b v0;
    private ProgressDialog w0;
    private RecyclerView x0;
    private TextView y0;
    private ProgressBar z0;

    /* compiled from: BoxingBottomSheetFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private class View$OnClickListenerC0131b implements View.OnClickListener {
        private View$OnClickListenerC0131b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!b.this.u0) {
                b.this.u0 = true;
                b bVar = b.this;
                bVar.a(bVar.getActivity(), b.this, com.bilibili.boxing.utils.c.f3394a);
            }
        }
    }

    /* compiled from: BoxingBottomSheetFragment.java */
    /* loaded from: classes.dex */
    private class c implements View.OnClickListener {
        private c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((BaseMedia) view.getTag());
            b.this.a((List<BaseMedia>) arrayList);
        }
    }

    /* compiled from: BoxingBottomSheetFragment.java */
    /* loaded from: classes.dex */
    private class d extends RecyclerView.q {
        private d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            int childCount = recyclerView.getChildCount();
            if (childCount > 0) {
                if (recyclerView.getChildAdapterPosition(recyclerView.getChildAt(childCount - 1)) == recyclerView.getAdapter().getItemCount() - 1 && b.this.k() && b.this.h()) {
                    b.this.o();
                }
            }
        }
    }

    private boolean c(List<BaseMedia> list) {
        return list.isEmpty() && !com.bilibili.boxing.g.b.b().a().o();
    }

    private void q() {
        ProgressDialog progressDialog = this.w0;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.w0.hide();
            this.w0.dismiss();
        }
    }

    public static b r() {
        return new b();
    }

    private void s() {
        this.z0.setVisibility(8);
        this.y0.setVisibility(8);
        this.x0.setVisibility(0);
    }

    private void t() {
        this.y0.setVisibility(0);
        this.x0.setVisibility(8);
        this.z0.setVisibility(8);
    }

    private void u() {
        if (this.w0 == null) {
            this.w0 = new ProgressDialog(getActivity());
            this.w0.setIndeterminate(true);
            this.w0.setMessage(getString(R.string.boxing_handling));
        }
        if (!this.w0.isShowing()) {
            this.w0.show();
        }
    }

    @Override // com.bilibili.boxing.a, com.bilibili.boxing.h.a.b
    public void e() {
        this.v0.d();
    }

    @Override // com.bilibili.boxing.a
    public void n() {
        this.u0 = false;
        q();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (R.id.finish_txt == view.getId()) {
            a((List<BaseMedia>) null);
        }
    }

    @Override // com.bilibili.boxing.a, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.v0 = new com.bilibili.boxing_impl.d.b(getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_boxing_bottom_sheet, viewGroup, false);
    }

    @Override // com.bilibili.boxing.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.y0 = (TextView) view.findViewById(R.id.empty_txt);
        this.x0 = (RecyclerView) view.findViewById(R.id.media_recycleview);
        this.x0.setHasFixedSize(true);
        this.z0 = (ProgressBar) view.findViewById(R.id.loading);
        HackyGridLayoutManager hackyGridLayoutManager = new HackyGridLayoutManager(getActivity(), 3);
        hackyGridLayoutManager.setSmoothScrollbarEnabled(true);
        this.x0.setLayoutManager(hackyGridLayoutManager);
        this.x0.addItemDecoration(new com.bilibili.boxing_impl.view.a(getResources().getDimensionPixelOffset(R.dimen.boxing_media_margin), 3));
        this.x0.setAdapter(this.v0);
        this.x0.addOnScrollListener(new d());
        this.v0.b(new c());
        this.v0.a(new View$OnClickListenerC0131b());
        view.findViewById(R.id.finish_txt).setOnClickListener(this);
    }

    @Override // com.bilibili.boxing.a
    public void p() {
        m();
    }

    @Override // com.bilibili.boxing.a
    public void a(int i, int i2) {
        u();
        super.a(i, i2);
    }

    @Override // com.bilibili.boxing.a, com.bilibili.boxing.h.a.b
    public void a(List<BaseMedia> list, int i) {
        if (list == null || (c(list) && c(this.v0.e()))) {
            t();
            return;
        }
        s();
        this.v0.a(list);
    }

    @Override // com.bilibili.boxing.a
    public void a(BaseMedia baseMedia) {
        q();
        this.u0 = false;
        if (baseMedia != null) {
            List<BaseMedia> f = this.v0.f();
            f.add(baseMedia);
            a(f);
        }
    }

    @Override // com.bilibili.boxing.a
    public void a(String[] strArr, Exception exc) {
        if (strArr.length > 0 && strArr[0].equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
            t();
            Toast.makeText(getContext(), R.string.boxing_storage_permission_deny, 0).show();
        }
    }

    @Override // com.bilibili.boxing.a
    public void a(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (strArr[0].equals(com.bilibili.boxing.a.r0[0])) {
            p();
        }
    }
}
