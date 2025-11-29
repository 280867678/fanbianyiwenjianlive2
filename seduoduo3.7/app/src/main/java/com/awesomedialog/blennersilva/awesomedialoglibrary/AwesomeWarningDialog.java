package com.awesomedialog.blennersilva.awesomedialoglibrary;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.awesomedialog.blennersilva.awesomedialoglibrary.AwesomeWarningDialog;
import com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AwesomeWarningDialog.kt */
/* loaded from: classes.dex */
public final class AwesomeWarningDialog extends AwesomeDialogBuilder<AwesomeWarningDialog> {
    @NotNull

    /* renamed from: i */
    public Button f11172i = (Button) m33251a(C2800R.C2804id.btDialogOk);
    @NotNull

    /* renamed from: j */
    public RelativeLayout f11173j = (RelativeLayout) m33251a(C2800R.C2804id.dialog_body);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwesomeWarningDialog(@NotNull Context context) {
        super(context);
        Intrinsics.m3923c(context, "context");
        m33246b(C2800R.C2802color.dialogWarningBackgroundColor);
        m33250a(C2800R.C2803drawable.ic_dialog_warning, C2800R.C2802color.black);
        m33221d(C2800R.C2802color.dialogWarningBackgroundColor);
        m33247a(true);
    }

    @NotNull
    /* renamed from: a */
    public final AwesomeWarningDialog m33225a(@Nullable final Closure closure) {
        this.f11172i.setOnClickListener(new View.OnClickListener() { // from class: c.a.a.a.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AwesomeWarningDialog.m33224a(Closure.this, view);
            }
        });
        return this;
    }

    @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.AwesomeDialogBuilder
    /* renamed from: b */
    public int mo33222b() {
        return C2800R.C2805layout.dialog_warning;
    }

    @NotNull
    /* renamed from: d */
    public final AwesomeWarningDialog m33221d(int i) {
        Drawable background = this.f11172i.getBackground();
        if (background != null) {
            Context a = m33252a();
            Intrinsics.m3934a(a);
            background.setColorFilter(ContextCompat.m40149a(a, i), PorterDuff.Mode.SRC_IN);
        }
        return this;
    }

    /* renamed from: a */
    public static final void m33224a(Closure closure, View view) {
        if (closure != null) {
            closure.mo9084a();
        }
    }

    @NotNull
    /* renamed from: a */
    public final AwesomeWarningDialog m33223a(@NotNull String text) {
        Intrinsics.m3923c(text, "text");
        this.f11172i.setText(text);
        this.f11172i.setVisibility(0);
        return this;
    }
}
