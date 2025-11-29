package com.zhihu.matisse;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.AbstractC0221aq;
import android.support.p019v4.app.Fragment;
import com.zhihu.matisse.internal.entity.C17399a;
import com.zhihu.matisse.internal.entity.C17402c;
import com.zhihu.matisse.internal.p456ui.adapter.AlbumMediaAdapter;
import com.zhihu.matisse.internal.p456ui.widget.CropImageView;
import com.zhihu.matisse.p452b.AbstractC17382a;
import com.zhihu.matisse.p454c.AbstractC17386a;
import com.zhihu.matisse.p457ui.MatisseActivity;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Set;

/* renamed from: com.zhihu.matisse.c */
/* loaded from: classes5.dex */
public final class C17384c {

    /* renamed from: a */
    private final C17381b f55211a;

    /* renamed from: b */
    private final C17402c f55212b = C17402c.m18419b();

    @AbstractC0213ak(m72228b = 18)
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.zhihu.matisse.c$a */
    /* loaded from: classes3.dex */
    @interface AbstractC17385a {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C17384c(C17381b bVar, @AbstractC0208af Set<MimeType> set, boolean z) {
        this.f55211a = bVar;
        C17402c cVar = this.f55212b;
        cVar.f55253a = set;
        cVar.f55254b = z;
        cVar.f55257e = -1;
    }

    /* renamed from: a */
    public C17384c m18519a(boolean z) {
        this.f55212b.f55255c = z;
        return this;
    }

    /* renamed from: a */
    public C17384c m18528a(@AbstractC0221aq int i) {
        this.f55212b.f55256d = i;
        return this;
    }

    /* renamed from: b */
    public C17384c m18517b(boolean z) {
        this.f55212b.f55258f = z;
        return this;
    }

    /* renamed from: b */
    public C17384c m18518b(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("maxSelectable must be greater than or equal to one");
        } else if (this.f55212b.f55260h > 0 || this.f55212b.f55261i > 0) {
            throw new IllegalStateException("already set maxImageSelectable and maxVideoSelectable");
        } else {
            this.f55212b.f55259g = i;
            return this;
        }
    }

    /* renamed from: a */
    public C17384c m18527a(int i, int i2) {
        if (i < 1 || i2 < 1) {
            throw new IllegalArgumentException("max selectable must be greater than or equal to one");
        }
        C17402c cVar = this.f55212b;
        cVar.f55259g = -1;
        cVar.f55260h = i;
        cVar.f55261i = i2;
        return this;
    }

    /* renamed from: a */
    public C17384c m18524a(@AbstractC0208af AbstractC17386a aVar) {
        if (this.f55212b.f55262j == null) {
            this.f55212b.f55262j = new ArrayList();
        }
        if (aVar != null) {
            this.f55212b.f55262j.add(aVar);
            return this;
        }
        throw new IllegalArgumentException("filter cannot be null");
    }

    /* renamed from: c */
    public C17384c m18515c(boolean z) {
        this.f55212b.f55263k = z;
        return this;
    }

    /* renamed from: a */
    public C17384c m18523a(C17399a aVar) {
        this.f55212b.f55264l = aVar;
        return this;
    }

    /* renamed from: c */
    public C17384c m18516c(int i) {
        this.f55212b.f55257e = i;
        return this;
    }

    /* renamed from: d */
    public C17384c m18514d(int i) {
        if (i >= 1) {
            this.f55212b.f55265m = i;
            return this;
        }
        throw new IllegalArgumentException("spanCount cannot be less than 1");
    }

    /* renamed from: e */
    public C17384c m18512e(int i) {
        this.f55212b.f55266n = i;
        return this;
    }

    /* renamed from: a */
    public C17384c m18529a(float f) {
        if (f <= 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("Thumbnail scale must be between (0.0, 1.0]");
        }
        this.f55212b.f55267o = f;
        return this;
    }

    /* renamed from: a */
    public C17384c m18525a(AbstractC17382a aVar) {
        this.f55212b.f55268p = aVar;
        return this;
    }

    /* renamed from: a */
    public C17384c m18526a(Bundle bundle) {
        this.f55212b.f55269q = bundle;
        return this;
    }

    /* renamed from: d */
    public C17384c m18513d(boolean z) {
        this.f55212b.f55272t = z;
        return this;
    }

    /* renamed from: e */
    public C17384c m18511e(boolean z) {
        this.f55212b.f55273u = z;
        return this;
    }

    /* renamed from: f */
    public C17384c m18510f(int i) {
        this.f55212b.f55274v = i;
        return this;
    }

    /* renamed from: g */
    public C17384c m18509g(int i) {
        this.f55212b.f55275w = i;
        return this;
    }

    /* renamed from: h */
    public C17384c m18508h(int i) {
        this.f55212b.f55276x = i;
        return this;
    }

    /* renamed from: i */
    public C17384c m18507i(int i) {
        this.f55212b.f55277y = i;
        return this;
    }

    /* renamed from: a */
    public C17384c m18521a(CropImageView.Style style) {
        this.f55212b.f55278z = style;
        return this;
    }

    /* renamed from: a */
    public C17384c m18520a(File file) {
        this.f55212b.f55252A = file;
        return this;
    }

    /* renamed from: a */
    public C17384c m18522a(AlbumMediaAdapter.AbstractC17416e eVar) {
        this.f55212b.f55271s = eVar;
        return this;
    }

    /* renamed from: j */
    public void m18506j(int i) {
        this.f55212b.f55270r = i;
        Activity a = this.f55211a.m18543a();
        if (a != null) {
            Intent intent = new Intent(a, MatisseActivity.class);
            if (this.f55212b.f55269q != null) {
                intent.putExtra(MatisseActivity.f55464c, this.f55212b.f55269q);
            }
            Fragment b = this.f55211a.m18537b();
            if (b != null) {
                b.startActivityForResult(intent, i);
            } else {
                a.startActivityForResult(intent, i);
            }
        }
    }
}
