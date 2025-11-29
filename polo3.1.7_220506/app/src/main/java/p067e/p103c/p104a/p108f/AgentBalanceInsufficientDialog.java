package p067e.p103c.p104a.p108f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.blmvl.blvl.activity.PromoteEarnActivity;
import p067e.p130f.p131a.p132a.AbsDialog;
import p067e.p130f.p131a.p135d.WordUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.f.y */
/* loaded from: classes.dex */
public class AgentBalanceInsufficientDialog extends AbsDialog {

    /* renamed from: b */
    public TextView f12907b;

    /* renamed from: c */
    public TextView f12908c;

    /* renamed from: d */
    public String f12909d;

    /* renamed from: e */
    public TextView f12910e;

    public AgentBalanceInsufficientDialog(@NonNull Context context, String str) {
        this(context, (int) R.style.CustomDialogWithBg);
        this.f12909d = str;
    }

    /* renamed from: a */
    public /* synthetic */ void m9810a(View view) {
        dismiss();
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public void mo9243b(Window window) {
        m9808c(window);
        this.f12907b.setText(WordUtil.m9084a(this.f12909d));
    }

    /* renamed from: c */
    public final void m9808c(Window window) {
        this.f12907b = (TextView) window.findViewById(R.id.tv_content);
        this.f12908c = (TextView) window.findViewById(R.id.btn_know);
        this.f12908c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AgentBalanceInsufficientDialog.this.m9810a(view);
            }
        });
        this.f12910e = (TextView) window.findViewById(R.id.btn_go_promote);
        this.f12910e.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AgentBalanceInsufficientDialog.this.m9809b(view);
            }
        });
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: d */
    public int mo9241d() {
        return R.layout.dialog_agent_balance_insufficient;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: e */
    public int mo9240e() {
        return -2;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: f */
    public int mo9239f() {
        return -1;
    }

    public AgentBalanceInsufficientDialog(@NonNull Context context, int i) {
        super(context, i);
    }

    /* renamed from: b */
    public /* synthetic */ void m9809b(View view) {
        dismiss();
        PromoteEarnActivity.m20970a(getContext());
    }
}
