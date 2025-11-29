package com.googlecode.mp4parser.p235b.p237b;

import com.googlecode.mp4parser.AbstractC7231a;
import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.b.ax */
/* loaded from: classes4.dex */
public class C7343ax extends AbstractC7231a {

    /* renamed from: a */
    public static final String f24458a = "load";

    /* renamed from: b */
    int f24459b;

    /* renamed from: c */
    int f24460c;

    /* renamed from: d */
    int f24461d;

    /* renamed from: e */
    int f24462e;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 16L;
    }

    public C7343ax() {
        super(f24458a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        byteBuffer.putInt(this.f24459b);
        byteBuffer.putInt(this.f24460c);
        byteBuffer.putInt(this.f24461d);
        byteBuffer.putInt(this.f24462e);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        this.f24459b = byteBuffer.getInt();
        this.f24460c = byteBuffer.getInt();
        this.f24461d = byteBuffer.getInt();
        this.f24462e = byteBuffer.getInt();
    }

    /* renamed from: a */
    public int m45607a() {
        return this.f24459b;
    }

    /* renamed from: a */
    public void m45606a(int i) {
        this.f24459b = i;
    }

    /* renamed from: b */
    public int m45605b() {
        return this.f24460c;
    }

    /* renamed from: b */
    public void m45604b(int i) {
        this.f24460c = i;
    }

    /* renamed from: c */
    public int m45603c() {
        return this.f24461d;
    }

    /* renamed from: c */
    public void m45602c(int i) {
        this.f24461d = i;
    }

    /* renamed from: i */
    public int m45600i() {
        return this.f24462e;
    }

    /* renamed from: d */
    public void m45601d(int i) {
        this.f24462e = i;
    }
}
