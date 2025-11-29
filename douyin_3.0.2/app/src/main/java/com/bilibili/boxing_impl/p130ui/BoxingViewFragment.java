package com.bilibili.boxing_impl.p130ui;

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
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bilibili.boxing.AbsBoxingViewFragment;
import com.bilibili.boxing.Boxing;
import com.bilibili.boxing.model.BoxingManager;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.AlbumEntity;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing.utils.BoxingFileHelper;
import com.bilibili.boxing_impl.C1612R;
import com.bilibili.boxing_impl.WindowManagerHelper;
import com.bilibili.boxing_impl.p129a.BoxingAlbumAdapter;
import com.bilibili.boxing_impl.p129a.BoxingMediaAdapter;
import com.bilibili.boxing_impl.view.HackyGridLayoutManager;
import com.bilibili.boxing_impl.view.MediaItemLayout;
import com.bilibili.boxing_impl.view.SpacesItemDecoration;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bilibili.boxing_impl.ui.d */
/* loaded from: classes.dex */
public class BoxingViewFragment extends AbsBoxingViewFragment implements View.OnClickListener {

    /* renamed from: c */
    public static final String f10661c = "com.bilibili.boxing_impl.ui.BoxingViewFragment";

    /* renamed from: e */
    private static final int f10662e = 9086;

    /* renamed from: f */
    private static final int f10663f = 9087;

    /* renamed from: g */
    private static final int f10664g = 3;

    /* renamed from: d */
    AbstractC1643f f10665d;

    /* renamed from: h */
    private boolean f10666h;

    /* renamed from: i */
    private boolean f10667i;

    /* renamed from: j */
    private Button f10668j;

    /* renamed from: k */
    private Button f10669k;

    /* renamed from: l */
    private RecyclerView f10670l;

    /* renamed from: m */
    private BoxingMediaAdapter f10671m;

    /* renamed from: n */
    private BoxingAlbumAdapter f10672n;

    /* renamed from: o */
    private ProgressDialog f10673o;

    /* renamed from: p */
    private TextView f10674p;

    /* renamed from: q */
    private TextView f10675q;

    /* renamed from: r */
    private PopupWindow f10676r;

    /* renamed from: s */
    private ProgressBar f10677s;

    /* renamed from: t */
    private int f10678t;

    /* compiled from: BoxingViewFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.d$f */
    /* loaded from: classes.dex */
    public interface AbstractC1643f {
        /* renamed from: a */
        void m27708a();
    }

    /* renamed from: l */
    public static BoxingViewFragment m27722l() {
        return new BoxingViewFragment();
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo27748a(Bundle bundle, @Nullable List<BaseMedia> list) {
        this.f10672n = new BoxingAlbumAdapter(getContext());
        this.f10671m = new BoxingMediaAdapter(getContext());
        this.f10671m.m27808a(list);
        this.f10678t = m28072k();
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo27751a() {
        m28077f();
        m28076g();
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo27737a(String[] strArr, Exception exc) {
        if (strArr.length <= 0) {
            return;
        }
        if (strArr[0].equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
            Toast.makeText(getContext(), C1612R.string.boxing_storage_permission_deny, 0).show();
            m27719o();
        } else if (strArr[0].equals("android.permission.CAMERA")) {
            Toast.makeText(getContext(), C1612R.string.boxing_camera_permission_deny, 0).show();
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo27749a(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (strArr[0].equals(f10398a[0])) {
            mo27751a();
        } else if (strArr[0].equals(f10399b[0])) {
            m28085a(getActivity(), this, (String) null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(C1612R.C1615layout.fragmant_boxing_view, viewGroup, false);
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        m27747a(view);
        super.onViewCreated(view, bundle);
    }

    /* renamed from: a */
    private void m27747a(View view) {
        this.f10674p = (TextView) view.findViewById(C1612R.C1614id.empty_txt);
        this.f10670l = (RecyclerView) view.findViewById(C1612R.C1614id.media_recycleview);
        this.f10670l.setHasFixedSize(true);
        this.f10677s = (ProgressBar) view.findViewById(C1612R.C1614id.loading);
        m27720n();
        if (BoxingConfig.Mode.VIDEO == BoxingManager.m28020a().m28016b().m27987d()) {
            this.f10674p.setText("没有找到15秒以上的视频");
        }
        boolean q = BoxingManager.m28020a().m28016b().m27968q();
        view.findViewById(C1612R.C1614id.multi_picker_layout).setVisibility(q ? 0 : 8);
        if (q) {
            this.f10668j = (Button) view.findViewById(C1612R.C1614id.choose_preview_btn);
            this.f10669k = (Button) view.findViewById(C1612R.C1614id.choose_ok_btn);
            this.f10668j.setOnClickListener(this);
            this.f10669k.setOnClickListener(this);
            m27729d(this.f10671m.m27812a());
        }
    }

    /* renamed from: n */
    private void m27720n() {
        HackyGridLayoutManager hackyGridLayoutManager = new HackyGridLayoutManager(getActivity(), 3);
        hackyGridLayoutManager.mo11865d(true);
        this.f10670l.setLayoutManager(hackyGridLayoutManager);
        this.f10670l.m32970a(new SpacesItemDecoration(getResources().getDimensionPixelOffset(C1612R.dimen.boxing_media_margin), 3));
        this.f10671m.m27811a(new View$OnClickListenerC1639b());
        this.f10671m.m27810a(new C1640c());
        this.f10671m.m27806b(new View$OnClickListenerC1641d());
        this.f10670l.setAdapter(this.f10671m);
        this.f10670l.mo9914a(new C1642e());
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: a */
    public void mo6512a(@Nullable List<BaseMedia> list, int i) {
        if (list == null || (m27732c(list) && m27732c(this.f10671m.m27803c()))) {
            m27719o();
            return;
        }
        m27718p();
        this.f10671m.m27804b(list);
        m28079a(list, this.f10671m.m27812a());
    }

    /* renamed from: c */
    private boolean m27732c(List<BaseMedia> list) {
        return list.isEmpty() && !BoxingManager.m28020a().m28016b().m27996a();
    }

    /* renamed from: o */
    private void m27719o() {
        this.f10677s.setVisibility(8);
        this.f10674p.setVisibility(0);
        this.f10670l.setVisibility(8);
    }

    /* renamed from: p */
    private void m27718p() {
        this.f10677s.setVisibility(8);
        this.f10674p.setVisibility(8);
        this.f10670l.setVisibility(0);
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: a */
    public void mo27739a(@Nullable List<AlbumEntity> list) {
        TextView textView;
        if ((list == null || list.isEmpty()) && (textView = this.f10675q) != null) {
            textView.setCompoundDrawables(null, null, null, null);
            this.f10675q.setOnClickListener(null);
            return;
        }
        this.f10672n.m27815a(list);
    }

    /* renamed from: m */
    public BoxingMediaAdapter m27721m() {
        return this.f10671m;
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: b */
    public void mo27736b() {
        this.f10671m.m27807b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m27729d(List<BaseMedia> list) {
        m27725f(list);
        m27727e(list);
    }

    /* renamed from: e */
    private void m27727e(List<BaseMedia> list) {
        if (this.f10668j != null && list != null) {
            this.f10668j.setEnabled(list.size() > 0 && list.size() <= this.f10678t);
        }
    }

    /* renamed from: f */
    private void m27725f(List<BaseMedia> list) {
        String str;
        if (this.f10669k != null && list != null) {
            boolean z = list.size() > 0 && list.size() <= this.f10678t;
            this.f10669k.setEnabled(z);
            Button button = this.f10669k;
            if (z) {
                str = getString(C1612R.string.boxing_image_select_ok_fmt, String.valueOf(list.size()), String.valueOf(this.f10678t));
            } else {
                str = getString(C1612R.string.boxing_ok);
            }
            button.setText(str);
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo27745a(BaseMedia baseMedia) {
        m27716r();
        this.f10667i = false;
        if (baseMedia != null) {
            if (m28078e()) {
                mo28050a(baseMedia, f10663f);
                return;
            }
            BoxingMediaAdapter bVar = this.f10671m;
            if (bVar != null && bVar.m27812a() != null) {
                List<BaseMedia> a = this.f10671m.m27812a();
                a.add(baseMedia);
                mo28049b(a);
            }
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: d */
    public void mo27731d() {
        this.f10667i = false;
        m27716r();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C1612R.C1614id.choose_ok_btn) {
            mo28049b(this.f10671m.m27812a());
        } else if (id == C1612R.C1614id.choose_preview_btn && !this.f10666h) {
            this.f10666h = true;
            Boxing.m28070a().m28063a(getActivity(), BoxingViewActivity.class, (ArrayList) this.f10671m.m27812a()).m28058a(this, f10662e, BoxingConfig.ViewMode.PRE_EDIT);
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (intent != null && i2 == -1 && i == f10662e) {
            this.f10666h = false;
            boolean booleanExtra = intent.getBooleanExtra("com.bilibili.boxing_impl.ui.BoxingViewActivity.type_back", false);
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(Boxing.f10405a);
            m27738a(parcelableArrayListExtra, this.f10671m.m27803c(), booleanExtra);
            if (booleanExtra) {
                this.f10671m.m27808a(parcelableArrayListExtra);
            }
            m27729d(parcelableArrayListExtra);
        }
    }

    /* renamed from: a */
    private void m27738a(List<BaseMedia> list, List<BaseMedia> list2, boolean z) {
        if (z) {
            m28079a(list2, list);
        } else {
            mo28049b(list);
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo27750a(int i, int i2) {
        m27717q();
        super.mo27750a(i, i2);
    }

    /* renamed from: q */
    private void m27717q() {
        if (this.f10673o == null) {
            this.f10673o = new ProgressDialog(getActivity());
            this.f10673o.setIndeterminate(true);
            this.f10673o.setMessage(getString(C1612R.string.boxing_handling));
        }
        if (!this.f10673o.isShowing()) {
            this.f10673o.show();
        }
    }

    /* renamed from: r */
    private void m27716r() {
        ProgressDialog progressDialog = this.f10673o;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f10673o.hide();
            this.f10673o.dismiss();
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        m28082a(bundle, (ArrayList) m27721m().m27812a());
    }

    /* renamed from: a */
    public void m27746a(TextView textView) {
        this.f10675q = textView;
        this.f10675q.setOnClickListener(new View.OnClickListener() { // from class: com.bilibili.boxing_impl.ui.d.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BoxingViewFragment.this.f10676r == null) {
                    int a = WindowManagerHelper.m27802a(view.getContext()) - (WindowManagerHelper.m27799d(view.getContext()) + WindowManagerHelper.m27800c(view.getContext()));
                    View a2 = m27714a();
                    BoxingViewFragment.this.f10676r = new PopupWindow(a2, -1, a, true);
                    BoxingViewFragment.this.f10676r.setAnimationStyle(C1612R.style.Boxing_PopupAnimation);
                    BoxingViewFragment.this.f10676r.setOutsideTouchable(true);
                    BoxingViewFragment.this.f10676r.setBackgroundDrawable(new ColorDrawable(ContextCompat.m35928c(view.getContext(), C1612R.color.boxing_colorPrimaryAlpha)));
                    BoxingViewFragment.this.f10676r.setContentView(a2);
                }
                BoxingViewFragment.this.f10676r.showAsDropDown(view, 0, 0);
            }

            @NonNull
            /* renamed from: a */
            private View m27714a() {
                View inflate = LayoutInflater.from(BoxingViewFragment.this.getActivity()).inflate(C1612R.C1615layout.layout_boxing_album, (ViewGroup) null);
                RecyclerView recyclerView = (RecyclerView) inflate.findViewById(C1612R.C1614id.album_recycleview);
                recyclerView.setLayoutManager(new LinearLayoutManager(inflate.getContext(), 1, false));
                recyclerView.m32970a(new SpacesItemDecoration(2, 1));
                inflate.findViewById(C1612R.C1614id.album_shadow).setOnClickListener(new View.OnClickListener() { // from class: com.bilibili.boxing_impl.ui.d.1.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        BoxingViewFragment.this.m27715s();
                    }
                });
                BoxingViewFragment.this.f10672n.m27816a(new C1638a());
                recyclerView.setAdapter(BoxingViewFragment.this.f10672n);
                return inflate;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m27715s() {
        PopupWindow popupWindow = this.f10676r;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.f10676r.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BoxingViewFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.d$e */
    /* loaded from: classes.dex */
    public class C1642e extends RecyclerView.AbstractC0819k {
        private C1642e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0819k
        /* renamed from: a */
        public void mo8132a(RecyclerView recyclerView, int i, int i2) {
            int childCount = recyclerView.getChildCount();
            if (childCount > 0) {
                if (recyclerView.m32915g(recyclerView.getChildAt(childCount - 1)) == recyclerView.getAdapter().getItemCount() - 1 && BoxingViewFragment.this.m28075h() && BoxingViewFragment.this.m28074i()) {
                    BoxingViewFragment.this.m28073j();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BoxingViewFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.d$d */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC1641d implements View.OnClickListener {
        private View$OnClickListenerC1641d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseMedia baseMedia = (BaseMedia) view.getTag();
            int intValue = ((Integer) view.getTag(C1612R.C1614id.media_item_check)).intValue();
            BoxingConfig.Mode d = BoxingManager.m28020a().m28016b().m27987d();
            if (d == BoxingConfig.Mode.SINGLE_IMG) {
                m27709b(baseMedia);
            } else if (d == BoxingConfig.Mode.MULTI_IMG) {
                m27711a(intValue);
            } else if (d == BoxingConfig.Mode.VIDEO) {
                m27710a(baseMedia);
            }
        }

        /* renamed from: a */
        private void m27710a(BaseMedia baseMedia) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(baseMedia);
            BoxingViewFragment.this.mo28049b(arrayList);
        }

        /* renamed from: a */
        private void m27711a(int i) {
            if (!BoxingViewFragment.this.f10666h) {
                AlbumEntity c = BoxingViewFragment.this.f10672n.m27813c();
                String str = c != null ? c.f10507d : "";
                BoxingViewFragment.this.f10666h = true;
                Boxing.m28070a().m28061a(BoxingViewFragment.this.getContext(), BoxingViewActivity.class, (ArrayList) BoxingViewFragment.this.f10671m.m27812a(), i, str).m28058a(BoxingViewFragment.this, BoxingViewFragment.f10662e, BoxingConfig.ViewMode.EDIT);
            }
        }

        /* renamed from: b */
        private void m27709b(BaseMedia baseMedia) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(baseMedia);
            if (BoxingViewFragment.this.m28078e()) {
                BoxingViewFragment.this.mo28050a(baseMedia, BoxingViewFragment.f10663f);
            } else {
                BoxingViewFragment.this.mo28049b(arrayList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BoxingViewFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.d$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC1639b implements View.OnClickListener {
        private View$OnClickListenerC1639b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BoxingManager.m28020a().m28016b().m27969p()) {
                if (BoxingViewFragment.this.f10665d != null) {
                    BoxingViewFragment.this.f10665d.m27708a();
                }
            } else if (!BoxingViewFragment.this.f10667i) {
                BoxingViewFragment.this.f10667i = true;
                BoxingViewFragment dVar = BoxingViewFragment.this;
                dVar.m28085a(dVar.getActivity(), BoxingViewFragment.this, BoxingFileHelper.f10559a);
            }
        }
    }

    /* renamed from: a */
    public void m27744a(AbstractC1643f fVar) {
        this.f10665d = fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BoxingViewFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.d$c */
    /* loaded from: classes.dex */
    public class C1640c implements BoxingMediaAdapter.AbstractC1623d {
        private C1640c() {
        }

        @Override // com.bilibili.boxing_impl.p129a.BoxingMediaAdapter.AbstractC1623d
        /* renamed from: a */
        public void mo27712a(View view, BaseMedia baseMedia) {
            if (baseMedia instanceof ImageMedia) {
                ImageMedia imageMedia = (ImageMedia) baseMedia;
                boolean z = !imageMedia.m27933e();
                MediaItemLayout mediaItemLayout = (MediaItemLayout) view;
                List<BaseMedia> a = BoxingViewFragment.this.f10671m.m27812a();
                if (z) {
                    if (a.size() >= BoxingViewFragment.this.f10678t) {
                        Toast.makeText(BoxingViewFragment.this.getActivity(), BoxingViewFragment.this.getString(C1612R.string.boxing_too_many_picture_fmt, Integer.valueOf(BoxingViewFragment.this.f10678t)), 0).show();
                        return;
                    } else if (!a.contains(imageMedia)) {
                        if (imageMedia.m27931f()) {
                            Toast.makeText(BoxingViewFragment.this.getActivity(), C1612R.string.boxing_gif_too_big, 0).show();
                            return;
                        }
                        a.add(imageMedia);
                    }
                } else if (a.size() >= 1 && a.contains(imageMedia)) {
                    a.remove(imageMedia);
                }
                imageMedia.m27938a(z);
                mediaItemLayout.setChecked(z);
                BoxingViewFragment.this.m27729d(a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BoxingViewFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.d$a */
    /* loaded from: classes.dex */
    public class C1638a implements BoxingAlbumAdapter.AbstractC1618b {
        private C1638a() {
        }

        @Override // com.bilibili.boxing_impl.p129a.BoxingAlbumAdapter.AbstractC1618b
        /* renamed from: a */
        public void mo27713a(View view, int i) {
            BoxingAlbumAdapter aVar = BoxingViewFragment.this.f10672n;
            if (!(aVar == null || aVar.m27814b() == i)) {
                List<AlbumEntity> a = aVar.m27818a();
                aVar.m27817a(i);
                AlbumEntity albumEntity = a.get(i);
                BoxingViewFragment.this.m28086a(0, albumEntity.f10507d);
                BoxingViewFragment.this.f10675q.setText(albumEntity.f10508e == null ? BoxingViewFragment.this.getString(C1612R.string.boxing_default_album_name) : albumEntity.f10508e);
                for (AlbumEntity albumEntity2 : a) {
                    albumEntity2.f10506c = false;
                }
                albumEntity.f10506c = true;
                aVar.notifyDataSetChanged();
            }
            BoxingViewFragment.this.m27715s();
        }
    }
}
