package e.c.a.f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.blmvl.blvl.activity.HelpCenterActivity;
import e.f.a.a.a;
import e.f.a.d.q0;
import me.pzyhe.gdlrup.R;

/* compiled from: GameRechargeConfirmDialog.java */
/* loaded from: classes.dex */
public class e0 extends a {

    /* renamed from: b  reason: collision with root package name */
    public TextView f8342b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f8343c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f8344d;

    /* renamed from: e  reason: collision with root package name */
    public String f8345e;

    public e0(@NonNull Context context, String str) {
        this(context, (int) R.style.CustomDialogWithBg);
        this.f8345e = str;
    }

    public /* synthetic */ void a(View view) {
        dismiss();
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        c(window);
        this.f8342b.setText(q0.a(this.f8345e));
    }

    public final void c(Window window) {
        this.f8342b = (TextView) window.findViewById(R.id.tv_content);
        this.f8343c = (TextView) window.findViewById(R.id.btn_know);
        this.f8344d = (TextView) window.findViewById(R.id.btn_contact);
        this.f8343c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e0.this.a(view);
            }
        });
        this.f8344d.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e0.this.b(view);
            }
        });
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_game_recharge_confirm;
    }

    @Override // e.f.a.a.a
    public int e() {
        return -2;
    }

    @Override // e.f.a.a.a
    public int f() {
        return -1;
    }

    public e0(@NonNull Context context, int i2) {
        super(context, i2);
    }

    public /* synthetic */ void b(View view) {
        HelpCenterActivity.a(getContext());
        dismiss();
    }
}
