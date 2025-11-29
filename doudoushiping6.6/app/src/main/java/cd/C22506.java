package cd;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.cloudinject.customview.FeatureButton;
import com.cloudinject.customview.FeatureLinearLayout;
import com.cloudinject.feature.App;
import com.cloudinject.feature.ann.Dex2C;
import java.util.Hashtable;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̗̗̙̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22506 {

    /* renamed from: ̙̖̖̖̗̗̙  reason: not valid java name and contains not printable characters */
    private static AtomicBoolean f68331 = new AtomicBoolean(false);

    /* renamed from: ̙̖̖̖̗̙̖  reason: not valid java name and contains not printable characters */
    private static C22506 f68332;

    /* renamed from: ̖̖̙̖̙̙̖  reason: not valid java name and contains not printable characters */
    public volatile boolean f68334 = false;

    /* renamed from: ̖̙̖̙̗̗̗  reason: not valid java name and contains not printable characters */
    private AtomicBoolean f68335 = new AtomicBoolean(false);

    /* renamed from: ̖̖̙̖̙̗̙  reason: not valid java name and contains not printable characters */
    public Map<Activity, AlertDialog> f68333 = new Hashtable();

    /* renamed from: ̗̗̙̙̖̖  reason: not valid java name and contains not printable characters */
    public static C22506 m72905() {
        if (f68332 == null) {
            f68332 = new C22506();
        }
        return f68332;
    }

    private C22506() {
    }

    /* renamed from: ̗ */
    public void m69350(C22465 r4) {
        if (!this.f68334) {
            m69348(r4);
            if (r4.m72826() == 1) {
                Toast.makeText(App.getContext(), r4.m72830(), 0).show();
                this.f68334 = true;
            } else if (C22415.m69520(C22489.m72873())) {
                m72903();
            } else {
                this.f68335.set(true);
                m72906(C22489.m72873());
            }
        }
    }

    /* renamed from: ̖ */
    private View m69354(C22465 r14) {
        final Context context = App.getContext();
        C22322 r1 = C22328.m72615().m72616(CryptoBox.decrypt("F07AC86EE27AF30EC4D5F3842B47F8242D0033CFD814F4F49F9828F46A1D9785"));
        View inflate = LayoutInflater.from(r1.m72606()).inflate(r1.m72614().m72636(CryptoBox.decrypt("485C1F3488C571E9A5AB49A03A92E56C458163ABD3611D30")), (ViewGroup) null, false);
        TextView textView = (TextView) inflate.findViewById(r1.m72614().m72637(CryptoBox.decrypt("EA7043B83408558C57F40141D684601E")));
        final EditText editText = (EditText) inflate.findViewById(r1.m72614().m72637(CryptoBox.decrypt("34DFA62279E55324696D1FB81E292E7C")));
        FeatureButton featureButton = (FeatureButton) inflate.findViewById(r1.m72614().m72637(CryptoBox.decrypt("53074F065178B82108406EBDE258E2AC")));
        FeatureButton featureButton2 = (FeatureButton) inflate.findViewById(r1.m72614().m72637(CryptoBox.decrypt("54F1A687613DE487B7090A478FDB4059")));
        FeatureButton featureButton3 = (FeatureButton) inflate.findViewById(r1.m72614().m72637(CryptoBox.decrypt("54F1A687613DE487D99311F51858570F")));
        FeatureLinearLayout featureLinearLayout = (FeatureLinearLayout) inflate.findViewById(r1.m72614().m72637(CryptoBox.decrypt("CC1DD7C95D48200E76B7A77265F8F0C0")));
        featureButton.setColor(r14.m72829());
        featureButton2.setColor(r14.m72829());
        featureButton3.setColor(r14.m72829());
        featureLinearLayout.setColor(r14.m72829());
        ImageView imageView = (ImageView) inflate.findViewById(r1.m72614().m72637(CryptoBox.decrypt("8407BD21379D7C5C")));
        ((TextView) inflate.findViewById(r1.m72614().m72637(CryptoBox.decrypt("78A8BA434B411331")))).setText(C22367.m72668(context));
        ((TextView) inflate.findViewById(r1.m72614().m72637(CryptoBox.decrypt("54B0008214EDD945")))).setText(C22367.m72667(context));
        Drawable drawable = C22367.m72663(context);
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        }
        textView.setText(r14.getMessage());
        editText.setText(C22415.m69520(C22489.m72873()) ? "" : C22489.m72873());
        featureButton.setText(C22415.m69520(r14.m72828()) ? CryptoBox.decrypt("556E5023AD4A5DBA") : r14.m72828());
        if (C22415.m72736(r14.m72832())) {
            featureButton2.setVisibility(0);
            featureButton2.setText(r14.m72832());
        } else {
            featureButton2.setVisibility(8);
        }
        if (C22415.m72736(r14.m72823())) {
            featureButton3.setVisibility(0);
            featureButton3.setText(r14.m72823());
        } else {
            featureButton3.setVisibility(8);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(new float[]{10.0f, 10.0f, 10.0f, 10.0f, 10.0f, 10.0f, 10.0f, 10.0f});
        gradientDrawable.setColor(Color.parseColor(CryptoBox.decrypt("10A98633697E4106")));
        featureLinearLayout.setBackground(gradientDrawable);
        featureButton.setOnClickListener(new View.OnClickListener() { // from class: cd.-$$Lambda$̖̗̗̙̙̙$FxPzt3qsSS7FU-xNTQ9DpV2S6nk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C22506.this.m69351(editText, context, view);
            }
        });
        featureButton2.setOnClickListener(new View$OnClickListenerC22504(this, r14.m72831(), r14.m72824(), context));
        featureButton3.setOnClickListener(new View$OnClickListenerC22504(this, r14.m72825(), r14.m72827(), context));
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗ */
    public /* synthetic */ void m69351(EditText editText, Context context, View view) {
        String obj = editText.getText().toString();
        if (C22415.m69520(obj)) {
            Toast.makeText(context, CryptoBox.decrypt("50FD1D84C447912A1ADC14C15FB56994"), 0).show();
        } else {
            m72906(obj);
        }
    }

    /* renamed from: ̗̙ */
    private AlertDialog m69348(C22465 r6) {
        Activity activity = App.m73469();
        AlertDialog create = new AlertDialog.Builder(activity).create();
        if (create.getWindow() != null) {
            create.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        create.setView(m69354(r6));
        create.setCancelable(false);
        create.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cd.-$$Lambda$̖̗̗̙̙̙$d3ewnDvL61AC6FnYMQrbtHGJv2M
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                C22506.this.m69352(dialogInterface);
            }
        });
        this.f68333.put(activity, create);
        return create;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗ */
    public /* synthetic */ void m69352(DialogInterface dialogInterface) {
        if (!this.f68334) {
            System.exit(Integer.parseInt(CryptoBox.decrypt("3996248F1B7DB6D6")));
        }
        m72904();
    }

    /* renamed from: ̗̗̖̖̙̗  reason: not valid java name and contains not printable characters */
    private AlertDialog m72902() {
        return this.f68333.get(App.m73469());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗̗̙̖̙̙  reason: not valid java name and contains not printable characters */
    public void m72904() {
        if (C22415.m69459(this.f68333)) {
            for (AlertDialog alertDialog : this.f68333.values()) {
                if (alertDialog != null) {
                    try {
                        alertDialog.dismiss();
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        this.f68333.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗̗̖̙̙̙  reason: not valid java name and contains not printable characters */
    public void m72903() {
        AlertDialog alertDialog = m72902();
        if (alertDialog != null) {
            alertDialog.show();
            this.f68335.set(false);
        }
        App.f69809.execute(new RunnableC22540());
    }

    /* renamed from: ̙̖̗  reason: not valid java name and contains not printable characters */
    private void m72906(String str) {
        Hashtable hashtable = new Hashtable();
        hashtable.put(CryptoBox.decrypt("53B24903AB99CAB8"), str.trim());
        C22401.m69559(C22400.f68054, hashtable, new C22505(this, str));
    }
}
