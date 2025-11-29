package e.c.a.f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.blmvl.blvl.activity.PromoteEarnActivity;
import e.f.a.a.a;
import e.f.a.d.q0;
import me.pzyhe.gdlrup.R;

/* compiled from: AgentBalanceInsufficientDialog.java */
/* loaded from: classes.dex */
public class y extends a {

    /* renamed from: b  reason: collision with root package name */
    public TextView f8467b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f8468c;

    /* renamed from: d  reason: collision with root package name */
    public String f8469d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f8470e;

    public y(@NonNull Context context, String str) {
        this(context, (int) R.style.CustomDialogWithBg);
        this.f8469d = str;
    }

    public /* synthetic */ void a(View view) {
        dismiss();
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        c(window);
        this.f8467b.setText(q0.a(this.f8469d));
    }

    public final void c(Window window) {
        this.f8467b = (TextView) window.findViewById(R.id.tv_content);
        this.f8468c = (TextView) window.findViewById(R.id.btn_know);
        this.f8468c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                y.this.a(view);
            }
        });
        this.f8470e = (TextView) window.findViewById(R.id.btn_go_promote);
        this.f8470e.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                y.this.b(view);
            }
        });
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_agent_balance_insufficient;
    }

    @Override // e.f.a.a.a
    public int e() {
        return -2;
    }

    @Override // e.f.a.a.a
    public int f() {
        return -1;
    }

    public y(@NonNull Context context, int i2) {
        super(context, i2);
    }

    public /* synthetic */ void b(View view) {
        dismiss();
        PromoteEarnActivity.a(getContext());
    }
}
