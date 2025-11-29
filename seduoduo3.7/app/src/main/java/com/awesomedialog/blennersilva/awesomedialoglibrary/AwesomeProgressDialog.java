package com.awesomedialog.blennersilva.awesomedialoglibrary;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AwesomeProgressDialog.kt */
/* loaded from: classes.dex */
public final class AwesomeProgressDialog extends AwesomeDialogBuilder<AwesomeProgressDialog> {
    @NotNull

    /* renamed from: i */
    public ProgressBar f11170i = (ProgressBar) m33251a(C2800R.C2804id.dialog_progress_bar);
    @NotNull

    /* renamed from: j */
    public RelativeLayout f11171j = (RelativeLayout) m33251a(C2800R.C2804id.dialog_body);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwesomeProgressDialog(@NotNull Context context) {
        super(context);
        Intrinsics.m3923c(context, "context");
        m33246b(C2800R.C2802color.dialogProgressBackgroundColor);
        m33226d(C2800R.C2802color.white);
    }

    @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.AwesomeDialogBuilder
    /* renamed from: b */
    public int mo33222b() {
        return C2800R.C2805layout.dialog_progress;
    }

    @NotNull
    /* renamed from: d */
    public final AwesomeProgressDialog m33226d(int i) {
        Drawable indeterminateDrawable = this.f11170i.getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            Context a = m33252a();
            Intrinsics.m3934a(a);
            indeterminateDrawable.setColorFilter(ContextCompat.m40149a(a, i), PorterDuff.Mode.SRC_IN);
        }
        return this;
    }
}
