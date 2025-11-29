package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import com.tencent.tinker.android.dex.DexFormat;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.c.a.a.x */
/* loaded from: classes2.dex */
public class C3920x extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11566a = "hdlr";

    /* renamed from: b */
    public static final Map<String, String> f11567b;

    /* renamed from: c */
    private String f11568c;

    /* renamed from: e */
    private long f11570e;

    /* renamed from: f */
    private long f11571f;

    /* renamed from: o */
    private long f11572o;

    /* renamed from: q */
    private long f11574q;

    /* renamed from: d */
    private String f11569d = null;

    /* renamed from: p */
    private boolean f11573p = true;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("odsm", "ObjectDescriptorStream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
        hashMap.put("crsm", "ClockReferenceStream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
        hashMap.put("sdsm", "SceneDescriptionStream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
        hashMap.put("m7sm", "MPEG7Stream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
        hashMap.put("ocsm", "ObjectContentInfoStream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
        hashMap.put("ipsm", "IPMP Stream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
        hashMap.put("mjsm", "MPEG-J Stream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
        hashMap.put("mdir", "Apple Meta Data iTunes Reader");
        hashMap.put("mp7b", "MPEG-7 binary XML");
        hashMap.put("mp7t", "MPEG-7 XML");
        hashMap.put("vide", "Video Track");
        hashMap.put("soun", "Sound Track");
        hashMap.put(C3856bi.f11334a, "Hint Track");
        hashMap.put("appl", "Apple specific");
        hashMap.put(C3819ag.f11223a, "Timed Metadata track - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
        f11567b = Collections.unmodifiableMap(hashMap);
    }

    public C3920x() {
        super(f11566a);
    }

    /* renamed from: c */
    public String m57304c() {
        return this.f11568c;
    }

    /* renamed from: a */
    public void m57306a(String str) {
        this.f11569d = str;
    }

    /* renamed from: b */
    public void m57305b(String str) {
        this.f11568c = str;
    }

    /* renamed from: i */
    public String m57303i() {
        return this.f11569d;
    }

    /* renamed from: j */
    public String m57302j() {
        return f11567b.get(this.f11568c) != null ? f11567b.get(this.f11568c) : "Unknown Handler Type";
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        int b;
        if (this.f11573p) {
            b = C3933l.m57246b(this.f11569d) + 25;
        } else {
            b = C3933l.m57246b(this.f11569d) + 24;
        }
        return b;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11574q = C3928g.m57280b(byteBuffer);
        this.f11568c = C3928g.m57269m(byteBuffer);
        this.f11570e = C3928g.m57280b(byteBuffer);
        this.f11571f = C3928g.m57280b(byteBuffer);
        this.f11572o = C3928g.m57280b(byteBuffer);
        if (byteBuffer.remaining() > 0) {
            this.f11569d = C3928g.m57281a(byteBuffer, byteBuffer.remaining());
            if (this.f11569d.endsWith(DexFormat.MAGIC_SUFFIX)) {
                String str = this.f11569d;
                this.f11569d = str.substring(0, str.length() - 1);
                this.f11573p = true;
                return;
            }
            this.f11573p = false;
            return;
        }
        this.f11573p = false;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f11574q);
        byteBuffer.put(C3927f.m57287a(this.f11568c));
        C3930i.m57260b(byteBuffer, this.f11570e);
        C3930i.m57260b(byteBuffer, this.f11571f);
        C3930i.m57260b(byteBuffer, this.f11572o);
        String str = this.f11569d;
        if (str != null) {
            byteBuffer.put(C3933l.m57248a(str));
        }
        if (this.f11573p) {
            byteBuffer.put((byte) 0);
        }
    }

    public String toString() {
        return "HandlerBox[handlerType=" + m57304c() + ";name=" + m57303i() + "]";
    }
}
