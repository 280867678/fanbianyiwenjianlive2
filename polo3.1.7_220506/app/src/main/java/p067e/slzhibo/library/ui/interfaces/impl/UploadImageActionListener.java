package p067e.slzhibo.library.ui.interfaces.impl;

import android.support.p001v4.app.FragmentActivity;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.view.widget.ActionSheetView;
import com.slzhibo.library.ui.view.widget.matisse.MimeType;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.List;
import p067e.blankj.utilcode.util.ToastUtils;
import p067e.slzhibo.library.ui.view.widget.matisse.Matisse;
import p067e.slzhibo.library.ui.view.widget.matisse.SelectionCreator;
import p067e.slzhibo.library.ui.view.widget.matisse.engine.impl.GlideEngine;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.utils.MediaStoreCompat;
import p067e.slzhibo.library.utils.permission.PermissionX;
import p067e.slzhibo.library.utils.permission.callback.RequestCallback;

/* renamed from: e.t.a.h.d.q.m */
/* loaded from: classes2.dex */
public class UploadImageActionListener implements ActionSheetView.ActionSheetOperateListener {

    /* renamed from: a */
    public FragmentActivity f18105a;

    /* renamed from: b */
    public MediaStoreCompat f18106b;

    /* compiled from: UploadImageActionListener.java */
    /* renamed from: e.t.a.h.d.q.m$a */
    /* loaded from: classes2.dex */
    public class C5188a implements RequestCallback {
        public C5188a() {
        }

        @Override // p067e.p304t.p305a.p432i.p440l0.p441c.RequestCallback
        /* renamed from: a */
        public void mo1208a(boolean z, List<String> list, List<String> list2) {
            if (!z) {
                ToastUtils.m10212a(R$string.fq_no_permission);
            } else if (UploadImageActionListener.this.f18106b != null) {
                UploadImageActionListener.this.f18106b.m1993a(UploadImageActionListener.this.f18105a, ConstantUtils.REQUEST_CAMERA);
            }
        }
    }

    /* compiled from: UploadImageActionListener.java */
    /* renamed from: e.t.a.h.d.q.m$b */
    /* loaded from: classes2.dex */
    public class C5189b implements RequestCallback {
        public C5189b() {
        }

        @Override // p067e.p304t.p305a.p432i.p440l0.p441c.RequestCallback
        /* renamed from: a */
        public void mo1208a(boolean z, List<String> list, List<String> list2) {
            if (z) {
                SelectionCreator a = Matisse.m2047a(UploadImageActionListener.this.f18105a).m2045a(MimeType.m13806of(MimeType.JPEG, MimeType.PNG));
                a.m2037b(true);
                a.m2038a(false);
                a.m2041a(0.85f);
                a.m2039a(new GlideEngine());
                a.m2040a(909);
                return;
            }
            ToastUtils.m10212a(R$string.fq_no_permission_write);
        }
    }

    public UploadImageActionListener(FragmentActivity fragmentActivity, MediaStoreCompat bVar) {
        this.f18105a = fragmentActivity;
        this.f18106b = bVar;
    }

    @Override // com.slzhibo.library.p018ui.view.widget.ActionSheetView.ActionSheetOperateListener
    public void onCancel() {
    }

    @Override // com.slzhibo.library.p018ui.view.widget.ActionSheetView.ActionSheetOperateListener
    public void onOperateListener(MenuEntity menuEntity, int i) {
        if (i == 0) {
            PermissionX.m1212a(this.f18105a).m1214a("android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE").m1203a(new C5188a());
        } else if (i == 1) {
            PermissionX.m1212a(this.f18105a).m1214a("android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE").m1203a(new C5189b());
        }
    }
}
