package com.awesomedialog.blennersilva.awesomedialoglibrary;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AwesomeDialogBuilder.kt */
/* loaded from: classes.dex */
public abstract class AwesomeDialogBuilder<T> {
    @NotNull

    /* renamed from: a */
    public static final Companion f11156a = new Companion(null);

    /* renamed from: b */
    public Dialog f11157b;

    /* renamed from: c */
    public View f11158c;

    /* renamed from: d */
    public ImageView f11159d;

    /* renamed from: e */
    public TextView f11160e;

    /* renamed from: f */
    public TextView f11161f;

    /* renamed from: g */
    public RelativeLayout f11162g;
    @Nullable

    /* renamed from: h */
    public Context f11163h;

    /* compiled from: AwesomeDialogBuilder.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        /* renamed from: a */
        public final Drawable m33241a(@Nullable Context context, int i, int i2) {
            Drawable drawable;
            if (Build.VERSION.SDK_INT >= 21) {
                Intrinsics.m3934a(context);
                drawable = context.getDrawable(i);
            } else {
                Intrinsics.m3934a(context);
                drawable = context.getResources().getDrawable(i);
            }
            if (drawable != null) {
                drawable.setColorFilter(ContextCompat.m40149a(context, i2), PorterDuff.Mode.SRC_IN);
            }
            return drawable;
        }
    }

    public AwesomeDialogBuilder(@NotNull Context context) {
        Intrinsics.m3923c(context, "context");
        m33249a(new AlertDialog.Builder(context));
        this.f11163h = context;
    }

    @Nullable
    /* renamed from: a */
    public final Context m33252a() {
        return this.f11163h;
    }

    /* renamed from: b */
    public abstract int mo33222b();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final T m33245b(@NotNull CharSequence title) {
        Intrinsics.m3923c(title, "title");
        TextView textView = this.f11160e;
        if (textView != null) {
            textView.setText(title);
            return this;
        }
        Intrinsics.m3918f("tvTitle");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final T m33243c(int i) {
        Animation loadAnimation = AnimationUtils.loadAnimation(this.f11163h, C2800R.C2801anim.rubber_band);
        ImageView imageView = this.f11159d;
        if (imageView != null) {
            imageView.startAnimation(loadAnimation);
            ImageView imageView2 = this.f11159d;
            if (imageView2 != null) {
                imageView2.setImageResource(i);
                return this;
            }
            Intrinsics.m3918f("dialogIcon");
            throw null;
        }
        Intrinsics.m3918f("dialogIcon");
        throw null;
    }

    @Nullable
    /* renamed from: d */
    public final Dialog m33242d() {
        try {
            if (this.f11163h instanceof Activity) {
                Context context = this.f11163h;
                if (context == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
                } else if (!((Activity) context).isFinishing()) {
                    Dialog dialog = this.f11157b;
                    if (dialog != null) {
                        dialog.show();
                    } else {
                        Intrinsics.m3918f("dialog");
                        throw null;
                    }
                }
            } else {
                Dialog dialog2 = this.f11157b;
                if (dialog2 != null) {
                    dialog2.show();
                } else {
                    Intrinsics.m3918f("dialog");
                    throw null;
                }
            }
        } catch (Exception unused) {
            Log.e("[AwSDialog:showAlert]", "Erro ao exibir alert");
        }
        Dialog dialog3 = this.f11157b;
        if (dialog3 != null) {
            return dialog3;
        }
        Intrinsics.m3918f("dialog");
        throw null;
    }

    /* renamed from: a */
    public final void m33249a(@NotNull AlertDialog.Builder dialogBuilder) {
        Intrinsics.m3923c(dialogBuilder, "dialogBuilder");
        View inflate = LayoutInflater.from(dialogBuilder.getContext()).inflate(mo33222b(), (ViewGroup) null);
        Intrinsics.m3926b(inflate, "from(dialogBuilder.context).inflate(layout, null)");
        this.f11158c = inflate;
        View view = this.f11158c;
        if (view != null) {
            AlertDialog create = dialogBuilder.setView(view).create();
            Intrinsics.m3926b(create, "dialogBuilder.setView(dialogView).create()");
            this.f11157b = create;
            Dialog dialog = this.f11157b;
            if (dialog != null) {
                if (dialog.getWindow() != null) {
                    Dialog dialog2 = this.f11157b;
                    if (dialog2 != null) {
                        Window window = dialog2.getWindow();
                        Intrinsics.m3934a(window);
                        window.setBackgroundDrawable(new ColorDrawable(0));
                        Dialog dialog3 = this.f11157b;
                        if (dialog3 != null) {
                            Window window2 = dialog3.getWindow();
                            Intrinsics.m3934a(window2);
                            window2.requestFeature(1);
                        } else {
                            Intrinsics.m3918f("dialog");
                            throw null;
                        }
                    } else {
                        Intrinsics.m3918f("dialog");
                        throw null;
                    }
                }
                this.f11159d = (ImageView) m33251a(C2800R.C2804id.dialog_icon);
                this.f11160e = (TextView) m33251a(C2800R.C2804id.dialog_title);
                this.f11161f = (TextView) m33251a(C2800R.C2804id.dialog_message);
                TextView textView = this.f11161f;
                if (textView != null) {
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                    this.f11162g = (RelativeLayout) m33251a(C2800R.C2804id.colored_circle);
                    return;
                }
                Intrinsics.m3918f("tvMessage");
                throw null;
            }
            Intrinsics.m3918f("dialog");
            throw null;
        }
        Intrinsics.m3918f("dialogView");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final T m33246b(int i) {
        RelativeLayout relativeLayout = this.f11162g;
        if (relativeLayout != null) {
            Drawable background = relativeLayout.getBackground();
            Context context = this.f11163h;
            Intrinsics.m3934a(context);
            background.setColorFilter(ContextCompat.m40149a(context, i), PorterDuff.Mode.SRC_IN);
            return this;
        }
        Intrinsics.m3918f("coloredCircle");
        throw null;
    }

    @NotNull
    /* renamed from: c */
    public final Dialog m33244c() {
        Dialog dialog;
        try {
            dialog = this.f11157b;
        } catch (Exception unused) {
            Log.d("[AwSDialog : dismiss]", " Erro ao remover diálogo (%s)");
        }
        if (dialog != null) {
            dialog.dismiss();
            Dialog dialog2 = this.f11157b;
            if (dialog2 != null) {
                dialog2.dismiss();
                Dialog dialog3 = this.f11157b;
                if (dialog3 != null) {
                    return dialog3;
                }
                Intrinsics.m3918f("dialog");
                throw null;
            }
            Intrinsics.m3918f("dialog");
            throw null;
        }
        Intrinsics.m3918f("dialog");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final T m33248a(@NotNull CharSequence message) {
        Intrinsics.m3923c(message, "message");
        TextView textView = this.f11161f;
        if (textView != null) {
            textView.setText(message);
            return this;
        }
        Intrinsics.m3918f("tvMessage");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final T m33250a(int i, int i2) {
        Animation loadAnimation = AnimationUtils.loadAnimation(this.f11163h, C2800R.C2801anim.rubber_band);
        ImageView imageView = this.f11159d;
        if (imageView != null) {
            imageView.startAnimation(loadAnimation);
            ImageView imageView2 = this.f11159d;
            if (imageView2 != null) {
                imageView2.setImageDrawable(f11156a.m33241a(this.f11163h, i, i2));
                return this;
            }
            Intrinsics.m3918f("dialogIcon");
            throw null;
        }
        Intrinsics.m3918f("dialogIcon");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final T m33247a(boolean z) {
        Dialog dialog = this.f11157b;
        if (dialog != null) {
            dialog.setCancelable(z);
            return this;
        }
        Intrinsics.m3918f("dialog");
        throw null;
    }

    @NotNull
    /* renamed from: a */
    public final <ViewClass extends View> ViewClass m33251a(int i) {
        View view = this.f11158c;
        if (view != null) {
            ViewClass viewclass = (ViewClass) view.findViewById(i);
            if (viewclass != null) {
                return viewclass;
            }
            throw new NullPointerException("null cannot be cast to non-null type ViewClass of com.awesomedialog.blennersilva.awesomedialoglibrary.AwesomeDialogBuilder.findView");
        }
        Intrinsics.m3918f("dialogView");
        throw null;
    }
}
