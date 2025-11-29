package p067e.p103c.p104a.p108f;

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
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.IntentUtil;

/* renamed from: e.c.a.f.m0 */
/* loaded from: classes.dex */
public class UnlockFullVersionDialog extends Dialog implements View.OnClickListener {

    /* renamed from: b */
    public CustomTextView f12804b;

    /* renamed from: c */
    public CustomTextView f12805c;

    /* renamed from: d */
    public TextView f12806d;

    /* renamed from: e */
    public TextView f12807e;

    /* renamed from: f */
    public TextView f12808f;

    /* renamed from: g */
    public TextView f12809g;

    /* renamed from: h */
    public TextView f12810h;

    /* renamed from: i */
    public TextView f12811i;

    /* renamed from: j */
    public VideoBean f12812j;

    /* renamed from: k */
    public AbstractC4144a f12813k;

    /* renamed from: l */
    public ImageView f12814l;

    /* renamed from: m */
    public LinearLayout f12815m;

    /* renamed from: n */
    public View f12816n;

    /* compiled from: UnlockFullVersionDialog.java */
    /* renamed from: e.c.a.f.m0$a */
    /* loaded from: classes.dex */
    public interface AbstractC4144a {
        void onBuyTicket();

        void onConfirmBuy();
    }

    public UnlockFullVersionDialog(@NonNull Context context, VideoBean videoBean) {
        this(context, (int) R.style.SlideDialog);
        this.f12812j = videoBean;
    }

    /* renamed from: a */
    public final void m9896a(Window window) {
        try {
            this.f12804b = (CustomTextView) window.findViewById(R.id.tv_price);
            this.f12805c = (CustomTextView) window.findViewById(R.id.tv_unit);
            this.f12814l = (ImageView) window.findViewById(R.id.img_close);
            this.f12815m = (LinearLayout) window.findViewById(R.id.layout_my_ticket);
            this.f12811i = (TextView) window.findViewById(R.id.tv_ticket_num);
            this.f12816n = window.findViewById(R.id.line1);
            this.f12806d = (TextView) window.findViewById(R.id.tv_video_title);
            this.f12807e = (TextView) window.findViewById(R.id.tv_video_author);
            this.f12808f = (TextView) window.findViewById(R.id.btn_buy_now);
            this.f12809g = (TextView) window.findViewById(R.id.btn_use_ticket_buy);
            this.f12810h = (TextView) window.findViewById(R.id.tv_post_video_earn_desc);
            this.f12810h.getPaint().setFlags(8);
            this.f12810h.getPaint().setAntiAlias(true);
            this.f12808f.setOnClickListener(this);
            this.f12810h.setOnClickListener(this);
            this.f12814l.setOnClickListener(this);
            this.f12815m.setOnClickListener(this);
            this.f12809g.setOnClickListener(this);
            m9897a();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_post_video_earn_desc) {
            PostVideoActivity.m20990a(getContext());
        } else if (view.getId() == R.id.btn_buy_now) {
            dismiss();
            AbstractC4144a aVar = this.f12813k;
            if (aVar != null) {
                aVar.onConfirmBuy();
            }
        } else if (view.getId() == R.id.img_close) {
            dismiss();
        } else if (view.getId() == R.id.layout_my_ticket) {
            dismiss();
            IntentUtil.m9081a(getContext(), MyTicketActivity.class);
        } else if (view.getId() == R.id.btn_use_ticket_buy) {
            dismiss();
            AbstractC4144a aVar2 = this.f12813k;
            if (aVar2 != null) {
                aVar2.onBuyTicket();
            }
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LogUtil.m9410a("BL_UNLOCK_FULL_VERSION");
        setContentView(R.layout.dialog_unlock_full_version);
        Window window = getWindow();
        if (window != null && window.getAttributes() != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            attributes.gravity = 80;
            window.setAttributes(attributes);
            m9896a(window);
        }
    }

    public UnlockFullVersionDialog(@NonNull Context context, int i) {
        super(context, i);
    }

    /* renamed from: a */
    public final void m9897a() {
        try {
            if (this.f12812j != null) {
                this.f12804b.setText(String.format("%s", String.valueOf(this.f12812j.getCoins())));
                this.f12805c.setText("鑽石");
                if (!TextUtils.isEmpty(this.f12812j.getTitle())) {
                    this.f12806d.setText(this.f12812j.getTitle());
                }
                if (this.f12812j.getUser() == null || TextUtils.isEmpty(this.f12812j.getUser().getNickname())) {
                    this.f12807e.setText(getContext().getResources().getText(R.string.str_nameless));
                } else {
                    this.f12807e.setText(this.f12812j.getUser().getNickname());
                }
                if (this.f12812j.getMy_ticket_number() > 0) {
                    this.f12816n.setVisibility(0);
                    this.f12815m.setVisibility(0);
                    this.f12811i.setText(String.format("还有%s张可用观影券", String.valueOf(this.f12812j.getMy_ticket_number())));
                    this.f12809g.setVisibility(0);
                    return;
                }
                this.f12816n.setVisibility(8);
                this.f12815m.setVisibility(8);
                this.f12809g.setVisibility(8);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m9895a(AbstractC4144a aVar) {
        this.f12813k = aVar;
    }
}
