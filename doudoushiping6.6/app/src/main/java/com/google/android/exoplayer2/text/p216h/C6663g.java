package com.google.android.exoplayer2.text.p216h;

import android.text.TextUtils;
import com.google.android.exoplayer2.text.AbstractC6625c;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.p216h.C6657e;
import com.google.android.exoplayer2.util.C6836r;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.h.g */
/* loaded from: classes4.dex */
public final class C6663g extends AbstractC6625c {

    /* renamed from: a */
    private static final int f21696a = -1;

    /* renamed from: b */
    private static final int f21697b = 0;

    /* renamed from: c */
    private static final int f21698c = 1;

    /* renamed from: d */
    private static final int f21699d = 2;

    /* renamed from: e */
    private static final int f21700e = 3;

    /* renamed from: f */
    private static final String f21701f = "NOTE";

    /* renamed from: g */
    private static final String f21702g = "STYLE";

    /* renamed from: h */
    private final C6660f f21703h = new C6660f();

    /* renamed from: i */
    private final C6836r f21704i = new C6836r();

    /* renamed from: j */
    private final C6657e.C6659a f21705j = new C6657e.C6659a();

    /* renamed from: k */
    private final C6651a f21706k = new C6651a();

    /* renamed from: l */
    private final List<C6654d> f21707l = new ArrayList();

    public C6663g() {
        super("WebvttDecoder");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C6665i mo48463a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.f21704i.m47601a(bArr, i);
        this.f21705j.m48495a();
        this.f21707l.clear();
        C6664h.m48460a(this.f21704i);
        do {
        } while (!TextUtils.isEmpty(this.f21704i.m47608E()));
        ArrayList arrayList = new ArrayList();
        while (true) {
            int a = m48464a(this.f21704i);
            if (a == 0) {
                return new C6665i(arrayList);
            }
            if (a == 1) {
                m48462b(this.f21704i);
            } else if (a == 2) {
                if (arrayList.isEmpty()) {
                    this.f21704i.m47608E();
                    C6654d a2 = this.f21706k.m48539a(this.f21704i);
                    if (a2 != null) {
                        this.f21707l.add(a2);
                    }
                } else {
                    throw new SubtitleDecoderException("A style block was found after the first cue.");
                }
            } else if (a == 3 && this.f21703h.m48481a(this.f21704i, this.f21705j, this.f21707l)) {
                arrayList.add(this.f21705j.m48489b());
                this.f21705j.m48495a();
            }
        }
    }

    /* renamed from: a */
    private static int m48464a(C6836r rVar) {
        int i = -1;
        int i2 = 0;
        while (i == -1) {
            i2 = rVar.m47595d();
            String E = rVar.m47608E();
            if (E == null) {
                i = 0;
            } else if (f21702g.equals(E)) {
                i = 2;
            } else {
                i = f21701f.startsWith(E) ? 1 : 3;
            }
        }
        rVar.m47596c(i2);
        return i;
    }

    /* renamed from: b */
    private static void m48462b(C6836r rVar) {
        do {
        } while (!TextUtils.isEmpty(rVar.m47608E()));
    }
}
