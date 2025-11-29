package com.google.android.exoplayer2.source.dash.manifest;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.offline.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public class DashManifest implements FilterableManifest<DashManifest> {

    /* renamed from: a */
    public final long f17153a;

    /* renamed from: b */
    public final long f17154b;

    /* renamed from: c */
    public final long f17155c;

    /* renamed from: d */
    public final boolean f17156d;

    /* renamed from: e */
    public final long f17157e;

    /* renamed from: f */
    public final long f17158f;

    /* renamed from: g */
    public final long f17159g;

    /* renamed from: h */
    public final long f17160h;
    @Nullable

    /* renamed from: i */
    public final UtcTimingElement f17161i;
    @Nullable

    /* renamed from: j */
    public final ServiceDescriptionElement f17162j;
    @Nullable

    /* renamed from: k */
    public final Uri f17163k;
    @Nullable

    /* renamed from: l */
    public final ProgramInformation f17164l;

    /* renamed from: m */
    public final List<Period> f17165m;

    public DashManifest(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, @Nullable ProgramInformation programInformation, @Nullable UtcTimingElement utcTimingElement, @Nullable ServiceDescriptionElement serviceDescriptionElement, @Nullable Uri uri, List<Period> list) {
        this.f17153a = j;
        this.f17154b = j2;
        this.f17155c = j3;
        this.f17156d = z;
        this.f17157e = j4;
        this.f17158f = j5;
        this.f17159g = j6;
        this.f17160h = j7;
        this.f17164l = programInformation;
        this.f17161i = utcTimingElement;
        this.f17163k = uri;
        this.f17162j = serviceDescriptionElement;
        this.f17165m = list == null ? Collections.emptyList() : list;
    }

    /* renamed from: b */
    public final long m27726b(int i) {
        if (i != this.f17165m.size() - 1) {
            return this.f17165m.get(i + 1).f17187b - this.f17165m.get(i).f17187b;
        }
        long j = this.f17154b;
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j - this.f17165m.get(i).f17187b;
    }

    /* renamed from: c */
    public final long m27725c(int i) {
        return C2980C.m30775a(m27726b(i));
    }

    /* renamed from: a */
    public final int m27729a() {
        return this.f17165m.size();
    }

    /* renamed from: a */
    public final Period m27728a(int i) {
        return this.f17165m.get(i);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.offline.FilterableManifest
    /* renamed from: a */
    public final DashManifest mo27010a(List<StreamKey> list) {
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new StreamKey(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i >= m27729a()) {
                break;
            }
            if (((StreamKey) linkedList.peek()).f16481a != i) {
                long b = m27726b(i);
                if (b != -9223372036854775807L) {
                    j2 += b;
                }
            } else {
                Period a = m27728a(i);
                arrayList.add(new Period(a.f17186a, a.f17187b - j2, m27727a(a.f17188c, linkedList), a.f17189d));
            }
            i++;
        }
        long j3 = this.f17154b;
        if (j3 != -9223372036854775807L) {
            j = j3 - j2;
        }
        return new DashManifest(this.f17153a, j, this.f17155c, this.f17156d, this.f17157e, this.f17158f, this.f17159g, this.f17160h, this.f17164l, this.f17161i, this.f17162j, this.f17163k, arrayList);
    }

    /* renamed from: a */
    public static ArrayList<AdaptationSet> m27727a(List<AdaptationSet> list, LinkedList<StreamKey> linkedList) {
        StreamKey poll = linkedList.poll();
        int i = poll.f16481a;
        ArrayList<AdaptationSet> arrayList = new ArrayList<>();
        do {
            int i2 = poll.f16482b;
            AdaptationSet adaptationSet = list.get(i2);
            List<Representation> list2 = adaptationSet.f17149c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(poll.f16483c));
                poll = linkedList.poll();
                if (poll.f16481a != i) {
                    break;
                }
            } while (poll.f16482b == i2);
            arrayList.add(new AdaptationSet(adaptationSet.f17147a, adaptationSet.f17148b, arrayList2, adaptationSet.f17150d, adaptationSet.f17151e, adaptationSet.f17152f));
        } while (poll.f16481a == i);
        linkedList.addFirst(poll);
        return arrayList;
    }
}
