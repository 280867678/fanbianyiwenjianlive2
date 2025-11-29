package p067e.p103c.p104a.p108f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import p067e.p130f.p131a.p132a.AbsDialog;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.f.l0 */
/* loaded from: classes.dex */
public class ShareOrBuyVipDialog extends AbsDialog implements View.OnClickListener {

    /* renamed from: b */
    public ImageView f12798b;

    /* renamed from: c */
    public ImageView f12799c;

    /* renamed from: d */
    public ImageView f12800d;

    /* renamed from: e */
    public AbstractC4142a f12801e;

    /* compiled from: ShareOrBuyVipDialog.java */
    /* renamed from: e.c.a.f.l0$a */
    /* loaded from: classes.dex */
    public interface AbstractC4142a {
        /* renamed from: a */
        void mo9901a();

        /* renamed from: b */
        void mo9900b();

        /* renamed from: c */
        void mo9899c();
    }

    public ShareOrBuyVipDialog(@NonNull Context context) {
        this(context, R.style.CustomDialogWithBg);
    }

    /* renamed from: a */
    public void m9902a(AbstractC4142a aVar) {
        this.f12801e = aVar;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: a */
    public boolean mo9246a() {
        return false;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public void mo9243b(Window window) {
        if (window != null) {
            this.f12798b = (ImageView) window.findViewById(R.id.img_close);
            this.f12799c = (ImageView) window.findViewById(R.id.btn_share_unlimited);
            this.f12800d = (ImageView) window.findViewById(R.id.btn_recharge_now);
            this.f12798b.setOnClickListener(this);
            this.f12799c.setOnClickListener(this);
            this.f12800d.setOnClickListener(this);
        }
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public boolean mo9244b() {
        return false;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: d */
    public int mo9241d() {
        return R.layout.dialog_share_buy_vip;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC4142a aVar;
        dismiss();
        if (view.getId() == R.id.img_close) {
            AbstractC4142a aVar2 = this.f12801e;
            if (aVar2 != null) {
                aVar2.mo9901a();
            }
        } else if (view.getId() == R.id.btn_share_unlimited) {
            AbstractC4142a aVar3 = this.f12801e;
            if (aVar3 != null) {
                aVar3.mo9900b();
            }
        } else if (view.getId() == R.id.btn_recharge_now && (aVar = this.f12801e) != null) {
            aVar.mo9899c();
        }
    }

    public ShareOrBuyVipDialog(@NonNull Context context, int i) {
        super(context, i);
    }
}
