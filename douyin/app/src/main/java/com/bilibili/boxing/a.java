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
import androidx.core.content.c;
import androidx.fragment.app.Fragment;
import com.bilibili.boxing.b;
import com.bilibili.boxing.h.a;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.AlbumEntity;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing.utils.CameraPickerHelper;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AbsBoxingViewFragment.java */
/* loaded from: classes.dex */
public abstract class a extends Fragment implements a.b {
    public static final String[] r0 = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
    public static final String[] s0 = {"android.permission.CAMERA"};
    private static final int t0 = 233;
    private a.AbstractC0127a o0;
    private CameraPickerHelper p0;
    private b.a q0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbsBoxingViewFragment.java */
    /* renamed from: com.bilibili.boxing.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0124a implements CameraPickerHelper.c {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<a> f3344a;

        C0124a(a aVar) {
            this.f3344a = new WeakReference<>(aVar);
        }

        @Override // com.bilibili.boxing.utils.CameraPickerHelper.c
        public void a(@NonNull CameraPickerHelper cameraPickerHelper) {
            a aVar = this.f3344a.get();
            if (aVar != null) {
                aVar.n();
            }
        }

        @Override // com.bilibili.boxing.utils.CameraPickerHelper.c
        public void b(@NonNull CameraPickerHelper cameraPickerHelper) {
            a aVar = this.f3344a.get();
            if (aVar != null) {
                File file = new File(cameraPickerHelper.a());
                if (!file.exists()) {
                    a(cameraPickerHelper);
                    return;
                }
                ImageMedia imageMedia = new ImageMedia(file);
                imageMedia.saveMediaStore(aVar.f());
                aVar.a(imageMedia);
            }
        }
    }

    @Nullable
    private ArrayList<BaseMedia> a(Bundle bundle, Bundle bundle2) {
        if (bundle != null) {
            return bundle.getParcelableArrayList(b.f3345b);
        }
        if (bundle2 != null) {
            return bundle2.getParcelableArrayList(b.f3345b);
        }
        return null;
    }

    private void q() {
        try {
            if (Build.VERSION.SDK_INT < 23 || c.a(getActivity(), r0[0]) == 0 || c.a(getActivity(), r0[1]) == 0) {
                p();
            } else {
                requestPermissions(r0, 233);
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            a(r0, e);
        }
    }

    public void a(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
    }

    public void a(Bundle bundle, @Nullable List<BaseMedia> list) {
    }

    public void a(BaseMedia baseMedia) {
    }

    @Override // com.bilibili.boxing.h.a.b
    public void a(@Nullable List<BaseMedia> list, int i) {
    }

    public void a(String[] strArr, Exception exc) {
    }

    @Override // com.bilibili.boxing.h.a.b
    public void b(@Nullable List<AlbumEntity> list) {
    }

    @Override // com.bilibili.boxing.h.a.b
    public void e() {
    }

    @Override // com.bilibili.boxing.h.a.b
    @NonNull
    public final ContentResolver f() {
        return getActivity().getApplicationContext().getContentResolver();
    }

    public final boolean h() {
        return this.o0.c();
    }

    public final int i() {
        BoxingConfig a2 = com.bilibili.boxing.g.b.b().a();
        if (a2 == null) {
            return 9;
        }
        return a2.d();
    }

    public final boolean j() {
        BoxingConfig a2 = com.bilibili.boxing.g.b.b().a();
        return (a2 == null || !a2.t() || a2.c() == null) ? false : true;
    }

    public final boolean k() {
        return this.o0.a();
    }

    public void l() {
        if (!com.bilibili.boxing.g.b.b().a().u()) {
            this.o0.d();
        }
    }

    public final void m() {
        this.o0.a(0, "");
    }

    public void n() {
    }

    public final void o() {
        this.o0.e();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (this.p0 != null && i == 8193) {
            a(i, i2);
        }
        if (j()) {
            a(i, i2, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        BoxingConfig boxingConfig;
        if (bundle != null) {
            boxingConfig = (BoxingConfig) bundle.getParcelable("com.bilibili.boxing.Boxing.config");
        } else {
            boxingConfig = com.bilibili.boxing.g.b.b().a();
        }
        a(boxingConfig);
        a(bundle, (List<BaseMedia>) a(bundle, getArguments()));
        super.onCreate(bundle);
        a(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        a.AbstractC0127a aVar = this.o0;
        if (aVar != null) {
            aVar.b();
        }
        CameraPickerHelper cameraPickerHelper = this.p0;
        if (cameraPickerHelper != null) {
            cameraPickerHelper.b();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (233 != i) {
            return;
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            a(strArr, new SecurityException("request android.permission.READ_EXTERNAL_STORAGE error."));
        } else {
            a(i, strArr, iArr);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        CameraPickerHelper cameraPickerHelper = this.p0;
        if (cameraPickerHelper != null) {
            cameraPickerHelper.a(bundle);
        }
        bundle.putParcelable("com.bilibili.boxing.Boxing.config", com.bilibili.boxing.g.b.b().a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        q();
    }

    public abstract void p();

    private void a(Bundle bundle) {
        BoxingConfig a2 = com.bilibili.boxing.g.b.b().a();
        if (a2 != null && a2.o()) {
            this.p0 = new CameraPickerHelper(bundle);
            this.p0.a(new C0124a(this));
        }
    }

    public final a a(ArrayList<BaseMedia> arrayList) {
        Bundle bundle = new Bundle();
        if (arrayList != null && !arrayList.isEmpty()) {
            bundle.putParcelableArrayList(b.f3345b, arrayList);
        }
        setArguments(bundle);
        return this;
    }

    @Override // com.bilibili.boxing.h.a.b
    public final void a(@NonNull a.AbstractC0127a aVar) {
        this.o0 = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(b.a aVar) {
        this.q0 = aVar;
    }

    @Override // com.bilibili.boxing.h.a.b
    public void a(@NonNull List<BaseMedia> list) {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("com.bilibili.boxing.Boxing.result", (ArrayList) list);
        b.a aVar = this.q0;
        if (aVar != null) {
            aVar.a(intent, list);
        }
    }

    @Override // com.bilibili.boxing.h.a.b
    public final void a(@NonNull BaseMedia baseMedia, int i) {
        c.c().a(getActivity(), this, com.bilibili.boxing.g.b.b().a().c(), baseMedia.getPath(), i);
    }

    @Override // com.bilibili.boxing.h.a.b
    public final void a(BoxingConfig boxingConfig) {
        if (boxingConfig != null) {
            com.bilibili.boxing.g.b.b().a(boxingConfig);
        }
    }

    public final void a(Bundle bundle, ArrayList<BaseMedia> arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            bundle.putParcelableArrayList(b.f3345b, arrayList);
        }
    }

    public final void a(List<BaseMedia> list, List<BaseMedia> list2) {
        this.o0.a(list, list2);
    }

    public final void a(int i, String str) {
        this.o0.a(i, str);
    }

    public void a(int i, int i2) {
        this.p0.a(i, i2);
    }

    public void a(int i, int i2, @NonNull Intent intent) {
        Uri a2 = c.c().a(i2, intent);
        if (a2 != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(new ImageMedia(String.valueOf(System.currentTimeMillis()), a2.getPath()));
            a((List<BaseMedia>) arrayList);
        }
    }

    public final void a(Activity activity, Fragment fragment, String str) {
        try {
            if (c.a(getActivity(), s0[0]) != 0) {
                requestPermissions(s0, 233);
            } else if (!com.bilibili.boxing.g.b.b().a().u()) {
                this.p0.a(activity, fragment, str);
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            a(s0, e);
        }
    }
}
