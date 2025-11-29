package tencent.p246h5;

import java.util.Arrays;
import org.xmlpull.v1.XmlPullParser;
import tencent.p092c9.AbstractIndexedListIterator;
import tencent.p092c9.ImmutableCollection;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.RegularImmutableList;
import tencent.p246h5.MotionPhotoDescription;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.h5.e */
/* loaded from: classes.dex */
public final class XmpMotionPhotoDescriptionParser {

    /* renamed from: a */
    public static final String[] f10118a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* renamed from: b */
    public static final String[] f10119b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* renamed from: c */
    public static final String[] f10120c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0047, code lost:
        if (java.lang.Integer.parseInt(r9) == 1) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
        if (r9 == (-1)) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
        r9 = -9223372036854775807L;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static tencent.p246h5.MotionPhotoDescription m8332a(java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p246h5.XmpMotionPhotoDescriptionParser.m8332a(java.lang.String):tencent.h5.b");
    }

    /* renamed from: b */
    public static ImmutableList<MotionPhotoDescription.C2234a> m8331b(XmlPullParser xmlPullParser, String str, String str2) {
        AbstractIndexedListIterator<Object> aVar = ImmutableList.f6743b;
        AnimatorSetCompat.m2334k(4, "initialCapacity");
        Object[] objArr = new Object[4];
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        int i = 0;
        do {
            xmlPullParser.next();
            if (C5817h0.m2491S(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String I = C5817h0.m2511I(xmlPullParser, concat3);
                String I2 = C5817h0.m2511I(xmlPullParser, concat4);
                String I3 = C5817h0.m2511I(xmlPullParser, concat5);
                String I4 = C5817h0.m2511I(xmlPullParser, concat6);
                if (I == null || I2 == null) {
                    return RegularImmutableList.f6711e;
                }
                MotionPhotoDescription.C2234a aVar2 = new MotionPhotoDescription.C2234a(I, I2, I3 != null ? Long.parseLong(I3) : 0L, I4 != null ? Long.parseLong(I4) : 0L);
                int i2 = i + 1;
                if (objArr.length < i2) {
                    objArr = Arrays.copyOf(objArr, ImmutableCollection.AbstractC1319b.m9432a(objArr.length, i2));
                }
                objArr[i] = aVar2;
                i = i2;
            }
        } while (!C5817h0.m2499O(xmlPullParser, concat2));
        return ImmutableList.m9429p(objArr, i);
    }
}
