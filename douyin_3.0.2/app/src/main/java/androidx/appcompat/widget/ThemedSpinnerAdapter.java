package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.widget.SpinnerAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.ContextThemeWrapper;

/* renamed from: androidx.appcompat.widget.ab */
/* loaded from: classes.dex */
public interface ThemedSpinnerAdapter extends SpinnerAdapter {
    @Nullable
    /* renamed from: a */
    Resources.Theme m37806a();

    /* renamed from: a */
    void m37805a(@Nullable Resources.Theme theme);

    /* compiled from: ThemedSpinnerAdapter.java */
    /* renamed from: androidx.appcompat.widget.ab$a */
    /* loaded from: classes.dex */
    public static final class C0238a {

        /* renamed from: a */
        private final Context f1462a;

        /* renamed from: b */
        private final LayoutInflater f1463b;

        /* renamed from: c */
        private LayoutInflater f1464c;

        public C0238a(@NonNull Context context) {
            this.f1462a = context;
            this.f1463b = LayoutInflater.from(context);
        }

        /* renamed from: a */
        public void m37803a(@Nullable Resources.Theme theme) {
            if (theme == null) {
                this.f1464c = null;
            } else if (theme == this.f1462a.getTheme()) {
                this.f1464c = this.f1463b;
            } else {
                this.f1464c = LayoutInflater.from(new ContextThemeWrapper(this.f1462a, theme));
            }
        }

        @Nullable
        /* renamed from: a */
        public Resources.Theme m37804a() {
            LayoutInflater layoutInflater = this.f1464c;
            if (layoutInflater == null) {
                return null;
            }
            return layoutInflater.getContext().getTheme();
        }

        @NonNull
        /* renamed from: b */
        public LayoutInflater m37802b() {
            LayoutInflater layoutInflater = this.f1464c;
            return layoutInflater != null ? layoutInflater : this.f1463b;
        }
    }
}
