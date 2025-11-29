package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.widget.SpinnerAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.c.d;

/* compiled from: ThemedSpinnerAdapter.java */
/* loaded from: classes.dex */
public interface b0 extends SpinnerAdapter {
    @Nullable
    Resources.Theme getDropDownViewTheme();

    void setDropDownViewTheme(@Nullable Resources.Theme theme);

    /* compiled from: ThemedSpinnerAdapter.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Context f208a;

        /* renamed from: b  reason: collision with root package name */
        private final LayoutInflater f209b;

        /* renamed from: c  reason: collision with root package name */
        private LayoutInflater f210c;

        public a(@NonNull Context context) {
            this.f208a = context;
            this.f209b = LayoutInflater.from(context);
        }

        public void a(@Nullable Resources.Theme theme) {
            if (theme == null) {
                this.f210c = null;
            } else if (theme == this.f208a.getTheme()) {
                this.f210c = this.f209b;
            } else {
                this.f210c = LayoutInflater.from(new d(this.f208a, theme));
            }
        }

        @Nullable
        public Resources.Theme b() {
            LayoutInflater layoutInflater = this.f210c;
            if (layoutInflater == null) {
                return null;
            }
            return layoutInflater.getContext().getTheme();
        }

        @NonNull
        public LayoutInflater a() {
            LayoutInflater layoutInflater = this.f210c;
            return layoutInflater != null ? layoutInflater : this.f209b;
        }
    }
}
