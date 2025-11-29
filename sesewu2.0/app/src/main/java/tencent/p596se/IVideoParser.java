package tencent.p596se;

import tencent.p081bu.Retrofit;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;

/* renamed from: tencent.se.b */
/* loaded from: classes.dex */
public interface IVideoParser {
    VideoDetails details(Retrofit b0Var, String str, String str2);

    VideoHome home(Retrofit b0Var, String str, String str2);

    VideoHome search(Retrofit b0Var, String str, String str2);
}
