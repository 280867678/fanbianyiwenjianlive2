package com.zhihu.matisse.internal.entity;

import android.os.Bundle;
import android.support.annotation.AbstractC0221aq;
import com.zhihu.matisse.C17369R;
import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.internal.p456ui.adapter.AlbumMediaAdapter;
import com.zhihu.matisse.internal.p456ui.widget.CropImageView;
import com.zhihu.matisse.p452b.AbstractC17382a;
import com.zhihu.matisse.p452b.p453a.C17383a;
import com.zhihu.matisse.p454c.AbstractC17386a;
import java.io.File;
import java.util.List;
import java.util.Set;

/* renamed from: com.zhihu.matisse.internal.entity.c */
/* loaded from: classes5.dex */
public final class C17402c {

    /* renamed from: A */
    public File f55252A;

    /* renamed from: a */
    public Set<MimeType> f55253a;

    /* renamed from: b */
    public boolean f55254b;

    /* renamed from: c */
    public boolean f55255c;
    @AbstractC0221aq

    /* renamed from: d */
    public int f55256d;

    /* renamed from: e */
    public int f55257e;

    /* renamed from: f */
    public boolean f55258f;

    /* renamed from: g */
    public int f55259g;

    /* renamed from: h */
    public int f55260h;

    /* renamed from: i */
    public int f55261i;

    /* renamed from: j */
    public List<AbstractC17386a> f55262j;

    /* renamed from: k */
    public boolean f55263k;

    /* renamed from: l */
    public C17399a f55264l;

    /* renamed from: m */
    public int f55265m;

    /* renamed from: n */
    public int f55266n;

    /* renamed from: o */
    public float f55267o;

    /* renamed from: p */
    public AbstractC17382a f55268p;

    /* renamed from: q */
    public Bundle f55269q;

    /* renamed from: r */
    public int f55270r;

    /* renamed from: s */
    public AlbumMediaAdapter.AbstractC17416e f55271s;

    /* renamed from: t */
    public boolean f55272t;

    /* renamed from: u */
    public boolean f55273u;

    /* renamed from: v */
    public int f55274v;

    /* renamed from: w */
    public int f55275w;

    /* renamed from: x */
    public int f55276x;

    /* renamed from: y */
    public int f55277y;

    /* renamed from: z */
    public CropImageView.Style f55278z;

    private C17402c() {
    }

    /* renamed from: a */
    public static C17402c m18420a() {
        return C17404a.f55279a;
    }

    /* renamed from: b */
    public static C17402c m18419b() {
        C17402c a = m18420a();
        a.m18414g();
        return a;
    }

    /* renamed from: g */
    private void m18414g() {
        this.f55253a = null;
        this.f55254b = true;
        this.f55255c = false;
        this.f55256d = C17369R.style.Matisse_Zhihu;
        this.f55257e = 0;
        this.f55258f = false;
        this.f55259g = 1;
        this.f55260h = 0;
        this.f55261i = 0;
        this.f55262j = null;
        this.f55263k = false;
        this.f55264l = null;
        this.f55265m = 3;
        this.f55266n = 0;
        this.f55267o = 0.5f;
        this.f55268p = new C17383a();
        this.f55272t = true;
        this.f55273u = false;
        this.f55274v = 300;
        this.f55275w = 300;
        this.f55276x = 0;
        this.f55277y = 0;
        this.f55278z = CropImageView.Style.RECTANGLE;
    }

    /* renamed from: c */
    public boolean m18418c() {
        if (!this.f55258f) {
            if (this.f55259g == 1) {
                return true;
            }
            if (this.f55260h == 1 && this.f55261i == 1) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public boolean m18417d() {
        return this.f55257e != -1;
    }

    /* renamed from: e */
    public boolean m18416e() {
        return this.f55255c && MimeType.ofImage().containsAll(this.f55253a);
    }

    /* renamed from: f */
    public boolean m18415f() {
        return this.f55255c && MimeType.ofVideo().containsAll(this.f55253a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.zhihu.matisse.internal.entity.c$a */
    /* loaded from: classes5.dex */
    public static final class C17404a {

        /* renamed from: a */
        private static final C17402c f55279a = new C17402c();

        private C17404a() {
        }
    }
}
