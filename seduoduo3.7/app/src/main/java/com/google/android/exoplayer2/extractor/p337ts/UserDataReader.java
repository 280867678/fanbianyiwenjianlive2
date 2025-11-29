package com.google.android.exoplayer2.extractor.p337ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.CeaUtil;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.ts.UserDataReader */
/* loaded from: classes.dex */
public final class UserDataReader {

    /* renamed from: a */
    public final List<Format> f15997a;

    /* renamed from: b */
    public final TrackOutput[] f15998b;

    public UserDataReader(List<Format> list) {
        this.f15997a = list;
        this.f15998b = new TrackOutput[list.size()];
    }

    /* renamed from: a */
    public void m28736a(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        for (int i = 0; i < this.f15998b.length; i++) {
            trackIdGenerator.m28745a();
            TrackOutput a = extractorOutput.mo27185a(trackIdGenerator.m28743c(), 3);
            Format format = this.f15997a.get(i);
            String str = format.f13932l;
            boolean z = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String valueOf = String.valueOf(str);
            Assertions.m25713a(z, valueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(valueOf) : new String("Invalid closed caption mime type provided: "));
            a.mo27492a(new Format.Builder().m30513c(trackIdGenerator.m28744b()).m30504f(str).m30489n(format.f13924d).m30507e(format.f13923c).m30529a(format.f13918D).m30521a(format.f13934n).m30531a());
            this.f15998b[i] = a;
        }
    }

    /* renamed from: a */
    public void m28737a(long j, ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m25516a() >= 9) {
            int j2 = parsableByteArray.m25494j();
            int j3 = parsableByteArray.m25494j();
            int w = parsableByteArray.m25481w();
            if (j2 == 434 && j3 == 1195456820 && w == 3) {
                CeaUtil.m29379b(j, parsableByteArray, this.f15998b);
            }
        }
    }
}
