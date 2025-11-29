package com.google.android.exoplayer2.text.p216h;

import com.google.android.exoplayer2.text.AbstractC6625c;
import com.google.android.exoplayer2.text.C6610b;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.p216h.C6657e;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: com.google.android.exoplayer2.text.h.b */
/* loaded from: classes4.dex */
public final class C6652b extends AbstractC6625c {

    /* renamed from: a */
    private static final int f21620a = 8;

    /* renamed from: b */
    private static final int f21621b = C6812ad.m47729h("payl");

    /* renamed from: c */
    private static final int f21622c = C6812ad.m47729h("sttg");

    /* renamed from: d */
    private static final int f21623d = C6812ad.m47729h("vttc");

    /* renamed from: e */
    private final C6836r f21624e = new C6836r();

    /* renamed from: f */
    private final C6657e.C6659a f21625f = new C6657e.C6659a();

    public C6652b() {
        super("Mp4WebvttDecoder");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C6653c mo48463a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.f21624e.m47601a(bArr, i);
        ArrayList arrayList = new ArrayList();
        while (this.f21624e.m47599b() > 0) {
            if (this.f21624e.m47599b() >= 8) {
                int s = this.f21624e.m47577s();
                if (this.f21624e.m47577s() == f21623d) {
                    arrayList.add(m48527a(this.f21624e, this.f21625f, s - 8));
                } else {
                    this.f21624e.m47594d(s - 8);
                }
            } else {
                throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
            }
        }
        return new C6653c(arrayList);
    }

    /* renamed from: a */
    private static C6610b m48527a(C6836r rVar, C6657e.C6659a aVar, int i) throws SubtitleDecoderException {
        aVar.m48495a();
        while (i > 0) {
            if (i >= 8) {
                int s = rVar.m47577s();
                int s2 = rVar.m47577s();
                int i2 = s - 8;
                String a = C6812ad.m47766a(rVar.f22633a, rVar.m47595d(), i2);
                rVar.m47594d(i2);
                i = (i - 8) - i2;
                if (s2 == f21622c) {
                    C6660f.m48477a(a, aVar);
                } else if (s2 == f21621b) {
                    C6660f.m48475a((String) null, a.trim(), aVar, Collections.emptyList());
                }
            } else {
                throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
            }
        }
        return aVar.m48489b();
    }
}
