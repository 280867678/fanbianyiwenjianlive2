package p067e.p103c.p104a.p108f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.blmvl.blvl.activity.HelpCenterActivity;
import me.pzyhe.gdlrup.R;
import p067e.p130f.p131a.p132a.AbsDialog;
import p067e.p130f.p131a.p135d.WordUtil;

/* renamed from: e.c.a.f.e0 */
/* loaded from: classes.dex */
public class GameRechargeConfirmDialog extends AbsDialog {

    /* renamed from: b */
    public TextView f12756b;

    /* renamed from: c */
    public TextView f12757c;

    /* renamed from: d */
    public TextView f12758d;

    /* renamed from: e */
    public String f12759e;

    public GameRechargeConfirmDialog(@NonNull Context context, String str) {
        this(context, (int) R.style.CustomDialogWithBg);
        this.f12759e = str;
    }

    /* renamed from: a */
    public /* synthetic */ void m9925a(View view) {
        dismiss();
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public void mo9243b(Window window) {
        m9923c(window);
        this.f12756b.setText(WordUtil.m9084a(this.f12759e));
    }

    /* renamed from: c */
    public final void m9923c(Window window) {
        this.f12756b = (TextView) window.findViewById(R.id.tv_content);
        this.f12757c = (TextView) window.findViewById(R.id.btn_know);
        this.f12758d = (TextView) window.findViewById(R.id.btn_contact);
        this.f12757c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameRechargeConfirmDialog.this.m9925a(view);
            }
        });
        this.f12758d.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameRechargeConfirmDialog.this.m9924b(view);
            }
        });
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: d */
    public int mo9241d() {
        return R.layout.dialog_game_recharge_confirm;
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

    public GameRechargeConfirmDialog(@NonNull Context context, int i) {
        super(context, i);
    }

    /* renamed from: b */
    public /* synthetic */ void m9924b(View view) {
        HelpCenterActivity.m21108a(getContext());
        dismiss();
    }
}
