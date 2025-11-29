package com.googlecode.mp4parser.p235b.p242g.p243a;

import com.p117c.p118a.C3928g;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.b.g.a.k */
/* loaded from: classes4.dex */
public class C7404k extends AbstractC7405l {

    /* renamed from: a */
    int f24690a;

    /* renamed from: b */
    int f24691b;

    /* renamed from: c */
    int f24692c;

    /* renamed from: d */
    String f24693d;

    /* renamed from: e */
    int f24694e;

    /* renamed from: f */
    int f24695f;

    /* renamed from: g */
    int f24696g;

    /* renamed from: h */
    int f24697h;

    /* renamed from: i */
    int f24698i;

    /* renamed from: j */
    List<C7401h> f24699j = new ArrayList();

    /* renamed from: k */
    List<C7402i> f24700k = new ArrayList();

    /* renamed from: l */
    List<AbstractC7395b> f24701l = new ArrayList();

    /* renamed from: m */
    private int f24702m;

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    /* renamed from: a */
    public void mo45343a(ByteBuffer byteBuffer) throws IOException {
        int i;
        int d = C3928g.m57278d(byteBuffer);
        this.f24702m = (65472 & d) >> 6;
        this.f24690a = (d & 63) >> 5;
        this.f24691b = (d & 31) >> 4;
        int i2 = m45407i() - 2;
        if (this.f24690a == 1) {
            this.f24692c = C3928g.m57276f(byteBuffer);
            this.f24693d = C3928g.m57281a(byteBuffer, this.f24692c);
            i = i2 - (this.f24692c + 1);
        } else {
            this.f24694e = C3928g.m57276f(byteBuffer);
            this.f24695f = C3928g.m57276f(byteBuffer);
            this.f24696g = C3928g.m57276f(byteBuffer);
            this.f24697h = C3928g.m57276f(byteBuffer);
            this.f24698i = C3928g.m57276f(byteBuffer);
            i = i2 - 5;
            if (i > 2) {
                AbstractC7395b a = C7406m.m45348a(-1, byteBuffer);
                i -= a.m45407i();
                if (a instanceof C7401h) {
                    this.f24699j.add((C7401h) a);
                } else {
                    this.f24701l.add(a);
                }
            }
        }
        if (i > 2) {
            AbstractC7395b a2 = C7406m.m45348a(-1, byteBuffer);
            if (a2 instanceof C7402i) {
                this.f24700k.add((C7402i) a2);
            } else {
                this.f24701l.add(a2);
            }
        }
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    public String toString() {
        return "InitialObjectDescriptor{objectDescriptorId=" + this.f24702m + ", urlFlag=" + this.f24690a + ", includeInlineProfileLevelFlag=" + this.f24691b + ", urlLength=" + this.f24692c + ", urlString='" + this.f24693d + "', oDProfileLevelIndication=" + this.f24694e + ", sceneProfileLevelIndication=" + this.f24695f + ", audioProfileLevelIndication=" + this.f24696g + ", visualProfileLevelIndication=" + this.f24697h + ", graphicsProfileLevelIndication=" + this.f24698i + ", esDescriptors=" + this.f24699j + ", extensionDescriptors=" + this.f24700k + ", unknownDescriptors=" + this.f24701l + '}';
    }
}
