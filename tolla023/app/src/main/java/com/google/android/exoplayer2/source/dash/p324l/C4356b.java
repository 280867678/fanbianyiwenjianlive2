package com.google.android.exoplayer2.source.dash.p324l;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.p152l2.AbstractC2219a;
import p063c.p120j.p121a.p122a.p152l2.C2221c;

/* renamed from: com.google.android.exoplayer2.source.dash.l.b */
/* loaded from: classes.dex */
public class C4356b implements AbstractC2219a<C4356b> {

    /* renamed from: a */
    public final long f16226a;

    /* renamed from: b */
    public final long f16227b;

    /* renamed from: c */
    public final long f16228c;

    /* renamed from: d */
    public final boolean f16229d;

    /* renamed from: e */
    public final long f16230e;

    /* renamed from: f */
    public final long f16231f;

    /* renamed from: g */
    public final long f16232g;

    /* renamed from: h */
    public final long f16233h;

    /* renamed from: i */
    public final C4377n f16234i;

    /* renamed from: j */
    public final C4374k f16235j;

    /* renamed from: k */
    public final Uri f16236k;

    /* renamed from: l */
    public final C4362g f16237l;

    /* renamed from: m */
    private final List<C4361f> f16238m;

    public C4356b(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, C4362g c4362g, C4377n c4377n, C4374k c4374k, Uri uri, List<C4361f> list) {
        this.f16226a = j;
        this.f16227b = j2;
        this.f16228c = j3;
        this.f16229d = z;
        this.f16230e = j4;
        this.f16231f = j5;
        this.f16232g = j6;
        this.f16233h = j7;
        this.f16237l = c4362g;
        this.f16234i = c4377n;
        this.f16236k = uri;
        this.f16235j = c4374k;
        this.f16238m = list == null ? Collections.emptyList() : list;
    }

    /* renamed from: c */
    private static ArrayList<C4355a> m13039c(List<C4355a> list, LinkedList<C2221c> linkedList) {
        C2221c poll = linkedList.poll();
        int i = poll.f9412a;
        ArrayList<C4355a> arrayList = new ArrayList<>();
        do {
            int i2 = poll.f9413b;
            C4355a c4355a = list.get(i2);
            List<AbstractC4364i> list2 = c4355a.f16222c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(poll.f9414c));
                poll = linkedList.poll();
                if (poll.f9412a != i) {
                    break;
                }
            } while (poll.f9413b == i2);
            arrayList.add(new C4355a(c4355a.f16220a, c4355a.f16221b, arrayList2, c4355a.f16223d, c4355a.f16224e, c4355a.f16225f));
        } while (poll.f9412a == i);
        linkedList.addFirst(poll);
        return arrayList;
    }

    @Override // p063c.p120j.p121a.p122a.p152l2.AbstractC2219a
    /* renamed from: b */
    public final C4356b mo12615a(List<C2221c> list) {
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new C2221c(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i >= m13037e()) {
                break;
            }
            if (((C2221c) linkedList.peek()).f9412a != i) {
                long m13036f = m13036f(i);
                if (m13036f != -9223372036854775807L) {
                    j2 += m13036f;
                }
            } else {
                C4361f m13038d = m13038d(i);
                arrayList.add(new C4361f(m13038d.f16259a, m13038d.f16260b - j2, m13039c(m13038d.f16261c, linkedList), m13038d.f16262d));
            }
            i++;
        }
        long j3 = this.f16227b;
        if (j3 != -9223372036854775807L) {
            j = j3 - j2;
        }
        return new C4356b(this.f16226a, j, this.f16228c, this.f16229d, this.f16230e, this.f16231f, this.f16232g, this.f16233h, this.f16237l, this.f16234i, this.f16235j, this.f16236k, arrayList);
    }

    /* renamed from: d */
    public final C4361f m13038d(int i) {
        return this.f16238m.get(i);
    }

    /* renamed from: e */
    public final int m13037e() {
        return this.f16238m.size();
    }

    /* renamed from: f */
    public final long m13036f(int i) {
        if (i == this.f16238m.size() - 1) {
            long j = this.f16227b;
            if (j != -9223372036854775807L) {
                return j - this.f16238m.get(i).f16260b;
            }
            return -9223372036854775807L;
        }
        return this.f16238m.get(i + 1).f16260b - this.f16238m.get(i).f16260b;
    }

    /* renamed from: g */
    public final long m13035g(int i) {
        return C1880i0.m20606c(m13036f(i));
    }
}
