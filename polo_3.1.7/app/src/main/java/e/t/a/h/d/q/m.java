package e.t.a.h.d.q;

import android.support.v4.app.FragmentActivity;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.view.widget.ActionSheetView;
import com.slzhibo.library.ui.view.widget.matisse.MimeType;
import com.slzhibo.library.utils.ConstantUtils;
import e.b.a.b.s;
import e.t.a.i.l0.c.d;
import java.util.List;

/* compiled from: UploadImageActionListener.java */
/* loaded from: classes2.dex */
public class m implements ActionSheetView.ActionSheetOperateListener {

    /* renamed from: a  reason: collision with root package name */
    public FragmentActivity f12313a;

    /* renamed from: b  reason: collision with root package name */
    public e.t.a.h.f.k.w.e.d.b f12314b;

    /* compiled from: UploadImageActionListener.java */
    /* loaded from: classes2.dex */
    public class a implements d {
        public a() {
        }

        @Override // e.t.a.i.l0.c.d
        public void a(boolean z, List<String> list, List<String> list2) {
            if (!z) {
                s.a(R$string.fq_no_permission);
            } else if (m.this.f12314b != null) {
                m.this.f12314b.a(m.this.f12313a, ConstantUtils.REQUEST_CAMERA);
            }
        }
    }

    /* compiled from: UploadImageActionListener.java */
    /* loaded from: classes2.dex */
    public class b implements d {
        public b() {
        }

        @Override // e.t.a.i.l0.c.d
        public void a(boolean z, List<String> list, List<String> list2) {
            if (z) {
                e.t.a.h.f.k.w.b a2 = e.t.a.h.f.k.w.a.a(m.this.f12313a).a(MimeType.of(MimeType.JPEG, MimeType.PNG));
                a2.b(true);
                a2.a(false);
                a2.a(0.85f);
                a2.a(new e.t.a.h.f.k.w.c.b.a());
                a2.a(909);
                return;
            }
            s.a(R$string.fq_no_permission_write);
        }
    }

    public m(FragmentActivity fragmentActivity, e.t.a.h.f.k.w.e.d.b bVar) {
        this.f12313a = fragmentActivity;
        this.f12314b = bVar;
    }

    @Override // com.slzhibo.library.ui.view.widget.ActionSheetView.ActionSheetOperateListener
    public void onCancel() {
    }

    @Override // com.slzhibo.library.ui.view.widget.ActionSheetView.ActionSheetOperateListener
    public void onOperateListener(MenuEntity menuEntity, int i2) {
        if (i2 == 0) {
            e.t.a.i.l0.b.a(this.f12313a).a("android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE").a(new a());
        } else if (i2 == 1) {
            e.t.a.i.l0.b.a(this.f12313a).a("android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE").a(new b());
        }
    }
}
