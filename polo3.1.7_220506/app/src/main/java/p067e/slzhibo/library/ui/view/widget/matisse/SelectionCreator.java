package p067e.slzhibo.library.ui.view.widget.matisse;

import android.app.Activity;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.p001v4.app.Fragment;
import com.slzhibo.library.ui.view.widget.matisse.MimeType;
import com.slzhibo.library.ui.view.widget.matisse.p022ui.MatisseActivity;
import java.util.Set;
import p067e.slzhibo.library.ui.view.widget.matisse.engine.ImageEngine;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;

/* renamed from: e.t.a.h.f.k.w.b */
/* loaded from: classes2.dex */
public final class SelectionCreator {

    /* renamed from: a */
    public final Matisse f19698a;

    /* renamed from: b */
    public final SelectionSpec f19699b = SelectionSpec.m2025f();

    public SelectionCreator(Matisse aVar, @NonNull Set<MimeType> set, boolean z) {
        this.f19698a = aVar;
        SelectionSpec cVar = this.f19699b;
        cVar.f19706a = set;
        cVar.f19707b = z;
        cVar.f19710e = -1;
    }

    /* renamed from: a */
    public SelectionCreator m2038a(boolean z) {
        this.f19699b.f19716k = z;
        return this;
    }

    /* renamed from: b */
    public SelectionCreator m2037b(boolean z) {
        this.f19699b.f19708c = z;
        return this;
    }

    /* renamed from: a */
    public SelectionCreator m2041a(float f) {
        if (f <= 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("Thumbnail scale must be between (0.0, 1.0]");
        }
        this.f19699b.f19720o = f;
        return this;
    }

    /* renamed from: a */
    public SelectionCreator m2039a(ImageEngine aVar) {
        this.f19699b.f19721p = aVar;
        return this;
    }

    /* renamed from: a */
    public void m2040a(int i) {
        Activity a = this.f19698a.m2048a();
        if (a != null) {
            Intent intent = new Intent(a, MatisseActivity.class);
            Fragment b = this.f19698a.m2043b();
            if (b != null) {
                b.startActivityForResult(intent, i);
            } else {
                a.startActivityForResult(intent, i);
            }
        }
    }
}
