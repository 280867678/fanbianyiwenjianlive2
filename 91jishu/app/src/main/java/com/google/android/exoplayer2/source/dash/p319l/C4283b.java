package com.google.android.exoplayer2.source.dash.p319l;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.p150l2.AbstractC2195a;
import p063c.p118i.p119a.p120a.p150l2.C2197c;

/* renamed from: com.google.android.exoplayer2.source.dash.l.b */
/* loaded from: classes.dex */
public class C4283b implements AbstractC2195a<C4283b> {

    /* renamed from: a */
    public final long f16053a;

    /* renamed from: b */
    public final long f16054b;

    /* renamed from: c */
    public final long f16055c;

    /* renamed from: d */
    public final boolean f16056d;

    /* renamed from: e */
    public final long f16057e;

    /* renamed from: f */
    public final long f16058f;

    /* renamed from: g */
    public final long f16059g;

    /* renamed from: h */
    public final long f16060h;

    /* renamed from: i */
    public final C4304n f16061i;

    /* renamed from: j */
    public final C4301k f16062j;

    /* renamed from: k */
    public final Uri f16063k;

    /* renamed from: l */
    public final C4289g f16064l;

    /* renamed from: m */
    private final List<C4288f> f16065m;

    public C4283b(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, C4289g c4289g, C4304n c4304n, C4301k c4301k, Uri uri, List<C4288f> list) {
        this.f16053a = j;
        this.f16054b = j2;
        this.f16055c = j3;
        this.f16056d = z;
        this.f16057e = j4;
        this.f16058f = j5;
        this.f16059g = j6;
        this.f16060h = j7;
        this.f16064l = c4289g;
        this.f16061i = c4304n;
        this.f16063k = uri;
        this.f16062j = c4301k;
        this.f16065m = list == null ? Collections.emptyList() : list;
    }

    /* renamed from: c */
    private static ArrayList<C4282a> m12129c(List<C4282a> list, LinkedList<C2197c> linkedList) {
        C2197c poll = linkedList.poll();
        int i = poll.f9384a;
        ArrayList<C4282a> arrayList = new ArrayList<>();
        do {
            int i2 = poll.f9385b;
            C4282a c4282a = list.get(i2);
            List<AbstractC4291i> list2 = c4282a.f16049c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(poll.f9386c));
                poll = linkedList.poll();
                if (poll.f9384a != i) {
                    break;
                }
            } while (poll.f9385b == i2);
            arrayList.add(new C4282a(c4282a.f16047a, c4282a.f16048b, arrayList2, c4282a.f16050d, c4282a.f16051e, c4282a.f16052f));
        } while (poll.f9384a == i);
        linkedList.addFirst(poll);
        return arrayList;
    }

    @Override // p063c.p118i.p119a.p120a.p150l2.AbstractC2195a
    /* renamed from: b */
    public final C4283b mo11705a(List<C2197c> list) {
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new C2197c(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i >= m12127e()) {
                break;
            }
            if (((C2197c) linkedList.peek()).f9384a != i) {
                long m12126f = m12126f(i);
                if (m12126f != -9223372036854775807L) {
                    j2 += m12126f;
                }
            } else {
                C4288f m12128d = m12128d(i);
                arrayList.add(new C4288f(m12128d.f16086a, m12128d.f16087b - j2, m12129c(m12128d.f16088c, linkedList), m12128d.f16089d));
            }
            i++;
        }
        long j3 = this.f16054b;
        if (j3 != -9223372036854775807L) {
            j = j3 - j2;
        }
        return new C4283b(this.f16053a, j, this.f16055c, this.f16056d, this.f16057e, this.f16058f, this.f16059g, this.f16060h, this.f16064l, this.f16061i, this.f16062j, this.f16063k, arrayList);
    }

    /* renamed from: d */
    public final C4288f m12128d(int i) {
        return this.f16065m.get(i);
    }

    /* renamed from: e */
    public final int m12127e() {
        return this.f16065m.size();
    }

    /* renamed from: f */
    public final long m12126f(int i) {
        if (i == this.f16065m.size() - 1) {
            long j = this.f16054b;
            if (j != -9223372036854775807L) {
                return j - this.f16065m.get(i).f16087b;
            }
            return -9223372036854775807L;
        }
        return this.f16065m.get(i + 1).f16087b - this.f16065m.get(i).f16087b;
    }

    /* renamed from: g */
    public final long m12125g(int i) {
        return C1856i0.m19599c(m12126f(i));
    }
}
