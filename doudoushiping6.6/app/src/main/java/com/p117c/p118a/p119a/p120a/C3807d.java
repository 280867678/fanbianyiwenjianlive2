package com.p117c.p118a.p119a.p120a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.a.d */
/* loaded from: classes2.dex */
public final class C3807d extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11178a = "alac";

    /* renamed from: b */
    private long f11179b;

    /* renamed from: c */
    private int f11180c;

    /* renamed from: d */
    private int f11181d;

    /* renamed from: e */
    private int f11182e;

    /* renamed from: f */
    private int f11183f;

    /* renamed from: o */
    private int f11184o;

    /* renamed from: p */
    private int f11185p;

    /* renamed from: q */
    private int f11186q;

    /* renamed from: r */
    private long f11187r;

    /* renamed from: s */
    private long f11188s;

    /* renamed from: t */
    private long f11189t;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 28L;
    }

    /* renamed from: c */
    public long m57862c() {
        return this.f11179b;
    }

    /* renamed from: c */
    public void m57861c(int i) {
        this.f11179b = i;
    }

    /* renamed from: i */
    public int m57855i() {
        return this.f11180c;
    }

    /* renamed from: d */
    public void m57860d(int i) {
        this.f11180c = i;
    }

    /* renamed from: j */
    public int m57853j() {
        return this.f11181d;
    }

    /* renamed from: e */
    public void m57859e(int i) {
        this.f11181d = i;
    }

    /* renamed from: k */
    public int m57851k() {
        return this.f11182e;
    }

    /* renamed from: f */
    public void m57858f(int i) {
        this.f11182e = i;
    }

    /* renamed from: l */
    public int m57849l() {
        return this.f11183f;
    }

    /* renamed from: g */
    public void m57857g(int i) {
        this.f11183f = i;
    }

    /* renamed from: m */
    public int m57847m() {
        return this.f11184o;
    }

    /* renamed from: h */
    public void m57856h(int i) {
        this.f11184o = i;
    }

    /* renamed from: n */
    public int m57845n() {
        return this.f11185p;
    }

    /* renamed from: i */
    public void m57854i(int i) {
        this.f11185p = i;
    }

    /* renamed from: o */
    public int m57844o() {
        return this.f11186q;
    }

    /* renamed from: j */
    public void m57852j(int i) {
        this.f11186q = i;
    }

    /* renamed from: p */
    public long m57843p() {
        return this.f11187r;
    }

    /* renamed from: k */
    public void m57850k(int i) {
        this.f11187r = i;
    }

    /* renamed from: q */
    public long m57842q() {
        return this.f11188s;
    }

    /* renamed from: l */
    public void m57848l(int i) {
        this.f11188s = i;
    }

    /* renamed from: r */
    public long m57841r() {
        return this.f11189t;
    }

    /* renamed from: m */
    public void m57846m(int i) {
        this.f11189t = i;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11179b = C3928g.m57280b(byteBuffer);
        this.f11180c = C3928g.m57276f(byteBuffer);
        this.f11181d = C3928g.m57276f(byteBuffer);
        this.f11182e = C3928g.m57276f(byteBuffer);
        this.f11183f = C3928g.m57276f(byteBuffer);
        this.f11184o = C3928g.m57276f(byteBuffer);
        this.f11185p = C3928g.m57276f(byteBuffer);
        this.f11186q = C3928g.m57278d(byteBuffer);
        this.f11187r = C3928g.m57280b(byteBuffer);
        this.f11188s = C3928g.m57280b(byteBuffer);
        this.f11189t = C3928g.m57280b(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f11179b);
        C3930i.m57254d(byteBuffer, this.f11180c);
        C3930i.m57254d(byteBuffer, this.f11181d);
        C3930i.m57254d(byteBuffer, this.f11182e);
        C3930i.m57254d(byteBuffer, this.f11183f);
        C3930i.m57254d(byteBuffer, this.f11184o);
        C3930i.m57254d(byteBuffer, this.f11185p);
        C3930i.m57261b(byteBuffer, this.f11186q);
        C3930i.m57260b(byteBuffer, this.f11187r);
        C3930i.m57260b(byteBuffer, this.f11188s);
        C3930i.m57260b(byteBuffer, this.f11189t);
    }

    public C3807d() {
        super("alac");
    }
}
