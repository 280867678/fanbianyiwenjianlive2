package com.awesomedialog.blennersilva.awesomedialoglibrary;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.awesomedialog.blennersilva.awesomedialoglibrary.AwesomeInfoDialog;
import com.awesomedialog.blennersilva.awesomedialoglibrary.interfaces.Closure;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AwesomeInfoDialog.kt */
/* loaded from: classes.dex */
public final class AwesomeInfoDialog extends AwesomeDialogBuilder<AwesomeInfoDialog> {
    @NotNull

    /* renamed from: i */
    public static final FUCK f11164i = new FUCK(null);
    @NotNull

    /* renamed from: j */
    public RelativeLayout f11165j = (RelativeLayout) m33251a(C2800R.C2804id.dialog_body);
    @Nullable

    /* renamed from: k */
    public Button f11166k = (Button) m33251a(C2800R.C2804id.btDialogYes);
    @Nullable

    /* renamed from: l */
    public Button f11167l = (Button) m33251a(C2800R.C2804id.btDialogNo);
    @Nullable

    /* renamed from: m */
    public Button f11168m = (Button) m33251a(C2800R.C2804id.btDialogNeutral);
    @Nullable

    /* renamed from: n */
    public View f11169n = m33251a(C2800R.C2804id.yes_no_place_holder);

    /* compiled from: AwesomeInfoDialog.kt */
    /* loaded from: classes.dex */
    public static final class FUCK {
        public FUCK() {
        }

        public /* synthetic */ FUCK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m33227a() {
            return "9UvbbN/JMmXtXXtdLLZZrBuDMRWzWLS6prbApFg3k9Ili3G3z1AVjmu/ez17DL1M+zsqUh6/12bGhkUfR5+6qYkZOEy60ITlDT";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwesomeInfoDialog(@NotNull Context context) {
        super(context);
        Intrinsics.m3923c(context, "context");
        m33246b(C2800R.C2802color.dialogInfoBackgroundColor);
        m33250a(C2800R.C2803drawable.ic_dialog_info, C2800R.C2802color.white);
        m33228f(C2800R.C2802color.dialogInfoBackgroundColor);
        m33231d(C2800R.C2802color.dialogInfoBackgroundColor);
        m33229e(C2800R.C2802color.dialogInfoBackgroundColor);
        m33247a(true);
    }

    /* renamed from: a */
    public static final void m33239a(Closure closure, View view) {
        if (closure != null) {
            closure.mo9084a();
        }
    }

    @Override // com.awesomedialog.blennersilva.awesomedialoglibrary.AwesomeDialogBuilder
    /* renamed from: b */
    public int mo33222b() {
        return C2800R.C2805layout.dialog_info;
    }

    @NotNull
    /* renamed from: c */
    public final AwesomeInfoDialog m33232c(@Nullable final Closure closure) {
        Button button = this.f11166k;
        Intrinsics.m3934a(button);
        button.setOnClickListener(new View.OnClickListener() { // from class: c.a.a.a.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AwesomeInfoDialog.m33234b(Closure.this, this, view);
            }
        });
        return this;
    }

    @NotNull
    /* renamed from: d */
    public final AwesomeInfoDialog m33230d(@Nullable final Closure closure) {
        Button button = this.f11166k;
        Intrinsics.m3934a(button);
        button.setOnClickListener(new View.OnClickListener() { // from class: c.a.a.a.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AwesomeInfoDialog.m33235b(Closure.this, view);
            }
        });
        return this;
    }

    @NotNull
    /* renamed from: e */
    public final AwesomeInfoDialog m33229e(int i) {
        Button button = this.f11168m;
        if (button != null) {
            Intrinsics.m3934a(button);
            Drawable background = button.getBackground();
            Context a = m33252a();
            Intrinsics.m3934a(a);
            background.setColorFilter(ContextCompat.m40149a(a, i), PorterDuff.Mode.SRC_IN);
        }
        return this;
    }

    @NotNull
    /* renamed from: f */
    public final AwesomeInfoDialog m33228f(int i) {
        Button button = this.f11166k;
        if (button != null) {
            Intrinsics.m3934a(button);
            Drawable background = button.getBackground();
            Context a = m33252a();
            Intrinsics.m3934a(a);
            background.setColorFilter(ContextCompat.m40149a(a, i), PorterDuff.Mode.SRC_IN);
        }
        return this;
    }

    /* renamed from: b */
    public static final void m33234b(Closure closure, AwesomeInfoDialog this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        if (closure != null) {
            closure.mo9084a();
        }
        this$0.m33244c();
    }

    @NotNull
    /* renamed from: a */
    public final AwesomeInfoDialog m33240a(@Nullable final Closure closure) {
        Button button = this.f11167l;
        Intrinsics.m3934a(button);
        button.setOnClickListener(new View.OnClickListener() { // from class: c.a.a.a.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AwesomeInfoDialog.m33238a(Closure.this, this, view);
            }
        });
        return this;
    }

    @NotNull
    /* renamed from: d */
    public final AwesomeInfoDialog m33231d(int i) {
        Button button = this.f11167l;
        if (button != null) {
            Intrinsics.m3934a(button);
            Drawable background = button.getBackground();
            Context a = m33252a();
            Intrinsics.m3934a(a);
            background.setColorFilter(ContextCompat.m40149a(a, i), PorterDuff.Mode.SRC_IN);
        }
        return this;
    }

    /* renamed from: a */
    public static final void m33238a(Closure closure, AwesomeInfoDialog this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        if (closure != null) {
            closure.mo9084a();
        }
        this$0.m33244c();
    }

    /* renamed from: b */
    public static final void m33235b(Closure closure, View view) {
        if (closure != null) {
            closure.mo9084a();
        }
    }

    @NotNull
    /* renamed from: a */
    public final AwesomeInfoDialog m33237a(@NotNull String text) {
        Intrinsics.m3923c(text, "text");
        Button button = this.f11167l;
        if (button != null) {
            Intrinsics.m3934a(button);
            button.setText(text);
            Button button2 = this.f11167l;
            Intrinsics.m3934a(button2);
            button2.setVisibility(0);
        }
        View view = this.f11169n;
        if (view != null) {
            view.setVisibility(0);
        }
        return this;
    }

    @NotNull
    /* renamed from: b */
    public final AwesomeInfoDialog m33236b(@Nullable final Closure closure) {
        Button button = this.f11167l;
        Intrinsics.m3934a(button);
        button.setOnClickListener(new View.OnClickListener() { // from class: c.a.a.a.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AwesomeInfoDialog.m33239a(Closure.this, view);
            }
        });
        return this;
    }

    @NotNull
    /* renamed from: b */
    public final AwesomeInfoDialog m33233b(@NotNull String text) {
        Intrinsics.m3923c(text, "text");
        Button button = this.f11166k;
        if (button != null) {
            Intrinsics.m3934a(button);
            button.setText(text);
            Button button2 = this.f11166k;
            Intrinsics.m3934a(button2);
            button2.setVisibility(0);
        }
        View view = this.f11169n;
        if (view != null) {
            view.setVisibility(8);
        }
        return this;
    }
}
