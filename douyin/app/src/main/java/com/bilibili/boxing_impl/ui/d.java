package com.bilibili.boxing_impl.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.AlbumEntity;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing_impl.R;
import com.bilibili.boxing_impl.d.a;
import com.bilibili.boxing_impl.d.b;
import com.bilibili.boxing_impl.view.HackyGridLayoutManager;
import com.bilibili.boxing_impl.view.MediaItemLayout;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BoxingViewFragment.java */
/* loaded from: classes.dex */
public class d extends com.bilibili.boxing.a implements View.OnClickListener {
    public static final String I0 = "com.bilibili.boxing_impl.ui.BoxingViewFragment";
    private static final int J0 = 9086;
    private static final int K0 = 9087;
    private static final int L0 = 3;
    private com.bilibili.boxing_impl.d.a A0;
    private ProgressDialog B0;
    private TextView C0;
    private TextView D0;
    private PopupWindow E0;
    private ProgressBar F0;
    private int G0;
    g H0;
    private boolean u0;
    private boolean v0;
    private Button w0;
    private Button x0;
    private RecyclerView y0;
    private com.bilibili.boxing_impl.d.b z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BoxingViewFragment.java */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BoxingViewFragment.java */
        /* renamed from: com.bilibili.boxing_impl.ui.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class View$OnClickListenerC0132a implements View.OnClickListener {
            View$OnClickListenerC0132a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                d.this.r();
            }
        }

        a() {
        }

        @NonNull
        private View a() {
            View inflate = LayoutInflater.from(d.this.getActivity()).inflate(R.layout.layout_boxing_album, (ViewGroup) null);
            RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.album_recycleview);
            recyclerView.setLayoutManager(new LinearLayoutManager(inflate.getContext(), 1, false));
            recyclerView.addItemDecoration(new com.bilibili.boxing_impl.view.a(2, 1));
            inflate.findViewById(R.id.album_shadow).setOnClickListener(new View$OnClickListenerC0132a());
            d.this.A0.a(new b(d.this, null));
            recyclerView.setAdapter(d.this.A0);
            return inflate;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (d.this.E0 == null) {
                int c2 = com.bilibili.boxing_impl.c.c(view.getContext()) - (com.bilibili.boxing_impl.c.f(view.getContext()) + com.bilibili.boxing_impl.c.e(view.getContext()));
                View a2 = a();
                d.this.E0 = new PopupWindow(a2, -1, c2, true);
                d.this.E0.setAnimationStyle(R.style.Boxing_PopupAnimation);
                d.this.E0.setOutsideTouchable(true);
                d.this.E0.setBackgroundDrawable(new ColorDrawable(androidx.core.content.c.a(view.getContext(), R.color.boxing_colorPrimaryAlpha)));
                d.this.E0.setContentView(a2);
            }
            d.this.E0.showAsDropDown(view, 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BoxingViewFragment.java */
    /* loaded from: classes.dex */
    public class b implements a.b {
        private b() {
        }

        @Override // com.bilibili.boxing_impl.d.a.b
        public void a(View view, int i) {
            com.bilibili.boxing_impl.d.a aVar = d.this.A0;
            if (!(aVar == null || aVar.f() == i)) {
                List<AlbumEntity> d2 = aVar.d();
                aVar.a(i);
                AlbumEntity albumEntity = d2.get(i);
                d.this.a(0, albumEntity.q0);
                TextView textView = d.this.D0;
                String str = albumEntity.r0;
                if (str == null) {
                    str = d.this.getString(R.string.boxing_default_album_name);
                }
                textView.setText(str);
                for (AlbumEntity albumEntity2 : d2) {
                    albumEntity2.p0 = false;
                }
                albumEntity.p0 = true;
                aVar.notifyDataSetChanged();
            }
            d.this.r();
        }

        /* synthetic */ b(d dVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BoxingViewFragment.java */
    /* loaded from: classes.dex */
    public class c implements View.OnClickListener {
        private c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (com.bilibili.boxing.g.b.b().a().u()) {
                g gVar = d.this.H0;
                if (gVar != null) {
                    gVar.a();
                }
            } else if (!d.this.v0) {
                d.this.v0 = true;
                d dVar = d.this;
                dVar.a(dVar.getActivity(), d.this, com.bilibili.boxing.utils.c.f3394a);
            }
        }

        /* synthetic */ c(d dVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BoxingViewFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0133d implements b.e {
        private C0133d() {
        }

        @Override // com.bilibili.boxing_impl.d.b.e
        public void a(View view, BaseMedia baseMedia) {
            if (baseMedia instanceof ImageMedia) {
                ImageMedia imageMedia = (ImageMedia) baseMedia;
                boolean z = !imageMedia.isSelected();
                MediaItemLayout mediaItemLayout = (MediaItemLayout) view;
                List<BaseMedia> f = d.this.z0.f();
                if (z) {
                    if (f.size() >= d.this.G0) {
                        d dVar = d.this;
                        Toast.makeText(d.this.getActivity(), dVar.getString(R.string.boxing_too_many_picture_fmt, Integer.valueOf(dVar.G0)), 0).show();
                        return;
                    } else if (!f.contains(imageMedia)) {
                        if (imageMedia.isGifOverSize()) {
                            Toast.makeText(d.this.getActivity(), R.string.boxing_gif_too_big, 0).show();
                            return;
                        }
                        f.add(imageMedia);
                    }
                } else if (f.size() >= 1 && f.contains(imageMedia)) {
                    f.remove(imageMedia);
                }
                imageMedia.setSelected(z);
                mediaItemLayout.setChecked(z);
                d.this.d(f);
            }
        }

        /* synthetic */ C0133d(d dVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BoxingViewFragment.java */
    /* loaded from: classes.dex */
    public class e implements View.OnClickListener {
        private e() {
        }

        private void a(int i) {
            if (!d.this.u0) {
                AlbumEntity e = d.this.A0.e();
                String str = e != null ? e.q0 : "";
                d.this.u0 = true;
                com.bilibili.boxing.b.b().a(d.this.getContext(), BoxingViewActivity.class, (ArrayList) d.this.z0.f(), i, str).a(d.this, d.J0, BoxingConfig.ViewMode.EDIT);
            }
        }

        private void b(BaseMedia baseMedia) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(baseMedia);
            d.this.a((List<BaseMedia>) arrayList);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseMedia baseMedia = (BaseMedia) view.getTag();
            int intValue = ((Integer) view.getTag(R.id.media_item_check)).intValue();
            BoxingConfig.Mode h = com.bilibili.boxing.g.b.b().a().h();
            if (h == BoxingConfig.Mode.SINGLE_IMG) {
                a(baseMedia);
            } else if (h == BoxingConfig.Mode.MULTI_IMG) {
                a(intValue);
            } else if (h == BoxingConfig.Mode.VIDEO) {
                b(baseMedia);
            }
        }

        /* synthetic */ e(d dVar, a aVar) {
            this();
        }

        private void a(BaseMedia baseMedia) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(baseMedia);
            if (d.this.j()) {
                d.this.a(baseMedia, d.K0);
            } else {
                d.this.a((List<BaseMedia>) arrayList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BoxingViewFragment.java */
    /* loaded from: classes.dex */
    public class f extends RecyclerView.q {
        private f() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            int childCount = recyclerView.getChildCount();
            if (childCount > 0) {
                if (recyclerView.getChildAdapterPosition(recyclerView.getChildAt(childCount - 1)) == recyclerView.getAdapter().getItemCount() - 1 && d.this.k() && d.this.h()) {
                    d.this.o();
                }
            }
        }

        /* synthetic */ f(d dVar, a aVar) {
            this();
        }
    }

    /* compiled from: BoxingViewFragment.java */
    /* loaded from: classes.dex */
    public interface g {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        PopupWindow popupWindow = this.E0;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.E0.dismiss();
        }
    }

    private void s() {
        ProgressDialog progressDialog = this.B0;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.B0.hide();
            this.B0.dismiss();
        }
    }

    private void t() {
        HackyGridLayoutManager hackyGridLayoutManager = new HackyGridLayoutManager(getActivity(), 3);
        hackyGridLayoutManager.setSmoothScrollbarEnabled(true);
        this.y0.setLayoutManager(hackyGridLayoutManager);
        this.y0.addItemDecoration(new com.bilibili.boxing_impl.view.a(getResources().getDimensionPixelOffset(R.dimen.boxing_media_margin), 3));
        this.z0.a(new c(this, null));
        this.z0.a(new C0133d(this, null));
        this.z0.b(new e(this, null));
        this.y0.setAdapter(this.z0);
        this.y0.addOnScrollListener(new f(this, null));
    }

    public static d u() {
        return new d();
    }

    private void v() {
        this.F0.setVisibility(8);
        this.C0.setVisibility(8);
        this.y0.setVisibility(0);
    }

    private void w() {
        this.F0.setVisibility(8);
        this.C0.setVisibility(0);
        this.y0.setVisibility(8);
    }

    private void x() {
        if (this.B0 == null) {
            this.B0 = new ProgressDialog(getActivity());
            this.B0.setIndeterminate(true);
            this.B0.setMessage(getString(R.string.boxing_handling));
        }
        if (!this.B0.isShowing()) {
            this.B0.show();
        }
    }

    @Override // com.bilibili.boxing.a
    public void n() {
        this.v0 = false;
        s();
    }

    @Override // com.bilibili.boxing.a, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (intent != null && i2 == -1 && i == J0) {
            this.u0 = false;
            boolean booleanExtra = intent.getBooleanExtra("com.bilibili.boxing_impl.ui.BoxingViewActivity.type_back", false);
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(com.bilibili.boxing.b.f3345b);
            a(parcelableArrayListExtra, this.z0.e(), booleanExtra);
            if (booleanExtra) {
                this.z0.b(parcelableArrayListExtra);
            }
            d(parcelableArrayListExtra);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.choose_ok_btn) {
            a(this.z0.f());
        } else if (id == R.id.choose_preview_btn && !this.u0) {
            this.u0 = true;
            com.bilibili.boxing.b.b().a(getActivity(), BoxingViewActivity.class, (ArrayList) this.z0.f()).a(this, J0, BoxingConfig.ViewMode.PRE_EDIT);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragmant_boxing_view, viewGroup, false);
    }

    @Override // com.bilibili.boxing.a, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        a(bundle, (ArrayList) q().f());
    }

    @Override // com.bilibili.boxing.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        b(view);
        super.onViewCreated(view, bundle);
    }

    @Override // com.bilibili.boxing.a
    public void p() {
        m();
        l();
    }

    public com.bilibili.boxing_impl.d.b q() {
        return this.z0;
    }

    private boolean c(List<BaseMedia> list) {
        return list.isEmpty() && !com.bilibili.boxing.g.b.b().a().o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(List<BaseMedia> list) {
        e(list);
        f(list);
    }

    private void f(List<BaseMedia> list) {
        if (this.w0 != null && list != null) {
            this.w0.setEnabled(list.size() > 0 && list.size() <= this.G0);
        }
    }

    @Override // com.bilibili.boxing.a, com.bilibili.boxing.h.a.b
    public void e() {
        this.z0.d();
    }

    private void b(View view) {
        this.C0 = (TextView) view.findViewById(R.id.empty_txt);
        this.y0 = (RecyclerView) view.findViewById(R.id.media_recycleview);
        this.y0.setHasFixedSize(true);
        this.F0 = (ProgressBar) view.findViewById(R.id.loading);
        t();
        if (BoxingConfig.Mode.VIDEO == com.bilibili.boxing.g.b.b().a().h()) {
            this.C0.setText("没有找到合适的视频呢\n（短视频15秒到五分钟，长视频大于五分钟）");
        }
        boolean n = com.bilibili.boxing.g.b.b().a().n();
        view.findViewById(R.id.multi_picker_layout).setVisibility(n ? 0 : 8);
        if (n) {
            this.w0 = (Button) view.findViewById(R.id.choose_preview_btn);
            this.x0 = (Button) view.findViewById(R.id.choose_ok_btn);
            this.w0.setOnClickListener(this);
            this.x0.setOnClickListener(this);
            d(this.z0.f());
        }
    }

    private void e(List<BaseMedia> list) {
        String str;
        if (this.x0 != null && list != null) {
            boolean z = list.size() > 0 && list.size() <= this.G0;
            this.x0.setEnabled(z);
            Button button = this.x0;
            if (z) {
                str = getString(R.string.boxing_image_select_ok_fmt, String.valueOf(list.size()), String.valueOf(this.G0));
            } else {
                str = getString(R.string.boxing_ok);
            }
            button.setText(str);
        }
    }

    @Override // com.bilibili.boxing.a
    public void a(Bundle bundle, @Nullable List<BaseMedia> list) {
        this.A0 = new com.bilibili.boxing_impl.d.a(getContext());
        this.z0 = new com.bilibili.boxing_impl.d.b(getContext());
        this.z0.b(list);
        this.G0 = i();
    }

    @Override // com.bilibili.boxing.a
    public void a(String[] strArr, Exception exc) {
        if (strArr.length <= 0) {
            return;
        }
        if (strArr[0].equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
            Toast.makeText(getContext(), R.string.boxing_storage_permission_deny, 0).show();
            w();
        } else if (strArr[0].equals("android.permission.CAMERA")) {
            Toast.makeText(getContext(), R.string.boxing_camera_permission_deny, 0).show();
        }
    }

    @Override // com.bilibili.boxing.a
    public void a(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (strArr[0].equals(com.bilibili.boxing.a.r0[0])) {
            p();
        } else if (strArr[0].equals(com.bilibili.boxing.a.s0[0])) {
            a(getActivity(), this, (String) null);
        }
    }

    @Override // com.bilibili.boxing.a, com.bilibili.boxing.h.a.b
    public void b(@Nullable List<AlbumEntity> list) {
        TextView textView;
        if ((list == null || list.isEmpty()) && (textView = this.D0) != null) {
            textView.setCompoundDrawables(null, null, null, null);
            this.D0.setOnClickListener(null);
            return;
        }
        this.A0.a(list);
    }

    @Override // com.bilibili.boxing.a, com.bilibili.boxing.h.a.b
    public void a(@Nullable List<BaseMedia> list, int i) {
        if (list == null || (c(list) && c(this.z0.e()))) {
            w();
            return;
        }
        v();
        this.z0.a(list);
        a(list, this.z0.f());
    }

    @Override // com.bilibili.boxing.a
    public void a(BaseMedia baseMedia) {
        s();
        this.v0 = false;
        if (baseMedia != null) {
            if (j()) {
                a(baseMedia, K0);
                return;
            }
            com.bilibili.boxing_impl.d.b bVar = this.z0;
            if (bVar != null && bVar.f() != null) {
                List<BaseMedia> f2 = this.z0.f();
                f2.add(baseMedia);
                a(f2);
            }
        }
    }

    private void a(List<BaseMedia> list, List<BaseMedia> list2, boolean z) {
        if (z) {
            a(list2, list);
        } else {
            a(list);
        }
    }

    @Override // com.bilibili.boxing.a
    public void a(int i, int i2) {
        x();
        super.a(i, i2);
    }

    public void a(TextView textView) {
        this.D0 = textView;
        this.D0.setOnClickListener(new a());
    }

    public void a(g gVar) {
        this.H0 = gVar;
    }
}
