package e.c.a.f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import me.pzyhe.gdlrup.R;

/* compiled from: ShareOrBuyVipDialog.java */
/* loaded from: classes.dex */
public class l0 extends e.f.a.a.a implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f8384b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f8385c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f8386d;

    /* renamed from: e  reason: collision with root package name */
    public a f8387e;

    /* compiled from: ShareOrBuyVipDialog.java */
    /* loaded from: classes.dex */
    public interface a {
        void a();

        void b();

        void c();
    }

    public l0(@NonNull Context context) {
        this(context, R.style.CustomDialogWithBg);
    }

    public void a(a aVar) {
        this.f8387e = aVar;
    }

    @Override // e.f.a.a.a
    public boolean a() {
        return false;
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        if (window != null) {
            this.f8384b = (ImageView) window.findViewById(R.id.img_close);
            this.f8385c = (ImageView) window.findViewById(R.id.btn_share_unlimited);
            this.f8386d = (ImageView) window.findViewById(R.id.btn_recharge_now);
            this.f8384b.setOnClickListener(this);
            this.f8385c.setOnClickListener(this);
            this.f8386d.setOnClickListener(this);
        }
    }

    @Override // e.f.a.a.a
    public boolean b() {
        return false;
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_share_buy_vip;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        dismiss();
        if (view.getId() == R.id.img_close) {
            a aVar2 = this.f8387e;
            if (aVar2 != null) {
                aVar2.a();
            }
        } else if (view.getId() == R.id.btn_share_unlimited) {
            a aVar3 = this.f8387e;
            if (aVar3 != null) {
                aVar3.b();
            }
        } else if (view.getId() == R.id.btn_recharge_now && (aVar = this.f8387e) != null) {
            aVar.c();
        }
    }

    public l0(@NonNull Context context, int i2) {
        super(context, i2);
    }
}
