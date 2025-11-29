package e.c.a.f;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.activity.MyTicketActivity;
import com.blmvl.blvl.activity.PostVideoActivity;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import e.c.a.k.v;
import e.f.a.d.s;
import me.pzyhe.gdlrup.R;

/* compiled from: UnlockFullVersionDialog.java */
/* loaded from: classes.dex */
public class m0 extends Dialog implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public CustomTextView f8390b;

    /* renamed from: c  reason: collision with root package name */
    public CustomTextView f8391c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f8392d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f8393e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f8394f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f8395g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8396h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8397i;
    public VideoBean j;
    public a k;
    public ImageView l;
    public LinearLayout m;
    public View n;

    /* compiled from: UnlockFullVersionDialog.java */
    /* loaded from: classes.dex */
    public interface a {
        void onBuyTicket();

        void onConfirmBuy();
    }

    public m0(@NonNull Context context, VideoBean videoBean) {
        this(context, (int) R.style.SlideDialog);
        this.j = videoBean;
    }

    public final void a(Window window) {
        try {
            this.f8390b = (CustomTextView) window.findViewById(R.id.tv_price);
            this.f8391c = (CustomTextView) window.findViewById(R.id.tv_unit);
            this.l = (ImageView) window.findViewById(R.id.img_close);
            this.m = (LinearLayout) window.findViewById(R.id.layout_my_ticket);
            this.f8397i = (TextView) window.findViewById(R.id.tv_ticket_num);
            this.n = window.findViewById(R.id.line1);
            this.f8392d = (TextView) window.findViewById(R.id.tv_video_title);
            this.f8393e = (TextView) window.findViewById(R.id.tv_video_author);
            this.f8394f = (TextView) window.findViewById(R.id.btn_buy_now);
            this.f8395g = (TextView) window.findViewById(R.id.btn_use_ticket_buy);
            this.f8396h = (TextView) window.findViewById(R.id.tv_post_video_earn_desc);
            this.f8396h.getPaint().setFlags(8);
            this.f8396h.getPaint().setAntiAlias(true);
            this.f8394f.setOnClickListener(this);
            this.f8396h.setOnClickListener(this);
            this.l.setOnClickListener(this);
            this.m.setOnClickListener(this);
            this.f8395g.setOnClickListener(this);
            a();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_post_video_earn_desc) {
            PostVideoActivity.a(getContext());
        } else if (view.getId() == R.id.btn_buy_now) {
            dismiss();
            a aVar = this.k;
            if (aVar != null) {
                aVar.onConfirmBuy();
            }
        } else if (view.getId() == R.id.img_close) {
            dismiss();
        } else if (view.getId() == R.id.layout_my_ticket) {
            dismiss();
            s.a(getContext(), MyTicketActivity.class);
        } else if (view.getId() == R.id.btn_use_ticket_buy) {
            dismiss();
            a aVar2 = this.k;
            if (aVar2 != null) {
                aVar2.onBuyTicket();
            }
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        v.a("BL_UNLOCK_FULL_VERSION");
        setContentView(R.layout.dialog_unlock_full_version);
        Window window = getWindow();
        if (window != null && window.getAttributes() != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            attributes.gravity = 80;
            window.setAttributes(attributes);
            a(window);
        }
    }

    public m0(@NonNull Context context, int i2) {
        super(context, i2);
    }

    public final void a() {
        try {
            if (this.j != null) {
                this.f8390b.setText(String.format("%s", String.valueOf(this.j.getCoins())));
                this.f8391c.setText("鑽石");
                if (!TextUtils.isEmpty(this.j.getTitle())) {
                    this.f8392d.setText(this.j.getTitle());
                }
                if (this.j.getUser() == null || TextUtils.isEmpty(this.j.getUser().getNickname())) {
                    this.f8393e.setText(getContext().getResources().getText(R.string.str_nameless));
                } else {
                    this.f8393e.setText(this.j.getUser().getNickname());
                }
                if (this.j.getMy_ticket_number() > 0) {
                    this.n.setVisibility(0);
                    this.m.setVisibility(0);
                    this.f8397i.setText(String.format("还有%s张可用观影券", String.valueOf(this.j.getMy_ticket_number())));
                    this.f8395g.setVisibility(0);
                    return;
                }
                this.n.setVisibility(8);
                this.m.setVisibility(8);
                this.f8395g.setVisibility(8);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(a aVar) {
        this.k = aVar;
    }
}
