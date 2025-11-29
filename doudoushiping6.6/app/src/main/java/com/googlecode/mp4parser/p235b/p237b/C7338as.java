package com.googlecode.mp4parser.p235b.p237b;

import com.googlecode.mp4parser.AbstractC7231a;
import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.b.as */
/* loaded from: classes4.dex */
public class C7338as extends AbstractC7231a {

    /* renamed from: a */
    public static final String f24425a = "pasp";

    /* renamed from: b */
    private int f24426b;

    /* renamed from: c */
    private int f24427c;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 8L;
    }

    public C7338as() {
        super(f24425a);
    }

    /* renamed from: a */
    public int m45661a() {
        return this.f24426b;
    }

    /* renamed from: a */
    public void m45660a(int i) {
        this.f24426b = i;
    }

    /* renamed from: b */
    public int m45659b() {
        return this.f24427c;
    }

    /* renamed from: b */
    public void m45658b(int i) {
        this.f24427c = i;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        byteBuffer.putInt(this.f24426b);
        byteBuffer.putInt(this.f24427c);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        this.f24426b = byteBuffer.getInt();
        this.f24427c = byteBuffer.getInt();
    }
}
