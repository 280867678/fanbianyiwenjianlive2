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
    Resources.Theme m42727a();

    /* renamed from: a */
    void m42726a(@Nullable Resources.Theme theme);

    /* compiled from: ThemedSpinnerAdapter.java */
    /* renamed from: androidx.appcompat.widget.ab$a */
    /* loaded from: classes.dex */
    public static final class C0242a {

        /* renamed from: a */
        private final Context f1456a;

        /* renamed from: b */
        private final LayoutInflater f1457b;

        /* renamed from: c */
        private LayoutInflater f1458c;

        public C0242a(@NonNull Context context) {
            this.f1456a = context;
            this.f1457b = LayoutInflater.from(context);
        }

        /* renamed from: a */
        public void m42724a(@Nullable Resources.Theme theme) {
            if (theme == null) {
                this.f1458c = null;
            } else if (theme == this.f1456a.getTheme()) {
                this.f1458c = this.f1457b;
            } else {
                this.f1458c = LayoutInflater.from(new ContextThemeWrapper(this.f1456a, theme));
            }
        }

        @Nullable
        /* renamed from: a */
        public Resources.Theme m42725a() {
            LayoutInflater layoutInflater = this.f1458c;
            if (layoutInflater == null) {
                return null;
            }
            return layoutInflater.getContext().getTheme();
        }

        @NonNull
        /* renamed from: b */
        public LayoutInflater m42723b() {
            LayoutInflater layoutInflater = this.f1458c;
            return layoutInflater != null ? layoutInflater : this.f1457b;
        }
    }
}
