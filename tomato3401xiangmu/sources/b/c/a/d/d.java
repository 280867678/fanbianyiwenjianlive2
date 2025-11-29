package b.c.a.d;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public class d extends a {
    public int s;
    public int t;
    public long u;
    public long v;
    public long w;
    public int x;
    public int y;
    public int z;
    public List<String> o = new LinkedList();
    public List<String> r = new ArrayList();
    public int k = 0;
    public long l = 0;
    public long m = 0;
    public long n = 0;
    public int p = 0;
    public int q = 0;

    public d() {
        this.t = -1;
        this.x = 0;
        this.y = -1;
        this.z = -1;
        this.c = 100;
        this.i = 0;
        this.t = -1;
        this.x = 0;
        this.y = -1;
        this.z = -1;
    }

    public void a(int i) {
        this.q = i;
    }

    public void a(long j) {
        this.m = j;
    }

    public void a(List<String> list) {
        this.r = list;
    }

    public void b(int i) {
        this.k = i;
    }

    public void b(long j) {
        this.u = j;
    }

    public void c(int i) {
        this.t = i;
    }

    public void c(long j) {
        this.w = j;
    }

    @Override // b.c.a.d.a
    public d clone() {
        return (d) super.clone();
    }

    public void d(int i) {
        this.x = i;
    }

    public void d(long j) {
        this.n = j;
    }

    public void e(int i) {
        this.z = i;
    }

    public void e(long j) {
        this.l = j;
    }

    public void f(int i) {
        this.y = i;
    }

    public void f(long j) {
        this.v = j;
    }

    public void g(int i) {
        this.p = i;
    }

    public void h(int i) {
        this.s = i;
    }

    public long j() {
        return this.m;
    }

    public int k() {
        return this.q;
    }

    public int l() {
        return this.k;
    }

    public int m() {
        return this.t;
    }

    public long n() {
        return this.u;
    }

    public long o() {
        return this.w;
    }

    public int p() {
        return this.x;
    }

    public int q() {
        return this.z;
    }

    public int r() {
        return this.y;
    }

    public List<String> s() {
        return this.o;
    }

    public long t() {
        return this.n;
    }

    public String toString() {
        return "FlowReportItem {id=" + this.f192a + ", taskId='" + this.d + "', chanId='" + this.e + "', domain='" + this.f + "', uri='" + this.g + "', urlName='" + this.h + "', CDNFlow=" + this.m + ", P2PFlow=" + this.n + ", nodeList=" + this.o + ", P2PSwitchCount=" + this.p + ", CDNSwitchCount=" + this.q + ", SDKIPList=" + this.r + ", sdkType=" + this.i + ", sdkNetType=" + this.s + ", curAccelState=" + this.t + ", curTimeStamp=" + this.u + ", startTimeStamp=" + this.v + ", endTimeStamp=" + this.w + ", exceptionCount=" + this.x + ", exceptionType=" + this.y + ", exceptionStatus=" + this.z + '}';
    }

    public int u() {
        return this.p;
    }

    public long v() {
        return this.l;
    }

    public List<String> w() {
        return this.r;
    }

    public int x() {
        return this.s;
    }

    public long y() {
        return this.v;
    }

    public void z() {
        this.l = 0L;
        this.m = 0L;
        this.n = 0L;
        this.p = 0;
        this.q = 0;
        this.x = 0;
        if (this.z == 5) {
            this.y = -1;
            this.z = -1;
        }
        this.o.clear();
        f(System.currentTimeMillis());
    }
}
