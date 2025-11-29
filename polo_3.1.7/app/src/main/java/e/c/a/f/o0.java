package e.c.a.f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.blmvl.blvl.bean.AppUser;
import me.pzyhe.gdlrup.R;

/* compiled from: UploadLimitDialog.java */
/* loaded from: classes.dex */
public class o0 extends e.f.a.a.a {

    /* renamed from: b  reason: collision with root package name */
    public TextView f8409b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f8410c;

    /* renamed from: d  reason: collision with root package name */
    public String f8411d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f8412e;

    /* renamed from: f  reason: collision with root package name */
    public c f8413f;

    /* compiled from: UploadLimitDialog.java */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (o0.this.f8413f != null) {
                o0.this.f8413f.a();
            }
            o0.this.dismiss();
        }
    }

    /* compiled from: UploadLimitDialog.java */
    /* loaded from: classes.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (o0.this.f8413f != null) {
                o0.this.f8413f.b();
            }
            o0.this.dismiss();
        }
    }

    /* compiled from: UploadLimitDialog.java */
    /* loaded from: classes.dex */
    public interface c {
        void a();

        void b();
    }

    public o0(@NonNull Context context, String str, c cVar) {
        this(context, R.style.CustomDialogWithBg);
        this.f8411d = str;
        this.f8413f = cVar;
    }

    @Override // e.f.a.a.a
    public boolean a() {
        return false;
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        c(window);
        this.f8409b.setText(this.f8411d);
    }

    @Override // e.f.a.a.a
    public boolean b() {
        return false;
    }

    public final void c(Window window) {
        try {
            this.f8409b = (TextView) window.findViewById(R.id.tv_prompt);
            this.f8410c = (TextView) window.findViewById(R.id.btn_know);
            this.f8410c.setOnClickListener(new a());
            this.f8412e = (TextView) window.findViewById(R.id.btn_become);
            if (AppUser.getInstance().getUser().getAuth_status() == 4) {
                this.f8412e.setVisibility(8);
            } else {
                this.f8412e.setVisibility(0);
                this.f8412e.setText("成為UP主");
                this.f8412e.setOnClickListener(new b());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_upload_limit;
    }

    public o0(@NonNull Context context, int i2) {
        super(context, i2);
    }
}
