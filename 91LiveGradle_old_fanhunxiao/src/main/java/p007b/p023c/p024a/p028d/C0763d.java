package p007b.p023c.p024a.p028d;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* renamed from: b.c.a.d.d */
public class C0763d extends C0759a {

    /* renamed from: k */
    public int f536k;

    /* renamed from: l */
    public long f537l;

    /* renamed from: m */
    public long f538m;

    /* renamed from: n */
    public long f539n;

    /* renamed from: o */
    public List<String> f540o = new LinkedList();

    /* renamed from: p */
    public int f541p;

    /* renamed from: q */
    public int f542q;

    /* renamed from: r */
    public List<String> f543r = new ArrayList();

    /* renamed from: s */
    public int f544s;

    /* renamed from: t */
    public int f545t = -1;

    /* renamed from: u */
    public long f546u;

    /* renamed from: v */
    public long f547v;

    /* renamed from: w */
    public long f548w;

    /* renamed from: x */
    public int f549x = 0;

    /* renamed from: y */
    public int f550y = -1;

    /* renamed from: z */
    public int f551z = -1;

    public C0763d() {
        this.f521c = 100;
        this.f527i = 0;
        this.f536k = 0;
        this.f537l = 0;
        this.f538m = 0;
        this.f539n = 0;
        this.f545t = -1;
        this.f541p = 0;
        this.f542q = 0;
        this.f549x = 0;
        this.f550y = -1;
        this.f551z = -1;
    }

    /* renamed from: a */
    public void mo11621a(int i) {
        this.f542q = i;
    }

    /* renamed from: a */
    public void mo11622a(long j) {
        this.f538m = j;
    }

    /* renamed from: a */
    public void mo11623a(List<String> list) {
        this.f543r = list;
    }

    /* renamed from: b */
    public void mo11624b(int i) {
        this.f536k = i;
    }

    /* renamed from: b */
    public void mo11625b(long j) {
        this.f546u = j;
    }

    /* renamed from: c */
    public void mo11626c(int i) {
        this.f545t = i;
    }

    /* renamed from: c */
    public void mo11627c(long j) {
        this.f548w = j;
    }

    @Override // p007b.p023c.p024a.p028d.C0759a, p007b.p023c.p024a.p028d.C0759a
    public C0763d clone() {
        return (C0763d) super.clone();
    }

    /* renamed from: d */
    public void mo11628d(int i) {
        this.f549x = i;
    }

    /* renamed from: d */
    public void mo11629d(long j) {
        this.f539n = j;
    }

    /* renamed from: e */
    public void mo11630e(int i) {
        this.f551z = i;
    }

    /* renamed from: e */
    public void mo11631e(long j) {
        this.f537l = j;
    }

    /* renamed from: f */
    public void mo11632f(int i) {
        this.f550y = i;
    }

    /* renamed from: f */
    public void mo11633f(long j) {
        this.f547v = j;
    }

    /* renamed from: g */
    public void mo11634g(int i) {
        this.f541p = i;
    }

    /* renamed from: h */
    public void mo11635h(int i) {
        this.f544s = i;
    }

    /* renamed from: j */
    public long mo11636j() {
        return this.f538m;
    }

    /* renamed from: k */
    public int mo11637k() {
        return this.f542q;
    }

    /* renamed from: l */
    public int mo11638l() {
        return this.f536k;
    }

    /* renamed from: m */
    public int mo11639m() {
        return this.f545t;
    }

    /* renamed from: n */
    public long mo11640n() {
        return this.f546u;
    }

    /* renamed from: o */
    public long mo11641o() {
        return this.f548w;
    }

    /* renamed from: p */
    public int mo11642p() {
        return this.f549x;
    }

    /* renamed from: q */
    public int mo11643q() {
        return this.f551z;
    }

    /* renamed from: r */
    public int mo11644r() {
        return this.f550y;
    }

    /* renamed from: s */
    public List<String> mo11645s() {
        return this.f540o;
    }

    /* renamed from: t */
    public long mo11646t() {
        return this.f539n;
    }

    public String toString() {
        return "FlowReportItem {id=" + this.f519a + ", taskId='" + this.f522d + '\'' + ", chanId='" + this.f523e + '\'' + ", domain='" + this.f524f + '\'' + ", uri='" + this.f525g + '\'' + ", urlName='" + this.f526h + '\'' + ", CDNFlow=" + this.f538m + ", P2PFlow=" + this.f539n + ", nodeList=" + this.f540o + ", P2PSwitchCount=" + this.f541p + ", CDNSwitchCount=" + this.f542q + ", SDKIPList=" + this.f543r + ", sdkType=" + this.f527i + ", sdkNetType=" + this.f544s + ", curAccelState=" + this.f545t + ", curTimeStamp=" + this.f546u + ", startTimeStamp=" + this.f547v + ", endTimeStamp=" + this.f548w + ", exceptionCount=" + this.f549x + ", exceptionType=" + this.f550y + ", exceptionStatus=" + this.f551z + '}';
    }

    /* renamed from: u */
    public int mo11648u() {
        return this.f541p;
    }

    /* renamed from: v */
    public long mo11649v() {
        return this.f537l;
    }

    /* renamed from: w */
    public List<String> mo11650w() {
        return this.f543r;
    }

    /* renamed from: x */
    public int mo11651x() {
        return this.f544s;
    }

    /* renamed from: y */
    public long mo11652y() {
        return this.f547v;
    }

    /* renamed from: z */
    public void mo11653z() {
        this.f537l = 0;
        this.f538m = 0;
        this.f539n = 0;
        this.f541p = 0;
        this.f542q = 0;
        this.f549x = 0;
        if (this.f551z == 5) {
            this.f550y = -1;
            this.f551z = -1;
        }
        this.f540o.clear();
        mo11633f(System.currentTimeMillis());
    }
}
