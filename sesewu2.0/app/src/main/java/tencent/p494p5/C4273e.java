package tencent.p494p5;

import java.util.regex.Pattern;
import tencent.p494p5.MediaCodecUtil;
import tencent.p774y6.C6958m0;

/* compiled from: lambda */
/* renamed from: tencent.p5.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C4273e implements MediaCodecUtil.AbstractC4294g {

    /* renamed from: a */
    public static final /* synthetic */ C4273e f16954a = new C4273e();

    @Override // tencent.p494p5.MediaCodecUtil.AbstractC4294g
    /* renamed from: a */
    public final int mo4966a(Object obj) {
        Pattern pattern = MediaCodecUtil.f17093a;
        String str = ((MediaCodecInfo) obj).f17011a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (C6958m0.f26345a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }
}
