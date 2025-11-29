package e.t.a.h.f.k.w;

import android.app.Activity;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.v4.app.Fragment;
import com.slzhibo.library.ui.view.widget.matisse.MimeType;
import com.slzhibo.library.ui.view.widget.matisse.ui.MatisseActivity;
import e.t.a.h.f.k.w.c.a;
import e.t.a.h.f.k.w.e.a.c;
import java.util.Set;

/* compiled from: SelectionCreator.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final a f13630a;

    /* renamed from: b  reason: collision with root package name */
    public final c f13631b = c.f();

    public b(a aVar, @NonNull Set<MimeType> set, boolean z) {
        this.f13630a = aVar;
        c cVar = this.f13631b;
        cVar.f13638a = set;
        cVar.f13639b = z;
        cVar.f13642e = -1;
    }

    public b a(boolean z) {
        this.f13631b.k = z;
        return this;
    }

    public b b(boolean z) {
        this.f13631b.f13640c = z;
        return this;
    }

    public b a(float f2) {
        if (f2 <= 0.0f || f2 > 1.0f) {
            throw new IllegalArgumentException("Thumbnail scale must be between (0.0, 1.0]");
        }
        this.f13631b.o = f2;
        return this;
    }

    public b a(a aVar) {
        this.f13631b.p = aVar;
        return this;
    }

    public void a(int i2) {
        Activity a2 = this.f13630a.a();
        if (a2 != null) {
            Intent intent = new Intent(a2, MatisseActivity.class);
            Fragment b2 = this.f13630a.b();
            if (b2 != null) {
                b2.startActivityForResult(intent, i2);
            } else {
                a2.startActivityForResult(intent, i2);
            }
        }
    }
}
