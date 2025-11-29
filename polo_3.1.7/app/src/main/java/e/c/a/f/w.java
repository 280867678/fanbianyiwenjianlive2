package e.c.a.f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import com.blmvl.blvl.bean.ConfigBean;
import e.c.a.k.n;
import e.c.a.k.s;
import e.c.a.k.u;
import e.c.a.k.v;
import me.pzyhe.gdlrup.R;

/* compiled from: ActivityAdDialog.java */
/* loaded from: classes.dex */
public class w extends e.f.a.a.a implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public Context f8458b;

    /* renamed from: c  reason: collision with root package name */
    public ConfigBean f8459c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f8460d;

    /* renamed from: e  reason: collision with root package name */
    public a f8461e;

    /* compiled from: ActivityAdDialog.java */
    /* loaded from: classes.dex */
    public interface a {
        void c();
    }

    public w(@NonNull Context context, ConfigBean configBean) {
        this(context, (int) R.style.CustomDialogWithBg);
        this.f8458b = context;
        this.f8459c = configBean;
    }

    public /* synthetic */ void a(View view) {
        a aVar = this.f8461e;
        if (aVar != null) {
            aVar.c();
        }
        dismiss();
        v.a("BL_DIALOG_ACTIVITY_AD_CLOSE");
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        ConfigBean configBean;
        v.a("BL_DIALOG_ACTIVITY_AD");
        if (window != null && (configBean = this.f8459c) != null && !TextUtils.isEmpty(configBean.getActivityImg())) {
            this.f8460d = (ImageView) window.findViewById(R.id.img_activity_ad);
            s.a(this.f8458b, this.f8459c.getActivityImg(), this.f8460d, R.mipmap.img_activity_cover_default);
            this.f8460d.setOnClickListener(this);
            ((ImageView) window.findViewById(R.id.img_cancel)).setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    w.this.a(view);
                }
            });
        }
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_activity_ad;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            dismiss();
            if (this.f8461e != null) {
                this.f8461e.c();
            }
            if (this.f8459c != null) {
                u.a().a(this.f8458b, this.f8459c.getActivityType(), n.a(this.f8459c.getActivityUrl()));
            }
            v.a("BL_DIALOG_ACTIVITY_AD_CLICK");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public w(@NonNull Context context, int i2) {
        super(context, i2);
    }
}
