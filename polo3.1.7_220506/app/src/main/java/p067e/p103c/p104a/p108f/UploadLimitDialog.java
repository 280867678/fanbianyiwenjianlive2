package p067e.p103c.p104a.p108f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.blmvl.blvl.bean.AppUser;
import p067e.p130f.p131a.p132a.AbsDialog;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.f.o0 */
/* loaded from: classes.dex */
public class UploadLimitDialog extends AbsDialog {

    /* renamed from: b */
    public TextView f12830b;

    /* renamed from: c */
    public TextView f12831c;

    /* renamed from: d */
    public String f12832d;

    /* renamed from: e */
    public TextView f12833e;

    /* renamed from: f */
    public AbstractC4151c f12834f;

    /* compiled from: UploadLimitDialog.java */
    /* renamed from: e.c.a.f.o0$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4149a implements View.OnClickListener {
        public View$OnClickListenerC4149a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (UploadLimitDialog.this.f12834f != null) {
                UploadLimitDialog.this.f12834f.mo9878a();
            }
            UploadLimitDialog.this.dismiss();
        }
    }

    /* compiled from: UploadLimitDialog.java */
    /* renamed from: e.c.a.f.o0$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4150b implements View.OnClickListener {
        public View$OnClickListenerC4150b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (UploadLimitDialog.this.f12834f != null) {
                UploadLimitDialog.this.f12834f.mo9877b();
            }
            UploadLimitDialog.this.dismiss();
        }
    }

    /* compiled from: UploadLimitDialog.java */
    /* renamed from: e.c.a.f.o0$c */
    /* loaded from: classes.dex */
    public interface AbstractC4151c {
        /* renamed from: a */
        void mo9878a();

        /* renamed from: b */
        void mo9877b();
    }

    public UploadLimitDialog(@NonNull Context context, String str, AbstractC4151c cVar) {
        this(context, R.style.CustomDialogWithBg);
        this.f12832d = str;
        this.f12834f = cVar;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: a */
    public boolean mo9246a() {
        return false;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public void mo9243b(Window window) {
        m9879c(window);
        this.f12830b.setText(this.f12832d);
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public boolean mo9244b() {
        return false;
    }

    /* renamed from: c */
    public final void m9879c(Window window) {
        try {
            this.f12830b = (TextView) window.findViewById(R.id.tv_prompt);
            this.f12831c = (TextView) window.findViewById(R.id.btn_know);
            this.f12831c.setOnClickListener(new View$OnClickListenerC4149a());
            this.f12833e = (TextView) window.findViewById(R.id.btn_become);
            if (AppUser.getInstance().getUser().getAuth_status() == 4) {
                this.f12833e.setVisibility(8);
            } else {
                this.f12833e.setVisibility(0);
                this.f12833e.setText("成為UP主");
                this.f12833e.setOnClickListener(new View$OnClickListenerC4150b());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: d */
    public int mo9241d() {
        return R.layout.dialog_upload_limit;
    }

    public UploadLimitDialog(@NonNull Context context, int i) {
        super(context, i);
    }
}
