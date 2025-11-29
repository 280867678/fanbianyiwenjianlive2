package com.p117c.p118a.p119a.p125f;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.f.a */
/* loaded from: classes2.dex */
public class C3896a extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11495a = "loci";

    /* renamed from: b */
    private String f11496b;

    /* renamed from: d */
    private int f11498d;

    /* renamed from: e */
    private double f11499e;

    /* renamed from: f */
    private double f11500f;

    /* renamed from: o */
    private double f11501o;

    /* renamed from: c */
    private String f11497c = "";

    /* renamed from: p */
    private String f11502p = "";

    /* renamed from: q */
    private String f11503q = "";

    public C3896a() {
        super(f11495a);
    }

    /* renamed from: c */
    public String m57387c() {
        return this.f11496b;
    }

    /* renamed from: a */
    public void m57390a(String str) {
        this.f11496b = str;
    }

    /* renamed from: i */
    public String m57382i() {
        return this.f11497c;
    }

    /* renamed from: b */
    public void m57388b(String str) {
        this.f11497c = str;
    }

    /* renamed from: j */
    public int m57381j() {
        return this.f11498d;
    }

    /* renamed from: c */
    public void m57385c(int i) {
        this.f11498d = i;
    }

    /* renamed from: k */
    public double m57380k() {
        return this.f11499e;
    }

    /* renamed from: a */
    public void m57391a(double d) {
        this.f11499e = d;
    }

    /* renamed from: l */
    public double m57379l() {
        return this.f11500f;
    }

    /* renamed from: b */
    public void m57389b(double d) {
        this.f11500f = d;
    }

    /* renamed from: m */
    public double m57378m() {
        return this.f11501o;
    }

    /* renamed from: c */
    public void m57386c(double d) {
        this.f11501o = d;
    }

    /* renamed from: n */
    public String m57377n() {
        return this.f11502p;
    }

    /* renamed from: c */
    public void m57384c(String str) {
        this.f11502p = str;
    }

    /* renamed from: o */
    public String m57376o() {
        return this.f11503q;
    }

    /* renamed from: d */
    public void m57383d(String str) {
        this.f11503q = str;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57248a(this.f11497c).length + 22 + C3933l.m57248a(this.f11502p).length + C3933l.m57248a(this.f11503q).length;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11496b = C3928g.m57270l(byteBuffer);
        this.f11497c = C3928g.m57275g(byteBuffer);
        this.f11498d = C3928g.m57276f(byteBuffer);
        this.f11499e = C3928g.m57273i(byteBuffer);
        this.f11500f = C3928g.m57273i(byteBuffer);
        this.f11501o = C3928g.m57273i(byteBuffer);
        this.f11502p = C3928g.m57275g(byteBuffer);
        this.f11503q = C3928g.m57275g(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57263a(byteBuffer, this.f11496b);
        byteBuffer.put(C3933l.m57248a(this.f11497c));
        byteBuffer.put((byte) 0);
        C3930i.m57254d(byteBuffer, this.f11498d);
        C3930i.m57266a(byteBuffer, this.f11499e);
        C3930i.m57266a(byteBuffer, this.f11500f);
        C3930i.m57266a(byteBuffer, this.f11501o);
        byteBuffer.put(C3933l.m57248a(this.f11502p));
        byteBuffer.put((byte) 0);
        byteBuffer.put(C3933l.m57248a(this.f11503q));
        byteBuffer.put((byte) 0);
    }
}
