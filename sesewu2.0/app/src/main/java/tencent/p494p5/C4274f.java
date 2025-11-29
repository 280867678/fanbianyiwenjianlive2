package tencent.p494p5;

import java.util.regex.Pattern;
import tencent.p494p5.MediaCodecUtil;

/* compiled from: lambda */
/* renamed from: tencent.p5.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C4274f implements MediaCodecUtil.AbstractC4294g {

    /* renamed from: a */
    public static final /* synthetic */ C4274f f16955a = new C4274f();

    @Override // tencent.p494p5.MediaCodecUtil.AbstractC4294g
    /* renamed from: a */
    public final int mo4966a(Object obj) {
        Pattern pattern = MediaCodecUtil.f17093a;
        return ((MediaCodecInfo) obj).f17011a.startsWith("OMX.google") ? 1 : 0;
    }
}
