package cd;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cloudinject.feature.ann.Dex2C;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̖̖̖̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class AlertDialogC22316 extends AlertDialogC22379 {
    private Context mContext;
    private View mView;

    /* renamed from: ̖̖̖̗̖̙̖  reason: not valid java name and contains not printable characters */
    private TextView f67885;

    /* renamed from: ̖̖̖̗̗̙̙  reason: not valid java name and contains not printable characters */
    private View f67886;

    /* renamed from: ̖̖̙̖̗̙̙  reason: not valid java name and contains not printable characters */
    private TextView f67887;

    /* renamed from: ̖̖̙̗̙̙̙  reason: not valid java name and contains not printable characters */
    private TextView f67888;

    /* renamed from: ̖̙̖̗̙̗̙  reason: not valid java name and contains not printable characters */
    private View f67889;

    /* renamed from: ̖̙̙̖̗̙̙  reason: not valid java name and contains not printable characters */
    private TextView f67890;

    /* renamed from: ̙̖̖̗̖̙̙  reason: not valid java name and contains not printable characters */
    private View f67891;

    /* renamed from: ̙̖̖̗̙̗̗  reason: not valid java name and contains not printable characters */
    private TextView f67892;

    /* renamed from: ̙̖̖̙̗̖̖  reason: not valid java name and contains not printable characters */
    private LinearLayout f67893;

    /* renamed from: ̙̙̖̗̖̗̙  reason: not valid java name and contains not printable characters */
    private boolean f67894;

    public AlertDialogC22316(Context context) {
        this(context, true);
    }

    public AlertDialogC22316(Context context, boolean z) {
        super(context);
        this.f67894 = z;
        this.mContext = context;
        m72605();
    }

    /* renamed from: ̗̗̗̖̗̗  reason: not valid java name and contains not printable characters */
    private void m72605() {
        if (getWindow() != null) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        C22322 r0 = C22328.m72615().m72616(CryptoBox.decrypt("F07AC86EE27AF30EC4D5F3842B47F8242D0033CFD814F4F49F9828F46A1D9785"));
        this.f67889 = LayoutInflater.from(r0.m72606()).inflate(r0.m72614().m72636(CryptoBox.decrypt("485C1F3488C571E9CE6C5B59194088AC10DA5DBA4445AACB")), (ViewGroup) null, false);
        this.f67885 = (TextView) this.f67889.findViewById(r0.m72614().m72637(CryptoBox.decrypt("B6EBA40A4703ACD3033570C754E3495A")));
        this.f67892 = (TextView) this.f67889.findViewById(r0.m72614().m72637(CryptoBox.decrypt("EA7043B83408558C57F40141D684601E")));
        this.f67890 = (TextView) this.f67889.findViewById(r0.m72614().m72637(CryptoBox.decrypt("54F1A687613DE487106C41AC0B2EDC92")));
        this.f67888 = (TextView) this.f67889.findViewById(r0.m72614().m72637(CryptoBox.decrypt("54F1A687613DE487B7090A478FDB4059")));
        this.f67887 = (TextView) this.f67889.findViewById(r0.m72614().m72637(CryptoBox.decrypt("54F1A687613DE487D99311F51858570F")));
        this.f67893 = (LinearLayout) this.f67889.findViewById(r0.m72614().m72637(CryptoBox.decrypt("CC1DD7C95D48200E76B7A77265F8F0C0")));
        this.f67891 = this.f67889.findViewById(r0.m72614().m72637(CryptoBox.decrypt("BBA9A58CF9C5DB9A")));
        this.f67886 = this.f67889.findViewById(r0.m72614().m72637(CryptoBox.decrypt("B698276C46A30497")));
        this.f67891.setVisibility(8);
        this.f67886.setVisibility(8);
        this.f67890.setVisibility(8);
        this.f67888.setVisibility(8);
        this.f67887.setVisibility(8);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(new float[]{30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f});
        gradientDrawable.setColor(Color.parseColor(CryptoBox.decrypt("10A98633697E4106")));
        this.f67893.setBackground(gradientDrawable);
    }

    @Override // cd.AlertDialogC22379
    public void setMessage(String str) {
        TextView textView = this.f67892;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        TextView textView = this.f67885;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // cd.AlertDialogC22379
    /* renamed from: ̗ */
    public void mo69582(String str, View.OnClickListener onClickListener) {
        TextView textView = this.f67890;
        if (textView != null) {
            textView.setVisibility(0);
            this.f67890.setText(str);
            this.f67890.setOnClickListener(onClickListener);
        }
    }

    @Override // cd.AlertDialogC22379
    /* renamed from: ̖ */
    public void mo69583(String str, View.OnClickListener onClickListener) {
        if (this.f67888 != null) {
            if (this.f67890.getVisibility() == 0) {
                this.f67891.setVisibility(0);
            } else {
                this.f67891.setVisibility(8);
            }
            if (this.f67887.getVisibility() == 0) {
                this.f67886.setVisibility(0);
            } else {
                this.f67886.setVisibility(8);
            }
            this.f67888.setVisibility(0);
            this.f67888.setText(str);
            this.f67888.setOnClickListener(onClickListener);
        }
    }

    @Override // cd.AlertDialogC22379
    /* renamed from: ̗̙ */
    public void mo69581(String str, View.OnClickListener onClickListener) {
        if (this.f67887 != null) {
            if (this.f67890.getVisibility() == 0) {
                this.f67891.setVisibility(0);
            } else {
                this.f67891.setVisibility(8);
            }
            if (this.f67888.getVisibility() == 0) {
                this.f67886.setVisibility(0);
            } else {
                this.f67886.setVisibility(8);
            }
            this.f67887.setVisibility(0);
            this.f67887.setText(str);
            this.f67887.setOnClickListener(onClickListener);
        }
    }

    @Override // android.app.AlertDialog
    public void setView(View view) {
        this.mView = view;
    }

    @Override // cd.AlertDialogC22379, android.app.Dialog
    public void show() {
        View view = this.mView;
        if (view == null) {
            super.setView(this.f67889);
        } else {
            super.setView(view);
        }
        super.show();
    }
}
