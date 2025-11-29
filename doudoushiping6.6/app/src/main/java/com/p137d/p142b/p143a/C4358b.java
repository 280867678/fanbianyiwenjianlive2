package com.p137d.p142b.p143a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p254f.C7466c;
import com.googlecode.mp4parser.p254f.C7481o;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* renamed from: com.d.b.a.b */
/* loaded from: classes2.dex */
public class C4358b extends AbstractC7434c {

    /* renamed from: a */
    public static final String f12783a = "pssh";

    /* renamed from: d */
    byte[] f12787d;

    /* renamed from: e */
    byte[] f12788e;

    /* renamed from: f */
    List<UUID> f12789f = new ArrayList();

    /* renamed from: o */
    static final /* synthetic */ boolean f12786o = !C4358b.class.desiredAssertionStatus();

    /* renamed from: b */
    public static byte[] f12784b = C7481o.m45092a(UUID.fromString("A2B55680-6F43-11E0-9A3F-0002A5D5C51B"));

    /* renamed from: c */
    public static byte[] f12785c = C7481o.m45092a(UUID.fromString("9A04F079-9840-4286-AB92-E65BE0885F95"));

    /* renamed from: c */
    public List<UUID> m56026c() {
        return this.f12789f;
    }

    /* renamed from: a */
    public void m56029a(List<UUID> list) {
        this.f12789f = list;
    }

    /* renamed from: i */
    public byte[] m56025i() {
        return this.f12788e;
    }

    /* renamed from: a */
    public void m56028a(byte[] bArr) {
        if (f12786o || bArr.length == 16) {
            this.f12788e = bArr;
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: j */
    public byte[] m56024j() {
        return this.f12787d;
    }

    /* renamed from: b */
    public void m56027b(byte[] bArr) {
        this.f12787d = bArr;
    }

    public C4358b() {
        super(f12783a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        long length = this.f12787d.length + 24;
        return mo45085n_() > 0 ? length + 4 + (this.f12789f.size() * 16) : length;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        if (f12786o || this.f12788e.length == 16) {
            byteBuffer.put(this.f12788e, 0, 16);
            if (mo45085n_() > 0) {
                C3930i.m57260b(byteBuffer, this.f12789f.size());
                for (UUID uuid : this.f12789f) {
                    byteBuffer.put(C7481o.m45092a(uuid));
                }
            }
            C3930i.m57260b(byteBuffer, this.f12787d.length);
            byteBuffer.put(this.f12787d);
            return;
        }
        throw new AssertionError();
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f12788e = new byte[16];
        byteBuffer.get(this.f12788e);
        if (mo45085n_() > 0) {
            int a = C7466c.m45137a(C3928g.m57280b(byteBuffer));
            while (true) {
                a--;
                if (a <= 0) {
                    break;
                }
                byte[] bArr = new byte[16];
                byteBuffer.get(bArr);
                this.f12789f.add(C7481o.m45091a(bArr));
            }
        }
        long b = C3928g.m57280b(byteBuffer);
        this.f12787d = new byte[byteBuffer.remaining()];
        byteBuffer.get(this.f12787d);
        if (!f12786o && b != this.f12787d.length) {
            throw new AssertionError();
        }
    }
}
