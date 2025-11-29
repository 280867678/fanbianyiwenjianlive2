package cd;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.cloudinject.customview.FeatureButton;
import com.cloudinject.customview.FeatureLinearLayout;
import com.cloudinject.feature.ann.Dex2C;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̖̗̙̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class AlertDialogC22385 extends AlertDialogC22379 {
    private Context mContext;
    private View mView;

    /* renamed from: ̖̖̖̗̖̗̖  reason: not valid java name and contains not printable characters */
    private FeatureButton f67974;

    /* renamed from: ̖̖̖̗̖̙̖  reason: not valid java name and contains not printable characters */
    private TextView f67975;

    /* renamed from: ̖̖̖̗̖̙̗  reason: not valid java name and contains not printable characters */
    private FeatureLinearLayout f67976;

    /* renamed from: ̖̖̙̙̖̗̗  reason: not valid java name and contains not printable characters */
    private String f67977;

    /* renamed from: ̖̙̖̗̙̗̙  reason: not valid java name and contains not printable characters */
    private View f67978;

    /* renamed from: ̖̙̖̗̙̙̖  reason: not valid java name and contains not printable characters */
    private TextView f67979;

    /* renamed from: ̖̙̙̗̙̙̙  reason: not valid java name and contains not printable characters */
    private FeatureButton f67980;

    /* renamed from: ̙̖̖̗̙̗̗  reason: not valid java name and contains not printable characters */
    private TextView f67981;

    /* renamed from: ̙̖̖̙̗̙̖  reason: not valid java name and contains not printable characters */
    private FeatureButton f67982;

    /* renamed from: ̙̗̖̙̙̙  reason: not valid java name and contains not printable characters */
    private ImageView f67983;

    /* renamed from: ̙̙̖̗̖̖̗  reason: not valid java name and contains not printable characters */
    private TextView f67984;

    public AlertDialogC22385(Context context) {
        this(context, null);
    }

    public AlertDialogC22385(Context context, String str) {
        super(context);
        this.f67977 = str;
        this.mContext = context;
        m72688();
    }

    /* renamed from: ̗̗̗̖̗̗  reason: not valid java name and contains not printable characters */
    private void m72688() {
        if (getWindow() != null) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        C22322 r0 = C22328.m72615().m72616(CryptoBox.decrypt("F07AC86EE27AF30EC4D5F3842B47F8242D0033CFD814F4F49F9828F46A1D9785"));
        this.f67978 = LayoutInflater.from(r0.m72606()).inflate(r0.m72614().m72636(CryptoBox.decrypt("485C1F3488C571E962E1F7AA3CA9A6A4078968CAF681E2F3FFA858B1AC88E1C3")), (ViewGroup) null, false);
        this.f67984 = (TextView) this.f67978.findViewById(r0.m72614().m72637(CryptoBox.decrypt("54B0008214EDD945")));
        this.f67975 = (TextView) this.f67978.findViewById(r0.m72614().m72637(CryptoBox.decrypt("B6EBA40A4703ACD3033570C754E3495A")));
        this.f67981 = (TextView) this.f67978.findViewById(r0.m72614().m72637(CryptoBox.decrypt("EA7043B83408558C57F40141D684601E")));
        this.f67982 = (FeatureButton) this.f67978.findViewById(r0.m72614().m72637(CryptoBox.decrypt("54F1A687613DE487106C41AC0B2EDC92")));
        this.f67974 = (FeatureButton) this.f67978.findViewById(r0.m72614().m72637(CryptoBox.decrypt("54F1A687613DE487B7090A478FDB4059")));
        this.f67980 = (FeatureButton) this.f67978.findViewById(r0.m72614().m72637(CryptoBox.decrypt("54F1A687613DE487D99311F51858570F")));
        this.f67976 = (FeatureLinearLayout) this.f67978.findViewById(r0.m72614().m72637(CryptoBox.decrypt("CC1DD7C95D48200E76B7A77265F8F0C0")));
        this.f67982.setVisibility(8);
        this.f67974.setVisibility(8);
        this.f67980.setVisibility(8);
        this.f67982.setColor(this.f67977);
        this.f67974.setColor(this.f67977);
        this.f67980.setColor(this.f67977);
        this.f67976.setColor(this.f67977);
        this.f67983 = (ImageView) this.f67978.findViewById(r0.m72614().m72637(CryptoBox.decrypt("8407BD21379D7C5C")));
        this.f67979 = (TextView) this.f67978.findViewById(r0.m72614().m72637(CryptoBox.decrypt("78A8BA434B411331")));
        this.f67979.setText(C22367.m72668(this.mContext));
        this.f67984.setText(C22367.m72667(this.mContext));
        Drawable drawable = C22367.m72663(this.mContext);
        if (drawable != null) {
            this.f67983.setImageDrawable(drawable);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(new float[]{10.0f, 10.0f, 10.0f, 10.0f, 10.0f, 10.0f, 10.0f, 10.0f});
        gradientDrawable.setColor(Color.parseColor(CryptoBox.decrypt("10A98633697E4106")));
        this.f67976.setBackground(gradientDrawable);
    }

    @Override // cd.AlertDialogC22379
    public void setMessage(String str) {
        TextView textView = this.f67981;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        TextView textView = this.f67975;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // cd.AlertDialogC22379
    /* renamed from: ̗ */
    public void mo69582(String str, View.OnClickListener onClickListener) {
        FeatureButton featureButton = this.f67982;
        if (featureButton != null) {
            featureButton.setVisibility(0);
            this.f67982.setText(str);
            this.f67982.setOnClickListener(onClickListener);
        }
    }

    @Override // cd.AlertDialogC22379
    /* renamed from: ̖ */
    public void mo69583(String str, View.OnClickListener onClickListener) {
        FeatureButton featureButton = this.f67974;
        if (featureButton != null) {
            featureButton.setVisibility(0);
            this.f67974.setText(str);
            this.f67974.setOnClickListener(onClickListener);
        }
    }

    @Override // cd.AlertDialogC22379
    /* renamed from: ̗̙ */
    public void mo69581(String str, View.OnClickListener onClickListener) {
        FeatureButton featureButton = this.f67980;
        if (featureButton != null) {
            featureButton.setVisibility(0);
            this.f67980.setText(str);
            this.f67980.setOnClickListener(onClickListener);
        }
    }

    @Override // android.app.AlertDialog
    public void setView(View view) {
        this.mView = view;
    }

    public void setColor(String str) {
        this.f67977 = str;
    }

    @Override // cd.AlertDialogC22379, android.app.Dialog
    public void show() {
        View view = this.mView;
        if (view == null) {
            super.setView(this.f67978);
        } else {
            super.setView(view);
        }
        super.show();
    }
}
