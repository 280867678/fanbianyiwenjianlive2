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
import com.bilibili.boxing.p125b.PickerContract;
import com.bilibili.boxing.utils.CameraPickerHelper;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bilibili.boxing.a */
/* loaded from: classes.dex */
public abstract class AbsBoxingViewFragment extends Fragment implements PickerContract.AbstractC1590b {

    /* renamed from: a */
    public static final String[] f10398a = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};

    /* renamed from: b */
    public static final String[] f10399b = {"android.permission.CAMERA"};

    /* renamed from: c */
    private static final int f10400c = 233;

    /* renamed from: d */
    private PickerContract.AbstractC1589a f10401d;

    /* renamed from: e */
    private CameraPickerHelper f10402e;

    /* renamed from: f */
    private Boxing.AbstractC1588a f10403f;

    /* renamed from: a */
    public abstract void mo27751a();

    /* renamed from: a */
    public void mo27749a(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
    }

    /* renamed from: a */
    public void mo27748a(Bundle bundle, @Nullable List<BaseMedia> list) {
    }

    /* renamed from: a */
    public void mo27745a(BaseMedia baseMedia) {
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: a */
    public void mo27739a(@Nullable List<AlbumEntity> list) {
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: a */
    public void mo6512a(@Nullable List<BaseMedia> list, int i) {
    }

    /* renamed from: a */
    public void mo27737a(String[] strArr, Exception exc) {
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: b */
    public void mo27736b() {
    }

    /* renamed from: d */
    public void mo27731d() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        BoxingConfig boxingConfig;
        if (bundle != null) {
            boxingConfig = (BoxingConfig) bundle.getParcelable("com.bilibili.boxing.Boxing.config");
        } else {
            boxingConfig = BoxingManager.m28020a().m28016b();
        }
        mo28051a(boxingConfig);
        mo27748a(bundle, (List<BaseMedia>) m28083a(bundle, getArguments()));
        super.onCreate(bundle);
        m28084a(bundle);
    }

    @Nullable
    /* renamed from: a */
    private ArrayList<BaseMedia> m28083a(Bundle bundle, Bundle bundle2) {
        if (bundle != null) {
            return bundle.getParcelableArrayList(Boxing.f10405a);
        }
        if (bundle2 != null) {
            return bundle2.getParcelableArrayList(Boxing.f10405a);
        }
        return null;
    }

    /* renamed from: a */
    private void m28084a(Bundle bundle) {
        BoxingConfig b = BoxingManager.m28020a().m28016b();
        if (b != null && b.m27996a()) {
            this.f10402e = new CameraPickerHelper(bundle);
            this.f10402e.m27873a(new C1587a(this));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        m28071l();
    }

    /* renamed from: l */
    private void m28071l() {
        try {
            if (Build.VERSION.SDK_INT < 23 || ContextCompat.m35930b(getActivity(), f10398a[0]) == 0 || ContextCompat.m35930b(getActivity(), f10398a[1]) == 0) {
                mo27751a();
            } else {
                requestPermissions(f10398a, f10400c);
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            mo27737a(f10398a, e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (f10400c != i) {
            return;
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            mo27737a(strArr, new SecurityException("request android.permission.READ_EXTERNAL_STORAGE error."));
        } else {
            mo27749a(i, strArr, iArr);
        }
    }

    /* renamed from: a */
    public final AbsBoxingViewFragment m28080a(ArrayList<BaseMedia> arrayList) {
        Bundle bundle = new Bundle();
        if (arrayList != null && !arrayList.isEmpty()) {
            bundle.putParcelableArrayList(Boxing.f10405a, arrayList);
        }
        setArguments(bundle);
        return this;
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: a */
    public final void mo28052a(@NonNull PickerContract.AbstractC1589a aVar) {
        this.f10401d = aVar;
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    @NonNull
    /* renamed from: c */
    public final ContentResolver mo28048c() {
        return getActivity().getApplicationContext().getContentResolver();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m28081a(Boxing.AbstractC1588a aVar) {
        this.f10403f = aVar;
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: b */
    public void mo28049b(@NonNull List<BaseMedia> list) {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("com.bilibili.boxing.Boxing.result", (ArrayList) list);
        Boxing.AbstractC1588a aVar = this.f10403f;
        if (aVar != null) {
            aVar.mo27793a(intent, list);
        }
    }

    /* renamed from: e */
    public final boolean m28078e() {
        BoxingConfig b = BoxingManager.m28020a().m28016b();
        return (b == null || !b.m27967r() || b.m27983f() == null) ? false : true;
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: a */
    public final void mo28050a(@NonNull BaseMedia baseMedia, int i) {
        BoxingCrop.m28035a().m28033a(getActivity(), this, BoxingManager.m28020a().m28016b().m27983f(), baseMedia.m27944d(), i);
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1590b
    /* renamed from: a */
    public final void mo28051a(BoxingConfig boxingConfig) {
        if (boxingConfig != null) {
            BoxingManager.m28020a().m28017a(boxingConfig);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (this.f10402e != null && i == 8193) {
            mo27750a(i, i2);
        }
        if (m28078e()) {
            m28087a(i, i2, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        CameraPickerHelper cameraPickerHelper = this.f10402e;
        if (cameraPickerHelper != null) {
            cameraPickerHelper.m27874a(bundle);
        }
        bundle.putParcelable("com.bilibili.boxing.Boxing.config", BoxingManager.m28020a().m28016b());
    }

    /* renamed from: a */
    public final void m28082a(Bundle bundle, ArrayList<BaseMedia> arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            bundle.putParcelableArrayList(Boxing.f10405a, arrayList);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        PickerContract.AbstractC1589a aVar = this.f10401d;
        if (aVar != null) {
            aVar.mo28041b();
        }
        CameraPickerHelper cameraPickerHelper = this.f10402e;
        if (cameraPickerHelper != null) {
            cameraPickerHelper.m27870b();
        }
    }

    /* renamed from: a */
    public final void m28079a(List<BaseMedia> list, List<BaseMedia> list2) {
        this.f10401d.mo28042a(list, list2);
    }

    /* renamed from: f */
    public final void m28077f() {
        this.f10401d.mo28046a(0, "");
    }

    /* renamed from: a */
    public final void m28086a(int i, String str) {
        this.f10401d.mo28046a(i, str);
    }

    /* renamed from: g */
    public void m28076g() {
        if (!BoxingManager.m28020a().m28016b().m27969p()) {
            this.f10401d.mo28047a();
        }
    }

    /* renamed from: h */
    public final boolean m28075h() {
        return this.f10401d.mo28040c();
    }

    /* renamed from: i */
    public final boolean m28074i() {
        return this.f10401d.mo28039d();
    }

    /* renamed from: j */
    public final void m28073j() {
        this.f10401d.mo28038e();
    }

    /* renamed from: k */
    public final int m28072k() {
        BoxingConfig b = BoxingManager.m28020a().m28016b();
        if (b == null) {
            return 9;
        }
        return b.m27981g();
    }

    /* renamed from: a */
    public void mo27750a(int i, int i2) {
        this.f10402e.m27879a(i, i2);
    }

    /* renamed from: a */
    public void m28087a(int i, int i2, @NonNull Intent intent) {
        Uri a = BoxingCrop.m28035a().m28034a(i2, intent);
        if (a != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(new ImageMedia(String.valueOf(System.currentTimeMillis()), a.getPath()));
            mo28049b(arrayList);
        }
    }

    /* renamed from: a */
    public final void m28085a(Activity activity, Fragment fragment, String str) {
        try {
            if (ContextCompat.m35930b(getActivity(), f10399b[0]) != 0) {
                requestPermissions(f10399b, f10400c);
            } else if (!BoxingManager.m28020a().m28016b().m27969p()) {
                this.f10402e.m27877a(activity, fragment, str);
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            mo27737a(f10399b, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbsBoxingViewFragment.java */
    /* renamed from: com.bilibili.boxing.a$a */
    /* loaded from: classes.dex */
    public static final class C1587a implements CameraPickerHelper.AbstractC1610a {

        /* renamed from: a */
        private WeakReference<AbsBoxingViewFragment> f10404a;

        C1587a(AbsBoxingViewFragment aVar) {
            this.f10404a = new WeakReference<>(aVar);
        }

        @Override // com.bilibili.boxing.utils.CameraPickerHelper.AbstractC1610a
        /* renamed from: a */
        public void mo27858a(@NonNull CameraPickerHelper cameraPickerHelper) {
            AbsBoxingViewFragment aVar = this.f10404a.get();
            if (aVar != null) {
                File file = new File(cameraPickerHelper.m27881a());
                if (!file.exists()) {
                    mo27857b(cameraPickerHelper);
                    return;
                }
                ImageMedia imageMedia = new ImageMedia(file);
                imageMedia.m27942a(aVar.mo28048c());
                aVar.mo27745a(imageMedia);
            }
        }

        @Override // com.bilibili.boxing.utils.CameraPickerHelper.AbstractC1610a
        /* renamed from: b */
        public void mo27857b(@NonNull CameraPickerHelper cameraPickerHelper) {
            AbsBoxingViewFragment aVar = this.f10404a.get();
            if (aVar != null) {
                aVar.mo27731d();
            }
        }
    }
}
