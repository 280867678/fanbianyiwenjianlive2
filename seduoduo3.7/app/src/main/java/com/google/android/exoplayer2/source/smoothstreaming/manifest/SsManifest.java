package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public class SsManifest implements FilterableManifest<SsManifest> {

    /* renamed from: a */
    public final int f17951a;

    /* renamed from: b */
    public final int f17952b;

    /* renamed from: c */
    public final int f17953c;

    /* renamed from: d */
    public final boolean f17954d;
    @Nullable

    /* renamed from: e */
    public final ProtectionElement f17955e;

    /* renamed from: f */
    public final StreamElement[] f17956f;

    /* renamed from: g */
    public final long f17957g;

    /* renamed from: h */
    public final long f17958h;

    /* loaded from: classes.dex */
    public static class ProtectionElement {

        /* renamed from: a */
        public final UUID f17959a;

        /* renamed from: b */
        public final byte[] f17960b;

        /* renamed from: c */
        public final TrackEncryptionBox[] f17961c;

        public ProtectionElement(UUID uuid, byte[] bArr, TrackEncryptionBox[] trackEncryptionBoxArr) {
            this.f17959a = uuid;
            this.f17960b = bArr;
            this.f17961c = trackEncryptionBoxArr;
        }
    }

    /* loaded from: classes.dex */
    public static class StreamElement {

        /* renamed from: a */
        public final int f17962a;

        /* renamed from: b */
        public final String f17963b;

        /* renamed from: c */
        public final long f17964c;

        /* renamed from: d */
        public final String f17965d;

        /* renamed from: e */
        public final int f17966e;

        /* renamed from: f */
        public final int f17967f;

        /* renamed from: g */
        public final int f17968g;

        /* renamed from: h */
        public final int f17969h;
        @Nullable

        /* renamed from: i */
        public final String f17970i;

        /* renamed from: j */
        public final Format[] f17971j;

        /* renamed from: k */
        public final int f17972k;

        /* renamed from: l */
        public final String f17973l;

        /* renamed from: m */
        public final String f17974m;

        /* renamed from: n */
        public final List<Long> f17975n;

        /* renamed from: o */
        public final long[] f17976o;

        /* renamed from: p */
        public final long f17977p;

        public StreamElement(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, @Nullable String str5, Format[] formatArr, List<Long> list, long j2) {
            this(str, str2, i, str3, j, str4, i2, i3, i4, i5, str5, formatArr, list, Util.m25323a(list, 1000000L, j), Util.m25282c(j2, 1000000L, j));
        }

        /* renamed from: a */
        public StreamElement m27006a(Format[] formatArr) {
            return new StreamElement(this.f17973l, this.f17974m, this.f17962a, this.f17963b, this.f17964c, this.f17965d, this.f17966e, this.f17967f, this.f17968g, this.f17969h, this.f17970i, formatArr, this.f17975n, this.f17976o, this.f17977p);
        }

        /* renamed from: b */
        public long m27005b(int i) {
            return this.f17976o[i];
        }

        /* renamed from: a */
        public int m27007a(long j) {
            return Util.m25288b(this.f17976o, j, true, true);
        }

        /* renamed from: a */
        public long m27009a(int i) {
            if (i == this.f17972k - 1) {
                return this.f17977p;
            }
            long[] jArr = this.f17976o;
            return jArr[i + 1] - jArr[i];
        }

        public StreamElement(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, @Nullable String str5, Format[] formatArr, List<Long> list, long[] jArr, long j2) {
            this.f17973l = str;
            this.f17974m = str2;
            this.f17962a = i;
            this.f17963b = str3;
            this.f17964c = j;
            this.f17965d = str4;
            this.f17966e = i2;
            this.f17967f = i3;
            this.f17968g = i4;
            this.f17969h = i5;
            this.f17970i = str5;
            this.f17971j = formatArr;
            this.f17975n = list;
            this.f17976o = jArr;
            this.f17977p = j2;
            this.f17972k = list.size();
        }

        /* renamed from: a */
        public Uri m27008a(int i, int i2) {
            boolean z = true;
            Assertions.m25710b(this.f17971j != null);
            Assertions.m25710b(this.f17975n != null);
            if (i2 >= this.f17975n.size()) {
                z = false;
            }
            Assertions.m25710b(z);
            String num = Integer.toString(this.f17971j[i].f13928h);
            String l = this.f17975n.get(i2).toString();
            return UriUtil.m25366b(this.f17973l, this.f17974m.replace("{bitrate}", num).replace("{Bitrate}", num).replace("{start time}", l).replace("{start_time}", l));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SsManifest(int r16, int r17, long r18, long r20, long r22, int r24, boolean r25, @androidx.annotation.Nullable com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest.ProtectionElement r26, com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest.StreamElement[] r27) {
        /*
            r15 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2 = 0
            int r4 = (r20 > r2 ? 1 : (r20 == r2 ? 0 : -1))
            if (r4 != 0) goto Ld
            r12 = r0
            goto L19
        Ld:
            r6 = 1000000(0xf4240, double:4.940656E-318)
            r4 = r20
            r8 = r18
            long r4 = com.google.android.exoplayer2.util.Util.m25282c(r4, r6, r8)
            r12 = r4
        L19:
            int r4 = (r22 > r2 ? 1 : (r22 == r2 ? 0 : -1))
            if (r4 != 0) goto L1e
            goto L29
        L1e:
            r8 = 1000000(0xf4240, double:4.940656E-318)
            r6 = r22
            r10 = r18
            long r0 = com.google.android.exoplayer2.util.Util.m25282c(r6, r8, r10)
        L29:
            r9 = r0
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r12
            r11 = r24
            r12 = r25
            r13 = r26
            r14 = r27
            r4.<init>(r5, r6, r7, r9, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest.<init>(int, int, long, long, long, int, boolean, com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest$ProtectionElement, com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest$StreamElement[]):void");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.offline.FilterableManifest
    /* renamed from: a */
    public final SsManifest mo27010a(List<StreamKey> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        StreamElement streamElement = null;
        int i = 0;
        while (i < arrayList.size()) {
            StreamKey streamKey = (StreamKey) arrayList.get(i);
            StreamElement streamElement2 = this.f17956f[streamKey.f16482b];
            if (!(streamElement2 == streamElement || streamElement == null)) {
                arrayList2.add(streamElement.m27006a((Format[]) arrayList3.toArray(new Format[0])));
                arrayList3.clear();
            }
            arrayList3.add(streamElement2.f17971j[streamKey.f16483c]);
            i++;
            streamElement = streamElement2;
        }
        if (streamElement != null) {
            arrayList2.add(streamElement.m27006a((Format[]) arrayList3.toArray(new Format[0])));
        }
        return new SsManifest(this.f17951a, this.f17952b, this.f17957g, this.f17958h, this.f17953c, this.f17954d, this.f17955e, (StreamElement[]) arrayList2.toArray(new StreamElement[0]));
    }

    public SsManifest(int i, int i2, long j, long j2, int i3, boolean z, @Nullable ProtectionElement protectionElement, StreamElement[] streamElementArr) {
        this.f17951a = i;
        this.f17952b = i2;
        this.f17957g = j;
        this.f17958h = j2;
        this.f17953c = i3;
        this.f17954d = z;
        this.f17955e = protectionElement;
        this.f17956f = streamElementArr;
    }
}
