package com.bilibili.boxing;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.bilibili.boxing.Boxing;
import com.bilibili.boxing.model.BoxingManager;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.AlbumEntity;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing.p132b.PickerContract;
import com.bilibili.boxing.utils.CameraPickerHelper;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bilibili.boxing.a */
/* loaded from: classes.dex */
public abstract class AbsBoxingViewFragment extends Fragment implements PickerContract.AbstractC1802b {

    /* renamed from: a */
    public static final String[] f11928a = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};

    /* renamed from: b */
    public static final String[] f11929b = {"android.permission.CAMERA"};

    /* renamed from: c */
    private static final int f11930c = 233;

    /* renamed from: d */
    private PickerContract.AbstractC1801a f11931d;

    /* renamed from: e */
    private CameraPickerHelper f11932e;

    /* renamed from: f */
    private Boxing.AbstractC1800a f11933f;

    /* renamed from: a */
    public abstract void mo31630a();

    /* renamed from: a */
    public void mo31628a(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
    }

    /* renamed from: a */
    public void mo31627a(Bundle bundle, @Nullable List<BaseMedia> list) {
    }

    /* renamed from: a */
    public void mo31624a(BaseMedia baseMedia) {
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: a */
    public void mo31618a(@Nullable List<AlbumEntity> list) {
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: a */
    public void mo6687a(@Nullable List<BaseMedia> list, int i) {
    }

    /* renamed from: a */
    public void mo31616a(String[] strArr, Exception exc) {
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: b */
    public void mo31615b() {
    }

    /* renamed from: d */
    public void mo31610d() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        BoxingConfig boxingConfig;
        if (bundle != null) {
            boxingConfig = (BoxingConfig) bundle.getParcelable("com.bilibili.boxing.Boxing.config");
        } else {
            boxingConfig = BoxingManager.m31870a().m31866b();
        }
        mo31901a(boxingConfig);
        mo31627a(bundle, (List<BaseMedia>) m31933a(bundle, getArguments()));
        super.onCreate(bundle);
        m31934a(bundle);
    }

    @Nullable
    /* renamed from: a */
    private ArrayList<BaseMedia> m31933a(Bundle bundle, Bundle bundle2) {
        if (bundle != null) {
            return bundle.getParcelableArrayList(Boxing.f11935a);
        }
        if (bundle2 != null) {
            return bundle2.getParcelableArrayList(Boxing.f11935a);
        }
        return null;
    }

    /* renamed from: a */
    private void m31934a(Bundle bundle) {
        BoxingConfig b = BoxingManager.m31870a().m31866b();
        if (b != null && b.m31846a()) {
            this.f11932e = new CameraPickerHelper(bundle);
            this.f11932e.m31752a(new C1799a(this));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        m31921l();
    }

    /* renamed from: l */
    private void m31921l() {
        try {
            if (Build.VERSION.SDK_INT < 23 || ContextCompat.m39726b(getActivity(), f11928a[0]) == 0 || ContextCompat.m39726b(getActivity(), f11928a[1]) == 0) {
                mo31630a();
            } else {
                requestPermissions(f11928a, 233);
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            mo31616a(f11928a, e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (233 != i) {
            return;
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            mo31616a(strArr, new SecurityException("request android.permission.READ_EXTERNAL_STORAGE error."));
        } else {
            mo31628a(i, strArr, iArr);
        }
    }

    /* renamed from: a */
    public final AbsBoxingViewFragment m31930a(ArrayList<BaseMedia> arrayList) {
        Bundle bundle = new Bundle();
        if (arrayList != null && !arrayList.isEmpty()) {
            bundle.putParcelableArrayList(Boxing.f11935a, arrayList);
        }
        setArguments(bundle);
        return this;
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: a */
    public final void mo31902a(@NonNull PickerContract.AbstractC1801a aVar) {
        this.f11931d = aVar;
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    @NonNull
    /* renamed from: c */
    public final ContentResolver mo31898c() {
        return getActivity().getApplicationContext().getContentResolver();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m31931a(Boxing.AbstractC1800a aVar) {
        this.f11933f = aVar;
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: b */
    public void mo31899b(@NonNull List<BaseMedia> list) {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("com.bilibili.boxing.Boxing.result", (ArrayList) list);
        Boxing.AbstractC1800a aVar = this.f11933f;
        if (aVar != null) {
            aVar.mo31672a(intent, list);
        }
    }

    /* renamed from: e */
    public final boolean m31928e() {
        BoxingConfig b = BoxingManager.m31870a().m31866b();
        return (b == null || !b.m31813t() || b.m31828h() == null) ? false : true;
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: a */
    public final void mo31900a(@NonNull BaseMedia baseMedia, int i) {
        BoxingCrop.m31885a().m31883a(getActivity(), this, BoxingManager.m31870a().m31866b().m31828h(), baseMedia.getPath(), i);
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1802b
    /* renamed from: a */
    public final void mo31901a(BoxingConfig boxingConfig) {
        if (boxingConfig != null) {
            BoxingManager.m31870a().m31867a(boxingConfig);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (this.f11932e != null && i == 8193) {
            mo31629a(i, i2);
        }
        if (m31928e()) {
            m31937a(i, i2, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        CameraPickerHelper cameraPickerHelper = this.f11932e;
        if (cameraPickerHelper != null) {
            cameraPickerHelper.m31753a(bundle);
        }
        bundle.putParcelable("com.bilibili.boxing.Boxing.config", BoxingManager.m31870a().m31866b());
    }

    /* renamed from: a */
    public final void m31932a(Bundle bundle, ArrayList<BaseMedia> arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            bundle.putParcelableArrayList(Boxing.f11935a, arrayList);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        PickerContract.AbstractC1801a aVar = this.f11931d;
        if (aVar != null) {
            aVar.mo31891b();
        }
        CameraPickerHelper cameraPickerHelper = this.f11932e;
        if (cameraPickerHelper != null) {
            cameraPickerHelper.m31749b();
        }
    }

    /* renamed from: a */
    public final void m31929a(List<BaseMedia> list, List<BaseMedia> list2) {
        this.f11931d.mo31892a(list, list2);
    }

    /* renamed from: f */
    public final void m31927f() {
        this.f11931d.mo31896a(0, "");
    }

    /* renamed from: a */
    public final void m31936a(int i, String str) {
        this.f11931d.mo31896a(i, str);
    }

    /* renamed from: g */
    public void m31926g() {
        if (!BoxingManager.m31870a().m31866b().m31815r()) {
            this.f11931d.mo31897a();
        }
    }

    /* renamed from: h */
    public final boolean m31925h() {
        return this.f11931d.mo31890c();
    }

    /* renamed from: i */
    public final boolean m31924i() {
        return this.f11931d.mo31889d();
    }

    /* renamed from: j */
    public final void m31923j() {
        this.f11931d.mo31888e();
    }

    /* renamed from: k */
    public final int m31922k() {
        BoxingConfig b = BoxingManager.m31870a().m31866b();
        if (b == null) {
            return 9;
        }
        return b.m31826i();
    }

    /* renamed from: a */
    public void mo31629a(int i, int i2) {
        this.f11932e.m31758a(i, i2);
    }

    /* renamed from: a */
    public void m31937a(int i, int i2, @NonNull Intent intent) {
        Uri a = BoxingCrop.m31885a().m31884a(i2, intent);
        if (a != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(new ImageMedia(String.valueOf(System.currentTimeMillis()), a.getPath()));
            mo31899b(arrayList);
        }
    }

    /* renamed from: a */
    public final void m31935a(Activity activity, Fragment fragment, String str) {
        try {
            if (ContextCompat.m39726b(getActivity(), f11929b[0]) != 0) {
                requestPermissions(f11929b, 233);
            } else if (!BoxingManager.m31870a().m31866b().m31815r()) {
                this.f11932e.m31756a(activity, fragment, str);
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            mo31616a(f11929b, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbsBoxingViewFragment.java */
    /* renamed from: com.bilibili.boxing.a$a */
    /* loaded from: classes.dex */
    public static final class C1799a implements CameraPickerHelper.AbstractC1822a {

        /* renamed from: a */
        private WeakReference<AbsBoxingViewFragment> f11934a;

        C1799a(AbsBoxingViewFragment aVar) {
            this.f11934a = new WeakReference<>(aVar);
        }

        @Override // com.bilibili.boxing.utils.CameraPickerHelper.AbstractC1822a
        /* renamed from: a */
        public void mo31737a(@NonNull CameraPickerHelper cameraPickerHelper) {
            AbsBoxingViewFragment aVar = this.f11934a.get();
            if (aVar != null) {
                File file = new File(cameraPickerHelper.m31760a());
                if (!file.exists()) {
                    mo31736b(cameraPickerHelper);
                    return;
                }
                ImageMedia imageMedia = new ImageMedia(file);
                imageMedia.saveMediaStore(aVar.mo31898c());
                aVar.mo31624a(imageMedia);
            }
        }

        @Override // com.bilibili.boxing.utils.CameraPickerHelper.AbstractC1822a
        /* renamed from: b */
        public void mo31736b(@NonNull CameraPickerHelper cameraPickerHelper) {
            AbsBoxingViewFragment aVar = this.f11934a.get();
            if (aVar != null) {
                aVar.mo31610d();
            }
        }
    }
}
