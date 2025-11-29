package com.p137d.p138a.p140b;

import com.googlecode.mp4parser.AbstractC7231a;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* renamed from: com.d.a.b.a */
/* loaded from: classes2.dex */
public final class C4325a extends AbstractC7231a {

    /* renamed from: a */
    public static final String f12638a = "avcC";

    /* renamed from: b */
    public C4326b f12639b = new C4326b();

    public C4325a() {
        super(f12638a);
    }

    /* renamed from: a */
    public int m56214a() {
        return this.f12639b.f12640a;
    }

    /* renamed from: b */
    public int m56210b() {
        return this.f12639b.f12641b;
    }

    /* renamed from: c */
    public int m56207c() {
        return this.f12639b.f12642c;
    }

    /* renamed from: i */
    public int m56199i() {
        return this.f12639b.f12643d;
    }

    /* renamed from: j */
    public int m56198j() {
        return this.f12639b.f12644e;
    }

    /* renamed from: k */
    public List<byte[]> m56197k() {
        return Collections.unmodifiableList(this.f12639b.f12645f);
    }

    /* renamed from: l */
    public List<byte[]> m56196l() {
        return Collections.unmodifiableList(this.f12639b.f12646g);
    }

    /* renamed from: a */
    public void m56213a(int i) {
        this.f12639b.f12640a = i;
    }

    /* renamed from: b */
    public void m56209b(int i) {
        this.f12639b.f12641b = i;
    }

    /* renamed from: c */
    public void m56206c(int i) {
        this.f12639b.f12642c = i;
    }

    /* renamed from: d */
    public void m56204d(int i) {
        this.f12639b.f12643d = i;
    }

    /* renamed from: e */
    public void m56203e(int i) {
        this.f12639b.f12644e = i;
    }

    /* renamed from: a */
    public void m56212a(List<byte[]> list) {
        this.f12639b.f12645f = list;
    }

    /* renamed from: b */
    public void m56208b(List<byte[]> list) {
        this.f12639b.f12646g = list;
    }

    /* renamed from: m */
    public int m56195m() {
        return this.f12639b.f12648i;
    }

    /* renamed from: f */
    public void m56202f(int i) {
        this.f12639b.f12648i = i;
    }

    /* renamed from: n */
    public int m56194n() {
        return this.f12639b.f12649j;
    }

    /* renamed from: g */
    public void m56201g(int i) {
        this.f12639b.f12649j = i;
    }

    /* renamed from: o */
    public int m56193o() {
        return this.f12639b.f12650k;
    }

    /* renamed from: h */
    public void m56200h(int i) {
        this.f12639b.f12650k = i;
    }

    /* renamed from: p */
    public List<byte[]> m56192p() {
        return this.f12639b.f12651l;
    }

    /* renamed from: c */
    public void m56205c(List<byte[]> list) {
        this.f12639b.f12651l = list;
    }

    /* renamed from: q */
    public boolean m56191q() {
        return this.f12639b.f12647h;
    }

    /* renamed from: a */
    public void m56211a(boolean z) {
        this.f12639b.f12647h = z;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        this.f12639b = new C4326b(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    public long mo45215d() {
        return this.f12639b.m56187a();
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    public void mo45216b(ByteBuffer byteBuffer) {
        this.f12639b.m56186a(byteBuffer);
    }

    /* renamed from: r */
    public String[] m56190r() {
        return this.f12639b.m56184c();
    }

    /* renamed from: s */
    public String[] m56189s() {
        return this.f12639b.m56185b();
    }

    /* renamed from: t */
    public C4326b m56188t() {
        return this.f12639b;
    }

    public String toString() {
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.f12639b + '}';
    }
}
