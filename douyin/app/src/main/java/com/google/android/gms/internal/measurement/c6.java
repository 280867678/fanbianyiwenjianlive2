package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public interface c6 {
    int a() throws IOException;

    <T> T a(b6<T> b6Var, q3 q3Var) throws IOException;

    void a(List<Boolean> list) throws IOException;

    @Deprecated
    <T> void a(List<T> list, b6<T> b6Var, q3 q3Var) throws IOException;

    <K, V> void a(Map<K, V> map, d5<K, V> d5Var, q3 q3Var) throws IOException;

    long b() throws IOException;

    @Deprecated
    <T> T b(b6<T> b6Var, q3 q3Var) throws IOException;

    void b(List<Integer> list) throws IOException;

    <T> void b(List<T> list, b6<T> b6Var, q3 q3Var) throws IOException;

    void c(List<Integer> list) throws IOException;

    boolean c() throws IOException;

    double d() throws IOException;

    void d(List<Long> list) throws IOException;

    float e() throws IOException;

    void e(List<Long> list) throws IOException;

    zzdu f() throws IOException;

    void f(List<String> list) throws IOException;

    void g(List<Double> list) throws IOException;

    void h(List<String> list) throws IOException;

    void i(List<Long> list) throws IOException;

    void j(List<Integer> list) throws IOException;

    void k(List<Long> list) throws IOException;

    String l() throws IOException;

    void l(List<zzdu> list) throws IOException;

    int m() throws IOException;

    void m(List<Float> list) throws IOException;

    long n() throws IOException;

    void n(List<Integer> list) throws IOException;

    long o() throws IOException;

    void o(List<Integer> list) throws IOException;

    long p() throws IOException;

    void p(List<Integer> list) throws IOException;

    void q(List<Long> list) throws IOException;

    int r() throws IOException;

    int s() throws IOException;

    int t() throws IOException;

    long u() throws IOException;

    String v() throws IOException;

    int w() throws IOException;

    boolean x() throws IOException;

    int zza() throws IOException;

    int zzb();
}
