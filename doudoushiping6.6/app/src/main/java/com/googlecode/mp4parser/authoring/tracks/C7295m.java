package com.googlecode.mp4parser.authoring.tracks;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.authoring.AbstractC7234a;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.C7260i;
import com.googlecode.mp4parser.p235b.C7373d;
import com.one.cucumber.utils.C10678bc;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.C3831ar;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3903i;
import com.p117c.p118a.p119a.p124e.C3885c;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;
import com.tencent.ugc.TXRecordCommon;
import com.umeng.commonsdk.proguard.C16075n;
import io.reactivex.annotations.AbstractC17760g;
import java.io.EOFException;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.C19592n;
import org.eclipse.jetty.http.AbstractC20557o;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.m */
/* loaded from: classes4.dex */
public class C7295m extends AbstractC7234a {

    /* renamed from: P */
    private static final int f24259P = 67108864;

    /* renamed from: A */
    int f24260A;

    /* renamed from: B */
    int f24261B;

    /* renamed from: C */
    int f24262C;

    /* renamed from: D */
    int f24263D;

    /* renamed from: E */
    int f24264E;

    /* renamed from: F */
    int f24265F;

    /* renamed from: G */
    int f24266G;

    /* renamed from: H */
    int f24267H;

    /* renamed from: I */
    int f24268I;

    /* renamed from: J */
    String f24269J;

    /* renamed from: K */
    private long[] f24270K;

    /* renamed from: L */
    private int f24271L;

    /* renamed from: M */
    private AbstractC7461e f24272M;

    /* renamed from: N */
    private List<AbstractC7257f> f24273N;

    /* renamed from: O */
    private String f24274O;

    /* renamed from: d */
    C7260i f24275d;

    /* renamed from: e */
    C3833as f24276e;

    /* renamed from: f */
    int f24277f;

    /* renamed from: g */
    int f24278g;

    /* renamed from: h */
    int f24279h;

    /* renamed from: i */
    int f24280i;

    /* renamed from: j */
    int f24281j;

    /* renamed from: k */
    int f24282k;

    /* renamed from: l */
    C7373d f24283l;

    /* renamed from: m */
    boolean f24284m;

    /* renamed from: n */
    boolean f24285n;

    /* renamed from: o */
    boolean f24286o;

    /* renamed from: p */
    int f24287p;

    /* renamed from: q */
    int f24288q;

    /* renamed from: r */
    int f24289r;

    /* renamed from: s */
    int f24290s;

    /* renamed from: t */
    int f24291t;

    /* renamed from: u */
    int f24292u;

    /* renamed from: v */
    int f24293v;

    /* renamed from: w */
    int f24294w;

    /* renamed from: x */
    int f24295x;

    /* renamed from: y */
    int f24296y;

    /* renamed from: z */
    int f24297z;

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: a */
    public List<C3903i.C3904a> mo45737a() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: b */
    public long[] mo45736b() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: c */
    public List<C3831ar.C3832a> mo45735c() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: p */
    public String mo45728p() {
        return "soun";
    }

    public C7295m(AbstractC7461e eVar, String str) throws IOException {
        super(eVar.toString());
        this.f24275d = new C7260i();
        this.f24279h = 0;
        this.f24271L = 0;
        this.f24283l = new C7373d();
        this.f24284m = false;
        this.f24285n = false;
        this.f24286o = false;
        this.f24287p = 0;
        this.f24288q = 0;
        this.f24289r = 0;
        this.f24290s = 0;
        this.f24291t = 0;
        this.f24292u = 0;
        this.f24293v = 0;
        this.f24294w = 0;
        this.f24295x = 0;
        this.f24296y = 0;
        this.f24297z = 0;
        this.f24260A = 0;
        this.f24261B = 0;
        this.f24262C = 0;
        this.f24263D = 0;
        this.f24264E = 0;
        this.f24265F = 0;
        this.f24266G = 0;
        this.f24267H = 0;
        this.f24268I = 0;
        this.f24269J = AbstractC17760g.f56392a;
        this.f24274O = "eng";
        this.f24274O = str;
        this.f24272M = eVar;
        m45773i();
    }

    public C7295m(AbstractC7461e eVar) throws IOException {
        super(eVar.toString());
        this.f24275d = new C7260i();
        this.f24279h = 0;
        this.f24271L = 0;
        this.f24283l = new C7373d();
        this.f24284m = false;
        this.f24285n = false;
        this.f24286o = false;
        this.f24287p = 0;
        this.f24288q = 0;
        this.f24289r = 0;
        this.f24290s = 0;
        this.f24291t = 0;
        this.f24292u = 0;
        this.f24293v = 0;
        this.f24294w = 0;
        this.f24295x = 0;
        this.f24296y = 0;
        this.f24297z = 0;
        this.f24260A = 0;
        this.f24261B = 0;
        this.f24262C = 0;
        this.f24263D = 0;
        this.f24264E = 0;
        this.f24265F = 0;
        this.f24266G = 0;
        this.f24267H = 0;
        this.f24268I = 0;
        this.f24269J = AbstractC17760g.f56392a;
        this.f24274O = "eng";
        this.f24272M = eVar;
        m45773i();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24272M.close();
    }

    /* renamed from: i */
    private void m45773i() throws IOException {
        if (m45772j()) {
            this.f24276e = new C3833as();
            C3885c cVar = new C3885c(this.f24269J);
            cVar.m57462b(this.f24282k);
            cVar.m57466a(this.f24277f);
            cVar.mo45626a(1);
            cVar.m57460c(16);
            cVar.mo45225a(this.f24283l);
            this.f24276e.mo45225a((AbstractC3879d) cVar);
            this.f24275d.m45859b(new Date());
            this.f24275d.m45864a(new Date());
            this.f24275d.m45865a(this.f24274O);
            this.f24275d.m45867a(this.f24277f);
            return;
        }
        throw new IOException();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return this.f24273N;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return this.f24276e;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public long[] mo45731m() {
        return this.f24270K;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        return this.f24275d;
    }

    /* renamed from: a */
    private void m45779a(int i, ByteBuffer byteBuffer) {
        byteBuffer.getInt();
        byteBuffer.get();
        byteBuffer.getInt();
        byteBuffer.get();
        short s = byteBuffer.getShort();
        byteBuffer.get();
        this.f24287p = byteBuffer.get();
        if ((s & 1) == 1) {
            this.f24284m = true;
        }
        if ((s & 8) == 8) {
            this.f24285n = true;
        }
        if ((s & 16) == 16) {
            this.f24286o = true;
            this.f24287p++;
        } else {
            this.f24287p = 0;
        }
        for (int i2 = 14; i2 < i; i2++) {
            byteBuffer.get();
        }
    }

    /* renamed from: b */
    private boolean m45776b(int i, ByteBuffer byteBuffer) {
        this.f24288q = (byteBuffer.get() << C16075n.f50007n) | (byteBuffer.getShort() & 65535);
        this.f24289r = byteBuffer.getShort();
        this.f24290s = byteBuffer.getShort();
        this.f24291t = byteBuffer.getInt();
        for (int i2 = 11; i2 < i; i2++) {
            byteBuffer.get();
        }
        return true;
    }

    /* renamed from: c */
    private boolean m45775c(int i, ByteBuffer byteBuffer) {
        int i2;
        byteBuffer.get();
        short s = byteBuffer.getShort();
        this.f24296y = (byteBuffer.get() << C16075n.f50007n) | (byteBuffer.getShort() & 65535);
        this.f24260A = byteBuffer.getInt();
        this.f24261B = byteBuffer.getShort();
        this.f24262C = (byteBuffer.get() << AbstractC20557o.f63715b) | (byteBuffer.getInt() & 65535);
        this.f24263D = byteBuffer.getShort();
        this.f24264E = byteBuffer.getShort();
        if ((s & 3) == 3) {
            this.f24265F = (byteBuffer.get() << C16075n.f50007n) | (byteBuffer.getShort() & 65535);
            this.f24266G = byteBuffer.getShort();
            this.f24267H = byteBuffer.getShort();
            i2 = 28;
        } else {
            i2 = 21;
        }
        if ((s & 4) > 0) {
            this.f24268I = byteBuffer.get();
            i2++;
        }
        if ((s & 8) > 0) {
            this.f24297z = 1;
        }
        while (i2 < i) {
            byteBuffer.get();
            i2++;
        }
        return true;
    }

    /* renamed from: d */
    private boolean m45774d(int i, ByteBuffer byteBuffer) {
        int i2;
        this.f24292u = (byteBuffer.get() << C16075n.f50007n) | (byteBuffer.getShort() & 65535);
        if (this.f24284m) {
            this.f24293v = (byteBuffer.get() << C16075n.f50007n) | (byteBuffer.getShort() & 65535);
            this.f24294w = byteBuffer.getShort();
            i2 = 8;
        } else {
            this.f24295x = byteBuffer.getInt();
            i2 = 7;
        }
        while (i2 < i) {
            byteBuffer.get();
            i2++;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e9, code lost:
        if (r2 != 1191201283) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01ed, code lost:
        if (r16 != true) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ef, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01f1, code lost:
        r2 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01f3, code lost:
        r16 = r5;
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01f7, code lost:
        r9 = r16;
        r16 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01fe, code lost:
        if (r2 != 496366178) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0202, code lost:
        if (r17 != true) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0204, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0206, code lost:
        r2 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0208, code lost:
        r17 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x020e, code lost:
        if (r2 != 1700671838) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0212, code lost:
        if (r18 != true) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0214, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0216, code lost:
        r2 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0218, code lost:
        r18 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x021e, code lost:
        if (r2 != 176167201) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0220, code lost:
        if (r12 != true) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0222, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0224, code lost:
        r2 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0226, code lost:
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x022b, code lost:
        if (r2 != 1101174087) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x022d, code lost:
        if (r10 != true) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x022f, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0231, code lost:
        r2 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0233, code lost:
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0238, code lost:
        if (r2 != 45126241) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x023a, code lost:
        if (r13 != true) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x023c, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x023e, code lost:
        r2 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0240, code lost:
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0242, code lost:
        r2 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0244, code lost:
        if (r2 != false) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0246, code lost:
        r22.f24279h += r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x024b, code lost:
        r0.position(r20 + r1);
        r5 = r16;
        r16 = r9;
        r9 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0272, code lost:
        throw new java.io.IOException("No DTS_SYNCWORD_* found at " + r0.position());
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0273, code lost:
        r4 = r16;
        r0 = r17;
        r1 = r18;
        r2 = r22.f24281j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x027e, code lost:
        if (r2 == 512) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0282, code lost:
        if (r2 == 1024) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0286, code lost:
        if (r2 == 2048) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x028a, code lost:
        if (r2 == 4096) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x028c, code lost:
        r2 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x028f, code lost:
        r2 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0291, code lost:
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0293, code lost:
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0295, code lost:
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0297, code lost:
        if (r2 != (-1)) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0299, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x029b, code lost:
        if (r3 == 0) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x029e, code lost:
        if (r3 == 2) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02a0, code lost:
        switch(r3) {
            case 4: goto L166;
            case 5: goto L166;
            case 6: goto L166;
            case 7: goto L166;
            case 8: goto L166;
            case 9: goto L166;
            default: goto L165;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02a3, code lost:
        r3 = 31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02a7, code lost:
        if (r5 != 0) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02a9, code lost:
        r16 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02ac, code lost:
        if (r10 != true) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02ae, code lost:
        if (r13 != false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02b0, code lost:
        r4 = 17;
        r22.f24269J = com.p117c.p118a.p119a.p124e.C3885c.f11434k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x02b7, code lost:
        r4 = 21;
        r22.f24269J = com.p117c.p118a.p119a.p124e.C3885c.f11435l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x02bc, code lost:
        if (r12 != true) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x02be, code lost:
        r4 = 18;
        r22.f24269J = com.p117c.p118a.p119a.p124e.C3885c.f11436m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02c5, code lost:
        if (r13 != true) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x02c7, code lost:
        r22.f24269J = com.p117c.p118a.p119a.p124e.C3885c.f11435l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x02c9, code lost:
        if (r4 != false) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x02cb, code lost:
        if (r10 != false) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x02cd, code lost:
        r4 = 19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x02d0, code lost:
        if (r4 != true) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x02d2, code lost:
        if (r10 != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x02d4, code lost:
        r4 = 20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x02d7, code lost:
        if (r4 != false) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x02d9, code lost:
        if (r10 != true) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x02db, code lost:
        r4 = 21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x02de, code lost:
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x02df, code lost:
        r22.f24277f = r22.f24296y;
        r22.f24280i = 24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x02e9, code lost:
        r16 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x02ec, code lost:
        if (r9 >= 1) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x02ee, code lost:
        if (r11 <= 0) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x02f0, code lost:
        if (r15 == 0) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x02f3, code lost:
        if (r15 == 2) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x02f6, code lost:
        if (r15 == 6) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x02f8, code lost:
        r22.f24269J = com.p117c.p118a.p119a.p124e.C3885c.f11435l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x02fa, code lost:
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x02fd, code lost:
        r22.f24269J = com.p117c.p118a.p119a.p124e.C3885c.f11435l;
        r4 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0302, code lost:
        r22.f24269J = "dtsc";
        r4 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0309, code lost:
        r22.f24269J = "dtsc";
        r4 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0310, code lost:
        r22.f24269J = "dtsc";
        r4 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0317, code lost:
        r22.f24269J = com.p117c.p118a.p119a.p124e.C3885c.f11435l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0319, code lost:
        if (r11 != 0) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x031b, code lost:
        if (r13 != false) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x031e, code lost:
        if (r4 != true) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0320, code lost:
        if (r0 != false) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0322, code lost:
        if (r1 != false) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0324, code lost:
        if (r10 != false) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0326, code lost:
        if (r12 != false) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0328, code lost:
        r4 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x032b, code lost:
        if (r13 != false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x032d, code lost:
        if (r4 != false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x032f, code lost:
        if (r0 != false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0331, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0332, code lost:
        if (r1 != true) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0334, code lost:
        if (r10 != false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0336, code lost:
        if (r12 != false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0338, code lost:
        r4 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x033b, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x033c, code lost:
        if (r13 != false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x033e, code lost:
        if (r4 != r5) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0340, code lost:
        if (r0 != false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0342, code lost:
        if (r1 != r5) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0344, code lost:
        if (r10 != false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0346, code lost:
        if (r12 != false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0348, code lost:
        r4 = 9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x034c, code lost:
        if (r13 != false) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x034e, code lost:
        if (r4 != false) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0351, code lost:
        if (r0 != true) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0353, code lost:
        if (r1 != false) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0355, code lost:
        if (r10 != false) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0357, code lost:
        if (r12 != false) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0359, code lost:
        r4 = 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x035d, code lost:
        if (r13 != false) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0360, code lost:
        if (r4 != true) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0362, code lost:
        if (r0 != true) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0364, code lost:
        if (r1 != false) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0366, code lost:
        if (r10 != false) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0368, code lost:
        if (r12 != false) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x036a, code lost:
        r4 = 13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x036e, code lost:
        if (r13 != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0370, code lost:
        if (r4 != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0372, code lost:
        if (r0 != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x0374, code lost:
        if (r1 != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0377, code lost:
        if (r10 != true) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0379, code lost:
        if (r12 != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x037b, code lost:
        r4 = 14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x037f, code lost:
        if (r15 != 0) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x0381, code lost:
        if (r13 != false) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x0383, code lost:
        if (r4 != false) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x0385, code lost:
        if (r0 != false) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0388, code lost:
        if (r1 != true) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x038a, code lost:
        if (r10 != false) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x038c, code lost:
        if (r12 != false) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x038e, code lost:
        r4 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0392, code lost:
        if (r15 != 6) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0394, code lost:
        if (r13 != false) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0396, code lost:
        if (r4 != false) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0398, code lost:
        if (r0 != false) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x039b, code lost:
        if (r1 != true) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x039d, code lost:
        if (r10 != false) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x039f, code lost:
        if (r12 != false) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x03a1, code lost:
        r4 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x03a4, code lost:
        if (r15 != 0) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x03a6, code lost:
        if (r13 != false) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x03a8, code lost:
        if (r4 != false) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x03ab, code lost:
        if (r0 != true) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x03ad, code lost:
        if (r1 != false) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x03af, code lost:
        if (r10 != false) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x03b1, code lost:
        if (r12 != false) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x03b3, code lost:
        r4 = 11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x03b7, code lost:
        if (r15 != 6) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x03b9, code lost:
        if (r13 != false) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x03bb, code lost:
        if (r4 != false) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x03be, code lost:
        if (r0 != true) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x03c0, code lost:
        if (r1 != false) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x03c2, code lost:
        if (r10 != false) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x03c4, code lost:
        if (r12 != false) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x03c6, code lost:
        r4 = 12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x03c9, code lost:
        if (r15 != 0) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x03cb, code lost:
        if (r13 != false) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x03cd, code lost:
        if (r4 != false) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x03cf, code lost:
        if (r0 != false) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x03d1, code lost:
        if (r1 != false) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x03d4, code lost:
        if (r10 != true) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x03d6, code lost:
        if (r12 != false) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x03d8, code lost:
        r4 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x03dc, code lost:
        if (r15 != 2) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x03de, code lost:
        if (r13 != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x03e0, code lost:
        if (r4 != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x03e2, code lost:
        if (r0 != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x03e4, code lost:
        if (r1 != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x03e7, code lost:
        if (r10 != true) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x03e9, code lost:
        if (r12 != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x03eb, code lost:
        r4 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x03ed, code lost:
        r22.f24283l.m45550b(r22.f24296y);
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x03f7, code lost:
        if (r22.f24284m == false) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x03f9, code lost:
        r22.f24283l.m45547c((r22.f24289r + r22.f24293v) * 1000);
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x0407, code lost:
        r22.f24283l.m45547c((r22.f24289r + r22.f24292u) * 1000);
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x0414, code lost:
        r22.f24283l.m45553a((r22.f24289r + r22.f24292u) * 1000);
        r22.f24283l.m45554a(r22.f24280i);
        r22.f24283l.m45551b(r2);
        r22.f24283l.m45548c(r4);
        r0 = r22.f24290s;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x0436, code lost:
        if ((r0 & 8) > 0) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x043a, code lost:
        if ((r0 & 4096) <= 0) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x043d, code lost:
        r22.f24283l.m45546d(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x0444, code lost:
        r22.f24283l.m45546d(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x044a, code lost:
        r22.f24283l.m45545e(r3);
        r22.f24283l.m45544f(r22.f24291t);
        r22.f24283l.m45543g(0);
        r22.f24283l.m45542h(4);
        r22.f24283l.m45540i(r22.f24263D);
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x046b, code lost:
        if (r22.f24288q <= 0) goto L324;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x046f, code lost:
        if (r22.f24292u <= 0) goto L324;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x0471, code lost:
        r22.f24283l.m45538j(1);
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x0479, code lost:
        r5 = 0;
        r22.f24283l.m45538j(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x047f, code lost:
        r22.f24283l.m45536k(r22.f24297z);
        r22.f24283l.m45532m(r5);
        r22.f24282k = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x048f, code lost:
        if (r5 >= 16) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x0496, code lost:
        if (((r22.f24263D >> r5) & 1) != 1) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x0498, code lost:
        if (r5 == 0) goto L349;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x049c, code lost:
        if (r5 == 12) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x04a0, code lost:
        if (r5 == 14) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x04a3, code lost:
        if (r5 == 3) goto L346;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x04a6, code lost:
        if (r5 == 4) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x04a9, code lost:
        if (r5 == 7) goto L344;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x04ad, code lost:
        if (r5 == 8) goto L343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x04af, code lost:
        r22.f24282k += 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x04c7, code lost:
        r22.f24282k++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x04d9, code lost:
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x04dc, code lost:
        r22.f24273N = m45778a(r22.f24272M, r22.f24271L, r7, r16);
        r22.f24270K = new long[r22.f24273N.size()];
        java.util.Arrays.fill(r22.f24270K, r22.f24281j);
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x04ff, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:?, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:?, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0088, code lost:
        r7 = r0.getLong();
        r22.f24271L = r0.position();
        r2 = false;
        r3 = -1;
        r5 = -1;
        r9 = 65535;
        r10 = false;
        r11 = 0;
        r12 = false;
        r13 = false;
        r14 = false;
        r15 = 0;
        r16 = false;
        r17 = false;
        r18 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a3, code lost:
        if (r2 != false) goto L372;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a5, code lost:
        r20 = r0.position();
        r1 = r0.getInt();
        r21 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b2, code lost:
        if (r1 != 2147385345) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b4, code lost:
        if (r5 != 1) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b6, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b9, code lost:
        r1 = new com.googlecode.mp4parser.p235b.p242g.p243a.C7396c(r0);
        r2 = r1.m45403a(1);
        r5 = r1.m45403a(5);
        r3 = r1.m45403a(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cb, code lost:
        if (r2 != 1) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00cf, code lost:
        if (r5 != 31) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d1, code lost:
        if (r3 == 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d5, code lost:
        r22.f24281j = (r1.m45403a(7) + 1) * 32;
        r2 = r1.m45403a(14);
        r22.f24279h += r2 + 1;
        r11 = r1.m45403a(6);
        r22.f24277f = m45777b(r1.m45403a(4));
        r22.f24278g = m45780a(r1.m45403a(5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x010b, code lost:
        if (r1.m45403a(1) == 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x010d, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x010f, code lost:
        r1.m45403a(1);
        r1.m45403a(1);
        r1.m45403a(1);
        r1.m45403a(1);
        r15 = r1.m45403a(3);
        r5 = r1.m45403a(1);
        r1.m45403a(1);
        r1.m45403a(2);
        r1.m45403a(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0130, code lost:
        if (r3 != 1) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0132, code lost:
        r1.m45403a(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0137, code lost:
        r1.m45403a(1);
        r4 = r1.m45403a(4);
        r1.m45403a(2);
        r5 = r1.m45403a(3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0147, code lost:
        if (r5 == 0) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x014a, code lost:
        if (r5 == 1) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x014d, code lost:
        if (r5 == 2) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0150, code lost:
        if (r5 == 3) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0153, code lost:
        if (r5 == 5) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0156, code lost:
        if (r5 == 6) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0158, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015a, code lost:
        r22.f24280i = 24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x015f, code lost:
        r22.f24280i = 20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0164, code lost:
        r22.f24280i = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0168, code lost:
        r1.m45403a(1);
        r1.m45403a(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0170, code lost:
        if (r4 == 6) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0173, code lost:
        if (r4 == 7) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0175, code lost:
        r1.m45403a(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x017a, code lost:
        r1.m45403a(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x017f, code lost:
        r1.m45403a(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0183, code lost:
        r0.position((r20 + r2) + 1);
        r3 = r11;
        r11 = r5;
        r2 = r21;
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0192, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0199, code lost:
        if (r1 != 1683496997) goto L371;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x019c, code lost:
        if (r5 != (-1)) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x019e, code lost:
        r22.f24281j = r22.f24261B;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a3, code lost:
        r1 = new com.googlecode.mp4parser.p235b.p242g.p243a.C7396c(r0);
        r1.m45403a(8);
        r1.m45403a(2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01b6, code lost:
        if (r1.m45403a(1) != 0) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b8, code lost:
        r2 = 8;
        r9 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01bd, code lost:
        r2 = 12;
        r9 = 20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01c1, code lost:
        r1 = r1.m45403a(r9) + 1;
        r0.position(r20 + (r1.m45403a(r2) + 1));
        r2 = r0.getInt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01d7, code lost:
        if (r2 != 1515870810) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01d9, code lost:
        if (r14 != true) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01db, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01dd, code lost:
        r2 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01df, code lost:
        r9 = r16;
        r14 = true;
        r16 = r5;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m45772j() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.googlecode.mp4parser.authoring.tracks.C7295m.m45772j():boolean");
    }

    /* renamed from: a */
    private List<AbstractC7257f> m45778a(AbstractC7461e eVar, int i, long j, int i2) throws IOException {
        C7297a aVar = new C7297a(eVar, i, j, i2);
        ArrayList arrayList = new ArrayList();
        while (true) {
            final ByteBuffer a = aVar.m45771a();
            if (a != null) {
                arrayList.add(new AbstractC7257f() { // from class: com.googlecode.mp4parser.authoring.tracks.m.1
                    @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                    /* renamed from: a */
                    public void mo45516a(WritableByteChannel writableByteChannel) throws IOException {
                        writableByteChannel.write((ByteBuffer) a.rewind());
                    }

                    @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                    /* renamed from: a */
                    public long mo45517a() {
                        return a.rewind().remaining();
                    }

                    @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                    /* renamed from: b */
                    public ByteBuffer mo45515b() {
                        return a;
                    }
                });
            } else {
                System.err.println("all samples found");
                return arrayList;
            }
        }
    }

    /* renamed from: a */
    private int m45780a(int i) throws IOException {
        switch (i) {
            case 0:
                return 32;
            case 1:
                return 56;
            case 2:
                return 64;
            case 3:
                return 96;
            case 4:
                return 112;
            case 5:
                return 128;
            case 6:
                return 192;
            case 7:
                return 224;
            case 8:
                return 256;
            case 9:
                return 320;
            case 10:
                return 384;
            case 11:
                return 448;
            case 12:
                return 512;
            case 13:
                return 576;
            case 14:
                return 640;
            case 15:
                return Opcodes.FILL_ARRAY_DATA_PAYLOAD;
            case 16:
                return 960;
            case 17:
                return 1024;
            case 18:
                return 1152;
            case 19:
                return C10678bc.f36266a;
            case 20:
                return 1344;
            case 21:
                return 1408;
            case 22:
                return 1411;
            case 23:
                return 1472;
            case 24:
                return 1536;
            case 25:
                return -1;
            default:
                throw new IOException("Unknown bitrate value");
        }
    }

    /* renamed from: b */
    private int m45777b(int i) throws IOException {
        switch (i) {
            case 1:
                return 8000;
            case 2:
                return TXRecordCommon.AUDIO_SAMPLERATE_16000;
            case 3:
                return TXRecordCommon.AUDIO_SAMPLERATE_32000;
            case 4:
            case 5:
            case 9:
            case 10:
            default:
                throw new IOException("Unknown Sample Rate");
            case 6:
                return 11025;
            case 7:
                return 22050;
            case 8:
                return TXRecordCommon.AUDIO_SAMPLERATE_44100;
            case 11:
                return 12000;
            case 12:
                return 24000;
            case 13:
                return TXRecordCommon.AUDIO_SAMPLERATE_48000;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.googlecode.mp4parser.authoring.tracks.m$a */
    /* loaded from: classes4.dex */
    public class C7297a {

        /* renamed from: a */
        long f24300a;

        /* renamed from: b */
        int f24301b = 0;

        /* renamed from: c */
        AbstractC7461e f24302c;

        /* renamed from: d */
        long f24303d;

        /* renamed from: e */
        ByteBuffer f24304e;

        /* renamed from: f */
        long f24305f;

        /* renamed from: h */
        private final int f24307h;

        C7297a(AbstractC7461e eVar, long j, long j2, int i) throws IOException {
            this.f24302c = eVar;
            this.f24300a = j;
            this.f24303d = j2 + j;
            this.f24307h = i;
            m45769b();
        }

        /* renamed from: a */
        public ByteBuffer m45771a() throws IOException {
            while (true) {
                try {
                    if (this.f24307h != 1) {
                        if (m45767c()) {
                            break;
                        }
                        m45763g();
                    } else if (m45766d()) {
                        break;
                    } else {
                        m45763g();
                    }
                } catch (EOFException unused) {
                    return null;
                }
                return null;
            }
            m45761i();
            while (true) {
                if (this.f24307h != 1) {
                    if (m45765e()) {
                        break;
                    }
                    m45762h();
                } else if (m45764f()) {
                    break;
                } else {
                    m45762h();
                }
                return null;
            }
            return m45760j();
        }

        /* renamed from: b */
        private void m45769b() throws IOException {
            System.err.println("Fill Buffer");
            AbstractC7461e eVar = this.f24302c;
            long j = this.f24300a;
            this.f24304e = eVar.mo45080a(j, Math.min(this.f24303d - j, 67108864L));
        }

        /* renamed from: c */
        private boolean m45767c() throws IOException {
            return m45770a((byte) 100, (byte) 88, AbstractC20557o.f63715b, (byte) 37);
        }

        /* renamed from: d */
        private boolean m45766d() throws IOException {
            return m45770a(C19592n.f60140b, (byte) -2, C19592n.f60139a, (byte) 1);
        }

        /* renamed from: a */
        private boolean m45770a(byte b, byte b2, byte b3, byte b4) throws IOException {
            int limit = this.f24304e.limit();
            int i = this.f24301b;
            if (limit - i >= 4) {
                return this.f24304e.get(i) == b && this.f24304e.get(this.f24301b + 1) == b2 && this.f24304e.get(this.f24301b + 2) == b3 && this.f24304e.get(this.f24301b + 3) == b4;
            }
            if (this.f24300a + i + 4 < this.f24302c.mo45082a()) {
                return false;
            }
            throw new EOFException();
        }

        /* renamed from: e */
        private boolean m45765e() throws IOException {
            return m45768b((byte) 100, (byte) 88, AbstractC20557o.f63715b, (byte) 37);
        }

        /* renamed from: f */
        private boolean m45764f() throws IOException {
            return m45768b(C19592n.f60140b, (byte) -2, C19592n.f60139a, (byte) 1);
        }

        /* renamed from: b */
        private boolean m45768b(byte b, byte b2, byte b3, byte b4) throws IOException {
            int limit = this.f24304e.limit();
            int i = this.f24301b;
            if (limit - i >= 4) {
                if ((this.f24300a + i) % 1048576 == 0) {
                    PrintStream printStream = System.err;
                    printStream.println("" + (((this.f24300a + this.f24301b) / 1024) / 1024));
                }
                return this.f24304e.get(this.f24301b) == b && this.f24304e.get(this.f24301b + 1) == b2 && this.f24304e.get(this.f24301b + 2) == b3 && this.f24304e.get(this.f24301b + 3) == b4;
            }
            long j = this.f24300a;
            long j2 = this.f24303d;
            if (i + j + 4 > j2) {
                return j + ((long) i) == j2;
            }
            this.f24300a = this.f24305f;
            this.f24301b = 0;
            m45769b();
            return m45766d();
        }

        /* renamed from: g */
        private void m45763g() {
            this.f24301b++;
        }

        /* renamed from: h */
        private void m45762h() {
            this.f24301b += 4;
        }

        /* renamed from: i */
        private void m45761i() {
            long j = this.f24300a;
            int i = this.f24301b;
            this.f24305f = j + i;
            this.f24301b = i + 4;
        }

        /* renamed from: j */
        private ByteBuffer m45760j() {
            long j = this.f24305f;
            long j2 = this.f24300a;
            if (j >= j2) {
                this.f24304e.position((int) (j - j2));
                ByteBuffer slice = this.f24304e.slice();
                slice.limit((int) (this.f24301b - (this.f24305f - this.f24300a)));
                return slice;
            }
            throw new RuntimeException("damn! NAL exceeds buffer");
        }
    }
}
