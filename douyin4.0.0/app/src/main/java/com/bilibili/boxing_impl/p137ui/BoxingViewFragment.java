package com.bilibili.boxing_impl.p137ui;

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
import com.bilibili.boxing_impl.C1824R;
import com.bilibili.boxing_impl.WindowManagerHelper;
import com.bilibili.boxing_impl.p136a.BoxingAlbumAdapter;
import com.bilibili.boxing_impl.p136a.BoxingMediaAdapter;
import com.bilibili.boxing_impl.view.HackyGridLayoutManager;
import com.bilibili.boxing_impl.view.MediaItemLayout;
import com.bilibili.boxing_impl.view.SpacesItemDecoration;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bilibili.boxing_impl.ui.d */
/* loaded from: classes.dex */
public class BoxingViewFragment extends AbsBoxingViewFragment implements View.OnClickListener {

    /* renamed from: c */
    public static final String f12179c = "com.bilibili.boxing_impl.ui.BoxingViewFragment";

    /* renamed from: e */
    private static final int f12180e = 9086;

    /* renamed from: f */
    private static final int f12181f = 9087;

    /* renamed from: g */
    private static final int f12182g = 3;

    /* renamed from: d */
    AbstractC1855f f12183d;

    /* renamed from: h */
    private boolean f12184h;

    /* renamed from: i */
    private boolean f12185i;

    /* renamed from: j */
    private Button f12186j;

    /* renamed from: k */
    private Button f12187k;

    /* renamed from: l */
    private RecyclerView f12188l;

    /* renamed from: m */
    private BoxingMediaAdapter f12189m;

    /* renamed from: n */
    private BoxingAlbumAdapter f12190n;

    /* renamed from: o */
    private ProgressDialog f12191o;

    /* renamed from: p */
    private TextView f12192p;

    /* renamed from: q */
    private TextView f12193q;

    /* renamed from: r */
    private PopupWindow f12194r;

    /* renamed from: s */
    private ProgressBar f12195s;

    /* renamed from: t */
    private int f12196t;

    /* compiled from: BoxingViewFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.d$f */
    /* loaded from: classes.dex */
    public interface AbstractC1855f {
        /* renamed from: a */
        void m31587a();
    }

    /* renamed from: l */
    public static BoxingViewFragment m31601l() {
        return new BoxingViewFragment();
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo31627a(Bundle bundle, @Nullable List<BaseMedia> list) {
        this.f12190n = new BoxingAlbumAdapter(getContext());
        this.f12189m = new BoxingMediaAdapter(getContext());
        this.f12189m.m31687a(list);
        this.f12196t = m31922k();
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo31630a() {
        m31927f();
        m31926g();
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo31616a(String[] strArr, Exception exc) {
        if (strArr.length <= 0) {
            return;
        }
        if (strArr[0].equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
            Toast.makeText(getContext(), C1824R.string.boxing_storage_permission_deny, 0).show();
            m31598o();
        } else if (strArr[0].equals("android.permission.CAMERA")) {
            Toast.makeText(getContext(), C1824R.string.boxing_camera_permission_deny, 0).show();
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo31628a(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (strArr[0].equals(f11928a[0])) {
            mo31630a();
        } else if (strArr[0].equals(f11929b[0])) {
            m31935a(getActivity(), this, (String) null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(C1824R.C1827layout.fragmant_boxing_view, viewGroup, false);
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        m31626a(view);
        super.onViewCreated(view, bundle);
    }

    /* renamed from: a */
    private void m31626a(View view) {
        this.f12192p = (TextView) view.findViewById(C1824R.C1826id.empty_txt);
        this.f12188l = (RecyclerView) view.findViewById(C1824R.C1826id.media_recycleview);
        this.f12188l.setHasFixedSize(true);
        this.f12195s = (ProgressBar) view.findViewById(C1824R.C1826id.loading);
        m31599n();
        if (BoxingConfig.Mode.VIDEO == BoxingManager.m31870a().m31866b().m31832f()) {
            this.f12192p.setText("没有找到合适的视频呢\n（短视频15秒到五分钟，长视频大于五分钟）");
        }
        boolean s = BoxingManager.m31870a().m31866b().m31814s();
        view.findViewById(C1824R.C1826id.multi_picker_layout).setVisibility(s ? 0 : 8);
        if (s) {
            this.f12186j = (Button) view.findViewById(C1824R.C1826id.choose_preview_btn);
            this.f12187k = (Button) view.findViewById(C1824R.C1826id.choose_ok_btn);
            this.f12186j.setOnClickListener(this);
            this.f12187k.setOnClickListener(this);
            m31608d(this.f12189m.m31691a());
        }
    }

    /* renamed from: n */
    private void m31599n() {
        HackyGridLayoutManager hackyGridLayoutManager = new HackyGridLayoutManager(getActivity(), 3);
        hackyGridLayoutManager.setSmoothScrollbarEnabled(true);
        this.f12188l.setLayoutManager(hackyGridLayoutManager);
        this.f12188l.addItemDecoration(new SpacesItemDecoration(getResources().getDimensionPixelOffset(C1824R.dimen.boxing_media_margin), 3));
        this.f12189m.m31690a(new View$OnClickListenerC1851b());
        this.f12189m.m31689a(new C1852c());
        this.f12189m.m31685b(new View$OnClickListenerC1853d());
        this.f12188l.setAdapter(this.f12189m);
        this.f12188l.addOnScrollListener(new C1854e());
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: a */
    public void mo6687a(@Nullable List<BaseMedia> list, int i) {
        if (list == null || (m31611c(list) && m31611c(this.f12189m.m31682c()))) {
            m31598o();
            return;
        }
        m31597p();
        this.f12189m.m31683b(list);
        m31929a(list, this.f12189m.m31691a());
    }

    /* renamed from: c */
    private boolean m31611c(List<BaseMedia> list) {
        return list.isEmpty() && !BoxingManager.m31870a().m31866b().m31846a();
    }

    /* renamed from: o */
    private void m31598o() {
        this.f12195s.setVisibility(8);
        this.f12192p.setVisibility(0);
        this.f12188l.setVisibility(8);
    }

    /* renamed from: p */
    private void m31597p() {
        this.f12195s.setVisibility(8);
        this.f12192p.setVisibility(8);
        this.f12188l.setVisibility(0);
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: a */
    public void mo31618a(@Nullable List<AlbumEntity> list) {
        TextView textView;
        if ((list == null || list.isEmpty()) && (textView = this.f12193q) != null) {
            textView.setCompoundDrawables(null, null, null, null);
            this.f12193q.setOnClickListener(null);
            return;
        }
        this.f12190n.m31694a(list);
    }

    /* renamed from: m */
    public BoxingMediaAdapter m31600m() {
        return this.f12189m;
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: b */
    public void mo31615b() {
        this.f12189m.m31686b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m31608d(List<BaseMedia> list) {
        m31604f(list);
        m31606e(list);
    }

    /* renamed from: e */
    private void m31606e(List<BaseMedia> list) {
        if (this.f12186j != null && list != null) {
            this.f12186j.setEnabled(list.size() > 0 && list.size() <= this.f12196t);
        }
    }

    /* renamed from: f */
    private void m31604f(List<BaseMedia> list) {
        String str;
        if (this.f12187k != null && list != null) {
            boolean z = list.size() > 0 && list.size() <= this.f12196t;
            this.f12187k.setEnabled(z);
            Button button = this.f12187k;
            if (z) {
                str = getString(C1824R.string.boxing_image_select_ok_fmt, String.valueOf(list.size()), String.valueOf(this.f12196t));
            } else {
                str = getString(C1824R.string.boxing_ok);
            }
            button.setText(str);
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo31624a(BaseMedia baseMedia) {
        m31595r();
        this.f12185i = false;
        if (baseMedia != null) {
            if (m31928e()) {
                mo31900a(baseMedia, f12181f);
                return;
            }
            BoxingMediaAdapter bVar = this.f12189m;
            if (bVar != null && bVar.m31691a() != null) {
                List<BaseMedia> a = this.f12189m.m31691a();
                a.add(baseMedia);
                mo31899b(a);
            }
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: d */
    public void mo31610d() {
        this.f12185i = false;
        m31595r();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C1824R.C1826id.choose_ok_btn) {
            mo31899b(this.f12189m.m31691a());
        } else if (id == C1824R.C1826id.choose_preview_btn && !this.f12184h) {
            this.f12184h = true;
            Boxing.m31920a().m31913a(getActivity(), BoxingViewActivity.class, (ArrayList) this.f12189m.m31691a()).m31908a(this, f12180e, BoxingConfig.ViewMode.PRE_EDIT);
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (intent != null && i2 == -1 && i == f12180e) {
            this.f12184h = false;
            boolean booleanExtra = intent.getBooleanExtra("com.bilibili.boxing_impl.ui.BoxingViewActivity.type_back", false);
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(Boxing.f11935a);
            m31617a(parcelableArrayListExtra, this.f12189m.m31682c(), booleanExtra);
            if (booleanExtra) {
                this.f12189m.m31687a(parcelableArrayListExtra);
            }
            m31608d(parcelableArrayListExtra);
        }
    }

    /* renamed from: a */
    private void m31617a(List<BaseMedia> list, List<BaseMedia> list2, boolean z) {
        if (z) {
            m31929a(list2, list);
        } else {
            mo31899b(list);
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment
    /* renamed from: a */
    public void mo31629a(int i, int i2) {
        m31596q();
        super.mo31629a(i, i2);
    }

    /* renamed from: q */
    private void m31596q() {
        if (this.f12191o == null) {
            this.f12191o = new ProgressDialog(getActivity());
            this.f12191o.setIndeterminate(true);
            this.f12191o.setMessage(getString(C1824R.string.boxing_handling));
        }
        if (!this.f12191o.isShowing()) {
            this.f12191o.show();
        }
    }

    /* renamed from: r */
    private void m31595r() {
        ProgressDialog progressDialog = this.f12191o;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f12191o.hide();
            this.f12191o.dismiss();
        }
    }

    @Override // com.bilibili.boxing.AbsBoxingViewFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        m31932a(bundle, (ArrayList) m31600m().m31691a());
    }

    /* renamed from: a */
    public void m31625a(TextView textView) {
        this.f12193q = textView;
        this.f12193q.setOnClickListener(new View.OnClickListener() { // from class: com.bilibili.boxing_impl.ui.d.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BoxingViewFragment.this.f12194r == null) {
                    int a = WindowManagerHelper.m31681a(view.getContext()) - (WindowManagerHelper.m31678d(view.getContext()) + WindowManagerHelper.m31679c(view.getContext()));
                    View a2 = m31593a();
                    BoxingViewFragment.this.f12194r = new PopupWindow(a2, -1, a, true);
                    BoxingViewFragment.this.f12194r.setAnimationStyle(C1824R.style.Boxing_PopupAnimation);
                    BoxingViewFragment.this.f12194r.setOutsideTouchable(true);
                    BoxingViewFragment.this.f12194r.setBackgroundDrawable(new ColorDrawable(ContextCompat.m39724c(view.getContext(), C1824R.color.boxing_colorPrimaryAlpha)));
                    BoxingViewFragment.this.f12194r.setContentView(a2);
                }
                BoxingViewFragment.this.f12194r.showAsDropDown(view, 0, 0);
            }

            @NonNull
            /* renamed from: a */
            private View m31593a() {
                View inflate = LayoutInflater.from(BoxingViewFragment.this.getActivity()).inflate(C1824R.C1827layout.layout_boxing_album, (ViewGroup) null);
                RecyclerView recyclerView = (RecyclerView) inflate.findViewById(C1824R.C1826id.album_recycleview);
                recyclerView.setLayoutManager(new LinearLayoutManager(inflate.getContext(), 1, false));
                recyclerView.addItemDecoration(new SpacesItemDecoration(2, 1));
                inflate.findViewById(C1824R.C1826id.album_shadow).setOnClickListener(new View.OnClickListener() { // from class: com.bilibili.boxing_impl.ui.d.1.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        BoxingViewFragment.this.m31594s();
                    }
                });
                BoxingViewFragment.this.f12190n.m31695a(new C1850a());
                recyclerView.setAdapter(BoxingViewFragment.this.f12190n);
                return inflate;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m31594s() {
        PopupWindow popupWindow = this.f12194r;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.f12194r.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BoxingViewFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.d$e */
    /* loaded from: classes.dex */
    public class C1854e extends RecyclerView.AbstractC0946j {
        private C1854e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0946j
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            int childCount = recyclerView.getChildCount();
            if (childCount > 0) {
                if (recyclerView.getChildAdapterPosition(recyclerView.getChildAt(childCount - 1)) == recyclerView.getAdapter().getItemCount() - 1 && BoxingViewFragment.this.m31925h() && BoxingViewFragment.this.m31924i()) {
                    BoxingViewFragment.this.m31923j();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BoxingViewFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.d$d */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC1853d implements View.OnClickListener {
        private View$OnClickListenerC1853d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseMedia baseMedia = (BaseMedia) view.getTag();
            int intValue = ((Integer) view.getTag(C1824R.C1826id.media_item_check)).intValue();
            BoxingConfig.Mode f = BoxingManager.m31870a().m31866b().m31832f();
            if (f == BoxingConfig.Mode.SINGLE_IMG) {
                m31588b(baseMedia);
            } else if (f == BoxingConfig.Mode.MULTI_IMG) {
                m31590a(intValue);
            } else if (f == BoxingConfig.Mode.VIDEO) {
                m31589a(baseMedia);
            }
        }

        /* renamed from: a */
        private void m31589a(BaseMedia baseMedia) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(baseMedia);
            BoxingViewFragment.this.mo31899b(arrayList);
        }

        /* renamed from: a */
        private void m31590a(int i) {
            if (!BoxingViewFragment.this.f12184h) {
                AlbumEntity c = BoxingViewFragment.this.f12190n.m31692c();
                String str = c != null ? c.f12039d : "";
                BoxingViewFragment.this.f12184h = true;
                Boxing.m31920a().m31911a(BoxingViewFragment.this.getContext(), BoxingViewActivity.class, (ArrayList) BoxingViewFragment.this.f12189m.m31691a(), i, str).m31908a(BoxingViewFragment.this, BoxingViewFragment.f12180e, BoxingConfig.ViewMode.EDIT);
            }
        }

        /* renamed from: b */
        private void m31588b(BaseMedia baseMedia) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(baseMedia);
            if (BoxingViewFragment.this.m31928e()) {
                BoxingViewFragment.this.mo31900a(baseMedia, BoxingViewFragment.f12181f);
            } else {
                BoxingViewFragment.this.mo31899b(arrayList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BoxingViewFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.d$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC1851b implements View.OnClickListener {
        private View$OnClickListenerC1851b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BoxingManager.m31870a().m31866b().m31815r()) {
                if (BoxingViewFragment.this.f12183d != null) {
                    BoxingViewFragment.this.f12183d.m31587a();
                }
            } else if (!BoxingViewFragment.this.f12185i) {
                BoxingViewFragment.this.f12185i = true;
                BoxingViewFragment dVar = BoxingViewFragment.this;
                dVar.m31935a(dVar.getActivity(), BoxingViewFragment.this, BoxingFileHelper.f12077a);
            }
        }
    }

    /* renamed from: a */
    public void m31623a(AbstractC1855f fVar) {
        this.f12183d = fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BoxingViewFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.d$c */
    /* loaded from: classes.dex */
    public class C1852c implements BoxingMediaAdapter.AbstractC1835d {
        private C1852c() {
        }

        @Override // com.bilibili.boxing_impl.p136a.BoxingMediaAdapter.AbstractC1835d
        /* renamed from: a */
        public void mo31591a(View view, BaseMedia baseMedia) {
            if (baseMedia instanceof ImageMedia) {
                ImageMedia imageMedia = (ImageMedia) baseMedia;
                boolean z = !imageMedia.isSelected();
                MediaItemLayout mediaItemLayout = (MediaItemLayout) view;
                List<BaseMedia> a = BoxingViewFragment.this.f12189m.m31691a();
                if (z) {
                    if (a.size() >= BoxingViewFragment.this.f12196t) {
                        Toast.makeText(BoxingViewFragment.this.getActivity(), BoxingViewFragment.this.getString(C1824R.string.boxing_too_many_picture_fmt, Integer.valueOf(BoxingViewFragment.this.f12196t)), 0).show();
                        return;
                    } else if (!a.contains(imageMedia)) {
                        if (imageMedia.isGifOverSize()) {
                            Toast.makeText(BoxingViewFragment.this.getActivity(), C1824R.string.boxing_gif_too_big, 0).show();
                            return;
                        }
                        a.add(imageMedia);
                    }
                } else if (a.size() >= 1 && a.contains(imageMedia)) {
                    a.remove(imageMedia);
                }
                imageMedia.setSelected(z);
                mediaItemLayout.setChecked(z);
                BoxingViewFragment.this.m31608d(a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BoxingViewFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.d$a */
    /* loaded from: classes.dex */
    public class C1850a implements BoxingAlbumAdapter.AbstractC1830b {
        private C1850a() {
        }

        @Override // com.bilibili.boxing_impl.p136a.BoxingAlbumAdapter.AbstractC1830b
        /* renamed from: a */
        public void mo31592a(View view, int i) {
            BoxingAlbumAdapter aVar = BoxingViewFragment.this.f12190n;
            if (!(aVar == null || aVar.m31693b() == i)) {
                List<AlbumEntity> a = aVar.m31697a();
                aVar.m31696a(i);
                AlbumEntity albumEntity = a.get(i);
                BoxingViewFragment.this.m31936a(0, albumEntity.f12039d);
                BoxingViewFragment.this.f12193q.setText(albumEntity.f12040e == null ? BoxingViewFragment.this.getString(C1824R.string.boxing_default_album_name) : albumEntity.f12040e);
                for (AlbumEntity albumEntity2 : a) {
                    albumEntity2.f12038c = false;
                }
                albumEntity.f12038c = true;
                aVar.notifyDataSetChanged();
            }
            BoxingViewFragment.this.m31594s();
        }
    }
}
