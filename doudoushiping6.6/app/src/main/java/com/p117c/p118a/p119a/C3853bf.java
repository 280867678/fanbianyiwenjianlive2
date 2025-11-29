package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.C7315b;
import java.util.List;

/* renamed from: com.c.a.a.bf */
/* loaded from: classes2.dex */
public class C3853bf extends C7315b {

    /* renamed from: a */
    public static final String f11320a = "trak";

    /* renamed from: b */
    private C3835au f11321b;

    public C3853bf() {
        super(f11320a);
    }

    /* renamed from: a */
    public C3854bg m57654a() {
        for (AbstractC3879d dVar : mo45220c()) {
            if (dVar instanceof C3854bg) {
                return (C3854bg) dVar;
            }
        }
        return null;
    }

    /* renamed from: b */
    public C3835au m57653b() {
        C3818af a;
        C3835au auVar = this.f11321b;
        if (auVar != null) {
            return auVar;
        }
        C3816ad d = m57652d();
        if (d == null || (a = d.m57816a()) == null) {
            return null;
        }
        this.f11321b = a.m57803a();
        return this.f11321b;
    }

    /* renamed from: d */
    public C3816ad m57652d() {
        for (AbstractC3879d dVar : mo45220c()) {
            if (dVar instanceof C3816ad) {
                return (C3816ad) dVar;
            }
        }
        return null;
    }

    @Override // com.googlecode.mp4parser.C7441d, com.p117c.p118a.p119a.AbstractC3905j
    /* renamed from: a */
    public void mo45222a(List<AbstractC3879d> list) {
        super.mo45222a(list);
        this.f11321b = null;
    }
}
